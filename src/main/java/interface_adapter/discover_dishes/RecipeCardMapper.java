package interface_adapter.discover_dishes;

import use_case.RecipeData;

/** Converts between recipe data at the use-case boundary and cards displayed by the UI. */
public final class RecipeCardMapper {
    /** Restricts construction because the mapping operations are static. */
    private RecipeCardMapper() {}

    /**
     * Converts a use-case recipe into display data.
     *
     * @param dish recipe associated with this operation
     * @return the corresponding dish card data
     */
    public static RecipeCardData toCard(RecipeData dish) {
        return new RecipeCardData(
                dish.id,
                dish.name,
                dish.countryCode,
                dish.category,
                dish.imageUrl,
                dish.instruction,
                dish.manual);
    }

    /**
     * Converts card fields into a recipe for a bucket-list request.
     *
     * @param card recipe card used as the source of the request
     * @return the corresponding use-case dish data
     */
    public static RecipeData toInput(RecipeCardData card) {
        return new RecipeData(
                card.id,
                card.name,
                card.countryCode,
                card.category,
                card.imageUrl,
                card.instruction,
                card.manual);
    }
}
