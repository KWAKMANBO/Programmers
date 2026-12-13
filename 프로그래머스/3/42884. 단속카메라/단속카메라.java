import java.util.*;

class Solution {
    public int solution(int[][] routes) {
        int answer = 0;

        // lambda
        Arrays.sort(routes, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        int currentStart = routes[0][0];
        int currentEnd = routes[0][1];

        for (int i = 1; i < routes.length; i++) {
            if (routes[i][0] > currentEnd) {
                currentStart = routes[i][0];
                currentEnd = routes[i][1];
                answer++;
            }else{
                currentStart = Math.max(currentStart, routes[i][0]);
                currentEnd = Math.min(currentEnd, routes[i][1]);
            }


        }

        return answer + 1;
    }

  

}