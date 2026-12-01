class Solution {
    public String reversePrefix(String word, char ch) {
        Stack <Character> ss=new Stack<>();
        int index=-1;
        for(int i=0;i<word.length();i++){
            ss.push(word.charAt(i));
            if(word.charAt(i)==ch){
                index=i;
                break;
            }
        }
        if(index==-1){
            return word;
        }
        StringBuilder sb=new StringBuilder();
        while(!ss.isEmpty()){
            sb.append(ss.pop());
        }
        sb.append(word.substring(index+1));
        return sb.toString();
        
    }
}