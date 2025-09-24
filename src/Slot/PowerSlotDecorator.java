package Slot;

public class PowerSlotDecorator extends SlotDecorator {

    @Override
    public String getDescription() {
        return "Power Outlet Available";
    }

    public boolean isPowered() {
        return true;
    }
}