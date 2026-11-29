package com.example.addon;

import com.example.addon.modules.AutoBuyTotem;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Addon extends MeteorAddon {
    public static final Logger LOG = LoggerFactory.getLogger("KingMC-AutoBuy-Totem");
    public static final Category CATEGORY = new Category("KingMC");

    @Override
    public void onInitialize() {
        LOG.info("Đang khởi tạo KingMC AutoBuy Totem Addon (1.21.11)...");
        Modules.get().add(new AutoBuyTotem());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "com.example.addon";
    }
}
