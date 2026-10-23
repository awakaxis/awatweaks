package net.awakaxis.awatweaks.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Shadow
    public abstract boolean isUsingItem();

    @Shadow
    protected ItemStack useItem;

    @Inject(method = "isBlocking", at = @At("HEAD"), cancellable = true)
    private void awatweaks$fixTheStupidShieldDelay(CallbackInfoReturnable<Boolean> cir) {
        if (isUsingItem() && !useItem.isEmpty() && useItem.getItem().getUseAnimation(useItem) == UseAnim.BLOCK) cir.setReturnValue(true); // effectively skip the 5 tick delay when you start blocking
    }
}
