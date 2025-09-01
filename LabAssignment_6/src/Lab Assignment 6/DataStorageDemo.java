/*
This program will create 10 people (objects class person) and add to DataStorage ArrayList
And the result will be display as the following methods call from DataStorage class:
1.	filterByAge
2.	filterByCity
3.	getYoungestPerson
4.	getOldestPerson

Written by: An Nguyen
Date: 04/18/2025
 */
public class DataStorageDemo {
    public static void main(String[] args) {
        DataStorage storage = new DataStorage();
        // Create 10 people (objects class Person)
        Person[] celebrity =
        {
            new Person("Yiruma", 47, "Seoul"),
            new Person("Tom", 62, "New York"),
            new Person("Cillian", 49, "Cork"),
            new Person("Jason", 57, "Derbyshire"),
            new Person("Emma", 36, "London"),
            new Person("Taylor", 34, "Nashville"),
            new Person("Jungkook", 27, "Seoul"),
            new Person("Ryan", 47, "Vancouver"),
            new Person("Chris", 40, "Melbourne"),
            new Person("Kai", 30, "Seoul")
        };
        // Display all celebrity
        System.out.println("List of celebrity: ");
        for (Person person : celebrity)
        {
            System.out.println(person);
        }
        System.out.println();
        // Add to data storage array list
        for (Person person : celebrity)
        {
            storage.addPerson(person);
        }
        // Method call from data storage to display celebrity from 30 to 40
        System.out.println("Celebrity from 30 to 40: ");
        storage.filterByAge(30,40);
        System.out.println();
        // Method call from data storage to display celebrity who live in Seoul
        System.out.println("Celebrity lives in Seoul: ");
        storage.filterByCity("Seoul");
        System.out.println();
        // Method call from data storage to display the youngest celebrity
        System.out.println("Youngest Celebrity: ");
        System.out.println(storage.getYoungest());
        System.out.println();
        // Method call from data storage to display the oldest celebrity
        System.out.println("Oldest Celebrity: ");
        System.out.println(storage.getOldestPerson());
    }
}