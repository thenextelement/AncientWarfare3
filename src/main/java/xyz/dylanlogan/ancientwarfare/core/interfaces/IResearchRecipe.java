package xyz.dylanlogan.ancientwarfare.core.interfaces;

import java.util.Set;

import net.minecraft.item.crafting.IRecipe;

public interface IResearchRecipe extends IRecipe {

    Set<Integer> getNeededResearch();

    int getRecipeWidth();

    int getRecipeHeight();

    IResearchRecipe addResearch(String... names);

    Object[] getInputs();
}
