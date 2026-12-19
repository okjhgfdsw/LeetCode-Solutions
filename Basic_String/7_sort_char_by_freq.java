class Solution {
    public String frequencySort(String s) {
        StringBuilder sb=new StringBuilder();
        HashMap<Character,Integer> map=new HashMap<>();
        ArrayList<Character>[] arr=new ArrayList[s.length()+1];
        
        //HashMap Setup
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(map.containsKey(c)){
                map.put(c,map.get(c)+1);
            }else{
                map.put(c,1);
            }
        }

        //ArrayList ka setup
        for(char c:map.keySet()){
            int freq=map.get(c);
            if(arr[freq]==null){
                arr[freq]=new ArrayList<>(); //here we create arraylist
            }
            arr[freq].add(c);
        }

        //for loop ulta guma do
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]!=null){
                for(Character c:arr[i]){ //framawork of arraylist only store object
                    for(int j=0;j<i;j++){
                        sb.append(c);
                    }
                }
            }
        }return sb.toString();

    }
}
