package com.example.demontotem;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.item.v1.ItemTooltipCallback;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

public class DemonTotemClient implements ClientModInitializer {
    private static KeyBinding leapKey;

    @Override
    public void onInitializeClient() {
        leapKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.demontotem.leap",
                InputUtil.Type.KEYSYM,
                90, // клавиша Z
                KeyBinding.Category.create(Identifier.of("demontotem", "main"))));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (leapKey.wasPressed()) {
                if (client.player != null) {
                    ClientPlayNetworking.send(new LeapPayload());
                }
            }
        });

        // Описание предмета
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            if (!stack.isOf(DemonTotemMod.DEMON_TOTEM)) return;
            lines.add(Text.translatable("tooltip.demontotem.damage").formatted(Formatting.BLUE));
            lines.add(Text.translatable("tooltip.demontotem.jump").formatted(Formatting.RED));
            lines.add(Text.translatable("tooltip.demontotem.speed").formatted(Formatting.RED));
            lines.add(Text.translatable("tooltip.demontotem.leap").formatted(Formatting.GOLD));
            lines.add(Text.translatable("tooltip.demontotem.undying").formatted(Formatting.YELLOW));
        });
    }
}
