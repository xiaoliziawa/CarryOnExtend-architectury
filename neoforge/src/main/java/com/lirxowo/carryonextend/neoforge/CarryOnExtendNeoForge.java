package com.lirxowo.carryonextend.neoforge;

import com.lirxowo.carryonextend.CarryOnExtend;
import com.lirxowo.carryonextend.client.ClientSetup;
import com.lirxowo.carryonextend.events.PlayerDeathHandler;
import com.lirxowo.carryonextend.neoforge.network.NeoForgeNetworkHandler;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@Mod(CarryOnExtend.MOD_ID)
public final class CarryOnExtendNeoForge {
    public CarryOnExtendNeoForge(IEventBus modEventBus) {

        CarryOnExtend.init();

        NeoForgeNetworkHandler.registerServerReceivers();
//        NeoForgeNetworkHandler.registerClientReceivers();

        NeoForge.EVENT_BUS.addListener(this::onPlayerDeath);

        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ClientSetup.init();
        }
    }

    private void onPlayerDeath(LivingDeathEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            PlayerDeathHandler.onPlayerDeath(player, event.getSource());
        }
    }

}
