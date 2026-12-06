package interface_adapter.find_restaurants;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** The view model for the Find Restaurants screen. */
public class FindRestaurantsViewModel {
    public static final String VIEW_NAME = "find restaurants";
    public static final String TITLE_LABEL = "Find Restaurants Nearby";
    public static final String COUNTRY_LABEL = "Country";
    public static final String ADDRESS_LABEL = "Address";
    public static final String RADIUS_LABEL = "Radius";
    public static final String KM_LABEL = "km";
    public static final String ADDRESS_HINT = "e.g. 27 King's College Cir, Toronto";
    public static final String RESULTS_LABEL = "Results";
    public static final String SEARCH_BUTTON_LABEL = "Search";
    public static final String BACK_BUTTON_LABEL = "Home";
    public static final String BACK_TO_DISCOVER_BUTTON_LABEL = "Back to Dishes";
    public static final String EMPTY_MESSAGE = "No restaurants found. Try a bigger radius.";

    private static final Map<String, String> DEMONYMS = Map.of(
            "Mexico", "Mexican", "Italy", "Italian", "Japan", "Japanese",
            "China", "Chinese", "India", "Indian", "France", "French",
            "Canada", "Canadian", "Greece", "Greek", "Thailand", "Thai",
            "Korea", "Korean");

    /**
     * The message shown before any search.
     *
     * @param countryName the selected country's name (may be null)
     * @return the prompt text
     */
    public static String initialMessage(String countryName) {
        final String demonym = DEMONYMS.get(countryName);
        final String what = demonym != null ? demonym
                : countryName!= null ? countryName: "nearby";
        return "Enter an address and press Search to find " + what
                + " restaurants near you.";
    }

    private final List<FindRestaurantsViewModelListener> listeners = new ArrayList<>();
    private FindRestaurantsState state = new FindRestaurantsState();
    private volatile int generation = 0;

    public FindRestaurantsState getState() {
        return state;
    }

    public void setState(FindRestaurantsState state) {
        this.state = state;
    }

    public int getGeneration() {
        return generation;
    }

    /**
     * Registers a listener to be told when the state changes.
     *
     * @param listener the listener, usually the view
     */
    public void addListener(FindRestaurantsViewModelListener listener) {
        listeners.add(listener);
    }

    /** Tells every listener that the state has changed. */
    public void notifyStateChanged() {
        for (FindRestaurantsViewModelListener listener : listeners) {
            listener.stateChanged();
        }
    }

    /**
     * Changes the country; old results and error belong to the old country, so they are cleared.
     */
    public void selectCountry(String isoCode) {
        if (isoCode != null && !isoCode.equals(state.getIsoCode())) {
            state.setIsoCode(isoCode);
            state.setResultLines(new ArrayList<>());
            state.setMatchedLocation("");
            state.setErrorMessage("");
            notifyStateChanged();
        }
    }

    /** Prepares the screen before it is shown. isoCode may be null (keeps the current country). */
    public void showFrom(boolean fromDiscover, String isoCode) {
        state.setOpenedFromDiscover(fromDiscover);
        selectCountry(isoCode);
        notifyStateChanged();
    }

    /** Clears everything the previous user typed or searched (keeps country and radius). */
    public void reset() {
        generation++;
        final FindRestaurantsState old = state;
        state = new FindRestaurantsState();
        state.setIsoCode(old.getIsoCode());
        state.setRadiusKm(old.getRadiusKm());
        notifyStateChanged();
    }
}
