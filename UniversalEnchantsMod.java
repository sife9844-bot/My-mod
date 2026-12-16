package com.example.universalenchants;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningBolt;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;

public class UniversalEnchantsMod implements ModInitializer {
    @Override
    public void onInitialize() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (!world.isClient && world instanceof ServerWorld serverWorld) {
                ItemStack stack = player.getStackInHand(hand);
                var channelingEntry = world.getRegistryManager()
                        .getOrThrow(RegistryKeys.ENCHANTMENT)
                        .getEntry(Enchantments.CHANNELING.getValue());

                boolean hasChanneling = channelingEntry.isPresent()
                        && stack.getEnchantments().getLevel(channelingEntry.get()) > 0;

                if (!stack.isEmpty() && hasChanneling) {
                    LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(serverWorld);
                    if (lightning != null) {
                        lightning.refreshPositionAfterTeleport(entity.getX(), entity.getY(), entity.getZ());
                        serverWorld.spawnEntity(lightning);
                    }
                }
            }
            return ActionResult.PASS;
        });
    }
}
