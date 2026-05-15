package tests;

import animals.AnimalType;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.pet.types.Bird;
import animals.petstore.pet.types.Cat;
import animals.petstore.pet.types.Dog;
import animals.petstore.store.DuplicatePetStoreRecordException;
import animals.petstore.store.PetNotFoundSaleException;
import animals.petstore.store.PetStore;
import number.Numbers;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.DynamicContainer.dynamicContainer;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

/**
 * Unit tests for PetStore inventory, sales, exceptions, and Bird support.
 */
public class PetStoreTest {

    private static PetStore petStore;

    /**
     * Loads a fresh PetStore inventory before each test.
     */
    @BeforeEach
    public void loadThePetStoreInventory() {
        petStore = new PetStore();
        petStore.init();
    }

    /**
     * Tests that the PetStore starts with six pets after adding Bird support.
     */
    @Test
    @DisplayName("Inventory Count Test")
    public void validateInventory() {
        assertEquals(6, petStore.getPetsForSale().size(), "Inventory counts are off!");
    }

    /**
     * Tests that printing inventory runs successfully.
     */
    @Test
    @DisplayName("Print Inventory Test")
    public void printInventoryTest() {
        petStore.printInventory();
    }

    /**
     * Tests that selling a poodle removes one dog from inventory.
     */
    @Test
    @DisplayName("Sale of Poodle Remove Item Test")
    public void poodleSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE,
                Breed.POODLE, new BigDecimal("650.00"), 1);

        petStore.soldPetItem(poodle);

        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
    }

    /**
     * Tests duplicate dog exception for the same poodle id.
     */
    @Test
    @DisplayName("Poodle Duplicate Record Exception Test")
    public void poodleDupRecordExceptionTest() {
        petStore.addPetInventoryItem(new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE,
                Breed.POODLE, new BigDecimal("650.00"), 1));

        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE,
                Breed.POODLE, new BigDecimal("650.00"), 1);

        String expectedMessage = "Duplicate Dog record store id [1]";

        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () -> {
            petStore.soldPetItem(poodle);
        });

        assertEquals(expectedMessage, exception.getMessage(), "DuplicateRecordExceptionTest was NOT encountered!");
    }

    /**
     * Tests that selling a sphynx cat removes the cat from inventory.
     */
    @Test
    @DisplayName("Sale of Sphynx Remove Item Test")
    public void sphynxSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE,
                Breed.SPHYNX, new BigDecimal("100.00"), 2);

        Cat removedItem = (Cat) petStore.soldPetItem(sphynx);

        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
        assertEquals(sphynx.getPetStoreId(), removedItem.getPetStoreId(), "The cat items are identical");
    }

    /**
     * Tests that selling a robin bird removes the bird from inventory.
     */
    @Test
    @DisplayName("Sale of Robin Bird Remove Item Test")
    public void robinBirdSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Bird robin = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 4);

        Bird removedItem = (Bird) petStore.soldPetItem(robin);

        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
        assertEquals(robin.getPetStoreId(), removedItem.getPetStoreId(), "The bird items are identical");
    }

    /**
     * Tests duplicate bird exception for the same bird id.
     */
    @Test
    @DisplayName("Bird Duplicate Record Exception Test")
    public void birdDuplicateRecordExceptionTest() {
        petStore.addPetInventoryItem(new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 4));

        Bird robin = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 4);

        String expectedMessage = "Duplicate Bird record store id [4]";

        Exception exception = assertThrows(DuplicatePetStoreRecordException.class, () -> {
            petStore.soldPetItem(robin);
        });

        assertEquals(expectedMessage, exception.getMessage(), "DuplicateRecordExceptionTest was NOT encountered!");
    }

    /**
     * Tests pet not found exception when a bird has no PetStore id.
     */
    @Test
    @DisplayName("Bird Not Found Sale Exception Test")
    public void birdNotFoundSaleExceptionTest() {
        Bird robin = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.ROBIN, new BigDecimal("45.00"), 0);

        String expectedMessage = "The Pet is not part of the pet store!!";

        Exception exception = assertThrows(PetNotFoundSaleException.class, () -> {
            petStore.soldPetItem(robin);
        });

        assertEquals(expectedMessage, exception.getMessage(), "PetNotFoundSaleException was NOT encountered!");
    }

    /**
     * Tests that adding a bird inventory item increases inventory size.
     */
    @Test
    @DisplayName("Add Bird Inventory Item Test")
    public void addBirdInventoryItemTest() {
        int originalSize = petStore.getPetsForSale().size();

        Bird bird = new Bird(AnimalType.DOMESTIC, Skin.FEATHERS, Gender.FEMALE,
                Breed.CARDINAL, new BigDecimal("55.00"), 7);

        petStore.addPetInventoryItem(bird);

        assertEquals(originalSize + 1, petStore.getPetsForSale().size(), "Bird was not added to inventory");
    }

    /**
     * Test factory example for selling a sphynx cat.
     */
    @TestFactory
    @DisplayName("Sale of Sphynx Remove Item Test2")
    public Stream sphynxSoldTest2() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;

        Cat sphynx = new Cat(AnimalType.DOMESTIC, Skin.UNKNOWN, Gender.FEMALE,
                Breed.SPHYNX, new BigDecimal("100.00"), 2);

        Cat removedItem = (Cat) petStore.soldPetItem(sphynx);

        List nodes = new ArrayList<>();

        List dynamicTests = Arrays.asList(
                dynamicTest("Inventory Check Size Test ",
                        () -> assertEquals(inventorySize, petStore.getPetsForSale().size())),
                dynamicTest("The cat objects match ",
                        () -> assertEquals(sphynx.toString(), removedItem.toString()))
        );

        nodes.add(dynamicContainer("Cat Item 2 Test", dynamicTests));

        return nodes.stream();
    }

    /**
     * Example of parameterized test.
     *
     * @param number number to be tested
     */
    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, -10, 128, Integer.MIN_VALUE})
    void isNumberEven(int number) {
        assertTrue(Numbers.isEven(number));
    }
}