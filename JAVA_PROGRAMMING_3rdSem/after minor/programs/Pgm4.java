import java.io.*;
import java.util.*;

public class Pgm4 {
    public static void main(String[] args) throws Exception {
        Hashtable<String, String> table = new Hashtable<>();

        // Load "phone,name" lines from the file
        Scanner sc = new Scanner(new File("contacts.txt"));
        while (sc.hasNextLine()) {
            String[] p = sc.nextLine().split(",");
            table.put(p[0], p[1]);
        }
        sc.close();

        // Display all
        for (String phone : table.keySet())
            System.out.println(phone + " -> " + table.get(phone));

        // Search by phone number
        Scanner in = new Scanner(System.in);
        System.out.print("Enter phone no to search: ");
        String no = in.next();
        System.out.println(table.containsKey(no) ? "Name: " + table.get(no) : "Not found");
    }
}
