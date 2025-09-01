/*
This program will create a simple system to manage a team of workers in a company
Each team has a name, a manager and up to three workers.
 Each worker has a name, position, and salary. (Worker Class)
 The system will : + Calculate the total salary of all workers in the team (Team class)
                   + Find the worker with the highest salary (Team Class)
                   + Display team information (Team Class)

Written by: An Nguyen
Date      : 03/31/2025
 */
public class MainTeamWorker
{
    public static void main(String[] args)
    {
        // Create worker objects
        Worker worker1 = new Worker("Faker", "Mid Laner", 500000);
        Worker worker2 = new Worker("Double Lift", "AD Carry", 400000);
        Worker worker3 = new Worker("Impact", "Top Laner", 300000);
        // Create Team object
        Team teamT1 = new Team ("T1", "Kkoma", worker1, worker2, worker3);
        // Display details of the team
        System.out.println("TEAM INFORMATION");
        teamT1.printTeamInfo();
        System.out.println("================================================");
        // Display the worker with the highest salary
        System.out.println("HIGHEST SALARY WORKER");
        System.out.println(teamT1.getHighestSalary());
        System.out.println("================================================");
        // Display total salary of all workers:
        System.out.println("TOTAL SALARY");
        System.out.println("Total salary of the team: " + teamT1.getTotalSalary());
        System.out.println("================================================");
    }

}