import java.util.*;

public class main {
    public static void main(String[] args) {
        // 사용자 이미지의 그래프 (정점 0~6)에 맞게 weight 배열 수정
        int[][] weight = {
            //  0   1   2   3   4   5   6
            { 0, 15, 7, 9, 4, 0, 0}, // 0
            { 15, 0, 10, 3, 0, 0, 6}, // 1
            { 7, 10, 0, 0, 0, 0, 0}, // 2
            { 9, 3, 0, 0, 8, 1, 7}, // 3
            { 4, 0, 0, 8, 0, 13, 0}, // 4
            { 0, 0, 0, 1, 13, 0, 5}, // 5
            { 0, 6, 0, 7, 0, 5, 0} // 6
        };
        int N = weight.length; // 정점의 수
        int M_adjList_count = 0; // adjList에 저장되는 총 간선 정보의 수 (방향 고려)
        
        List<Edge>[] adjList = new List[N];
        for (int i = 0; i < N; i++) {
            adjList[i] = new LinkedList<>();
            for (int j = 0; j < N; j++) {
                if (weight[i][j] != 0) {
                    // 무방향 그래프의 인접 리스트 생성: (i, j)와 (j, i)를 모두 저장
                    Edge e = new Edge(i, j, weight[i][j]);
                    adjList[i].add(e);
                    M_adjList_count++;
                }
            }
        }
        
        // KruskalMST 객체 생성 및 호출로 변경
        // KruskalMST 생성자에 넘기는 M은 총 간선 객체의 수 (2*실제 간선 수) 또는 실제 간선 수 중 하나로 정의해야 합니다.
        // KruskalMST 내부에서 중복을 제거하여 사용하므로, 여기서는 인접 리스트에 저장된 총 간선 객체의 수를 넘깁니다.
        KruskalMST k = new KruskalMST(adjList, M_adjList_count);
        Edge[] tree = new Edge[N-1];

        System.out.println("Kruskal 알고리즘");
        System.out.print("최소 신장 트리 간선: ");
        tree = k.mst();

        // 결과 출력 및 간선 정렬 로직 (출력 순서를 위해)
        int sum = 0;
        List<Edge> mstEdges = new ArrayList<>(Arrays.asList(tree));
        
        // 간선 (u, v)를 u < v가 되도록 정규화
        for (Edge e : mstEdges) {
            if (e.vertex > e.adjvertex) {
                int temp = e.vertex;
                e.vertex = e.adjvertex;
                e.adjvertex = temp;
            }
        }

        // 간선 정렬: 1. 첫 번째 정점 번호 작은 순, 2. 두 번째 정점 번호 작은 순
        Collections.sort(mstEdges, new Comparator<Edge>() {
            public int compare(Edge e1, Edge e2) {
                if (e1.vertex != e2.vertex) {
                    return Integer.compare(e1.vertex, e2.vertex);
                }
                return Integer.compare(e1.adjvertex, e2.adjvertex);
            }
        });
        
        for (Edge e : mstEdges) {
            System.out.print("(" + e.vertex + "," + e.adjvertex + ") ");
            sum += e.weight;
        }

        System.out.printf("\n\n"); 
        System.out.println("최소 신장 트리의 간선 가중치 합 = " + sum); 
    }
}