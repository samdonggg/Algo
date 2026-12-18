import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        char[] numbers = br.readLine().toCharArray();
        char[] stack = new char[N];
        int removed = 0;
        int top = 0;

        for (int i=0; i<N; i++) {
            char cur = numbers[i];
            
            while (removed < K && top > 0 && stack[top-1] < cur) {
                top--;
                removed++;
            }
            
            stack[top++] = cur;
        }

        br.close();

        System.out.print(new String(stack, 0, N - K));
    }

}