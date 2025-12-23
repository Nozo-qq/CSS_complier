// Generated from D:/Nozo/Projects/Java/cssFirsrtTry/src/antlr/cssLexer.g4 by ANTLR 4.13.2
package antlr;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class cssLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		COMMENT=1, WS=2, L_PAREN=3, R_PAREN=4, L_BRACE=5, R_BRACE=6, COMMA=7, 
		SEMI=8, COLON=9, DOT=10, HEX_COLOR=11, DIMENSION=12, NUMBER=13, STRING=14, 
		IDENT=15;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"COMMENT", "WS", "L_PAREN", "R_PAREN", "L_BRACE", "R_BRACE", "COMMA", 
			"SEMI", "COLON", "DOT", "HEX_COLOR", "DIMENSION", "NUMBER", "STRING", 
			"IDENT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'('", "')'", "'{'", "'}'", "','", "';'", "':'", "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "COMMENT", "WS", "L_PAREN", "R_PAREN", "L_BRACE", "R_BRACE", "COMMA", 
			"SEMI", "COLON", "DOT", "HEX_COLOR", "DIMENSION", "NUMBER", "STRING", 
			"IDENT"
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


	public cssLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "cssLexer.g4"; }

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

	@Override
	public void action(RuleContext _localctx, int ruleIndex, int actionIndex) {
		switch (ruleIndex) {
		case 10:
			HEX_COLOR_action((RuleContext)_localctx, actionIndex);
			break;
		}
	}
	private void HEX_COLOR_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 0:
			3,6
			break;
		}
	}

	public static final String _serializedATN =
		"\u0004\u0000\u000f\u008b\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000$\b\u0000"+
		"\n\u0000\f\u0000\'\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0004\u0001/\b\u0001\u000b\u0001\f\u00010\u0001"+
		"\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0003\u000bJ\b\u000b\u0001\u000b\u0004\u000bM\b"+
		"\u000b\u000b\u000b\f\u000bN\u0001\u000b\u0001\u000b\u0004\u000bS\b\u000b"+
		"\u000b\u000b\f\u000bT\u0003\u000bW\b\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003"+
		"\u000ba\b\u000b\u0001\f\u0003\fd\b\f\u0001\f\u0004\fg\b\f\u000b\f\f\f"+
		"h\u0001\f\u0001\f\u0004\fm\b\f\u000b\f\f\fn\u0003\fq\b\f\u0001\r\u0001"+
		"\r\u0005\ru\b\r\n\r\f\rx\t\r\u0001\r\u0001\r\u0001\r\u0005\r}\b\r\n\r"+
		"\f\r\u0080\t\r\u0001\r\u0003\r\u0083\b\r\u0001\u000e\u0001\u000e\u0005"+
		"\u000e\u0087\b\u000e\n\u000e\f\u000e\u008a\t\u000e\u0001%\u0000\u000f"+
		"\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r"+
		"\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e"+
		"\u001d\u000f\u0001\u0000\u0007\u0003\u0000\t\n\r\r  \u0003\u000009AFa"+
		"f\u0001\u000009\u0003\u0000\n\n\r\r\"\"\u0003\u0000\n\n\r\r\'\'\u0004"+
		"\u0000--AZ__az\u0005\u0000--09AZ__az\u009b\u0000\u0001\u0001\u0000\u0000"+
		"\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000"+
		"\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000"+
		"\u0000\u000b\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000"+
		"\u000f\u0001\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000"+
		"\u0013\u0001\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000"+
		"\u0017\u0001\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000"+
		"\u001b\u0001\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0001"+
		"\u001f\u0001\u0000\u0000\u0000\u0003.\u0001\u0000\u0000\u0000\u00054\u0001"+
		"\u0000\u0000\u0000\u00076\u0001\u0000\u0000\u0000\t8\u0001\u0000\u0000"+
		"\u0000\u000b:\u0001\u0000\u0000\u0000\r<\u0001\u0000\u0000\u0000\u000f"+
		">\u0001\u0000\u0000\u0000\u0011@\u0001\u0000\u0000\u0000\u0013B\u0001"+
		"\u0000\u0000\u0000\u0015D\u0001\u0000\u0000\u0000\u0017I\u0001\u0000\u0000"+
		"\u0000\u0019c\u0001\u0000\u0000\u0000\u001b\u0082\u0001\u0000\u0000\u0000"+
		"\u001d\u0084\u0001\u0000\u0000\u0000\u001f \u0005/\u0000\u0000 !\u0005"+
		"*\u0000\u0000!%\u0001\u0000\u0000\u0000\"$\t\u0000\u0000\u0000#\"\u0001"+
		"\u0000\u0000\u0000$\'\u0001\u0000\u0000\u0000%&\u0001\u0000\u0000\u0000"+
		"%#\u0001\u0000\u0000\u0000&(\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000"+
		"\u0000()\u0005*\u0000\u0000)*\u0005/\u0000\u0000*+\u0001\u0000\u0000\u0000"+
		"+,\u0006\u0000\u0000\u0000,\u0002\u0001\u0000\u0000\u0000-/\u0007\u0000"+
		"\u0000\u0000.-\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u00000.\u0001"+
		"\u0000\u0000\u000001\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u0000"+
		"23\u0006\u0001\u0000\u00003\u0004\u0001\u0000\u0000\u000045\u0005(\u0000"+
		"\u00005\u0006\u0001\u0000\u0000\u000067\u0005)\u0000\u00007\b\u0001\u0000"+
		"\u0000\u000089\u0005{\u0000\u00009\n\u0001\u0000\u0000\u0000:;\u0005}"+
		"\u0000\u0000;\f\u0001\u0000\u0000\u0000<=\u0005,\u0000\u0000=\u000e\u0001"+
		"\u0000\u0000\u0000>?\u0005;\u0000\u0000?\u0010\u0001\u0000\u0000\u0000"+
		"@A\u0005:\u0000\u0000A\u0012\u0001\u0000\u0000\u0000BC\u0005.\u0000\u0000"+
		"C\u0014\u0001\u0000\u0000\u0000DE\u0005#\u0000\u0000EF\u0007\u0001\u0000"+
		"\u0000FG\u0006\n\u0001\u0000G\u0016\u0001\u0000\u0000\u0000HJ\u0005-\u0000"+
		"\u0000IH\u0001\u0000\u0000\u0000IJ\u0001\u0000\u0000\u0000JL\u0001\u0000"+
		"\u0000\u0000KM\u0007\u0002\u0000\u0000LK\u0001\u0000\u0000\u0000MN\u0001"+
		"\u0000\u0000\u0000NL\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000"+
		"OV\u0001\u0000\u0000\u0000PR\u0005.\u0000\u0000QS\u0007\u0002\u0000\u0000"+
		"RQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000"+
		"\u0000TU\u0001\u0000\u0000\u0000UW\u0001\u0000\u0000\u0000VP\u0001\u0000"+
		"\u0000\u0000VW\u0001\u0000\u0000\u0000W`\u0001\u0000\u0000\u0000XY\u0005"+
		"p\u0000\u0000Ya\u0005x\u0000\u0000Za\u0005%\u0000\u0000[\\\u0005r\u0000"+
		"\u0000\\]\u0005e\u0000\u0000]a\u0005m\u0000\u0000^_\u0005e\u0000\u0000"+
		"_a\u0005m\u0000\u0000`X\u0001\u0000\u0000\u0000`Z\u0001\u0000\u0000\u0000"+
		"`[\u0001\u0000\u0000\u0000`^\u0001\u0000\u0000\u0000a\u0018\u0001\u0000"+
		"\u0000\u0000bd\u0005-\u0000\u0000cb\u0001\u0000\u0000\u0000cd\u0001\u0000"+
		"\u0000\u0000df\u0001\u0000\u0000\u0000eg\u0007\u0002\u0000\u0000fe\u0001"+
		"\u0000\u0000\u0000gh\u0001\u0000\u0000\u0000hf\u0001\u0000\u0000\u0000"+
		"hi\u0001\u0000\u0000\u0000ip\u0001\u0000\u0000\u0000jl\u0005.\u0000\u0000"+
		"km\u0007\u0002\u0000\u0000lk\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000"+
		"\u0000nl\u0001\u0000\u0000\u0000no\u0001\u0000\u0000\u0000oq\u0001\u0000"+
		"\u0000\u0000pj\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000\u0000q\u001a"+
		"\u0001\u0000\u0000\u0000rv\u0005\"\u0000\u0000su\b\u0003\u0000\u0000t"+
		"s\u0001\u0000\u0000\u0000ux\u0001\u0000\u0000\u0000vt\u0001\u0000\u0000"+
		"\u0000vw\u0001\u0000\u0000\u0000wy\u0001\u0000\u0000\u0000xv\u0001\u0000"+
		"\u0000\u0000y\u0083\u0005\"\u0000\u0000z~\u0005\'\u0000\u0000{}\b\u0004"+
		"\u0000\u0000|{\u0001\u0000\u0000\u0000}\u0080\u0001\u0000\u0000\u0000"+
		"~|\u0001\u0000\u0000\u0000~\u007f\u0001\u0000\u0000\u0000\u007f\u0081"+
		"\u0001\u0000\u0000\u0000\u0080~\u0001\u0000\u0000\u0000\u0081\u0083\u0005"+
		"\'\u0000\u0000\u0082r\u0001\u0000\u0000\u0000\u0082z\u0001\u0000\u0000"+
		"\u0000\u0083\u001c\u0001\u0000\u0000\u0000\u0084\u0088\u0007\u0005\u0000"+
		"\u0000\u0085\u0087\u0007\u0006\u0000\u0000\u0086\u0085\u0001\u0000\u0000"+
		"\u0000\u0087\u008a\u0001\u0000\u0000\u0000\u0088\u0086\u0001\u0000\u0000"+
		"\u0000\u0088\u0089\u0001\u0000\u0000\u0000\u0089\u001e\u0001\u0000\u0000"+
		"\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u0010\u0000%0INTV`chnpv~\u0082"+
		"\u0088\u0002\u0006\u0000\u0000\u0001\n\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}