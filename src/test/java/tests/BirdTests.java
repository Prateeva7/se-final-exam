package tests;

import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BirdTests {

    @Test
    public void birdDomesticSpeakTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals("The bird goes chirp! chirp!", bird.speak());
    }

    @Test
    public void birdWildSpeakTest() {
        Bird bird = new Bird(AnimalType.WILD, Skin.FEATHERS, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals("The bird goes squawk! squawk!", bird.speak());
    }

    @Test
    public void birdTypeTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals(AnimalType.DOMESTIC, bird.getAnimalType());
    }

    @Test
    public void birdLegTest() {
        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.UNKNOWN, Breed.UNKNOWN);
        assertEquals(2, bird.getNumberOfLegs());
    }
}
