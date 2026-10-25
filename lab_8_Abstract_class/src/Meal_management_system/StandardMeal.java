package Meal_management_system;

class StandardMeal implements Meal {
    String name;
    double basePrice;

    @Override
    public double calculateCost(){
        return basePrice * 1.2;
    }

    @Override
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println();
    }
}
