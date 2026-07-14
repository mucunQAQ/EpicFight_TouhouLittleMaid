package net.EFTLM.EF.Network.Packet;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public interface BasePacket extends CustomPacketPayload {
    default void handle(IPayloadContext context) {
        context.enqueueWork(this::execute);
    }
    void execute();
}