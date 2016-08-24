/**
 * 
 */
package net.ccbluex.framelib.message;

import org.bukkit.ChatColor;

/**
 * @author Izuna
 *
 */
public class Message {

	private String message;
	
	/**
	 * 
	 */
	public Message(String message) {
		this.message = message;
	}
	
	/**
	 * @return the message
	 */
	public String getMessage(boolean translateColorCodes, TextReplacement... textReplacements) {
		String output = message;
		for(TextReplacement format : textReplacements)
			output = output.replace(format.getKey(), format.getOutput());
		return translateColorCodes ? ChatColor.translateAlternateColorCodes('&', output) : output;
	}
}