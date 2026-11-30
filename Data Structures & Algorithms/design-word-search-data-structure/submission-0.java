class TrieNode{
    TrieNode[] children = new TrieNode[26];
    boolean isEnd = false;
}

class WordDictionary {
    private TrieNode root;
    public WordDictionary() {
        this.root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for(char ch : word.toCharArray()){
            int i = ch - 'a';
            if(curr.children[i] == null){
                curr.children[i] = new TrieNode();
            }
            curr = curr.children[i];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word,0,root);
    }

    public boolean dfs(String word, int idx, TrieNode curr){
        if(idx == word.length()) return curr.isEnd;

        char ch = word.charAt(idx);
        if(ch == '.'){
            for(int i=0;i<26;i++){
                if(curr.children[i] != null){
                    if(dfs(word,idx+1,curr.children[i])){
                        return true;
                    }
                }
            }
            return false;
        }

        int i = ch-'a';
        if(curr.children[i] == null) return false;

        return dfs(word, idx+1, curr.children[i]);
    }
}
