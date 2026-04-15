import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
public class AVL<Key extends Comparable<Key>, Value> {
	private Node root;
	public class Node {
		private Key id;       	
		private Value name;   	
		private int height;   	
		private Node left, right;  
		public Node(Key newID, Value newName, int newHt) { // 생성자
			id = newID;
			name = newName;
			height = newHt;
			left = right = null;
		}
	}

	private int height(Node n) { // 높이 계산 
		if (n == null) return 0;
		return n.height;
	}

	public void put(Key k, Value v) {root = put(root, k, v);}  // 삽입 연산
	private Node put(Node n, Key k, Value v) {
		if (n == null) 	return new Node(k, v, 1);
		int t = k.compareTo(n.id);
		if (t < 0) 		n.left  = put(n.left,  k, v);
		else if (t > 0) n.right = put(n.right, k, v);
		else {
			n.name = v;  // k가 이미 트리에 있으므로 Value v만 갱신
			return n;
		}
		n.height = tallerHeight(height(n.left), height(n.right)) + 1;
		return balance(n); // 노드 n의 균형 점검 및 불균형을 바로 잡음
	}
    
	private Node balance(Node n) { // 불균형 처리
		if (bf(n) > 1) {  //노드 n의 왼쪽 서브트리가 높아서 불균형 발생
			if (bf(n.left) < 0) { // 노드 n의 왼쪽자식노드의 오른쪽서브트리가 높은 경우
				n.left = rotateLeft(n.left);    // LR-회전
			}
			n = rotateRight(n);  // LL-회전
		}
		else if (bf(n) < -1) {  //노드 n의 오른쪽 서브트리가 높아서 불균형 발생
			if (bf(n.right) > 0) {  // 노드 n의 오른쪽자식노드의 왼쪽 서브트리가 높은 경우
				n.right = rotateRight(n.right); // RL-회전
			}
			n = rotateLeft(n);  // RR-회전
		}
		return n;
	}

	private int bf(Node n) {  // bf 계산
		return height(n.left) - height(n.right);  // bf = 왼쪽 서브트리 높이 - 오른쪽 서브트리 높이 	
	}

	private Node rotateRight(Node n) {  //LL회전 (우로회전)
		Node x = n.left;
		n.left = x.right;
		x.right = n;
		n.height = tallerHeight(height(n.left), height(n.right)) + 1; // 높이 갱신
		x.height = tallerHeight(height(x.left), height(x.right)) + 1; // 높이 갱신
		return x;  // 회전 후 x가 n의 이전 자리로 이동되었으므로 
	}

	private Node rotateLeft(Node n) {   //RR 회전 (좌로 회전)
		Node x = n.right;
		n.right = x.left;
		x.left = n;
		n.height = tallerHeight(height(n.left), height(n.right)) + 1; // 높이 갱신
		x.height = tallerHeight(height(x.left), height(x.right)) + 1; // 높이 갱신
		return x;  // 회전 후 x가 n의 이전 자리로 이동되었으므로 
	}

	private int tallerHeight(int x, int y){  // 높이 비교
		if (x>y) return x;
		else return y;
	}

	public void delete(Key k) {	root = delete(root, k);}  // 삭제 연산
	private Node delete(Node n, Key k) {
		int t = k.compareTo(n.id);
		if (t < 0) 		n.left  = delete(n.left, k);
		else if (t > 0) n.right = delete(n.right, k);
		else {
			if (n.left == null)  	  return n.right;
			else if (n.right == null) return n.left;
			else {
				Node y = n;
				n = min(y.right);
				n.right = deleteMin(y.right);
				n.left = y.left;
			}
		}
		n.height = tallerHeight(height(n.left), height(n.right)) + 1;
		return balance(n);
	}

	public void deleteMin() {root = deleteMin(root);}  // 최솟값 삭제
	private Node deleteMin(Node n) {
		if (n.left == null) return n.right;
		n.left = deleteMin(n.left);
		n.height = tallerHeight(height(n.left), height(n.right)) + 1;
		return balance(n);
	}

	public Key min() {return min(root).id;}  // 최솟값 찾기
	private Node min(Node n) {
		if (n.left == null) return n;
		return min(n.left);
	}

	public void print(Node root)  {  // 트리 출력
		System.out.printf("\ninorder:\n");
		inorder(root);
		System.out.printf("\npreorder:\n");
		preorder(root);
		System.out.printf("\nlevel order:\n");
		levelorder(root);
	}
	public void inorder(Node n){       // 중위 순회
		if (n != null) {
			inorder(n.left);   // n의 왼쪽 서브 트리를 순회하기 위해
			System.out.print(n.id+" ");  // 노드 n 방문
			inorder(n.right);  // n의 오른쪽 서브 트리를 순회하기 위해
		}
	}
	public void levelorder(Node root) { // 레벨 순회
		Queue<Node> q = new LinkedList<Node>(); // 큐 자료구조 이용
		Node t;
		q.add(root);  // 루트 노드 큐에 삽입
		while (!q.isEmpty()) { 
			t = q.remove();   //큐에서 가장 앞에 있는 노드 제거
			System.out.print(t.id+" "); // 제거된 노드 출력(방문)
			if (t.left != null)      // 제거된 왼쪽 자식이 null이 아니면
				q.add(t.left);       // 큐에 왼쪽 자식 삽입
			if (t.right != null)     // 제거된 오른쪽 자식이 null이 아니면
				q.add(t.right);      // 큐에  오른쪽 자식 삽입
		} 
	}
	public void preorder(Node n) {     // 전위 순회
		if (n != null) {
			System.out.print(n.id+" ");  // 노드 n 방문
			preorder(n.left);  // n의 왼쪽    서브 트리를 순회하기 위해
			preorder(n.right); // n의 오른쪽 서브 트리를 순회하기 위해
		}
	}	


    // --- 이 코드 블록 전체를 AVL 클래스 안에 추가하거나 기존 printTree 메소드를 대체하세요 ---

    /**
     * 트리의 전체 구조를 가지(/, \)와 함께 시각적으로 출력합니다.
     */
    public void printTreeWithBranches() {
        if (root == null) {
            System.out.println("(Empty Tree)");
            return;
        }
        System.out.println("--- Tree Structure ---");
        // 트리의 최대 깊이를 계산
        int maxLevel = maxLevel(root);
        // 각 노드를 화면에 출력하기 위해 2차원 리스트를 채움
        List<List<String>> lines = new ArrayList<>();
        List<Node> levelNodes = new ArrayList<>();
        levelNodes.add(root);
        
        // 너비와 간격 계산
        int floor = maxLevel - 1;
        int endgeLines = (int) Math.pow(2, (Math.max(floor - 1, 0)));
        int firstSpaces = (int) Math.pow(2, floor) - 1;
        int betweenSpaces = (int) Math.pow(2, floor + 1) - 1;

        // 각 레벨별로 노드와 가지를 lines 리스트에 추가
        for (int level = 0; level < maxLevel; level++) {
            List<String> line = new ArrayList<>();
            for (Node node : levelNodes) {
                if (node == null) {
                    line.add(null);
                } else {
                    line.add(String.valueOf(node.id));
                }
            }
            printNodeInternal(lines, line, firstSpaces, betweenSpaces);

            // 가지 그리기
            if (level < maxLevel - 1) {
                List<String> branchLine = new ArrayList<>();
                for (Node node : levelNodes) {
                    if (node == null) {
                        branchLine.add(null);
                    } else {
                        branchLine.add(node.left != null ? "/" : null);
                        branchLine.add(node.right != null ? "\\" : null);
                    }
                }
                printNodeInternal(lines, branchLine, firstSpaces - 1, betweenSpaces - 2);
            }
            
            // 다음 레벨의 노드들을 준비
            List<Node> newLevelNodes = new ArrayList<>();
            for (Node node : levelNodes) {
                if (node == null) {
                    newLevelNodes.add(null); newLevelNodes.add(null);
                } else {
                    newLevelNodes.add(node.left);
                    newLevelNodes.add(node.right);
                }
            }
            levelNodes = newLevelNodes;

            firstSpaces = firstSpaces / 2;
            betweenSpaces = betweenSpaces / 2;
        }

        // 채워진 lines 리스트를 화면에 출력
        for (List<String> line : lines) {
            for (String val : line) {
                System.out.print(val == null ? " " : val);
            }
            System.out.println();
        }
        System.out.println("----------------------");
    }

    private void printNodeInternal(List<List<String>> lines, List<String> line, int firstSpaces, int betweenSpaces) {
        int i = 0;
        StringBuilder sb = new StringBuilder();
        while (i < firstSpaces) {
            sb.append(" "); i++;
        }
        
        boolean firstNode = true;
        for (String val : line) {
            if (!firstNode) {
                i = 0;
                while (i < betweenSpaces) {
                    sb.append(" "); i++;
                }
            }
            if (val == null) {
                sb.append(" ");
            } else {
                sb.append(val);
            }
            firstNode = false;
        }
        lines.add(List.of(sb.toString()));
    }

    private int maxLevel(Node node) {
        if (node == null) return 0;
        return Math.max(maxLevel(node.left), maxLevel(node.right)) + 1;
    }
    // --- 여기까지 추가 ---
	

	public static void main(String[] args) {
        AVL<Integer, String> st = new AVL<>();

        System.out.println(">> 6 삽입");
        st.put(6, "A");
        st.printTreeWithBranches(); // 출력 코드 추가

        System.out.println(">> 5 삽입");
        st.put(5, "B");
        st.printTreeWithBranches(); // 출력 코드 추가

        System.out.println(">> 4 삽입");
        st.put(4, "C");
        st.printTreeWithBranches(); // 출력 코드 추가

        System.out.println(">> 2 삽입");
        st.put(2, "D");
        st.printTreeWithBranches(); // 출력 코드 추가

        System.out.println(">> 3 삽입");
        st.put(3, "E");
        st.printTreeWithBranches(); // 출력 코드 추가

        System.out.println("\n>> 6 삭제");
        st.delete(6);
        st.printTreeWithBranches(); // 출력 코드 추가
        
        System.out.println(">> 2 삭제");
        st.delete(2);
        st.printTreeWithBranches(); // 출력 코드 추가
    }

}
