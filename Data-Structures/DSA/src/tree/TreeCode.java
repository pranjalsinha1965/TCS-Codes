package DSA.src.tree;
import DSA.src.tree.BinaryTree;

public class TreeCode  extends BinaryTree{

	public static void main(String[] args) {
		
		BinaryTree tree = new BinaryTree();
		tree.insert(8);
		tree.insert(7);
		tree.insert(12);
		tree.insert(15);
		tree.insert(2);
		tree.insert(5);
//		tree.inorder();
		tree.preorder();
	}
}
