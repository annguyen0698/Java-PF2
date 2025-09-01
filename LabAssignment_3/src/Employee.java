/*
This program will display restaurants where the user may take their group
based on their preferences about vegetarian, vegan, or gluten - free
Written by: An Nguyen
Date: 03/05/2025
 */
public class Employee
{
    private String name;
    private double annualSalary;
    private String taxStatus;

    // Constructor that initializes the employee's name, annual Salary and tax status
    public Employee(String name, double annualSalary, String taxStatus)
    {
        this.name = name;
        this.annualSalary = annualSalary;
        this.taxStatus = taxStatus;
    }

    // Setter and getter for name
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    // Setter and getter for annualSalary
    public void setAnnualSalary(double annualSalary)
    {
        this.annualSalary = annualSalary;
    }

    public double getAnnualSalary()
    {
        return annualSalary;
    }

    // Setter and getter got taxStatus
    public void setTaxStatus(String taxStatus)
    {
        this.taxStatus = taxStatus;
    }

    public String getTaxStatus()
    {
        return taxStatus;
    }

    // Calculate tax
    public double calculateTax()
    {
        if (taxStatus.equalsIgnoreCase("Single"))         // Calculate tax for status "Single"
        {
            if (annualSalary < 30000)
            {
                annualSalary = 0.0;
                return annualSalary;
            }
            else if (annualSalary >= 30000 && annualSalary < 50000)
            {
                annualSalary = annualSalary * 0.1;
                return annualSalary;
            }
            else
            {
                annualSalary = annualSalary * 0.2;
                return annualSalary;
            }
        }    // end of "single" if statement
        else if (taxStatus.equalsIgnoreCase("Married"))        // Calculate tax for status Married
        {
            if (annualSalary < 50000)
            {
                annualSalary = 0.0;
                return annualSalary;
            }
            else if (annualSalary >= 50000 && annualSalary < 100000)
            {
                annualSalary = annualSalary * 0.05;
                return annualSalary;
            }
            else
            {
                annualSalary = annualSalary * 0.15;
                return annualSalary;
            }
        }  // end of "married" else if statement
        return (0);
    }    // end of calculateTax()
}   // end of Employee class