
package com.example.nameproject.artillery;

import net.minecraft.network.chat.TextComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ArtilleryItem extends Item {

    public ArtilleryItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand) {

        ItemStack stack = player.getItemInHand(hand);

        if (!level.isClientSide) {
            player.displayClientMessage(
                    new TextComponent("§6[АРТИЛЛЕРИЯ] §fПланшет активирован!"),
                    false
            );

            player.displayClientMessage(
                    new TextComponent("§7Система управления готовится..."),
                    false
            );
        }

        return InteractionResultHolder.sidedSuccess(
                stack, level.isClientSide
        );
    }
}
