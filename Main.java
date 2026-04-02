package org.example;
import java.util.Scanner;
public class Main {
    static void main() {


        //---------------------------------------------------
        // Q1 take 2 numbers from user then apply (+,-,*,/,%)

        Scanner scanner = new Scanner(System.in);
        System.out.println("To calculate 2 numbers");
        System.out.println("Enter first number: ");
        double fNum = scanner.nextInt();

        System.out.println("Enter second number: ");
        double sNum = scanner.nextInt();

        System.out.println(fNum+" + "+sNum+" ="+(fNum+sNum));
        System.out.println(fNum+" - "+sNum+" ="+(fNum-sNum));
        System.out.println(fNum+" * "+sNum+" ="+(fNum*sNum));
        System.out.println(fNum+" / "+sNum+" ="+(fNum/sNum));
        System.out.println(fNum+" % "+sNum+" ="+(fNum%sNum));

        System.out.println(" ");


        //--------------------------------------------------------------------
        // Q2 take number from user then inside 'For loop' number = number * i
        System.out.println("Enter number to multiplication: ");
        int number = scanner.nextInt();

        for (int i = 1; i<=10; i++){
            System.out.println(number +" * "+i+" = "+(number*i));
        }

        System.out.println(" ");



        //-----------------------------------------------------------------------------------------------------------------------------------------
        // Q3 take radius from user then apply law for calculate 'area' ( Math.PI * radius * radius ) then for 'perimeter' ( 2 * Math.PI * radius )
        System.out.print("Enter radius of circle 'ex: 5.5: ");
        double radius = scanner.nextDouble();

        double area = Math.PI * radius * radius;
        double perimeter = 2 * Math.PI * radius;
        System.out.println("Area of circle: "+area);
        System.out.println("Perimeter of circle: "+perimeter);

        System.out.println(" ");



        //---------------------------------------------------------------------------------------------------------------------------------------
        //Q4 take number of integer from user then inside 'For loop' calculate the sum of numbers, then average = n1+n2+n3... / number of integer
        int sum=0;
        System.out.print("Enter numbers of integer to find the average: ");
        int countNum = scanner.nextInt();

        for (int i = 0; i < countNum; i++) {
            System.out.print("Enter number " + (i + 1) + " : ");
            sum += scanner.nextInt();
        }
        double average = (double) sum / countNum;
        System.out.println("The average: " + average);

        System.out.println(" ");



        //-----------------------------------------------------------------------------------------
        // Q5 take 3 numbers then take sum of number 1 and 2 then compare if sum == number 3 or not
        System.out.println("To compare sum of 2 numbers and third number");
        System.out.print("Enter first integer: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second integer: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter third integer: ");
        int num3 = scanner.nextInt();

        int sumOfTwoNum = num1 + num2;

        if (sumOfTwoNum == num3) {
            System.out.println("Sum of " + num1 + " and " + num2 + " is equal " + num3 + ".");
        } else {
            System.out.println("Sum of " + num1 + " and " + num2 + " is NOT equal " + num3 + ".");
        }

        System.out.println(" ");


        //--------------------------------------------------------------------------------------------------------------------------------
        // Q6  take string from user then save it into 'originalString' then set reversedString="" without any letter to save char into it
        // then inside 'For loop' start from last char and save it into reversedString then i-- until i>=0
        scanner.nextLine();
        System.out.print("Enter string to reverse: ");
        String originalString = scanner.nextLine();

        String reversedString = "";

        int length = originalString.length();
        for (int i = length - 1; i >= 0; i--) {
            reversedString = reversedString + originalString.charAt(i);
        }

        System.out.println("Reverse word: " + reversedString);

        System.out.println(" ");


        //-------------------------------------------------------------------------------
        // Q7 thake number from user then apply if (num % 2 == 0) to see if it odd or sum

        System.out.print("Enter number to find is it Odd or Even: ");
        int num = scanner.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is even");
        } else {
            System.out.println(num + " is odd");
        }

        System.out.println(" ");


        //----------------------------------------------------------------------------------------------------------
        // Q8 take number of temperature then apply law of convert from Celsius to fahrenheit -> celsius * 1.8) + 32

        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = (celsius * 1.8) + 32;
        System.out.println(celsius + "°C is " + fahrenheit + "°F");

        System.out.println(" ");


        //------------------------------------------------------------------
        // Q9 take string from user and number of index want to search
        // then check if index valid or not, and print the char at the index

        scanner.nextLine();
        System.out.print("Enter string : ");
        String inputString = scanner.nextLine();

        System.out.print("Enter an index: ");
        int index = scanner.nextInt();

        if (index >= 0 && index < inputString.length()) {
            char character = inputString.charAt(index);
            System.out.println("The character at index " + index + " is: " + character);
        } else {
            System.out.println("Please enter a number between 0 and " + (inputString.length() - 1));
        }

        System.out.println(" ");


        //--------------------------------------------------------------------------
        // Q10 take the width and length from user, and then apply laws to calculate

        System.out.print("Enter the width of rectangle: ");
        double width = scanner.nextDouble();

        System.out.print("Enter the length of rectangle: ");
        double Height = scanner.nextDouble();

        double areas = Height * width;
        double perimeters = 2 * (Height + width);

        System.out.println("Area is: " + areas);
        System.out.println("Perimeter is: " + perimeters);

        System.out.println(" ");


        //----------------------------------------------------------------
        // Q11 take 2 numbers from user then check if (== or != or < or >)
        System.out.println("To compare 2 numbers");
        System.out.print("enter first integer: ");
        int number1 = scanner.nextInt();

        System.out.print("enter second integer: ");
        int number2 = scanner.nextInt();

        if (number1 == number2) {
            System.out.println(number1+" == "+number2);
        }
        if (number1 != number2) {
            System.out.println(number1+" != "+number2);
        }
        if (number1 < number2) {
            System.out.println(number1+" < "+number2);
        }
        if (number1 > number2) {
            System.out.println(number1+" > "+number2);
        }
        if (number1 <= number2) {
            System.out.println(number1+" <= "+number2);
        }
        if (number1 >= number2) {
            System.out.println(number1+" >= "+number2);
        }

        System.out.println(" ");


        //-------------------------------------------------------------------------------------------------------------------------------------------
        // Q12 take total seconds then conver it by total devided by 3600 and then take mod / 60 to find minutes then find seconds by total mod of 60

        System.out.print("Input second: ");
        int totalSeconds = scanner.nextInt();

        int hours= totalSeconds / 3600;
        int minutes= (totalSeconds % 3600) / 60;
        int seconds= totalSeconds % 60;
        System.out.println(hours+":"+minutes+":"+seconds);

        System.out.println(" ");


        //-------------------------------------------------------------------------------
        // Q13 take 4 numbers from user then compare if all 4 number == each other or not
        System.out.println("To compare 4 numbers");
        System.out.print("Enter first number: ");
        int firstNum = scanner.nextInt();

        System.out.print("Enter second integer: ");
        int secondNum = scanner.nextInt();

        System.out.print("Enter third integer: ");
        int thirdNum = scanner.nextInt();

        System.out.print("Enter Fourth integer: ");
        int fourthNum = scanner.nextInt();

        if (firstNum == secondNum && secondNum == thirdNum && thirdNum == fourthNum) {
            System.out.println("equal");
        } else {
            System.out.println("not equal");
        }

        System.out.println(" ");

        //-------------------------------------------------------------------------
        // Q14 take number from user then check if number < 0 or number > 0 or zero
        System.out.print("Enter number to see if positive or negative: ");
        int inputNumber = scanner.nextInt();

        if (inputNumber > 0) {
            System.out.println(inputNumber+" is Positive");
        } else if (inputNumber < 0) {
            System.out.println(inputNumber+" is Negative");

        } else {
            System.out.println(inputNumber+" is Zero");
        }

        System.out.println(" ");

        //--------------------------------------------------------------------------------
        // Q15 take numbers from user and calculate sum of positive and negative and zeros

        int positive = 0, negative = 0, zeros = 0;

        System.out.println("Enter numbers to find sum of it, Write '-1' to get the result");

        while (true) {
            int Inputnum = scanner.nextInt();

            if (Inputnum == -1) {
                break;
            }

            if (Inputnum > 0) {
                positive++;
            } else if (Inputnum < 0) {
                negative++;
            } else {
                zeros++;
            }
        }
        System.out.println("positive= " + positive);
        System.out.println("negative= " + negative);
        System.out.println("zeros= " + zeros);

        System.out.println(" ");

        //-------------------------------------------------------------------------------------------------------------------------------------------------------
        // Q16 take number from user and set reversed = 0, then inside 'while' find last integer then save it into reversed, then delete the last index of integer

        System.out.print("Enter number to reverse :");
        int orginalNumber = scanner.nextInt();
        int reversed = 0;

        while (orginalNumber != 0) {
            int digit = orginalNumber % 10;
            reversed = reversed * 10 + digit;
            orginalNumber /= 10;
        }
        System.out.println("After " + reversed);

        System.out.println(" ");

        //--------------------------------------------------------------------------------------------------------------------------------------
        // Q17 take numbers from user and then start idetify max, min then find smallest and largest by if (nextVal > max) max = nextVal;
        //                                                                                              if (nextVal < min) min = nextVal;

        System.out.println("Enter Number to find largest, Write 0 to stop:");
        int currentInput = scanner.nextInt();

        if (currentInput == 0) {
            System.out.println("You did not enter any numbers.");
        } else {
            int maxValue = currentInput;
            int minValue = currentInput;

            while (true) {
                int nextVal = scanner.nextInt();

                if (nextVal == 0) {
                    break;
                }

                if (nextVal > maxValue) {
                    maxValue = nextVal;
                }

                if (nextVal < minValue) {
                    minValue = nextVal;
                }
            }

            System.out.println("The largest is: " + maxValue);
            System.out.println("The smallest is: " + minValue);
        }

        // Q18 take string from user then idetify max, min char
        //     then 'For loop' start from first chat and save it into currentChar with ignore spacees
        //     then compare char if there is repeated letters will currentCount++
        //     then update value of max char by the sum of currentCount


        System.out.print("Enter string to find The most frequently repeated letter: ");
        String text = scanner.nextLine();

        char maxChar = ' ';
        int maxCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);

            if (currentChar == ' ') continue;

            int currentCount = 0;

            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == currentChar) {
                    currentCount++;
                }
            }

            if (currentCount > maxCount) {
                   maxCount = currentCount;
                maxChar = currentChar;
            }
        }

        if (maxCount > 0) {
            System.out.println("The most frequently repeated letter is '" + maxChar + "' for " + maxCount + " Time");
        } else {
            System.out.println("You did not enter valid string");
        }


    }
}
