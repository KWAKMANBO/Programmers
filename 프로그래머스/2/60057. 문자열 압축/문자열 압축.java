class Solution {
    public int solution(String s) {
        int answer = s.length();

        for (int i = 1; i <= s.length() / 2; i++) {
            String token = s.substring(0, i);
            StringBuilder sb = new StringBuilder();
            int len = i;
            int cnt = 1;

            for (int j = i; j < s.length(); j += len) {
                String next = s.substring(
                        j, Math.min(j + len, s.length())
                );

                if (token.equals(next)) {
                    cnt++;
                } else {
                    String t = cnt > 1 ? cnt + token : token;
                    sb.append(t);

                    token = next;
                    cnt = 1;
                }
            }

            // 마지막 token 처리
            String t = cnt > 1 ? cnt + token : token;
            sb.append(t);

            answer = Math.min(answer, sb.length());
        }

        return answer;
    }
}