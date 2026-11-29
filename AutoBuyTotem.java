package com.example.addon.modules;

import com.example.addon.Addon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AutoBuyTotem extends Module {
    private final SettingGroup sgGeneral = settings.getDefaultGroup();

    private final Setting<String> openCommand = sgGeneral.add(new StringSetting.Builder()
        .name("open-command")
        .description("Lệnh mở danh mục gear (không cần dấu /).")
        .defaultValue("shop open gear")
        .build()
    );

    private final Setting<Integer> totemSlot = sgGeneral.add(new IntSetting.Builder()
        .name("totem-slot")
        .description("Số thứ tự ô Totem trong GUI gear (-1 để tự dò đúng icon Totem).")
        .defaultValue(-1)
        .min(-1)
        .max(53)
        .build()
    );

    private final Setting<Integer> clickDelay = sgGeneral.add(new IntSetting.Builder()
        .name("delay-ticks")
        .description("Độ trễ giữa các lần bấm mua (20 ticks = 1 giây).")
        .defaultValue(4)
        .min(1)
        .max(40)
        .build()
    );

    private int cooldown = 0;
    private boolean sentCommand = false;

    public AutoBuyTotem() {
        super(Addon.CATEGORY, "auto-buy-totem", "Ấn 1 nút để chạy /shop open gear và mua Totem tới khi kín kho đồ.");
    }

    @Override
    public void onActivate() {
        cooldown = 0;
        sentCommand = false;
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        if (mc.player == null || mc.interactionManager == null) return;

        if (isInventoryFull()) {
            info("Kho đồ đã kín, tự động dừng mua Totem.");
            if (mc.currentScreen != null) {
                mc.player.closeHandledScreen();
            }
            if (isActive()) {
                toggle();
            }
            return;
        }

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        if (!(mc.currentScreen instanceof GenericContainerScreen screen)) {
            if (!sentCommand) {
                mc.player.networkHandler.sendChatCommand(openCommand.get());
                sentCommand = true;
                cooldown = 15;
            } else {
                sentCommand = false;
                cooldown = 10;
            }
            return;
        }

        sentCommand = false;
        GenericContainerScreenHandler handler = screen.getScreenHandler();
        int containerSlots = handler.getRows() * 9;

        int slot = totemSlot.get();
        if (slot < 0) {
            slot = findTotemSlot(handler, containerSlots);
        }

        if (slot >= 0 && slot < containerSlots) {
            mc.interactionManager.clickSlot(handler.syncId, slot, 0, SlotActionType.PICKUP, mc.player);
            cooldown = clickDelay.get();
        }
    }

    private int findTotemSlot(GenericContainerScreenHandler handler, int containerSlots) {
        for (int i = 0; i < containerSlots; i++) {
            ItemStack stack = handler.getSlot(i).getStack();
            if (!stack.isEmpty() && stack.getItem() == Items.TOTEM_OF_UNDYING) {
                return i;
            }
        }
        return -1;
    }

    private boolean isInventoryFull() {
        for (int i = 0; i < 36; i++) {
            if (mc.player.getInventory().getStack(i).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
