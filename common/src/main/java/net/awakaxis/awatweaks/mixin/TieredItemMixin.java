package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TieredItem;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Arrays;

@Mixin(TieredItem.class)
public abstract class TieredItemMixin {
    @Shadow
    @Final
    private Tier tier;

    @ModifyReturnValue(method = "isValidRepairItem", at = @At("RETURN"))
    private boolean awatweaks$repairNetheriteWithDiamond(boolean original, @Local(ordinal = 1, argsOnly = true) ItemStack repair) {
        return (repair.is(Items.DIAMOND) && Arrays.stream(tier.getRepairIngredient().getItems()).anyMatch(itemStack -> itemStack.is(Items.NETHERITE_INGOT))) || original;
    }
}
