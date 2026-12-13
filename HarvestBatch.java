import java.util.ArrayList;

// NORMAL CLASS: inventory of components harvested from one donor device
class HarvestBatch {
    private String batchId;
    private String donorModel;
    private ArrayList<HardwareComponent> components = new ArrayList<>();

    HarvestBatch(String id, String model) {
        batchId = id;
        donorModel = model;
    }

    public void addComponent(HardwareComponent component) {
        for (HardwareComponent item : components) {
            if (item.getSerialNumber().equals(component.getSerialNumber())) {
                System.out.println("Duplicate serial number!");
                return;
            }
        }
        components.add(component);
    }

    public void displayBatchReport() {
        System.out.println("\nBatch: " + batchId + " | Donor: " + donorModel);

        for (int i = 0; i < components.size(); i++) {
            HardwareComponent item = components.get(i);
            System.out.println(i + ". " + item.getBrand() + " | " +
                item.generateDiagnosticSummary() + " | Price: ৳" +
                item.calculateDepreciatedPrice());
        }
    }

    public void displaySelectionList() {
        System.out.println("\nAvailable Components:");

        for (int i = 0; i < components.size(); i++) {
            HardwareComponent item = components.get(i);
            System.out.println(i + ". " + item.getBrand() + " (" +
                item.getSerialNumber() + ")");
        }
    }

    public HardwareComponent getComponent(int index) {
        return components.get(index);
    }

    public int getSize() {
        return components.size();
    }
}
