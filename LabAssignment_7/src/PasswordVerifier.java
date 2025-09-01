/*
This PasswordVerifier class will verify that a password meets the following criteria:
- The password should be at least six characters long.
- The password should contain at least one upper case and at least one lowercase letter.
- The password should have at least one digit.
 */

public class PasswordVerifier
{
    //Static method to check whether the password meets all the requirements.
    public static boolean passwordChecking(String usersPassword)
    {
        boolean passwordChecking = true;    //Return flag for the passwordChecking method
        boolean lenChecking = false;        //Flag for password len
        boolean upperChecking = false;      //Flag for password uppercase
        boolean lowerChecking = false;      //Flag for password lowercase
        boolean digitChecking = false;      //Flag for password digit
        int passwordLen = usersPassword.length();
        // Check for password len
        if(passwordLen >= 6)
        {
            lenChecking = true;
        }

        // Convert password into a character array
        char[] passwordChars = usersPassword.toCharArray();

        // Loop through each character
        for(char ch:passwordChars)
        {
            if(Character.isUpperCase(ch))
            {
                upperChecking = true;   // Found at least one upper case
            }
            else if(Character.isLowerCase(ch))
            {
                lowerChecking = true;  // Found at least one lower case
            }
            else if(Character.isDigit(ch))
            {
                digitChecking = true;    // Found at least one digit
            }
        }
        //Display error to user if password does not meet all the requirement
        if (lenChecking == false || upperChecking == false || lowerChecking == false || digitChecking == false)
        {
            System.out.println("Your password is invalid!");
            passwordChecking = false;
        }

        //Display specific feedback if password does not meet any requirements
        if (usersPassword.length() < 6)
        {
            System.out.println("The password should contain at least 6 characters.");
        }
        if (upperChecking == false)
        {
            System.out.println("The password should contain at least one upper case.");
        }
        if (lowerChecking == false)
        {
            System.out.println("The password should contain at least one lower case.");
        }
        if (digitChecking == false)
        {
            System.out.println("The password should contain at least one digit.");
        }

        // Return false if any of the required checks failed, true if all the conditions are met.
        return passwordChecking;
    }
}