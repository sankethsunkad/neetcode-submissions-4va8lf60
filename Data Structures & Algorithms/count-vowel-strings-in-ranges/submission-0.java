class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int n = queries.length;
        int[] res = new int[n];
        int m = words.length;

        int overrall = 0;
        int[] status = new int[m];

        for(int i = 0;i < m;i++) {
            if(check(words[i])) {
                overrall++;
            }
            status[i] = overrall;
        }

        for(int i = 0;i < n;i++) {
            int[] query = queries[i];
            if(query[0] == 0) {
                res[i] = status[query[1]];
            }
            else {
                res[i] = status[query[1]] - status[query[0] - 1];
            }
        }
        return res;
    }

    boolean check(String str) {
        char start = str.charAt(0);
        char end = str.charAt(str.length() - 1);
        if((start == 'a' || start == 'e' || start == 'i' || start =='o' || start == 'u') && (end == 'a' || end == 'e' || end =='i' || end == 'o' || end == 'u')) {
            return true;
        }
        return false;
    }
}