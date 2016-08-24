/**
 * 
 */
package net.ccbluex.framelib.gui;

import java.util.ArrayList;
import java.util.Collection;

import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import net.ccbluex.framelib.FrameLib;

/**
 * @author Izuna
 *
 */
public class GUI implements Listener {
	
	private String name;
	private InventoryType inventoryType;
	private int slots;
	private Collection<GUIItem> items = new ArrayList<>();
	private GUIItem airItem;
	private Inventory inventory;
	
	/* Animation: Fill */
	private int fillItem;
	private int fillScheuduler;
	
	/**
	 * Create the GUI.
	 * @param name
	 * @param inventoryType
	 */
	public GUI(String name, InventoryType inventoryType) {
		this.name = name;
		this.inventoryType = inventoryType;
		this.slots = this.inventoryType.getDefaultSize();
		
		Bukkit.getPluginManager().registerEvents(this, FrameLib.frameLib);
	}
	
	/**
	 * Set the name of the gui.
	 * @param name
	 */
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * get the name of the gui.
	 * @return
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Get the max slot number.
	 * @return
	 */
	public int getSlots() {
		return slots;
	}
	
	/**
	 * Add Item to the gui.
	 * @param item
	 */
	public void addItem(GUIItem item) {
		items.add(item);
	}
	
	/**
	 * Remove Item to the gui.
	 * @param item
	 */
	public void removeItem(GUIItem item) {
		items.remove(item);
	}
	
	public GUIItem getItem(int slot) {
		for(GUIItem item : items)
			if(item.getSlot() == slot)
				return item;
		return null;
	}
	/**
	 * Set the airitem.
	 * @param item
	 */
	public void setAirItem(GUIItem item) {
		this.airItem = item;
	}
	
	/**
	 * Remove the airitem from the gui.
	 */
	public void removeAirItem() {
		this.airItem = null;
	}
	
	/**
	 * @return the airItem
	 */
	public GUIItem getAirItem() {
		return airItem;
	}
	
	/**
	 * Build the Inventory.
	 */
	public void build() {
		this.inventory = Bukkit.createInventory(null, inventoryType, name);
		for(GUIItem item : this.items)
			this.inventory.setItem(item.getSlot(), item.getItemStack());
		
		for(int i = 0; i < this.inventory.getSize(); i++) {
			if(airItem == null)
				continue;
			
			ItemStack citem = this.inventory.getItem(i);
			if(citem == null)
				this.inventory.setItem(i, this.airItem.getItemStack());
		}
	}
	
	/**
	 * Open the gui for the player.
	 * @param player
	 * @param guiAnimation
	 */
	public void showGUI(final Player player, GUIAnimation guiAnimation) {
		if(guiAnimation == GUIAnimation.NONE) {
			player.openInventory(this.inventory);
		}else if(guiAnimation == GUIAnimation.FILL) {
			final Inventory animationInventory = Bukkit.createInventory(null, inventoryType, name);
			
			fillItem = 0;
			fillScheuduler = Bukkit.getScheduler().scheduleSyncRepeatingTask(FrameLib.frameLib, new Runnable() {
				
				@Override
				public void run() {
					if(fillItem < slots) {
						animationInventory.setItem(fillItem, inventory.getItem(fillItem));
						player.openInventory(animationInventory);
						fillItem++;
					}else{
						player.openInventory(inventory);
						Bukkit.getScheduler().cancelTask(fillScheuduler);
					}
				}
			}, 0, 1);
		}
	}
	
	@EventHandler
	/**
	 * InvClick Event.
	 * @param e
	 */
	public void onInventoryClick(InventoryClickEvent e) {
		HumanEntity humanEntity = e.getWhoClicked();
		if(e.getCurrentItem() == null)
			return;
		
		for(GUIItem item : items) {
			if(item != null && e.getCurrentItem().equals(item.getItemStack())) {
				e.setCancelled(true);
				for(ClickEvent clickEvent : item.getClickevents())
					clickEvent.onClick(humanEntity, item);
			}
		}
		
		if(airItem != null && e.getCurrentItem().equals(airItem))
			e.setCancelled(true);
	}
}