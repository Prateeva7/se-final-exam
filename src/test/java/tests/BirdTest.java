package tests;

import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Bird class.
 */
public class BirdTest {

    /**
     * Tests that a Bird object is created with the correct values.
     */
    @Test
    @DisplayName("Create Bird Test")
    public void createBirdTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 4);

        assertEquals(PetType.BIRD, bird.getPetType());
        assertEquals(AnimalType.DOMESTIC, bird.getAnimalType());
        assertEquals(Breed.ROBIN, bird.getBreed());
        assertEquals(2, bird.getNumberOfLegs());
        assertEquals(4, bird.getPetStoreId());
    }

    /**
     * Tests the domestic bird speaking behavior.
     */
    @Test
    @DisplayName("Domestic Bird Speak Test")
    public void domesticBirdSpeakTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN);

        assertEquals("The bird goes chirp! chirp!", bird.speak());
    }

    /**
     * Tests the wild bird speaking behavior.
     */
    @Test
    @DisplayName("Wild Bird Speak Test")
    public void wildBirdSpeakTest() {
        Bird bird = new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.MALE,
                Breed.HAWK);

        assertEquals("The bird goes squawk! squawk!", bird.speak());
    }

    /**
     * Tests the bird hypoallergenic method.
     */
    @Test
    @DisplayName("Bird Hypoallergenic Test")
    public void birdHypoallergenicTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN);

        assertTrue(bird.birdHypoallergenic().contains("bird"));
    }

    /**
     * Tests changing the number of legs for coverage of setter and getter.
     */
    @Test
    @DisplayName("Bird Number of Legs Setter Test")
    public void birdNumberOfLegsSetterTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN);

        bird.setNumberOfLegs(2);

        assertEquals(2, bird.getNumberOfLegs());
    }

    /**
     * Tests that Bird toString includes bird information.
     */
    @Test
    @DisplayName("Bird ToString Test")
    public void birdToStringTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 4);

        String birdString = bird.toString();

        assertTrue(birdString.contains("The bird is DOMESTIC"));
        assertTrue(birdString.contains("The bird breed is ROBIN"));
        assertTrue(birdString.contains("Birds have 2 legs"));
    }
}