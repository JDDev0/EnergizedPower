package me.jddev0.ep.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ConstraintInsertSlot extends Slot {
    public ConstraintInsertSlot(Container inventory, int index, int x, int y, Section section) {
        super(inventory, index, x, y, section);
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return container.canPlaceItem(getContainerSlot(), stack);
    }
}
