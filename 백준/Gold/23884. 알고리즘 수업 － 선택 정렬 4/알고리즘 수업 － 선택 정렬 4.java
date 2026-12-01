import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TreeMap;

public class Main {
    private static int N, K;
    private static int[] A;
    private static TreeMap<Integer, Integer> map;

    public static void main(String[] args) throws IOException {
        init();
        int cnt = getSwapCount();

        if (cnt < K) {
            System.out.print(-1);
        } else {
            StringBuilder ans = new StringBuilder();

            for (int i=0; i<N; i++) {
                ans.append(A[i]).append(" ");
            }

            System.out.print(ans);
        }
    }

    private static int getSwapCount() {
        int cnt = 0;

        for (int last=N-1; last>0; last--) {
            Map.Entry<Integer, Integer> maxEntry = map.lastEntry();
            int max = maxEntry.getKey();
            int maxIdx = maxEntry.getValue();

            if (last != maxIdx) {
                int cur = A[last];

                A[last] = max;
                A[maxIdx] = cur;
                map.put(max, last);
                map.put(cur, maxIdx);

                if (++cnt == K) return cnt;
            }

            map.remove(max);
        }

        return cnt;
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        A = new int[N];
        map = new TreeMap<>();

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            map.put(A[i], i);
        }

        br.close();
    }

}