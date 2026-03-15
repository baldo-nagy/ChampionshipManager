package main;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class RallyRaceResult implements RaceResult{
    private final String raceName;
    private final String location;
    private final Map<Driver, Integer> results = new HashMap<>();

    public RallyRaceResult(String raceName, String location) {
        this.location = location;
        this.raceName = raceName;
    }

    //GETTERS
    public String getRaceName() {
        return this.raceName;
    }

    public String getLocation() {
        return this.location;
    }

    //RECORD THE RESULT
    @Override
    public void recordResult(Driver driver,int points) {
        results.put(driver, points);
    }

    // GETTER POINTS
    @Override
    public int getDriverPoints(Driver driver) {
        return results.get(driver);
    }

    //GET RESULT SORTED
    @Override
    public Map<Driver, Integer> getResults() {
        //SORTING ALGORITHM
        Map<Driver, Integer> sortedByValueDesc = results.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toMap(
                Map.Entry::getKey, 
                Map.Entry::getValue, 
        (oldValue, newValue) -> oldValue, LinkedHashMap::new));
        return sortedByValueDesc;
    }
}
