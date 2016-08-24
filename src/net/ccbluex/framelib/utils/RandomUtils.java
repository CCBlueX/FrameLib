/**
 * 
 */
package net.ccbluex.framelib.utils;

import java.util.Random;

/**
 * @author Izuna
 *
 */
public class RandomUtils extends Random {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	static String AB = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	
	/**
	 * Generate a random String
	 * @param lenght
	 * @return
	 */
	public String randomString(int lenght) {
		StringBuilder sb = new StringBuilder(lenght);
		for(int i = 0; i < lenght; i++)
			sb.append(AB.charAt(new RandomUtils().nextInt(AB.length())));
		return sb.toString();
	}
}