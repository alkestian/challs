package eurosFileRead;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Main {

	public static void main(String[] args) {
		File file = new File("src/eurosFileRead/ECWinners-1.txt");
		try {
			ArrayList<String> winningTeams = new ArrayList<String>();
			FileReader fileRead = new FileReader(file);
			BufferedReader buf = new BufferedReader(fileRead);
			String line = buf.readLine();
			int year = 1956;
			while (line != null) {
				String team = line.trim();
				System.out.printf("%d : %s\n", year, team);
				winningTeams.add(team);
				year++;
				line = buf.readLine();
			}
			Set<String> winningSet = new HashSet<String>(winningTeams);
			System.out.println(winningSet);
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}

}
