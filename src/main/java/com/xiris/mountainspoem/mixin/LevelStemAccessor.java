package com.xiris.mountainspoem.mixin;

import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.LevelStem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * {@link LevelStem} is a record, so its {@code generator} component can neither be
 * reassigned through the registry (frozen by the time the server starts) nor written
 * with plain reflection ({@code Field#set} rejects final record fields).
 */
@Mixin(LevelStem.class)
public interface LevelStemAccessor {
    @Mutable
    @Accessor("generator")
    void setGenerator(ChunkGenerator generator);
}
