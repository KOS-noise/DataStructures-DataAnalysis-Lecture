import java.util.*;

public class DijkstraRun {

    // 간선 정보를 담을 클래스
    static class Edge {
        int to;
        int weight;

        public Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static void main(String[] args) {
        int N = 5; // 정점 개수 (0 ~ 4)
        
        // 1. 인접 리스트 생성
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            graph.add(new ArrayList<>());
        }

        // 2. 문제 9.36 그래프 데이터 입력
        // graph.get(출발점).add(new Edge(도착점, 가중치));
        
        // 정점 0에서 출발
        graph.get(0).add(new Edge(1, 10));
        graph.get(0).add(new Edge(3, 5));
        
        // 정점 1에서 출발
        graph.get(1).add(new Edge(2, 1));
        graph.get(1).add(new Edge(3, 2));
        
        // 정점 2에서 출발
        graph.get(2).add(new Edge(4, 4));
        
        // 정점 3에서 출발
        graph.get(3).add(new Edge(1, 3));
        graph.get(3).add(new Edge(2, 9));
        graph.get(3).add(new Edge(4, 2));
        
        // 정점 4에서 출발
        graph.get(4).add(new Edge(0, 7));
        graph.get(4).add(new Edge(2, 6));

        // 3. Dijkstra 알고리즘 수행
        int[] dist = new int[N];      // 최단 거리 배열
        int[] prev = new int[N];      // 경로 역추적 배열
        boolean[] visited = new boolean[N]; // 방문 여부

        // 초기화: 거리는 무한대, 이전 정점은 -1(없음)
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[0] = 0; // 시작점(0)의 거리는 0

        for (int i = 0; i < N; i++) {
            int minNode = -1;
            int minDist = Integer.MAX_VALUE;

            // 아직 방문하지 않은 노드 중, 거리가 가장 짧은 노드 선택
            for (int j = 0; j < N; j++) {
                if (!visited[j] && dist[j] < minDist) {
                    minDist = dist[j];
                    minNode = j;
                }
            }

            if (minNode == -1) break; // 더 이상 갈 곳이 없으면 종료
            visited[minNode] = true;

            // 선택된 노드를 거쳐가는 경로가 더 짧으면 갱신 (Relaxation)
            for (Edge edge : graph.get(minNode)) {
                if (dist[minNode] != Integer.MAX_VALUE && 
                    dist[minNode] + edge.weight < dist[edge.to]) {
                    dist[edge.to] = dist[minNode] + edge.weight;
                    prev[edge.to] = minNode; // 이전 방문 노드 기록
                }
            }
        }

        // 4. 결과 출력
        System.out.println("정점 0으로부터의 최단거리 결과:");
        for (int i = 0; i < N; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.println("[0 -> " + i + "] 경로 없음");
            } else {
                System.out.println("[0 -> " + i + "] 최단 거리 = " + dist[i]);
            }
        }

        System.out.println("\n정점 0으로부터의 최단 경로 역추적:");
        for (int i = 1; i < N; i++) { // 0번은 출발점이므로 제외하고 1번부터 출력
            if (dist[i] != Integer.MAX_VALUE) {
                System.out.print("도착점 " + i);
                
                // 역추적: 현재 노드에서 시작점으로 거슬러 올라감
                int current = i;
                while (current != 0) {
                    int previousNode = prev[current];
                    System.out.print(" <- " + previousNode);
                    current = previousNode;
                }
                System.out.println();
            }
        }
    }
}