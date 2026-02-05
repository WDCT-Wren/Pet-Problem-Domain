package  petproblem;

public class Main {
    public static void main(String[] args) {
        // Create veterinarians
        Veterinarian vet1 = new Veterinarian("Dr. Smith", "Feline", 5);
        Veterinarian vet2 = new Veterinarian("Dr. Jones", "Canine", 10);

        // Create pets
        Pet pet1 = new Pet("Whiskers", "Cat", 3, vet1);
        Pet pet2 = new Pet("Buddy", "Dog", 5, vet2);
        Pet pet3 = new Pet("Mittens", "Cat", 2, vet1);
        Pet pet4 = new Pet("Rex", "Dog", 7, vet2);

        System.out.println("=== Initial State ===");
        pet1.viewState();
        System.out.println();
        vet1.viewState();

        System.out.println("\n=== Testing play() method ===");
        System.out.println("\t Before: Health=" + pet1.healthLevel + "%, Hunger=" + pet1.hungerLevel + "%");
        pet1.play();
        pet1.play();
        System.out.println("\t After 2x play: Health=" + pet1.healthLevel + "%, Hunger=" + pet1.hungerLevel + "%");

        System.out.println("\n=== Testing getSick() method ===");
        System.out.println("\t Before: Health=" + pet2.healthLevel + "%, Treatments=" + pet2.treatmentCount);
        pet2.getSick();
        System.out.println("\t After sick: Health=" + pet2.healthLevel + "%, Treatments=" + pet2.treatmentCount);

        System.out.println("\n=== Testing treatment ===");
        vet1.treatPet(pet1);
        pet1.viewState();

        System.out.println("\n=== Testing veterinarian pet list ===");
        vet1.treatPet(pet3);
        vet1.treatPet(pet1); // Treating the same pet again
        vet1.viewState();

        System.out.println("\n=== Testing health cap at 100% ===");
        System.out.println("\t Before: " + pet3.name + " Health=" + pet3.healthLevel + "%, Vet Stress=" + vet1.stressLevel + "%");
        vet1.treatPet(pet3);
        vet1.treatPet(pet3);
        System.out.println("\t After treatments: " + pet3.name + " Health=" + pet3.healthLevel + "%, Vet Stress=" + vet1.stressLevel + "%");

        System.out.println("\n=== Testing multiple vets ===");
        vet2.treatPet(pet2);
        vet2.treatPet(pet4);
        vet2.viewState();

        System.out.println("\n=== Final population counts ===");
        System.out.println("\t Total pets: " + Pet.petCount);
        System.out.println("\t Total vets: " + Veterinarian.vetCount);
    }
}