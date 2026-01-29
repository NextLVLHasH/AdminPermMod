package com.YOURNAME.AdminPermMod.Commands;

import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.AbstractPlayerCommand;
import com.hypixel.hytale.server.core.permissions.HytalePermissions;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.protocol.packets.camera.SetFlyCameraMode;
import com.hypixel.hytale.component.Ref;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.server.core.Message;
import com.YOURNAME.AdminPermMod.Storage.FlyStorage;

import javax.annotation.Nonnull;
import java.util.UUID;

/**
 * Fly command - toggles flight mode for the player
 * Usage: /fly
 */
public class FlyCommand extends AbstractPlayerCommand {

    public FlyCommand() {
        super("fly", "server.commands.fly.desc");
        addAliases("flight");
        this.requirePermission(HytalePermissions.fromCommand("fly"));
    }

    @Override
    protected void execute(
            @Nonnull CommandContext context,
            @Nonnull Store<EntityStore> store,
            @Nonnull Ref<EntityStore> ref,
            @Nonnull PlayerRef playerRef,
            @Nonnull World world) {

        UUID playerUuid = playerRef.getUuid();

        // Toggle fly state in storage
        boolean nowFlying = FlyStorage.toggleFlying(playerUuid);

        // Send SetFlyCameraMode packet to enable/disable fly mode
        SetFlyCameraMode flyCameraPacket = new SetFlyCameraMode(nowFlying);
        playerRef.getPacketHandler().write(flyCameraPacket);

        // Send feedback to player
        if (nowFlying) {
            context.sendMessage(Message.raw("Flight mode enabled. Use WASD to move, Space to go up, Shift to go down."));
        } else {
            context.sendMessage(Message.raw("Flight mode disabled."));
        }
    }
}
