/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.leo40201297;

import java.util.Scanner;

/**
 *
 * @author leohambly
 */
public class Leo40201297 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int[] userInput = new int[10];

        for (int i = 0; i < userInput.length; i++) //getting the user input
        {
            System.out.print("Enter a number: ");
            userInput[i] = scanner.nextInt();
        }

        
        for (int i = 0; i < userInput.length - 1; i++) // bouble sort
        {
            for (int k = 0; k < userInput.length - 1; k++) 
            {
                if (userInput[k] > userInput[k + 1]) 
                {
                    int temporary = userInput[k + 1];
                    userInput[k + 1] = userInput[k];
                    userInput[k] = temporary;
                }
            }
        }
        
        for (int i = 0; i < userInput.length; i++) //outputting sorted data
        {
            System.out.print(userInput[i] + ", ");
        }
        

    }
}
