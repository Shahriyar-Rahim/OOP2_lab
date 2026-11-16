package Problem_3;


abstract class TourMember {
    String memberName;
    int daysOnTOur;

    public TourMember(String memberName, int daysOnTOur) {
        this.memberName = memberName;
        this.daysOnTOur = daysOnTOur;
    }

    public abstract double budgetNeeded();

    public final void showBasicInfo() {
        System.out.println("Memeber Name: " + memberName + ", Days on TOur: " + daysOnTOur);
    }
}

class Learner extends TourMember {
    int siteVisits;

    public Learner(String name, int d, int sv){
        super(name, d);
        this.siteVisits = sv;
    }

    @Override
    public double budgetNeeded() {
        return (daysOnTOur * (600 + siteVisits * 120));
    }
}

class SuperVisor extends TourMember {
    double dailyAllowence;

    public SuperVisor(String mn, int d, double dl){
        super(mn, d);
        this.dailyAllowence = dl;
    }

    @Override
    public double budgetNeeded() {
        return (daysOnTOur * (dailyAllowence + 400));
    }
}

public class Main {
    public static void main(String[] args) {
        Learner l = new Learner("dkjf ", 4, 5);
        SuperVisor s = new SuperVisor("AKF", 5, 23434.00);

        l.showBasicInfo();

        double learnerBudget = l.budgetNeeded();
        System.out.println("Calculated Budget Needed: BDT " + learnerBudget);

        s.showBasicInfo();
        double sB  = s.budgetNeeded();
        System.out.println("dff: " + sB);

        double totalB = learnerBudget + sB;
        System.out.println("Total Tour Budget Needed: BDT " + totalB);
    }
}
