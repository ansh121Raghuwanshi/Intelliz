import java.util.Scanner;

public class Revision {
    public static void main (String[] args) {
        Scanner in = new Scanner(System.in);
//        System.out.println("pls input a number");
//
//        int num = in.nextInt();
//        if (num % 2 ==0){
//            System.out.println( num + "number is even");
//        }
//       else {
//            System.out.println(num + "number is odd");
//        }
//        System.out.println("plz enter a name ");
//        String name = in.nextLine();
//        System.out.println("Hello "+ name +  "Welcome!");

//        System.out.print("enter principle amount");
//        double principal = in.nextDouble();
//        System.out.print("enter time in years ");
//        double time = in.nextDouble();
//        System.out.print("enter rate per annum");
//        double rate = in.nextDouble();
//        double simpleInterest = (principal*time*rate)/100;
//        System.out.println(simpleInterest);

//        System.out.print("Enter first number: ");
//        double num1 = in.nextDouble();
//        System.out.print("Enter second number: ");
//        double num2= in.nextDouble();
//        System.out.print("Enter operator (+, -, *, /): ");
//      char op = in.next().charAt(0);
//      double ans = 0;
//      if (op == '+'){
//          ans = num1+num2;
//      }
//        if (op == '-'){
//            ans = num1-num2;
//        }
//        if (op == '*'){
//            ans = num1*num2;
//        }
//        if (op == '/'){
//            ans = num1/num2;
//        }
//        System.out.println("ans is"+ ans);

//        System.out.println("enter first number");
//        int num1 = in.nextInt();
//        System.out.println("enter second number");
//        int num2 = in.nextInt();
//        int largeNum = num1;
//        if (num2 > num1) {
//            largeNum = num2;
//        }
//        System.out.println(largeNum);


//        System.out.print("Enter amount in INR: ");
//        double inr = in.nextDouble();
//        double exchangeRate = 83.0;
//        double usd = inr / exchangeRate;
//        System.out.println(usd);

//

//        int n =  4759775;
//        int count = 0;
//        while(n >0){
//            int rem = n % 10;
//            if (rem == 7){
//                count++;
//            }
//           n =n /10;
//
//        }

//        System.out.println(count);

//        int n = 2377484;
//        int ans  = 0;
//while (n > 0){
//    int rem = n % 10;
//    n = n /10;
//    ans = ans * 10 + rem;
//
//}
//        System.out.println(ans);

//        System.out.println("enter a string");
//        String input = in.nextLine();
//        String reverse = new StringBuilder(input).reverse().toString();
//        if(input.equals(reverse)){
//            System.out.println("string is palindrone");
//        }
//        System.out.println("string is not ");
        
        boolean ans = isPalindrome(121);
        System.out.println(ans);
    }

        static boolean isPalindrome (int number) {

            int original = number;
            int reversed = 0;

            while (number > 0) {
                int digit = number % 10;
                reversed = reversed * 10 + digit;
                number /= 10;
            }

            return original == reversed;
        }


}
