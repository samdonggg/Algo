import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static int N, K; // 배열 크기, 교환 횟수
    private static int[] A;

    public static void main(String[] args) throws IOException {
        init();
        sol();
    }

    private static void sol() {
        int cnt = 0;

        for (int last=N-1; last>0; last--) {
            int maxIdx = 0;

            for (int i=1; i<=last; i++) {
                if (A[maxIdx] < A[i]) {
                    maxIdx = i;
                }
            }

            if (maxIdx != last) {
                int temp = A[maxIdx];
                A[maxIdx] = A[last];
                A[last] = temp;
                cnt++;

                if (cnt == K) {
                    StringBuilder ans = new StringBuilder();

                    for (int i=0; i<N; i++) {
                        ans.append(A[i]).append(" ");
                    }

                    System.out.print(ans);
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
        A = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        br.close();
    }

}