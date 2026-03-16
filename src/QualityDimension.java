import java.util.ArrayList;

public class QualityDimension {
    private String name;
    private String isoCode;
    private double weight;
    private ArrayList<Criterion> criteria;

    public QualityDimension(String name, String isoCode, double weight) {
        this.name = name;
        this.isoCode = isoCode;
        this.weight = weight;
        this.criteria = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public double getWeight() {
        return weight;
    }

    public ArrayList<Criterion> getCriteria() {
        return criteria;
    }

    public void addCriterion(Criterion c) {
        criteria.add(c);
    }

    public double calculateDimensionScore() {
        if (criteria.isEmpty()) return 0.0;

        double totalWeightedScore = 0.0;
        double totalWeight = 0.0;

        for (Criterion c : criteria) {
            totalWeightedScore += c.calculateScore() * c.getWeight();
            totalWeight += c.getWeight();
        }

        double result = totalWeightedScore / totalWeight;
        return Math.round(result * 10.0) / 10.0; // 1 decimal for report
    }

    public String getQualityLabel() {
        double score = calculateDimensionScore();

        if (score >= 4.5) {
            return "Excellent Quality";
        } else if (score >= 3.5) {
            return "Good Quality";
        } else if (score >= 2.5) {
            return "Needs Improvement";
        } else {
            return "Poor Quality";
        }
    }

    public double getQualityGap() {
        return Math.round((5.0 - calculateDimensionScore()) * 10.0) / 10.0;
    }
}