package net.EFTLM.EF.Network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.PacketDistributor;

public class PacketSend {
    public static <MSG extends CustomPacketPayload> void sendToPlayer(MSG message, ServerPlayer player) {
        PacketDistributor.sendToPlayer(player, message);
    }

    public static <MSG extends CustomPacketPayload> void sendToArea(MSG message, double x, double y, double z, double radius, ResourceKey<Level> dimension) {
        PacketDistributor.sendToPlayersNear(x, y, z, radius, dimension, message);
    }

    public static <MSG extends CustomPacketPayload> void sendToAll(MSG message) {
        PacketDistributor.sendToAllPlayers(message);
    }

    public static <MSG extends CustomPacketPayload> void sendToServer(MSG message) {
        PacketDistributor.sendToServer(message);
    }

    public static <MSG extends CustomPacketPayload> void sendToLevel(MSG message, ResourceKey<Level> dimension) {
        PacketDistributor.sendToPlayersInDimension(dimension, message);
    }
}
