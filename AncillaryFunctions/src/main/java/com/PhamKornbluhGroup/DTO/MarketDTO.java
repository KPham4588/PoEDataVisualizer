package com.PhamKornbluhGroup.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.HashMap;

public class MarketDTO {
    private int dbId;
    private String league; // string
    @JsonProperty("market_id")
    private String marketId; // string	base item ids separated by a pipe. Example: Metadata/Items/Currency/CurrencyRerollRare|Metadata/Items/Currency/CurrencyModValues
    @JsonProperty("market_pair")
    private ArrayList<String> marketPair; // base item ids
    @JsonProperty("volume_traded")
    private HashMap<String, Integer> volumeTraded; // dictionary of uint // the keys are the market currencies. Example: Metadata/Items/Currency/CurrencyRerollRare
    @JsonProperty("lowest_stock")
    private HashMap<String, Integer> lowestStock; // dictionary of uint
    @JsonProperty("highest_stock")
    private HashMap<String, Integer> highestStock; // dictionary of uint
    @JsonProperty("lowest_ratio")
    private HashMap<String, Integer> lowestRatio; // dictionary of uint
    @JsonProperty("highest_ratio")
    private HashMap<String, Integer> highestRatio; // dictionary of uint

    public MarketDTO() {
    }

    public int getDbId() {
        return dbId;
    }
    public void setDbId(int dbId) {
        this.dbId = dbId;
    }
    public String getLeague() {
        return league;
    }
    public void setLeague(String league) {
        this.league = league;
    }
    public String getMarketId() {
        return marketId;
    }
    public void setMarketId(String marketId) {
        this.marketId = marketId;
    }
    public ArrayList<String> getMarketPair() {
        return marketPair;
    }
    public void setMarketPair(ArrayList<String> marketPair) {
        this.marketPair = marketPair;
    }
    public HashMap<String, Integer> getVolumeTraded() {
        return volumeTraded;
    }
    public void setVolumeTraded(HashMap<String, Integer> volumeTraded) {
        this.volumeTraded = volumeTraded;
    }
    public HashMap<String, Integer> getLowestStock() {
        return lowestStock;
    }
    public void setLowestStock(HashMap<String, Integer> lowestStock) {
        this.lowestStock = lowestStock;
    }
    public HashMap<String, Integer> getHighestStock() {
        return highestStock;
    }
    public void setHighestStock(HashMap<String, Integer> highestStock) {
        this.highestStock = highestStock;
    }
    public HashMap<String, Integer> getLowestRatio() {
        return lowestRatio;
    }
    public void setLowestRatio(HashMap<String, Integer> lowestRatio) {
        this.lowestRatio = lowestRatio;
    }
    public HashMap<String, Integer> getHighestRatio() {
        return highestRatio;
    }
    public void setHighestRatio(HashMap<String, Integer> highestRatio) {
        this.highestRatio = highestRatio;
    }
}
