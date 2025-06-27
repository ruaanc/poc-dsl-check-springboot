// Generated from CheckGrammar.g4 by ANTLR 4.13.1
package com.example.ecommerce.check.antlr4.gen;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class CheckGrammarLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, PLUS=7, MINUS=8, MULT=9, 
		DIV=10, FLOAT=11, INT=12, STRING=13, ID=14, WS=15;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "T__2", "T__3", "T__4", "T__5", "PLUS", "MINUS", "MULT", 
			"DIV", "FLOAT", "INT", "STRING", "ID", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'check-expect'", "'check-member-of'", "'check-range'", "'check-effect'", 
			"'('", "')'", "'+'", "'-'", "'*'", "'/'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, "PLUS", "MINUS", "MULT", "DIV", 
			"FLOAT", "INT", "STRING", "ID", "WS"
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


	public CheckGrammarLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "CheckGrammar.g4"; }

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
		"\u0004\u0000\u000f\u009b\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0003"+
		"\nc\b\n\u0001\n\u0004\nf\b\n\u000b\n\f\ng\u0001\n\u0001\n\u0004\nl\b\n"+
		"\u000b\n\f\nm\u0001\u000b\u0003\u000bq\b\u000b\u0001\u000b\u0004\u000b"+
		"t\b\u000b\u000b\u000b\f\u000bu\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f"+
		"|\b\f\n\f\f\f\u007f\t\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0005"+
		"\f\u0086\b\f\n\f\f\f\u0089\t\f\u0001\f\u0003\f\u008c\b\f\u0001\r\u0001"+
		"\r\u0005\r\u0090\b\r\n\r\f\r\u0093\t\r\u0001\u000e\u0004\u000e\u0096\b"+
		"\u000e\u000b\u000e\f\u000e\u0097\u0001\u000e\u0001\u000e\u0000\u0000\u000f"+
		"\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r"+
		"\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e"+
		"\u001d\u000f\u0001\u0000\u0006\u0001\u000009\u0002\u0000\"\"\\\\\u0002"+
		"\u0000\'\'\\\\\u0003\u0000AZ__az\u0004\u000009AZ__az\u0003\u0000\t\n\r"+
		"\r  \u00a6\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000"+
		"\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000"+
		"\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000"+
		"\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000"+
		"\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000"+
		"\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000"+
		"\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000"+
		"\u0000\u001d\u0001\u0000\u0000\u0000\u0001\u001f\u0001\u0000\u0000\u0000"+
		"\u0003,\u0001\u0000\u0000\u0000\u0005<\u0001\u0000\u0000\u0000\u0007H"+
		"\u0001\u0000\u0000\u0000\tU\u0001\u0000\u0000\u0000\u000bW\u0001\u0000"+
		"\u0000\u0000\rY\u0001\u0000\u0000\u0000\u000f[\u0001\u0000\u0000\u0000"+
		"\u0011]\u0001\u0000\u0000\u0000\u0013_\u0001\u0000\u0000\u0000\u0015b"+
		"\u0001\u0000\u0000\u0000\u0017p\u0001\u0000\u0000\u0000\u0019\u008b\u0001"+
		"\u0000\u0000\u0000\u001b\u008d\u0001\u0000\u0000\u0000\u001d\u0095\u0001"+
		"\u0000\u0000\u0000\u001f \u0005c\u0000\u0000 !\u0005h\u0000\u0000!\"\u0005"+
		"e\u0000\u0000\"#\u0005c\u0000\u0000#$\u0005k\u0000\u0000$%\u0005-\u0000"+
		"\u0000%&\u0005e\u0000\u0000&\'\u0005x\u0000\u0000\'(\u0005p\u0000\u0000"+
		"()\u0005e\u0000\u0000)*\u0005c\u0000\u0000*+\u0005t\u0000\u0000+\u0002"+
		"\u0001\u0000\u0000\u0000,-\u0005c\u0000\u0000-.\u0005h\u0000\u0000./\u0005"+
		"e\u0000\u0000/0\u0005c\u0000\u000001\u0005k\u0000\u000012\u0005-\u0000"+
		"\u000023\u0005m\u0000\u000034\u0005e\u0000\u000045\u0005m\u0000\u0000"+
		"56\u0005b\u0000\u000067\u0005e\u0000\u000078\u0005r\u0000\u000089\u0005"+
		"-\u0000\u00009:\u0005o\u0000\u0000:;\u0005f\u0000\u0000;\u0004\u0001\u0000"+
		"\u0000\u0000<=\u0005c\u0000\u0000=>\u0005h\u0000\u0000>?\u0005e\u0000"+
		"\u0000?@\u0005c\u0000\u0000@A\u0005k\u0000\u0000AB\u0005-\u0000\u0000"+
		"BC\u0005r\u0000\u0000CD\u0005a\u0000\u0000DE\u0005n\u0000\u0000EF\u0005"+
		"g\u0000\u0000FG\u0005e\u0000\u0000G\u0006\u0001\u0000\u0000\u0000HI\u0005"+
		"c\u0000\u0000IJ\u0005h\u0000\u0000JK\u0005e\u0000\u0000KL\u0005c\u0000"+
		"\u0000LM\u0005k\u0000\u0000MN\u0005-\u0000\u0000NO\u0005e\u0000\u0000"+
		"OP\u0005f\u0000\u0000PQ\u0005f\u0000\u0000QR\u0005e\u0000\u0000RS\u0005"+
		"c\u0000\u0000ST\u0005t\u0000\u0000T\b\u0001\u0000\u0000\u0000UV\u0005"+
		"(\u0000\u0000V\n\u0001\u0000\u0000\u0000WX\u0005)\u0000\u0000X\f\u0001"+
		"\u0000\u0000\u0000YZ\u0005+\u0000\u0000Z\u000e\u0001\u0000\u0000\u0000"+
		"[\\\u0005-\u0000\u0000\\\u0010\u0001\u0000\u0000\u0000]^\u0005*\u0000"+
		"\u0000^\u0012\u0001\u0000\u0000\u0000_`\u0005/\u0000\u0000`\u0014\u0001"+
		"\u0000\u0000\u0000ac\u0005-\u0000\u0000ba\u0001\u0000\u0000\u0000bc\u0001"+
		"\u0000\u0000\u0000ce\u0001\u0000\u0000\u0000df\u0007\u0000\u0000\u0000"+
		"ed\u0001\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000"+
		"\u0000gh\u0001\u0000\u0000\u0000hi\u0001\u0000\u0000\u0000ik\u0005.\u0000"+
		"\u0000jl\u0007\u0000\u0000\u0000kj\u0001\u0000\u0000\u0000lm\u0001\u0000"+
		"\u0000\u0000mk\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000n\u0016"+
		"\u0001\u0000\u0000\u0000oq\u0005-\u0000\u0000po\u0001\u0000\u0000\u0000"+
		"pq\u0001\u0000\u0000\u0000qs\u0001\u0000\u0000\u0000rt\u0007\u0000\u0000"+
		"\u0000sr\u0001\u0000\u0000\u0000tu\u0001\u0000\u0000\u0000us\u0001\u0000"+
		"\u0000\u0000uv\u0001\u0000\u0000\u0000v\u0018\u0001\u0000\u0000\u0000"+
		"w}\u0005\"\u0000\u0000x|\b\u0001\u0000\u0000yz\u0005\\\u0000\u0000z|\t"+
		"\u0000\u0000\u0000{x\u0001\u0000\u0000\u0000{y\u0001\u0000\u0000\u0000"+
		"|\u007f\u0001\u0000\u0000\u0000}{\u0001\u0000\u0000\u0000}~\u0001\u0000"+
		"\u0000\u0000~\u0080\u0001\u0000\u0000\u0000\u007f}\u0001\u0000\u0000\u0000"+
		"\u0080\u008c\u0005\"\u0000\u0000\u0081\u0087\u0005\'\u0000\u0000\u0082"+
		"\u0086\b\u0002\u0000\u0000\u0083\u0084\u0005\\\u0000\u0000\u0084\u0086"+
		"\t\u0000\u0000\u0000\u0085\u0082\u0001\u0000\u0000\u0000\u0085\u0083\u0001"+
		"\u0000\u0000\u0000\u0086\u0089\u0001\u0000\u0000\u0000\u0087\u0085\u0001"+
		"\u0000\u0000\u0000\u0087\u0088\u0001\u0000\u0000\u0000\u0088\u008a\u0001"+
		"\u0000\u0000\u0000\u0089\u0087\u0001\u0000\u0000\u0000\u008a\u008c\u0005"+
		"\'\u0000\u0000\u008bw\u0001\u0000\u0000\u0000\u008b\u0081\u0001\u0000"+
		"\u0000\u0000\u008c\u001a\u0001\u0000\u0000\u0000\u008d\u0091\u0007\u0003"+
		"\u0000\u0000\u008e\u0090\u0007\u0004\u0000\u0000\u008f\u008e\u0001\u0000"+
		"\u0000\u0000\u0090\u0093\u0001\u0000\u0000\u0000\u0091\u008f\u0001\u0000"+
		"\u0000\u0000\u0091\u0092\u0001\u0000\u0000\u0000\u0092\u001c\u0001\u0000"+
		"\u0000\u0000\u0093\u0091\u0001\u0000\u0000\u0000\u0094\u0096\u0007\u0005"+
		"\u0000\u0000\u0095\u0094\u0001\u0000\u0000\u0000\u0096\u0097\u0001\u0000"+
		"\u0000\u0000\u0097\u0095\u0001\u0000\u0000\u0000\u0097\u0098\u0001\u0000"+
		"\u0000\u0000\u0098\u0099\u0001\u0000\u0000\u0000\u0099\u009a\u0006\u000e"+
		"\u0000\u0000\u009a\u001e\u0001\u0000\u0000\u0000\r\u0000bgmpu{}\u0085"+
		"\u0087\u008b\u0091\u0097\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}