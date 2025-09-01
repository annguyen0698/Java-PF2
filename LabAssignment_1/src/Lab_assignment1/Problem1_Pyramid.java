/*
- This program prints a pyramid without using any loop
- The pyramid had 7 rows, using letter "T" in each row to construct the shape of the pyramid
- Letter T:
    First row is counted as : row 0, include one letter T in the middle of the pyramid
    Each subsequent row increases the number of "T" using formula: T = row index * 2 + 1
- Spaces :
    Spaces before and after "T" in one row follow the formula: spaces = total row - current row - 1.
    By using this formula, the pyramid will remain centered

- Written by: An Nguyen
- Date: 01-29-2024
 */
public class Problem1_Pyramid
{
    public static void main(String[] args)
    {
        System.out.println("      T      ");
        System.out.println("     TTT     ");
        System.out.println("    TTTTT    ");
        System.out.println("   TTTTTTT   ");
        System.out.println("  TTTTTTTTT  ");
        System.out.println(" TTTTTTTTTTT ");
        System.out.println("TTTTTTTTTTTTT");
    }
}
