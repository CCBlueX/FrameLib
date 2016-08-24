/**
 * 
 */
package net.ccbluex.framelib.utils.fakePlayer;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Random;

import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftChatMessage;
import org.bukkit.entity.Player;

import net.minecraft.server.v1_8_R3.DataWatcher;
import net.minecraft.server.v1_8_R3.MathHelper;
import net.minecraft.server.v1_8_R3.Packet;
import net.minecraft.server.v1_8_R3.PacketPlayOutAnimation;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityDestroy;
import net.minecraft.server.v1_8_R3.PacketPlayOutEntityTeleport;
import net.minecraft.server.v1_8_R3.PacketPlayOutNamedEntitySpawn;
import net.minecraft.server.v1_8_R3.PacketPlayOutPlayerInfo;
import net.minecraft.server.v1_8_R3.WorldSettings.EnumGamemode;

/**
 * @author Izuna
 *
 */
public class FakePlayer_1_8_R3 extends FakePlayer {
	
	/**
	 * @param name
	 * @param target
	 */
	public FakePlayer_1_8_R3(String name, Player target) {
		super(name, target);
	}

	/**
	 * Spawn the NPC
	 * @param location
	 */
	public void spawn(Location location) {
		PacketPlayOutNamedEntitySpawn playOutNamedEntitySpawn = new PacketPlayOutNamedEntitySpawn();
		
		setValue(playOutNamedEntitySpawn, "a", entityID);
		setValue(playOutNamedEntitySpawn, "b", gameprofile.getId());
		setValue(playOutNamedEntitySpawn, "c", getFixLocation(location.getX()));
		setValue(playOutNamedEntitySpawn, "d", getFixLocation(location.getY()));
		setValue(playOutNamedEntitySpawn, "e", getFixLocation(location.getZ()));
		setValue(playOutNamedEntitySpawn, "h", 0);
		DataWatcher dataWatcher = new DataWatcher(null);
		if(isInvisible())
			dataWatcher.a(0, (byte) 32);
		dataWatcher.a(6,(float) new Random().nextInt(50));
		dataWatcher.a(10,(byte) 127);
		setValue(playOutNamedEntitySpawn, "i", dataWatcher);
		
		/**
		 * Send Player Info and add to Tab
		 */
		PacketPlayOutPlayerInfo packetPlayOutPlayerInfo = new PacketPlayOutPlayerInfo();
		PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData = packetPlayOutPlayerInfo.new PlayerInfoData(gameprofile, 1, EnumGamemode.NOT_SET, CraftChatMessage.fromString(gameprofile.getName())[0]);
		@SuppressWarnings("unchecked")
		List<PacketPlayOutPlayerInfo.PlayerInfoData> playerInfoDatas = (List<PacketPlayOutPlayerInfo.PlayerInfoData>) getValue(packetPlayOutPlayerInfo, "b");
		playerInfoDatas.add(playerInfoData);
		
		setValue(packetPlayOutPlayerInfo, "a", PacketPlayOutPlayerInfo.EnumPlayerInfoAction.ADD_PLAYER);
		setValue(packetPlayOutPlayerInfo, "b", playerInfoDatas);
		
		/**
		 * Remove fom Tab
		 */
		PacketPlayOutPlayerInfo packetPlayOutPlayerInfo2 = new PacketPlayOutPlayerInfo();
		PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData2 = packetPlayOutPlayerInfo2.new PlayerInfoData(gameprofile, 1, EnumGamemode.NOT_SET, CraftChatMessage.fromString(gameprofile.getName())[0]);
		@SuppressWarnings("unchecked")
		List<PacketPlayOutPlayerInfo.PlayerInfoData> playerInfoDatas2 = (List<PacketPlayOutPlayerInfo.PlayerInfoData>) getValue(packetPlayOutPlayerInfo2, "b");
		playerInfoDatas2.add(playerInfoData2);
		
		setValue(packetPlayOutPlayerInfo2, "a", PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER);
		setValue(packetPlayOutPlayerInfo2, "b", playerInfoDatas2);
		
		/**
		 * Send Packets
		 */
		sendPacket(packetPlayOutPlayerInfo);
		sendPacket(playOutNamedEntitySpawn);
		sendPacket(packetPlayOutPlayerInfo2);
		
		/**
		 * Set informations
		 */
		this.location = location;
		this.spawned = true;
	}
	
	/**
	 * Destory the NPC
	 */
	public void destroy() {
		PacketPlayOutEntityDestroy packetPlayOutEntityDestroy = new PacketPlayOutEntityDestroy(new int[]{ entityID });
		
		PacketPlayOutPlayerInfo packetPlayOutPlayerInfo = new PacketPlayOutPlayerInfo();
		PacketPlayOutPlayerInfo.PlayerInfoData playerInfoData = packetPlayOutPlayerInfo.new PlayerInfoData(gameprofile, 1, EnumGamemode.NOT_SET, CraftChatMessage.fromString(gameprofile.getName())[0]);
		@SuppressWarnings("unchecked")
		List<PacketPlayOutPlayerInfo.PlayerInfoData> players = (List<PacketPlayOutPlayerInfo.PlayerInfoData>) getValue(packetPlayOutPlayerInfo, "b");
		players.add(playerInfoData);
		
		setValue(packetPlayOutPlayerInfo, "a", PacketPlayOutPlayerInfo.EnumPlayerInfoAction.REMOVE_PLAYER);
		setValue(packetPlayOutPlayerInfo, "b", players);
		
		sendPacket(packetPlayOutPlayerInfo);
		sendPacket(packetPlayOutEntityDestroy);
		spawned = false;
	}
	
	/**
	 * Teleport the NPC
	 * @param location
	 */
	public void teleport(Location location) {
		PacketPlayOutEntityTeleport packet = new PacketPlayOutEntityTeleport();
		setValue(packet, "a", entityID);
		setValue(packet, "b", getFixLocation(location.getX()));
		setValue(packet, "c", getFixLocation(location.getY()));
		setValue(packet, "d", getFixLocation(location.getZ()));

		sendPacket(packet);
		
		this.location = location;
	}
	
	/**
	 * Play a animation
	 * @param id
	 */
	public void animation(int id) {
		PacketPlayOutAnimation packet = new PacketPlayOutAnimation();
		setValue(packet, "a", entityID);
		setValue(packet, "b", (byte)id);
		sendPacket(packet);
	}
	
	public int getFixLocation(double pos) {
		return MathHelper.floor(pos * 32.0D);
	}
	
	public void setValue(Object object, String name, Object value) {
		try{
			Field field = object.getClass().getDeclaredField(name);
			field.setAccessible(true);
			field.set(object, value);
		}catch(Exception e){ }
	}
	
	public Object getValue(Object object, String name) {
		try{
			Field field = object.getClass().getDeclaredField(name);
			field.setAccessible(true);
			return field.get(object);
		}catch(Exception e){ }
		return null;
	}
	
	public void sendPacket(Packet<?> packet) {
		((CraftPlayer) target).getHandle().playerConnection.sendPacket(packet);
	}
}