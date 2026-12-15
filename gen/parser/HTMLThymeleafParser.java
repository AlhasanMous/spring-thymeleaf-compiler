// Generated from src/parser/HTMLThymeleafParser.g4 by ANTLR 4.13.2

package parser;

import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class HTMLThymeleafParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		DOCTYPE=1, COMMENT=2, TAG_CLOSE_OPEN=3, TAG_OPEN=4, TEXT=5, TAG_SLASH_CLOSE=6, 
		TAG_END=7, EQUALS=8, TAG_WS=9, NAME=10, DQ_VALUE=11, SQ_VALUE=12, UNQUOTED_VALUE=13, 
		INVALID_TAG_CHAR=14;
	public static final int
		RULE_document = 0, RULE_doctypeDecl = 1, RULE_comment = 2, RULE_textNode = 3, 
		RULE_element = 4, RULE_selfClosingElement = 5, RULE_normalElement = 6, 
		RULE_content = 7, RULE_attribute = 8, RULE_attributeValue = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"document", "doctypeDecl", "comment", "textNode", "element", "selfClosingElement", 
			"normalElement", "content", "attribute", "attributeValue"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'</'", "'<'", null, "'/>'", "'>'", "'='"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "DOCTYPE", "COMMENT", "TAG_CLOSE_OPEN", "TAG_OPEN", "TEXT", "TAG_SLASH_CLOSE", 
			"TAG_END", "EQUALS", "TAG_WS", "NAME", "DQ_VALUE", "SQ_VALUE", "UNQUOTED_VALUE", 
			"INVALID_TAG_CHAR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "HTMLThymeleafParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


	    private static final java.util.Set<String> VOID_ELEMENTS =
	        new java.util.HashSet<>(java.util.Arrays.asList(
	            "area", "base", "br", "col", "embed", "hr",
	            "img", "input", "link", "meta", "param",
	            "source", "track", "wbr"
	        ));

	    private boolean isVoidTag(String name) {
	        return VOID_ELEMENTS.contains(name.toLowerCase());
	    }

	    private void checkMatchingTag(
	        org.antlr.v4.runtime.Token opening,
	        org.antlr.v4.runtime.Token closing
	    ) {
	        if (!opening.getText().equalsIgnoreCase(closing.getText())) {
	            notifyErrorListeners(
	                closing,
	                "Mismatched closing tag: expected </"
	                + opening.getText()
	                + "> but found </"
	                + closing.getText()
	                + ">",
	                null
	            );
	        }
	    }

	    private void validateEachValue(
	        org.antlr.v4.runtime.Token value
	    ) {
	        if (value == null) return;

	        String raw = value.getText();

	        if (raw.length() >= 2 &&
	            ((raw.startsWith("\"") && raw.endsWith("\"")) ||
	             (raw.startsWith("'") && raw.endsWith("'")))) {
	            raw = raw.substring(1, raw.length() - 1);
	        }

	        if (!raw.matches(
	            "(?s)[A-Za-z_$][A-Za-z0-9_$]*\\s*:\\s*.+"
	        )) {
	            notifyErrorListeners(
	                value,
	                "Invalid th:each value; expected variable : expression",
	                null
	            );
	        }
	    }

	public HTMLThymeleafParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DocumentContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(HTMLThymeleafParser.EOF, 0); }
		public List<DoctypeDeclContext> doctypeDecl() {
			return getRuleContexts(DoctypeDeclContext.class);
		}
		public DoctypeDeclContext doctypeDecl(int i) {
			return getRuleContext(DoctypeDeclContext.class,i);
		}
		public List<CommentContext> comment() {
			return getRuleContexts(CommentContext.class);
		}
		public CommentContext comment(int i) {
			return getRuleContext(CommentContext.class,i);
		}
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public List<TextNodeContext> textNode() {
			return getRuleContexts(TextNodeContext.class);
		}
		public TextNodeContext textNode(int i) {
			return getRuleContext(TextNodeContext.class,i);
		}
		public DocumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_document; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterDocument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitDocument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitDocument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DocumentContext document() throws RecognitionException {
		DocumentContext _localctx = new DocumentContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_document);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(26);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 54L) != 0)) {
				{
				setState(24);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DOCTYPE:
					{
					setState(20);
					doctypeDecl();
					}
					break;
				case COMMENT:
					{
					setState(21);
					comment();
					}
					break;
				case TAG_OPEN:
					{
					setState(22);
					element();
					}
					break;
				case TEXT:
					{
					setState(23);
					textNode();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(28);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(29);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DoctypeDeclContext extends ParserRuleContext {
		public TerminalNode DOCTYPE() { return getToken(HTMLThymeleafParser.DOCTYPE, 0); }
		public DoctypeDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_doctypeDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterDoctypeDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitDoctypeDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitDoctypeDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DoctypeDeclContext doctypeDecl() throws RecognitionException {
		DoctypeDeclContext _localctx = new DoctypeDeclContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_doctypeDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(31);
			match(DOCTYPE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CommentContext extends ParserRuleContext {
		public TerminalNode COMMENT() { return getToken(HTMLThymeleafParser.COMMENT, 0); }
		public CommentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_comment; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterComment(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitComment(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitComment(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CommentContext comment() throws RecognitionException {
		CommentContext _localctx = new CommentContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_comment);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(33);
			match(COMMENT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TextNodeContext extends ParserRuleContext {
		public TerminalNode TEXT() { return getToken(HTMLThymeleafParser.TEXT, 0); }
		public TextNodeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_textNode; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterTextNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitTextNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitTextNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TextNodeContext textNode() throws RecognitionException {
		TextNodeContext _localctx = new TextNodeContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_textNode);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(35);
			match(TEXT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ElementContext extends ParserRuleContext {
		public SelfClosingElementContext selfClosingElement() {
			return getRuleContext(SelfClosingElementContext.class,0);
		}
		public NormalElementContext normalElement() {
			return getRuleContext(NormalElementContext.class,0);
		}
		public ElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_element; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ElementContext element() throws RecognitionException {
		ElementContext _localctx = new ElementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_element);
		try {
			setState(39);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(37);
				selfClosingElement();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(38);
				normalElement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelfClosingElementContext extends ParserRuleContext {
		public Token name;
		public TerminalNode TAG_OPEN() { return getToken(HTMLThymeleafParser.TAG_OPEN, 0); }
		public TerminalNode TAG_SLASH_CLOSE() { return getToken(HTMLThymeleafParser.TAG_SLASH_CLOSE, 0); }
		public TerminalNode NAME() { return getToken(HTMLThymeleafParser.NAME, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public SelfClosingElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selfClosingElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterSelfClosingElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitSelfClosingElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitSelfClosingElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SelfClosingElementContext selfClosingElement() throws RecognitionException {
		SelfClosingElementContext _localctx = new SelfClosingElementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_selfClosingElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			match(TAG_OPEN);
			setState(42);
			((SelfClosingElementContext)_localctx).name = match(NAME);
			setState(46);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NAME) {
				{
				{
				setState(43);
				attribute();
				}
				}
				setState(48);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(49);
			match(TAG_SLASH_CLOSE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NormalElementContext extends ParserRuleContext {
		public Token openingName;
		public Token closingName;
		public TerminalNode TAG_OPEN() { return getToken(HTMLThymeleafParser.TAG_OPEN, 0); }
		public List<TerminalNode> TAG_END() { return getTokens(HTMLThymeleafParser.TAG_END); }
		public TerminalNode TAG_END(int i) {
			return getToken(HTMLThymeleafParser.TAG_END, i);
		}
		public List<TerminalNode> NAME() { return getTokens(HTMLThymeleafParser.NAME); }
		public TerminalNode NAME(int i) {
			return getToken(HTMLThymeleafParser.NAME, i);
		}
		public ContentContext content() {
			return getRuleContext(ContentContext.class,0);
		}
		public TerminalNode TAG_CLOSE_OPEN() { return getToken(HTMLThymeleafParser.TAG_CLOSE_OPEN, 0); }
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public NormalElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_normalElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterNormalElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitNormalElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitNormalElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NormalElementContext normalElement() throws RecognitionException {
		NormalElementContext _localctx = new NormalElementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_normalElement);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(51);
			match(TAG_OPEN);
			setState(52);
			((NormalElementContext)_localctx).openingName = match(NAME);
			setState(56);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NAME) {
				{
				{
				setState(53);
				attribute();
				}
				}
				setState(58);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(59);
			match(TAG_END);
			setState(68);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(60);
				if (!(isVoidTag((((NormalElementContext)_localctx).openingName!=null?((NormalElementContext)_localctx).openingName.getText():null)))) throw new FailedPredicateException(this, "isVoidTag($openingName.text)");
				}
				break;
			case 2:
				{
				setState(61);
				if (!(!isVoidTag((((NormalElementContext)_localctx).openingName!=null?((NormalElementContext)_localctx).openingName.getText():null)))) throw new FailedPredicateException(this, "!isVoidTag($openingName.text)");
				setState(62);
				content();
				setState(63);
				match(TAG_CLOSE_OPEN);
				setState(64);
				((NormalElementContext)_localctx).closingName = match(NAME);
				setState(65);
				match(TAG_END);

				              checkMatchingTag(
				                  ((NormalElementContext)_localctx).openingName,
				                  ((NormalElementContext)_localctx).closingName
				              );
				          
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContentContext extends ParserRuleContext {
		public List<ElementContext> element() {
			return getRuleContexts(ElementContext.class);
		}
		public ElementContext element(int i) {
			return getRuleContext(ElementContext.class,i);
		}
		public List<CommentContext> comment() {
			return getRuleContexts(CommentContext.class);
		}
		public CommentContext comment(int i) {
			return getRuleContext(CommentContext.class,i);
		}
		public List<TextNodeContext> textNode() {
			return getRuleContexts(TextNodeContext.class);
		}
		public TextNodeContext textNode(int i) {
			return getRuleContext(TextNodeContext.class,i);
		}
		public ContentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_content; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterContent(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitContent(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitContent(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContentContext content() throws RecognitionException {
		ContentContext _localctx = new ContentContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_content);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(75);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 52L) != 0)) {
				{
				setState(73);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case TAG_OPEN:
					{
					setState(70);
					element();
					}
					break;
				case COMMENT:
					{
					setState(71);
					comment();
					}
					break;
				case TEXT:
					{
					setState(72);
					textNode();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(77);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeContext extends ParserRuleContext {
		public Token name;
		public AttributeValueContext value;
		public TerminalNode NAME() { return getToken(HTMLThymeleafParser.NAME, 0); }
		public TerminalNode EQUALS() { return getToken(HTMLThymeleafParser.EQUALS, 0); }
		public AttributeValueContext attributeValue() {
			return getRuleContext(AttributeValueContext.class,0);
		}
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_attribute);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(78);
			((AttributeContext)_localctx).name = match(NAME);
			setState(83);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EQUALS) {
				{
				setState(79);
				match(EQUALS);
				setState(80);
				((AttributeContext)_localctx).value = attributeValue();

				              if ((((AttributeContext)_localctx).name!=null?((AttributeContext)_localctx).name.getText():null).equals("th:each")) {
				                  validateEachValue((((AttributeContext)_localctx).value!=null?(((AttributeContext)_localctx).value.start):null));
				              }
				          
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttributeValueContext extends ParserRuleContext {
		public TerminalNode DQ_VALUE() { return getToken(HTMLThymeleafParser.DQ_VALUE, 0); }
		public TerminalNode SQ_VALUE() { return getToken(HTMLThymeleafParser.SQ_VALUE, 0); }
		public TerminalNode UNQUOTED_VALUE() { return getToken(HTMLThymeleafParser.UNQUOTED_VALUE, 0); }
		public TerminalNode NAME() { return getToken(HTMLThymeleafParser.NAME, 0); }
		public AttributeValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attributeValue; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).enterAttributeValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof HTMLThymeleafParserListener ) ((HTMLThymeleafParserListener)listener).exitAttributeValue(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof HTMLThymeleafParserVisitor ) return ((HTMLThymeleafParserVisitor<? extends T>)visitor).visitAttributeValue(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeValueContext attributeValue() throws RecognitionException {
		AttributeValueContext _localctx = new AttributeValueContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_attributeValue);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 15360L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 6:
			return normalElement_sempred((NormalElementContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean normalElement_sempred(NormalElementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return isVoidTag((((NormalElementContext)_localctx).openingName!=null?((NormalElementContext)_localctx).openingName.getText():null));
		case 1:
			return !isVoidTag((((NormalElementContext)_localctx).openingName!=null?((NormalElementContext)_localctx).openingName.getText():null));
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u000eX\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0005\u0000\u0019\b\u0000\n\u0000\f\u0000\u001c\t\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0003\u0004(\b\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0005\u0005-\b\u0005\n\u0005\f\u00050\t\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u00067\b"+
		"\u0006\n\u0006\f\u0006:\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003"+
		"\u0006E\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007J\b\u0007"+
		"\n\u0007\f\u0007M\t\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003"+
		"\bT\b\b\u0001\t\u0001\t\u0001\t\u0000\u0000\n\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0000\u0001\u0001\u0000\n\rY\u0000\u001a\u0001"+
		"\u0000\u0000\u0000\u0002\u001f\u0001\u0000\u0000\u0000\u0004!\u0001\u0000"+
		"\u0000\u0000\u0006#\u0001\u0000\u0000\u0000\b\'\u0001\u0000\u0000\u0000"+
		"\n)\u0001\u0000\u0000\u0000\f3\u0001\u0000\u0000\u0000\u000eK\u0001\u0000"+
		"\u0000\u0000\u0010N\u0001\u0000\u0000\u0000\u0012U\u0001\u0000\u0000\u0000"+
		"\u0014\u0019\u0003\u0002\u0001\u0000\u0015\u0019\u0003\u0004\u0002\u0000"+
		"\u0016\u0019\u0003\b\u0004\u0000\u0017\u0019\u0003\u0006\u0003\u0000\u0018"+
		"\u0014\u0001\u0000\u0000\u0000\u0018\u0015\u0001\u0000\u0000\u0000\u0018"+
		"\u0016\u0001\u0000\u0000\u0000\u0018\u0017\u0001\u0000\u0000\u0000\u0019"+
		"\u001c\u0001\u0000\u0000\u0000\u001a\u0018\u0001\u0000\u0000\u0000\u001a"+
		"\u001b\u0001\u0000\u0000\u0000\u001b\u001d\u0001\u0000\u0000\u0000\u001c"+
		"\u001a\u0001\u0000\u0000\u0000\u001d\u001e\u0005\u0000\u0000\u0001\u001e"+
		"\u0001\u0001\u0000\u0000\u0000\u001f \u0005\u0001\u0000\u0000 \u0003\u0001"+
		"\u0000\u0000\u0000!\"\u0005\u0002\u0000\u0000\"\u0005\u0001\u0000\u0000"+
		"\u0000#$\u0005\u0005\u0000\u0000$\u0007\u0001\u0000\u0000\u0000%(\u0003"+
		"\n\u0005\u0000&(\u0003\f\u0006\u0000\'%\u0001\u0000\u0000\u0000\'&\u0001"+
		"\u0000\u0000\u0000(\t\u0001\u0000\u0000\u0000)*\u0005\u0004\u0000\u0000"+
		"*.\u0005\n\u0000\u0000+-\u0003\u0010\b\u0000,+\u0001\u0000\u0000\u0000"+
		"-0\u0001\u0000\u0000\u0000.,\u0001\u0000\u0000\u0000./\u0001\u0000\u0000"+
		"\u0000/1\u0001\u0000\u0000\u00000.\u0001\u0000\u0000\u000012\u0005\u0006"+
		"\u0000\u00002\u000b\u0001\u0000\u0000\u000034\u0005\u0004\u0000\u0000"+
		"48\u0005\n\u0000\u000057\u0003\u0010\b\u000065\u0001\u0000\u0000\u0000"+
		"7:\u0001\u0000\u0000\u000086\u0001\u0000\u0000\u000089\u0001\u0000\u0000"+
		"\u00009;\u0001\u0000\u0000\u0000:8\u0001\u0000\u0000\u0000;D\u0005\u0007"+
		"\u0000\u0000<E\u0004\u0006\u0000\u0001=>\u0004\u0006\u0001\u0001>?\u0003"+
		"\u000e\u0007\u0000?@\u0005\u0003\u0000\u0000@A\u0005\n\u0000\u0000AB\u0005"+
		"\u0007\u0000\u0000BC\u0006\u0006\uffff\uffff\u0000CE\u0001\u0000\u0000"+
		"\u0000D<\u0001\u0000\u0000\u0000D=\u0001\u0000\u0000\u0000E\r\u0001\u0000"+
		"\u0000\u0000FJ\u0003\b\u0004\u0000GJ\u0003\u0004\u0002\u0000HJ\u0003\u0006"+
		"\u0003\u0000IF\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000\u0000IH\u0001"+
		"\u0000\u0000\u0000JM\u0001\u0000\u0000\u0000KI\u0001\u0000\u0000\u0000"+
		"KL\u0001\u0000\u0000\u0000L\u000f\u0001\u0000\u0000\u0000MK\u0001\u0000"+
		"\u0000\u0000NS\u0005\n\u0000\u0000OP\u0005\b\u0000\u0000PQ\u0003\u0012"+
		"\t\u0000QR\u0006\b\uffff\uffff\u0000RT\u0001\u0000\u0000\u0000SO\u0001"+
		"\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000T\u0011\u0001\u0000\u0000"+
		"\u0000UV\u0007\u0000\u0000\u0000V\u0013\u0001\u0000\u0000\u0000\t\u0018"+
		"\u001a\'.8DIKS";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}