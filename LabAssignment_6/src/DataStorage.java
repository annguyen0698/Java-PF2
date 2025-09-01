/*
2. The data storage Class(DSC):
The DSC should internally store a list of Person objects in ArrayList
The DSC should provide the following methods:
    - addPerson(Person p): Adds a Person object to the ArrayList.
    - removePersonByName (String name): Removes all Person objects with the specified name from the ArrayList
    - filterByAge (int minAge, int maxAge): Returns a new ArrayList containing all person objects whose age is within the specified rage
    - filterByCity (String city) : returns a new ArrayList containing all Person objects who live in the specified city
	- getYoungestPerson(): Returns the Person object with the smallest age from the list.
    - getOldestPerson(): Returns the Person object with the largest age from the list.
    - getAllPeople(): Returns a copy of the ArrayList of all Person objects.

 */
import java.util.ArrayList;

public class DataStorage
{
    private final ArrayList<Person> listOfPerson = new ArrayList<>();

    //Method to add a Person object to the ArrayList.
    public void addPerson(Person person)
    {
        listOfPerson.add(person);
    }
    //Removes all Person objects with the specified name from the ArrayList
    public void removePersonByName(String targetByName)
    {
        for(int index = 0; index < listOfPerson.size(); index++)
        {
            Person personToCheck = listOfPerson.get(index);
            if (personToCheck.getName().equalsIgnoreCase(targetByName))
            {
                listOfPerson.remove(index); //remove object that equals with the targetByName
                index--; //move list backward to continue to check after remove targetByName
            }
        }
    }
    //filterByAge (int minAge, int maxAge): Returns a new ArrayList containing all person objects whose age is within the specified rage
    public void filterByAge(int minAge, int maxAge)
    {
        for (Person person : listOfPerson)
        {
            if(person.getAge() >= minAge && person.getAge() <= maxAge)
            {
                System.out.println(person);
            }
        }
    }
    // filterByCity (String city) : returns a new ArrayLost containing all Person objects who live in the specified city
    public void filterByCity(String city)
    {
        for (Person person : listOfPerson)
        {
            if (person.getCity().equalsIgnoreCase(city))
            {
                System.out.println(person);
            }
        }
    }
    // getYoungestPerson(): Returns the Person object with the smallest age from the list.
    public Person getYoungest()
    {
        Person youngestPerson = listOfPerson.getFirst();
        for (Person person : listOfPerson)
        {
            if (person.getAge() < youngestPerson.getAge())
            {
                youngestPerson = person;
            }
        }
        return youngestPerson;  // return object with the smallest age
    }
    // getOldestPerson(): Returns the Person object with the largest age from the list.
    public Person getOldestPerson()
    {
        Person oldestPerson = listOfPerson.getFirst();
        for (Person person : listOfPerson)
        {
            if (person.getAge() > oldestPerson.getAge())
            {
                oldestPerson = person;
            }
        }
        return oldestPerson ;  // return object with the biggest age
    }
    //getAllPeople(): Returns a copy of the ArrayList of all Person objects.
    public void getAllPeople()
    {
        for (Person person : listOfPerson)
        {
            System.out.println(person);
        }
    }
}
