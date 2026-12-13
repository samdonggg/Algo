import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 버블 정렬 6
public class Main {
    private static int N, K; // 배열 크기, 교환 횟수
    private static int originMatchCount;
    private static int[] arrA, arrB;
    private static int[] swapsInRound;
    private static long totalA, totalB; // 총 교환 횟수

    public static void main(String[] args) throws IOException {
        init();
        sol();
    }

    private static void sol() {
        long c = totalA - totalB;
        
        if (originMatchCount == N) {
            System.out.print(1);
            return;
        }
        if (c <= 0 || c > K) {
            System.out.print(0);
            return;
        }

        int round = 0;
        long done = 0;
        while (done + swapsInRound[round+1] < c) {
            round++;
            done += swapsInRound[round];
        }
        round++;
        int targetCnt = (int) (c - done);

        int prevRound = round - 1;
        int[] prevArr = new int[N];

        if (prevRound == 0) {
            prevArr = arrA;
        } else {
            int idx = 0;
            PriorityQueue<Integer> pq = new PriorityQueue<>();

            for (int i=0; i<N; i++) {
                pq.offer(arrA[i]);
                if (pq.size() > prevRound) {
                    prevArr[idx++] = pq.poll();
                }
            }

            while (!pq.isEmpty()) {
                prevArr[idx++] = pq.poll();
            }
        }

        int swapCnt = 0;
        int matchCount = 0;
        for (int i=0; i<N-round; i++) {
            if (prevArr[i] > prevArr[i+1]) {
                swapCnt++;

                int tmp = prevArr[i];
                prevArr[i] = prevArr[i+1];
                prevArr[i+1] = tmp;

                if (swapCnt == targetCnt) {
                    break;
                }
            }
        }

        for (int i=0; i<N; i++) {
            if (arrB[i] == prevArr[i]) {
                matchCount++;
            }
        }

        if (matchCount < N) System.out.print(0);
        else System.out.print(1);
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        arrA = new int[N];
        arrB = new int[N];
        int[] sortArrA = new int[N];
        int[] sortArrB = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            int num = Integer.parseInt(st.nextToken());
            arrA[i] = sortArrA[i] = num;
        }

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            int num = Integer.parseInt(st.nextToken());
            arrB[i] = sortArrB[i] = num;
        }
        br.close();

        Arrays.sort(sortArrA);
        Arrays.sort(sortArrB);

        int cnt = 0;
        for (int i=0; i<N; i++) {
            if (sortArrA[i] == sortArrB[i]) {
                cnt++;
            }
            if (arrA[i] == arrB[i]) {
                originMatchCount++;
            }
        }

        if (cnt < N) {
            System.out.print(0);
            System.exit(0);
        }

        totalA = 0;
        int[] treeA = new int[N * 2];
        int[] cntLA = new int[N + 2];
        swapsInRound = new int[N + 2];
        int[] treeB = new int[N * 2];

        for (int i=0; i<N; i++) {
            int a = Arrays.binarySearch(sortArrA, arrA[i]);
            int cntA = query(a+1, N, treeA);
            int b = Arrays.binarySearch(sortArrB, arrB[i]);
            int cntB = query(b+1, N, treeB);

            totalA += cntA;
            totalB += cntB;
            cntLA[cntA]++;
            update(a, treeA);
            update(b, treeB);
        }

        // 각 회차별 교환 횟수
        for (int i=N; i>=1; i--) {
            swapsInRound[i] = swapsInRound[i+1] + cntLA[i];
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