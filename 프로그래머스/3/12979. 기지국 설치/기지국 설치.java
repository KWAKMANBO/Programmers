class Solution {
    public int solution(int n, int[] stations, int w) {
        int answer = 0;
        int start = 1;
        int coverage = 2 * w + 1;

        for (int s : stations) {
            int left = s - w;
            int right = s + w;

            int length = left - start;
            if (length > 0) {
                answer += (length + coverage - 1) / coverage;
            }

            start = right + 1;
        }

        if (start <= n) {
            answer += (n - start + 1+ coverage - 1) / coverage;
        }

        return answer;
    }
}