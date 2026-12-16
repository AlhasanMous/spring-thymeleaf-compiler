// Generated from src/parser/HTMLThymeleafParser.g4 by ANTLR 4.13.2

package parser;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link HTMLThymeleafParser}.
 */
public interface HTMLThymeleafParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#document}.
	 * @param ctx the parse tree
	 */
	void enterDocument(HTMLThymeleafParser.DocumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#document}.
	 * @param ctx the parse tree
	 */
	void exitDocument(HTMLThymeleafParser.DocumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#doctypeDecl}.
	 * @param ctx the parse tree
	 */
	void enterDoctypeDecl(HTMLThymeleafParser.DoctypeDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#doctypeDecl}.
	 * @param ctx the parse tree
	 */
	void exitDoctypeDecl(HTMLThymeleafParser.DoctypeDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#comment}.
	 * @param ctx the parse tree
	 */
	void enterComment(HTMLThymeleafParser.CommentContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#comment}.
	 * @param ctx the parse tree
	 */
	void exitComment(HTMLThymeleafParser.CommentContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#textNode}.
	 * @param ctx the parse tree
	 */
	void enterTextNode(HTMLThymeleafParser.TextNodeContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#textNode}.
	 * @param ctx the parse tree
	 */
	void exitTextNode(HTMLThymeleafParser.TextNodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#element}.
	 * @param ctx the parse tree
	 */
	void enterElement(HTMLThymeleafParser.ElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#element}.
	 * @param ctx the parse tree
	 */
	void exitElement(HTMLThymeleafParser.ElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#selfClosingElement}.
	 * @param ctx the parse tree
	 */
	void enterSelfClosingElement(HTMLThymeleafParser.SelfClosingElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#selfClosingElement}.
	 * @param ctx the parse tree
	 */
	void exitSelfClosingElement(HTMLThymeleafParser.SelfClosingElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#normalElement}.
	 * @param ctx the parse tree
	 */
	void enterNormalElement(HTMLThymeleafParser.NormalElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#normalElement}.
	 * @param ctx the parse tree
	 */
	void exitNormalElement(HTMLThymeleafParser.NormalElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#content}.
	 * @param ctx the parse tree
	 */
	void enterContent(HTMLThymeleafParser.ContentContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#content}.
	 * @param ctx the parse tree
	 */
	void exitContent(HTMLThymeleafParser.ContentContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#attribute}.
	 * @param ctx the parse tree
	 */
	void enterAttribute(HTMLThymeleafParser.AttributeContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#attribute}.
	 * @param ctx the parse tree
	 */
	void exitAttribute(HTMLThymeleafParser.AttributeContext ctx);
	/**
	 * Enter a parse tree produced by {@link HTMLThymeleafParser#attributeValue}.
	 * @param ctx the parse tree
	 */
	void enterAttributeValue(HTMLThymeleafParser.AttributeValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link HTMLThymeleafParser#attributeValue}.
	 * @param ctx the parse tree
	 */
	void exitAttributeValue(HTMLThymeleafParser.AttributeValueContext ctx);
}