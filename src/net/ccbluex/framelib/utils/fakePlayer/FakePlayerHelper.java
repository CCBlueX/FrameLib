/**
 * 
 */
package net.ccbluex.framelib.utils.fakePlayer;

import java.util.Random;

import org.bukkit.entity.Player;

import net.ccbluex.framelib.FrameLib;

/**
 * @author Izuna
 *
 */
public class FakePlayerHelper {
	
	public static FakePlayer createFakePlayer(String name, Player target) {
		FakePlayer fakePlayer = null;
		
		if(FrameLib.SERVERVERSION.equalsIgnoreCase("v1_8_R3"))
			fakePlayer = new FakePlayer_1_8_R3(name, target);
		return fakePlayer;
	}
	
	public static boolean isVersionSupported() {
		if(FrameLib.SERVERVERSION.equalsIgnoreCase("v1_8_R3"))
			return true;
		return false;
	}
	
	/**
	 * Generate a EntityID
	 * @return
	 */
	public static int generateEntityID() {
		return new Random().nextInt() + 5000;
	}
}