package com.example.Login_System.model;

import jakarta.persistence.*;

@Entity
@Table(name = "day_wise")
public class DayWise {

    @Id
    @Column(name = "date")
    private String date;      // primary key

    @Column(name = "confirmed")
    private Integer confirmed;

    @Column(name = "Deaths")
    private Integer deaths;

    @Column(name = "Recovered")
    private Integer recovered;

    @Column(name = "Active")
    private Integer active;

    @Column(name = "New cases")
    private Integer newCases;

    @Column(name = "new_deaths")
    private Integer newDeaths;

    @Column(name = "new_recovered")
    private Integer newRecovered;

    @Column(name = "deaths_100_cases")
    private Double deaths100Cases;

    @Column(name = "recovered_100_cases")
    private Double recovered100Cases;

    @Column(name = "deaths_100_recovered")
    private Double deaths100Recovered;

    @Column(name = "no_of_countries")
    private Integer noOfCountries;

    // getters & setters

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public Integer getConfirmed() { return confirmed; }
    public void setConfirmed(Integer confirmed) { this.confirmed = confirmed; }

    public Integer getDeaths() { return deaths; }
    public void setDeaths(Integer deaths) { this.deaths = deaths; }

    public Integer getRecovered() { return recovered; }
    public void setRecovered(Integer recovered) { this.recovered = recovered; }

    public Integer getActive() { return active; }
    public void setActive(Integer active) { this.active = active; }

    public Integer getNewCases() { return newCases; }
    public void setNewCases(Integer newCases) { this.newCases = newCases; }

    public Integer getNewDeaths() { return newDeaths; }
    public void setNewDeaths(Integer newDeaths) { this.newDeaths = newDeaths; }

    public Integer getNewRecovered() { return newRecovered; }
    public void setNewRecovered(Integer newRecovered) { this.newRecovered = newRecovered; }

    public Double getDeaths100Cases() { return deaths100Cases; }
    public void setDeaths100Cases(Double deaths100Cases) { this.deaths100Cases = deaths100Cases; }

    public Double getRecovered100Cases() { return recovered100Cases; }
    public void setRecovered100Cases(Double recovered100Cases) { this.recovered100Cases = recovered100Cases; }

    public Double getDeaths100Recovered() { return deaths100Recovered; }
    public void setDeaths100Recovered(Double deaths100Recovered) { this.deaths100Recovered = deaths100Recovered; }

    public Integer getNoOfCountries() { return noOfCountries; }
    public void setNoOfCountries(Integer noOfCountries) { this.noOfCountries = noOfCountries; }
}
