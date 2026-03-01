import java.util.ArrayList;
import java.util.Comparator;
import java.util.*;

public class ActivitySelection {
    public static void main(String[] args) {
        int start[] = { 1, 3, 0, 5, 8, 5 };
        int end[] = { 2, 4, 6, 7, 9, 9 };

        // // end time basis sorted-given
        // int maxAct = 0;
        // ArrayList<Integer> res = new ArrayList<>();

        // // 1st activity
        // res.add(0);
        // maxAct++;
        // int lastEnd = end[0];

        // for (int i = 0; i < end.length; i++) {
        // if (start[i] >= lastEnd) {
        // res.add(i);
        // maxAct++;
        // lastEnd = end[i];
        // }
        // }

        // System.out.println("Max. activity: " + maxAct);
        // for (int i = 0; i < res.size(); i++) {
        // System.out.println("A" + res.get(i));
        // }
        // System.out.println();

        // -------------------------------------------------------------------

        // if end time basis not sorted-given -O(nlogn)
        // sorting
        int activities[][] = new int[start.length][3];

        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }
        // lambda function -> shortform
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        int maxAct = 0;
        ArrayList<Integer> res = new ArrayList<>();

        // 1st activity
        res.add(activities[0][0]);
        maxAct++;
        int lastEnd = activities[0][2];

        for (int i = 1; i < end.length; i++) {
            if (activities[i][1] >= lastEnd) {
                res.add(activities[i][0]);
                maxAct++;
                lastEnd = activities[i][2];
            }
        }

        System.out.println("Max. activity: " + maxAct);
        for (int i = 0; i < res.size(); i++) {
            System.out.println("A" + res.get(i));
        }
        System.out.println();

    }
}
