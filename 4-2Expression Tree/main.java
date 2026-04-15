public class main {

	public static void main(String[] args) {

		Node n_mul =  new Node("*", null, null);
		Node n_add = new Node("+" , null, null);
		Node n_sub = new Node("-", null, null);
		Node n1 = new Node("1", null, null);
		Node n2 = new Node("2", null, null);
		Node n3 = new Node("3", null, null);
		Node n4 = new Node("4", null, null);

		
		// 트리의 아래 레벨부터 관계 설정
		// '+' 노드의 자식으로 '1'과 '2' 설정

		n_add.setLeft(n1);
		n_add.setRight(n2);


		// '-' 노드의 자식으로 '4'와 '3' 설정
		n_sub.setLeft(n4);
		n_sub.setRight(n3);

		// '*' 노드의 자식으로 '+' 노드와 '-' 노드 설정
		n_mul.setLeft(n_add);
		n_mul.setRight(n_sub);
		
		
		
		// 3. 이진 트리 객체 생성 및 루트 노드 설정
		BinaryTree t = new BinaryTree();  // 이진 트리 객체 t 생성 
		t.setRoot(n_mul); 					  // t의 루트 노드를 n1으로
		
		System.out.print("트리 노드 수  = "+ t.size(t.getRoot())+"\n트리 높이      = "+ t.height(t.getRoot()));
		System.out.printf("\n전위 순회:  ");
		t.preorder(t.getRoot());
		System.out.printf("\n중위 순회:  ");
		t.inorder(t.getRoot());
		System.out.printf("\n후위 순회:  ");
		t.postorder(t.getRoot());
		System.out.printf("\n레벨 순회:  ");
		t.levelorder(t.getRoot());
		System.out.println();

		System.out.printf("결과 : "+ t.evaluate(t.getRoot()));
	}
}


