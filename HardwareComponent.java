// ABSTRACT CLASS: common parent of all hardware; implements both interfaces
abstract class HardwareComponent implements CompatibilityCheckable, Gradable {
    private String serialNumber;
    private String brand;
    private double originalMSRP;
    private double healthPercentage;

    HardwareComponent(String serial, String brand, double price, double health) {
        serialNumber = serial;
        this.brand = brand;
        originalMSRP = price;
        healthPercentage = health;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public String getBrand() {
        return brand;
    }

    public double getHealthPercentage() {
        return healthPercentage;
    }

    public String evaluateHealthGrade() {
        if (healthPercentage >= 90) return "GRADE_A";
        if (healthPercentage >= 75) return "GRADE_B";
        if (healthPercentage >= 50) return "GRADE_C";
        return "GRADE_UNSAFE";
    }

    public double calculateDepreciatedPrice() {
        String grade = evaluateHealthGrade();
        double factor = 0;

        if (grade.equals("GRADE_A")) factor = 1.0;
        else if (grade.equals("GRADE_B")) factor = 0.90;
        else if (grade.equals("GRADE_C")) factor = 0.70;

        double healthFactor = healthPercentage / 100;
        return originalMSRP * healthFactor * healthFactor * factor;
    }

    // Abstract method: every subclass MUST implement it
    public abstract String generateDiagnosticSummary();
}
