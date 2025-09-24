package Slot;

public class PrioritySlotDecorator extends SlotDecorator {

    @Override
    public String getDescription() {
        return "Priority/VIP Slot";
    }

    public boolean isPriority() {
        return true;
    }
}