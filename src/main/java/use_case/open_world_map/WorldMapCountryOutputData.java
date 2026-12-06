package use_case.open_world_map;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;

/** A snapshot of one country's stamps, in the order recorded in the passport. */
public final class WorldMapCountryOutputData {
    public static final WorldMapCountryOutputData UNTRIED =
            new WorldMapCountryOutputData(List.of());

    public final List<Stamp> stamps;
    public final OptionalDouble averageRating;
    public final Optional<LocalDate> firstTriedDate;
    public final Optional<LocalDate> lastTriedDate;

    WorldMapCountryOutputData(List<Stamp> records) {
        stamps = List.copyOf(records);
        averageRating = records.stream().mapToInt(stamp -> stamp.rating).average();
        firstTriedDate = records.stream().map(stamp -> stamp.date).min(LocalDate::compareTo);
        lastTriedDate = records.stream().map(stamp -> stamp.date).max(LocalDate::compareTo);
    }

    public int getStampCount() {
        return stamps.size();
    }

    /** One stamp, as the map's side panel needs it. */
    public static final class Stamp {
        public final String dishName;
        public final LocalDate date;
        public final String placeType;
        public final int rating;
        public final String notes;
        public final String restaurantName;

        Stamp(String dishName, LocalDate date, String placeType, int rating,
                String notes, String restaurantName) {
            this.dishName = dishName;
            this.date = date;
            this.placeType = placeType;
            this.rating = rating;
            this.notes = notes;
            this.restaurantName = restaurantName;
        }
    }
}
