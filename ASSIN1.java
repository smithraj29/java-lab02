import java.util.Scanner;
class oddEven{
    int odd = 0;
    int even = 0;

    public void countOddEven(String[] args){
        if(args.length != 10){
            System.out.println("Enter exactly 10 number :- ");
            return ;
        }
        for(int i = 0 ; i < args.length;i++){
            int num = Integer.parseInt(args[i]);
            if(num % 2 == 0) even++;
            else odd++;
        }
    }
    void Display(){
        System.out.println("The number of odd is :- "+odd);
        System.out.println("The number of Even is : "+even);
    }
}
public class ASSIN1 {
    public static void main(String[] args){
        oddEven o1 = new oddEven();
        o1.countOddEven(args);
        o1.Display();;
    }
}