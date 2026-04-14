package csvSongs;

public class Song {
	private String title;
	private String artist;
	private int peak;

	public Song(String title, String artist, int peak) {
		this.title = title;
		this.artist = artist;
		this.peak = peak;
	}
	
	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getArtist() {
		return artist;
	}

	public void setArtist(String artist) {
		this.artist = artist;
	}

	public int getPeak() {
		return peak;
	}

	public void setPeak(int peak) {
		this.peak = peak;
	}

	@Override
	public String toString() {
		return String.format("The song %s by artist %s, peaked at %d in the charts.", title, artist, peak);
	}
	
}
