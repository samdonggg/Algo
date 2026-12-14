import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 삽입 정렬 1
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int cnt = 0;
        for (int i=1; i<N; i++) {
            int tmp = arr[i];
            int j = i-1;

            while (j >= 0 && arr[j] > tmp) {
                arr[j+1] = arr[j];
                if (++cnt == K) {
                    System.out.print(arr[j+1]);
                    return;
                }
                j--;
            }

            if (j+1 != i) {
                arr[j+1] = tmp;
                if (++cnt == K) {
                    System.out.print(tmp);
                    return;
                }
            }
        }

        System.out.print(-1);
    }

}