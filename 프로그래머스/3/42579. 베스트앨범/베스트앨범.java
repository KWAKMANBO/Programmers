import java.sql.Array;
import java.util.*;

class Solution {

    static class Statistics {

        int sum;
        int[] songs;

        Statistics(int sum, int[] songs) {
            this.sum = sum;
            this.songs = songs;
        }
    }

    public int[] solution(String[] genres, int[] plays) {

        ArrayList<Integer> answer = new ArrayList<>();

        HashMap<String, ArrayList<int[]>> songs = new HashMap<>();
        ArrayList<Statistics> lst = new ArrayList<>();

        for (int i = 0; i < genres.length; i++) {
            songs.computeIfAbsent(genres[i], k -> new ArrayList<>()).add(new int[]{i, plays[i]});
        }

        for (String k : songs.keySet()) {
            int sum = 0;
            int[] top2 = new int[2];
            songs.get(k).sort((a, b) -> {
                if (a[1] == b[1]) return Integer.compare(a[0], b[0]);

                return -1 * Integer.compare(a[1], b[1]);
            });

            for (int[] s : songs.get(k)) {
                sum += s[1];
            }
            int[] tmp = new int[2];

            tmp[0] = songs.get(k).get(0)[0];

            tmp[1] = songs.get(k).size() > 1 ? songs.get(k).get(1)[0] : -1;

            lst.add(new Statistics(sum, tmp));
        }

        lst.sort((a, b) -> {
            return -1 * Integer.compare(a.sum, b.sum);
        });

        for (Statistics l : lst) {

            Arrays.stream(l.songs).forEach(s -> {
                if (s != -1) answer.add(s);
            });
        }


        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}