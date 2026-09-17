/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lastinlist;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class LastInList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          String name = JOptionPane.showInputDialog ("Enter a name '@@@' to teminate");
         int count = 0;
         String lastName = name;
      
         while (!(name.equalsIgnoreCase ("@@@")))
         {
            count++;
            if (name.compareToIgnoreCase(lastName)> 0)
            {
               lastName = name;
            } //if
            name = JOptionPane.showInputDialog ("Enter a name '@@@' to teminate");
         } //while
         System.out.println ("The name " + lastName + " is the last name alphabetically, with a total of " + count + " entered.");
    }
    
}
