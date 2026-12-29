package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.simibubi.create.content.kinetics.drill.DrillMovementBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(DrillMovementBehaviour.class)
public abstract class DrillMovementBehaviourMixin {
    @ModifyReturnValue(method = "canBreak", at = @At("RETURN"))
    private boolean awatweaks$canBreak(boolean original) {
        return false;
    }
}
