import java.util.ArrayList;
import java.util.Collections;

//issue-----here do not use all slots that avilable before a job deadline
// public class JobSequence {
//     static class Job {
//         int deadline;
//         int profit;
//         int id;

//         public Job(int d, int p, int i) {
//             deadline = d;
//             profit = p;
//             id = i;
//         }
//     }

//     public static void main(String[] args) {
//         // int jobsInfo[][] = { { 4, 20 }, { 1, 10 }, { 1, 40 }, { 1, 30 } };
//         int jobsInfo[][] = { { 3, 18 }, { 2, 15 }, { 4, 20 }, { 1, 10 }, { 1, 40 } };

//         ArrayList<Job> jobs = new ArrayList<>();

//         for (int i = 0; i < jobsInfo.length; i++) {
//             jobs.add(new Job(jobsInfo[i][0], jobsInfo[i][1], i));
//         }

//         // accending order of profit
//         // Collections.sort(jobs, (obj1,obj2) -> obj1.profit - obj2.profit);

//         // descending order of profit
//         Collections.sort(jobs, (obj1, obj2) -> obj2.profit - obj1.profit);

//         ArrayList<Integer> seq = new ArrayList<>();
//         int time = 0;
//         for (int i = 0; i < jobs.size(); i++) {
//             Job curr = jobs.get(i);
//             if (curr.deadline > time) {
//                 seq.add(curr.id);
//                 time++;
//             }
//         }

//         // print seq
//         System.out.println("Max jobs = " + seq.size());
//         for (int i = 0; i < seq.size(); i++) {
//             System.out.println(seq.get(i) + " ");
//         }
//         System.out.println();

//     }
// }

//Job must finish on or before its deadline.
public class JobSequence {

    static class Job {
        int deadline, profit, id;

        public Job(int d, int p, int i) {
            deadline = d;
            profit = p;
            id = i;
        }
    }

    public static void main(String[] args) {

        // int jobsInfo[][] = { { 4, 20 }, { 1, 10 }, { 1, 40 }, { 1, 30 } };
        int jobsInfo[][] = { { 3, 18 }, { 2, 15 }, { 4, 20 }, { 1, 10 }, { 1, 40 } };

        ArrayList<Job> jobs = new ArrayList<>();

        for (int i = 0; i < jobsInfo.length; i++) {
            jobs.add(new Job(jobsInfo[i][0], jobsInfo[i][1], i));
        }

        // Descending profit
        Collections.sort(jobs, (a, b) -> b.profit - a.profit);

        int maxDeadline = 0;
        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }

        boolean slot[] = new boolean[maxDeadline + 1];

        ArrayList<Integer> seq = new ArrayList<>();

        for (int i = 0; i < jobs.size(); i++) {
            Job curr = jobs.get(i);

            for (int t = curr.deadline; t > 0; t--) {
                if (!slot[t]) {
                    slot[t] = true;
                    seq.add(curr.id);
                    break;
                }
            }
        }

        System.out.println("Max jobs = " + seq.size());
        for (int id : seq) {
            System.out.print(id + " ");
        }
    }
}