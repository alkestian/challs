/**
 * 
 */
package beers;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * 
 */
public class Menu {

	private static ArrayList<Beer> beers = new ArrayList<Beer>();

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		readCsvIntoArray();
		displayMenu();

	}

	public static void showAllBeers() {
		for (Beer beer : beers) {
			System.out.println(beer.toString());
		}
	}

	public static void orderByBeerName() {
		Collections.sort(beers, new CompareBeerName());
	}

	public static void readCsvIntoArray() {
		File file = new File("src/beers/beer_data-1.csv");
		try (FileReader fr = new FileReader(file); BufferedReader buf = new BufferedReader(fr);) {
			String line = buf.readLine();
			line = buf.readLine();
			while (line != null) {
				String[] fields = line.trim().split(",");
				beers.add(new Beer(fields[0], fields[1], fields[2], Double.parseDouble(fields[3])));
				line = buf.readLine();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void displayMenu() {
		Scanner sc = new Scanner(System.in);
		int choice;
		do {
			System.out.println("Please select an option:\r\n" + "1. Show all beers\r\n" + "2. Order by name\r\n"
					+ "3. Output to file all beers over 6% alcohol percentage\r\n" + "4. Quit ");
			while (!sc.hasNextInt()) {
				sc.next();
				System.out.println("Invalid choice. Enter one of the listed numbers: ");
			}
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				showAllBeers();
				break;
			case 2:
				orderByBeerName();
				break;
			case 3:
				System.out.println("Writing...");
				writeStrongBeersToFile();
				break;
			default:
			}
		} while (choice != 4);
		sc.close();
	}

	public static void writeStrongBeersToFile() {
		try {
			StringBuilder builder = new StringBuilder();
			FileWriter fw = new FileWriter("src/beers/strong_beers.txt");
			BufferedWriter bw = new BufferedWriter(fw);
			for (Beer beer : beers) {
				if (beer.getAbv() > 6) {
					builder.append(beer.toString() + "\n");
				}
			}
			bw.write(builder.toString());
			System.out.println("Beers written");
			bw.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
