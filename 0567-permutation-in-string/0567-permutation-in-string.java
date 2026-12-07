import java.util.Arrays;

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if (n1 > n2) return false;
        int[] s1Freq = new int[26];
        int[] windowFreq = new int[26];
        for (int i = 0; i < n1; i++) {
            s1Freq[s1.charAt(i) - 'a']++;
            windowFreq[s2.charAt(i) - 'a']++;
        }
        if (Arrays.equals(s1Freq, windowFreq)) return true;
        for (int r = n1; r < n2; r++) {
            windowFreq[s2.charAt(r) - 'a']++;          
            windowFreq[s2.charAt(r - n1) - 'a']--;     
            
            if (Arrays.equals(s1Freq, windowFreq)) return true;
        }
        
        return false;
    }
}