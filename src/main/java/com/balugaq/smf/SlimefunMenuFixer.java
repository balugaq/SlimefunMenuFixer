package com.balugaq.smf;

import io.github.thebusybiscuit.slimefun4.api.SlimefunAddon;
import io.github.thebusybiscuit.slimefun4.api.events.SlimefunItemRegistryFinalizedEvent;
import io.github.thebusybiscuit.slimefun4.implementation.Slimefun;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenu;
import me.mrCookieSlime.Slimefun.api.inventory.BlockMenuPreset;
import me.mrCookieSlime.Slimefun.api.inventory.DirtyChestMenu;
import me.mrCookieSlime.Slimefun.api.item_transport.ItemTransportFlow;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

@ApiStatus.Obsolete
public class SlimefunMenuFixer extends JavaPlugin implements SlimefunAddon, Listener {
    public static SlimefunMenuFixer instance = null;

    public static SlimefunMenuFixer instance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;
        getLogger().info("SlimefunMenuFixer Starting...");
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("SlimefunMenuFixer is ready.");
    }

    @EventHandler
    public void updateMenuPreset(SlimefunItemRegistryFinalizedEvent event) {
        for (var entry : new HashMap<>(Slimefun.getRegistry().getMenuPresets()).entrySet()) {
            var old = entry.getValue();
            new BlockMenuPreset(old.getID(), old.getTitle()) {
                @Override
                public void init() {
                    old.init();
                }

                @Override
                public void newInstance(@NotNull BlockMenu menu, @NotNull Block b) {
                    old.newInstance(menu, b);
                }

                @Override
                public boolean canOpen(@NotNull Block block, @NotNull Player player) {
                    return player.isOp() || player.hasPermission("slimefun.inventory.bypass") || old.canOpen(block, player);
                }

                @Override
                public int[] getSlotsAccessedByItemTransport(DirtyChestMenu menu, ItemTransportFlow itemTransportFlow, ItemStack itemStack) {
                    return old.getSlotsAccessedByItemTransport(menu, itemTransportFlow, itemStack);
                }

                @Override
                public int[] getSlotsAccessedByItemTransport(ItemTransportFlow itemTransportFlow) {
                    return old.getSlotsAccessedByItemTransport(itemTransportFlow);
                }
            };
        }
    }

    @Override
    public @NotNull JavaPlugin getJavaPlugin() {
        return this;
    }

    @Override
    public @Nullable String getBugTrackerURL() {
        return "https://github.com/balugaq/SlimefunMenuFixer/issues";
    }
}