package animalshelter;

import java.util.LinkedList;
import java.util.Queue;

public class AnimalShelter {

    private Queue<Dog> dogs = new LinkedList<>();
    private Queue<Cat> cats = new LinkedList<>();
    private int orderCounter = 0;

    public void enqueue(Animal animal) {
        animal.setOrder(orderCounter++);
        if (animal instanceof Dog) dogs.add((Dog) animal);
        else if (animal instanceof Cat) cats.add((Cat) animal);
        else throw new IllegalArgumentException("Only dogs and cats allowed.");
    }

    public Animal dequeueAny() {
        if (dogs.isEmpty() && cats.isEmpty()) return null;
        if (dogs.isEmpty()) return dequeueCat();
        if (cats.isEmpty()) return dequeueDog();

        Dog d = dogs.peek();
        Cat c = cats.peek();
        return d.isOlderThan(c) ? dogs.poll() : cats.poll();
    }

    public Dog dequeueDog() { return dogs.poll(); }
    public Cat dequeueCat() { return cats.poll(); }

    public boolean isEmpty() { return dogs.isEmpty() && cats.isEmpty(); }
    public boolean hasDogs() { return !dogs.isEmpty(); }
    public boolean hasCats() { return !cats.isEmpty(); }
}