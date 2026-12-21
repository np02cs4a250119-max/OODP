package week_3;

public class XXXCompetitor {

    private final int competitorID;
    private Name name;
    private String level;
    private String country;

    protected int[] scores = {60, 70, 80, 90};

    public XXXCompetitor(int competitorID, Name name,
                         String level, String country) {

        if (competitorID < 0) {
            throw new IllegalArgumentException(
                "competitorID cannot be negative");
        }

        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    // Getters and setters

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {

        if (level == null) {
            throw new IllegalArgumentException("Invalid level");
        }

        switch (level) {
            case "Beginner":
            case "Intermediate":
            case "Advanced":
                this.level = level;
                break;

            default:
                throw new IllegalArgumentException("Invalid level");
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    // Calculate average score

    public double getOverallScore() {

        double total = 0;

        for (int s : scores) {
            total += s;
        }

        return total / scores.length;
    }

    public double getOverallScore(String level) {

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {

            int weight = 1;

            switch (level) {
                case "Intermediate":
                    if (i >= 2) {
                        weight = 2;
                    }
                    break;

                case "Advanced":
                    weight = i + 1;
                    break;

                case "Beginner":
                    weight = 1;
                    break;

                default:
                    throw new IllegalArgumentException("Invalid level");
            }

            total += scores[i] * weight;
            totalWeight += weight;
        }

        return total / totalWeight;
    }

    public void getFullDetails() {

        System.out.println("Competitor ID: " + competitorID);
        System.out.println("Name: " + name.getFullName());
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
        System.out.println("Overall Score: " + getOverallScore());
    }
}
