package use_case.find_restaurants;

import java.util.List;

/** A restaurant returned by the nearby-search data access boundary. */
public class NearbyRestaurant {
    private final String name;
    private final double latitude;
    private final double longitude;
    private final List<String> cuisineTags;
    private final String address;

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
