import java.util.Scanner;

class BinaryTree {
    public BinaryTree(){

    }
    private static  class Node{
        int value;
        Node left;
        Node right;

        public Node(int value){
            this.value=value;
        }
    }

    private Node root;

    // insert
    public void populate(Scanner scanner){
        System.out.println("Enter the root Node Value: ");
        int value=scanner.nextInt();
        root=new Node(value);
        populate(scanner,root);


    }
    private void populate(Scanner scanner,Node node){
        System.out.println("Do you want to enter the left of "+ node.value);
        boolean left=scanner.nextBoolean();
        if(left){
            scanner.nextLine();
            System.out.println("Enter the value of the left of "+node.value);
            int value=scanner.nextInt();
            node.left=new Node(value);
            populate(scanner,node.left);
        }

        System.out.println("do you want enter the Right of "+node.value);
        boolean right=scanner.nextBoolean();
        if(right){
            scanner.nextLine();
            System.out.println("Enter the value of right "+node.value);
            int value=scanner.nextInt();
            node.right=new Node(value);
            populate(scanner,node.right);
        }
    }

    public void display(){
        display(root," ");
    }

    private void display(Node node, String space) {
        if(node==null){
            return;
        }
        System.out.println(space+node.value);
        display(node.left,space+"\t");
        display(node.right,space+"\t");
    }

    public void prettyDisplay(){
       prettyDisplay(root,0);
    }
    private void prettyDisplay(Node node,int level){
        if (node==null){
            return;
        }
        prettyDisplay(node.right,level+1);
        if(level!=0){
            for (int i = 0; i < level-1; i++) {
                System.out.print("|\t\t");
            }
            System.out.println("|------> "+node.value);
        }else {
            System.out.println(node.value);
        }
        prettyDisplay(node.left,level+1);
    }
}
