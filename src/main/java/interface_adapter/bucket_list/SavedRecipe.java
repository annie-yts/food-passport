package interface_adapter.bucket_list;

import interface_adapter.discover_dishes.RecipeCardData;
import java.time.LocalDate;

/** Pairs a displayable dish card with the date the user saved it. */
public final class SavedRecipe {
    public final RecipeCardData dish;
    public final LocalDate addedOn;

    /**
     * Pairs the card shown in the saved list with its original save date.
     *
     * @param dish recipe associated with this operation
     * @param addedOn date the user saved the dish
     */
    public SavedRecipe(RecipeCardData dish, LocalDate addedOn) {
        this.dish = dish;
        this.addedOn = addedOn;
    }
}
