package ast;

public abstract class HTMLNode extends ASTNode{
    public HTMLNode(String nodeName, int lineNumber) {
        super(nodeName, lineNumber);
    }
}
