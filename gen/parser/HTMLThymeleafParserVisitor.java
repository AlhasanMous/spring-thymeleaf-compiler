// Generated from src/parser/HTMLThymeleafParser.g4 by ANTLR 4.13.2

package parser;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link HTMLThymeleafParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface HTMLThymeleafParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#document}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDocument(HTMLThymeleafParser.DocumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#doctypeDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoctypeDecl(HTMLThymeleafParser.DoctypeDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#comment}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitComment(HTMLThymeleafParser.CommentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#textNode}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTextNode(HTMLThymeleafParser.TextNodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#element}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitElement(HTMLThymeleafParser.ElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#selfClosingElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelfClosingElement(HTMLThymeleafParser.SelfClosingElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#normalElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNormalElement(HTMLThymeleafParser.NormalElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#content}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContent(HTMLThymeleafParser.ContentContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#attribute}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttribute(HTMLThymeleafParser.AttributeContext ctx);
	/**
	 * Visit a parse tree produced by {@link HTMLThymeleafParser#attributeValue}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttributeValue(HTMLThymeleafParser.AttributeValueContext ctx);
}