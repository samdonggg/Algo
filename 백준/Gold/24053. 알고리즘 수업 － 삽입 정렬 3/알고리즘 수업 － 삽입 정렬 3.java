import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 삽입 정렬 3
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        int[] arrA = new int[N];
        int[] arrB = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arrA[i] = Integer.parseInt(st.nextToken());
        }

        int matchCount = 0;
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            arrB[i] = Integer.parseInt(st.nextToken());
            if (arrA[i] == arrB[i]) matchCount++;
        }

        br.close();

        if (matchCount == N) {
            System.out.print(1);
        } else {
            for (int i=1; i<N; i++) {
                int tmp = arrA[i];
                int j = i - 1;

                while (j >= 0 && arrA[j] > tmp) {
                    if (arrA[j+1] == arrB[j+1]) matchCount--;
                    arrA[j+1] = arrA[j];
                    if (arrA[j+1] == arrB[j+1]) matchCount++;
                    if (matchCount == N) {
                        System.out.print(1);
                        return;
                    }
                    j--;
                }

                if (j+1 != i) {
                    if (arrA[j+1] == arrB[j+1]) matchCount--;
                    arrA[j+1] = tmp;
                    if (arrA[j+1] == arrB[j+1]) matchCount++;
                    if (matchCount == N) {
                        System.out.print(1);
                        return;
                    }
                }
            }

            System.out.print(0);
        }
    }

}