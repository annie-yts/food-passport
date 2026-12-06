package use_case.open_add_stamp;

import java.util.Map;

/**
 * Gives the Open Add Stamp use case the countries the user can pick from.
 */
public interface OpenAddStampCountryDataAccessInterface {

    /**
     * Returns every known country, keyed by ISO alpha-3 code.
     *
     * @return a map from ISO code (e.g. "THA") to display name (e.g. "Thailand")
     */
    Map<String, String> getCountryNamesByCode();
}
