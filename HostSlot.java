// NORMAL CLASS: describes a slot on the host device (the specs a component must match)
class HostSlot {
    private String slotName;
    private String category;
    private String protocol;
    private double voltage;
    private int pins;
    private int maxFrequency;
    private String keyType;
    private int pcieGeneration;
    private int maxWidth;
    private int maxHeight;

    HostSlot(String name, String category, String protocol, double voltage,
             int pins, int frequency, String key, int generation,
             int width, int height) {
        slotName = name;
        this.category = category;
        this.protocol = protocol;
        this.voltage = voltage;
        this.pins = pins;
        maxFrequency = frequency;
        keyType = key;
        pcieGeneration = generation;
        maxWidth = width;
        maxHeight = height;
    }

    public String getCategory() { return category; }
    public String getProtocol() { return protocol; }
    public double getVoltage() { return voltage; }
    public int getPins() { return pins; }
    public int getMaxFrequency() { return maxFrequency; }
    public String getKeyType() { return keyType; }
    public int getPcieGeneration() { return pcieGeneration; }
    public int getMaxWidth() { return maxWidth; }
    public int getMaxHeight() { return maxHeight; }
    public String getSlotName() { return slotName; }
}
