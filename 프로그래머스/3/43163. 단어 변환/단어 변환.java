import java.util.*;

class Solution {
    public int solution(String begin, String target, String[] words) {
        // 최단 변환 과정 수 (변환 불가 시 0 반환)
        int answer = 0; // 
        
        Deque<String>q = new ArrayDeque<>();
        q.offer(begin); // 시작 단어
        int n = words.length;
        boolean[]visited = new boolean[n];
        
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=0; i<size; i++){
                String temp = q.poll(); // 현재 방문한 단어
                
                if(temp.equals(target))
                    return answer;
                
                for(int j=0; j<n; j++){ // 단어 개수만큼
                    int diff = 0;
                    for(int k=0; k<begin.length(); k++){
                        if(temp.charAt(k)!=words[j].charAt(k))
                            diff++;
                    }
                    if(diff==1 && !visited[j]){
                        visited[j] = true; // 방문 처리
                        q.offer(words[j]); // 방문 예정
                    }
                }
                
            }
            answer++;
        }
        return 0; 
    }
}