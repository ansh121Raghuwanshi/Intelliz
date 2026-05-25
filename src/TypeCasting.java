
import java.util.Scanner;
public class TypeCasting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       // float num = input.nextFloat();

        // typecasting
        int num = (int) (67.56f);

//        System.out.println(num);

        // automatic type promotion in expression

         int a = 130;
          byte b = (byte) (a);  // 257 % 256 = 1 remainder
//        System.out.println(b); //At 1:14:00 the range of byte is not 256 its from -128 to 127, the analogy that its doing 257%256 is wrong, its actually considering the last 8 bits of the number 257 converted to binary i.e 00000001 and that's where it is getting the 1. Try using 130 instead of 257 according to Kunal's analogy it should give 130 as 130%256 is 130 but it doesn't, it gives back -126.
//        System.out.println(b);
   //     byte a = 40;
    //    byte b = 50;
     //   byte c = 100;
     //   int d = (a*b) / c;

      //  System.out.println(d);

      //  byte b = 50;
      //  b = b * 2;  this will give an error because in this expression byte automatically changed into int

//  int number = 'A';
  //      System.out.println(number);


         // System.out.println(3 * 4.5);
//
//        byte b = 42;
//        char c = 'a';
//        short s = 1024;
//        int i = 50000;
//        float f = 5.67f;
//        double d = 0.1234;
//        double result = (f * b) + (i / c) - ( d - s);
//        // float + int - double = double
//        System.out.println( (f * b) + " " +(i / c) + " "+ (d - s));
//        System.out.println(result);

    }


}
