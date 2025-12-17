 class countObject{
        static int count = 0;
        countObject(){
            count++;
        }
        public static void Display(){
            System.out.println("The number of object : "+count);
        }
    }
    public class ASSIN3 {
        public static void main(String[] args){
            countObject o1 = new countObject();
            countObject o2 = new countObject();
            countObject o3 = new countObject();

            countObject.Display();
}
    }


