package ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class ASTNode {
    protected String nodeName;
    protected int lineNumber;
    protected List<ASTNode> children;

    public ASTNode(String nodeName, int lineNumber) {
        this.nodeName = nodeName;
        if (lineNumber >= 1)
            this.lineNumber = lineNumber;
        else
            this.lineNumber = -1;
        this.children = new ArrayList<>();
    }

    public void addChild(ASTNode child) {
        if (child != null)
            this.children.add(child);
    }

    public List<ASTNode> getChildren() {
        return Collections.unmodifiableList(this.children);
    }

    public abstract String getNodeType();

    public String getNodeName() {
        return nodeName;
    }

    public int getLineNumber() {
        return lineNumber;
    }
    public String getDetails() { return null; }
}
