import java.util.*;

class Solution {
    public int[] solution(int n, int s) {

        if (s / n == 0) return new int[]{-1};
        
        int[] answer = new int[n];
        int val = s / n;
        int residual = s % n;
        for (int i = 0; i < n; i++) {
            answer[i] = val;

            if (residual != 0) {
                answer[i] += 1;
                residual--;
            }
        }


        Arrays.sort(answer);
        return answer;
    }
}

