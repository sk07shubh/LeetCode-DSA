class Solution {
    public int slidingPuzzle(int[][] board) {
        StringBuilder sb = new StringBuilder();

        for(int i=0; i < 2; i++){
            for(int j = 0; j < 3; j++){
                sb.append(board[i][j]);
            }
        }
        String start = sb.toString();
        String target = "123450";

        int[][] adj = {
            {1,3},
            {0,2,4},
            {1,5},
            {0,4},
            {1,3,5},
            {2,4}
        };

        Queue<String> q = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        q.offer(start);
        visited.add(start);
        int steps = 0;

        while(!q.isEmpty()){
            int size = q.size();

            for(int i = 0; i < size; i++){
                String curr = q.poll();
                if(curr.equals(target)){
                    return steps;
                }
                int zero = curr.indexOf('0');
                char[] arr = curr.toCharArray();

                for(int nei : adj[zero]){
                    char temp = arr[zero];
                    arr[zero] = arr[nei];
                    arr[nei] = temp;
                    String next = new String(arr);
                    if(!visited.contains(next)){
                        visited.add(next);
                        q.offer(next);
                    }
                    temp = arr[zero];
                    arr[zero] = arr[nei];
                    arr[nei] = temp;
                }
            }
            steps++;
        }
        return -1;
    }
}