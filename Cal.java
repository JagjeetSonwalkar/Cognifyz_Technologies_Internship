
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

import java.lang.Math.*;

import java.math.*;

class Calculator implements ActionListener
{
    public JFrame frameObj;
    public JButton addButton, subButton, divButton, mulButton, modButton, graterThanButton, lessThanButton, equalToButton, piButton, eButton, 
    squareButton, cubeButton, userSquareButton, factButton, sinButton, cosButton, tanButton, secButton, cscButton, cotButton;

    public JTextField firstNumberTextF, secondNumberTextF;
    public JLabel displayAnsLable;

    public Calculator(String title, int lSize, int wSize)
    {
        frameObj = new JFrame(title);
        frameObj.setSize(lSize, wSize);
        frameObj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frameObj.setLayout(null);

        /////////////////////////////////////////////////////////////////
        addButton = new JButton("+");
        subButton = new JButton("-");
        divButton = new JButton("/");
        mulButton = new JButton("*");
        modButton = new JButton("%");
        graterThanButton = new JButton("MAX");
        lessThanButton = new JButton("MIN");
        equalToButton = new JButton("=");
        piButton = new JButton("PI");
        eButton = new JButton("e");
        squareButton = new JButton("x^2");
        cubeButton = new JButton("x^3");
        userSquareButton = new JButton("x^y");
        factButton = new JButton("n!");
        sinButton = new JButton("sin");
        cosButton = new JButton("cos");
        tanButton = new JButton("tan");
        secButton = new JButton("sec");
        cscButton = new JButton("scs");
        cotButton = new JButton("cot");              
        ////////////////////////////////////////////////////////////////
        addButton.setBounds(10,120,60,40);
        subButton.setBounds(80,120,60,40);
        divButton.setBounds(150,120,60,40);
        mulButton.setBounds(220,120,60,40);
        modButton.setBounds(290,120,60,40);

        graterThanButton.setBounds(10,180,60,40);
        lessThanButton.setBounds(80,180,60,40);
        equalToButton.setBounds(150,180,60,40);
        piButton.setBounds(220,180,60,40);
        eButton.setBounds(290,180,60,40);

        squareButton.setBounds(10,240,60,40);
        cubeButton.setBounds(80,240,60,40);
        userSquareButton.setBounds(150,240,60,40);
        factButton.setBounds(220,240,60,40);
        sinButton.setBounds(290,240,60,40);

        cosButton.setBounds(10,300,60,40);
        tanButton.setBounds(80,300,60,40);
        secButton.setBounds(150,300,60,40);
        cscButton.setBounds(220,300,60,40);
        cotButton.setBounds(290,300,60,40);    
        ////////////////////////////////////////////////
        frameObj.add(addButton);
        frameObj.add(subButton);
        frameObj.add(divButton);
        frameObj.add(mulButton);
        frameObj.add(modButton);
        frameObj.add(graterThanButton);
        frameObj.add(lessThanButton);
        frameObj.add(equalToButton);
        frameObj.add(piButton);
        frameObj.add(eButton);
        frameObj.add(squareButton);
        frameObj.add(cubeButton);
        frameObj.add(userSquareButton);
        frameObj.add(factButton);
        frameObj.add(sinButton);
        frameObj.add(cosButton);
        frameObj.add(tanButton);
        frameObj.add(secButton);
        frameObj.add(cscButton);
        frameObj.add(cotButton);
        ////////////////////////////////////////////////////////////////
        firstNumberTextF = new JTextField();
        secondNumberTextF = new JTextField();

        firstNumberTextF.setBounds(80,30,100,40);
        secondNumberTextF.setBounds(200,30,100,40);

        frameObj.add(firstNumberTextF);
        frameObj.add(secondNumberTextF);
        ///////////////////////////////////////////////////////////////////
        displayAnsLable = new JLabel();

        displayAnsLable.setBounds(10,60,400,50);

        frameObj.add(displayAnsLable);
        
        displayAnsLable.setText("ANSWER");
        //////////////////////////////////////////////////////////////////
        addButton.addActionListener(this);
        subButton.addActionListener(this);
        divButton.addActionListener(this);
        mulButton.addActionListener(this);
        modButton.addActionListener(this);
        graterThanButton.addActionListener(this);
        lessThanButton.addActionListener(this);
        equalToButton.addActionListener(this);
        piButton.addActionListener(this);
        eButton.addActionListener(this);
        squareButton.addActionListener(this);
        cubeButton.addActionListener(this);
        userSquareButton.addActionListener(this);
        factButton.addActionListener(this);
        sinButton.addActionListener(this);
        cosButton.addActionListener(this);
        tanButton.addActionListener(this);
        secButton.addActionListener(this);
        cscButton.addActionListener(this);
        cotButton.addActionListener(this);
        /////////////////////////////////////////////////////////////////////
        frameObj.setVisible(true);
    }

    public void actionPerformed(ActionEvent actionEventObj)
    {
        Float fNo1 = 0.0f, fNo2 = 0.0f, fAns = 0.0f;
        Double dNo1 = 0.0d, dNo2 = 0.0d, dAns = 0.0d;
        Integer iNo1 = 0, iNo2 = 0, iAns = 0;
        long lNo1 = 0L, lNo2 = 0L, lAns = 0L;

        if(actionEventObj.getSource() == addButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            fAns = fNo1 + fNo2 ;
            displayAnsLable.setText("Addition is: "+fAns);
        }
        else if(actionEventObj.getSource() == subButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            fAns = fNo1 - fNo2 ;
            displayAnsLable.setText("Subtration is: "+fAns);
        }
        else if(actionEventObj.getSource() == mulButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            fAns = fNo1 * fNo2 ;
            displayAnsLable.setText("Multiplication is: "+fAns);
        }
        else if(actionEventObj.getSource() == divButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            fAns = fNo1 / fNo2 ;
            displayAnsLable.setText("Division is: "+fAns);
        }
        else if(actionEventObj.getSource() == modButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            if(fNo2 != 0)
            {
                fAns = fNo1 % fNo2 ;
                displayAnsLable.setText("Mod is: "+fAns);
            }
            else
            {
                displayAnsLable.setText("Can't mod by zero !");
            }     
        }
        else if(actionEventObj.getSource() == graterThanButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            if(fNo1 > fNo2)
            {
                fAns = fNo1;
            }
            else 
            {
                fAns = fNo2 ;
            }

            displayAnsLable.setText("Greater number is: "+fAns);
        }
        else if(actionEventObj.getSource() == lessThanButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            if(fNo1 < fNo2)
            {
                fAns = fNo1;
            }
            else 
            {
                fAns = fNo2 ;
            }

            displayAnsLable.setText("Smaller number is: "+fAns);
        }
        else if(actionEventObj.getSource() == equalToButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            if(fNo1.equals(fNo2))
            {
                displayAnsLable.setText("Number are equal");
            }
            else 
            {
                displayAnsLable.setText("Number are not equal");
            }
        }
        else if(actionEventObj.getSource() == piButton)
        {
            fAns = 3.1415926535897932384626433832795f;

            displayAnsLable.setText("PI value: "+fAns);
        }
        else if(actionEventObj.getSource() == eButton)
        {
            fAns = 2.7182818284590452353602874713527f;

            displayAnsLable.setText("e value: "+fAns);
        }
        else if(actionEventObj.getSource() == squareButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());

            fAns = fNo1 * fNo1 ;
            displayAnsLable.setText("Square is: "+fAns);
        }
        else if(actionEventObj.getSource() == cubeButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());

            fAns = fNo1 * fNo1 * fNo1;
            displayAnsLable.setText("Square is: "+fAns);
        }
        else if(actionEventObj.getSource() == userSquareButton)
        {
            fNo1 = Float.parseFloat(firstNumberTextF.getText());
            fNo2 = Float.parseFloat(secondNumberTextF.getText());

            fAns = 1.0f;

            if(fNo2 > 10.0f)
            {
                displayAnsLable.setText("please enter the y in range of (0-10)");
            }
            else
            {
                for(int i = 1; i <= fNo2; i++)
                {
                    fAns = fAns * fNo1;
                }
                displayAnsLable.setText("x^y is: "+fAns);
            }
        }
        else if(actionEventObj.getSource() == factButton)
        {
            lNo1 = Long.parseLong(firstNumberTextF.getText());
            lAns = 1;

            if(lNo1 < 0)
            {
                displayAnsLable.setText("factroial not defined for-ve number.");
            }
            else
            {
                for(int i = 1; i <= lNo1; i++)
                {
                    lAns *= i;  
                }
                displayAnsLable.setText("factroial: "+lAns);
            }
        }
        else if(actionEventObj.getSource() == sinButton)
        {
            dNo1 = 0.0d ;

            dNo1 = Double.parseDouble(firstNumberTextF.getText());
            dAns = Math.sin(dNo1);
            displayAnsLable.setText("Result: " + dAns);
        }
        else if(actionEventObj.getSource() == cosButton)
        {
            dNo1 = Double.parseDouble(firstNumberTextF.getText());
            dAns = Math.cos(dNo1);
            displayAnsLable.setText("Result: " + dAns);
        }
        else if(actionEventObj.getSource() == tanButton)
        {
            dNo1 = Double.parseDouble(firstNumberTextF.getText());
            if(dNo1 == 90)
            {
                displayAnsLable.setText("Result: INFINITE");
            }
            else
            {
                dAns = Math.tan(dNo1);
                displayAnsLable.setText("Result: " + dAns);
            }
        }
        else if(actionEventObj.getSource() == secButton)
        {
            dNo1 = Double.parseDouble(firstNumberTextF.getText());
            dAns = 1 / Math.cos(dNo1);
            displayAnsLable.setText("Result: " + dAns);
        }
        else if(actionEventObj.getSource() == cscButton)
        {
            dNo1 = Double.parseDouble(firstNumberTextF.getText());
            dAns = 1 / Math.sin(dNo1);
            displayAnsLable.setText("Result: " + dAns);
        }
        else if(actionEventObj.getSource() == cotButton)
        {
            dNo1 = Double.parseDouble(firstNumberTextF.getText());
            dAns = Math.cos(dNo1) / Math.sin(dNo1);
            displayAnsLable.setText("Result: " + dAns);
        }

    }

    public void windowClosing(WindowEvent obj)
    {
        System.exit(0);
    }
}

class Cal
{
    public static void main(String arg[])
    {
        Calculator cobj = new Calculator("my Calculater",400,400);
    }
}