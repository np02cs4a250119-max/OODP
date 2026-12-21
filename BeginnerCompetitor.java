package week_3;

public class BeginnerCompetitor extends XXXCompetitor {

    public BeginnerCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() + 5;
    }
}