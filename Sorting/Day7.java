/*Question 2 : Write a method named isEven that accepts an int argument. The method 
should return true if the argument is even, or false otherwise. Also write a program to test 
your method.
Question 3: Palindrome*/
import java.util.*;

public class Day7{
    public static boolean isEven(int number){
        boolean isEven=number%2==0?true:false;
        return isEven;
    }
    public static boolean isCorrect(){
        boolean isCorrect=true;
        int[] numbers={1,2,3,4,5,6,7,8,9};
        boolean[] answers={false,true,false,true,false,true,false,true,false};
        for(int i=0;i<numbers.length;i++){
            if(isEven(numbers[i])!=answers[i]){
                isCorrect=false;
                return isCorrect;
            }
        }
        return isCorrect;

    }
    public static String stringBinaryToDecimal(int decimal){
        String binary="";
        while(decimal!=0){
            binary=decimal%2+binary;
            decimal/=2;
        }
        return binary;
    }
    public static int intbinaryToDecimal(int decimal){
        int binary=0;
        int place=1;
        while(decimal>0){
            binary+=(decimal%2)*Math.pow(10,place-1);
            decimal/=2;
            place++;
        }

        return binary;
    }
    //Does not work for leading zeroes
    public static boolean isPalindromeI(int number){

        boolean isPalindrome=true;
        //493233
        int div=1;
        while(number/div>=10){
            div*=10;
        }
        while(number>0){
            //check first and last digit
            if(number%div!=number%10 ){
                isPalindrome=false;
            }
            //remove first and the last digit
            number=(number%div)/10;  //(removed the first digit )/removed the last digit
            div/=100; // remove zeroes for both first and the last digit 
        }

        return isPalindrome;
    }
    //half reverse
    public static boolean isPalindrome(int number){
        boolean isPalindrome=true;
        int halfReverse=0;
        while(halfReverse<number){
            halfReverse=number%10;
            number/=10;
        }
        isPalindrome=(halfReverse==number)||(halfReverse/10==number)?true:false;



        return isPalindrome;

    }
    public static void main(String[] args){
        // System.out.println(isCorrect()?"Its Working":"Its not working");

        System.out.println(isPalindrome(1010101)?"It's Palindrome":"It's not Palindrome");
        }
}