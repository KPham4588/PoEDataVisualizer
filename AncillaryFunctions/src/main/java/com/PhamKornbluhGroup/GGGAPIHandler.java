package com.PhamKornbluhGroup;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;

public class GGGAPIHandler {
    private final static Logger GGGAPIHandlerLogger = LogManager.getLogger(GGGAPIHandler.class);

    public enum APIType {
        PUBLIC_STASHES("https://api.pathofexile.com/public-stash-tabs?id=%s"),
        CURRENCY_EXCHANGE("https://web.poecdn.com/api/currency-exchange?id=%s");

        private final String urlTemplate;

        APIType(String urlTemplate) {
            this.urlTemplate = urlTemplate;
        }

        public String getUrlTemplate() {
            return urlTemplate;
        }
    }

    /**
     * Returns an HttpURLConnection object that takes an API_T page change ID and
     * connects to the PoE public stash tab API. The caller should close this connection
     */
    private HttpURLConnection createAndOpenGETConnection(APIType type, String pageChangeId) throws IOException {
        String requestURL = String.format(type.getUrlTemplate(), pageChangeId);

        URL url = new URL(requestURL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");

        String[] gggBearerToken = SecretsHelper.getFormattedGGGBearerToken();
        connection.setRequestProperty(gggBearerToken[0], gggBearerToken[1]);

        String[] gggUserAgent = SecretsHelper.getFormattedGGGBearerTokenUserAgent();
        connection.setRequestProperty(gggUserAgent[0], gggUserAgent[1]);

        return connection;
    }

    public APIResultData fetchPublicStashData(APIType type, String pageChangeId) {
        HttpURLConnection connection = null;
        APIResultData resultData = new APIResultData();

        try {
            connection = createAndOpenGETConnection(type, pageChangeId);

            //b Connect here. Disconnect happens in finally block
            connection.connect();

            resultData.initResultData(connection);
        }
        catch (Exception e) {
            GGGAPIHandlerLogger.error("{}{}", e.getMessage(), Arrays.toString(e.getStackTrace()));
        }
        finally {
            try {
                connection.disconnect();
            }
            catch (Exception e) {
                GGGAPIHandlerLogger.error("Got exception when closing API connection. Error = {}{}", e.getMessage(), type);
            }
        }
        return resultData;
    }
}
