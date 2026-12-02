class Solution {

    public String encode(List<String> strs) {
        String encode = "";
        for(String str : strs){
            encode+=str.length()+"#"+str;
        }
        return encode;
    }

    public List<String> decode(String str) {
        List<String> decode = new ArrayList<>();
        int j = 0;
        int i = 0;
        while(i<str.length()){

            while(str.charAt(i)!='#') i++;
            int len = Integer.parseInt(str.substring(j,i));
            decode.add(str.substring(i+1,i+1+len));
            i=i+1+len;
            j=i;

        }
        return decode;
    }
}
