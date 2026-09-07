import java.util.*;

class Solution {
    private static final int MAX = 555_555;
    
    public int[] solution(int m, int n, int h, 
                          int w, int[][] drops) {
        // 각 칸이 젖는 시간 기록
        int[][] time = new int[m][n];
        for (int i=0; i<m; i++) {
            Arrays.fill(time[i], MAX);
        }
        
        for (int i=0; i<drops.length; i++) {
            int r = drops[i][0];
            int c = drops[i][1];
            time[r][c] = i + 1;
        }
        
        // 가로 방향 슬라이딩 윈도우 최솟값 계산
        // rowMins[r][c] = r행에서 열이 [c, c+w-1] 구간인 w개의 칸 중 최솟값
        int[][] rowMins = new int[m][n-w+1];
        int[] dq = new int[n];
        
        for (int r=0; r<m; r++) {
            int head = 0, tail = 0; // 덱 앞, 뒤 포인터
            
            for (int c=0; c<n; c++) {
                // 덱의 뒤에서부터 현재 값보다 크거나 같은 값은 모두 제거
                while (head < tail && time[r][c] <= time[r][dq[tail-1]]) {
                    tail--;
                }
                // 현재 인덱스를 덱의 뒤에 삽입
                dq[tail++] = c;
                
                // 윈도우 갱신) 덱의 앞에 있는 인덱스가 w을 벗어났다면 제거
                while (head < tail && dq[head] <= c-w) {
                    head++;
                }
                
                // 윈도우의 크기가 w가 되는 시점부터 최솟값을 기록
                if (w-1 <= c) {
                    rowMins[r][c-w+1] = time[r][dq[head]];
                }
            }
        }
        
        // 세로 방향 슬라이딩 윈도우를 가로 최솟값 배열에 적용해 2차원 최솟값 구하기
        int maxMinTime = -1;
        int bestR = -1;
        int bestC = -1;
        
        dq = new int[m];
        
        for (int c=0; c<=n-w; c++) {
            int head = 0, tail = 0;
            
            for (int r=0; r<m; r++) {
                // 덱의 뒤에서 현재 값보다 크거나 같은 값 제거
                while (head < tail && rowMins[r][c] <= rowMins[dq[tail-1]][c]) {
                    tail--;
                }
                
                // 현재 행 인덱스 삽입
                dq[tail++] = r;
                
                // 윈도우 갱신) 덱의 앞 인덱스가 h를 벗어났다면 제거
                while (head < tail && dq[head] <= r-h) {
                    head++;
                }
                
                // 윈도우 크기가 h가 되는 시점부터 2차원 영역의 최솟값 확인
                if (h-1 <= r) {
                    int curMinTime = rowMins[dq[head]][c];
                    int curR = r - h + 1;
                    
                    if (maxMinTime < curMinTime) {
                        maxMinTime = curMinTime;
                        bestR = curR;
                        bestC = c;
                    } else if (maxMinTime == curMinTime) {
                        if (curR < bestR || (curR == bestR && c < bestC)) {
                            bestR = curR;
                            bestC = c;
                        }
                    }
                }
            }
        }
        
        return new int[] {bestR, bestC};
    }
    
}