import java.util.Scanner;


    class Student{
        int roll;
        String name;
        float cgpa;

        float getCgpa(){
            return cgpa;
        }
        String getName(){
            return name;
        }

        void Input(Scanner sc){
            System.out.print("Enter the roll : ");
            roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter the Name : ");
            name = sc.nextLine();
            System.out.print("Enter the cgpa : ");
            cgpa = sc.nextFloat();
        }
        void Display(){
            System.out.println(roll+"\t"+name+"\t"+cgpa);
        }
    }
    public class ASSIN5 {
        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter the number of Student :- ");
            int n = sc.nextInt();
            Student[] s1 = new Student[n];
            for(int i = 0; i < n;i++){
                System.out.println("Enter the detail of "+(i+1)+" Student.");
                s1[i] = new Student();
                s1[i].Input(sc);
            }
            System.out.println("Roll\tName\tCGPA");
            for(int i =0; i < n; i++){
                s1[i].Display();
            }
            int minIndex = 0;
            for(int i = 1; i < n; i++){
                if(s1[i].getCgpa() < s1[minIndex].getCgpa()){
                    minIndex = i;
                }
            }
            System.out.println("The lowest cgpa carrie's student name is : "+s1[minIndex].getName());


    }
}
