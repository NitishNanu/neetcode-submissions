public class Trie{
    Trie[] children;
    boolean isEnd;

    public Trie(){
        this.children = new Trie[26];
        this.isEnd = false;
    }
}

class PrefixTree {
    private Trie root;
    public PrefixTree() {
        root = new Trie();
    }

    public void insert(String word) {
        Trie curr = root;
        for(char ch : word.toCharArray()){
            int i = ch - 'a';
            if(curr.children[i] == null){
                curr.children[i] = new Trie();
            }
            curr = curr.children[i];
        }
        curr.isEnd = true;
    }

    public boolean search(String word) {
        Trie curr = root;
        for(char ch : word.toCharArray()){
            int i = ch - 'a';
            if(curr.children[i] == null) return false;
            curr = curr.children[i];
        }
        return curr.isEnd;
    }

    public boolean startsWith(String prefix) {
        Trie curr = root;

        for(char ch : prefix.toCharArray()){
            int i = ch-'a';
            if(curr.children[i] == null) return false;
            curr = curr.children[i];
        }
        return true;
    }
}
