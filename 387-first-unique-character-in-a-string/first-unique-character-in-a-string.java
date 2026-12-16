class Solution {
    public int firstUniqChar(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int count =1;

        //counting the frequency of the character
        for(int i=0; i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        //finding the first unique character
        int j=0;
        while(j<s.length()){
            if((map.get(s.charAt(j))==1))
                return j;
            j++;
            
        }
        return -1;
    }
}