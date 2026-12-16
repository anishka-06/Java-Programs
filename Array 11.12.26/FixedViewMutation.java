
import java.util.Arrays;
import java.util.List;

public class FixedViewMutation {

    public static void resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Developer", "Tester"};

        resetShiftRoster(roster, "OPEN");

        List<String> rosterList = Arrays.asList(roster);

        System.out.println("After Reset: " + rosterList);

        rosterList.set(1, "Team Lead");

        System.out.println("After List Modification: " +
            Arrays.toString(roster));

        try {
            rosterList.add("Designer");
        }
        catch (UnsupportedOperationException e) {
            System.out.println("Add operation is not allowed");
        }
    }
}
