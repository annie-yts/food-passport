package use_case.search_dish;

import java.util.Map;

/**
 * Gives the Search Dish use case the countries we know, to match against search results.
 */
public interface SearchDishCountryDataAccessInterface {

    /**
     * Returns every known country, keyed by ISO alpha-3 code.
     *
     * @return a map from ISO code (e.g. "THA") to display name (e.g. "Thailand")
     */
    Map<String, String> getCountryNamesByCode();
}
