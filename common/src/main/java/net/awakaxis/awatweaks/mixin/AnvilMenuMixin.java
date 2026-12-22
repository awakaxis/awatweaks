package net.awakaxis.awatweaks.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = AnvilMenu.class, priority = 1100)
public abstract class AnvilMenuMixin {
    @Inject(method = "calculateIncreasedRepairCost", at = @At("HEAD"), cancellable = true)
    private static void awatweaks$modifyRepairValueIncrease(int oldRepairCost, CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(oldRepairCost);
    }
}
