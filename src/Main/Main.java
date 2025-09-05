
package Main;

import config.config;
import java.util.Scanner;


public class Main {
    
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         
          config conf = new config();
    
         
         int age;
         String nm, gen;
         
         System.out.println("Enter name: ");
         nm = sc.next();
         System.out.println("Enter age: ");
         age = sc.nextInt();
         System.out.println("Enter gender: ");
         gen = sc.next();
         
         String sql = "INSERT INTO test_tbl (test_name, test_age, test_gender)VALUES(?, ?, ?)";
         conf.addRecord(sql, nm, age, gen );
         
                 
                 }           
}
