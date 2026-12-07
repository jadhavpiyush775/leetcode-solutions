class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int n=0;
        for(int i=0;i<items.size();i++){
            
            if(ruleKey.equals("type") && items.get(i).get(0).equals(ruleValue)) n++;
            if(ruleKey.equals("color")&& items.get(i).get(1).equals(ruleValue)) n++;
            if(ruleKey.equals("name") && items.get(i).get(2).equals(ruleValue)) n++;
        }
        return n;
    }
}