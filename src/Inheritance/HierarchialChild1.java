package Inheritance;

public class HierarchialChild1 extends HierarchialParent {
	
	int y=12;
	int z=10;
	public int subtraction() {
    
    int x;
    x=y-z;
    return x;
		
	}

	public static void main(String[] args) {
		
		HierarchialChild1 obje=new HierarchialChild1();
		
		System.out.println(obje.addition1(67, 23));//accessing Hierarchialparent
		
      // IT IS NOT POSSIBLE TO ACCESS THE CHILD2 CLASSES HERE CAUSE CHILD1 ACCESS ONLY THE PARENT
	}

}
