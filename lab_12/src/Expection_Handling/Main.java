package Expection_Handling;

//an unexpected event that occurs while the program is running

public class Main {
    static void main() throws ArithmeticException {
        int[] x = {5,10,25};
        int y = 5;
        try {
            Thread.sleep(3000);
            System.out.println("Start");
        } catch (InterruptedException e){
            System.out.println(e.getMessage());
        }

        try {
//            int z = x/y;
//            System.out.println(z);
            System.out.println("Lesft"+100/x[y]);
        } catch (ArithmeticException e) {
            System.out.println("You are dividing by zero");
            System.out.println(e.getMessage());
            System.out.println(e);
            e.printStackTrace();
        }


        System.out.println("End");
    }
}
