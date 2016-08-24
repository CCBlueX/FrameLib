/**
 * 
 */
package net.ccbluex.framelib.utils.fakePlayer;

import java.util.UUID;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import com.mojang.authlib.GameProfile;

/**
 * @author Izuna
 *
 */
public abstract class FakePlayer {
	
	protected int entityID;
	protected GameProfile gameprofile;
	protected Player target;
	protected boolean spawned;
	protected boolean invisible;
	protected Location location;
	
	/**
	 * 
	 */
	public FakePlayer(String name, Player target) {
		entityID = FakePlayerHelper.generateEntityID();
		gameprofile = new GameProfile(UUID.randomUUID(), name);
		this.target = target;
	}
	
	/**
	 * Spawn the FakePlayer
	 * @param location
	 */
	public abstract void spawn(Location location);
	
	/**
	 * Destory the FakePlayer
	 */
	public abstract void destroy();
	
	/**
	 * Respawn the FakePlayer
	 */
	public void respawn() {
		destroy();
		spawn(location);
	}
	
	/**
	 * Teleport the FakePlayer
	 * @param location
	 */
	public abstract void teleport(Location location);
	
	/**
	 * Play a animation
	 * @param id
	 */
	public abstract void animation(int id);
	
	/**
	 * @return the name
	 */
	public String getName() {
		return gameprofile.getName();
	}
	
	/**
	 * @return the entityID
	 */
	public int getEntityID() {
		return entityID;
	}
	
	/**
	 * @return the target
	 */
	public Player getTarget() {
		return target;
	}
	
	/**
	 * @return the spawned
	 */
	public boolean isSpawned() {
		return spawned;
	}
	
	/**
	 * @param invisible the invisible to set
	 */
	public void setInvisible(boolean invisible) {
		this.invisible = invisible;
		if(isSpawned())
			respawn();
	}
	
	/**
	 * @return the invisible
	 */
	public boolean isInvisible() {
		return invisible;
	}
}