package tests;

import com.mygdx.tilegame.inventory.Inventory;
import com.mygdx.tilegame.inventory.Item;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class InventoryTest {
    private Inventory inventory;

    @Before
    public void setUp() {
        inventory = new Inventory();
    }

    // Test to ensure an item can be added to the inventory
    @Test
    public void testAddItem() {
        Item item = new Item();
        assertTrue(inventory.addItem(item));
    }

    // Test to check if the inventory is full after adding items to all slots
    @Test
    public void testInventoryIsFull() {
        for (int i = 0; i < Inventory.NUM_SLOTS; i++) {
            inventory.addItem(new Item());
        }
        assertTrue(inventory.isFull());
    }

    // Test to ensure an item can be removed from the inventory
    @Test
    public void testRemoveItem() {
        Item item = new Item();
        inventory.addItem(item);
        assertNotNull(inventory.removeItem(0));
    }

    // Test to ensure removing an item from an empty slot returns null
    @Test
    public void testRemoveItemFromEmptySlot() {
        assertNull(inventory.removeItem(0));
    }

    // Test to ensure an item can be added at a specific index in the inventory
    @Test
    public void testAddItemAtSpecificIndex() {
        Item item = new Item();
        assertTrue(inventory.addItemAtIndex(item, 5));
        assertEquals(item, inventory.getItem(5));
    }

    // Test to ensure an item cannot be added to an occupied slot
    @Test
    public void testAddItemToOccupiedSlot() {
        Item item1 = new Item();
        Item item2 = new Item();
        inventory.addItemAtIndex(item1, 5);
        assertFalse(inventory.addItemAtIndex(item2, 5));
    }

    // Test to ensure an item can be taken from the inventory
    @Test
    public void testTakeItem() {
        Item item = new Item();
        inventory.addItem(item);
        assertEquals(item, inventory.takeItem(0));
        assertNull(inventory.getItem(0));
    }

    // Test to count the number of items of a specific type in the inventory
    @Test
    public void testGetNumItemsOfType() {
        for (int i = 0; i < 5; i++) {
            Item item = new Item();
            item.type = 1;
            inventory.addItem(item);
        }
        for (int i = 0; i < 3; i++) {
            Item item = new Item();
            item.type = 2;
            inventory.addItem(item);
        }
        assertEquals(5, inventory.getNumItemsOfType(1));
        assertEquals(3, inventory.getNumItemsOfType(2));
    }

    // Test to get the equipped weapon from the inventory
    @Test
    public void testGetWearingWeapon() {
        assertNull(inventory.getWearingWeapon());
        Item weapon = new Item();
        weapon.type = 1;
        weapon.equipped = true;
        inventory.addItem(weapon);
        assertEquals(weapon, inventory.getWearingWeapon());
    }

// ... [Similar comments for the other "getWearing" tests]

    // Test to ensure the selected item status changes correctly
    @Test
    public void testSelectedItemChange() {
        Item item1 = new Item();
        item1.selected = true;
        inventory.addItem(item1);
        Item item2 = new Item();
        item2.selected = true;
        inventory.addItem(item2);
        inventory.selectedItemChange();
        assertFalse(item1.selected);
        assertFalse(item2.selected);
    }

    // Test to ensure the selected item can be used
    @Test
    public void testUseSelectedItem() {
        Item consumable = new Item();
        consumable.type = 0;
        consumable.selected = true;
        inventory.addItem(consumable);
        inventory.useSelectedItem();
        assertNull(inventory.getSelectedItem());
    }

    // Test to ensure the selected items can be thrown away
    @Test
    public void testThrowSelectedItems() {
        Item item = new Item();
        item.selected = true;
        inventory.addItem(item);
        inventory.throwSelectedItems();
        assertNull(inventory.getSelectedItem());
    }

    // Test to check if a slot is free in the inventory
    @Test
    public void testIsFreeSlot() {
        assertTrue(inventory.isFreeSlot(0));
        inventory.addItem(new Item());
        assertFalse(inventory.isFreeSlot(0));
    }

    // Test to get the selected item from the inventory
    @Test
    public void testGetSelectedItem() {
        assertNull(inventory.getSelectedItem());
        Item item = new Item();
        item.selected = true;
        inventory.addItem(item);
        assertEquals(item, inventory.getSelectedItem());
    }
    // Test to ensure that the inventory can be cleared of all items
    @Test
    public void testClearInventory() {
        inventory.addItem(new Item());
        inventory.addItem(new Item());
        inventory.clear();
        for (int i = 0; i < Inventory.NUM_SLOTS; i++) {
            assertNull(inventory.getItem(i));
        }
    }

    // Test to ensure that the number of items in the inventory is correctly counted
    @Test
    public void testGetNumItems() {
        for (int i = 0; i < 10; i++) {
            inventory.addItem(new Item());
        }
        assertEquals(24, inventory.getNumItems());
    }

    // Test to ensure that an item can be added to a full inventory returns false
    @Test
    public void testAddItemToFullInventory() {
        for (int i = 0; i < Inventory.NUM_SLOTS; i++) {
            inventory.addItem(new Item());
        }
        assertFalse(inventory.addItem(new Item()));
    }

    // Test to ensure that the first free slot in the inventory can be correctly identified
    @Test
    public void testGetFirstFreeSlotIndex() {
        for (int i = 0; i < 10; i++) {
            inventory.addItem(new Item());
        }
        assertEquals(10, inventory.getFirstFreeSlotIndex());
    }

    // Test to ensure that an item can be removed from the inventory and returned
    @Test
    public void testTakeItemFromEmptySlot() {
        assertNull(inventory.takeItem(0));
    }

    // Test to ensure that adding an item at an out-of-bounds index returns false
    @Test(expected = ArrayIndexOutOfBoundsException.class)
    public void testAddItemAtIndexOutOfBounds() {
        Item item = new Item();
        inventory.addItemAtIndex(item, Inventory.NUM_SLOTS + 1);
    }

    // Test to ensure that the inventory correctly identifies when it's not full
    @Test
    public void testInventoryIsNotFull() {
        for (int i = 0; i < Inventory.NUM_SLOTS - 1; i++) {
            inventory.addItem(new Item());
        }
        assertFalse(inventory.isFull());
    }


}
