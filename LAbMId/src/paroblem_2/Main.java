package paroblem_2;

class LightHouse{
    private final String name;
    private int beamPower;
    private static int totalLightHouses = 0;
    private static final int MAX_POWER = 100;

    public LightHouse(String name, int beamPower) {
        this.name = name;
        if(beamPower > MAX_POWER) {
            System.out.println("POwer limit exceeded for " + name + "! Setting to MAX_POWER");
            this.beamPower = MAX_POWER;
        } else {
            this.beamPower = beamPower;
        }
        totalLightHouses++;
    }

    public LightHouse(String name) {
        this(name, 10);
    }

    public int getBeamPower() {
        return beamPower;
    }

    public void setBeamPower(int beamPower) {
        if(beamPower > MAX_POWER){
            System.out.println("Power limit exceeded");
        } else this.beamPower = beamPower;
    }

    public static void showTotal() {
        System.out.println("TOtal lighthoses: " + totalLightHouses);
    }

    public void showInfo() {
        System.out.println("Lighthouse name: " + name + ", Beam Power: " + beamPower + " kw");
    }
}

public class Main {
    static void main() {
        LightHouse l1 = new LightHouse("North", 75);
        LightHouse l2 = new LightHouse("East", 90);
        LightHouse l3 = new LightHouse("Agdb");

        l1.setBeamPower(150);
        l1.setBeamPower(80);

        System.out.println("\nLighthouse Details:");
        l1.showInfo();
        l2.showInfo();
        l3.showInfo();

        System.out.println("\nSystem Summary");
        LightHouse.showTotal();
    }
}
