package csvSongs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;

public class Reader {

	public static void main(String[] args) {
		ArrayList<Song> songs = new ArrayList<Song>();
		File file = new File("src/csvSongs/songlist-1.csv");
		try {
			FileReader fileReader = new FileReader(file);
			BufferedReader buf = new BufferedReader(fileReader);
			buf.readLine();
			String line = buf.readLine();
			while (line != null) {
				String[] fields = line.split(",");
				String title = fields[0];
				String artist = fields[1];
				int peak = Integer.parseInt(fields[2]);
				Song song = new Song(title, artist, peak);
				songs.add(song);
				line = buf.readLine();
			}
			for (Song song : songs) {
				System.out.println(song.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
