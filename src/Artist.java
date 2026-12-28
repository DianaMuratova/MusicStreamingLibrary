public class Artist {
    private String name;
    private String country;
    private int monthlyListeners;

    public Artist(String name, String country, int monthlyListeners) {
        this.name = name;
        this.country = country;
        this.monthlyListeners = monthlyListeners;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getMonthlyListeners() {
        return monthlyListeners;
    }

    public void setMonthlyListeners(int monthlyListeners) {
        if (monthlyListeners >= 0) {
            this.monthlyListeners = monthlyListeners;
        }
    }

    public boolean isPopular() {
        return monthlyListeners >= 1_000_000;
    }

    @Override
    public String toString() {
        return "Artist{name='" + name + "', country='" + country + "', monthlyListeners=" + monthlyListeners + "}";
    }

}
