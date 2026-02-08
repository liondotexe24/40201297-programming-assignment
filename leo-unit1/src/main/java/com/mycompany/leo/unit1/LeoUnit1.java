/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.leo.unit1;

import java.util.Scanner;

/**
 *
 * @author leohambly
 */
public class LeoUnit1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String[] monthsArray = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        int[] temperature1Array = new int[12];
        int[] temperature2Array = new int[12];

        for (int i = 0; i < 12; i++) //entering user data
        {
           

            System.out.print("enter the temperature " + monthsArray[i] + " for the first year: ");
            temperature1Array[i] = scanner.nextInt();

            System.out.print("enter the temperature " + monthsArray[i] + " for the second year: ");
            temperature2Array[i] = scanner.nextInt();
        }


        
        System.out.println(""); //easier to read
        System.out.println("");
        System.out.println("");

        
        System.out.println("data");
        for (int i = 0; i < 12; i++)//displays the info the user entered
        {
            System.out.printf("%-12s", monthsArray[i]);
        }
        System.out.println("");

        for (int i = 0; i < 12; i++)
        {
            System.out.printf("%-12s", temperature1Array[i]);
        }
        System.out.println("");

        for (int i = 0; i < 12; i++) 
        {
            System.out.printf("%-12s", temperature2Array[i]);
        }
        System.out.println("");

        
        System.out.println(""); //easier to read
        System.out.println("");
        System.out.println("");
        
        
        //buble sort
        System.out.println("sorted data");
        for (int i = 0; i < temperature1Array.length - 1 ; i++) 
        {
            for (int k = 0; k < temperature1Array.length - 1; k++)
            {
                if (temperature1Array[k] > temperature1Array[k+1]) 
                {
                    String tmpMonth = monthsArray[k+1];
                    int tmpTemerature1 = temperature1Array[k+1];
                    int tmpTemerature2 = temperature2Array[k+1];
                    
                    monthsArray[k+1] = monthsArray[k];
                    temperature1Array[k+1] = temperature1Array[k];
                    temperature2Array[k+1] =  temperature2Array[k]; 
                    
                    monthsArray[k] = tmpMonth;
                    temperature1Array[k] = tmpTemerature1;
                    temperature2Array[k] = tmpTemerature2;
                }
            }

        }
        
        
         for (int i = 0; i < 12; i++)//displays the sorted data
        {
            System.out.printf("%-12s", monthsArray[i]);
        }
        System.out.println("");

        for (int i = 0; i < 12; i++)
        {
            System.out.printf("%-12s", temperature1Array[i]);
        }
        System.out.println("");

        for (int i = 0; i < 12; i++) 
        {
            System.out.printf("%-12s", temperature2Array[i]);
        }
        System.out.println("");
        
        
        System.out.println(""); //easier to read
        System.out.println("");
        System.out.println("");
        
              
        
        //linear search
        System.out.print("enter the month you want to search for: ");
        
        String searchMonth = scanner.next();
        
        for(int i=0; i<12;i++)
            {
                if(searchMonth.equals(monthsArray[i]))
                    {
                        System.out.printf("%-12s", temperature1Array[i]);
                        System.out.println("");
                        System.out.printf("%-12s", temperature2Array[i]);
                    }
            }
        
        
        
        
    }
}
