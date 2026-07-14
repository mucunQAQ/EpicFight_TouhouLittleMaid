package net.EFTLM.EF.Network.Packet.Server;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.EFTLM.EF.Capability.MaidPatch;
import net.EFTLM.EF.Inventory.MaidSkillContainer;
import net.EFTLM.EF.Network.Packet.BasePacket;
import net.EFTLM.EFTLM;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.network.NetworkHooks;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import javax.annotation.Nullable;

public class OpenMaidSkillScreenPacket implements BasePacket {
    public static final CustomPacketPayload.Type<OpenMaidSkillScreenPacket> TYPE =
        new CustomPacketPayload.Type<>(ResourceLocation.fromNamespaceAndPath(EFTLM.MODID, "open_maid_skill_screen"));

    public static final StreamCodec<RegistryFriendlyByteBuf, OpenMaidSkillScreenPacket> STREAM_CODEC =
        StreamCodec.composite(
            ByteBufCodecs.VAR_INT, p -> p.MaidId,
            OpenMaidSkillScreenPacket::new
        );

    private final int MaidId;

    public OpenMaidSkillScreenPacket(int MaidId) {
        this.MaidId = MaidId;
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void register(PayloadRegistrar registrar) {
        registrar.playToServer(TYPE, STREAM_CODEC, OpenMaidSkillScreenPacket::handle);
    }

    @Override
    public void handle(IPayloadContext context) {
        context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player) {
                Action(this, player);
            }
        });
    }

    protected static void Action(OpenMaidSkillScreenPacket message, @Nullable ServerPlayer player) {
        if (player != null) {
            Entity entity = player.level().getEntity(message.MaidId);
            if (entity instanceof EntityMaid maid && stillValid(player, maid)) {
                MaidPatch<?> DataPatch = EpicFightCapabilities.getEntityPatch(maid, MaidPatch.class);
                if (DataPatch != null) {
                    NetworkHooks.openScreen(player, MaidSkillContainer.create(maid.getId(),DataPatch.serializeNBT()), buf -> {
                        buf.writeVarInt(maid.getId());
                        buf.writeNbt(DataPatch.serializeNBT());
                    });
                }
            }
        }
    }

    protected static boolean stillValid(ServerPlayer player, EntityMaid maid) {
        return maid.isOwnedBy(player) && !maid.isSleeping() && maid.isAlive() && player.canReach(maid, 3);
    }
}