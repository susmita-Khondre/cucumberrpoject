package com.HackerRankProblem;

import java.util.Scanner;

public class EfElseFindEvenOddNumber {

    public static void main(String[] args) {
        Scanner SC=new Scanner(System.in);
        System.out.println("Please enter valid Number= ");
        
        int num=SC.nextInt();
        
            if(num%2!=0) {
            
                System.out.println("Num is Weird");
            }  
            
            else if((num%2==0)&& num>=2 && num<=5) 
            {
                
                
                System.out.println("Num is not Weird");
        
        } 
            	
            else if((num%2==0)&& num>=6 && num<=20) 
            {
                
                
                    System.out.println("Num is Weird");
            
            }
            else if((num%2==0)&&  num>=20) 
            {
                
                
                    System.out.println("Num is not Weird");
            
            }
                      
    }            

    }
    


            
    


