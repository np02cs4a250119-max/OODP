package week_3;

public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() + 1;
    }

    public void extraTraining() {
        System.out.println("Extra training");
    }
}
