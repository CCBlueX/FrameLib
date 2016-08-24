package net.ccbluex.framelib.utils;

import java.lang.reflect.Field;

import org.bukkit.craftbukkit.v1_10_R1.entity.CraftPlayer;
import org.bukkit.entity.Player;

import net.minecraft.server.v1_10_R1.IChatBaseComponent;
import net.minecraft.server.v1_10_R1.PacketPlayOutPlayerListHeaderFooter;
import net.minecraft.server.v1_10_R1.PlayerConnection;

public class TablistUtils {
	
	/**
	 * @param player
	 * @param header
	 * @param footer
	 * @throws NoSuchFieldException
	 * @throws SecurityException
	 * @throws IllegalArgumentException
	 * @throws IllegalAccessException
	 */
	public static void sendTabTitle(Player player, String header, String footer) throws NoSuchFieldException, SecurityException, IllegalArgumentException, IllegalAccessException {
		if(header == null)
			header = "";
		
		if(footer == null)
			footer = "";
		
		CraftPlayer craftPlayer = (CraftPlayer) player;
		PlayerConnection playerConnection = craftPlayer.getHandle().playerConnection;
		IChatBaseComponent tabTitle = IChatBaseComponent.ChatSerializer.a("{\"text\": \"" + header + "\"}");
		IChatBaseComponent tabFoot = IChatBaseComponent.ChatSerializer.a("{\"text\": \"" + footer + "\"}");
		PacketPlayOutPlayerListHeaderFooter packetPlayOutPlayerListHeaderFooter = new PacketPlayOutPlayerListHeaderFooter(tabTitle);
		
		Field field = packetPlayOutPlayerListHeaderFooter.getClass().getDeclaredField("b");
		field.setAccessible(true);
		field.set(packetPlayOutPlayerListHeaderFooter, tabFoot);
		
		playerConnection.sendPacket(packetPlayOutPlayerListHeaderFooter);
    }
}