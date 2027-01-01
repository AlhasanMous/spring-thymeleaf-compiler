package ast.java;

import ast.JavaNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaMethodNode extends JavaNode {
    private final String methodName;
    private final String returnType;
    private final List<String> modifiers;

    public JavaMethodNode(String methodName, String returnType, List<String> modifiers, int lineNumber) {
        super("JavaMethod", lineNumber);
        this.methodName = methodName;
        this.returnType = returnType;
        this.modifiers = modifiers != null ? new ArrayList<>(modifiers) : new ArrayList<>();
    }

    public String getMethodName() {
        return methodName;
    }

    public String getReturnType() {
        return returnType;
    }

    public List<String> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    @Override
    public String getDetails() {
        return returnType + " " + methodName;
    }

    @Override
    public String getNodeType() {
        return "JavaMethod";
    }
}
