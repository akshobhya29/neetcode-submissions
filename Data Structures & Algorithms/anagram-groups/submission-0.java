
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map <String,List<String>> ana=new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
           char[] word=strs[i].toCharArray();
           Arrays.sort(word);
           String key=new String(word);
           if(ana.containsKey(key))
           {
            ana.get(key).add(strs[i]);
           }
           else
           {
            ana.put(key,new ArrayList<>());
            ana.get(key).add(strs[i]);
           }
        }
        return new ArrayList<>(ana.values());

    }
}