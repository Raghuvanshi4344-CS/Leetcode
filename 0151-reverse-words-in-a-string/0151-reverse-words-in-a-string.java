class Solution {
    public String reverseWords(String s) {
        StringBuilder sb=new StringBuilder();
        int i=s.length()-1;
        StringBuilder temp=new StringBuilder();
        while(i>=0){
            if(s.charAt(i)==' '){
                if (temp.length() > 0) {
                    if (sb.length() > 0) sb.append(' ');
                    sb.append(temp.reverse());
                    temp.setLength(0);
                }
            }
            else temp.append(s.charAt(i));
            i--;
        }
        if (temp.length() > 0) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(temp.reverse());
        }
        return sb.toString();
    }
}