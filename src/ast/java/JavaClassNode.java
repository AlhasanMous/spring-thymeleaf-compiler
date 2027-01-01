package ast.java;

import ast.JavaNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JavaClassNode extends JavaNode {
    private final String className;
    private final List<String> modifiers;
    private final String superClass;
    private final List<String> interfaces;

    public JavaClassNode(String className, List<String> modifiers, String superClass, List<String> interfaces, int lineNumber) {
        super("JavaClass", lineNumber);
        this.className = className;
        this.modifiers = modifiers != null ? new ArrayList<>(modifiers) : new ArrayList<>();
        this.superClass = superClass;
        this.interfaces = interfaces != null ? new ArrayList<>(interfaces) : new ArrayList<>();
    }

    public String getClassName() {
        return className;
    }

    public List<String> getModifiers() {
        return Collections.unmodifiableList(modifiers);
    }

    public String getSuperClass() {
        return superClass;
    }

    public List<String> getInterfaces() {
        return Collections.unmodifiableList(interfaces);
    }

    @Override
    public String getDetails() {
        return String.join(" ", modifiers) + (modifiers.isEmpty() ? "" : " ") + className + (superClass == null ? "" : " extends " + superClass) + (interfaces.isEmpty() ? "" : " implements " + String.join(", ", interfaces));
    }

    @Override
    public String getNodeType() {
        return "JavaClass";
    }
}
