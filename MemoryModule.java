// CONCRETE CLASS (RAM): inherits HardwareComponent
class MemoryModule extends HardwareComponent {
    private String memoryType;
    private int capacityGB;
    private int frequencyMHz;
    private double voltage;
    private int pinCount;

    MemoryModule(String serial, String brand, double price, double health,
                 String type, int capacity, int frequency, double voltage, int pins) {
        super(serial, brand, price, health);
        memoryType = type;
        capacityGB = capacity;
        frequencyMHz = frequency;
        this.voltage = voltage;
        pinCount = pins;
    }

    public boolean isCompatibleWith(HostSlot slot) throws IncompatibleHardwareException {
        if (!slot.getCategory().equals("RAM")
                || !memoryType.equals(slot.getProtocol())
                || voltage != slot.getVoltage()
                || pinCount != slot.getPins()
                || frequencyMHz > slot.getMaxFrequency()) {
            throw new IncompatibleHardwareException("RAM is incompatible with this slot.");
        }
        return true;
    }

    public String generateDiagnosticSummary() {
        return "RAM: " + capacityGB + "GB " + memoryType +
               ", " + frequencyMHz + "MHz, " + evaluateHealthGrade();
    }
}
