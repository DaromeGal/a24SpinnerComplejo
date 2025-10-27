package com.example.a24spinnercompleto;

public class Team {
    private String name;
    private String city;
    private String country;

    private int year;
    private int crest;

    public Team(String name, String city, String country, int year, int crest) {
        this.name = name;
        this.city = city;
        this.country = country;
        this.year = year;
        this.crest = crest;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getCrest() {
        return crest;
    }

    public void setCrest(int crest) {
        this.crest = crest;
    }

    @Override
    public String toString() {
        return "Tema{" +
                "name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", year=" + year +
                ", crest=" + crest +
                '}';
    }
}
