import java.util.Scanner;

      class box{
        double height;
        double width;
        double depth;
        box(double h, double w, double d){
            height = h;
            width = w;
            depth = d;
        }
        double getVolume(){
            return height*width*depth;
        }
        void display(){
            System.out.println("The volume is : "+getVolume());
        }
    }
    public class ASSIN2 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the height : ");
            double h1 = sc.nextDouble();
            System.out.print("Enter the width : ");
            double w1 = sc.nextDouble();
            System.out.print("Enter the depth : ");
            double d1 = sc.nextDouble();
            box b1 = new box(h1,w1,d1);
            b1.display();
}
    }

