package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.simibubi.create.content.kinetics.saw.SawMovementBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SawMovementBehaviour.class)
public abstract class SawMovementBehaviourMixin {
    @ModifyReturnValue(method = "canBreak", at = @At("RETURN"))
    private boolean awatweaks$canBreak(boolean original) {
        return false;
    }
}
