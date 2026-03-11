package gp;

import java.util.*;

public class GeneticProgrammingDummy {

    public static void main(String[] args) {
    //    GPNode parent = new GPNode("*",1,2);
    //    GPNode child1 = new GPNode("1",2,parent,1);
    //    //GPNode child2 = new GPNode("2",3,parent,1);
    //    GPNode child4 = new GPNode("+", 3, 2);
    //    GPNode child5 = new GPNode("1", 3, 1);
    //    GPNode chil6 = new GPNode("x", 3, 1);
    //    parent.addChild(child1);
    //    parent.addChild(child4);
    //    child4.addChild(child5);
    //    child4.addChild(chil6);

    //    for (GPNode node :parent.getChildren())
    //    {
    //        System.out.println(node.getValue());
    //    }

    //    System.out.println(parent.getExpression());

    String[] functionSet = {"+","-","*","/"};
    String[] terminalset = {"1","2","3","4","5","6","7","8","9"};

    GPNode root = GenTree.grow(functionSet, terminalset, 5);
    // System.out.println(root.getValue());
    // System.out.println(root.getDepth());
    // System.out.println(root.getParent());
    // System.out.println(root.getArity());

    System.out.println(root.getChildren().get(0).getValue());
    System.out.println(root.getChildren().get(1).getValue());
    System.out.print(root.getExpression());
    

    // GPNode root = GenTree.Grow(functionSet, terminalset, 5);
    // System.out.print(root.getValue());

    }
}

class GPNode{

    private int depth;

    private int arity;

    private String value;


    private List<GPNode> children = new ArrayList<>();

    private GPNode parent = null;

    public  GPNode(String value, int arity)
    {
        this.value = value.toUpperCase();
        this.depth = 0;
        this.arity = arity;
    }

    public  GPNode(String value, int depth, int arity, GPNode parent)
    {
        this.value = value;
        this.depth = depth;
        this.parent = parent;
    }

       String getExpression(){

        if(this.value.equals("*")){
            return "("+this.children.get(0).getExpression()+" * " + this.children.get(1).getExpression()+")";
        }
        else if(this.value.equals("/")){
            return "("+this.children.get(0).getExpression()+" / " + this.children.get(1).getExpression()+")";
        }
        else if(this.value.equals("-")){
            return "("+this.children.get(0).getExpression()+" - " + this.children.get(1).getExpression()+")";
        }
        else if(this.value.equals("+")){
            return "("+this.children.get(0).getExpression()+" + " + this.children.get(1).getExpression()+")";
        }
        else if(this.value.matches("[1-9A-Z]")){
            return this.getValue();
        }

        return "f";
        
    }

    int getDepth(){
        return this.depth;
    }

    String getValue(){
        return this.value;
    }

    int getArity(){
        return this.arity;
    }

    void addChild(GPNode child){
        this.children.add(child);
    }

    void removeChild(GPNode child){
        this.children.remove(child);
    }

    GPNode getParent(){
        return this.parent;
    }

    void replaceChild(GPNode out, GPNode in)
    {
        int indexOfOut = this.children.indexOf(out);
        this.children.remove(indexOfOut);
        this.children.add(indexOfOut,in);
    }

    int childCount() {
        return   this.children.size();
    }

    List<GPNode> getChildren() {
        return this.children;
    }
}


class GenTree{

    public static GPNode grow(String[] functionSet, String[] terminalSet, int maxDepth){

        GPNode root = genRoot(functionSet);
        genSub(root, functionSet, terminalSet);
        return root;
    }


    private static GPNode genRoot(String[] functionSet) {
        return new GPNode(functionSet[(int)(Math.round(Math.random()*(functionSet.length-1)))],2);
    }

    private static void genSub(GPNode root,String[] functionSet, String[] terminalSet){
        for(int i = 1; i <= root.getArity(); i++)
        {
            int f_or_t = (int)Math.round(Math.random()*(1));
            
            if (f_or_t == 0){
                root.addChild(new GPNode(functionSet[(int)(Math.round(Math.random()*(functionSet.length-1)))],1,2,root));
            }
            else if (f_or_t == 1){
                root.addChild(new GPNode(terminalSet[(int)(Math.round(Math.random()*(terminalSet.length-1)))],1,0,root));
            }
        }
    }

}