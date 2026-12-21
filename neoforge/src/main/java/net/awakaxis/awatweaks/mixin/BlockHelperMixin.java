package net.awakaxis.awatweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.simibubi.create.foundation.utility.BlockHelper;
import net.awakaxis.awatweaks.AwaTweaks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(BlockHelper.class)
public abstract class BlockHelperMixin {
    @WrapOperation(method = "destroyBlockAs", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;getDrops(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;"))
    private static List<ItemStack> awatweaks$silkTouchOres(BlockState state, ServerLevel level, BlockPos pos, BlockEntity blockEntity, Entity entity, ItemStack tool, Operation<List<ItemStack>> original) {
        if (!state.is(AwaTweaks.C_ORES)) return original.call(state, level, pos, blockEntity, entity, tool);
        ItemStack okSoImagineAnItem = Items.DIAMOND_PICKAXE.getDefaultInstance();
        ItemEnchantments.Mutable thatCouldSilkTouchThisBlock = new ItemEnchantments.Mutable(okSoImagineAnItem.getTagEnchantments());
        thatCouldSilkTouchThisBlock.set(level.registryAccess().holderOrThrow(Enchantments.SILK_TOUCH), 1);
        EnchantmentHelper.setEnchantments(okSoImagineAnItem, thatCouldSilkTouchThisBlock.toImmutable());
        return original.call(state, level, pos, blockEntity, entity, okSoImagineAnItem);
    }
}
