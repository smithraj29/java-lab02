
    class subtraction{
        int subtract(int a,int b){
            return a-b;
        }
        float subtract(float a, float b){
            return a - b;
        }
        float subtract(float a, float b,float c){
            return a-b-c;
        }
        double subtract(double a, int b){
            return a-b;
        }
    }
    public class ASSIN4
    {
        public static void main(String[] args){
            subtraction s = new subtraction();
            System.out.println("Difference of two integer is : "+s.subtract(21,10));
            System.out.println("Difference of two float is : "+s.subtract(21.23f,10.12f));
            System.out.println("Difference of three float is : "+s.subtract(21.1f,10.2f,21.3f));
            System.out.println("Difference of two double is : "+s.subtract(21.23,10));
}
    }

