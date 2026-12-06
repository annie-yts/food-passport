package use_case.search_dish;

import entities.Dish;

/**
 * Searches TheMealDB for dishes by name, for the Search Dish use case.
 */
public interface SearchDishApiAccessInterface {

    /**
     * Finds dishes whose name matches the query.
     *
     * @param name the dish name to search for
     * @return the matching dishes, or an empty array if none match
     * @throws SearchDishApiException if TheMealDB can't be reached or sends a bad response
     */
    Dish[] searchDishesByName(String name);
}
