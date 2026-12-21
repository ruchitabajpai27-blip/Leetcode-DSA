class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        int[] arr = new int[26];

        // Count characters in magazine
        for(int i = 0; i < magazine.length(); i++) {
            arr[magazine.charAt(i) - 'a']++;
        }

        // Check ransomNote characters
        for(int i = 0; i < ransomNote.length(); i++) {

            char ch = ransomNote.charAt(i);

            arr[ch - 'a']--;

            if(arr[ch - 'a'] < 0) {
                return false;
            }
        }

        return true;
    }
}