import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    private static int N, K; // 배열 크기, 교환 횟수
    private static int[] arr;
    private static int[] swapsInRound;
    private static long total; // 총 교환 횟수

    public static void main(String[] args) throws IOException {
        init();
        sol();
    }

    private static void sol() {
        if (total < K) {
            System.out.print(-1);
            return;
        }

        int round = 0; // K번째 교환이 포함된 회차
        long done = 0; // 완료된 교환 횟수
        while (done + swapsInRound[round+1] < K) {
            round++;
            done += swapsInRound[round];
        }
        round++;
        int targetCnt = (int) (K - done); // K 포함 회차에서 남은 교환 횟수

        int prevRound = round - 1;
        int[] prevArr = new int[N];

        if (prevRound == 0) {
            prevArr = arr;
        } else {
            int idx = 0;
            PriorityQueue<Integer> pq = new PriorityQueue<>();

            for (int i=0; i<N; i++) {
                pq.offer(arr[i]);
                if (pq.size() > prevRound) {
                    prevArr[idx++] = pq.poll();
                }
            }

            while (!pq.isEmpty()) {
                prevArr[idx++] = pq.poll();
            }
        }

        int swapCnt = 0;
        for (int i=0; i<N-round; i++) {
            if (prevArr[i] > prevArr[i+1]) {
                swapCnt++;

                int tmp = prevArr[i];
                prevArr[i] = prevArr[i+1];
                prevArr[i+1] = tmp;

                if (swapCnt == targetCnt) {
                    StringBuilder res = new StringBuilder();
                    for (int n : prevArr) {
                        res.append(n).append(" ");
                    }

                    System.out.print(res);
                    return;
                }
            }
        }

        System.out.print(-1);
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        arr = new int[N];
        int[] sortArr = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            int num = Integer.parseInt(st.nextToken());
            arr[i] = sortArr[i] = num;
        }
        br.close();

        total = 0;
        int[] tree = new int[N * 2];
        int[] cntL = new int[N + 2];
        swapsInRound = new int[N + 2];
        Arrays.sort(sortArr);

        for (int i=0; i<N; i++) {
            int r = Arrays.binarySearch(sortArr, arr[i]);
            int cnt = query(r+1, N, tree);

            total += cnt;
            cntL[cnt]++;
            update(r, tree);
        }

        // 각 회차별 교환 횟수
        for (int i=N; i>=1; i--) {
            swapsInRound[i] = swapsInRound[i+1] + cntL[i];
        }
    }

    private static void update(int n, int[] tree) {
        n += N;
        tree[n]++;

        for (; n>1; n >>= 1) {
            tree[n >> 1] = tree[n] + tree[n^1];
        }
    }

    private static int query(int l, int r, int[] tree) {
        int result = 0;

        for (l += N, r += N; l<r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) result += tree[l++];
            if ((r & 1) == 1) result += tree[--r];
        }

        return result;
    }

}