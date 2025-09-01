/*
This class will:
•	Create an abstract class Animal with the following:
    -	A String field name to store the name of the animal.
    -	A constructor that accepts the animal's name.
    -	An abstract method makeSound() that will be implemented by subclasses to make the animal sound.
    -	A concrete method getName() that returns the name of the animal.
 */
public abstract class Animal
{
    protected String name;

    //Constructor that accepts the animal's name
    public Animal (String name)
    {
        this.name = name;
    }
    //Abstract method to be implemented by subclasses to make the animal sound.
    public abstract String makeSound();

    //Concrete method getName() that returns the name of the animal.
    public String getName()
    {
        return name;
    }
}
