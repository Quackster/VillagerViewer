package org.oldskooler.villagerviewer;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record VillagerScreenPayload(int containerId, int villagerId) implements CustomPacketPayload {
	public static final CustomPacketPayload.Type<VillagerScreenPayload> TYPE =
			new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath(VillagerViewer.MOD_ID, "open_screen"));

	public static final StreamCodec<RegistryFriendlyByteBuf, VillagerScreenPayload> CODEC = StreamCodec.of(
			(buf, payload) -> {
				buf.writeVarInt(payload.containerId);
				buf.writeVarInt(payload.villagerId);
			},
			buf -> new VillagerScreenPayload(buf.readVarInt(), buf.readVarInt())
	);

	@Override
	public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
		return TYPE;
	}
}
