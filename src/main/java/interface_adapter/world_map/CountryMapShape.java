package interface_adapter.world_map;

/** The map geometry and labels needed to draw and select one country. */
public final class CountryMapShape {
    private final String name;
    private final String isoCode;
    private final String flagCode;
    private final String region;
    private final double[][][][] coordinates;

    /**
     * Creates display data for a country on the map.
     *
     * @param name the country's display name
     * @param isoCode the country's ISO alpha-3 code
     * @param flagCode the code used to locate its flag image
     * @param region the country's region
     * @param coordinates the country's polygons
     */
    public CountryMapShape(
            String name,
            String isoCode,
            String flagCode,
            String region,
            double[][][][] coordinates) {
        this.name = name;
        this.isoCode = isoCode;
        this.flagCode = flagCode;
        this.region = region;
        this.coordinates = coordinates;
    }

    public String getName() {
        return name;
    }

    public String getIsoCode() {
        return isoCode;
    }

    public String getFlagCode() {
        return flagCode;
    }

    public String getRegion() {
        return region;
    }

    public double[][][][] getCoordinates() {
        return coordinates;
    }
}
