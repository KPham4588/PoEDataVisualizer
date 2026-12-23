package com.PhamKornbluhGroup;

import com.PhamKornbluhGroup.DTO.MarketDTO;
import com.PhamKornbluhGroup.jsonParsing.JSONParser;
import com.PhamKornbluhGroup.utilities.CurrencyExchangeChangeIdService;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GGGCurrencyExchangeProcessOrchestrator {
    private static final Logger GGGCurrencyExchangeProcessOrchestratorLogger = LogManager.getLogger(GGGCurrencyExchangeProcessOrchestrator.class);
    private static final GGGAPIHandler.APIType API_TYPE = GGGAPIHandler.APIType.CURRENCY_EXCHANGE;

    static void GetGGGDataAndInsertResult() {
        CurrencyExchangeChangeIdService currencyExchangeChangeIdService = new CurrencyExchangeChangeIdService();
        String changeId = currencyExchangeChangeIdService.fetchLatestPageChangeId();

        GGGAPIHandler apiHandler = new GGGAPIHandler();
        try {
            APIResultData result = apiHandler.fetchPublicStashData(API_TYPE, changeId);
//            System.out.println(result.getContent());
            MarketDTO marketDTO = JSONParser.parseAPIMarketData(result);

            if ((marketDTO == null) || (marketDTO.equals(new MarketDTO())) || marketDTO.getMarketPair().isEmpty()) {
                return;
            }

//            MarketDAO marketDAO = new MarketDAO();
//            marketDAO.insertMarket(marketDAO);

            GGGCurrencyExchangeProcessOrchestratorLogger.log(Level.INFO, "Finished inserting for change ID {}", changeId);
        }
        catch (Exception e) {
            GGGCurrencyExchangeProcessOrchestratorLogger.log(Level.ERROR, e.getMessage());
        }
    }
}
