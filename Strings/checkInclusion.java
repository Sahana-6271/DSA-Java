class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] s2Count = new int[26];

        int k = s1.length();

        // Count characters in s1
        for (int i = 0; i < k; i++) {
            s1Count[s1.charAt(i) - 'a']++;
        }

        // Sliding window
        for (int i = 0; i < s2.length(); i++) {

            // Add incoming character
            s2Count[s2.charAt(i) - 'a']++;

            // Remove outgoing character
            if (i >= k) {
                s2Count[s2.charAt(i - k) - 'a']--;
            }

            // Compare frequencies
            if (Arrays.equals(s1Count, s2Count)) {
                return true;
            }
        }

        return false;
    }
}
