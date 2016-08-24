/**
 * 
 */
package net.ccbluex.framelib;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * @author Izuna
 *
 */
public class FrameLib extends JavaPlugin {
	
	public static FrameLib frameLib;
	public static String SERVERVERSION;
	
	@Override
	public void onEnable() {
		frameLib = this;
		
		System.out.println("[FrameLib] The plugin is in loading.");
		/* Is Spigot 1.10_R1? */
		SERVERVERSION = Bukkit.getServer().getClass().getPackage().getName().replace(".", ",").split(",")[3];
		if(SERVERVERSION.equalsIgnoreCase("v1_10_R1")) {
			Bukkit.getPluginManager().disablePlugin(Bukkit.getPluginManager().getPlugin("FrameLib"));
			System.err.println("[FrameLib] The Plugin was not successfully loaded!");
			System.out.println("[FrameLib] Use v1_10_R1");
		}
		
		if(Bukkit.getPluginManager().isPluginEnabled(this)) {
			System.out.println("[FrameLib] The Plugin was successfully loaded!");
		}
	}

	@Override
	public void onDisable() {
		if(Bukkit.getPluginManager().isPluginEnabled(this)) {
			System.out.println("[FrameLib] The plugin was disabled!");
			System.out.println("[FrameLib] Thanks for using!");
		}
	}
}