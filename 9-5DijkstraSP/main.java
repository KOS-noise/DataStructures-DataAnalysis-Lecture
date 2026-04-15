import java.util.*;

public class main {
	public static void main(String[] args) {
		// 문제 9.36 그래프 데이터
		int[][] weight = {
			{ 0, 10, 0, 5, 0 },  
			{ 0, 0, 1, 2, 0 },   
			{ 0, 0, 0, 0, 4 },   
			{ 0, 3, 9, 0, 2 },   
			{ 7, 0, 6, 0, 0 }    
		};

		int N = weight.length;
		// 배열 생성 시 unchecked warning이 뜰 수 있으나 실행은 됩니다.
		List<Edge>[] adjList = new List[N];

		for (int i = 0; i < N; i++) {
			adjList[i] = new LinkedList<>();
			for (int j = 0; j < N; j++) {
				if (weight[i][j] != 0) {
					// 이제 같은 파일 안에 있으므로 빨간 줄이 사라집니다.
					Edge e = new Edge(i, j, weight[i][j]);
					adjList[i].add(e);
				}
			}
		}

		// 같은 파일 안에 있으므로 인식 가능
		DijkstraSP d = new DijkstraSP(adjList);

		System.out.println("=== 정점 0으로부터의 최단 거리 ===");
		int[] distance = d.shortestPath(0); 

		for (int i = 0; i < distance.length; i++) {
			if (distance[i] == Integer.MAX_VALUE)
				System.out.println("정점 0 -> " + i + " : 경로 없음");
			else
				System.out.println("정점 0 -> " + i + " : " + distance[i]);
		}
		
		System.out.println("\n=== 최단 경로 역추적 (도착점 2) ===");
		printPath(d, 2);
	}

	public static void printPath(DijkstraSP d, int target) {
		Stack<Integer> stack = new Stack<>();
		int current = target;
		
		// 경로가 없는 경우 체크
		if (d.previous[current] == -1 && current != 0) {
			System.out.println("경로 없음");
			return;
		}

		while (current != 0) {
			stack.push(current);
			current = d.previous[current];
			// 시작점으로 돌아갈 수 없는 경우 방지 (무한 루프 방지)
			if (current == -1) break; 
		}
		stack.push(0);

		while (!stack.isEmpty()) {
			System.out.print(stack.pop());
			if (!stack.isEmpty()) System.out.print(" -> ");
		}
		System.out.println();
	}
}