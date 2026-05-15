package animals.petstore.pet.types;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;

import java.math.BigDecimal;

/**
 * Bird represents a bird pet that can be sold in the PetStore.
 */
public class Bird extends Pet implements PetImpl {

    private int numberOfLegs;
    private Breed breed;

    /**
     * Constructor for a Bird with no cost.
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed) {
        this(animalType, skinType, gender, breed, new BigDecimal(0));
    }

    /**
     * Constructor for a Bird with cost.
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed, BigDecimal cost) {
        this(animalType, skinType, gender, breed, cost, 0);
    }

    /**
     * Constructor for a Bird with cost and pet store id.
     */
    public Bird(AnimalType animalType, Skin skinType, Gender gender, Breed breed, BigDecimal cost, int petStoreId) {
        super(PetType.BIRD, cost, gender, petStoreId);
        super.skinType = skinType;
        super.animalType = animalType;
        this.numberOfLegs = 2;
        this.breed = breed;
    }

    /**
     * Determines if the bird is hypoallergenic.
     */
    public String birdHypoallergenic() {
        return super.petHypoallergenic(this.skinType).replaceAll("pet", "bird");
    }

    /**
     * Returns the sound the bird makes.
     */
    public String speak() {
        String language;

        switch (this.animalType) {
            case DOMESTIC:
                language = "The bird goes chirp! chirp!";
                break;
            case WILD:
                language = "The bird goes squawk! squawk!";
                break;
            default:
                language = "The bird goes " + super.getPetType().speak + "! " + super.getPetType().speak + "!";
                break;
        }

        return language;
    }

    /**
     * Returns how many legs the bird has.
     */
    private String numberOfLegs() {
        return "Birds have " + numberOfLegs + " legs!";
    }

    public int getNumberOfLegs() {
        return numberOfLegs;
    }

    public void setNumberOfLegs(int numberOfLegs) {
        this.numberOfLegs = numberOfLegs;
    }

    /**
     * Gets the bird breed.
     */
    @Override
    public Breed getBreed() {
        return this.breed;
    }

    public AnimalType getAnimalType() {
        return this.animalType;
    }

    /**
     * Returns all Bird information as a String.
     */
    @Override
    public String toString() {
        return super.toString()
                + "The bird is " + super.animalType + "!\n"
                + "The bird breed is " + this.getBreed() + "!\n"
                + this.birdHypoallergenic() + "!\n"
                + this.speak() + "\n"
                + this.numberOfLegs();
    }
}