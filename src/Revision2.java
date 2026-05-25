import java.util.Scanner;

public class Revision2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter  a number");
        int num = in.nextInt();
        for (int i = 1; i <=num ; i++) {
            if(num % i==0){
                System.out.print(i + " ");
            }
        }

//        System.out.println("enter a number");
//        int num;
//        int sum = 0;
//        while(true){
//            num = in.nextInt();
//            if(num==0){
//                break;
//            }
//            sum= sum +num;
//        }
//
//        System.out.println(sum);


//        int max = Integer.MIN_VALUE;
//        int num;
//
//        while (true) {
//            num = in.nextInt();
//            if (num == 0) {
//                break;
//            }
//            if (num > max) {
//                max = num;
//            }
//        }
//
//        System.out.println("Largest number entered: " + max);

//        System.out.println("enter number");
//        int num=in.nextInt() ;
//        int product = 1;
//        for (int i = 1; i <=num ; i++) {
//
//            product=product*i;
//        }
//
//        System.out.println(product);




//                System.out.println("Enter numbers (end with 0):");
//                double sum = 0;
//                int count = 0;
//
//                while (true) {
//                    int num = in.nextInt();
//                    if (num == 0) break; // stop when user enters 0
//                    sum += num;
//                    count++;
//                }
//
//                if (count > 0) {
//                    double average = sum / count;
//                    System.out.println("Average: " + average);
//                } else {
//                    System.out.println("No numbers entered.");
//                }

//        System.out.println("enter original price");
//        double original = in.nextDouble();
//        System.out.println("enter discount percentage");
//        double discount = in.nextDouble();
//        double discountPrice=(discount/100)*original;
//        double finalPrice = original-discountPrice;
//        System.out.println(finalPrice);

//        System.out.println("enter value of x1");
//        double x1= in.nextDouble();
//
//        System.out.println("enter value of x2");
//        double x2= in.nextDouble();
//
//        System.out.println("enter value of y1");
//        double y1= in.nextDouble();
//
//        System.out.println("enter value of y2");
//        double y2= in.nextDouble();
//
//    double distance=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
//        System.out.println(distance);

//        System.out.println("enter initial value");
        double initialValue = in.nextDouble();
//        System.out.println("enter depreciation rate ");
        double rate=in.nextDouble();
//        System.out.println("enter time in years");
        int time = in.nextInt();
        double value = initialValue*(Math.pow(1-(rate/100),time));
//        System.out.println(value);
    }

}
