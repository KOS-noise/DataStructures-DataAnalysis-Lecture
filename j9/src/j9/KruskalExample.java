package j9;

import java.util.*;

class Edge implements Comparable<Edge> {
	int u, v, w;
	
	Edge(int u, int v, int w) {
		this.u = u;
		this.v = v;
		this.w = w;
	}
	public int compareTo(Edge o) {
		return this.w - o.w;
	}
}
public class KruskalExample {
	static int[] parent = new int[10];
	static int find(int x) {
		if(parent[x] == x) 
			return x;
		return parent[x] = find(parent[x]);
	}
	
	static void union(int a, int b) {
		a = find(a);
		b = find(b);
		if(a != b) parent[b] = a;
	}
	
	public static void main(String[] args) {
		
		List<Edge> edges = new ArrayList<>();
		edges.add(new Edge(3, 5, 1));
		edges.add(new Edge(1, 3, 2));
		edges.add(new Edge(2, 0, 3));
		edges.add(new Edge(6, 3, 4));
		edges.add(new Edge(5, 6, 5));
		edges.add(new Edge(2, 0, 7));
		edges.add(new Edge(2, 1, 8));
		edges.add(new Edge(0, 8, 9));
		edges.add(new Edge(1, 6, 6));
		edges.add(new Edge(8, 3, 9));
		edges.add(new Edge(4, 3, 13));
		edges.add(new Edge(7, 2, 7));
		edges.add(new Edge(7, 0, 8));
		edges.add(new Edge(8, 1, 15));
		
		Collections.sort(edges);
		
		for (int i = 0; i < 10; i++)
			parent[i] = i;
		
		int count = 0;
		int sum = 0;
		
		for(Edge e: edges) {
			if(find(e.u) != find(e.v)) {
				union(e.u, e.v);
				sum += e.w;
				count++;
				
				System.out.println("선택된 간선: (" + e.u + "," + e.v + ") 가중치" + e.w);
				
				if (count == 3)
					break;
			}
		}
		System.out.println("\nKruskal 처음 3개 간선 합 = " + sum);
	}
}