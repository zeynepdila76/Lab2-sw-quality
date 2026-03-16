import java.util.ArrayList;
import java.util.HashMap;

public class SWSystemData {

    public static HashMap<String, ArrayList<SWSystem>> getAllSystems() {
        HashMap<String, ArrayList<SWSystem>> map = new HashMap<>();

        ArrayList<SWSystem> webList = new ArrayList<>();
        webList.add(createECommercePlatform());
        webList.add(createBankingPortal());
        map.put("Web", webList);

        ArrayList<SWSystem> mobileList = new ArrayList<>();
        mobileList.add(createHealthApp());
        map.put("Mobile", mobileList);

        return map;
    }

    private static SWSystem createECommercePlatform() {
        SWSystem s = new SWSystem("ShopSphere", "Web", "3.2.1");

        QualityDimension funcSuit = new QualityDimension("Functional Suitability", "QC.FS", 25);
        funcSuit.addCriterion(new Criterion("Functional Completeness Ratio", 50, "higher", 0, 100, "%"));
        funcSuit.addCriterion(new Criterion("Functional Correctness Ratio", 50, "higher", 0, 100, "%"));
        s.addDimension(funcSuit);

        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 25);
        reliability.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%"));
        reliability.addCriterion(new Criterion("Defect Density", 50, "lower", 0, 10, "defect/KLOC"));
        s.addDimension(reliability);

        QualityDimension performance = new QualityDimension("Performance Efficiency", "QC.PE", 25);
        performance.addCriterion(new Criterion("Response Time", 50, "lower", 100, 500, "ms"));
        performance.addCriterion(new Criterion("CPU Utilisation Ratio", 50, "lower", 10, 80, "%"));
        s.addDimension(performance);

        QualityDimension maintainability = new QualityDimension("Maintainability", "QC.MA", 25);
        maintainability.addCriterion(new Criterion("Test Coverage Ratio", 50, "higher", 0, 100, "%"));
        maintainability.addCriterion(new Criterion("Cyclomatic Complexity", 50, "lower", 1, 15, "score"));
        s.addDimension(maintainability);

        return s;
    }

    private static SWSystem createBankingPortal() {
        SWSystem s = new SWSystem("SecureBank Portal", "Web", "1.8.0");

        QualityDimension security = new QualityDimension("Security", "QC.SE", 40);
        security.addCriterion(new Criterion("Vulnerability Density", 50, "lower", 0, 10, "vuln/KLOC"));
        security.addCriterion(new Criterion("Authentication Success Ratio", 50, "higher", 0, 100, "%"));
        s.addDimension(security);

        QualityDimension reliability = new QualityDimension("Reliability", "QC.RE", 30);
        reliability.addCriterion(new Criterion("Availability Ratio", 50, "higher", 95, 100, "%"));
        reliability.addCriterion(new Criterion("Failure Rate", 50, "lower", 0, 20, "failures/month"));
        s.addDimension(reliability);

        QualityDimension usability = new QualityDimension("Usability", "QC.US", 30);
        usability.addCriterion(new Criterion("Task Completion Ratio", 50, "higher", 0, 100, "%"));
        usability.addCriterion(new Criterion("User Error Rate", 50, "lower", 0, 30, "%"));
        s.addDimension(usability);

        return s;
    }

    private static SWSystem createHealthApp() {
        SWSystem s = new SWSystem("FitTrack", "Mobile", "2.4.0");

        QualityDimension usability = new QualityDimension("Usability", "QC.US", 35);
        usability.addCriterion(new Criterion("Task Completion Ratio", 50, "higher", 0, 100, "%"));
        usability.addCriterion(new Criterion("Learning Time", 50, "lower", 1, 30, "min"));
        s.addDimension(usability);

        QualityDimension performance = new QualityDimension("Performance Efficiency", "QC.PE", 35);
        performance.addCriterion(new Criterion("Response Time", 50, "lower", 100, 1000, "ms"));
        performance.addCriterion(new Criterion("Battery Consumption Ratio", 50, "lower", 1, 25, "%/hour"));
        s.addDimension(performance);

        QualityDimension portability = new QualityDimension("Portability", "QC.PO", 30);
        portability.addCriterion(new Criterion("Install Success Ratio", 50, "higher", 0, 100, "%"));
        portability.addCriterion(new Criterion("Platform Adaptation Effort", 50, "lower", 1, 20, "days"));
        s.addDimension(portability);

        return s;
    }
}