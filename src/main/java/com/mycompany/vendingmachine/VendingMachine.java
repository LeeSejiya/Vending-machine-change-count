
package com.mycompany.vendingmachine;
import java.util.Scanner;

/**
 *
 * @author Krisha
 */

enum Coin{
    ONE, TWO, FIVE, TEN;
}

public class VendingMachine {

    public static void main(String[] args) {
        int price = 15;
        int total = 0;
        Scanner sc = new Scanner(System.in);
        
        System.out.println("___________________________________");
        System.out.println("Snack Price ---------------------15");
        System.out.println("___________________________________");
        System.out.println("Insert the coin of ONE, TWO, FIVE, TEN");
        
       while(total < price){
           System.out.println("Insert Coin: ");
           String input = sc.next().toUpperCase();
           
           Coin coin = Coin.valueOf(input);
           
           int value = switch(coin){
               case ONE -> 1;
               case TWO -> 2;
               case FIVE -> 5;
               case TEN -> 10;
           };
           
           total += value;
           System.out.println("Total so far: " + total);
           
       }
        
       int change = total - price;
       System.out.println("Change to return: " + change);
       
       sc.close();
    }
}
