package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.ryanhcode.sable.sublevel.ServerSubLevel;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "com.sable.doorkick.DoorKicker", remap = false)
public abstract class DoorKickerMixin {

    @ModifyExpressionValue(method = "knockOff", at = @At(value = "INVOKE", target = "Ldev/ryanhcode/sable/api/SubLevelAssemblyHelper;assembleBlocks(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Ljava/lang/Iterable;Ldev/ryanhcode/sable/companion/math/BoundingBox3ic;)Ldev/ryanhcode/sable/sublevel/ServerSubLevel;"))
    private static ServerSubLevel awatweaks$markKickedDoors(ServerSubLevel original) {
        final CompoundTag tag = original.getUserDataTag() != null ? original.getUserDataTag() : new CompoundTag();

        tag.putBoolean("awatweaksIsDoor", true);

        original.setUserDataTag(tag);
        return original;
    }
}
