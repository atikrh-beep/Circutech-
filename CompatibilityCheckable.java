// INTERFACE 1: contract for any component that can be checked against a slot
interface CompatibilityCheckable {
    boolean isCompatibleWith(HostSlot slot) throws IncompatibleHardwareException;
}
