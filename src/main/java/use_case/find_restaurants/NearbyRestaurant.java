package use_case.find_restaurants;

import java.util.List;

/** A restaurant returned by the nearby-search data access boundary. */
public class NearbyRestaurant {
    private final String name;
    private final double latitude;
    private final double longitude;
    private final List<String> cuisineTags;
    private final String address;

    /**
     * Creates a restaurant found by a nearby search.
     *
     * @param name the restaurant's name
     * @param latitude its latitude
     * @param longitude its longitude
     * @param cuisineTags its OpenStreetMap cuisine tags
     * @param address its street address, or "Address not listed"
     */
    public NearbyRestaurant(
            String name,
            double latitude,
            double longitude,
            List<String> cuisineTags,
            String address) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.cuisineTags = List.copyOf(cuisineTags);
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public List<String> getCuisineTags() {
        return cuisineTags;
    }

    public String getAddress() {
        return address;
    }
}
