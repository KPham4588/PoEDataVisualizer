package com.PhamKornbluhGroup.services;

import com.PhamKornbluhGroup.DTO.FiltrationDTO.ChartData;
import com.PhamKornbluhGroup.DTO.FiltrationDTO.PriceDTO;
import com.PhamKornbluhGroup.DTO.ItemDTO;
import com.PhamKornbluhGroup.DTO.PublicStashChangeDTO;
import com.PhamKornbluhGroup.utilities.StashAndItemPriceParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

@Service
public class ItemChartDataService {
    private final static Logger ItemChartDataServiceLogger = LogManager.getLogger(ItemChartDataService.class);

    public ArrayList<ChartData> convertPublicStashChangeDTOsIntoChartData(ArrayList<PublicStashChangeDTO> publicStashChangeDTOs) {
        HashMap<Long, PriceDTO> map = new HashMap<>();

        // Go through the list converting relevant objects into ChartData format
        // ChartData is the format expected by "Lightweight Charts™" on the front-end
        for (PublicStashChangeDTO currentStash : publicStashChangeDTOs) {

            // When querying for Magebloods in Kalandra league for example, you might get a list of
            // 5 publicStashChangeDTOs. But there might be 2 Magebloods in each of them, so grab all items
            // from each stash tab. for each one, see if it has a valid sale price
            ArrayList<ItemDTO> itemsInCurrentStash = currentStash.getItems();
            for (ItemDTO currentItem : itemsInCurrentStash) {
                ItemChartDataServiceLogger.trace("currentItem = {}", currentItem.toString());

                PriceDTO parsedItem = StashAndItemPriceParser.parseItemPriceAndTimestamp(currentStash, currentItem);
                ItemChartDataServiceLogger.trace("parsedItem = {}", parsedItem.toString());

                ItemChartDataServiceLogger.trace("parsedItem isPriceValid = {}", parsedItem.isPriceValid());
                if (parsedItem.isPriceValid()) {
                    maybeUpdateHashMap(map, parsedItem);
                }
            }
        }
        ArrayList<ChartData> resultList = convertMapToChartDataList(map);

        // Lightweight Charts expects the list to be sorted by timestamp in ascending order, or it won't work
        resultList.sort(Comparator.comparing(ChartData::getTimeStamp));

        return resultList;
    }

    /**
     * <b>Summary:</b> This method is used to populate a hashmap with a max of one item per unique timestamp,
     * where the chosen item is always the cheapest.
     * <br>
     * <br>
     * <b>Reasoning:</b> This is done because LightWeight Charts™, used to display this
     * data on the frontend, only accepts unique-timestamped entries.
     *
     * <h3>Implementation:</h3>
     * <ul>
     *     <li> Attempt to retrieve a pre-existing hashmap entry which matches the timestamp of the new item </li>
     *     <li> If the timestamp is unique, meaning there is no pre-existing item with the same timestamp, then add the item </li>
     *     <li> If there is a conflict, meaning two entries have the same timestamp, choose the lower-priced option</li>
     * </ul>
     */
    private void maybeUpdateHashMap(HashMap<Long, PriceDTO> map, PriceDTO parsedItem) {
        Long newTimestamp = parsedItem.getTimestamp();
        double newPriceInChaos = parsedItem.calculatePriceInChaos();

        PriceDTO itemWithDuplicateTimestamp = map.get(newTimestamp);
        if (itemWithDuplicateTimestamp == null) {
            // If we reach here, this means there is no duplicate timestamp
            map.put(newTimestamp, parsedItem);
            return;
        }

        // If two items share a timestamp, we don't want the new item unless its lower price
        if (itemWithDuplicateTimestamp.calculatePriceInChaos() <= newPriceInChaos) {
            return;
        }
        // Override the existing item with the newer and cheaper option
        map.put(newTimestamp, parsedItem);
    }

    /**
     * <b>Summary:</b> This method converts a {@code HashMap<Long, PriceDTO>} into {@code ArrayList<ChartData>}.
     * <br>
     * <br>
     * <b>Reasoning:</b> This is the expected format for data entered into LightWeight Charts™ on the frontend
     *
     * <h3>Implementation:</h3>
     * <ul>
     *     <li> Attempt to retrieve a pre-existing hashmap entry which matches the timestamp of the new item </li>
     *     <li> If the timestamp is unique, meaning there is no pre-existing item with the same timestamp, then add the item </li>
     *     <li> If there is a conflict, meaning two entries have the same timestamp, choose the lower-priced option</li>
     * </ul>
     */
    private ArrayList<ChartData> convertMapToChartDataList(HashMap<Long, PriceDTO> map) {
        ArrayList<ChartData> chartDataArrayList = new ArrayList<>();

        for (PriceDTO nextPrice : map.values()) {
            ChartData data = new ChartData();
            ItemChartDataServiceLogger.trace("nextPrice calculatePriceInChaos = {}", nextPrice.calculatePriceInChaos());
            data.setValue(nextPrice.calculatePriceInChaos());
            data.setTimeStamp(nextPrice.getTimestamp());
            chartDataArrayList.add(data);
        }
        return chartDataArrayList;
    }
}
