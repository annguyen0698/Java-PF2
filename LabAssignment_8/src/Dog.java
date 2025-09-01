/*
Dog Class:
•	Create a class Dog that extends Animal and represents a dog.
    -	Implement the makeSound() method to return "Woof".
 */
public class Dog extends Animal
{
    // Constructor to initialize Dog's name
    public Dog (String name)
    {
        // Call the superclass constructor to initialize the name
        super(name);
    }
    // The makeSound() method to return "Woof".
    @Override
    public String makeSound()
    {
        return "Woof";
    }
}
