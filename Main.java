import java.util.Scanner;

class CalculateSum {
    //Instance Variable
    int num1, num2, num3;
    
    //Constructor
    public CalculateSum(int num1, int num2, int num3) {
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
        
    }
    //Instance or Display Method
    public void displaySum() {
        System.out.print("The total sum is: " + (num1 + num2 + num3));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[] num = new int[3];
        
        for (int i = 0; i < num.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            num[i] = input.nextInt();
        }
        
        //Instantiate Obj
        CalculateSum sum = new CalculateSum(num[0], num[1], num[2]);
        sum.displaySum();
        
    }
}
