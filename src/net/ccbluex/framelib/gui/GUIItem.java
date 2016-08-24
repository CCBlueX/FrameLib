/**
 * 
 */
package net.ccbluex.framelib.gui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.Listener;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import net.ccbluex.framelib.FrameLib;

/**
 * @author Izuna
 *
 */
public class GUIItem implements Listener {
	
	private String displayName;
	private int slot;
	private ItemStack itemStack;
	
	private Collection<ClickEvent> clickEvents = new ArrayList<ClickEvent>();

	public GUIItem(String displayName, List<String> lore, Material material, int ammount, int slot) {
		this.displayName = displayName;
		this.slot = slot;
		this.itemStack = new ItemStack(material);
		this.itemStack.setAmount(ammount);
		
		ItemMeta itemMeta = this.itemStack.getItemMeta();
		itemMeta.setDisplayName(displayName);
		itemMeta.setLore(lore);
		this.itemStack.setItemMeta(itemMeta);
		
		Bukkit.getPluginManager().registerEvents(this, FrameLib.frameLib);
	}
	
	/**
	 * @param name
	 */
	public void setName(String name) {
		this.displayName = name;
		
		ItemMeta meta = this.itemStack.getItemMeta();
		meta.setDisplayName(name);
		this.itemStack.setItemMeta(meta);
	}
	
	/**
	 * @return
	 */
	public String getName() {
		return displayName;
	}
	
	/**
	 * @return the slot
	 */
	public int getSlot() {
		return slot;
	}
	
	/**
	 * @param slot the slot to set
	 */
	public void setSlot(int slot) {
		this.slot = slot;
	}
	
	/**
	 * @param itemStack the itemStack to set
	 */
	public void setItemStack(ItemStack itemStack) {
		this.itemStack = itemStack;
	}
	
	/**
	 * @return the itemStack
	 */
	public ItemStack getItemStack() {
		return itemStack;
	}
	
	/**
	 * Add a clickEvent
	 * @param clickEvent
	 */
	public void addClickEvent(ClickEvent clickEvent) {
		getClickevents().add(clickEvent);
	}
	
	/**
	 * Remove a clickEvent
	 * @param clickEvent
	 */
	public void removeClickEvent(ClickEvent clickEvent) {
		getClickevents().remove(clickEvent);
	}

	/**
	 * @return the clickevents
	 */
	public Collection<ClickEvent> getClickevents() {
		return this.clickEvents;
	}
}