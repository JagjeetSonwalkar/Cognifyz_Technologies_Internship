import java.util.Scanner;
import java.util.Random;

class Password
{
    public String sUpperCaseLetter ;
    public String sLowerCaseLetter ;
    public String sNumber ;
    public String sSpecialChar ;
    public StringBuilder sPassword ;
    public String sCombineChar ;

    public Password()
    {
        sUpperCaseLetter = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        sLowerCaseLetter = "abcdefghijklmonpqrstuvwxyz";
        sNumber = "0123456789";
        sSpecialChar = "!@#$%^&*()_-/*-+";

        sPassword = new StringBuilder();
        sCombineChar = null;
    }

    public StringBuilder generatePass()
    {
        Scanner scannerObj = new Scanner(System.in);

        int iLength = 0, i = 0;

        Random randomObj = new Random();

        System.out.println("Enter the length of password: ");
        iLength = scannerObj.nextInt();

        scannerObj.nextLine();

        System.out.println("it should include number (yes/no): ");
        if(scannerObj.nextLine().equalsIgnoreCase("yes"))
        {
            sCombineChar += sNumber ;
        }

        System.out.println("it should include lowerCase character (yes/no): ");
        if(scannerObj.nextLine().equalsIgnoreCase("yes"))
        {
            sCombineChar += sLowerCaseLetter;
        }

        System.out.println("it should include Upper Case character (yes/no): ");
        if(scannerObj.nextLine().equalsIgnoreCase("yes"))
        {
            sCombineChar += sUpperCaseLetter;
        }

        System.out.println("it should include symbol (yes/no): ");
        if(scannerObj.nextLine().equalsIgnoreCase("yes"))
        {
            sCombineChar += sUpperCaseLetter;
        }

        if(sCombineChar.equals(null))
        {
            System.out.println("you have not select any case, number, symbol...SO please start from beginning.");
            return null;
        }

        int iIndex = 0 ;

        for(i = 1; i <= iLength; i++)
        {
            iIndex = randomObj.nextInt(sCombineChar.length());
            sPassword.append(sCombineChar.charAt(iIndex));
        }
        return sPassword;
    }
}

class PasswordGenerator
{
    public static void main(String arg[]) throws NullPointerException
    {
        StringBuilder sRet = new StringBuilder();

        Password pboj = new Password();

        sRet = pboj.generatePass();

        System.out.println("Genearated Password is: "+sRet);
    }
}