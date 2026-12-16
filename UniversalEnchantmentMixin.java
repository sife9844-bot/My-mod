package com.example.universalenchants.mixin;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemStack.class)
public class UniversalEnchantmentMixin {
    @Inject(method = "canAcceptEnchantment", at = @At("HEAD"), cancellable = true)
    private void allowAnyEnchantment(RegistryEntry<Enchantment> enchantment, CallbackInfoReturnable<Boolean> cir) {
        ItemStack self = (ItemStack) (Object) this;
        if (!self.isEmpty()) {
            cir.setReturnValue(true);
        }
    }
}
