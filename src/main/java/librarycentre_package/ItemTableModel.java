
package librarycentre_package;

import java.util.ArrayList;
import javax.swing.table.AbstractTableModel;

public class ItemTableModel extends AbstractTableModel{
    
    
    private String[] columnNames = {"Title", "ISBN", "Year","Type"};
    private ArrayList<Item> itemList; 
    
    public ItemTableModel(ArrayList<Item> itemList){
        this.itemList = itemList;
    }

    @Override
    public int getRowCount() {
        return itemList.size();   
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Object temp = null;
        Item item = (Item) itemList.get(rowIndex);

        if (columnIndex == 0) { 
         temp = itemList.get(rowIndex).getTitle(); 
      } 
        else if (columnIndex == 1) { 
         temp = itemList.get(rowIndex).getISBN(); 
      } 
      else if (columnIndex == 2) { 
         temp = itemList.get(rowIndex).getPublicationYear(); 
      }
      else if (columnIndex == 3) {
            if (item instanceof DVD){
                System.out.println("this is a DVD");
            }
            if (item instanceof Book){
                System.out.println("this is a Book");
            }
            if (item instanceof Magazine){
                System.out.println("this is a Magazine");
            }
        }
        return temp;
        
    }
    
    // needed to show column names in JTable 
   public String getColumnName(int col) { 
      return columnNames[col]; 
   } 
    
}
