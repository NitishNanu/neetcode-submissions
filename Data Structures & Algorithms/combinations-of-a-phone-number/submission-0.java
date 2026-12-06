class Solution {
    List<String> ans;
    public List<String> letterCombinations(String digits) {
        ans = new ArrayList<>();
        if(digits.length() == 0) return ans;

        String[] l = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        solve(new StringBuilder(),0,l,digits);
        return ans;
    }

    public void solve(StringBuilder sb, int i, String[] letters, String digits){
        if(i == digits.length()){
            ans.add(sb.toString());
            return;
        }

        String word = letters[digits.charAt(i)-'0'];

        for(char ch : word.toCharArray()){
            sb.append(ch);
            solve(sb,i+1,letters,digits);
            sb.deleteCharAt(sb.length()-1);
        }
    }
}
