package com.xiris.mountainspoem.screen.menu;

import com.xiris.mountainspoem.MountainsPoem;
import com.xiris.mountainspoem.registry.MPMenus;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class WaterHorseMenu extends AbstractContainerMenu implements Supplier<Map<Integer, Slot>> {
    public final static HashMap<String, Object> guistate = new HashMap<>();
    public final Level world;
    public final Player entity;
    public int x, y, z;
    private ContainerLevelAccess access = ContainerLevelAccess.NULL;
    private IItemHandler internal;
    private final Map<Integer, Slot> customSlots = new HashMap<>();
    private boolean bound = false;
    private Supplier<Boolean> boundItemMatcher = null;
    private Entity boundEntity = null;
    private BlockEntity boundBlockEntity = null;

    public WaterHorseMenu(int id, Inventory inv, FriendlyByteBuf extraData) {
        super(MPMenus.WATER_HORSE.get(), id);
        this.entity = inv.player;
        this.world = inv.player.level();
        this.internal = new ItemStackHandler(14);
        BlockPos pos = null;
        if (extraData != null) {
            pos = extraData.readBlockPos();
            this.x = pos.getX();
            this.y = pos.getY();
            this.z = pos.getZ();
            this.access = ContainerLevelAccess.create(this.world, pos);
        }
        if (pos != null) {
            if (extraData.readableBytes() == 1) { // bound to item
                byte hand = extraData.readByte();
                ItemStack itemstack = hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem();
                this.boundItemMatcher = () -> itemstack == (hand == 0 ? this.entity.getMainHandItem() : this.entity.getOffhandItem());
                itemstack.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                    this.internal = capability;
                    this.bound = true;
                });
            } else if (extraData.readableBytes() > 1) { // bound to entity
                extraData.readByte(); // drop padding
                this.boundEntity = this.world.getEntity(extraData.readVarInt());
                if (this.boundEntity != null)
                    this.boundEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        this.internal = capability;
                        this.bound = true;
                    });
            } else { // might be bound to block
                this.boundBlockEntity = this.world.getBlockEntity(pos);
                if (this.boundBlockEntity != null)
                    this.boundBlockEntity.getCapability(ForgeCapabilities.ITEM_HANDLER, null).ifPresent(capability -> {
                        this.internal = capability;
                        this.bound = true;
                    });
            }
        }
        this.customSlots.put(0, this.addSlot(new SlotItemHandler(this.internal, 0, 7, 26) {
            private final int slot = 0;

            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.is(ItemTags.create(ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "water_horse_armor")));
            }
        }));
        this.customSlots.put(1, this.addSlot(new SlotItemHandler(this.internal, 1, 7, 44) {
            private final int slot = 1;

            @Override
            public boolean mayPlace(@NotNull ItemStack stack) {
                return stack.is(ItemTags.create(ResourceLocation.fromNamespaceAndPath(MountainsPoem.MOD_ID, "combat_xuan_shells")));
            }
        }));
        this.customSlots.put(2, this.addSlot(new SlotItemHandler(this.internal, 2, 88, 17) {
            private final int slot = 2;
        }));
        this.customSlots.put(3, this.addSlot(new SlotItemHandler(this.internal, 3, 106, 17) {
            private final int slot = 3;
        }));
        this.customSlots.put(4, this.addSlot(new SlotItemHandler(this.internal, 4, 124, 17) {
            private final int slot = 4;
        }));
        this.customSlots.put(5, this.addSlot(new SlotItemHandler(this.internal, 5, 142, 17) {
            private final int slot = 5;
        }));
        this.customSlots.put(6, this.addSlot(new SlotItemHandler(this.internal, 6, 88, 35) {
            private final int slot = 6;
        }));
        this.customSlots.put(7, this.addSlot(new SlotItemHandler(this.internal, 7, 106, 35) {
            private final int slot = 7;
        }));
        this.customSlots.put(8, this.addSlot(new SlotItemHandler(this.internal, 8, 124, 35) {
            private final int slot = 8;
        }));
        this.customSlots.put(9, this.addSlot(new SlotItemHandler(this.internal, 9, 142, 35) {
            private final int slot = 9;
        }));
        this.customSlots.put(10, this.addSlot(new SlotItemHandler(this.internal, 10, 88, 53) {
            private final int slot = 10;
        }));
        this.customSlots.put(11, this.addSlot(new SlotItemHandler(this.internal, 11, 106, 53) {
            private final int slot = 11;
        }));
        this.customSlots.put(12, this.addSlot(new SlotItemHandler(this.internal, 12, 124, 53) {
            private final int slot = 12;
        }));
        this.customSlots.put(13, this.addSlot(new SlotItemHandler(this.internal, 13, 142, 53) {
            private final int slot = 13;
        }));
        for (int si = 0; si < 3; ++si)
            for (int sj = 0; sj < 9; ++sj)
                this.addSlot(new Slot(inv, sj + (si + 1) * 9, 8 + sj * 18, 84 + si * 18));
        for (int si = 0; si < 9; ++si)
            this.addSlot(new Slot(inv, si, 8 + si * 18, 142));
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        if (this.bound) {
            if (this.boundItemMatcher != null)
                return this.boundItemMatcher.get();
            else if (this.boundBlockEntity != null)
                return stillValid(this.access, player, this.boundBlockEntity.getBlockState().getBlock());
            else if (this.boundEntity != null)
                return this.boundEntity.isAlive();
        }
        return true;
    }

    @Override
    public @NotNull ItemStack quickMoveStack(@NotNull Player playerIn, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < 14) {
                if (!this.moveItemStackTo(itemstack1, 14, this.slots.size(), true))
                    return ItemStack.EMPTY;
                slot.onQuickCraft(itemstack1, itemstack);
            } else if (!this.moveItemStackTo(itemstack1, 0, 14, false)) {
                if (index < 14 + 27) {
                    if (!this.moveItemStackTo(itemstack1, 14 + 27, this.slots.size(), true))
                        return ItemStack.EMPTY;
                } else {
                    if (!this.moveItemStackTo(itemstack1, 14, 14 + 27, false))
                        return ItemStack.EMPTY;
                }
                return ItemStack.EMPTY;
            }
            if (itemstack1.getCount() == 0)
                slot.set(ItemStack.EMPTY);
            else
                slot.setChanged();
            if (itemstack1.getCount() == itemstack.getCount())
                return ItemStack.EMPTY;
            slot.onTake(playerIn, itemstack1);
        }
        return itemstack;
    }

    @Override
    protected boolean moveItemStackTo(@NotNull ItemStack p_38904_, int p_38905_, int p_38906_, boolean p_38907_) {
        boolean flag = false;
        int i = p_38905_;
        if (p_38907_) {
            i = p_38906_ - 1;
        }
        if (p_38904_.isStackable()) {
            while (!p_38904_.isEmpty()) {
                if (p_38907_) {
                    if (i < p_38905_) {
                        break;
                    }
                } else if (i >= p_38906_) {
                    break;
                }
                Slot slot = this.slots.get(i);
                ItemStack itemstack = slot.getItem();
                if (slot.mayPlace(itemstack) && !itemstack.isEmpty() && ItemStack.isSameItemSameTags(p_38904_, itemstack)) {
                    int j = itemstack.getCount() + p_38904_.getCount();
                    int maxSize = Math.min(slot.getMaxStackSize(), p_38904_.getMaxStackSize());
                    if (j <= maxSize) {
                        p_38904_.setCount(0);
                        itemstack.setCount(j);
                        slot.set(itemstack);
                        flag = true;
                    } else if (itemstack.getCount() < maxSize) {
                        p_38904_.shrink(maxSize - itemstack.getCount());
                        itemstack.setCount(maxSize);
                        slot.set(itemstack);
                        flag = true;
                    }
                }
                if (p_38907_) {
                    --i;
                } else {
                    ++i;
                }
            }
        }
        if (!p_38904_.isEmpty()) {
            if (p_38907_) {
                i = p_38906_ - 1;
            } else {
                i = p_38905_;
            }
            while (true) {
                if (p_38907_) {
                    if (i < p_38905_) {
                        break;
                    }
                } else if (i >= p_38906_) {
                    break;
                }
                Slot slot1 = this.slots.get(i);
                ItemStack itemstack1 = slot1.getItem();
                if (itemstack1.isEmpty() && slot1.mayPlace(p_38904_)) {
                    if (p_38904_.getCount() > slot1.getMaxStackSize()) {
                        slot1.setByPlayer(p_38904_.split(slot1.getMaxStackSize()));
                    } else {
                        slot1.setByPlayer(p_38904_.split(p_38904_.getCount()));
                    }
                    slot1.setChanged();
                    flag = true;
                    break;
                }
                if (p_38907_) {
                    --i;
                } else {
                    ++i;
                }
            }
        }
        return flag;
    }

    @Override
    public void removed(@NotNull Player playerIn) {
        super.removed(playerIn);
        if (!this.bound && playerIn instanceof ServerPlayer serverPlayer) {
            if (!serverPlayer.isAlive() || serverPlayer.hasDisconnected()) {
                for (int j = 0; j < this.internal.getSlots(); ++j) {
                    if (j == 0)
                        continue;
                    if (j == 1)
                        continue;
                    if (j == 2)
                        continue;
                    if (j == 3)
                        continue;
                    if (j == 4)
                        continue;
                    if (j == 5)
                        continue;
                    if (j == 6)
                        continue;
                    if (j == 7)
                        continue;
                    if (j == 8)
                        continue;
                    if (j == 9)
                        continue;
                    if (j == 10)
                        continue;
                    if (j == 11)
                        continue;
                    if (j == 12)
                        continue;
                    if (j == 13)
                        continue;
                    playerIn.drop(this.internal.extractItem(j, this.internal.getStackInSlot(j).getCount(), false), false);
                }
            } else {
                for (int i = 0; i < this.internal.getSlots(); ++i) {
                    if (i == 0)
                        continue;
                    if (i == 1)
                        continue;
                    if (i == 2)
                        continue;
                    if (i == 3)
                        continue;
                    if (i == 4)
                        continue;
                    if (i == 5)
                        continue;
                    if (i == 6)
                        continue;
                    if (i == 7)
                        continue;
                    if (i == 8)
                        continue;
                    if (i == 9)
                        continue;
                    if (i == 10)
                        continue;
                    if (i == 11)
                        continue;
                    if (i == 12)
                        continue;
                    if (i == 13)
                        continue;
                    playerIn.getInventory().placeItemBackInInventory(this.internal.extractItem(i, this.internal.getStackInSlot(i).getCount(), false));
                }
            }
        }
    }

    @Override
    public Map<Integer, Slot> get() {
        return this.customSlots;
    }
}
