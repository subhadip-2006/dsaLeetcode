class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String prefixWord = "";
        for(int i = 0 ; i < words.length ; i++){
            prefixWord+=words[i];
            if(s.equals(prefixWord)) return true;
        }
        return false;
    }
}