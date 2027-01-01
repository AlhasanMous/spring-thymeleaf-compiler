
package ast.java;

import ast.ASTNode;
import ast.JavaNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaMethodCallNode extends JavaNode {
    private final String receiver;
    private final String methodName;
    private final List<ASTNode> arguments;

    public JavaMethodCallNode(String receiver, String methodName, List<ASTNode> arguments, int lineNumber) {
        super("JavaMethodCall", lineNumber);
        this.receiver = receiver;
        this.methodName = methodName;
        this.arguments = arguments != null ? new ArrayList<>(arguments) : new ArrayList<>();
        for (ASTNode arg : this.arguments) {
            addChild(arg);
        }
    }

    public String getReceiver() {
        return receiver;
    }

    public String getMethodName() {
        return methodName;
    }

    public List<ASTNode> getArguments() {
        return Collections.unmodifiableList(arguments);
    }

    @Override
    public String getDetails() {
        return (receiver == null ? "" : receiver + ".") + methodName + "(args=" + arguments.size() + ")";
    }

    @Override
    public String getNodeType() {
        return "JavaMethodCall";
    }
}
