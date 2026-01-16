package me.kall.dimtpcmd;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.commands.arguments.coordinates.Coordinates;
import net.minecraft.commands.arguments.coordinates.Vec3Argument;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.jetbrains.annotations.NotNull;

@Mod(DimtpCmd.MOD_ID)
public final class DimtpCmd {
    public static final String MOD_ID = "dimtpcmd";

    public DimtpCmd(IEventBus modBus, Dist dist, ModContainer container) {
        NeoForge.EVENT_BUS.addListener(this::onRegisterCmd);
    }

    public void onRegisterCmd(@NotNull RegisterCommandsEvent event) {
        event.getDispatcher().register(LiteralArgumentBuilder.<CommandSourceStack>literal("dimtp")
                .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                .then(
                        RequiredArgumentBuilder.<CommandSourceStack, Identifier>argument("dimension", DimensionArgument.dimension())
                                .executes(context -> {
                                    ServerPlayer player = context.getSource().getPlayerOrException();
                                    Vec3 pos = player.position();
                                    player.teleport(new TeleportTransition(DimensionArgument.getDimension(context, "dimension"), pos, player.getDeltaMovement(), player.getXRot(), player.getYRot(), arg -> {}));
                                    return 1;
                                })
                                .then(
                                        RequiredArgumentBuilder.<CommandSourceStack, Coordinates>argument("position", Vec3Argument.vec3())
                                                .executes(context -> {
                                                    ServerPlayer player = context.getSource().getPlayerOrException();
                                                    Vec3 pos = Vec3Argument.getVec3(context, "position");
                                                    player.teleport(new TeleportTransition(DimensionArgument.getDimension(context, "dimension"), pos, player.getDeltaMovement(), player.getXRot(), player.getYRot(), arg -> {}));
                                                    return 1;
                                                })
                                )
                )
        );
    }
}
