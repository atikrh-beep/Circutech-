// CONCRETE CLASS (SSD/HDD): overrides evaluateHealthGrade() with extra rules
class StorageDrive extends HardwareComponent {
    private String storageInterface;
    private String keyType;
    private int capacityGB;
    private int pcieGeneration;
    private int badSectorCount;
    private double writtenTBW;
    private double maxTBW;

    StorageDrive(String serial, String brand, double price, double health,
                 String type, String key, int capacity, int generation,
                 int badSectors, double written, double maximum) {
        super(serial, brand, price, health);
        storageInterface = type;
        keyType = key;
        capacityGB = capacity;
        pcieGeneration = generation;
        badSectorCount = badSectors;
        writtenTBW = written;
        maxTBW = maximum;
    }

    @Override
    public String evaluateHealthGrade() {
        if (badSectorCount > 10 || writtenTBW / maxTBW > 0.95)
            return "GRADE_UNSAFE";
        return super.evaluateHealthGrade();
    }

    public boolean isCompatibleWith(HostSlot slot) throws IncompatibleHardwareException {
        if (!slot.getCategory().equals("STORAGE") ||
                !storageInterface.equals(slot.getProtocol()) ||
                !keyType.equals(slot.getKeyType()) ||
                pcieGeneration > slot.getPcieGeneration()) {
            throw new IncompatibleHardwareException("Storage drive is incompatible.");
        }
        return true;
    }

    public String generateDiagnosticSummary() {
        return "Storage: " + capacityGB + "GB " + storageInterface +
               ", Bad sectors: " + badSectorCount + ", " + evaluateHealthGrade();
    }
}
