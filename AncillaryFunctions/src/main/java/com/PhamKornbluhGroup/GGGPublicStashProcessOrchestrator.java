package com.PhamKornbluhGroup;

import com.PhamKornbluhGroup.DAO.ResultDAO;
import com.PhamKornbluhGroup.DTO.ResultDTO;
import com.PhamKornbluhGroup.jsonParsing.JSONParser;
import com.PhamKornbluhGroup.utilities.PublicStashChangeIdService;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/* This class is the entry point from main. It orchestrates a few things:
 * 1. it determines an amount of times (instances) or time (time span) that
 * the program is allowed to get data from GGG
 * 2. it gets the latest change ID and uses the data to get information from GGG
 * 3. it inserts the result to the database
 * 4. it logs errors and successes as needed
 */
public class GGGPublicStashProcessOrchestrator {
    private final static Logger GGGPublicStashProcessOrchestratorLogger = LogManager.getLogger(GGGPublicStashProcessOrchestrator.class);

    // for now, we get data X amounts of instances, but later on we might run on a timer and when the timer
    // expires, we let the last instance finish and close out the program
    private static final int NUMBER_OF_TIMES_WE_GET_DATA = 5;
    private static final String GGG_CHANGE_ID_URL = "https://www.pathofexile.com/api/trade/data/change-ids";
    private static final GGGAPIHandler.APIType API_TYPE = GGGAPIHandler.APIType.PUBLIC_STASHES;


    static void GetGGGDataAndInsertResult() {
        PublicStashChangeIdService publicStashChangeIdService = new PublicStashChangeIdService(GGG_CHANGE_ID_URL);
        String changeId = publicStashChangeIdService.fetchLatestPageChangeId();
        GGGAPIHandler apiHandler = new GGGAPIHandler();

        for (int i = 0; i < NUMBER_OF_TIMES_WE_GET_DATA; i++) {
            try {
                APIResultData result = apiHandler.fetchPublicStashData(API_TYPE, changeId);
                ResultDTO resultDTO = JSONParser.parseAPIResultData(result);

                if ((resultDTO.getStashes() == null) || resultDTO.getStashes().isEmpty()) {
                    return;
                }

                ResultDAO resultDAO = new ResultDAO();
                resultDAO.insertResult(resultDTO);

                if (changeId.equalsIgnoreCase(resultDTO.getNextChangeId())) {
                    return;
                }

                GGGPublicStashProcessOrchestratorLogger.log(Level.INFO, "Finished inserting for change ID {}", changeId);
                changeId = resultDTO.getNextChangeId();
            }
            catch (Exception e) {
                GGGPublicStashProcessOrchestratorLogger.log(Level.ERROR, e.getMessage());
            }
        }
    }
}
