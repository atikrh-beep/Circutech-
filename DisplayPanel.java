// CONCRETE CLASS (screen): overrides both grading and pricing
class DisplayPanel extends HardwareComponent {
    private int width;
    private int height;
    private int edpPinCount;
    private int deadPixelCount;
    private boolean backlightBleed;

    DisplayPanel(String serial, String brand, double price, double health,
                 int width, int height, int pins, int deadPixels, boolean bleed) {
        super(serial, brand, price, health);
        this.width = width;
        this.height = height;
        edpPinCount = pins;
        deadPixelCount = deadPixels;
        backlightBleed = bleed;
    }

    @Override
    public String evaluateHealthGrade() {
        if (deadPixelCount > 15) return "GRADE_UNSAFE";
        return super.evaluateHealthGrade();
    }

    public boolean isCompatibleWith(HostSlot slot) throws IncompatibleHardwareException {
        if (!slot.getCategory().equals("DISPLAY") ||
                !slot.getProtocol().equals("eDP") ||
                edpPinCount != slot.getPins() ||
                width > slot.getMaxWidth() ||
                height > slot.getMaxHeight()) {
            throw new IncompatibleHardwareException("Display is incompatible.");
        }
        return true;
    }

    @Override
    public double calculateDepreciatedPrice() {
        if (evaluateHealthGrade().equals("GRADE_UNSAFE")) return 0;
        double price = super.calculateDepreciatedPrice() - deadPixelCount * 150;
        if (backlightBleed) price *= 0.90;
        return Math.max(0, price);
    }

    public String generateDiagnosticSummary() {
        return "Display: " + width + "x" + height +
               ", Dead pixels: " + deadPixelCount + ", " + evaluateHealthGrade();
    }
}
