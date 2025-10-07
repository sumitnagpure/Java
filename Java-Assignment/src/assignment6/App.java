package assignment6;
//import java.io.File;
//import java.io.FileNotFoundException;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Scanner;
//
//public class App {
//		
////	Create IssueBook(File books, Book b) method to issue books 
////	Check the file data to see if book is already issued (isissued = true)
////	if true display message "Book already issued"
////	else change the value of isissued = true and save in the file. 
////	Display message "Booked Issued"
//	
//	static void IssueBook(File books, Book b) throws FileNotFoundException{
//		List<String> updatedLines=new ArrayList<>();
//		boolean found=false;
//		//read the file
//		try (Scanner sc = new Scanner(books)){
//			while (sc.hasNext()) {
//				String line = sc.nextLine();
//				String [] parts = line.split(",");
//				if (Integer.parseInt(parts[0]) == b.getRegno()) {
//                    found = true;
//                    if (Boolean.parseBoolean(parts[2])) {
//                        // Book is already issued
//                        System.out.println("Book already issued.");
//                        return;
//                    } else {
//                        // Change the status to issued and update the list
//                        updatedLines.add(b.getRegno() + "," + b.getTitle() + ",true");
//                        System.out.println("Book Issued.");
//                    }
//                } else {
//                    updatedLines.add(line);
//                }
//			}
//		}
//		catch (FileNotFoundException e) {
//			System.err.println("File not found: " + books.getName());
//			return;
//		}
//		if (!found) {
//			System.out.println("Book not found.");
//			return;
//		}
//		//scan for the book in the file
//		try(PrintWriter writer = new PrintWriter(new FileWriter(books))){
//			for (String line: updatedLines){
//				writer.println(line);
//			}
//		}
//		catch (IOException e) {
//			System.err.println("Error writing to file: "+e.getMessage());
//		}
//	}
//	public static void main(String[] args) throws FileNotFoundException {
//		String file="books.txt";
//		File bookfile = new File(file);
//		Book book1= new Book(4, "Dune", false);
//		Book book2= new Book(5, "1984", false);
//		System.out.println("Trying to issue: "+book1.getTitle());
//		IssueBook(bookfile,book1);
//		System.out.println("\nTrying to issue: "+book2.getTitle());
//		IssueBook(bookfile,book2);
//	}
//}
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        File booksFile = new File("books.txt");

        // Store some initial data in the file
        try (PrintWriter writer = new PrintWriter(new FileWriter(booksFile))) {
            writer.println("101,Normal People,false");
            writer.println("102,Dune,true"); // This book is already issued
            writer.println("103,1984,false");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Create a Book object for the book to be issued
        Book bookToIssue = new Book(103, "1984", false);
        Book alreadyIssuedBook = new Book(102, "Dune", true);

        // Attempt to issue a book that is not issued
        System.out.println("--- Attempting to issue '1984' ---");
        try {
            IssueBook(booksFile, bookToIssue);
        } catch (FileNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- Attempting to issue 'Dune' ---");
        try {
            IssueBook(booksFile, alreadyIssuedBook);
        } catch (FileNotFoundException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    public static void IssueBook(File books, Book b) throws FileNotFoundException { // Declare that the method throws the exception
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;

        try (Scanner scanner = new Scanner(books)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(",");
                if (Integer.parseInt(parts[0]) == b.getRegno()) {
                    found = true;
                    if (Boolean.parseBoolean(parts[2])) {
                        // Book is already issued
                        System.out.println("Book already issued.");
                        return;
                    } else {
                        // Change the status to issued and update the list
                        updatedLines.add(b.getRegno() + "," + b.getTitle() + ",true");
                        System.out.println("Book Issued.");
                    }
                } else {
                    updatedLines.add(line);
                }
            }
        }

        if (!found) {
            System.out.println("Book not found.");
            return;
        }

        // Write the updated data back to the file
        try (PrintWriter writer = new PrintWriter(new FileWriter(books))) {
            for (String line : updatedLines) {
                writer.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }
}