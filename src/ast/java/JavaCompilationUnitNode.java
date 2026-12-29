package ast.java;

import ast.JavaNode;

public class JavaCompilationUnitNode extends JavaNode {
    public JavaCompilationUnitNode(String fileName, int lineNumber) {
        super(fileName, lineNumber);
    }

    @Override
    public String getNodeType() {
        return "JavaCompilationUnit";
    }
}
