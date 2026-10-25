package variable_in_Interface;

interface Calculator {
    int num1 = 10;
    int n2 = 45;

    void calculate();
}

class Addition implements Calculator{
    @Override
    public void calculate() {
        int sum = n2 + num1;
        System.out.println(sum);
    }
}

public class Main {
    static void main() {
        Addition a = new Addition();
        a.calculate();
        System.out.println(Calculator.n2);
        System.out.println(Calculator.num1);

//        Calculator.n2 = 466; it is not possible
    }
}
