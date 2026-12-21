package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.awakaxis.awatweaks.AwaTweaks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.feature.SnowAndFreezeFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SnowAndFreezeFeature.class)
public abstract class SnowAndFreezeFeatureMixin {

    @WrapOperation(method = "place", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;shouldFreeze(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;Z)Z"))
    private boolean awatweaks$disableFreeze(Biome instance, LevelReader level, BlockPos water, boolean mustBeAtEdge, Operation<Boolean> original) {
        return level.registryAccess().registryOrThrow(Registries.BIOME).wrapAsHolder(instance).is(AwaTweaks.FREEZE_BIOMES) ? original.call(instance, level, water, mustBeAtEdge) : false;
    }
}
