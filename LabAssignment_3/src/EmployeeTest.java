/*
This program will calculate the income tax for an employee based on their annual salary,
considering their tax status (single or married) and income level
----
Single Employees:
    If the salary is <30k, no tax applied
    If the salary is between >= 30k and <50k, tax:10%
    If the salary is >= 50k, tax 20%
----
Married Employees:
    If the salary <50k, no tax
    If the salary >=50k and <100k, tax 5%
    If the salary >100k, tax 15%
Written by: An Nguyen
Date: 03/05/2025
 */
public class EmployeeTest
{
    public static void main (String[] args)
    {
        //Create 4 objects
        Employee employee1 = new Employee("Hannah", 125000, "Married");
        Employee employee2 = new Employee("Chris", 128000, "Married");
        Employee employee3= new Employee("Kelly", 50000, "Single");
        Employee employee4 = new Employee("Spencer", 85000, "Married");

        //Display tax calculation of 4 employee
        System.out.println("Tax status of " + employee1.getName() + " (" + employee1.getTaxStatus()+ "): $" +employee1.calculateTax() );
        System.out.println("Tax status of " + employee2.getName() + " (" + employee2.getTaxStatus()+ "): $" +employee2.calculateTax() );
        System.out.println("Tax status of " + employee3.getName() + " (" + employee3.getTaxStatus()+ "): $" +employee3.calculateTax() );
        System.out.println("Tax status of " + employee4.getName() + " (" + employee4.getTaxStatus()+ "): $" +employee4.calculateTax() );

    }
}
