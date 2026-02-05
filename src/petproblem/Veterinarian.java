package petproblem;

import java.util.ArrayList;

/**
 * This is the abstract veterinarian class that follows the prompt of the veterinarian having the following:
 * <ul>
 *     <li>Name</li>
 *     <li>Species Specialization</li>
 *     <li>Years of Experience</li>
 *     <li>Stress level</li>
 * </ul>
 *
 * This class can be zero or one in relation to the Pet class
 */
public class Veterinarian {
    ArrayList<Pet> petList = new ArrayList<>();

    String name;
    String specialization;
    int experience;
    int stressLevel = 50;

    static int vetCount;

    /**
     * Constructor used to make veterinarian objects.
     *
     * @param name The name of the veterinarian
     * @param specialization The veterinarian's specialization
     * @param experience The number of years of experience the veterinarian has
     */
    public Veterinarian(String name, String specialization, int experience) {
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;

        Veterinarian.vetCount += 1;
    }

    public void treatPet(Pet pet) {
        pet.getTreated(this);

        //Checks the arraylist if the pet is already in the list of pets assigned to the veterinarian.
        if (!petList.contains(pet)) petList.add(pet);
    }

    public void viewState() {
        System.out.println("===========VIEW VETERINARIAN STATE===========");
        System.out.println("\t Name: " + name);
        System.out.println("\t Specialization: " + specialization);
        System.out.println("\t Stress level: %" + stressLevel);
        if (!petList.isEmpty()){
            System.out.println("\t currently treated pets:");
            System.out.println("-".repeat(40));
            for (Pet pet: petList) {
                System.out.println("\t name: " + pet.name);
                System.out.println("\t species: " + pet.species);

                System.out.println("-".repeat(40));
            }
        }
        else System.out.println("\t " + name + " currently does not have a pet assigned.");

        System.out.println("\t Veterinarian population: " + vetCount);
        System.out.println("=".repeat(45));
    }
}
