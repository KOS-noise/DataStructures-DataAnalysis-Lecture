package j9;

import java.util.*;

class Node {
	int to, weight;
	
	Node(int t, int w) {
		to = t;
		weight = w;
	}
}
public class PrimExample {
	public static void main(String[] args) {
		ArrayList<Node>[]graph = new ArrayList[9];
		for(int i = 0; i < 9; i++) graph[i] = new ArrayList<>();
		
		addEdge(graph, 3, 5, 1);
		addEdge(graph, 1, 3, 2);
		addEdge(graph, 2, 0, 3);
		addEdge(graph, 6, 3, 4);
		addEdge(graph, 5, 6, 5);
		addEdge(graph, 1, 6, 6);
		addEdge(graph, 0, 2, 7);
		addEdge(graph, 2, 7, 7);
		addEdge(graph, 2, 1, 8);
		addEdge(graph, 0, 7, 8);
		addEdge(graph, 8, 3, 9);
		addEdge(graph, 0, 8, 9);
		addEdge(graph, 3, 4, 13);
		addEdge(graph, 1, 8, 15);
		
		boolean[] visited = new boolean[9];
		PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.weight));
		
		visited[0] = true;
		pq.add(new Node(0, 0));
		
		int count = 0;
		int sum = 0;
		
		while(!pq.isEmpty()) {
			Node cur = pq.poll();
			
			if(cur.to != 0 && visited[cur.to]) continue;
			
			visited[cur.to] = true;
			
			if(cur.weight > 0) {
				sum += cur.weight;
				count++;
				System.out.println("선택된 간선 가중치 = " + cur.weight);
			}
			if(count == 3) break;
			
			for(Node next: graph[cur.to]) {
				if(!visited[next.to]) {
					pq.add(new Node(next.to, next.weight));
				}
			}
		}
		System.out.println("\nPrim 처음 3개 간선 합 = " + sum);
	}
		static void addEdge(ArrayList<Node>[] graph, int u, int v, int w) {
			graph[u].add(new Node(v, w));
			graph[v].add(new Node(u, w));
		}
	
}

