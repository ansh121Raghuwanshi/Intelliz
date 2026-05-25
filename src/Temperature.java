
import java.util.Scanner;

public class Temperature {
    public static void main(String[] args) {
        Scanner ii = new Scanner(System.in);
        System.out.println("please enter the temp in C:");
        float tempC = ii.nextFloat();

        float tempF = (tempC * 9/5) + 32;
        System.out.println(tempF);




    }

}
