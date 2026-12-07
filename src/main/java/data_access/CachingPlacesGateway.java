package data_access;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import use_case.find_restaurants.Coordinates;
import use_case.find_restaurants.GatewayException;
import use_case.find_restaurants.NearbyRestaurant;
import use_case.find_restaurants.PlacesDataAccessInterface;

/** Remembers results of earlier searches so repeat searches don't hit the network. */
public class CachingPlacesGateway implements PlacesDataAccessInterface {
    private final PlacesDataAccessInterface delegate;
    private final Map<String, List<NearbyRestaurant>> cache = new ConcurrentHashMap<>();

    /**
     * Wraps a places gateway with a cache.
     *
     * @param delegate the gateway that does the real searches
     */
    public CachingPlacesGateway(PlacesDataAccessInterface delegate) {
        this.delegate = delegate;
    }

    @Override
    public List<NearbyRestaurant> findNearby(Coordinates center, double radiusKm,
                                             Set<String> cuisineTags)
            throws GatewayException {
        final String key =
                String.format(
                        Locale.US,
                        "%.4f,%.4f|%.2f|%s",
                        center.latitude(),
                        center.longitude(),
                        radiusKm,
                        new TreeSet<>(cuisineTags));

        final List<NearbyRestaurant> cached = cache.get(key);
        if (cached != null) {
            return new ArrayList<>(cached);
        }
        final List<NearbyRestaurant> fresh = delegate.findNearby(center, radiusKm, cuisineTags);
        cache.put(key, new ArrayList<>(fresh));
        return fresh;
    }
}
