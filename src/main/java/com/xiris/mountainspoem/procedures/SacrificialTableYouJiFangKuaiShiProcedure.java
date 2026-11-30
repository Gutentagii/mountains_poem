package com.xiris.mountainspoem.procedures;

import com.xiris.mountainspoem.entity.SouthMountainGodEntity;
import com.xiris.mountainspoem.entity.SouthSecondMountainsGodEntity;
import com.xiris.mountainspoem.registry.MPBlocks;
import com.xiris.mountainspoem.registry.MPEntities;
import com.xiris.mountainspoem.registry.MPItems;
import com.xiris.mountainspoem.registry.MPMobEffects;
import com.xiris.mountainspoem.registry.MPParticleTypes;
import com.xiris.mountainspoem.registry.tag.MPBlockTags;
import com.xiris.mountainspoem.registry.tag.MPEntityTypeTags;
import com.xiris.mountainspoem.registry.tag.MPItemTags;
import com.xiris.mountainspoem.util.BlockStateUtil;
import com.xiris.mountainspoem.util.ItemHandlerUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * 祭坛交互。三个献祭仪式原本是逐槽展开的匿名容器块（16 个扣减块 + 57 个读写块，占 1082 行里的 850 行），
 * 这里压成「(dy, slot, 校验, 需求数量, 消耗数量) 表 + 一张铭刻/赐福 Map」。
 */
public final class SacrificialTableYouJiFangKuaiShiProcedure {
    /** 一次赐福：持续时间与等级与原表一致。 */
    private record Blessing(MobEffect effect, int duration, int amplifier) {
        void apply(Entity target) {
            if (target instanceof LivingEntity living && !living.level().isClientSide())
                living.addEffect(new MobEffectInstance(effect, duration, amplifier));
        }
    }

    /** 祭品需求：dy 为相对祭坛的 Y 偏移，slot 为槽位，minCount 为触发门槛，cost 为仪式扣除数量（0 = 不扣）。 */
    private record Offering(int dy, int slot, Predicate<ItemStack> test, int minCount, int cost) {
    }

    private record Ritual(
            Predicate<BlockState> table,
            Item pendant,
            List<Offering> offerings,
            Supplier<EntityType<?>> boss,
            Map<Item, String> textures,
            BiConsumer<Entity, String> textureApplier,
            Map<Item, List<Blessing>> blessings,
            List<Blessing> fixedBlessings,
            ParticleOptions sacrificeParticles,
            ParticleOptions guiParticles,
            double blessChance,
            int shellCost) {

        void perform(Level world, double x, double y, double z, Player player) {
            if (!player.getMainHandItem().is(MPItemTags.SACRIFICIAL_TOOLS))
                return;
            if (player.getOffhandItem().getItem() != this.pendant)
                return;
            BlockPos pos = BlockPos.containing(x, y, z);
            if (!this.table.test(world.getBlockState(pos)))
                return;
            if (!world.getBlockState(pos.above()).is(MPBlockTags.GUI_BLOCK))
                return;
            if (world.getBlockState(pos.below()).getBlock() != MPBlocks.HOLLOW_MUD_BRICKS.get())
                return;
            for (Offering offering : this.offerings) {
                BlockPos slotPos = pos.offset(0, offering.dy, 0);
                if (!offering.test.test(ItemHandlerUtil.peek(world, slotPos, offering.slot)))
                    return;
                if (ItemHandlerUtil.count(world, slotPos, offering.slot) < offering.minCount)
                    return;
            }

            player.swing(InteractionHand.MAIN_HAND, true);
            if (Math.random() < 0.3)
                player.getOffhandItem().shrink(1);
            ItemStack tool = player.getMainHandItem();
            if (tool.hurt(1, RandomSource.create(), null)) {
                tool.shrink(1);
                tool.setDamageValue(0);
            }
            for (Offering offering : this.offerings)
                ItemHandlerUtil.consume(world, pos.offset(0, offering.dy, 0), offering.slot, offering.cost);

            if (world instanceof ServerLevel level) {
                level.sendParticles(this.sacrificeParticles, x, y, z, 11, 3, 3, 3, 1);
                level.sendParticles(this.guiParticles, x, y + 1, z, 8, 3, 3, 3, 1);
            }

            if (Math.random() < 0.5) {
                strike(world, pos, true);
                if (world instanceof ServerLevel level) {
                    Entity boss = this.boss.get().spawn(level, BlockPos.containing(x, y + 3, z), MobSpawnType.MOB_SUMMONED);
                    if (boss != null && this.textureApplier != null)
                        this.applyTexture(world, pos, boss);
                }
            } else {
                if (Math.random() < 0.4)
                    spawnPhoenix(world, pos);
                if (Math.random() < this.blessChance)
                    this.applyBlessings(world, x, y, z);
                else
                    strike(world, pos, false);
            }

            // 玉牌上的「玄壳」只在仪式结束后才消耗（原代码把这一块单独放在分支之后）
            if (this.shellCost > 0)
                ItemHandlerUtil.consume(world, pos.below(), 4, this.shellCost);
        }

        /** 按祭坛下方第 4 格的玄壳种类给刚请下来的神像换贴图。 */
        private void applyTexture(Level world, BlockPos pos, Entity boss) {
            Item shell = ItemHandlerUtil.peek(world, pos.below(), 4).getItem();
            String texture = this.textures.get(shell);
            if (texture == null)
                return;
            Vec3 center = new Vec3(boss.getX(), boss.getY(), boss.getZ());
            for (Entity nearby : world.getEntitiesOfClass(Entity.class, new AABB(center, center).inflate(0.5D), e -> true))
                this.textureApplier.accept(nearby, texture);
        }

        /** 按祭坛下方第 4 格的玄壳种类给周围的人赐福；没有映射表时用固定一组。 */
        private void applyBlessings(Level world, double x, double y, double z) {
            List<Blessing> list = this.fixedBlessings;
            if (list.isEmpty())
                list = this.blessings.get(ItemHandlerUtil.peek(world, BlockPos.containing(x, y - 1, z), 4).getItem());
            if (list == null)
                return;
            Vec3 center = new Vec3(x, y, z);
            for (Entity nearby : world.getEntitiesOfClass(Entity.class, new AABB(center, center).inflate(2.0D), e -> true))
                if (nearby.getType().is(MPEntityTypeTags.HUMAN))
                    for (Blessing blessing : list)
                        blessing.apply(nearby);
        }
    }

    private static final Ritual SOUTH_MOUNTAIN_GOD = new Ritual(
            state -> state.getBlock() == MPBlocks.WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE.get(),
            MPItems.THE_SOUTHERN_MOUNTAIN_JADE_PENDANT.get(),
            List.of(
                    new Offering(1, 0, stack -> stack.is(MPItemTags.RICE), 64, 64),
                    new Offering(-1, 0, stack -> stack.is(MPItemTags.COMMON_FOOD_2), 16, 16),
                    new Offering(-1, 1, stack -> stack.is(MPItemTags.COMMON_FOOD_2), 16, 16),
                    new Offering(-1, 2, stack -> stack.is(MPItemTags.COMMON_FOOD_2), 16, 16),
                    new Offering(-1, 3, stack -> stack.getItem() == MPItems.JADETABLET.get(), 16, 16),
                    new Offering(-1, 4, stack -> stack.is(MPItemTags.COMMON_XUAN_SHELLS), 1, 0)),
            MPEntities.SOUTH_MOUNTAIN_GOD::get,
            Map.of(
                    MPItems.TRIUMPH_XUAN_SHELLS.get(), "south_god_1e",
                    MPItems.CHIVALROUS_XUAN_SHELLS.get(), "south_god_1f",
                    MPItems.HARVEST_XUAN_SHELLS.get(), "south_god_1d",
                    MPItems.VITALITY_XUAN_SHELLS.get(), "south_god_1c",
                    MPItems.RAIN_XUAN_SHELLS.get(), "south_god_1b",
                    MPItems.THRONE_XUAN_SHELLS.get(), "south_god_1"),
            (entity, texture) -> {
                if (entity instanceof SouthMountainGodEntity god)
                    god.setTexture(texture);
            },
            Map.of(
                    MPItems.TRIUMPH_XUAN_SHELLS.get(), List.of(
                            new Blessing(MobEffects.DAMAGE_BOOST, 3000, 3),
                            new Blessing(MobEffects.MOVEMENT_SPEED, 1500, 3),
                            new Blessing(MobEffects.HEALTH_BOOST, 1000, 3)),
                    MPItems.CHIVALROUS_XUAN_SHELLS.get(), List.of(
                            new Blessing(MobEffects.ABSORPTION, 3000, 3),
                            new Blessing(MobEffects.JUMP, 3000, 3)),
                    MPItems.HARVEST_XUAN_SHELLS.get(), List.of(
                            new Blessing(MPMobEffects.ABUNDANT.get(), 3000, 3)),
                    MPItems.VITALITY_XUAN_SHELLS.get(), List.of(
                            new Blessing(MPMobEffects.LUSH.get(), 3000, 3)),
                    MPItems.RAIN_XUAN_SHELLS.get(), List.of(
                            new Blessing(MPMobEffects.HYDRATED_SKIN.get(), 3000, 3)),
                    MPItems.THRONE_XUAN_SHELLS.get(), List.of(
                            new Blessing(MPMobEffects.THE_MOUNTAIN_GOD_S_BLESSING.get(), 3000, 3))),
            List.of(),
            MPParticleTypes.SACRIFICE_C.get(),
            MPParticleTypes.GUI_A.get(),
            0.5D,
            1);

    private static final Ritual SECOND_SOUTH_MOUNTAIN_GOD = new Ritual(
            state -> state.is(MPBlockTags.SACRIFICIAL_TABLE_BLOCK),
            MPItems.THE_SECOND_SOUTHERN_MOUNTAIN_JADE_PENDANT.get(),
            List.of(
                    new Offering(1, 0, stack -> stack.is(MPItemTags.RICE), 64, 64),
                    new Offering(-1, 0, stack -> stack.is(MPItemTags.COMMON_FOOD), 16, 16),
                    new Offering(-1, 1, stack -> stack.is(MPItemTags.COMMON_FOOD), 16, 16),
                    new Offering(-1, 2, stack -> stack.is(MPItemTags.COMMON_FOOD), 16, 16),
                    new Offering(-1, 3, stack -> stack.getItem() == MPItems.MP_JADE_RING.get(), 10, 10),
                    new Offering(-1, 4, stack -> stack.is(MPItemTags.SPECIAL_XUAN_SHELLS), 1, 0)),
            MPEntities.SOUTH_SECOND_MOUNTAINS_GOD::get,
            Map.of(
                    MPItems.TRIUMPH_XUAN_SHELLS.get(), "south_second_mountains_god",
                    MPItems.HUNT_XUAN_SHELLS.get(), "south_second_mountains_god4",
                    MPItems.HARVEST_XUAN_SHELLS.get(), "south_second_mountains_god3",
                    MPItems.WISDOM_XUAN_SHELLS.get(), "south_second_mountains_god2",
                    MPItems.RAIN_XUAN_SHELLS.get(), "south_second_mountains_god3",
                    MPItems.HEALTH_XUAN_SHELLS.get(), "south_second_mountains_god4"),
            // 请下来的就是 SouthSecondMountainsGodEntity，原代码误判成 SouthMountainGodEntity，贴图一直没生效。
            (entity, texture) -> {
                if (entity instanceof SouthSecondMountainsGodEntity god)
                    god.setTexture(texture);
            },
            Map.of(
                    MPItems.TRIUMPH_XUAN_SHELLS.get(), List.of(
                            new Blessing(MobEffects.DAMAGE_BOOST, 3000, 3),
                            new Blessing(MobEffects.MOVEMENT_SPEED, 1500, 3),
                            new Blessing(MobEffects.HEALTH_BOOST, 1000, 3)),
                    MPItems.WISDOM_XUAN_SHELLS.get(), List.of(
                            new Blessing(MobEffects.LUCK, 3000, 3),
                            new Blessing(MobEffects.JUMP, 3000, 3)),
                    MPItems.HARVEST_XUAN_SHELLS.get(), List.of(
                            new Blessing(MPMobEffects.ABUNDANT.get(), 3000, 3)),
                    MPItems.HEALTH_XUAN_SHELLS.get(), List.of(
                            new Blessing(MobEffects.HEALTH_BOOST, 3000, 3)),
                    MPItems.RAIN_XUAN_SHELLS.get(), List.of(
                            new Blessing(MPMobEffects.HYDRATED_SKIN.get(), 3000, 3)),
                    MPItems.HUNT_XUAN_SHELLS.get(), List.of(
                            new Blessing(MobEffects.MOVEMENT_SPEED, 3000, 3),
                            new Blessing(MobEffects.DAMAGE_BOOST, 1500, 3),
                            new Blessing(MobEffects.JUMP, 1500, 3))),
            List.of(),
            MPParticleTypes.SACRIFICE_C.get(),
            MPParticleTypes.GUI_C.get(),
            0.6D,
            0);

    private static final Ritual LOONG_HEAD_HORSE_BODY_GOD = new Ritual(
            state -> state.is(MPBlockTags.SACRIFICIAL_TABLE_BLOCK),
            MPItems.THE_NINTH_CENTRAL_MOUNTAIN_JADE_PENDANT.get(),
            List.of(
                    new Offering(1, 0, stack -> stack.is(MPItemTags.RICE), 64, 64),
                    new Offering(-1, 0, stack -> stack.is(MPItemTags.COMMON_FOOD_3), 16, 16),
                    new Offering(-1, 1, stack -> stack.is(MPItemTags.COMMON_FOOD_3), 16, 16),
                    new Offering(-1, 2, stack -> stack.is(MPItemTags.COMMON_FOOD_3), 16, 16),
                    new Offering(-1, 3, stack -> stack.getItem() == MPItems.MP_JADE_RING.get(), 10, 10),
                    new Offering(-1, 4, stack -> stack.is(MPItemTags.SPECIAL_XUAN_SHELLS), 1, 0)),
            MPEntities.LOONG_HEAD_HORSE_BODY_GOD::get,
            Map.of(),
            null,
            Map.of(),
            List.of(
                    new Blessing(MobEffects.DAMAGE_BOOST, 3000, 3),
                    new Blessing(MobEffects.MOVEMENT_SPEED, 1500, 3),
                    new Blessing(MobEffects.HEALTH_BOOST, 1000, 3),
                    new Blessing(MobEffects.LUCK, 3000, 3),
                    new Blessing(MobEffects.JUMP, 3000, 3)),
            MPParticleTypes.SACRIFICE_E.get(),
            MPParticleTypes.GUI_B.get(),
            0.6D,
            0);

    private SacrificialTableYouJiFangKuaiShiProcedure() {
    }

    public static void execute(Level world, double x, double y, double z, Player player) {
        BlockPos pos = BlockPos.containing(x, y, z);
        ItemStack held = player.getMainHandItem();
        BlockState state = world.getBlockState(pos);

        // 铺草席
        if (held.getItem() == MPBlocks.WHITE_JIAN_GRASS_MAT.get().asItem()
                && state.getBlock() == MPBlocks.SACRIFICIAL_TABLE.get()) {
            held.shrink(1);
            strike(world, pos, false);
            particles(world, MPParticleTypes.SACRIFICE_A.get(), x, y, z);
            BlockStateUtil.replaceBlock(world, pos, MPBlocks.WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE.get(), true);
        }

        // 灵魂碎片瓶：请一只游魂
        if (held.getItem() == MPItems.BOTTLE_OF_SOUL_SHARDS.get()) {
            held.shrink(1);
            if (world instanceof ServerLevel level) {
                strike(world, pos, false);
                randomGhost().spawn(level, pos, MobSpawnType.MOB_SUMMONED);
                level.sendParticles(MPParticleTypes.SACRIFICE_E.get(), x, y, z, 8, 3, 3, 3, 1);
            }
        }

        // 剪刀：把草席剪回来
        if (held.getItem() == Items.SHEARS
                && state.getBlock() == MPBlocks.WHITE_JIAN_GRASS_MAT_COVERED_SACRIFICIAL_TABLE.get()) {
            if (held.hurt(1, RandomSource.create(), null)) {
                held.shrink(1);
                held.setDamageValue(0);
            }
            strike(world, pos, false);
            particles(world, MPParticleTypes.SACRIFICE_A.get(), x, y, z);
            BlockStateUtil.replaceBlock(world, pos, MPBlocks.SACRIFICIAL_TABLE.get(), true);
            if (world instanceof ServerLevel level)
                level.addFreshEntity(new ItemEntity(level, x, y, z,
                        MPBlocks.WHITE_JIAN_GRASS_MAT.get().asItem().getDefaultInstance()));
        }

        SOUTH_MOUNTAIN_GOD.perform(world, x, y, z, player);
        SECOND_SOUTH_MOUNTAIN_GOD.perform(world, x, y, z, player);
        LOONG_HEAD_HORSE_BODY_GOD.perform(world, x, y, z, player);
    }

    private static final EntityType<?>[] GHOSTS = {
            MPEntities.WANDERING_GHOST.get(),
            MPEntities.IMPERIAL_EXAMINATION_GHOST.get(),
            MPEntities.UNDER_GHOST.get()
    };

    /** 50% 游魂 / 25% 科考鬼 / 12.5% 地下鬼 / 12.5% 吊死鬼，与原嵌套 0.5 判定同分布。 */
    private static EntityType<?> randomGhost() {
        double roll = Math.random();
        if (roll < 0.5D)
            return GHOSTS[0];
        if (roll < 0.75D)
            return GHOSTS[1];
        if (roll < 0.875D)
            return GHOSTS[2];
        return MPEntities.HANGED_GHOST.get();
    }

    private static void strike(Level world, BlockPos pos, boolean visualOnly) {
        if (!(world instanceof ServerLevel level))
            return;
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt == null)
            return;
        bolt.moveTo(Vec3.atBottomCenterOf(pos));
        bolt.setVisualOnly(visualOnly);
        level.addFreshEntity(bolt);
    }

    private static void particles(Level world, ParticleOptions type, double x, double y, double z) {
        if (world instanceof ServerLevel level)
            level.sendParticles(type, x, y, z, 8, 3, 3, 3, 1);
    }

    private static void spawnPhoenix(Level world, BlockPos pos) {
        if (!(world instanceof ServerLevel level))
            return;
        Entity phoenix = MPEntities.FENGHUANG_PHOENIX.get().spawn(level, pos, MobSpawnType.MOB_SUMMONED);
        if (phoenix != null)
            phoenix.setYRot(world.getRandom().nextFloat() * 360F);
    }
}
