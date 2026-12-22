package com.example.webthrough;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class WebThrough implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        UseEntityCallback.EVENT.register((player, level, hand, entity, entityHit) -> {
            if (!level.isClientSide()
                    || !(player instanceof LocalPlayer local)
                    || local.isSpectator()
                    || !(local.getItemInHand(hand).getItem() instanceof BlockItem item)) {
                return InteractionResult.PASS;
            }

            Block block = item.getBlock();
            if (block != Blocks.COBWEB
                    && !(block instanceof ButtonBlock)
                    && !(block instanceof LeverBlock)) {
                return InteractionResult.PASS;
            }

            if (entityHit == null) {
                return InteractionResult.FAIL;
