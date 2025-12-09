
package librarycentre_package;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class WestminsterLibraryManager implements LibraryManager {
    
    // ArrayLists
    public ArrayList<Item> itemList;
    public int item_limit;
    
    public WestminsterLibraryManager(int maxItemNumber){
        itemList = new ArrayList<Item>();
        item_limit = maxItemNumber;
    }

    @Override
    public boolean runMenu() {
        boolean exit = false; // Exit flag
        
        // Run console menu
        System.out.println("\n-- WESTMINSTER LIBRARY MANAGER CONSOLE MENU--");
        
        System.out.println("To save and exit, press 0");
        
        System.out.println("To Add a new item, press 1");
        
        System.out.println("To Display the list of item press 2");
        
        System.out.println("To Open GUI, press 3");

        //question 2.7
        System.out.println("To Edit title , press 4");
        
        

        // Switch based on selected option
        Scanner s = new Scanner(System.in);
        int choice;
        choice = s.nextInt();

        
        switch(choice){
            
             // Exit
            case 0:
                exit = true;
                break;
            
            // Add staff member
            case 1:
                this.addItem();
                break;
            // Print staff members
            case 2:
                this.displayItems();
                break;
            
            // GUI
            case 3:
                this.runGUI();
                break;

            case 4:
                this.editTitleItem();
                break;
           
        }
        
        return exit;
    }

    @Override
    public void addItem() {
        Scanner s = new Scanner (System.in);
        
        if(itemList.size() < item_limit){
            System.out.println("Press 1 if you want to add a Book");
            System.out.println("Press 2 if you want to add a DVD");
            
            int choiceItem = s.nextInt();
            s.nextLine();
            
            //common questions
            System.out.println("Enter the Title");
            String title = s.nextLine();
            
            System.out.println("Enetr the ISBN");
            String isbn = s.nextLine();
            
            System.out.println("Enter the publication year ");
            int year = s.nextInt();
            s.nextLine();
            
            // check if the item is a book or a dvd
            switch(choiceItem){
                case 1:
                    // it is a book
                    System.out.println("Enter the author's name");
                    String author = s.nextLine();
                    
                    // create a new book and add to the list
                    Book book = new Book(title, isbn);
                    book.setAuthor(author);
                    book.setPublicationYear(year);
                   
                    this.addItemToList(book);
                    
                    break;
                    
                case 2:
                    //it is a dvd
                    System.out.println("Enter the genre");
                    String genre = s.nextLine();

                    System.out.println("Enter the director's name");
                    String director = s.nextLine();
                    
                    // create a new receptionist and add to the list
                    DVD dvd = new DVD(title, isbn);
                    dvd.setGenre(genre);
                    dvd.setDirector(director);
                    dvd.setPublicationYear(year);
                    
                    this.addItemToList(dvd);
                    break;
            }
            
        }
        else {
            System.out.println("No more space in the system");
        }
    }
    
    public void addItemToList(Item item){
        
        //check if there are space avilable
        if(this.itemList.size() < item_limit) {
            itemList.add(item);
        }
        else{
            System.out.println("No more space in teh list");
        }
    }

    @Override
    public void displayItems() {
        
        
        if (!itemList.isEmpty()){
            for(Item item : itemList) {
                // print the type of item and the the description
                if(item instanceof Book)
                    System.out.print("BOOK - ");
                else if (item instanceof DVD)
                    System.out.print("DVD - ");
                else if (item instanceof Magazine)
                    System.out.print("Magazine - ");

                System.out.println(item.toString());
            }
            //question 3.1
            //make a new Array list named Sorted list
            ArrayList<Item> sortedList = new ArrayList<>();

            //using a for loop put all the years into the sorted list
            for (Item itm : itemList){
                sortedList.add((Item) itm);
            }

            //sort the list using collections
            Collections.sort(sortedList);

            for (Item item : sortedList){
                System.out.println(item + "");
            }




        }
        else{
            System.out.println("There are no items in the system.");
        }
    }

    @Override
    public void runGUI() {
        ItemTableGUI table = new ItemTableGUI(itemList);
        table.setVisible(true);
    }

    //question 2.2
    @Override
    public void editTitleItem(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the ISBN : ");
        String ISBNSearch = scanner.nextLine();

        Item foundItem = null;

        //search using for loop
        for (Item itm : itemList) {
            if (itm.getISBN().equals(ISBNSearch)) {
                foundItem = itm;
                break;
            }
            if (foundItem == null){
                System.out.println("no such item");
                return;
            }
        }

        //question 2.4
        System.out.println("Title : " + foundItem.getTitle());
        System.out.println("publication year : " + foundItem.getPublicationYear());

        if (foundItem instanceof Book ){
            System.out.println("this is a book.");
        }
        else {System.out.println("this is a DVD.");}

        //question 2.5
        System.out.println("PLease enter the new title -");
        String newTitle = scanner.nextLine();

        //question 2.6
        foundItem.setTitle(newTitle);

    }
    
}
