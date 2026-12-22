package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.awakaxis.awatweaks.AwaTweaks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerLevel.class)
public abstract class ServerLevelMixin {
    @WrapOperation(method = "tickPrecipitation", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/biome/Biome;shouldFreeze(Lnet/minecraft/world/level/LevelReader;Lnet/minecraft/core/BlockPos;)Z"))
    private boolean awatweaks$shouldFreeze(Biome instance, LevelReader level, BlockPos pos, Operation<Boolean> original) {
        Holder<Biome> biomeHolder = level.registryAccess().registryOrThrow(Registries.BIOME).wrapAsHolder(instance);
        return (!biomeHolder.is(AwaTweaks.NO_FREEZE_PRECIPITATION) || biomeHolder.is(AwaTweaks.FREEZE_BIOMES)) && original.call(instance, level, pos);
    }
}
