class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int start = 0;
        int max = 0;
        char[] ch= s.toCharArray();
        if(ch.length==0){
            return 0;
        }
        for(int i=0;i<ch.length;i++){ 
            // len++;          
            if(hm.get(ch[i])!=null){  
                start=Math.max(hm.get(ch[i])+1,start);
            }
            hm.put(ch[i],i); 
            max=Math.max(i-start+1,max);
        }
        return max;
    }
}
