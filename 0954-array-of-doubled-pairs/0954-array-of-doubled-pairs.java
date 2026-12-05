class Solution{
    public boolean canReorderDoubled(int[] arr){
        Map<Integer,Integer> map=new HashMap<>();

        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        List<Integer> keys=new ArrayList<>(map.keySet());
        keys.sort((a,b)->Integer.compare(Math.abs(a),Math.abs(b)));

        for(int num : keys){
            if(map.get(num) == 0)continue;

            int count=map.get(num);

            if(num == 0){
                if(count%2 != 0)return false;
                continue;
            }

            if(map.getOrDefault(2 * num,0) < count)return false;

            map.put(2 * num, map.get(2 * num) - count);
            map.put(num,0);
        }

        return true;
    }
}