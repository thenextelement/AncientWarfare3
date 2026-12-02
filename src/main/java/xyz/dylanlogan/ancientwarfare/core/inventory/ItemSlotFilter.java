package xyz.dylanlogan.ancientwarfare.core.inventory;

import net.minecraft.item.ItemStack;

import com.google.common.base.Predicate;

public abstract class ItemSlotFilter implements Predicate<ItemStack> {

    public static final Predicate<ItemStack> FALSE = new ItemSlotFilter() {

        @Override
        public boolean apply(ItemStack input) {
            return false;
        }
    };

    @Override
    public boolean equals(Object object) {
        return this == object;
    }
}
