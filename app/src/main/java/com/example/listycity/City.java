package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructs a City with the given name and province.
     *
     * @param city the city name
     * @param province the province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     *
     * @return the city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the province name.
     *
     * @return the province name
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares cities alphabetically by city name (case-insensitive).
     *
     * @param o the other City
     * @return a negative, zero, or positive integer result of comparison
     */
    @Override
    public int compareTo(City o) {
        int byName = this.city.compareToIgnoreCase(o.getCityName());
        if (byName != 0) return byName;
        return this.province.compareToIgnoreCase(o.getProvinceName());
    }

    /**
     * Checks if two City objects are equal based on their city and province names.
     *
     * @param o the other object to compare
     * @return true if both city and province names match
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City that = (City) o;
        return this.getCityName().equals(that.getCityName())
                && this.getProvinceName().equals(that.getProvinceName());
    }

    /**
     * Returns a hash code consistent with equals().
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        int result = getCityName().hashCode();
        result = 31 * result + getProvinceName().hashCode();
        return result;
    }

    @Override
    public String toString() {
        return getCityName() + ", " + getProvinceName();
    }
}
