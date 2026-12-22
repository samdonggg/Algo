import java.io.*;
import java.util.*;

public class Main {
    private static int[] A;
    private static int K, cnt;
    private static String ans = "-1";
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        
        A = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i=0; i<N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        
        br.close();
        
        quickSort(0, N-1);
        System.out.print(ans);
    }
    
    private static void quickSort(int p, int r) {
        if (p >= r || cnt >= K) return;
        
        int q = partition(p, r);
        
        quickSort(p, q-1);
        quickSort(q+1, r);
    }
    
    private static int partition(int p, int r) {
        int x = A[r];
        int i = p-1;
        
        for (int j=p; j<r; j++) {
            if (A[j] <= x) swap(++i, j);
        }
        
        if (i+1 != r) swap(i+1, r);
        
        return i+1;
    }
    
    private static void swap(int a, int b) {
        int tmp = A[a];
        A[a] = A[b];
        A[b] = tmp;
        
        if (++cnt == K) {
            ans = Math.min(A[a], A[b]) + " " + Math.max(A[a], A[b]);
        }
    }
    
}
