import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, ArrayList<SWSystem>> allSystems = SWSystemData.getAllSystems();

        ArrayList<SWSystem> webSystems = allSystems.get("Web");
        SWSystem shopSphere = null;

        for (SWSystem s : webSystems) {
            if (s.getSystemName().equalsIgnoreCase("ShopSphere")) {
                shopSphere = s;
                break;
            }
        }

        if (shopSphere == null) {
            System.out.println("ShopSphere system not found.");
            return;
        }

        for (QualityDimension d : shopSphere.getDimensions()) {
            for (Criterion c : d.getCriteria()) {
                switch (c.getMetricName()) {
                    case "Functional Completeness Ratio":
                        c.setMeasuredValue(94);
                        break;
                    case "Functional Correctness Ratio":
                        c.setMeasuredValue(91);
                        break;
                    case "Availability Ratio":
                        c.setMeasuredValue(99.2);
                        break;
                    case "Defect Density":
                        c.setMeasuredValue(2.1);
                        break;
                    case "Response Time":
                        c.setMeasuredValue(220);
                        break;
                    case "CPU Utilisation Ratio":
                        c.setMeasuredValue(38);
                        break;
                    case "Test Coverage Ratio":
                        c.setMeasuredValue(72);
                        break;
                    case "Cyclomatic Complexity":
                        c.setMeasuredValue(8.5);
                        break;
                }
            }
        }

        shopSphere.printReport();
    }
}