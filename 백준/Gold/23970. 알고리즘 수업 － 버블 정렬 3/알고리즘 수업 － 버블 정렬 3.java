import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    private static int N, matchCount;
    private static int[] A, B;

    public static void main(String[] args) throws IOException {
        init();
        int result = sol();

        System.out.println(result);
    }

    private static int sol() {
        if (matchCount == N) {
            return 1;
        }

        for (int i=0; i<N-1; i++) {
            boolean isSwapped = false;

            for (int j=0; j<N-1-i; j++) {
                if (A[j] > A[j+1]) {
                    if (A[j] == B[j]) matchCount--;
                    if (A[j+1] == B[j+1]) matchCount--;

                    int tmp = A[j];
                    A[j] = A[j+1];
                    A[j+1] = tmp;
                    isSwapped = true;

                    if (A[j] == B[j]) matchCount++;
                    if (A[j+1] == B[j+1]) matchCount++;

                    if (matchCount == N) {
                        return 1;
                    }
                }
            }

            if (!isSwapped) break;
        }

        return 0;
    }

    private static void init() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());
        A = new int[N];
        B = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            B[i] = Integer.parseInt(st.nextToken());
            if (A[i] == B[i]) matchCount++;
        }

        br.close();
    }

}