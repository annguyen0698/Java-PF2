/*
Worker class will have following properties:
-String name: Name of the worker
-String position: The position of the worker
-Double salary: the salary of the worker

This class will have a constructor to initialize the name, position and salary of thr worker.
Provide getter methods for properties
Override the toString method to return the worker's information in format
 */
public class Worker
{
    String name;        //Name of the worker
    String position;    //Position of the worker
    Double salary;      //The salary of the worker

    // Constructor to initialize name, position, and salary of the worker
    public Worker(String name, String position, double salary)
    {
        this.name = name;
        this.position = position;
        this.salary = salary;
    }
    //Getter method for name
    public String getName()
    {
        return name;
    }
    //Getter method for position
    public String getPosition()
    {
        return position;
    }
    //Getter method for salary
    public double getSalary()
    {
        return salary;
    }
    @Override
    public String toString()
    {
        return "Name: " + name + ", Position: " + position + ", Salary: " + salary;
    }

}
