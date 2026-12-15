import java.util.*;

class Solution {
    public int solution(int n, int[][] vertex) { // n : 노드의 개수, vertex : 간선 정보
        
        // 1번 노드에서 가장 멀리 떨어진 노드의 개수
        int answer = 0;
        
        // 인접리스트로 표현
        List<List<Integer>>graph = new ArrayList<>();
        for(int i=0; i<=n; i++){ // 개수 만큼 미리 할당
            graph.add(new ArrayList<>());
        }
        for(int[]v : vertex){ // [3,6] 이런 식임
            // 양방향이니까
            graph.get(v[0]).add(v[1]);
            graph.get(v[1]).add(v[0]); 
        }
        
        // 거리 저장할 배열
        int[]dist = new int[n+1];
        Arrays.fill(dist, -1);
        dist[1] = 0;
        
        // 방문할 노드 넣는 큐
        Deque<Integer>q = new ArrayDeque<>();
        q.offer(1); // 시작 노드는 1
        
        // 큐가 빌때까지 진행
        while(!q.isEmpty()){
            int temp = q.poll(); // 다음 방문할 노드
            for(int next : graph.get(temp)){
                if(dist[next]==-1){ // 여기서 이미 방문 처리 되는 셈 -> visited 배열 필요 없는 이유
                    dist[next] = dist[temp]+1;
                    q.offer(next);
                }
            }
        }
        // 최대 거리 구하기
        int max = 0;
        for(int i=1; i<=n; i++){
            if(dist[i]>max)
                max = dist[i];
        }
        
        for(int m:dist){
            if(m==max)
                answer++;
        }
        return answer;
    }
}