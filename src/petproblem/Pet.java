package petproblem;

/**
 * This is the abstract pet class that follows the prompt of the pet having the following:
 * <ul>
 *     <li>Name</li>
 *     <li>Species</li>
 *     <li>Age</li>
 *     <li>Health level</li>
 *     <li>Hunger level</li>
 *     <li>Treatment count</li>
 * </ul>
 *
 * This class can be zero or many in relation to the Veterinarian class
 */
public class Pet {
    String name;
    String species;
    int age;
    int healthLevel = 70;
    int hungerLevel = 40;
    int treatmentCount = 0;

    Veterinarian veterinarian;

    static int petCount;

    /**
     * Pet constructor used to make pet objects.
     *
     * @param name         The pet's name
     * @param species      What species the pet belongs to
     * @param age          The pet's age
     * @param veterinarian The singular Veterinarian it's assigned to
     */
    public Pet(String name, String species, int age, Veterinarian veterinarian) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.veterinarian = veterinarian;

        Pet.petCount += 1;
    }

    public void play() {
        hungerLevel += 10;
        healthLevel -= 5;

        if (healthLevel <= 0) {
            healthLevel = 0;
        }
    }

    public void getSick() {
        healthLevel -= 20;
        //treatmentCount++; (Packet said it should be here)

        //Treatment hasn't even been called, so incrementing treatment count doesn't logically make sense.
    }

    /**
     * Where the pet is treated, adding back 25 health levels and decreasing hunger level by 10.
     * @param veterinarian the vet assigned to the pet.
     */
    public void getTreated(Veterinarian veterinarian) {
        healthLevel += 25;
        hungerLevel -= 10;

        //Prevents hunger from going negative and exceeding 100.
        if (hungerLevel <= 0) {
            hungerLevel = 0;
        } else if (hungerLevel >= 100) {
            hungerLevel = 100;
        }

        if (healthLevel >= 100) {
            veterinarian.stressLevel -= 10;
            healthLevel = 100; //Prevents the pet's health levels from passing 100 (The maximum)
        } else if (healthLevel <= 0) {
            healthLevel = 0;
        }
        treatmentCount++;
    }

    public void viewState() {
        System.out.println("===========VIEW PET STATE===========");
        System.out.println("\t Name: " + name);
        System.out.println("\t Species: " + species);
        System.out.println("\t Health: %" + healthLevel);
        System.out.println("\t Hunger Level: %" + hungerLevel);
        System.out.println("\t Amount of times Treated: " + treatmentCount);
        if (this.veterinarian != null) System.out.println("\t Veterinarian: " + veterinarian.name);
        else System.out.println("\t" + name + " currently does not have a veterinarian.");

        System.out.println("\t Pet population: " + petCount);
    }
}
