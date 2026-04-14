package stopwatch;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		System.out.println("Try to estimate when 30 seconds is up!\nPress any key to begin, and then press any key to estimate 30 seconds.");
		Scanner scanner = new Scanner(System.in);
		scanner.next();
		Stopwatch stopwatch = new Stopwatch();
		Thread thread = new Thread(stopwatch, "Stopwatch");
		thread.start();
		scanner.next();
		thread.interrupt();
		scanner.close();
	}

}
