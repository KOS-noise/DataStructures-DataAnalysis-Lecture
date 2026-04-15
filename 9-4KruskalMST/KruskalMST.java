import java.util.*;

public class KruskalMST {
	int N, M; // 그래프 정점, 간선의 수
	List<Edge>[] graph;
	UnionFind uf; // Union-Find 연산을 사용하기 위해	
	Edge[] tree;	
	
    // 간선 가중치를 기준으로 정렬하기 위한 Comparator
	static class Weight_Comparison implements Comparator<Edge> { 
		public int compare(Edge e, Edge f) {
			if(e.weight > f.weight)
				return 1;
			else if(e.weight < f.weight)
				return -1;		
			return 0;
		}		
	}
    
	public KruskalMST(List<Edge>[] adjList, int numOfEdges) {
		N = adjList.length;
		M = numOfEdges;
		graph = adjList;
		uf = new new UnionFind(N);	// Union-Find 연산을 사용하기 위해	
		tree = new Edge[N-1];
	}
    
	public Edge[] mst()	{  // Kruskal 알고리즘		
		Weight_Comparison BY_WEIGHT = new Weight_Comparison(); 
		// 우선순위 큐에 모든 간선을 넣고 가중치 오름차순으로 정렬
		PriorityQueue<Edge> pq = new PriorityQueue<Edge>(M, BY_WEIGHT); 
		
        // 간선은 (i, j)와 (j, i)로 중복 저장되지 않도록 주의해야 합니다. 
        // main.java에서 adjList 생성 시 중복이 발생할 수 있으므로, KruskalMST 내부에서 필터링하거나 
        // main에서 M을 정확히 (간선 수 * 2)로 넘겨줘야 합니다. 
        // 여기서는 main에서 넘어온 adjList를 사용하여, 간선 (u, v)에 대해 u < v인 경우만 pq에 추가하여 중복을 방지합니다.
		for (int i = 0; i < N; i++){ 
			for (Edge e : graph[i]){
                // 무방향 그래프의 간선 중복 저장을 방지하기 위해 정점 번호가 작은 쪽에서만 간선을 추가
                if (e.vertex < e.adjvertex) { 
				    pq.add(e);  
                }
			}
		}
        
        // M을 총 간선 수로 재설정 (정확히 N(N-1)/2 가 아니라 실제 간선 수)
        int totalEdges = pq.size(); 
        
		int count = 0;	
		while (!pq.isEmpty() && count < N-1) {
			Edge e = pq.poll();          // 최소 가중치를 가진 간선를 꺼냄
			int u = e.vertex;            
			int v = e.adjvertex; 	     
            
			if (!uf.isConnected(u, v)) { // 두 정점 u, v가 다른 집합에 속해 있으면 (사이클이 형성되지 않으면)
				uf.union(u, v);          // 두 집합을 합침
				tree[count++] = e;       // MST 간선에 추가
			}
		}			
		return tree;
	}
}
 