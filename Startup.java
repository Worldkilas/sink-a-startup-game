
import java.util.ArrayList;

public class Startup {
    private String name;
    private ArrayList<String> locationCells;
    // private ArrayList<String> numOfHits;

    void setName(String startupName) {
        name = startupName;
    }

    void setLocationCells(ArrayList<String> cells) {
        locationCells = cells;
    }

    public String checkYourself(String userInput) {
        String result = "miss";

        boolean isIncluded = locationCells.contains(userInput);

        if (isIncluded) {
            locationCells.remove(userInput);
            if (locationCells.isEmpty()) {
                result = "kill";
            } else {
                result = "hit";
            }
        }

        return result;
    }

}
