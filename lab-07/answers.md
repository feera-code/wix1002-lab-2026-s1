Question 1 

import java.io.*;
import java.util.Scanner;

public class CourseSearch {
    public static void main(String[] args) {
        String[][] courses = {
            {"WXES1116", "Programming I"},
            {"WXES1115", "Data Structure"},
            {"WXES1110", "Operating System"},
            {"WXES1112", "Computing Mathematics I"}
        };

        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            for (int i = 0; i < courses.length; i++) {
                out.writeUTF(courses[i][0]);
                out.writeUTF(courses[i][1]);
            }
            out.close();
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter course code: ");
        String searchCode = keyboard.nextLine();

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("coursename.dat"));
            boolean found = false;
            try {
                while (true) {
                    String code = in.readUTF();
                    String name = in.readUTF();
                    if (code.equalsIgnoreCase(searchCode)) {
                        System.out.println("Course Name: " + name);
                        found = true;
                    }
                }
            } catch (EOFException e) {
                // End of file
            }
            if (!found) {
                System.out.println("Course code not found.");
            }
            in.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}

Question 2

import java.util.Scanner;
import java.net.URL;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;

public class ReadWebPage {
    public static void main(String[] args) {
        try {
            URL u = new URL("http://www.fsktm.um.edu.my");
            URLConnection cnn = u.openConnection();
            InputStream stream = cnn.getInputStream();
            Scanner in = new Scanner(stream);
            PrintWriter out = new PrintWriter(new FileOutputStream("index.htm"));

            while (in.hasNextLine()) {
                out.println(in.nextLine());
            }

            in.close();
            out.close();
        } catch (IOException e) {
            System.out.println("IO Error:" + e.getMessage());
        }
    }
}

Question 3

Scanner in = new Scanner(new FileInputStream("input.txt"));
PrintWriter out = new PrintWriter(new FileOutputStream("reverse.txt"));

while (in.hasNextLine()) {
    String line = in.nextLine();
    String reversed = "";
    for (int i = line.length() - 1; i >= 0; i--) {
        reversed += line.charAt(i);
    }
    out.println(reversed);
}

in.close();
out.close();

Question 4 

import java.io.*;
import java.util.Scanner;

public class FileCounter {
    public static void main(String[] args) {
        int chars = 0;
        int words = 0;
        int lines = 0;

        try {
            Scanner in = new Scanner(new FileInputStream("input.txt"));
            while (in.hasNextLine()) {
                String line = in.nextLine();
                lines++;
                chars += line.length();
                if (!line.isEmpty()) {
                    words += line.split(" ").length;
                }
            }
            in.close();

            System.out.println("Characters: " + chars);
            System.out.println("Words: " + words);
            System.out.println("Lines: " + lines);
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}

Question 5 

import java.io.*;

public class ReadPerson {
    public static void main(String[] args) {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("person.dat"));
            int n = in.readInt();

            String[] names = new String[n];
            int[] ages = new int[n];
            char[] genders = new char[n];

            for (int i = 0; i < n; i++) {
                names[i] = in.readUTF();
                ages[i] = in.readInt();
                genders[i] = in.readChar();
            }
            in.close();

            // Bubble sort by name ascending
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - 1 - i; j++) {
                    if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                        String tempName = names[j];
                        names[j] = names[j + 1];
                        names[j + 1] = tempName;

                        int tempAge = ages[j];
                        ages[j] = ages[j + 1];
                        ages[j + 1] = tempAge;

                        char tempGender = genders[j];
                        genders[j] = genders[j + 1];
                        genders[j + 1] = tempGender;
                    }
                }
            }

            for (int i = 0; i < n; i++) {
                String genderText = (genders[i] == 'M') ? "Male" : "Female";
                System.out.println("Name: " + names[i] + ", Age: " + ages[i] + ", Gender: " + genderText);
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}

Question 6 

import java.io.*;
import java.util.Scanner;

public class MergeOrder {
    public static void main(String[] args) {
        try {
            // Count lines in product.txt first
            Scanner countScanner = new Scanner(new FileInputStream("product.txt"));
            int productCount = 0;
            while (countScanner.hasNextLine()) {
                if (!countScanner.nextLine().trim().isEmpty()) {
                    productCount++;
                }
            }
            countScanner.close();

            String[] prodIDs = new String[productCount];
            String[] prodNames = new String[productCount];
            double[] prodPrices = new double[productCount];

            // Read product.txt
            Scanner prodIn = new Scanner(new FileInputStream("product.txt"));
            int index = 0;
            while (prodIn.hasNextLine()) {
                String line = prodIn.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    prodIDs[index] = parts[0].trim();
                    prodNames[index] = parts[1].trim();
                    prodPrices[index] = Double.parseDouble(parts[2].trim());
                    index++;
                }
            }
            prodIn.close();

            // Print header
            System.out.printf("%-12s %-25s %-10s %-15s %-10s\n", "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");

            // Read order.txt and match ProductID
            Scanner orderIn = new Scanner(new FileInputStream("order.txt"));
            while (orderIn.hasNextLine()) {
                String line = orderIn.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    String orderProdID = parts[1].trim();
                    int quantity = Integer.parseInt(parts[2].trim());

                    for (int i = 0; i < productCount; i++) {
                        if (prodIDs[i].equals(orderProdID)) {
                            double total = quantity * prodPrices[i];
                            System.out.printf("%-12s %-25s %-10d %-15.2f %-10.2f\n", prodIDs[i], prodNames[i], quantity, prodPrices[i], total);
                            break;
                        }
                    }
                }
            }
            orderIn.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }
}

