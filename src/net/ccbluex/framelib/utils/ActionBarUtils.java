package net.ccbluex.framelib.utils;

import org.bukkit.craftbukkit.v1_10_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

import net.minecraft.server.v1_10_R1.IChatBaseComponent;
import net.minecraft.server.v1_10_R1.PacketPlayOutChat;
import net.minecraft.server.v1_10_R1.PlayerConnection;

public class ActionBarUtils {
	
	/**
	 * Send a ActionBar to a player
	 * @param player
	 * @param message
	 */
	public static void sendActionBar(Player player, String message) {
		if(message == null)
			message = "";
		
		PlayerConnection playerConnection = ((CraftPlayer) player).getHandle().playerConnection;
		IChatBaseComponent iChatBaseComponent = IChatBaseComponent.ChatSerializer.a("{\"text\": \"" + message + "\"}");
		PacketPlayOutChat packetPlayOutChat = new PacketPlayOutChat(iChatBaseComponent, (byte) 2);
		playerConnection.sendPacket(packetPlayOutChat);
	}
}