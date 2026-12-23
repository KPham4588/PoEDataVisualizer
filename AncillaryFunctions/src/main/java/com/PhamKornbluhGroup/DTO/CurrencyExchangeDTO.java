package com.PhamKornbluhGroup.DTO;

import java.util.ArrayList;

public class CurrencyExchangeDTO {
    private int dbId;
    private int nextChangeId; // unix timestamp truncated to the hour
    private ArrayList<MarketDTO> markets;

    public CurrencyExchangeDTO() {
    }

    public int getDbId() {
        return dbId;
    }

    public void setDbId(int dbId) {
        this.dbId = dbId;
    }

    public int getNextChangeId() {
        return nextChangeId;
    }

    public void setNextChangeId(int nextChangeId) {
        this.nextChangeId = nextChangeId;
    }

    public ArrayList<MarketDTO> getMarkets() {
        return markets;
    }

    public void setMarkets(ArrayList<MarketDTO> markets) {
        this.markets = markets;
    }
}