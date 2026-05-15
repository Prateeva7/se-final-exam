package animals.petstore.store;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import animals.petstore.pet.types.Cat;
import animals.petstore.pet.types.Dog;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class PetStore {

    private List petsForSale;
    private List petsSold;

    public PetStore() {
        petsForSale = new ArrayList<>();
        petsSold = new ArrayList<>();
    }

    /**
     * Initialize the pet inventory list.
     */
    public void init() {
        this.addPetInventoryItem(new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE,
                Breed.MALTESE, new BigDecimal("750.00"), 3));

        this.addPetInventoryItem(new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE,
                Breed.POODLE, new BigDecimal("650.00"), 1));

        this.addPetInventoryItem(new Cat(AnimalType.DOMESTIC, Skin.HAIR, Gender.MALE,
                Breed.BURMESE, new BigDecimal("65.00"), 1));

        this.addPetInventoryItem(new Dog(AnimalType.DOMESTIC, Skin.HAIR, Gender.MALE,
                Breed.GERMAN_SHEPARD, new BigDecimal("50.00"), 2));

        this.addPetInventoryItem(new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE,
                Breed.SPHYNX, new BigDecimal("100.00"), 2));

        this.addPetInventoryItem(new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 4));
    }

    /**
     * Constructor used for unit testing.
     *
     * @param addPet used to add item to the default list without using addInventory.
     */
    public void initAddDuplicateItem(Pet addPet) {
        this.init();
        this.addPetInventoryItem(addPet);
    }

    /**
     * Print the inventory left in the pets for sale list.
     */
    public void printInventory() {
        petsForSale.stream().forEach(System.out::println);
    }

    /**
     * Remove pet items from the petsForSale list.
     *
     * @param soldPet the type of pet that will be sold
     * @return the pet that was sold
     * @throws DuplicatePetStoreRecordException if the pet store record is duplicated
     * @throws PetNotFoundSaleException         if the pet is not in any store
     */
    public Pet soldPetItem(Pet soldPet) throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        if (soldPet.getPetStoreId() == 0) {
            throw new PetNotFoundSaleException("The Pet is not part of the pet store!!");
        } else if (soldPet instanceof Dog) {
            Dog foundDog = this.identifySoldDogFromInventory((Dog) soldPet);
            this.removePetFromInventoryByPetId(PetType.DOG, soldPet.getPetStoreId());
            return foundDog;
        } else if (soldPet instanceof Cat) {
            Cat foundCat = this.identifySoldCatFromInventory((Cat) soldPet);
            this.removePetFromInventoryByPetId(PetType.CAT, soldPet.getPetStoreId());
            return foundCat;
        } else if (soldPet instanceof Bird) {
            Bird foundBird = this.identifySoldBirdFromInventory((Bird) soldPet);
            this.removePetFromInventoryByPetId(PetType.BIRD, soldPet.getPetStoreId());
            return foundBird;
        } else {
            throw new PetNotFoundSaleException("The Pet is not part of the pet store!!");
        }
    }

    /**
     * Add item to the inventory list.
     *
     * @param pet pet to be added to inventory
     */
    public void addPetInventoryItem(Pet pet) {
        this.petsForSale.add(pet);
    }

    /**
     * Remove the pet from the pet store by id and type of pet.
     *
     * @param petType    the type of pet
     * @param petStoreId the pet store id
     */
    private void removePetFromInventoryByPetId(PetType petType, int petStoreId) {

        List updatedList = new ArrayList();

        for (Object obj : this.petsForSale) {

            Pet pet = (Pet) obj;

            if (!(pet.getPetType() == petType &&
                    pet.getPetStoreId() == petStoreId)) {

                updatedList.add(pet);
            }
        }

        this.petsForSale = updatedList;
    }

    /**
     * Identify the dog to remove from inventory.
     *
     * @param soldDog the dog that will be sold
     * @return the dog that was sold
     * @throws DuplicatePetStoreRecordException if there is duplicate dog record
     */
    private Dog identifySoldDogFromInventory(Dog soldDog)
            throws DuplicatePetStoreRecordException {

        Dog foundDog = null;
        int count = 0;

        for (Object obj : this.petsForSale) {

            if (obj instanceof Dog) {

                Dog dog = (Dog) obj;

                if (dog.getPetStoreId() == soldDog.getPetStoreId()) {
                    foundDog = dog;
                    count++;
                }
            }
        }

        if (count == 1) {
            return foundDog;
        } else {
            throw new DuplicatePetStoreRecordException(
                    "Duplicate Dog record store id [" + soldDog.getPetStoreId() + "]");
        }
    }

    /**
     * Identify the cat which was sold from inventory.
     *
     * @param soldCat the cat that will be sold
     * @return the cat that was sold
     * @throws DuplicatePetStoreRecordException if there is duplicate cat record
     */
    private Cat identifySoldCatFromInventory(Cat soldCat)
            throws DuplicatePetStoreRecordException {

        Cat foundCat = null;
        int count = 0;

        for (Object obj : this.petsForSale) {
            if (obj instanceof Cat) {
                Cat cat = (Cat) obj;

                if (cat.getPetStoreId() == soldCat.getPetStoreId()) {
                    foundCat = cat;
                    count++;
                }
            }
        }

        if (count == 1) {
            return foundCat;
        } else {
            throw new DuplicatePetStoreRecordException(
                    "Duplicate Cat record store id [" + soldCat.getPetStoreId() + "]");
        }
    }

    /**
     * Identify the bird which was sold from inventory.
     *
     * @param soldBird the bird that will be sold
     * @return the bird that was sold
     * @throws DuplicatePetStoreRecordException if there is duplicate bird record
     */
    private Bird identifySoldBirdFromInventory(Bird soldBird)
            throws DuplicatePetStoreRecordException {

        Bird foundBird = null;
        int count = 0;

        for (Object obj : this.petsForSale) {
            if (obj instanceof Bird) {
                Bird bird = (Bird) obj;

                if (bird.getPetStoreId() == soldBird.getPetStoreId()) {
                    foundBird = bird;
                    count++;
                }
            }
        }

        if (count == 1) {
            return foundBird;
        } else {
            throw new DuplicatePetStoreRecordException(
                    "Duplicate Bird record store id [" + soldBird.getPetStoreId() + "]");
        }
    }
    public List getPetsForSale() {
        return petsForSale;
    }

}