class Solution {
    public int maxVowels(String s, int k) {
        int N = s.length(), res=0, c=0;
        Set<Character> vowels = new HashSet<>(Arrays.asList('a','e','i','o','u'));
        for(int i=0;i<k;i++){
            if(vowels.contains(s.charAt(i))){
                c++;
            }
        }


        res = c;
        for(int i=k;i<N;i++){
            if(vowels.contains(s.charAt(i))){
                c++;
            }

            if(vowels.contains(s.charAt(i-k))){
                c--;
            }
            res = Math.max(res, c);
        }

        return res;

    }
}