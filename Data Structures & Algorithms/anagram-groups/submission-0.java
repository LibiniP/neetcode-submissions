class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        boolean[] visited = new boolean[strs.length];
        List<List<String>> result = new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {

            if (visited[i]) {
                continue;
            }

            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            visited[i] = true;

            for (int j = i + 1; j < strs.length; j++) {

                if (visited[j]) {
                    continue;
                }

                if (strs[i].length() == strs[j].length()) {

                    int[] count = new int[26];

                    for (int k = 0; k < strs[i].length(); k++) {
                        count[strs[i].charAt(k) - 'a']++;
                    }

                    for (int k = 0; k < strs[j].length(); k++) {
                        count[strs[j].charAt(k) - 'a']--;
                    }

                    boolean isAnagram = true;

                    for (int k = 0; k < 26; k++) {
                        if (count[k] != 0) {
                            isAnagram = false;
                            break;
                        }
                    }

                    if (isAnagram) {
                        group.add(strs[j]);
                        visited[j] = true;
                    }
                }
            }

            result.add(group);
        }

        return result;
    }
}
