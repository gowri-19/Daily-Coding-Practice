class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int c=0;
        if(ruleKey.equals("type")){
            int index=0;
            for(int i=0;i<items.size();i++){
                if(items.get(i).get(index).equals(ruleValue)){
                    c++;
                    }
            }
        }
        else if(ruleKey.equals("color")){
            int index=1;
            for(int i=0;i<items.size();i++){
                if(items.get(i).get(index).equals(ruleValue)){
                    c++;
                    }
            }
        }
        else if(ruleKey.equals("name")){
            int index=2;
            for(int i=0;i<items.size();i++){
                if(items.get(i).get(index).equals(ruleValue)){
                    c++;
                    }
            }
        }
        return c;
    }
}