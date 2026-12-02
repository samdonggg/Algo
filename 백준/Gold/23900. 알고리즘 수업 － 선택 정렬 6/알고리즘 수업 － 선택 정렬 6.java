import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    private static int N, matchCount;
    private static int[] A, B, sortA;
    private static Map<Integer, Integer> posMap;

    public static void main(String[] args) throws IOException {
        init();
        sol();
    }

    private static void sol() {
        // 초기 상태 배열 A도 정렬 과정에서 발생 가능한 경우로 생각
        if (matchCount == N) {
            System.out.print(1);
            return;
        }

        for (int last=N-1; last>0; last--) {
            int max = sortA[last];
            int maxIdx = posMap.get(max);

            if (last != maxIdx) {
                int cur = A[last];

                if (A[last] == B[last]) matchCount--;
                if (A[maxIdx] == B[maxIdx]) matchCount--;

                A[last] = max;
                A[maxIdx] = cur;
                posMap.put(max, last);
                posMap.put(cur, maxIdx);

                if (A[last] == B[last]) matchCount++;
                if (A[maxIdx] == B[maxIdx]) matchCount++;

                if (matchCount == N) {
                    System.out.print(1);
                    return;
                }
            }
        }

        System.out.print(0);
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        A = new int[N];
        B = new int[N];
        sortA = new int[N];
        posMap = new HashMap<>();

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
            sortA[i] = A[i];
            posMap.put(A[i], i);
        }

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            B[i] = Integer.parseInt(st.nextToken());
            if (A[i] == B[i]) matchCount++;
        }

        Arrays.sort(sortA);
        br.close();
    }

}