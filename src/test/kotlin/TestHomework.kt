package lessons.lesson30.homeworks

import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class InventoryManagerTest() {
    private val im = InventoryManager(10)

    @Test
    fun testReturnZeroWhenNoItems() {
        assertEquals(0, im.getItemCount("2"))
    }

    @Test
    fun testGetItemCountItemsReturnThree(){
        im.addItem("cat", 3)
        assertEquals(3, im.getItemCount("cat"))
    }
    @Test
    fun testAddItem(){
        im.addItem("bag", 5)
        assertEquals(5, im.getItemCount("bag"))
    }

    @Test
    fun testAddDifferentItems(){
        im.addItem("cat", 3)
        im.addItem( "dog", 1)
        assertEquals(1, im.getItemCount("dog"))
    }

    @Test
    fun testRemoveItemPart(){
        im.addItem("cat", 3)
        im.addItem( "dog", 1)
        assertTrue(im.removeItem("cat", 1))
    }

    @Test
    fun testRemoveItemFalseNoQuantity(){
        im.addItem("cat", 3)
        im.addItem( "dog", 1)
        assertFalse(im.removeItem("cat", 4))
    }

    @Test
    fun testRemoveItemFalseNoItem(){
        im.addItem("cat", 3)
        im.addItem( "dog", 1)
        assertFalse(im.removeItem("bag", 1))
    }

    @Test
    fun testAddItemQuantityException() {
        im.addItem("cat", 3)
        assertThrows(IllegalStateException::class.java) {
            im.addItem("racoon", 8)
        }

    }

    @Test
    fun testRemoveAllItemTrue(){
        im.addItem("cat", 3)
        assertTrue(im.removeItem("cat", 3))
    }

    @Test
    fun testRemovedItemCountsZero(){
        im.addItem("cat", 3)
        im.removeItem("cat", 3)
        assertEquals(0, im.getItemCount("cat"))
    }
}