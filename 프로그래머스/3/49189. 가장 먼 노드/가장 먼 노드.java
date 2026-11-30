import java.util.*;

class Solution {
    public int solution(int n, int[][] vertex) {
        
        // 1. 인접리스트 표현
        List<List<Integer>>graph = new ArrayList<>();
        for(int i=0; i<=n; i++){
            graph.add(new ArrayList<>()); // 안쪽에 빈 리스트까지 선언해놓기
        }
        for(int[]v:vertex){
            // 양 방향이니까 둘다 저장
            graph.get(v[0]).add(v[1]);
            graph.get(v[1]).add(v[0]); 
        }
        
        // 2. 노드 1로부터의 거리 저장할 배열 만들기
        int[]dist = new int[n+1];
        Arrays.fill(dist,-1);
        dist[1] = 0;
        
        // 3. bfs로 각 노드까지의 거리 저장 후 가장 먼거리 노드 수 세기
        Deque<Integer>q = new ArrayDeque<>();
        q.offer(1); // 노드 1에서 시작
        
        while(!q.isEmpty()){
                int temp = q.poll(); // 현재 위치 뽑기
                for(int next : graph.get(temp)){
                    // 한번도 거리 갱신이 안됐다면 거리는 (현재 노드+1)
                    if(dist[next] == -1){
                        dist[next] = dist[temp]+1;
                        q.offer(next);
                    }
                }
        }
        
        
        // 4. 마지막 답을 내기 위한 반복문
        int max = 0;
        for(int i=1; i<=n; i++){
            max = Math.max(dist[i], max);
        }
        
        int answer = 0;
        for(int i=1; i<=n; i++){
            if(dist[i]==max)
                answer++;
        }
        return answer;
    }
}