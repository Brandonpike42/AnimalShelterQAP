package animalshelter;

import java.util.Scanner;

public class AnimalShelterDemo {
    public static void main(String[] args) {
        AnimalShelter shelter = new AnimalShelter();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1-Enqueue  2-DequeueAny  3-DequeueDog  4-DequeueCat  0-Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Type (dog/cat): ");
                    String type = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    if (type.equalsIgnoreCase("dog")) shelter.enqueue(new Dog(name));
                    else if (type.equalsIgnoreCase("cat")) shelter.enqueue(new Cat(name));
                    else System.out.println("Invalid type.");
                    break;
                case "2":
                    System.out.println("Dequeued: " + shelter.dequeueAny());
                    break;
                case "3":
                    System.out.println("Dequeued Dog: " + shelter.dequeueDog());
                    break;
                case "4":
                    System.out.println("Dequeued Cat: " + shelter.dequeueCat());
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}