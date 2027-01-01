class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            return result;
        }

        int[] sCount = new int[26];
        int[] pCount = new int[26];

        int k = p.length();

        // Store frequency of characters in p
        for (int i = 0; i < k; i++) {
            pCount[p.charAt(i) - 'a']++;
        }

        // Sliding window
        for (int i = 0; i < s.length(); i++) {

            // Add current character
            sCount[s.charAt(i) - 'a']++;

            // Remove character outside window
            if (i >= k) {
                sCount[s.charAt(i - k) - 'a']--;
            }

            // Compare frequency arrays
            if (Arrays.equals(sCount, pCount)) {
                result.add(i - k + 1);
            }
        }

        return result;
    }
}
