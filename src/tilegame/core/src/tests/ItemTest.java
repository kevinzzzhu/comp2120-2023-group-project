package tests;

import com.mygdx.tilegame.inventory.Item;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ItemTest {
    private Item item;

    @Before
    public void setUp() {
        item = new Item(1, "Sword", "A sharp blade.", 10, 5, "sword.png");
    }

    // Test to ensure the copy constructor works correctly
    @Test
    public void testCopyConstructor() {
        Item copiedItem = new Item(item);
        assertEquals(item.getName(), copiedItem.getName());
        assertEquals(item.getDescription(), copiedItem.getDescription());
        assertEquals(item.getDmg(), copiedItem.getDmg());
        assertEquals(item.getDef(), copiedItem.getDef());
        assertEquals(item.getImage(), copiedItem.getImage());
    }

    // Test to ensure the description is returned correctly
    @Test
    public void testGetDescription() {
        assertEquals("A sharp blade.", item.getDescription());
    }

    // Test to ensure the name is returned correctly
    @Test
    public void testGetName() {
        assertEquals("Sword", item.getName());
    }

    // Test to ensure the type is returned correctly
    @Test
    public void testGetType() {
        assertEquals(0, item.getType());
    }

    // Test to ensure the index is returned correctly
    @Test
    public void testGetIndex() {
        assertEquals(1, item.getIndex());
    }

    // Test to ensure the hp is returned correctly
    @Test
    public void testGetHp() {
        assertEquals(0, item.getHp()); // As it's a sword, it should have 0 hp
    }

    // Test to ensure the dmg is returned correctly
    @Test
    public void testGetDmg() {
        assertEquals(10, item.getDmg());
    }

    // Test to ensure the def is returned correctly
    @Test
    public void testGetDef() {
        assertEquals(5, item.getDef());
    }

    // Test to ensure the image is returned correctly
    @Test
    public void testGetImage() {
        assertEquals("sword.png", item.getImage());
    }

    // Test to ensure the selected status is returned correctly
    @Test
    public void testIsSelected() {
        assertFalse(item.isSelected());
    }

    // Test to ensure the equipped status is returned correctly
    @Test
    public void testIsEquipped() {
        assertFalse(item.isEquipped());
    }

    // Test for consumable item constructor
    @Test
    public void testConsumableItemConstructor() {
        Item potion = new Item(2, "Health Potion", "Restores 50 HP.", 50, "potion.png");
        assertEquals("Health Potion", potion.getName());
        assertEquals("Restores 50 HP.", potion.getDescription());
        assertEquals(1, potion.getType());
        assertEquals(50, potion.getHp());
        assertEquals(0, potion.getDmg()); // As it's a potion, it should have 0 dmg
        assertEquals(0, potion.getDef()); // As it's a potion, it should have 0 def
        assertEquals("potion.png", potion.getImage());
    }

    // Test to ensure that the default constructor initializes fields correctly
    @Test
    public void testDefaultConstructor() {
        Item defaultItem = new Item();
        assertNull(defaultItem.getName());
        assertNull(defaultItem.getDescription());
        assertEquals(0, defaultItem.getType());
        assertEquals(0, defaultItem.getHp());
        assertEquals(0, defaultItem.getDmg());
        assertEquals(0, defaultItem.getDef());
        assertNull(defaultItem.getImage());
        assertFalse(defaultItem.isSelected());
        assertFalse(defaultItem.isEquipped());
    }

    // Test to ensure that the copy constructor creates a deep copy
    @Test
    public void testDeepCopyWithCopyConstructor() {
        Item copiedItem = new Item(item);
        copiedItem.name = "Axe";
        copiedItem.description = "A heavy weapon.";
        copiedItem.dmg = 15;
        copiedItem.def = 3;
        copiedItem.image = "axe.png";

        assertNotEquals(item.getName(), copiedItem.getName());
        assertNotEquals(item.getDescription(), copiedItem.getDescription());
        assertNotEquals(item.getDmg(), copiedItem.getDmg());
        assertNotEquals(item.getDef(), copiedItem.getDef());
        assertNotEquals(item.getImage(), copiedItem.getImage());
    }

}
