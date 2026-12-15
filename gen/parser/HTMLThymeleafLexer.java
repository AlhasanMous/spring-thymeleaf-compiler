// Generated from src/parser/HTMLThymeleafLexer.g4 by ANTLR 4.13.2

package parser;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class HTMLThymeleafLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		DOCTYPE=1, COMMENT=2, TAG_CLOSE_OPEN=3, TAG_OPEN=4, TEXT=5, TAG_SLASH_CLOSE=6, 
		TAG_END=7, EQUALS=8, TAG_WS=9, NAME=10, DQ_VALUE=11, SQ_VALUE=12, UNQUOTED_VALUE=13, 
		INVALID_TAG_CHAR=14;
	public static final int
		TAG=1;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE", "TAG"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"DOCTYPE", "COMMENT", "TAG_CLOSE_OPEN", "TAG_OPEN", "TEXT", "TAG_SLASH_CLOSE", 
			"TAG_END", "EQUALS", "TAG_WS", "NAME", "DQ_VALUE", "SQ_VALUE", "UNQUOTED_VALUE", 
			"INVALID_TAG_CHAR"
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


	public HTMLThymeleafLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "HTMLThymeleafLexer.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u000e\u0083\u0006\uffff\uffff\u0006\uffff\uffff\u0002\u0000"+
		"\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003"+
		"\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006"+
		"\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002"+
		"\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000*\b"+
		"\u0000\n\u0000\f\u0000-\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u00017\b"+
		"\u0001\n\u0001\f\u0001:\t\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0004\u0004J\b"+
		"\u0004\u000b\u0004\f\u0004K\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0004\bZ\b\b\u000b\b\f\b[\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0005\tb\b\t\n\t\f\te\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0005"+
		"\nk\b\n\n\n\f\nn\t\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0005\u000bv\b\u000b\n\u000b\f\u000by\t\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\f\u0004\f~\b\f\u000b\f\f\f\u007f\u0001\r\u0001\r\u0001"+
		"8\u0000\u000e\u0002\u0001\u0004\u0002\u0006\u0003\b\u0004\n\u0005\f\u0006"+
		"\u000e\u0007\u0010\b\u0012\t\u0014\n\u0016\u000b\u0018\f\u001a\r\u001c"+
		"\u000e\u0002\u0000\u0001\u000f\u0002\u0000DDdd\u0002\u0000OOoo\u0002\u0000"+
		"CCcc\u0002\u0000TTtt\u0002\u0000YYyy\u0002\u0000PPpp\u0002\u0000EEee\u0001"+
		"\u0000>>\u0001\u0000<<\u0003\u0000\t\n\r\r  \u0004\u0000::AZ__az\u0005"+
		"\u0000-.0:AZ__az\u0001\u0000\"\"\u0001\u0000\'\'\u0007\u0000\t\n\r\r "+
		" \"\"\'\'<>``\u008b\u0000\u0002\u0001\u0000\u0000\u0000\u0000\u0004\u0001"+
		"\u0000\u0000\u0000\u0000\u0006\u0001\u0000\u0000\u0000\u0000\b\u0001\u0000"+
		"\u0000\u0000\u0000\n\u0001\u0000\u0000\u0000\u0001\f\u0001\u0000\u0000"+
		"\u0000\u0001\u000e\u0001\u0000\u0000\u0000\u0001\u0010\u0001\u0000\u0000"+
		"\u0000\u0001\u0012\u0001\u0000\u0000\u0000\u0001\u0014\u0001\u0000\u0000"+
		"\u0000\u0001\u0016\u0001\u0000\u0000\u0000\u0001\u0018\u0001\u0000\u0000"+
		"\u0000\u0001\u001a\u0001\u0000\u0000\u0000\u0001\u001c\u0001\u0000\u0000"+
		"\u0000\u0002\u001e\u0001\u0000\u0000\u0000\u00040\u0001\u0000\u0000\u0000"+
		"\u0006?\u0001\u0000\u0000\u0000\bD\u0001\u0000\u0000\u0000\nI\u0001\u0000"+
		"\u0000\u0000\fM\u0001\u0000\u0000\u0000\u000eR\u0001\u0000\u0000\u0000"+
		"\u0010V\u0001\u0000\u0000\u0000\u0012Y\u0001\u0000\u0000\u0000\u0014_"+
		"\u0001\u0000\u0000\u0000\u0016f\u0001\u0000\u0000\u0000\u0018q\u0001\u0000"+
		"\u0000\u0000\u001a}\u0001\u0000\u0000\u0000\u001c\u0081\u0001\u0000\u0000"+
		"\u0000\u001e\u001f\u0005<\u0000\u0000\u001f \u0005!\u0000\u0000 !\u0001"+
		"\u0000\u0000\u0000!\"\u0007\u0000\u0000\u0000\"#\u0007\u0001\u0000\u0000"+
		"#$\u0007\u0002\u0000\u0000$%\u0007\u0003\u0000\u0000%&\u0007\u0004\u0000"+
		"\u0000&\'\u0007\u0005\u0000\u0000\'+\u0007\u0006\u0000\u0000(*\b\u0007"+
		"\u0000\u0000)(\u0001\u0000\u0000\u0000*-\u0001\u0000\u0000\u0000+)\u0001"+
		"\u0000\u0000\u0000+,\u0001\u0000\u0000\u0000,.\u0001\u0000\u0000\u0000"+
		"-+\u0001\u0000\u0000\u0000./\u0005>\u0000\u0000/\u0003\u0001\u0000\u0000"+
		"\u000001\u0005<\u0000\u000012\u0005!\u0000\u000023\u0005-\u0000\u0000"+
		"34\u0005-\u0000\u000048\u0001\u0000\u0000\u000057\t\u0000\u0000\u0000"+
		"65\u0001\u0000\u0000\u00007:\u0001\u0000\u0000\u000089\u0001\u0000\u0000"+
		"\u000086\u0001\u0000\u0000\u00009;\u0001\u0000\u0000\u0000:8\u0001\u0000"+
		"\u0000\u0000;<\u0005-\u0000\u0000<=\u0005-\u0000\u0000=>\u0005>\u0000"+
		"\u0000>\u0005\u0001\u0000\u0000\u0000?@\u0005<\u0000\u0000@A\u0005/\u0000"+
		"\u0000AB\u0001\u0000\u0000\u0000BC\u0006\u0002\u0000\u0000C\u0007\u0001"+
		"\u0000\u0000\u0000DE\u0005<\u0000\u0000EF\u0001\u0000\u0000\u0000FG\u0006"+
		"\u0003\u0000\u0000G\t\u0001\u0000\u0000\u0000HJ\b\b\u0000\u0000IH\u0001"+
		"\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000KI\u0001\u0000\u0000\u0000"+
		"KL\u0001\u0000\u0000\u0000L\u000b\u0001\u0000\u0000\u0000MN\u0005/\u0000"+
		"\u0000NO\u0005>\u0000\u0000OP\u0001\u0000\u0000\u0000PQ\u0006\u0005\u0001"+
		"\u0000Q\r\u0001\u0000\u0000\u0000RS\u0005>\u0000\u0000ST\u0001\u0000\u0000"+
		"\u0000TU\u0006\u0006\u0001\u0000U\u000f\u0001\u0000\u0000\u0000VW\u0005"+
		"=\u0000\u0000W\u0011\u0001\u0000\u0000\u0000XZ\u0007\t\u0000\u0000YX\u0001"+
		"\u0000\u0000\u0000Z[\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000"+
		"[\\\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000]^\u0006\b\u0002"+
		"\u0000^\u0013\u0001\u0000\u0000\u0000_c\u0007\n\u0000\u0000`b\u0007\u000b"+
		"\u0000\u0000a`\u0001\u0000\u0000\u0000be\u0001\u0000\u0000\u0000ca\u0001"+
		"\u0000\u0000\u0000cd\u0001\u0000\u0000\u0000d\u0015\u0001\u0000\u0000"+
		"\u0000ec\u0001\u0000\u0000\u0000fl\u0005\"\u0000\u0000gh\u0005\\\u0000"+
		"\u0000hk\t\u0000\u0000\u0000ik\b\f\u0000\u0000jg\u0001\u0000\u0000\u0000"+
		"ji\u0001\u0000\u0000\u0000kn\u0001\u0000\u0000\u0000lj\u0001\u0000\u0000"+
		"\u0000lm\u0001\u0000\u0000\u0000mo\u0001\u0000\u0000\u0000nl\u0001\u0000"+
		"\u0000\u0000op\u0005\"\u0000\u0000p\u0017\u0001\u0000\u0000\u0000qw\u0005"+
		"\'\u0000\u0000rs\u0005\\\u0000\u0000sv\t\u0000\u0000\u0000tv\b\r\u0000"+
		"\u0000ur\u0001\u0000\u0000\u0000ut\u0001\u0000\u0000\u0000vy\u0001\u0000"+
		"\u0000\u0000wu\u0001\u0000\u0000\u0000wx\u0001\u0000\u0000\u0000xz\u0001"+
		"\u0000\u0000\u0000yw\u0001\u0000\u0000\u0000z{\u0005\'\u0000\u0000{\u0019"+
		"\u0001\u0000\u0000\u0000|~\b\u000e\u0000\u0000}|\u0001\u0000\u0000\u0000"+
		"~\u007f\u0001\u0000\u0000\u0000\u007f}\u0001\u0000\u0000\u0000\u007f\u0080"+
		"\u0001\u0000\u0000\u0000\u0080\u001b\u0001\u0000\u0000\u0000\u0081\u0082"+
		"\t\u0000\u0000\u0000\u0082\u001d\u0001\u0000\u0000\u0000\f\u0000\u0001"+
		"+8K[cjluw\u007f\u0003\u0005\u0001\u0000\u0004\u0000\u0000\u0006\u0000"+
		"\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}