package org.example;

// Location class representing a geographic location
public class Location {
    // County where the location is
    private final String county;

    // SIRUTA code of the locality
    private final int sirutaCode;

    // Locality name
    private final String locality;

    // Administrative unit of the locality
    private final String adminUnit;

    // Specific address of the location
    private final String address;

    // Location latitude (can be null)
    private final Integer latitude;

    // Location longitude (can be null)
    private final Integer longitude;

    // Location constructor initializing all fields
    public Location(String county, int sirutaCode, String locality, String adminUnit, String address, Integer latitude, Integer longitude) {
        this.county = county;
        this.sirutaCode = sirutaCode;
        this.locality = locality;
        this.adminUnit = adminUnit;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // Returns location county
    public String getCounty() {
        return county;
    }

    // Returns locality SIRUTA code
    public int getSirutaCode() {
        return sirutaCode;
    }

    // Returns locality name
    public String getLocality() {
        return locality;
    }

    // Returns administrative unit
    public String getAdminUnit() {
        return adminUnit;
    }

    // Returns location address
    public String getAddress() {
        return address;
    }

    // Returns location latitude
    public Integer getLatitude() {
        return latitude;
    }

    // Returns location longitude
    public Integer getLongitude() {
        return longitude;
    }

    // Override toString to return a text representation of the location
    @Override
    public String toString() {
        return "Location{" + "county='" + county + "', locality='" + locality + "', address='" + address + "'}";
    }
}
