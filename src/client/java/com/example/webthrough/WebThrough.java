package com.example.webthrough;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class WebThrough implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseEntityCallback.EVENT.register((player, level, hand, entity, entityHit) -> {
            if (!level.isClientSide()
                    || !(player instanceof LocalPlayer local)
                    || !(entity instanceof Player)
                    || local.isSpectator()
                    || !local.getItemInHand(hand).is(Items.COBWEB)) {
                return InteractionResult.PASS;
            }

            // The game calls this twice per click; only place on the first call.
            if (entityHit == null) {
                return InteractionResult.FAIL;
            }

            // Raycast for blocks only, using normal block reach.
            HitResult hit = local.pick(local.blockInteractionRange(), 1.0F, false);
            Minecraft client = Minecraft.getInstance();

            if (hit instanceof BlockHitResult blockHit
                    && hit.getType() == HitResult.Type.BLOCK
                    && client.gameMode != null) {
                InteractionResult result = client.gameMode.useItemOn(local, hand, blockHit);
                if (result.consumesAction()) {
                    local.swing(hand);
                }
            }

            // Don't also send a "use on player" action.
            return InteractionResult.FAIL;
        });
    }
}
