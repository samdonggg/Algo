import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

// 삽입 정렬 4
public class Main {
    private static int N;
    private static long K, totalCnt;
    private static int[] arr;
    private static long[] swaps;

    public static void main(String[] args) throws IOException {
        init();
        int result = sol();

        System.out.print(result);
    }

    private static int sol() {
        if (totalCnt < K) {
            return -1;
        }

        // K번째 저장이 포함된 인덱스 차례 구하기
        int idx = 0;
        long done = 0;
        while (swaps[idx+1] < K) {
            idx++;
            done = swaps[idx];
        }
        int targetCnt = (int) (K - done); // 남은 횟수

        // 이전 회차 완성된 배열 구하기
        int prevIdx = idx - 1;
        if (prevIdx != 0) {
            Arrays.sort(arr, 0, idx);
        }

        // 해당 차례 삽입 정렬
        int cnt = 0;
        int tmp = arr[idx];
        int j = idx - 1;

        while (j >= 0 && arr[j] > tmp) {
            arr[j+1] = arr[j];
            
            if (++cnt == targetCnt) {
                return arr[j+1];
            }
            
            j--;
        }

        return tmp;
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Long.parseLong(st.nextToken());
        arr = new int[N];
        int[] sorted = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            sorted[i] = arr[i];
        }

        br.close();

        Arrays.sort(sorted);
        int[] tree = new int[N*2];
        int[] cntL = new int[N];
        swaps = new long[N+2];

        for (int i=0; i<N; i++) {
            int r = Arrays.binarySearch(sorted, arr[i]);
            int cnt = query(r+1, N, tree);

            totalCnt += cnt;
            if (cnt > 0) totalCnt++;
            cntL[i] = cnt;
            update(r, tree);
        }

        for (int i=1; i<=N; i++) {
            swaps[i] = swaps[i-1] + cntL[i-1];
            if (cntL[i-1] > 0) swaps[i]++;
        }

    }

    private static void update(int n, int[] tree) {
        n += N;
        tree[n]++;

        for (; n>1; n >>= 1) {
            tree[n>>1] = tree[n] + tree[n^1];
        }
    }

    private static int query(int l, int r, int[] tree) {
        int cnt = 0;

        for (l += N,  r+= N; l<r; l >>= 1, r >>= 1) {
            if ((l & 1) == 1) cnt += tree[l++];
            if ((r & 1) == 1) cnt += tree[--r];
        }

        return cnt;
    }

}