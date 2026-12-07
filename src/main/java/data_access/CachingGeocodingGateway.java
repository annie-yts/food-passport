package data_access;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import use_case.find_restaurants.Coordinates;
import use_case.find_restaurants.GatewayException;
import use_case.find_restaurants.GeocodingDataAccessInterface;

/** Remembers addresses that were already geocoded so repeat searches skip the network. */
public class CachingGeocodingGateway implements GeocodingDataAccessInterface {
    private final GeocodingDataAccessInterface delegate;
    private final Map<String, Coordinates> cache = new ConcurrentHashMap<>();

    /**
     * Wraps a geocoding gateway with a cache.
     *
     * @param delegate the gateway that does the real lookups
     */
    public CachingGeocodingGateway(GeocodingDataAccessInterface delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<Coordinates> geocode(String address) throws GatewayException {
        final String key = address.trim().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
        final Coordinates cached = cache.get(key);
        if (cached != null) {
            return Optional.of(cached);
        }
        final Optional<Coordinates> fresh = delegate.geocode(address);
        fresh.ifPresent(found -> cache.put(key, found));
        return fresh;
    }
}
