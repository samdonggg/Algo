import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class Main {
    private static int N, K; // 배열 크기, 교환 횟수
    private static long total; // 총 교환 횟수
    private static int[] arr, sortArr;
    private static int[] cntL, swapsInRound;

    public static void main(String[] args) throws IOException {
        init();
        sol();
    }

    private static void sol() {
        if (total < K) {
            System.out.println(-1);
            return;
        }

        // K번째 교환이 포함된 회차 구하기 
        int round = 0; // K번째 교환이 포함된 회차
        long done = 0; // 지금까지 완료된 교환 횟수
        while (done + swapsInRound[round+1] < K) {
            round++;
            done += swapsInRound[round];
        }
        round++;
        int remain = (int)(K - done); // round 회차에서 남은 교환 횟수

        int prevRound = round - 1; // 이전 회차
        int[] prevArr = new int[N]; // 이전 회차 배열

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

        // K번 회차 교환
        int swapCnt = 0;
        for (int i=0; i<N-round; i++) {
            if (prevArr[i] > prevArr[i+1]) {
                swapCnt++;
                if (swapCnt == remain) {
                    System.out.println(prevArr[i+1] + " " + prevArr[i]);
                    return;
                }
                int tmp = prevArr[i];
                prevArr[i] = prevArr[i+1];
                prevArr[i+1] = tmp;
            }
        }

        System.out.println(-1);
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        arr = new int[N];
        sortArr = new int[N];
        cntL = new int[N+2];
        swapsInRound = new int[N+2];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            int num = Integer.parseInt(st.nextToken());
            arr[i] = sortArr[i] = num;
        }

        Arrays.sort(sortArr);
        int[] tree = new int[2 * N];
        total = 0;

        for (int i=0; i<N; i++) {
            int r = Arrays.binarySearch(sortArr, arr[i]);
            int cnt = query(r + 1, N, tree);

            total += cnt;
            cntL[cnt]++;
            update(r, tree);
        }

        // 각 회차 교환 횟수
        for (int r=N; r>=1; r--) {
            swapsInRound[r] = swapsInRound[r+1] + cntL[r];
        }

        br.close();
    }

    static void update(int p, int[] tree) {            // p번 값 하나 추가
        p += N;
        tree[p]++;
        for (; p > 1; p >>= 1)
            tree[p >> 1] = tree[p] + tree[p ^ 1];
    }

    private static int query(int l, int r, int[] tree) {       // [l, r] 구간 합
        int res = 0;
        for (l += N, r += N; l < r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) res += tree[l++];
            if ((r & 1) == 1) res += tree[--r];
        }
        return res;
    }

}
/*

4 6 5 1 3 2
--
4 5 6 1 3 2
4 5 1 6 3 2
4 5 1 3 6 2
4 5 1 3 2 6

4 5 1 3 2 6
--
4 1 5 3 2 6
4 1 3 5 2 6
4 1 3 2 5 6

4 1 3 2 5 6
--
1 4 3 2 5 6
1 3 4 2 5 6
1 3 2 4 5 6

1 3 2 4 5 6
--
1 2 3 4 5 6
 */
