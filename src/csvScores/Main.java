package csvScores;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class Main {

	public static void main(String[] args) {
		File file = new File("src/csvScores/Scores-1.csv");
		System.out.println(file.getAbsolutePath());
		if (!file.exists()) {
			System.out.println("File not found");
		} else {
			try {
				FileReader fileReader = new FileReader(file);
				BufferedReader buf = new BufferedReader(fileReader);
				String line = buf.readLine();
				line = buf.readLine();
				while (line != null) {
					String[] fields = line.split(",");
					System.out.println(outputLine(fields));
					line = buf.readLine();
				}
			} catch (Exception e) {
				System.out.println("Out of lines!");
			}
		}

	}
	
	public static String outputLine(String[] fields) {
		StringBuilder output = new StringBuilder();
		output.append(fields[0]).append(" ").append(fields[1]);
	    output.append(" : ");
	    output.append(fields[2]).append(" ").append(fields[3]);
	    output.append(" ----> ");

		int score1 = Integer.parseInt(fields[1].trim());
        int score2 = Integer.parseInt(fields[3].trim());

        if (score1 > score2) {
            output.append("The winner is ").append(fields[0]);
        } else if (score1 < score2) {
            output.append("The winner is ").append(fields[2]);
        } else {
            output.append("The game is a draw!");
        }
		
		return output.toString();
	}

}
