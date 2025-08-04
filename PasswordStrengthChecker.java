import java.util.Scanner;

class PasswordStrength
{
    private static final String sSpecialChar = "!@#$%^&*()_-+=/<>,.?':;";

    private static boolean checkUpperChar(String sPassword)
    {      
        for(char c : sPassword.toCharArray()) 
        {
            if(c >= 'A' && c <= 'Z') return true;
        }
        return false;
    }
    
    private static boolean checkLowerChar(String sPassword)
    {
        for(char c : sPassword.toCharArray()) 
        {
            if(c >= 'a' && c <= 'z') return true;
        }
        return false;
    }

    private static boolean checkNumber(String sPassword)
    {
        for(char c : sPassword.toCharArray()) 
        {
            if(c >= '0' && c <= '9') return true;
        }
        return false;
    }

    private static boolean checkSpecialChar(String sPassword)
    {
        for(char c : sPassword.toCharArray()) 
        {
            if(sSpecialChar.indexOf(c) != -1) return true;
        }
        return false;
    }

    public static String passwordStrengthCheck(String sPassword)
    {
        // filter
        if(sPassword.length() == 0)
        {
            System.out.println("Invalid password !!");
            return "Password length is zero, which is wrong !!";
        }
        //////////////////
        int iScore = 0 ;
        ////////////////////

        if(checkLowerChar(sPassword)) iScore++ ;
        if(checkUpperChar(sPassword)) iScore++ ;
        if(checkNumber(sPassword)) iScore++ ;
        if(checkSpecialChar(sPassword)) iScore++ ;
        if(sPassword.length() >= 15) iScore++ ;

        return switch(iScore)
        {
            case 5 -> "Very Strong";
            case 4 -> "Strong";        
            case 3 -> "Good";              
            case 2 -> "Normal";        
            case 1 -> "Week";
            default -> "too week";
        };
    }
}

class PasswordStrengthChecker
{
    public static void main(String agr[])
    {
        Scanner scannerObj = new Scanner(System.in);

        PasswordStrength pobj = new PasswordStrength();

        String sPassword = null, sRet = null;

        System.out.println("Enter the password: ");
        sPassword = scannerObj.nextLine();

        sRet = pobj.passwordStrengthCheck(sPassword);

        System.out.println("Password Strength is: "+sRet);
    }
}