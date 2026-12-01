import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    private static int N, K;
    private static int[] arr, sortArr;
    private static Map<Integer, Integer> posMap;

    public static void main(String[] args) throws IOException {
        init();
        int cnt = getSwapCount();

        if (cnt < K) {
            System.out.print(-1);
        } else {
            StringBuilder ans = new StringBuilder();

            for (int num : arr) {
                ans.append(num).append(" ");
            }

            System.out.print(ans);
        }
    }

    private static int getSwapCount() {
        int cnt = 0;

        for (int last=N-1; last>0; last--) {
            int max = sortArr[last];
            int maxIdx = posMap.get(max);

            if (last != maxIdx) {
                int cur = arr[last];

                arr[last] = max;
                arr[maxIdx] = cur;
                posMap.put(max, last);
                posMap.put(cur, maxIdx);

                if (++cnt == K) return cnt;
            }

            posMap.remove(max);
        }

        return cnt;
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        arr = new int[N];
        sortArr = new int[N];
        posMap = new HashMap<>();

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            int num = Integer.parseInt(st.nextToken());
            arr[i] = num;
            sortArr[i] = num;
            posMap.put(num, i);
        }

        Arrays.sort(sortArr);
        br.close();
    }

}