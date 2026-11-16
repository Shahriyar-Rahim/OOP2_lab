package CustomException;

class InvalidAgeExcception extends Exception {
   InvalidAgeExcception(String message){
       super(message);
   }
}

public class Main {
    static void main() {
        int age = -5;
        try {
            if(age < 0){
                throw new InvalidAgeExcception("Age is invalid");
            }
        } catch (InvalidAgeExcception e) {
            System.out.println(e.getMessage());
        }
    }

}
