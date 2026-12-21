package com.carvix.ai;

import net.minecraft.client.MinecraftClient;

/**
 * Safe starter controller. It deliberately does not send chat commands, mine blocks,
 * attack entities, or bypass server protections. The task planner/UI can be extended
 * with server-permitted actions after the server rules and API are confirmed.
 */
public final class Autopilot {
    private static boolean enabled;
    private static String status = "Ожидает запуска";

    private Autopilot() {}

    public static void setEnabled(boolean value) {
        enabled = value;
        status = value ? "Автопилот включён (режим наблюдения)" : "Остановлен";
    }

    public static boolean isEnabled() { return enabled; }
    public static String status() { return status; }

    public static void tick(MinecraftClient client) {
        if (!enabled) return;
        if (client.player == null || client.world == null) {
            status = "Ожидает подключения к миру";
            return;
        }
        // Observe-only foundation: no unattended actions on multiplayer servers.
        status = "Наблюдение за миром: " + client.world.getRegistryKey().getValue();
    }
}
