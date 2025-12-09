package librarycentre_package;

import static org.junit.jupiter.api.Assertions.*;

public class WestminsterLibraryManagerTest {



    @org.junit.jupiter.api.Test
    public void testaddItemToList() {
        //limit = 2 assuming
        WestminsterLibraryManager manager = new WestminsterLibraryManager(2);

        Book book = new Book("Test Book","123456");

        //testing
        manager.addItemToList(book);

        //verifying
        assertEquals(1, manager.itemList.size());
        assertTrue(manager.itemList.contains(book));
    }

}