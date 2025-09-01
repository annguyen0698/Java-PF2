/*
Cat Class:
•	Create a class Cat that extends Animal and represents a cat.
    -	Implement the makeSound() method to return "Meow".
 */
public class Cat extends Animal
{
    // Constructor to initialize Cat's name
    public Cat (String name)
    {
        // Call the superclass constructor to initialize the name
        super(name);
    }
    // The makeSound() method to return "Meow".
    @Override
    public String makeSound()
    {
        return "Meow";
    }
}
