import java.util.Scanner;

class PalindromeChecker
{
    public static Boolean checkPalindrome(String sValue)
    {  
        String sIgonreSpaceString = sValue.replaceAll("\\s",""); // remove the space from the string    

        Boolean bRet = true;

        int i = sValue.length()-1 , j = 0 ;

        while(j < i)
        {
            if(sValue.charAt(j) != sValue.charAt(i))
            {
                bRet = false;
            }
            i--;
            j++;
        }
        return bRet ;
    }

    public static void main(String[] arg)
    {
        Scanner scannerObj = new Scanner(System.in);

        int iOption = 0;
        String sWord = null;
        Boolean bRet = false;

        while(true)
        {
            System.out.println("/////////////////////////////////////////////////////");
            System.out.println("0. Stop the application.");
            System.out.println("1. check Palindrome.");
            System.out.println("/////////////////////////////////////////////////////");
            System.out.println("Enter the option: ");
            iOption = scannerObj.nextInt();
            scannerObj.nextLine();
            System.out.println("/////////////////////////////////////////////////////");
            if(iOption == 0)
            {
                System.out.println("Thankyou for using the application.");
                break;
            }
            else if(iOption == 1)
            {
                System.out.println("Enter the word or pharase.");
                sWord = scannerObj.nextLine().toLowerCase();

                bRet = checkPalindrome(sWord);

                if(bRet == true)
                {
                    System.out.println();
                    System.out.println(sWord+" is a Palindome.");
                    System.out.println();
                }
                else
                {
                    System.out.println(sWord+" is a NOT Palindome !!");
                }
            }
            else 
            {
                System.out.println("! Invalid Option !");
            }
        }
    }
}