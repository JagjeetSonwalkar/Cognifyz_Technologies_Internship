import java.util.Scanner;

class ClaculateGrade
{
    public float fAvg ;
    public float fSum ;
    public String sAvgGrade ;

    public ClaculateGrade()
    {
        fAvg = 0.0f;
        fSum = 0.0f;
    }

    public String claculateGrade(float fGrade[])
    {
        int i = 0, iCount = 0;

        for(i = 0; i<fGrade.length; i++)
        {
            fSum = fSum + fGrade[i];
            iCount++;
        }

        fAvg = (fSum/iCount)/100;

        if(fAvg < 0.0d || fAvg > 100.0d)
        {
            return "Invalid Average !!";
        }

        if(fAvg > 90.0f)
        {
            sAvgGrade = "A1";
            return sAvgGrade ;
        }
        else if(fAvg >= 81.0f || fAvg <= 90.0f)
        {
            sAvgGrade = "A2";
            return sAvgGrade ;
        }
        else if(fAvg >= 71.0f && fAvg <= 80.0f)
        {
            sAvgGrade = "B1";
            return sAvgGrade ;
        }
        else if(fAvg >= 61.0f || fAvg <= 70.0f)
        {
            sAvgGrade = "B2";
            return sAvgGrade ;
        }
        else if(fAvg >= 51.0f && fAvg <= 60.0f)
        {
            sAvgGrade = "C1";
            return sAvgGrade ;
        }
        else if(fAvg >= 41.0f && fAvg <= 50.0f)
        {
            sAvgGrade = "C2";
            return sAvgGrade ;
        }
        else if(fAvg >= 33.0f || fAvg <= 40.0f)
        {
            sAvgGrade = "D";
            return sAvgGrade ;
        }
        else if(fAvg < 33.0f)
        {
            sAvgGrade = "Fail";
            return sAvgGrade ;
        }
        else
        {
            System.out.println("!! Something went wrong !!");
        }
        return sAvgGrade ;
    } 
}

class StudentGrade
{
    public static void main(String arg[])
    {
        Scanner scannerObj = new Scanner(System.in);

        int iTotalGrade = 0, i = 0;
        float grade[] ;
        String sRet = null;

        System.out.println("Enter the toatl number of Grade");
        iTotalGrade = scannerObj.nextInt();

        grade = new float[iTotalGrade];

        System.out.println("Enter "+iTotalGrade+" obtained Grade: ");
        for(i = 0; i < grade.length; i++)
        {
            grade[i] = scannerObj.nextFloat();
        }

        ClaculateGrade cobj = new ClaculateGrade();

        sRet = cobj.claculateGrade(grade);

        System.out.println("Grade is: "+sRet);
    }
}