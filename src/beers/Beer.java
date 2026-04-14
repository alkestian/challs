package beers;

public class Beer {
	private String beerName;
	private String beerStyle;
	private String country;
	private double abv;
	
	/**
	 * @param beerName
	 * @param beerStyle
	 * @param country
	 * @param abv
	 */
	public Beer(String beerName, String beerStyle, String country, double abv) {
		this.setBeerName(beerName);
		this.setBeerStyle(beerStyle);
		this.setCountry(country);
		this.setAbv(abv);
	}

	/**
	 * @return the beerName
	 */
	public String getBeerName() {
		return beerName;
	}

	/**
	 * @param beerName the beerName to set
	 */
	public void setBeerName(String beerName) {
		this.beerName = beerName;
	}

	/**
	 * @return the beerStyle
	 */
	public String getBeerStyle() {
		return beerStyle;
	}

	/**
	 * @param beerStyle the beerStyle to set
	 */
	public void setBeerStyle(String beerStyle) {
		this.beerStyle = beerStyle;
	}

	/**
	 * @return the country
	 */
	public String getCountry() {
		return country;
	}

	/**
	 * @param country the country to set
	 */
	public void setCountry(String country) {
		this.country = country;
	}

	/**
	 * @return the abv
	 */
	public double getAbv() {
		return abv;
	}

	/**
	 * @param abv the abv to set
	 */
	public void setAbv(double abv) {
		this.abv = abv;
	}

	@Override
	public String toString() {
		return "Beer [beerName=" + beerName + ", beerStyle=" + beerStyle + ", country=" + country + ", abv=" + abv
				+ "]";
	}
	

	
}
