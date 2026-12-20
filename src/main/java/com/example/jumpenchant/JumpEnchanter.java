package com.example.jumpenchant;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

public final class JumpEnchanter {
    private JumpEnchanter() {}

    public static void onJump(ServerPlayerEntity player) {
        PlayerInventory inv = player.getInventory();
        List<ItemStack> candidates = new ArrayList<>();
        for (int i = 0; i < inv.size(); i++) {
            ItemStack s = inv.getStack(i);
            if (!s.isEmpty()) candidates.add(s);
        }
        if (candidates.isEmpty()) return;

        Registry<Enchantment> registry = player.getWorld().getRegistryManager().get(RegistryKeys.ENCHANTMENT);
        Optional<RegistryEntry.Reference<Enchantment>> picked = registry.getRandom(player.getRandom());
        if (picked.isEmpty()) return;
        RegistryEntry<Enchantment> entry = picked.get();

        ItemStack stack = candidates.get(player.getRandom().nextInt(candidates.size()));
        int level = Math.min(255, EnchantmentHelper.getLevel(entry, stack) + JumpState.multiplier());
        stack.addEnchantment(entry, level);

        Text enchantText = Text.empty()
                .append(entry.value().description())
                .append(" " + JumpState.roman(Math.min(level, 399)));
        JumpState.push(new JumpState.Entry(stack.getName(), enchantText));
    }
}
