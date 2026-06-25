package com.mygdx.tilegame.inventory;

/**
 * Inventory class to store array of items. Has all the functionalities
 * of a normal inventory such as adding, removing, and getting items.
 *
 * @author Kevin Zhu u7338066
 */
public class Inventory {
    // Inventory dimensions
    public static final int NUM_SLOTS = 24;
    public Item[] items;

    public Inventory() {
        items = new Item[NUM_SLOTS];
    }

    /**
     * Get wearing weapon
     */
    public Item getWearingWeapon() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].equipped && items[i].type == 1) {
                return items[i];
            }
        }
        return null;
    }

    /**
     * Get wearing Helmet
     */
    public Item getWearingHelmet() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].equipped && items[i].type == 2) {
                return items[i];
            }
        }
        return null;
    }

    /**
     * Get wearing Armor
     */
    public Item getWearingArmor() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].equipped && items[i].type == 3) {
                return items[i];
            }
        }
        return null;
    }

    /**
     * Get wearing Gloves
     */
    public Item getWearingGloves() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].equipped && items[i].type == 4) {
                return items[i];
            }
        }
        return null;
    }

    /**
     * Get wearing Shoes
     */
    public Item getWearingShoes() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].equipped && items[i].type == 5) {
                return items[i];
            }
        }
        return null;
    }

    /**
     * Selected item in the inventory change
     */
    public void selectedItemChange(){
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].selected) {
                items[i].selected = false;
            }
        }
    }

    /**
     * use selected item in the inventory
     */
    public void useSelectedItem() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].selected) {
                if (items[i].type == 0) {
                    items[i] = null;
                }
                else {
                    // Clear every other equipped item
                    for (int j = 0; j < NUM_SLOTS; j++) {
                        if (items[j] != null && items[j].equipped && items[j].type == items[i].type) {
                            items[j].equipped = false;
                        }
                    }
                    items[i].equipped = true;
                }
            }
        }
    }

    /**
     * Remove selected item from the inventory
     */
    public void throwSelectedItems() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].selected) {
                items[i] = null;
            }
        }
    }

    /**
     * Returns the index of the first empty slot in the inventory
     * Returns -1 if there are no free slots
     *
     * @return index of first free slot
     */
    public int getFirstFreeSlotIndex() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] == null) return i;
        }
        return -1;
    }

    /**
     * Returns the item of selected slot
     *
     * @return item of selected slot
     */
    public Item getSelectedItem() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].selected) return items[i];
        }
        return null;
    }

    /**
     * Returns the Item in the inventory at a given index
     * but does not remove the item from the inventory
     *
     * @param index
     * @return item at index
     */
    public Item getItem(int index) {
        return items[index];
    }

    /**
     * Returns whether or not a slot at an index is empty
     *
     * @param index
     * @return true if slot is empty
     */
    public boolean isFreeSlot(int index) {
        return items[index] == null;
    }

    /**
     * Adds an Item to the inventory that is placed in the first available slot
     * Returns false if item cannot be added
     *
     * @param item
     * @return true if item was added
     */
    public boolean addItem(Item item) {
        int i = getFirstFreeSlotIndex();
        if (i != -1) {
            items[i] = item;
            item.index = i;
            return true;
        }
        return false;
    }

    /**
     * Removes an Item from the inventory at a given index
     * Returns the Item that was removed
     *
     * @param index
     * @return item that was removed
     */
    public Item removeItem(int index) {
        Item ret = null;
        if (items[index] != null) {
            ret = items[index];
            items[index] = null;
            return ret;
        }
        return null;
    }

    /**
     * Adds an Item at a specific index
     * Returns false if item cannot be added
     *
     * @param item
     * @param index
     * @return true if item was added
     */
    public boolean addItemAtIndex(Item item, int index) {
        if (isFreeSlot(index)) {
            items[index] = item;
            item.index = index;
            return true;
        }
        return false;
    }

    /**
     * Removes an Item from the inventory and returns the Item
     *
     * @param index
     * @return item that was removed
     */
    public Item takeItem(int index) {
        Item ret = null;
        if (items[index] != null) {
            ret = items[index];
            items[index] = null;
            return ret;
        }
        return null;
    }

    /**
     * Returns whether or not the inventory is full
     *
     * @return true if inventory is full
     */
    public boolean isFull() {
        return getFirstFreeSlotIndex() == -1;
    }

    /**
     * Returns the number of items in the inventory (including empty slots between items)
     *
     * @return number of items in inventory
     */
    public int getNumItems() {
        return items.length;
    }

    /**
     * Returns the number of items in the inventory of a specific type
     *
     * @param type
     * @return number of items of type
     */
    public int getNumItemsOfType(int type) {
        int count = 0;
        for (int i = 0; i < NUM_SLOTS; i++) {
            if (items[i] != null && items[i].type == type) count++;
        }
        return count;
    }

    /**
     * Clears the inventory
     */
    public void clear() {
        for (int i = 0; i < NUM_SLOTS; i++) {
            items[i] = null;
        }
    }
}
