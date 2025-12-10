import mpi.*;
import java.util.*;

public class FilterTask {
    public static void runFilter() throws MPIException {
        int rank = MPI.COMM_WORLD.Rank();
        int tag = 0;

        int[] nums = {12, 7, 2, 4, 6, 9, 1};
        int n = nums.length;
        int evenRank = n + 1;
        int oddRank = n + 2;
        int finalRank = n + 3;

        //отправка чисел
        if (rank < n) {
            int[] val = {nums[rank]};
            Request req;
            if (val[0] % 2 == 0) {
                req = MPI.COMM_WORLD.Isend(val, 0, 1, MPI.INT, evenRank, tag);
                System.out.println("Число " + val[0] + " отправилось в " + evenRank);
            } else {
                req = MPI.COMM_WORLD.Isend(val, 0, 1, MPI.INT, oddRank, tag);
                System.out.println("Число " + val[0] + " отправилось в " + oddRank);
            }
            req.Wait();
        }

        //четные числа
        if (rank == evenRank) {
            List<Integer> evenList = new ArrayList<>();
            int evenCount = 0;
            for (int x : nums) if (x % 2 == 0) evenCount++;

            Request[] requests = new Request[evenCount];
            int[][] buffers = new int[evenCount][1];

            for (int i = 0; i < evenCount; i++) {
                requests[i] = MPI.COMM_WORLD.Irecv(buffers[i], 0, 1, MPI.INT, MPI.ANY_SOURCE, tag);
            }

            Request.Waitall(requests);

            for (int i = 0; i < evenCount; i++) {
                evenList.add(buffers[i][0]);
            }

            Collections.sort(evenList);
            System.out.println(rank + " отсортирован: " + evenList.toString());

            int[] arr = evenList.stream().mapToInt(Integer::intValue).toArray();
            MPI.COMM_WORLD.Isend(arr, 0, arr.length, MPI.INT, finalRank, tag).Wait();
        }

        //нечетные чисела
        if (rank == oddRank) {
            List<Integer> oddList = new ArrayList<>();
            int oddCount = 0;
            for (int x : nums) if (x % 2 != 0) oddCount++;

            Request[] requests = new Request[oddCount];
            int[][] buffers = new int[oddCount][1];

            for (int i = 0; i < oddCount; i++) {
                requests[i] = MPI.COMM_WORLD.Irecv(buffers[i], 0, 1, MPI.INT, MPI.ANY_SOURCE, tag);
            }

            Request.Waitall(requests);

            for (int i = 0; i < oddCount; i++) {
                oddList.add(buffers[i][0]);
            }

            Collections.sort(oddList);
            System.out.println(rank + " отсортирован: " + oddList.toString());

            int[] arr = oddList.stream().mapToInt(Integer::intValue).toArray();
            MPI.COMM_WORLD.Isend(arr, 0, arr.length, MPI.INT, finalRank, tag).Wait();
        }

        if (rank == finalRank) {
            List<Integer> all = new ArrayList<>();
            int received = 0;

            while (received < 2) {
                Status st = MPI.COMM_WORLD.Iprobe(MPI.ANY_SOURCE, tag);
                if (st != null) {
                    int count = st.Get_count(MPI.INT);
                    int[] buf = new int[count];
                    MPI.COMM_WORLD.Recv(buf, 0, count, MPI.INT, st.source, tag);
                    for (int b : buf) all.add(b);
                    received++;
                }
            }

            Collections.sort(all);
            System.out.println(rank + " принял и отсортировал: " + all.toString());
        }

        MPI.COMM_WORLD.Barrier();
    }
}
