/*
This class will have the following properties:
- String teamName: The name of the team
- String managerName: The name of the team manager
- Worker firstWorker: The first worker in the team
- Worker secondWorker: The second worker in the team
- Worker thirdWorker: The third worker in the team

 */
public class Team
{
    String teamName;
    String managerName;
    Worker workerNo1;
    Worker workerNo2;
    Worker workerNo3;
    double totalSalary;

    //Constructor initialize team name, manager name, three worker
    public Team(String teamName, String managerName, Worker workerNo1, Worker workerNo2, Worker workerNo3)
    {
        this.teamName = teamName;
        this.managerName = managerName;
        this.workerNo1 = workerNo1;
        this.workerNo2 = workerNo2;
        this.workerNo3 = workerNo3;
    }

    // Method returns the total salary of all workers in the team
    public double getTotalSalary()
    {
        totalSalary = workerNo1.getSalary() + workerNo2.getSalary() + workerNo3.getSalary();
        return totalSalary;
    }

    //Method returns the worker with the highest salary in the team;
    public Worker getHighestSalary()                // Method return object worker with highest salary
    {
        Worker highestSalary = workerNo1;
        Worker[] workers = {workerNo1, workerNo2, workerNo3}; //create array of worker
        for (Worker worker : workers)   // Loop through array to find the highest salary worker
        {
            if (worker.getSalary() > highestSalary.getSalary())
            {
                highestSalary = worker;
            }
        }
        return highestSalary;
    }

    // Method to print team info including the team name, manager's name, the details of the workers(name, position, and salary)
    public void printTeamInfo()
    {
        System.out.println("Team name: " + teamName); //Display team name
        System.out.println("Manager name: " + managerName); //Display manager name
        System.out.println("Worker 1: " + workerNo1);   // Display worker 1 by calling toString()
        System.out.println("Worker 2: " + workerNo2);   // Display worker 2 by calling toString()
        System.out.println("Worker 3: " + workerNo3);   // Display worker 3 by calling toString()
    }
}
