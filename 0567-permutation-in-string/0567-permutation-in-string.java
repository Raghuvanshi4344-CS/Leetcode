class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();
        if(n1>n2) return false;
        int s1f[]=new int[26];
        int win[]=new int[26];
        for(int i=0;i<n1;i++){
            s1f[s1.charAt(i)-'a']++;
            win[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(s1f,win)) return true;
        for(int r=n1;r<n2;r++){
            win[s2.charAt(r)-'a']++;
            win[s2.charAt(r-n1)-'a']--;
            if(Arrays.equals(s1f,win)) return true;
        }
        return false;
    }
}