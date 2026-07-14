package net.EFTLM.EF.Network;

import net.EFTLM.EF.Network.Packet.Server.OpenMaidSkillScreenPacket;
import net.EFTLM.EFTLM;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = EFTLM.MODID, bus = EventBusSubscriber.Bus.MOD)
public class PacketHandler {
    public static void RegisterManager() {
        // Registration now happens via RegisterPayloadHandlersEvent
    }

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(EFTLM.MODID).versioned("1");
        OpenMaidSkillScreenPacket.register(registrar);
    }
}
