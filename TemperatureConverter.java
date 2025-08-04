/*
    Level 1, Task 1
*/
import java.util.Scanner;

class Temperature
{
    public int iAns ;

    public Temperature()
    {
        iAns = 0;
    }

    public int celsisuToFahrenheit(int iTemp)
    {
        iAns = (iTemp * 9/5)+32;
        return iAns ;
    }

    public int fahrenheitToCelsisu(int iTemp)
    {
        iAns = (iTemp-32)*5/9;
        return iAns ;
    }
}

class TemperatureConverter
{
    public static void main(String[] arg)
    {
        Scanner scannerObj = new Scanner(System.in);
        Temperature t1 = new Temperature();
        int iOption = 0, iTemp = 0, iRet = 0;

        while(true)
        {
            System.out.println("/////////////////////////////////////////////////////");
            System.out.println("0. Stop the application.");
            System.out.println("1. Convert the Temerature from Celsisu To Fahrenheit.");
            System.out.println("2. Convert the Temerature from Fahrenheit To Celsisu.");
            System.out.println("NOTE: Temperature value should be in integer format: 0,1,50,180...");
            System.out.println("/////////////////////////////////////////////////////");
            System.out.println("Enter the option: ");
            iOption = scannerObj.nextInt();
            System.out.println("/////////////////////////////////////////////////////");
            if(iOption == 0)
            {
                System.out.println("Thankyou for using the application.");
                break;
            }
            else if(iOption == 1)
            {
                System.out.println("Enter the temperature in celsisu: ");
                iTemp = scannerObj.nextInt();

                iRet = t1.celsisuToFahrenheit(iTemp);
                System.out.println("Temerature "+iTemp+" is converted from Celsisu To Fahrenheit: "+ iRet+" F");
            }
            else if(iOption == 2)
            {
                System.out.println("Enter the temperature in Fahrenheit: ");
                iTemp = scannerObj.nextInt();

                iRet = t1.fahrenheitToCelsisu(iTemp);
                System.out.println("Temerature "+iTemp+" is converted from Fahrenheit To Celsisu: "+ iRet+" C");
            }
            else 
            {
                System.out.println("! Invalid Option !");
            }
        }
    }
}