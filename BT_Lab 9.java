class Node {
	int data;
	Node left;
	Node right;
	Node(int data){
		this.data = data;
		this.left = null;
		this.right = null;
	}
}
class bt{
	Node root;
	void setLeft(Node parent, int value){
		Node newdata = new Node(value);
		// if(root == null){
		// 	root = newdata;
		// 	return;
		// }
		if(parent.left == null){
			parent.left = newdata;
		}
		else {
			System.out.println("already occupied");
		}

	}
		void setRight(Node parent, int value){
		Node newdata = new Node(value);
		// if(root == null){
		// 	root = newdata;
		// 	return;
		// }
		if(parent.right == null){
			parent.right = newdata;
		}
		else {
			System.out.println("already occupied");
		}

	}

	void Inorder(Node root){
		if(root == null){
			return;
		}
		Inorder(root.left);
		System.out.print(root.data +" ");
		Inorder(root.right);

	}
    void Preorder(Node root){
		if(root == null){
			return;
		}
		
		System.out.print(root.data +" ");
		Inorder(root.left);
		Inorder(root.right);

	}

	   void Postorder(Node root){
		if(root == null){
			return;
		}
		
		Postorder(root.left);
		Postorder(root.right);
		System.out.print(root.data +" ");

	}
	int countNode(Node root){
		if(root == null){
			return 0;
		}
		return countNode(root.left) 
		+ countNode(root.right) + 1;

	}
	int height(Node root){
		if(root== null){
			return 0;
		}
		int leftheight = height(root.left);
		int rightheifht = height(root.right);
		return Math.max(leftheight, rightheifht)+1;
	}
	boolean search(Node root , int key){
		if(root == null){
           return false;
		}
		if(root.data == key){
			return true;
		}
		boolean leftsearch = search(root.left,key);
		boolean rightsearch = search(root.right,key);

		 return leftsearch || rightsearch;
		}
	

}
class Main {
	public static void main(String arg[]){
   		bt t = new bt();
		t.root = new Node(10);
    
		t.setLeft(t.root,5);
		t.setRight(t.root,20);
    
		t.setLeft(t.root.left,3);
		t.setRight(t.root.left,7);
    
		t.setLeft(t.root.right, 15);
        t.setRight(t.root.right, 25);


      
        System.out.println("\n Inorder:");
       t.Inorder(t.root);

     
        System.out.println("\n Preorder:");
        t.Preorder(t.root);

      
        System.out.println("\n PosOrder:");
        t.Postorder(t.root);
        
        System.out.println("\ncount node: "+t.countNode(t.root));
        
        System.out.println("\nheight: "+t.height(t.root));
       System.out.println("\nfound: "+t.search(t.root,11));
	}
}
