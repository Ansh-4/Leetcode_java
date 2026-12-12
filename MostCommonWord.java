class Solution{
  public String mostCommonWord(String paragraph, String[] banned){
    paragraph = paragraph.toLowerCase();
    HashSet<String> bannedSet = new HashSet<>();
    for(String words : banned){
      bannedSet.add(words);
    }
    String[] word = paragraph.split["[^a-z]+"];
    HashMap<String,Integer> map = new HashMap<>();
    for(String words : words){
      if(word.isEmpty() || bannedSet.contains(word)){
        continue;
      }
      map.put(word, map.getorDefault(word,0)+1);
    }
    int maxCount = 0;
    String result = "";
    for(String word : map.keySet()){
      if(map.get(word)>maxCount){
        maxCount = map.get(word);
        result = word;
      }
    }
    result result;
  
  }
}
