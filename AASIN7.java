import java.util.Scanner;
class RectangleData{
    double length;
    double breadth;
    RectangleData(){
        length = 0;
        breadth = 0;
    }
    RectangleData(double l, double b){
        length = l;
        breadth = b;
    }
    double getArea(){
        return length*breadth;
    }
}
public class AASIN7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length : ");
        double l1 = sc.nextDouble();
        System.out.print("Enter the breadth : ");
        double b1 = sc.nextDouble();
        RectangleData r1 = new RectangleData();
        System.out.println("The area is r1 :- "+r1.getArea());
        RectangleData r2 = new RectangleData(l1,b1);
        System.out.println("The area is r2 :- "+r2.getArea());
    }
}