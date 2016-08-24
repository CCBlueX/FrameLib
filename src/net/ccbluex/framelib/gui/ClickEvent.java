/**
 * 
 */
package net.ccbluex.framelib.gui;

import org.bukkit.entity.HumanEntity;

/**
 * @author Izuna
 *
 */
public interface ClickEvent {
	
	/**
	 * @param humanEntity
	 * @param guiItem
	 */
	public void onClick(HumanEntity humanEntity, GUIItem guiItem);
}