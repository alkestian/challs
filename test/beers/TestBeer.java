package beers;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TestBeer {
	String beerName1, beerName2, beerName3;
	String beerType1, beerType2, beerType3;
	String country1, country2, country3;
	double abv1, abv2, abv3;
	
	Beer beer1, beer2, beer3;

	@BeforeEach
	void setUp() throws Exception {
		beerName1 = "test";
		beerName2 = "test2";
		beerName3 = "test3";
		
		beerType1 = "lager";
		beerType2 = "IPA";
		beerType3 = "stout";
		
		country1 = "Ireland";
		country2 = "UK";
		country3 = "Germany";
		
		abv1 = 5.0;
		abv2 = 4.2;
		abv3 = 6.2;
		
		beer1 = new Beer(beerName1, beerType1, country1, abv1);
		beer2 = new Beer(beerName2, beerType2, country2, abv2);
	}

	@Test
	void testBeerConstructor() {
		beer3 = new Beer(beerName3, beerType3, country3, abv3);
		assertEquals(beerName3, beer3.getBeerName());
		assertEquals(beerType3, beer3.getBeerStyle());
		assertEquals(country3, beer3.getCountry());
		assertEquals(abv3, beer3.getAbv());
	}

	@Test
	void testGetBeerName() {
		fail("Not yet implemented");
	}

	@Test
	void testSetBeerName() {
		fail("Not yet implemented");
	}

	@Test
	void testGetBeerStyle() {
		fail("Not yet implemented");
	}

	@Test
	void testSetBeerStyle() {
		fail("Not yet implemented");
	}

	@Test
	void testGetCountry() {
		fail("Not yet implemented");
	}

	@Test
	void testSetCountry() {
		fail("Not yet implemented");
	}

	@Test
	void testGetAbv() {
		fail("Not yet implemented");
	}

	@Test
	void testSetAbv() {
		fail("Not yet implemented");
	}

}
