/*
1. Person class:
    - String name: the name of the person
    - Int age" The person's age
    - String city: The city where the person lives
    The person class should also have:
    - A constructor to initialize the name, age, and city
    - to String() method to represent a Person in format
 */
public class Person
{
    private String name;
    private int age;
    private String city;
    // A constructor to initialize the name, age and city
    public Person(String name, int age, String city)
    {
        this.name = name;
        this.age = age;
        this.city = city;
    }
    // Method to get object name, will be used in data storage to look for name
    public String getName()
    {
        return name;
    }
    // Method to get object age, will be used in data storage to look for age
    public int getAge()
    {
        return age;
    }
    // Method to get object city, will be used in data storage to look for city
    public String getCity()
    {
        return city;
    }
    // to string() method to represent a Person in the format
    @Override
    public String toString()
    {
        return "Name: " + name + ", Age: " + age + ", City: " + city;
    }
}