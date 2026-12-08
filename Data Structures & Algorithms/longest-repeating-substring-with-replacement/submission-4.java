class Solution {
    public int characterReplacement(String s, int k) {
        int start=0;
        int maxfreq=1;
        int ws=0;
        int maxlen=0;
        char[] ch = s.toCharArray();
        if(ch.length==1){
            return 1;
        }

        HashMap<Character,Integer> hm = new HashMap<>();
        hm.put(ch[0],1);
        for(int i = 1;i<ch.length;i++){
            ws=i-start+1;
            if(hm.get(ch[i])==null){
                hm.put(ch[i],1);               
            }
            else{
                hm.put(ch[i],hm.get(ch[i])+1);
                maxfreq=Math.max(maxfreq,hm.get(ch[i]));
            }
            if(ws-maxfreq>k){  
                    hm.put(ch[start],hm.get(ch[start])-1);             
                    start+=1;
                    ws-=1;
                }
            maxlen=Math.max(maxlen,ws);
            // System.out.println("mf" + maxfreq);
            // System.out.println("ws" + ws);
        }
        return maxlen;
    }
}
