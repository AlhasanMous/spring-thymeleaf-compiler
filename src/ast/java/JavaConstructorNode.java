package ast.java;

import ast.JavaNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaConstructorNode extends JavaNode {
    private final String constructorName;
    private final List<String> modifiers;

    public JavaConstructorNode(String constructorName, List<String> modifiers, int lineNumber) {
        super("JavaConstructor", lineNumber);
        this.constructorName = constructorName;
        this.modifiers = modifiers != null ? new ArrayList<>(modifiers) : new ArrayList<>();
    }

    public String getConstructorName() {
        return constructorName;
    }

    public List<String> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    @Override
    public String getDetails() {
        return constructorName;
    }

    @Override
    public String getNodeType() {
        return "JavaConstructor";
    }
}
