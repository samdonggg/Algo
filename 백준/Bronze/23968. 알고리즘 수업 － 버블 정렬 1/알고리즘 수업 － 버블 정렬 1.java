import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static int N, K;
    private static int[] A;

    public static void main(String[] args) throws IOException {
        init();
        sol();
    }

    private static void sol() {
        int cnt = 0;

        for (int i=0; i<N-1; i++) {
            boolean swapped = false;

            for (int j=0; j<N-1-i; j++) {
                if (A[j] > A[j+1]) {
                    int tmp = A[j];
                    A[j] = A[j+1];
                    A[j+1] = tmp;
                    swapped = true;

                    if (++cnt == K) {
                        System.out.println(A[j] + " " + A[j+1]);
                        return;
                    }
                }
            }
            if (!swapped) {
                break;
            }
        }

        System.out.println(-1);
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        A = new int[N];

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        br.close();
    }

}