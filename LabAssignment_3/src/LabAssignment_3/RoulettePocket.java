public class RoulettePocket
{
    private int pocketNumber;
    // Constructor accept a pocket number as a string
    public RoulettePocket(String pocketNumber)
    {
        this.pocketNumber = Integer.parseInt(pocketNumber);
    }
    // Method returns a pocket's color as a string
    public String getPocketColor()
    {
        String color;
        //If pocket number == 0 and 00 are green.
        if (pocketNumber == 0 || pocketNumber == 00)
        {
            color = "Green";
        }
        // Pockets 1 through 10, the odd numbered pockets are red and the even numbered pockets are black.
        else if (pocketNumber >= 1 && pocketNumber <= 10)
        {
            if (pocketNumber % 2 == 1)
            {
                color = "Red";
            }
            else
            {
                color = "Black";
            }
        }
        //Pockets 11 through 18, the odd numbered pockets are black and the even numbered pockets are red.
        else if (pocketNumber >= 11 && pocketNumber <= 18)
        {
            if (pocketNumber % 2 == 1)
            {
                color = "Black";
            }
            else
            {
                color = "Red";
            }
        }
        // Pockets 19 through 28, the odd numbered pockets are red and the even numbered pockets are black.
        else if (pocketNumber >= 19 && pocketNumber <= 28)
        {
            if (pocketNumber % 2 == 1)
                color = "Red";
            else
                color = "Black";
        }
        // Pockets 29 through 36, the odd numbered pockets are black and the even numbered pockets are red.
        else if (pocketNumber >= 29 && pocketNumber <= 36)
        {
            if (pocketNumber % 2 == 1)
                color = "Black";
            else
                color = "Red";
        }
        else
        {
            color = "Invalid Pocket Number";
        }
        return color;
    }
}
