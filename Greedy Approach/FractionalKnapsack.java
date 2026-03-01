import java.util.*;

public class FractionalKnapsack {
    public static void main(String[] args) {
        int val[] = { 60, 120, 100 };
        int weight[] = { 10, 30, 20 };
        int w = 50;

        double ratio[][] = new double[val.length][2];
        // 0th col => idx; 1st col => ratio
        for (int i = 0; i < val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i] / (double) weight[i];
        }

        // accending order sorting
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        // need decending order
        double totalProfit = 0;
        for (int i = ratio.length - 1; i >= 0; i--) {
            int idx = (int) ratio[i][0];
            if (w > weight[idx]) {
                w = w - weight[idx];
                totalProfit = totalProfit + val[idx];
            } else {
                totalProfit = totalProfit + (ratio[i][1] * w);
                w = 0;
                break;
            }
        }
        System.out.println(totalProfit);
    }
}
