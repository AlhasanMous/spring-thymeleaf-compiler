package visitor;

import ast.ASTNode;
import ast.java.*;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import parser.JavaParser;
import parser.JavaParserBaseVisitor;

import java.util.ArrayList;
import java.util.List;

public class JavaASTVisitor extends JavaParserBaseVisitor<ASTNode> {

    private int line(ParserRuleContext ctx) {
        return ctx != null && ctx.getStart() != null
                ? ctx.getStart().getLine() : -1;
    }

    private List<String> modifiers(List<JavaParser.ModifierContext> contexts) {
        List<String> result = new ArrayList<>();
        for (JavaParser.ModifierContext ctx : contexts) {
            result.add(ctx.getText());
        }
        return result;
    }

    // Compilation Unit

    @Override
    public ASTNode visitCompilationUnit(JavaParser.CompilationUnitContext ctx) {
        JavaCompilationUnitNode root =
                new JavaCompilationUnitNode("CompilationUnit", line(ctx));

        if (ctx.packageDeclaration() != null)
            root.addChild(visit(ctx.packageDeclaration()));

        for (JavaParser.ImportDeclarationContext imp : ctx.importDeclaration())
            root.addChild(visit(imp));

        for (JavaParser.TypeDeclarationContext type : ctx.typeDeclaration())
            root.addChild(visit(type));

        return root;
    }

    @Override
    public ASTNode visitTypeDeclaration(JavaParser.TypeDeclarationContext ctx) {
        return ctx.classDeclaration() != null
                ? visit(ctx.classDeclaration()) : null;
    }

    // Package and Imports

    @Override
    public ASTNode visitPackageDeclaration(JavaParser.PackageDeclarationContext ctx) {
        return new JavaPackageNode(ctx.qualifiedName().getText(), line(ctx));
    }

    @Override
    public ASTNode visitImportDeclaration(JavaParser.ImportDeclarationContext ctx) {
        return new JavaImportNode(
                ctx.qualifiedName().getText(),
                ctx.STATIC() != null,
                ctx.MULTIPLY() != null,
                line(ctx)
        );
    }

    // Classes

    @Override
    public ASTNode visitClassDeclaration(JavaParser.ClassDeclarationContext ctx) {
        String name = ctx.IDENTIFIER().getText();

        String superClass = ctx.typeType() != null
                ? ctx.typeType().getText() : null;

        List<String> interfaces = new ArrayList<>();
        if (ctx.typeList() != null) {
            for (JavaParser.TypeTypeContext type : ctx.typeList().typeType())
                interfaces.add(type.getText());
        }

        JavaClassNode node = new JavaClassNode(
                name,
                modifiers(ctx.modifier()),
                superClass,
                interfaces,
                line(ctx)
        );

        for (JavaParser.AnnotationContext annotation : ctx.annotation())
            node.addChild(visit(annotation));

        if (ctx.classBody() != null) {
            for (JavaParser.ClassMemberContext member : ctx.classBody().classMember()) {
                ASTNode child = visit(member);
                if (child != null)
                    node.addChild(child);
            }
        }

        return node;
    }

    @Override
    public ASTNode visitClassMember(JavaParser.ClassMemberContext ctx) {
        if (ctx.fieldDeclaration() != null)
            return visit(ctx.fieldDeclaration());

        if (ctx.constructorDeclaration() != null)
            return visit(ctx.constructorDeclaration());

        if (ctx.methodDeclaration() != null)
            return visit(ctx.methodDeclaration());

        return null;
    }

    // Fields

    @Override
    public ASTNode visitFieldDeclaration(JavaParser.FieldDeclarationContext ctx) {
        String type = ctx.typeType().getText();
        List<String> mods = modifiers(ctx.modifier());// Each field is returned directly, without a wrapper block.
        // For multiple declarators, use the first field as the root
        // and attach the remaining fields as children only if needed.
        // Since one declaration may contain multiple variables,
        // represent them under a neutral expression group.

        List<JavaFieldNode> fields = new ArrayList<>();

        for (JavaParser.VariableDeclaratorContext variable :
                ctx.variableDeclarators().variableDeclarator()) {

            JavaFieldNode field = new JavaFieldNode(
                    variable.IDENTIFIER().getText(),
                    type,
                    mods,
                    line(variable)
            );

            if (variable.variableInitializer() != null) {
                ASTNode initializer = visit(variable.variableInitializer());
                if (initializer != null)
                    field.addChild(initializer);
            }

            fields.add(field);
        }

        for (JavaParser.AnnotationContext annotation : ctx.annotation()) {
            // Annotations are attached to the first field.
            if (!fields.isEmpty())
                fields.get(0).addChild(visit(annotation));
        }

        if (fields.isEmpty())
            return null;

        if (fields.size() == 1)
            return fields.get(0);

        JavaExpressionNode group =
                new JavaExpressionNode("field-declaration", line(ctx));

        for (JavaFieldNode field : fields)
            group.addChild(field);

        return group;
    }

    // Constructors and Methods

    @Override
    public ASTNode visitConstructorDeclaration(
            JavaParser.ConstructorDeclarationContext ctx) {

        JavaConstructorNode node = new JavaConstructorNode(
                ctx.IDENTIFIER().getText(),
                modifiers(ctx.modifier()),
                line(ctx)
        );

        for (JavaParser.AnnotationContext annotation : ctx.annotation())
            node.addChild(visit(annotation));

        if (ctx.parameterList() != null) {
            for (JavaParser.ParameterContext parameter :
                    ctx.parameterList().parameter()) {
                node.addChild(visit(parameter));
            }
        }

        if (ctx.methodBody() != null) {
            ASTNode body = visit(ctx.methodBody());
            if (body != null)
                node.addChild(body);
        }

        return node;
    }

    @Override
    public ASTNode visitMethodDeclaration(JavaParser.MethodDeclarationContext ctx) {
        JavaMethodNode node = new JavaMethodNode(
                ctx.IDENTIFIER().getText(),
                ctx.typeTypeOrVoid().getText(),
                modifiers(ctx.modifier()),
                line(ctx)
        );

        for (JavaParser.AnnotationContext annotation : ctx.annotation())
            node.addChild(visit(annotation));

        if (ctx.parameterList() != null) {
            for (JavaParser.ParameterContext parameter :
                    ctx.parameterList().parameter()) {
                node.addChild(visit(parameter));
            }
        }

        if (ctx.methodBody() != null) {
            ASTNode body = visit(ctx.methodBody());
            if (body != null)
                node.addChild(body);
        }

        return node;
    }

    @Override
    public ASTNode visitMethodBody(JavaParser.MethodBodyContext ctx) {
        return ctx.block() != null ? visit(ctx.block()) : null;
    }

    // Parameters

    @Override
    public ASTNode visitParameterList(JavaParser.ParameterListContext ctx) {
        // Kept for compatibility if this rule is visited elsewhere.
        JavaExpressionNode group =
                new JavaExpressionNode("parameters", line(ctx));

        for (JavaParser.ParameterContext parameter : ctx.parameter()) {
            ASTNode child = visit(parameter);
            if (child != null)
                group.addChild(child);
        }

        return group;
    }@Override
    public ASTNode visitParameter(JavaParser.ParameterContext ctx) {
        JavaParameterNode node = new JavaParameterNode(
                ctx.IDENTIFIER().getText(),
                ctx.typeType().getText()
                        + (ctx.dimensions() != null
                        ? ctx.dimensions().getText() : ""),
                line(ctx)
        );

        for (JavaParser.AnnotationContext annotation : ctx.annotation())
            node.addChild(visit(annotation));

        return node;
    }

    // Annotations

    @Override
    public ASTNode visitAnnotation(JavaParser.AnnotationContext ctx) {
        List<String> args = new ArrayList<>();

        if (ctx.annotationArguments() != null) {
            for (JavaParser.AnnotationArgumentContext arg :
                    ctx.annotationArguments().annotationArgument()) {
                args.add(arg.getText());
            }
        }

        return new JavaAnnotationNode(
                ctx.qualifiedName().getText(),
                args,
                line(ctx)
        );
    }

    // Blocks and Variables

    @Override
    public ASTNode visitBlock(JavaParser.BlockContext ctx) {
        JavaBlockNode node = new JavaBlockNode(line(ctx));

        for (JavaParser.StatementContext statement : ctx.statement()) {
            ASTNode child = visit(statement);
            if (child != null)
                node.addChild(child);
        }

        return node;
    }

    @Override
    public ASTNode visitStatement(JavaParser.StatementContext ctx) {
        if (ctx.block() != null) return visit(ctx.block());
        if (ctx.localVariableDeclaration() != null)
            return visit(ctx.localVariableDeclaration());
        if (ctx.ifStatement() != null) return visit(ctx.ifStatement());
        if (ctx.whileStatement() != null) return visit(ctx.whileStatement());
        if (ctx.doWhileStatement() != null) return visit(ctx.doWhileStatement());
        if (ctx.forStatement() != null) return visit(ctx.forStatement());
        if (ctx.returnStatement() != null) return visit(ctx.returnStatement());
        if (ctx.expressionStatement() != null)
            return visit(ctx.expressionStatement());

        if (ctx.getText().equals("break;"))
            return new JavaExpressionNode("break", line(ctx));

        if (ctx.getText().equals("continue;"))
            return new JavaExpressionNode("continue", line(ctx));

        return null;
    }

    @Override
    public ASTNode visitLocalVariableDeclaration(
            JavaParser.LocalVariableDeclarationContext ctx) {

        return createVariables(
                ctx.typeType().getText(),
                ctx.variableDeclarators().variableDeclarator(),
                ctx.annotation(),
                line(ctx)
        );
    }

    @Override
    public ASTNode visitLocalVariableDeclarationFor(
            JavaParser.LocalVariableDeclarationForContext ctx) {

        return createVariables(
                ctx.typeType().getText(),
                ctx.variableDeclarators().variableDeclarator(),
                ctx.annotation(),
                line(ctx)
        );
    }

    private ASTNode createVariables(
            String type,
            List<JavaParser.VariableDeclaratorContext> variables,
            List<JavaParser.AnnotationContext> annotations,
            int line) {

        JavaBlockNode group = new JavaBlockNode(line);

        for (JavaParser.AnnotationContext annotation : annotations)
            group.addChild(visit(annotation));

        for (JavaParser.VariableDeclaratorContext variable : variables) {
            JavaVariableNode node = new JavaVariableNode(
                    variable.IDENTIFIER().getText(),
                    type + (variable.dimensions() != null
                            ? variable.dimensions().getText() : ""),
                    line(variable)
            );if (variable.variableInitializer() != null) {
                ASTNode initializer = visit(variable.variableInitializer());
                if (initializer != null)
                    node.addChild(initializer);
            }

            group.addChild(node);
        }

        return group;
    }

    @Override
    public ASTNode visitVariableInitializer(
            JavaParser.VariableInitializerContext ctx) {
        if (ctx.expression() != null) return visit(ctx.expression());
        if (ctx.arrayInitializer() != null) return visit(ctx.arrayInitializer());
        return null;
    }

    @Override
    public ASTNode visitArrayInitializer(JavaParser.ArrayInitializerContext ctx) {
        JavaBlockNode node = new JavaBlockNode(line(ctx));

        for (JavaParser.VariableInitializerContext initializer :
                ctx.variableInitializer()) {
            ASTNode child = visit(initializer);
            if (child != null)
                node.addChild(child);
        }

        return node;
    }

    // Conditions and Loops

    @Override
    public ASTNode visitIfStatement(JavaParser.IfStatementContext ctx) {
        JavaIfNode node = new JavaIfNode(line(ctx));

        if (ctx.expression() != null)
            node.addChild(visit(ctx.expression()));

        for (JavaParser.StatementContext statement : ctx.statement()) {
            ASTNode child = visit(statement);
            if (child != null)
                node.addChild(child);
        }

        return node;
    }

    @Override
    public ASTNode visitWhileStatement(JavaParser.WhileStatementContext ctx) {
        JavaLoopNode node = new JavaLoopNode("while", line(ctx));
        node.addChild(visit(ctx.expression()));
        node.addChild(visit(ctx.statement()));
        return node;
    }

    @Override
    public ASTNode visitDoWhileStatement(JavaParser.DoWhileStatementContext ctx) {
        JavaLoopNode node = new JavaLoopNode("do-while", line(ctx));
        node.addChild(visit(ctx.statement()));
        node.addChild(visit(ctx.expression()));
        return node;
    }

    @Override
    public ASTNode visitForStatement(JavaParser.ForStatementContext ctx) {
        boolean enhancedFor =
                ctx.forControl().enhancedForControl() != null;

        JavaLoopNode node = new JavaLoopNode(
                enhancedFor ? "enhanced-for" : "for",
                line(ctx)
        );

        if (enhancedFor) {
            node.addChild(visit(ctx.forControl().enhancedForControl()));
        } else {
            node.addChild(visit(ctx.forControl()));
        }

        node.addChild(visit(ctx.statement()));

        return node;
    }

    @Override
    public ASTNode visitForControl(JavaParser.ForControlContext ctx) {
        JavaBlockNode node = new JavaBlockNode(line(ctx));

        for (ParseTree child : ctx.children) {
            if (child instanceof ParserRuleContext) {
                ASTNode result = visit(child);
                if (result != null)
                    node.addChild(result);
            }
        }

        return node;
    }

    @Override
    public ASTNode visitEnhancedForControl(
            JavaParser.EnhancedForControlContext ctx) {

        JavaVariableNode variable = new JavaVariableNode(
                ctx.IDENTIFIER().getText(),
                ctx.typeType().getText(),
                line(ctx)
        );

        ASTNode expression = visit(ctx.expression());
        if (expression != null)
            variable.addChild(expression);

        return variable;
    }

    @Override
    public ASTNode visitForInit(JavaParser.ForInitContext ctx) {
        if (ctx.localVariableDeclarationFor() != null)
            return visit(ctx.localVariableDeclarationFor());

        if (ctx.expressionList() != null)
            return visit(ctx.expressionList());

        return null;
    }

    @Override
    public ASTNode visitExpressionList(JavaParser.ExpressionListContext ctx) {
        JavaBlockNode node = new JavaBlockNode(line(ctx));

        for (JavaParser.ExpressionContext expression : ctx.expression()) {
            ASTNode child = visit(expression);
            if (child != null)
                node.addChild(child);
        }

        return node;
    }

// Return and Expression Statements
@Override
public ASTNode visitReturnStatement(JavaParser.ReturnStatementContext ctx) {
    JavaReturnNode node = new JavaReturnNode(line(ctx));

    if (ctx.expression() != null)
        node.addChild(visit(ctx.expression()));

    return node;
}

    @Override
    public ASTNode visitExpressionStatement(
            JavaParser.ExpressionStatementContext ctx) {
        return visit(ctx.expression());
    }

    // Expressions

    @Override
    public ASTNode visitExpression(JavaParser.ExpressionContext ctx) {
        return visit(ctx.assignmentExpression());
    }

    @Override
    public ASTNode visitAssignmentExpression(
            JavaParser.AssignmentExpressionContext ctx) {

        if (ctx.assignmentOperator() == null)
            return visit(ctx.conditionalExpression());

        JavaAssignmentNode node = new JavaAssignmentNode(
                ctx.assignmentOperator().getText(),
                line(ctx)
        );

        node.addChild(visit(ctx.conditionalExpression()));
        node.addChild(visit(ctx.assignmentExpression()));

        return node;
    }

    @Override
    public ASTNode visitConditionalExpression(
            JavaParser.ConditionalExpressionContext ctx) {

        if (ctx.QUESTION() == null)
            return visit(ctx.logicalOrExpression());

        JavaExpressionNode node = new JavaExpressionNode("?:", line(ctx));
        node.addChild(visit(ctx.logicalOrExpression()));
        node.addChild(visit(ctx.expression()));
        node.addChild(visit(ctx.conditionalExpression()));

        return node;
    }

    private ASTNode visitBinary(ParserRuleContext ctx) {
        if (ctx.getChildCount() == 1) {
            return ctx.getChild(0) instanceof ParserRuleContext
                    ? visit(ctx.getChild(0)) : null;
        }

        StringBuilder operators = new StringBuilder();
        List<ASTNode> operands = new ArrayList<>();

        for (int i = 0; i < ctx.getChildCount(); i++) {
            ParseTree child = ctx.getChild(i);

            if (i % 2 == 0 && child instanceof ParserRuleContext) {
                ASTNode operand = visit(child);
                if (operand != null)
                    operands.add(operand);
            } else if (i % 2 == 1) {
                if (operators.length() > 0)
                    operators.append(" ");

                operators.append(child.getText());
            }
        }

        JavaExpressionNode node =
                new JavaExpressionNode(operators.toString(), line(ctx));

        for (ASTNode operand : operands)
            node.addChild(operand);

        return node;
    }

    @Override
    public ASTNode visitLogicalOrExpression(JavaParser.LogicalOrExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitLogicalAndExpression(JavaParser.LogicalAndExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitBitwiseOrExpression(JavaParser.BitwiseOrExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitBitwiseXorExpression(JavaParser.BitwiseXorExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitBitwiseAndExpression(JavaParser.BitwiseAndExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitEqualityExpression(JavaParser.EqualityExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitRelationalExpression(JavaParser.RelationalExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitShiftExpression(JavaParser.ShiftExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitAdditiveExpression(JavaParser.AdditiveExpressionContext ctx) {
        return visitBinary(ctx);
    }

    @Override
    public ASTNode visitMultiplicativeExpression(JavaParser.MultiplicativeExpressionContext ctx) {
        return visitBinary(ctx);
    }@Override
    public ASTNode visitUnaryExpression(JavaParser.UnaryExpressionContext ctx) {
        if (ctx.castExpression() != null)
            return visit(ctx.castExpression());

        if (ctx.postfixExpression() != null)
            return visit(ctx.postfixExpression());

        JavaExpressionNode node = new JavaExpressionNode(
                ctx.getChild(0).getText(),
                line(ctx)
        );

        node.addChild(visit(ctx.unaryExpression()));
        return node;
    }

    @Override
    public ASTNode visitCastExpression(JavaParser.CastExpressionContext ctx) {
        JavaExpressionNode node = new JavaExpressionNode(
                "cast:" + ctx.typeType().getText(),
                line(ctx)
        );

        node.addChild(visit(ctx.unaryExpression()));
        return node;
    }

    // Postfix expressions and calls

    @Override
    public ASTNode visitPostfixExpression(JavaParser.PostfixExpressionContext ctx) {
        ASTNode current = visit(ctx.primary());
        String receiver = ctx.primary().getText();

        for (JavaParser.PostfixPartContext part : ctx.postfixPart()) {
            if (part.IDENTIFIER() != null) {
                String name = part.IDENTIFIER().getText();

                if (part.arguments() != null) {
                    JavaMethodCallNode call = new JavaMethodCallNode(
                            receiver,
                            name,
                            buildArguments(part.arguments()),
                            line(part)
                    );

                    if (current != null)
                        call.addChild(current);

                    current = call;
                    receiver += "." + name + "()";
                } else {
                    JavaExpressionNode property =
                            new JavaExpressionNode("." + name, line(part));

                    if (current != null)
                        property.addChild(current);

                    current = property;
                    receiver += "." + name;
                }

            } else {
                JavaArrayAccessNode access =
                        new JavaArrayAccessNode(line(part));

                if (current != null)
                    access.addChild(current);

                if (part.expression() != null)
                    access.addChild(visit(part.expression()));

                current = access;
                receiver += "[]";
            }
        }

        if (ctx.INCREMENT() != null || ctx.DECREMENT() != null) {
            JavaExpressionNode node = new JavaExpressionNode(
                    ctx.INCREMENT() != null ? "post++" : "post--",
                    line(ctx)
            );

            if (current != null)
                node.addChild(current);

            current = node;
        }

        return current;
    }

    @Override
    public ASTNode visitPrimary(JavaParser.PrimaryContext ctx) {
        if (ctx.literal() != null)
            return visit(ctx.literal());

        if (ctx.NEW() != null && ctx.creator() != null)
            return visit(ctx.creator());

        if (ctx.IDENTIFIER() != null) {
            if (ctx.arguments() != null) {
                return new JavaMethodCallNode(
                        null,
                        ctx.IDENTIFIER().getText(),
                        buildArguments(ctx.arguments()),
                        line(ctx)
                );
            }

            return new JavaExpressionNode(
                    ctx.IDENTIFIER().getText(),
                    line(ctx)
            );
        }

        if (ctx.expression() != null)
            return visit(ctx.expression());

        if (ctx.THIS() != null || ctx.SUPER() != null)
            return new JavaExpressionNode(ctx.getText(), line(ctx));

        return null;
    }

    private List<ASTNode> buildArguments(JavaParser.ArgumentsContext ctx) {
        List<ASTNode> args = new ArrayList<>();if (ctx.argumentList() != null) {
            for (JavaParser.ExpressionContext expression :
                    ctx.argumentList().expression()) {

                ASTNode arg = visit(expression);
                if (arg != null)
                    args.add(arg);
            }
        }

        return args;
    }

    // Object Creation

    @Override
    public ASTNode visitCreator(JavaParser.CreatorContext ctx) {
        String className = ctx.typeType() != null
                ? ctx.typeType().getText()
                : ctx.createdArrayType().getText();

        JavaObjectCreationNode node =
                new JavaObjectCreationNode(className, line(ctx));

        if (ctx.arguments() != null) {
            for (ASTNode arg : buildArguments(ctx.arguments()))
                node.addChild(arg);
        }

        if (ctx.arrayCreatorRest() != null) {
            for (JavaParser.ExpressionContext expression :
                    ctx.arrayCreatorRest().expression()) {
                node.addChild(visit(expression));
            }

            if (ctx.arrayCreatorRest().arrayInitializer() != null)
                node.addChild(visit(ctx.arrayCreatorRest().arrayInitializer()));
        }

        return node;
    }

    // Literals

    @Override
    public ASTNode visitLiteral(JavaParser.LiteralContext ctx) {
        String value = ctx.getText();
        String type;

        if (ctx.STRING_LITERAL() != null)
            type = "STRING";
        else if (ctx.CHAR_LITERAL() != null)
            type = "CHAR";
        else if (ctx.INTEGER_LITERAL() != null)
            type = "INTEGER";
        else if (ctx.DECIMAL_LITERAL() != null)
            type = "DECIMAL";
        else if (ctx.TRUE() != null || ctx.FALSE() != null)
            type = "BOOLEAN";
        else
            type = "NULL";

        return new JavaLiteralNode(value, type, line(ctx));
    }
}