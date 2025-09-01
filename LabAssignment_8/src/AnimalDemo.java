/*
The program will design a simple class hierarchy for different types of animals.
The hierarchy will include a general Animal Class, and two subclasses: Dog and Cat.
This AnimalDemo Class will
•	Create a Dog object and a Cat object.
•	Print the name of each animal using the getName() method.
•	Print the sound each animal makes using the makeSound() method.

Written by: An Nguyen
Date: 05/06/2025
 */
public class AnimalDemo
{
    public static void main(String[] args)
    {
        // Create a cat object and a dog object
        Animal cat = new Cat("Garfield");
        Animal dog = new Dog("Pluto");

        //Print the name of each animal using the getName() method
        System.out.println("ANIMAL NAME");
        System.out.println("Cat: " + cat.getName());
        System.out.println("Dog: " + dog.getName());

        //Print the sound each animal makes using the makeSound() method
        System.out.println("ANIMAL SOUND");
        System.out.println("Cat: " + cat.makeSound());
        System.out.println("Dog: " + dog.makeSound());
    }
}
