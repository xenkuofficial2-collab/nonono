package org.mozilla.javascript;

import defpackage.lwH0w;
import defpackage.v9PYFr2V;
import defpackage.xd5R7wH;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.ArrayComprehension;
import org.mozilla.javascript.ast.ArrayComprehensionLoop;
import org.mozilla.javascript.ast.ArrayLiteral;
import org.mozilla.javascript.ast.Assignment;
import org.mozilla.javascript.ast.AstNode;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.BigIntLiteral;
import org.mozilla.javascript.ast.Block;
import org.mozilla.javascript.ast.BreakStatement;
import org.mozilla.javascript.ast.CatchClause;
import org.mozilla.javascript.ast.Comment;
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.EmptyStatement;
import org.mozilla.javascript.ast.ErrorNode;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.ForInLoop;
import org.mozilla.javascript.ast.ForLoop;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
import org.mozilla.javascript.ast.IdeErrorReporter;
import org.mozilla.javascript.ast.IfStatement;
import org.mozilla.javascript.ast.InfixExpression;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.KeywordLiteral;
import org.mozilla.javascript.ast.Label;
import org.mozilla.javascript.ast.LabeledStatement;
import org.mozilla.javascript.ast.LetNode;
import org.mozilla.javascript.ast.Loop;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.NewExpression;
import org.mozilla.javascript.ast.NumberLiteral;
import org.mozilla.javascript.ast.ObjectLiteral;
import org.mozilla.javascript.ast.ObjectProperty;
import org.mozilla.javascript.ast.ParenthesizedExpression;
import org.mozilla.javascript.ast.PropertyGet;
import org.mozilla.javascript.ast.RegExpLiteral;
import org.mozilla.javascript.ast.ReturnStatement;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.StringLiteral;
import org.mozilla.javascript.ast.SwitchCase;
import org.mozilla.javascript.ast.SwitchStatement;
import org.mozilla.javascript.ast.TaggedTemplateLiteral;
import org.mozilla.javascript.ast.TemplateCharacters;
import org.mozilla.javascript.ast.TemplateLiteral;
import org.mozilla.javascript.ast.ThrowStatement;
import org.mozilla.javascript.ast.TryStatement;
import org.mozilla.javascript.ast.UnaryExpression;
import org.mozilla.javascript.ast.UpdateExpression;
import org.mozilla.javascript.ast.VariableDeclaration;
import org.mozilla.javascript.ast.VariableInitializer;
import org.mozilla.javascript.ast.WhileLoop;
import org.mozilla.javascript.ast.WithStatement;
import org.mozilla.javascript.ast.XmlDotQuery;
import org.mozilla.javascript.ast.XmlElemRef;
import org.mozilla.javascript.ast.XmlExpression;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.Yield;

/* loaded from: classes2.dex */
public class Parser {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ARGC_LIMIT = 65536;
    static final int CLEAR_TI_MASK = 65535;
    private static final int GET_ENTRY = 2;
    private static final int METHOD_ENTRY = 8;
    private static final int PROP_ENTRY = 1;
    private static final int SET_ENTRY = 4;
    static final int TI_AFTER_EOL = 65536;
    static final int TI_CHECK_LABEL = 131072;
    boolean calledByCompileFunction;
    CompilerEnvirons compilerEnv;
    private int currentFlaggedToken;
    private Comment currentJsDocComment;
    private LabeledStatement currentLabel;
    Scope currentScope;
    ScriptNode currentScriptOrFn;
    private int currentToken;
    private boolean defaultUseStrictDirective;
    private int endFlags;
    private IdeErrorReporter errorCollector;
    private ErrorReporter errorReporter;
    private boolean inDestructuringAssignment;
    private boolean inForInit;
    protected boolean inUseStrictDirective;
    private Map<String, LabeledStatement> labelSet;
    private List<Jump> loopAndSwitchSet;
    private List<Loop> loopSet;
    protected int nestingOfFunction;
    private boolean parseFinished;
    private int prevNameTokenLineno;
    private int prevNameTokenStart;
    private String prevNameTokenString;
    private List<Comment> scannedComments;
    private char[] sourceChars;
    private String sourceURI;
    private int syntaxErrorCount;
    private TokenStream ts;

    public static class ConditionData {
        AstNode condition;
        int lp;
        int rp;

        private ConditionData() {
            this.lp = -1;
            this.rp = -1;
        }
    }

    public static class ParserException extends RuntimeException {
        private static final long serialVersionUID = 5882582646773765630L;

        private ParserException() {
        }
    }

    public class PerFunctionVariables {
        private Scope savedCurrentScope;
        private ScriptNode savedCurrentScriptOrFn;
        private int savedEndFlags;
        private boolean savedInForInit;
        private Map<String, LabeledStatement> savedLabelSet;
        private List<Jump> savedLoopAndSwitchSet;
        private List<Loop> savedLoopSet;

        public PerFunctionVariables(FunctionNode functionNode) {
            this.savedCurrentScriptOrFn = Parser.this.currentScriptOrFn;
            Parser.this.currentScriptOrFn = functionNode;
            this.savedCurrentScope = Parser.this.currentScope;
            Parser.this.currentScope = functionNode;
            this.savedLabelSet = Parser.this.labelSet;
            Parser.this.labelSet = null;
            this.savedLoopSet = Parser.this.loopSet;
            Parser.this.loopSet = null;
            this.savedLoopAndSwitchSet = Parser.this.loopAndSwitchSet;
            Parser.this.loopAndSwitchSet = null;
            this.savedEndFlags = Parser.this.endFlags;
            Parser.this.endFlags = 0;
            this.savedInForInit = Parser.this.inForInit;
            Parser.this.inForInit = Parser.$assertionsDisabled;
        }

        public void restore() {
            Parser parser = Parser.this;
            parser.currentScriptOrFn = this.savedCurrentScriptOrFn;
            parser.currentScope = this.savedCurrentScope;
            parser.labelSet = this.savedLabelSet;
            Parser.this.loopSet = this.savedLoopSet;
            Parser.this.loopAndSwitchSet = this.savedLoopAndSwitchSet;
            Parser.this.endFlags = this.savedEndFlags;
            Parser.this.inForInit = this.savedInForInit;
        }
    }

    public Parser(CompilerEnvirons compilerEnvirons, ErrorReporter errorReporter) {
        this.currentFlaggedToken = 0;
        this.prevNameTokenString = "";
        this.compilerEnv = compilerEnvirons;
        this.errorReporter = errorReporter;
        if (errorReporter instanceof IdeErrorReporter) {
            this.errorCollector = (IdeErrorReporter) errorReporter;
        }
    }

    private AstNode addExpr() {
        AstNode mulExpr = mulExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 21 && peekToken != 22) {
                return mulExpr;
            }
            consumeToken();
            mulExpr = new InfixExpression(peekToken, mulExpr, mulExpr(), i);
        }
    }

    private AstNode andExpr() {
        AstNode bitOrExpr = bitOrExpr();
        if (!matchToken(Token.AND, true)) {
            return bitOrExpr;
        }
        return new InfixExpression(Token.AND, bitOrExpr, andExpr(), this.ts.tokenBeg);
    }

    /* JADX WARN: Finally extract failed */
    private List<AstNode> argumentList() {
        if (matchToken(91, true)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        boolean z = this.inForInit;
        this.inForInit = $assertionsDisabled;
        do {
            try {
                if (peekToken() == 91) {
                    break;
                }
                if (peekToken() == 73) {
                    reportError("msg.yield.parenthesized");
                }
                AstNode assignExpr = assignExpr();
                if (peekToken() == 123) {
                    try {
                        arrayList.add(generatorExpression(assignExpr, 0, true));
                    } catch (IOException unused) {
                    }
                } else {
                    arrayList.add(assignExpr);
                }
            } catch (Throwable th) {
                this.inForInit = z;
                throw th;
            }
        } while (matchToken(92, true));
        this.inForInit = z;
        mustMatchToken(91, "msg.no.paren.arg", true);
        return arrayList;
    }

    private AstNode arrayComprehension(AstNode astNode, int i) {
        int i2;
        ConditionData conditionData;
        ArrayList arrayList = new ArrayList();
        while (peekToken() == 123) {
            arrayList.add(arrayComprehensionLoop());
        }
        if (peekToken() == 116) {
            consumeToken();
            i2 = this.ts.tokenBeg - i;
            conditionData = condition();
        } else {
            i2 = -1;
            conditionData = null;
        }
        mustMatchToken(87, "msg.no.bracket.arg", true);
        ArrayComprehension arrayComprehension = new ArrayComprehension(i, this.ts.tokenEnd - i);
        arrayComprehension.setResult(astNode);
        arrayComprehension.setLoops(arrayList);
        if (conditionData != null) {
            arrayComprehension.setIfPosition(i2);
            arrayComprehension.setFilter(conditionData.condition);
            arrayComprehension.setFilterLp(conditionData.lp - i);
            arrayComprehension.setFilterRp(conditionData.rp - i);
        }
        return arrayComprehension;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:12:0x003e, B:14:0x0046, B:15:0x004d, B:21:0x005b, B:22:0x0071, B:24:0x0077, B:25:0x0082, B:30:0x00b1, B:32:0x00b8, B:34:0x00c6, B:35:0x00cd, B:38:0x00e5, B:45:0x008e, B:46:0x0095, B:49:0x00a5, B:50:0x00aa, B:51:0x0062, B:52:0x006a, B:54:0x003a), top: B:5:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:12:0x003e, B:14:0x0046, B:15:0x004d, B:21:0x005b, B:22:0x0071, B:24:0x0077, B:25:0x0082, B:30:0x00b1, B:32:0x00b8, B:34:0x00c6, B:35:0x00cd, B:38:0x00e5, B:45:0x008e, B:46:0x0095, B:49:0x00a5, B:50:0x00aa, B:51:0x0062, B:52:0x006a, B:54:0x003a), top: B:5:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:12:0x003e, B:14:0x0046, B:15:0x004d, B:21:0x005b, B:22:0x0071, B:24:0x0077, B:25:0x0082, B:30:0x00b1, B:32:0x00b8, B:34:0x00c6, B:35:0x00cd, B:38:0x00e5, B:45:0x008e, B:46:0x0095, B:49:0x00a5, B:50:0x00aa, B:51:0x0062, B:52:0x006a, B:54:0x003a), top: B:5:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095 A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:12:0x003e, B:14:0x0046, B:15:0x004d, B:21:0x005b, B:22:0x0071, B:24:0x0077, B:25:0x0082, B:30:0x00b1, B:32:0x00b8, B:34:0x00c6, B:35:0x00cd, B:38:0x00e5, B:45:0x008e, B:46:0x0095, B:49:0x00a5, B:50:0x00aa, B:51:0x0062, B:52:0x006a, B:54:0x003a), top: B:5:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006a A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:6:0x001a, B:9:0x0023, B:11:0x0031, B:12:0x003e, B:14:0x0046, B:15:0x004d, B:21:0x005b, B:22:0x0071, B:24:0x0077, B:25:0x0082, B:30:0x00b1, B:32:0x00b8, B:34:0x00c6, B:35:0x00cd, B:38:0x00e5, B:45:0x008e, B:46:0x0095, B:49:0x00a5, B:50:0x00aa, B:51:0x0062, B:52:0x006a, B:54:0x003a), top: B:5:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ArrayComprehensionLoop arrayComprehensionLoop() {
        int i;
        int peekToken;
        AstNode createNameNode;
        int nextToken;
        int i2;
        boolean z;
        if (nextToken() != 123) {
            codeBug();
        }
        int i3 = this.ts.tokenBeg;
        ArrayComprehensionLoop arrayComprehensionLoop = new ArrayComprehensionLoop(i3);
        pushScope(arrayComprehensionLoop);
        boolean z2 = true;
        try {
            if (matchToken(39, true)) {
                if (this.ts.getString().equals("each")) {
                    i = this.ts.tokenBeg - i3;
                    int i4 = !mustMatchToken(90, "msg.no.paren.for", true) ? this.ts.tokenBeg - i3 : -1;
                    peekToken = peekToken();
                    if (peekToken != 39) {
                        consumeToken();
                        createNameNode = createNameNode();
                    } else if (peekToken == 86 || peekToken == 88) {
                        createNameNode = destructuringPrimaryExpr();
                        markDestructuring(createNameNode);
                    } else {
                        reportError("msg.bad.var");
                        createNameNode = null;
                    }
                    if (createNameNode.getType() == 39) {
                        defineSymbol(Token.LET, this.ts.getString(), true);
                    }
                    nextToken = nextToken();
                    if (nextToken == 39) {
                        if (nextToken == 52) {
                            i2 = this.ts.tokenBeg - i3;
                            z = false;
                            AstNode expr = expr($assertionsDisabled);
                            int i5 = !mustMatchToken(91, "msg.no.paren.for.ctrl", true) ? this.ts.tokenBeg - i3 : -1;
                            arrayComprehensionLoop.setLength(this.ts.tokenEnd - i3);
                            arrayComprehensionLoop.setIterator(createNameNode);
                            arrayComprehensionLoop.setIteratedObject(expr);
                            arrayComprehensionLoop.setInPosition(i2);
                            arrayComprehensionLoop.setEachPosition(i);
                            if (i != -1) {
                                z2 = false;
                            }
                            arrayComprehensionLoop.setIsForEach(z2);
                            arrayComprehensionLoop.setParens(i4, i5);
                            arrayComprehensionLoop.setIsForOf(z);
                            popScope();
                            return arrayComprehensionLoop;
                        }
                    } else if ("of".equals(this.ts.getString())) {
                        if (i != -1) {
                            reportError("msg.invalid.for.each");
                        }
                        i2 = this.ts.tokenBeg - i3;
                        z = true;
                        AstNode expr2 = expr($assertionsDisabled);
                        if (!mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
                        }
                        arrayComprehensionLoop.setLength(this.ts.tokenEnd - i3);
                        arrayComprehensionLoop.setIterator(createNameNode);
                        arrayComprehensionLoop.setIteratedObject(expr2);
                        arrayComprehensionLoop.setInPosition(i2);
                        arrayComprehensionLoop.setEachPosition(i);
                        if (i != -1) {
                        }
                        arrayComprehensionLoop.setIsForEach(z2);
                        arrayComprehensionLoop.setParens(i4, i5);
                        arrayComprehensionLoop.setIsForOf(z);
                        popScope();
                        return arrayComprehensionLoop;
                    }
                    reportError("msg.in.after.for.name");
                    i2 = -1;
                    z = false;
                    AstNode expr22 = expr($assertionsDisabled);
                    if (!mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
                    }
                    arrayComprehensionLoop.setLength(this.ts.tokenEnd - i3);
                    arrayComprehensionLoop.setIterator(createNameNode);
                    arrayComprehensionLoop.setIteratedObject(expr22);
                    arrayComprehensionLoop.setInPosition(i2);
                    arrayComprehensionLoop.setEachPosition(i);
                    if (i != -1) {
                    }
                    arrayComprehensionLoop.setIsForEach(z2);
                    arrayComprehensionLoop.setParens(i4, i5);
                    arrayComprehensionLoop.setIsForOf(z);
                    popScope();
                    return arrayComprehensionLoop;
                }
                reportError("msg.no.paren.for");
            }
            i = -1;
            if (!mustMatchToken(90, "msg.no.paren.for", true)) {
            }
            peekToken = peekToken();
            if (peekToken != 39) {
            }
            if (createNameNode.getType() == 39) {
            }
            nextToken = nextToken();
            if (nextToken == 39) {
            }
            reportError("msg.in.after.for.name");
            i2 = -1;
            z = false;
            AstNode expr222 = expr($assertionsDisabled);
            if (!mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
            }
            arrayComprehensionLoop.setLength(this.ts.tokenEnd - i3);
            arrayComprehensionLoop.setIterator(createNameNode);
            arrayComprehensionLoop.setIteratedObject(expr222);
            arrayComprehensionLoop.setInPosition(i2);
            arrayComprehensionLoop.setEachPosition(i);
            if (i != -1) {
            }
            arrayComprehensionLoop.setIsForEach(z2);
            arrayComprehensionLoop.setParens(i4, i5);
            arrayComprehensionLoop.setIsForOf(z);
            popScope();
            return arrayComprehensionLoop;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    private AstNode arrayLiteral() {
        if (this.currentToken != 86) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int i2 = tokenStream.tokenEnd;
        ArrayList arrayList = new ArrayList();
        ArrayLiteral arrayLiteral = new ArrayLiteral(i);
        int i3 = 0;
        int i4 = -1;
        int i5 = 0;
        loop0: while (true) {
            int i6 = 1;
            while (true) {
                int peekToken = peekToken();
                if (peekToken == 92) {
                    consumeToken();
                    i4 = this.ts.tokenEnd;
                    if (i6 == 0) {
                        break;
                    }
                    arrayList.add(new EmptyExpression(this.ts.tokenBeg, 1));
                    i5++;
                } else if (peekToken == 165) {
                    consumeToken();
                } else if (peekToken == 87) {
                    consumeToken();
                    i2 = this.ts.tokenEnd;
                    arrayLiteral.setDestructuringLength(arrayList.size() + i6);
                    arrayLiteral.setSkipCount(i5);
                    if (i4 != -1) {
                        warnTrailingComma(i, arrayList, i4);
                    }
                } else {
                    if (peekToken == 123 && i6 == 0 && arrayList.size() == 1) {
                        return arrayComprehension((AstNode) arrayList.get(0), i);
                    }
                    if (peekToken == 0) {
                        reportError("msg.no.bracket.arg");
                        break loop0;
                    }
                    if (i6 == 0) {
                        reportError("msg.no.bracket.arg");
                    }
                    arrayList.add(assignExpr());
                    i4 = -1;
                    i6 = 0;
                }
            }
        }
        int size = arrayList.size();
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            arrayLiteral.addElement((AstNode) obj);
        }
        arrayLiteral.setLength(i2 - i);
        return arrayLiteral;
    }

    private AstNode arrowFunction(AstNode astNode) {
        int i = this.ts.lineno;
        int position = astNode != null ? astNode.getPosition() : -1;
        FunctionNode functionNode = new FunctionNode(position);
        functionNode.setFunctionType(4);
        functionNode.setJsDocNode(getAndResetJsDoc());
        HashMap hashMap = new HashMap();
        Set<String> hashSet = new HashSet<>();
        PerFunctionVariables perFunctionVariables = new PerFunctionVariables(functionNode);
        try {
            if (astNode instanceof ParenthesizedExpression) {
                functionNode.setParens(0, astNode.getLength());
                if (astNode.getIntProp(29, 0) == 1) {
                    functionNode.putIntProp(29, 1);
                }
                AstNode expression = ((ParenthesizedExpression) astNode).getExpression();
                if (!(expression instanceof EmptyExpression)) {
                    arrowFunctionParams(functionNode, expression, hashMap, hashSet);
                }
            } else {
                arrowFunctionParams(functionNode, astNode, hashMap, hashSet);
            }
            if (!hashMap.isEmpty()) {
                Node node = new Node(92);
                for (Map.Entry entry : hashMap.entrySet()) {
                    node.addChildToBack(createDestructuringAssignment(Token.VAR, (Node) entry.getValue(), createName((String) entry.getKey())));
                }
                functionNode.putProp(23, node);
            }
            functionNode.setBody(parseFunctionBody(4, functionNode));
            functionNode.setEncodedSourceBounds(position, this.ts.tokenEnd);
            functionNode.setLength(this.ts.tokenEnd - position);
            perFunctionVariables.restore();
            if (functionNode.isGenerator()) {
                reportError("msg.arrowfunction.generator");
                return makeErrorNode();
            }
            functionNode.setSourceName(this.sourceURI);
            functionNode.setBaseLineno(i);
            functionNode.setEndLineno(this.ts.lineno);
            return functionNode;
        } catch (Throwable th) {
            perFunctionVariables.restore();
            throw th;
        }
    }

    private void arrowFunctionParams(FunctionNode functionNode, AstNode astNode, Map<String, Node> map, Set<String> set) {
        if ((astNode instanceof ArrayLiteral) || (astNode instanceof ObjectLiteral)) {
            markDestructuring(astNode);
            functionNode.addParam(astNode);
            String nextTempName = this.currentScriptOrFn.getNextTempName();
            defineSymbol(90, nextTempName, $assertionsDisabled);
            map.put(nextTempName, astNode);
            return;
        }
        if ((astNode instanceof InfixExpression) && astNode.getType() == 92) {
            InfixExpression infixExpression = (InfixExpression) astNode;
            arrowFunctionParams(functionNode, infixExpression.getLeft(), map, set);
            arrowFunctionParams(functionNode, infixExpression.getRight(), map, set);
            return;
        }
        if (!(astNode instanceof Name)) {
            reportError("msg.no.parm", astNode.getPosition(), astNode.getLength());
            functionNode.addParam(makeErrorNode());
            return;
        }
        functionNode.addParam(astNode);
        String identifier = ((Name) astNode).getIdentifier();
        defineSymbol(90, identifier);
        if (this.inUseStrictDirective) {
            if ("eval".equals(identifier) || "arguments".equals(identifier)) {
                reportError("msg.bad.id.strict", identifier);
            }
            if (set.contains(identifier)) {
                addError("msg.dup.param.strict", identifier);
            }
            set.add(identifier);
        }
    }

    private AstNode assignExpr() {
        int peekToken = peekToken();
        boolean z = true;
        if (peekToken == 73) {
            return returnOrYield(peekToken, true);
        }
        AstNode condExpr = condExpr();
        int peekTokenOrEOL = peekTokenOrEOL();
        if (peekTokenOrEOL == 1) {
            peekTokenOrEOL = peekToken();
        } else {
            z = $assertionsDisabled;
        }
        if (93 > peekTokenOrEOL || peekTokenOrEOL > 105) {
            if (peekTokenOrEOL == 85) {
                if (this.currentJsDocComment != null) {
                    condExpr.setJsDocNode(getAndResetJsDoc());
                    return condExpr;
                }
            } else if (!z && peekTokenOrEOL == 168) {
                consumeToken();
                return arrowFunction(condExpr);
            }
            return condExpr;
        }
        if (this.inDestructuringAssignment) {
            reportError("msg.destruct.default.vals");
        }
        consumeToken();
        Comment andResetJsDoc = getAndResetJsDoc();
        markDestructuring(condExpr);
        Assignment assignment = new Assignment(peekTokenOrEOL, condExpr, assignExpr(), this.ts.tokenBeg);
        if (andResetJsDoc != null) {
            assignment.setJsDocNode(andResetJsDoc);
        }
        return assignment;
    }

    private AstNode attributeAccess() {
        int nextToken = nextToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        if (nextToken == 23) {
            saveNameTokenData(i, "*", tokenStream.lineno);
            return propertyName(i, 0);
        }
        if (nextToken == 39) {
            return propertyName(i, 0);
        }
        if (nextToken == 86) {
            return xmlElemRef(i, null, -1);
        }
        reportError("msg.no.name.after.xmlAttr");
        return makeErrorNode();
    }

    private void autoInsertSemicolon(AstNode astNode) {
        int peekFlaggedToken = peekFlaggedToken();
        int position = astNode.getPosition();
        int i = CLEAR_TI_MASK & peekFlaggedToken;
        if (i != -1 && i != 0) {
            if (i == 85) {
                consumeToken();
                astNode.setLength(this.ts.tokenEnd - position);
                return;
            } else if (i != 89) {
                if ((peekFlaggedToken & 65536) == 0) {
                    reportError("msg.no.semi.stmt");
                    return;
                } else {
                    warnMissingSemi(position, nodeEnd(astNode));
                    return;
                }
            }
        }
        warnMissingSemi(position, Math.max(position + 1, nodeEnd(astNode)));
    }

    private AstNode bitAndExpr() {
        AstNode eqExpr = eqExpr();
        while (matchToken(11, true)) {
            eqExpr = new InfixExpression(11, eqExpr, eqExpr(), this.ts.tokenBeg);
        }
        return eqExpr;
    }

    private AstNode bitOrExpr() {
        AstNode bitXorExpr = bitXorExpr();
        while (matchToken(9, true)) {
            bitXorExpr = new InfixExpression(9, bitXorExpr, bitXorExpr(), this.ts.tokenBeg);
        }
        return bitXorExpr;
    }

    private AstNode bitXorExpr() {
        AstNode bitAndExpr = bitAndExpr();
        while (matchToken(10, true)) {
            bitAndExpr = new InfixExpression(10, bitAndExpr, bitAndExpr(), this.ts.tokenBeg);
        }
        return bitAndExpr;
    }

    private AstNode block() {
        if (this.currentToken != 88) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        Scope scope = new Scope(i);
        scope.setLineno(this.ts.lineno);
        pushScope(scope);
        try {
            statements(scope);
            mustMatchToken(89, "msg.no.brace.block", true);
            scope.setLength(this.ts.tokenEnd - i);
            return scope;
        } finally {
            popScope();
        }
    }

    private BreakStatement breakStatement() {
        int i;
        Name name;
        if (this.currentToken != 124) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.tokenEnd;
        if (peekTokenOrEOL() == 39) {
            name = createNameNode();
            i = getNodeEnd(name);
        } else {
            i = i4;
            name = null;
        }
        LabeledStatement matchJumpLabelName = matchJumpLabelName();
        Jump firstLabel = matchJumpLabelName != null ? matchJumpLabelName.getFirstLabel() : null;
        if (firstLabel == null && name == null) {
            List<Jump> list = this.loopAndSwitchSet;
            if (list == null || list.size() == 0) {
                reportError("msg.bad.break", i3, i - i3);
            } else {
                firstLabel = this.loopAndSwitchSet.get(r7.size() - 1);
            }
        }
        BreakStatement breakStatement = new BreakStatement(i3, i - i3);
        breakStatement.setBreakLabel(name);
        if (firstLabel != null) {
            breakStatement.setBreakTarget(firstLabel);
        }
        breakStatement.setLineno(i2);
        return breakStatement;
    }

    private void checkBadIncDec(UpdateExpression updateExpression) {
        int type = removeParens(updateExpression.getOperand()).getType();
        if (type == 39 || type == 33 || type == 36 || type == 68 || type == 38) {
            return;
        }
        reportError(updateExpression.getType() == 110 ? "msg.bad.incr" : "msg.bad.decr");
    }

    private void checkCallRequiresActivation(AstNode astNode) {
        if ((astNode.getType() == 39 && "eval".equals(((Name) astNode).getIdentifier())) || (astNode.getType() == 33 && "eval".equals(((PropertyGet) astNode).getProperty().getIdentifier()))) {
            setRequiresActivation();
        }
    }

    private RuntimeException codeBug() {
        throw Kit.codeBug("ts.cursor=" + this.ts.cursor + ", ts.tokenBeg=" + this.ts.tokenBeg + ", currentToken=" + this.currentToken);
    }

    private AstNode condExpr() {
        AstNode orExpr = orExpr();
        if (!matchToken(Token.HOOK, true)) {
            return orExpr;
        }
        TokenStream tokenStream = this.ts;
        int i = tokenStream.lineno;
        int i2 = tokenStream.tokenBeg;
        boolean z = this.inForInit;
        this.inForInit = $assertionsDisabled;
        try {
            AstNode assignExpr = assignExpr();
            this.inForInit = z;
            int i3 = mustMatchToken(Token.COLON, "msg.no.colon.cond", true) ? this.ts.tokenBeg : -1;
            AstNode assignExpr2 = assignExpr();
            int position = orExpr.getPosition();
            ConditionalExpression conditionalExpression = new ConditionalExpression(position, getNodeEnd(assignExpr2) - position);
            conditionalExpression.setLineno(i);
            conditionalExpression.setTestExpression(orExpr);
            conditionalExpression.setTrueExpression(assignExpr);
            conditionalExpression.setFalseExpression(assignExpr2);
            conditionalExpression.setQuestionMarkPosition(i2 - position);
            conditionalExpression.setColonPosition(i3 - position);
            return conditionalExpression;
        } catch (Throwable th) {
            this.inForInit = z;
            throw th;
        }
    }

    private ConditionData condition() {
        ConditionData conditionData = new ConditionData();
        if (mustMatchToken(90, "msg.no.paren.cond", true)) {
            conditionData.lp = this.ts.tokenBeg;
        }
        conditionData.condition = expr($assertionsDisabled);
        if (mustMatchToken(91, "msg.no.paren.after.cond", true)) {
            conditionData.rp = this.ts.tokenBeg;
        }
        AstNode astNode = conditionData.condition;
        if (astNode instanceof Assignment) {
            addStrictWarning("msg.equal.as.assign", "", astNode.getPosition(), conditionData.condition.getLength());
        }
        return conditionData;
    }

    private void consumeToken() {
        this.currentFlaggedToken = 0;
    }

    private ContinueStatement continueStatement() {
        int i;
        Name name;
        if (this.currentToken != 125) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.tokenEnd;
        Loop loop = null;
        if (peekTokenOrEOL() == 39) {
            name = createNameNode();
            i = getNodeEnd(name);
        } else {
            i = i4;
            name = null;
        }
        LabeledStatement matchJumpLabelName = matchJumpLabelName();
        if (matchJumpLabelName == null && name == null) {
            List<Loop> list = this.loopSet;
            if (list == null || list.size() == 0) {
                reportError("msg.continue.outside");
            } else {
                loop = this.loopSet.get(r8.size() - 1);
            }
        } else {
            if (matchJumpLabelName == null || !(matchJumpLabelName.getStatement() instanceof Loop)) {
                reportError("msg.continue.nonloop", i3, i - i3);
            }
            if (matchJumpLabelName != null) {
                loop = (Loop) matchJumpLabelName.getStatement();
            }
        }
        ContinueStatement continueStatement = new ContinueStatement(i3, i - i3);
        if (loop != null) {
            continueStatement.setTarget(loop);
        }
        continueStatement.setLabel(name);
        continueStatement.setLineno(i2);
        return continueStatement;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Name createNameNode(boolean z, int i) {
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        String string = tokenStream.getString();
        int i3 = this.ts.lineno;
        String str = "";
        if (!"".equals(this.prevNameTokenString)) {
            i2 = this.prevNameTokenStart;
            string = this.prevNameTokenString;
            i3 = this.prevNameTokenLineno;
            this.prevNameTokenStart = 0;
            this.prevNameTokenString = "";
            this.prevNameTokenLineno = 0;
        }
        if (string == null) {
            if (!this.compilerEnv.isIdeMode()) {
                codeBug();
            }
            Name name = new Name(i2, str);
            name.setLineno(i3);
            if (z) {
                checkActivationName(str, i);
            }
            return name;
        }
        str = string;
        Name name2 = new Name(i2, str);
        name2.setLineno(i3);
        if (z) {
        }
        return name2;
    }

    private AstNode createNumericLiteral(int i, boolean z) {
        String string = this.ts.getString();
        if (this.inUseStrictDirective && this.ts.isNumericOldOctal() && (this.compilerEnv.getLanguageVersion() >= 200 || !z)) {
            if (i == 83) {
                reportError("msg.no.old.octal.bigint");
            } else {
                reportError("msg.no.old.octal.strict");
            }
        }
        if (this.compilerEnv.getLanguageVersion() >= 200 || !z) {
            if (this.ts.isNumericBinary()) {
                string = lwH0w.ETXmI("0b", string);
            } else if (this.ts.isNumericOldOctal()) {
                string = lwH0w.ETXmI("0", string);
            } else if (this.ts.isNumericOctal()) {
                string = lwH0w.ETXmI("0o", string);
            } else if (this.ts.isNumericHex()) {
                string = lwH0w.ETXmI("0x", string);
            }
        }
        if (i == 83) {
            return new BigIntLiteral(this.ts.tokenBeg, v9PYFr2V.AAWjF6fH(string, "n"), this.ts.getBigInt());
        }
        TokenStream tokenStream = this.ts;
        return new NumberLiteral(tokenStream.tokenBeg, string, tokenStream.getNumber());
    }

    private StringLiteral createStringLiteral() {
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        StringLiteral stringLiteral = new StringLiteral(i, tokenStream.tokenEnd - i);
        stringLiteral.setLineno(this.ts.lineno);
        stringLiteral.setValue(this.ts.getString());
        stringLiteral.setQuoteCharacter(this.ts.getQuoteChar());
        return stringLiteral;
    }

    private TemplateCharacters createTemplateLiteralCharacters(int i) {
        TemplateCharacters templateCharacters = new TemplateCharacters(i, (this.ts.tokenEnd - i) - 1);
        templateCharacters.setValue(this.ts.getString());
        templateCharacters.setRawValue(this.ts.getRawString());
        return templateCharacters;
    }

    private AstNode defaultXmlNamespace() {
        if (this.currentToken != 120) {
            codeBug();
        }
        consumeToken();
        mustHaveXML();
        setRequiresActivation();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.lineno;
        int i2 = tokenStream.tokenBeg;
        if (!matchToken(39, true) || !"xml".equals(this.ts.getString())) {
            reportError("msg.bad.namespace");
        }
        if (!matchToken(39, true) || !"namespace".equals(this.ts.getString())) {
            reportError("msg.bad.namespace");
        }
        if (!matchToken(93, true)) {
            reportError("msg.bad.namespace");
        }
        AstNode expr = expr($assertionsDisabled);
        UnaryExpression unaryExpression = new UnaryExpression(i2, getNodeEnd(expr) - i2);
        unaryExpression.setOperator(76);
        unaryExpression.setOperand(expr);
        unaryExpression.setLineno(i);
        return new ExpressionStatement((AstNode) unaryExpression, true);
    }

    private AstNode destructuringPrimaryExpr() {
        try {
            this.inDestructuringAssignment = true;
            return primaryExpr();
        } finally {
            this.inDestructuringAssignment = $assertionsDisabled;
        }
    }

    private DoLoop doLoop() {
        if (this.currentToken != 122) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        DoLoop doLoop = new DoLoop(i);
        doLoop.setLineno(this.ts.lineno);
        enterLoop(doLoop);
        try {
            AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(doLoop);
            mustMatchToken(Token.WHILE, "msg.no.while.do", true);
            doLoop.setWhilePosition(this.ts.tokenBeg - i);
            ConditionData condition = condition();
            doLoop.setCondition(condition.condition);
            doLoop.setParens(condition.lp - i, condition.rp - i);
            int nodeEnd = getNodeEnd(nextStatementAfterInlineComments);
            restoreRelativeLoopPosition(doLoop);
            doLoop.setBody(nextStatementAfterInlineComments);
            exitLoop();
            if (matchToken(85, true)) {
                nodeEnd = this.ts.tokenEnd;
            }
            doLoop.setLength(nodeEnd - i);
            return doLoop;
        } catch (Throwable th) {
            exitLoop();
            throw th;
        }
    }

    private void enterLoop(Loop loop) {
        if (this.loopSet == null) {
            this.loopSet = new ArrayList();
        }
        this.loopSet.add(loop);
        if (this.loopAndSwitchSet == null) {
            this.loopAndSwitchSet = new ArrayList();
        }
        this.loopAndSwitchSet.add(loop);
        pushScope(loop);
        LabeledStatement labeledStatement = this.currentLabel;
        if (labeledStatement != null) {
            labeledStatement.setStatement(loop);
            this.currentLabel.getFirstLabel().setLoop(loop);
            loop.setRelative(-this.currentLabel.getPosition());
        }
    }

    private void enterSwitch(SwitchStatement switchStatement) {
        if (this.loopAndSwitchSet == null) {
            this.loopAndSwitchSet = new ArrayList();
        }
        this.loopAndSwitchSet.add(switchStatement);
    }

    private AstNode eqExpr() {
        AstNode relExpr = relExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 12 && peekToken != 13 && peekToken != 46 && peekToken != 47) {
                return relExpr;
            }
            consumeToken();
            if (this.compilerEnv.getLanguageVersion() == 120) {
                if (peekToken == 12) {
                    peekToken = 46;
                } else if (peekToken == 13) {
                    peekToken = 47;
                }
            }
            relExpr = new InfixExpression(peekToken, relExpr, relExpr(), i);
        }
    }

    private void exitLoop() {
        this.loopSet.remove(r0.size() - 1);
        this.loopAndSwitchSet.remove(r0.size() - 1);
        popScope();
    }

    private void exitSwitch() {
        this.loopAndSwitchSet.remove(r1.size() - 1);
    }

    private AstNode expExpr() {
        AstNode unaryExpr = unaryExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 75) {
                return unaryExpr;
            }
            if (unaryExpr instanceof UnaryExpression) {
                reportError("msg.no.unary.expr.on.left.exp", AstNode.operatorToString(unaryExpr.getType()));
                return makeErrorNode();
            }
            consumeToken();
            unaryExpr = new InfixExpression(peekToken, unaryExpr, expExpr(), i);
        }
    }

    private AstNode expr(boolean z) {
        AstNode assignExpr = assignExpr();
        int position = assignExpr.getPosition();
        while (matchToken(92, true)) {
            int i = this.ts.tokenBeg;
            if (this.compilerEnv.isStrictMode() && !assignExpr.hasSideEffects()) {
                addStrictWarning("msg.no.side.effects", "", position, nodeEnd(assignExpr) - position);
            }
            if (peekToken() == 73) {
                reportError("msg.yield.parenthesized");
            }
            if (z && peekToken() == 91) {
                assignExpr.putIntProp(29, 1);
                return assignExpr;
            }
            assignExpr = new InfixExpression(92, assignExpr, assignExpr(), i);
        }
        return assignExpr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:12:0x0045, B:14:0x004d, B:15:0x0054, B:17:0x0067, B:18:0x00ee, B:20:0x00f6, B:24:0x0102, B:25:0x0148, B:28:0x0165, B:37:0x0177, B:38:0x017a, B:39:0x0111, B:41:0x011a, B:43:0x0127, B:46:0x0130, B:47:0x0135, B:49:0x0079, B:51:0x0083, B:53:0x0089, B:55:0x0097, B:56:0x00a7, B:58:0x00b4, B:59:0x00c9, B:61:0x00d8, B:63:0x00e9, B:64:0x00c5, B:66:0x0040, B:27:0x0153), top: B:5:0x001f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:12:0x0045, B:14:0x004d, B:15:0x0054, B:17:0x0067, B:18:0x00ee, B:20:0x00f6, B:24:0x0102, B:25:0x0148, B:28:0x0165, B:37:0x0177, B:38:0x017a, B:39:0x0111, B:41:0x011a, B:43:0x0127, B:46:0x0130, B:47:0x0135, B:49:0x0079, B:51:0x0083, B:53:0x0089, B:55:0x0097, B:56:0x00a7, B:58:0x00b4, B:59:0x00c9, B:61:0x00d8, B:63:0x00e9, B:64:0x00c5, B:66:0x0040, B:27:0x0153), top: B:5:0x001f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f6 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:12:0x0045, B:14:0x004d, B:15:0x0054, B:17:0x0067, B:18:0x00ee, B:20:0x00f6, B:24:0x0102, B:25:0x0148, B:28:0x0165, B:37:0x0177, B:38:0x017a, B:39:0x0111, B:41:0x011a, B:43:0x0127, B:46:0x0130, B:47:0x0135, B:49:0x0079, B:51:0x0083, B:53:0x0089, B:55:0x0097, B:56:0x00a7, B:58:0x00b4, B:59:0x00c9, B:61:0x00d8, B:63:0x00e9, B:64:0x00c5, B:66:0x0040, B:27:0x0153), top: B:5:0x001f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0079 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x001f, B:9:0x0028, B:11:0x0036, B:12:0x0045, B:14:0x004d, B:15:0x0054, B:17:0x0067, B:18:0x00ee, B:20:0x00f6, B:24:0x0102, B:25:0x0148, B:28:0x0165, B:37:0x0177, B:38:0x017a, B:39:0x0111, B:41:0x011a, B:43:0x0127, B:46:0x0130, B:47:0x0135, B:49:0x0079, B:51:0x0083, B:53:0x0089, B:55:0x0097, B:56:0x00a7, B:58:0x00b4, B:59:0x00c9, B:61:0x00d8, B:63:0x00e9, B:64:0x00c5, B:66:0x0040, B:27:0x0153), top: B:5:0x001f, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Loop forLoop() {
        boolean z;
        int i;
        AstNode forLoopInit;
        AstNode expr;
        AstNode expr2;
        boolean z2;
        AstNode astNode;
        AstNode astNode2;
        int i2;
        ForInLoop forInLoop;
        if (this.currentToken != 123) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.lineno;
        Scope scope = new Scope();
        pushScope(scope);
        try {
            boolean matchToken = matchToken(39, true);
            boolean z3 = $assertionsDisabled;
            try {
                if (matchToken) {
                    if ("each".equals(this.ts.getString())) {
                        i = this.ts.tokenBeg - i3;
                        z = true;
                        int i5 = !mustMatchToken(90, "msg.no.paren.for", true) ? this.ts.tokenBeg - i3 : -1;
                        forLoopInit = forLoopInit(peekToken());
                        if (!matchToken(52, true)) {
                            i2 = this.ts.tokenBeg - i3;
                            markDestructuring(forLoopInit);
                            astNode = null;
                            astNode2 = expr($assertionsDisabled);
                            z2 = false;
                            z3 = true;
                        } else if (this.compilerEnv.getLanguageVersion() >= 200 && matchToken(39, true) && "of".equals(this.ts.getString())) {
                            i2 = this.ts.tokenBeg - i3;
                            markDestructuring(forLoopInit);
                            astNode = null;
                            astNode2 = expr($assertionsDisabled);
                            z2 = true;
                        } else {
                            mustMatchToken(85, "msg.no.semi.for", true);
                            if (peekToken() == 85) {
                                expr = new EmptyExpression(this.ts.tokenBeg, 1);
                                expr.setLineno(this.ts.lineno);
                            } else {
                                expr = expr($assertionsDisabled);
                            }
                            mustMatchToken(85, "msg.no.semi.for.cond", true);
                            int i6 = this.ts.tokenEnd;
                            if (peekToken() == 91) {
                                expr2 = new EmptyExpression(i6, 1);
                                expr2.setLineno(this.ts.lineno);
                            } else {
                                expr2 = expr($assertionsDisabled);
                            }
                            z2 = false;
                            astNode = expr2;
                            astNode2 = expr;
                            i2 = -1;
                        }
                        int i7 = !mustMatchToken(91, "msg.no.paren.for.ctrl", true) ? this.ts.tokenBeg - i3 : -1;
                        if (!z3 && !z2) {
                            ForLoop forLoop = new ForLoop(i3);
                            forLoop.setInitializer(forLoopInit);
                            forLoop.setCondition(astNode2);
                            forLoop.setIncrement(astNode);
                            forInLoop = forLoop;
                            this.currentScope.replaceWith(forInLoop);
                            popScope();
                            enterLoop(forInLoop);
                            AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(forInLoop);
                            forInLoop.setLength(getNodeEnd(nextStatementAfterInlineComments) - i3);
                            restoreRelativeLoopPosition(forInLoop);
                            forInLoop.setBody(nextStatementAfterInlineComments);
                            if (this.currentScope == scope) {
                                popScope();
                            }
                            forInLoop.setParens(i5, i7);
                            forInLoop.setLineno(i4);
                            return forInLoop;
                        }
                        ForInLoop forInLoop2 = new ForInLoop(i3);
                        if ((forLoopInit instanceof VariableDeclaration) && ((VariableDeclaration) forLoopInit).getVariables().size() > 1) {
                            reportError("msg.mult.index");
                        }
                        if (z2 && z) {
                            reportError("msg.invalid.for.each");
                        }
                        forInLoop2.setIterator(forLoopInit);
                        forInLoop2.setIteratedObject(astNode2);
                        forInLoop2.setInPosition(i2);
                        forInLoop2.setIsForEach(z);
                        forInLoop2.setEachPosition(i);
                        forInLoop2.setIsForOf(z2);
                        forInLoop = forInLoop2;
                        this.currentScope.replaceWith(forInLoop);
                        popScope();
                        enterLoop(forInLoop);
                        AstNode nextStatementAfterInlineComments2 = getNextStatementAfterInlineComments(forInLoop);
                        forInLoop.setLength(getNodeEnd(nextStatementAfterInlineComments2) - i3);
                        restoreRelativeLoopPosition(forInLoop);
                        forInLoop.setBody(nextStatementAfterInlineComments2);
                        if (this.currentScope == scope) {
                        }
                        forInLoop.setParens(i5, i7);
                        forInLoop.setLineno(i4);
                        return forInLoop;
                    }
                    reportError("msg.no.paren.for");
                }
                if (!z3) {
                    ForLoop forLoop2 = new ForLoop(i3);
                    forLoop2.setInitializer(forLoopInit);
                    forLoop2.setCondition(astNode2);
                    forLoop2.setIncrement(astNode);
                    forInLoop = forLoop2;
                    this.currentScope.replaceWith(forInLoop);
                    popScope();
                    enterLoop(forInLoop);
                    AstNode nextStatementAfterInlineComments22 = getNextStatementAfterInlineComments(forInLoop);
                    forInLoop.setLength(getNodeEnd(nextStatementAfterInlineComments22) - i3);
                    restoreRelativeLoopPosition(forInLoop);
                    forInLoop.setBody(nextStatementAfterInlineComments22);
                    if (this.currentScope == scope) {
                    }
                    forInLoop.setParens(i5, i7);
                    forInLoop.setLineno(i4);
                    return forInLoop;
                }
                AstNode nextStatementAfterInlineComments222 = getNextStatementAfterInlineComments(forInLoop);
                forInLoop.setLength(getNodeEnd(nextStatementAfterInlineComments222) - i3);
                restoreRelativeLoopPosition(forInLoop);
                forInLoop.setBody(nextStatementAfterInlineComments222);
                if (this.currentScope == scope) {
                }
                forInLoop.setParens(i5, i7);
                forInLoop.setLineno(i4);
                return forInLoop;
            } finally {
                exitLoop();
            }
            z = false;
            i = -1;
            if (!mustMatchToken(90, "msg.no.paren.for", true)) {
            }
            forLoopInit = forLoopInit(peekToken());
            if (!matchToken(52, true)) {
            }
            if (!mustMatchToken(91, "msg.no.paren.for.ctrl", true)) {
            }
            ForInLoop forInLoop22 = new ForInLoop(i3);
            if (forLoopInit instanceof VariableDeclaration) {
                reportError("msg.mult.index");
            }
            if (z2) {
                reportError("msg.invalid.for.each");
            }
            forInLoop22.setIterator(forLoopInit);
            forInLoop22.setIteratedObject(astNode2);
            forInLoop22.setInPosition(i2);
            forInLoop22.setIsForEach(z);
            forInLoop22.setEachPosition(i);
            forInLoop22.setIsForOf(z2);
            forInLoop = forInLoop22;
            this.currentScope.replaceWith(forInLoop);
            popScope();
            enterLoop(forInLoop);
        } catch (Throwable th) {
            if (this.currentScope == scope) {
                popScope();
            }
            throw th;
        }
    }

    private AstNode forLoopInit(int i) {
        AstNode variables;
        try {
            this.inForInit = true;
            if (i == 85) {
                variables = new EmptyExpression(this.ts.tokenBeg, 1);
                variables.setLineno(this.ts.lineno);
            } else {
                if (i != 126 && i != 157) {
                    variables = expr($assertionsDisabled);
                }
                consumeToken();
                variables = variables(i, this.ts.tokenBeg, $assertionsDisabled);
            }
            this.inForInit = $assertionsDisabled;
            return variables;
        } catch (Throwable th) {
            this.inForInit = $assertionsDisabled;
            throw th;
        }
    }

    private FunctionNode function(int i, boolean z) {
        Name name;
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.lineno;
        int i3 = tokenStream.tokenBeg;
        AstNode astNode = null;
        if (matchToken(39, true)) {
            name = createNameNode(true, 39);
            if (this.inUseStrictDirective) {
                String identifier = name.getIdentifier();
                if ("eval".equals(identifier) || "arguments".equals(identifier)) {
                    reportError("msg.bad.id.strict", identifier);
                }
            }
            if (!matchToken(90, true)) {
                if (this.compilerEnv.isAllowMemberExprAsFunctionName()) {
                    astNode = memberExprTail($assertionsDisabled, name);
                    name = null;
                }
                mustMatchToken(90, "msg.no.paren.parms", true);
            }
        } else if (matchToken(90, true)) {
            name = null;
        } else {
            if (matchToken(23, true) && this.compilerEnv.getLanguageVersion() >= 200) {
                return function(i, true);
            }
            AstNode memberExpr = this.compilerEnv.isAllowMemberExprAsFunctionName() ? memberExpr($assertionsDisabled) : null;
            mustMatchToken(90, "msg.no.paren.parms", true);
            astNode = memberExpr;
            name = null;
        }
        int i4 = this.currentToken == 90 ? this.ts.tokenBeg : -1;
        if ((astNode != null ? 2 : i) != 2 && name != null && name.length() > 0) {
            defineSymbol(Token.FUNCTION, name.getIdentifier());
        }
        FunctionNode functionNode = new FunctionNode(i3, name);
        functionNode.setFunctionType(i);
        if (z) {
            functionNode.setIsES6Generator();
        }
        if (i4 != -1) {
            functionNode.setLp(i4 - i3);
        }
        functionNode.setJsDocNode(getAndResetJsDoc());
        PerFunctionVariables perFunctionVariables = new PerFunctionVariables(functionNode);
        try {
            parseFunctionParams(functionNode);
            functionNode.setBody(parseFunctionBody(i, functionNode));
            functionNode.setEncodedSourceBounds(i3, this.ts.tokenEnd);
            functionNode.setLength(this.ts.tokenEnd - i3);
            if (this.compilerEnv.isStrictMode() && !functionNode.getBody().hasConsistentReturnUsage()) {
                addStrictWarning((name == null || name.length() <= 0) ? "msg.anon.no.return.value" : "msg.no.return.value", name == null ? "" : name.getIdentifier());
            }
            perFunctionVariables.restore();
            if (astNode != null) {
                Kit.codeBug();
                functionNode.setMemberExprNode(astNode);
            }
            functionNode.setSourceName(this.sourceURI);
            functionNode.setBaseLineno(i2);
            functionNode.setEndLineno(this.ts.lineno);
            if (this.compilerEnv.isIdeMode()) {
                functionNode.setParentScope(this.currentScope);
            }
            return functionNode;
        } catch (Throwable th) {
            perFunctionVariables.restore();
            throw th;
        }
    }

    private AstNode generatorExpression(AstNode astNode, int i, boolean z) {
        int i2;
        ConditionData conditionData;
        ArrayList arrayList = new ArrayList();
        while (peekToken() == 123) {
            arrayList.add(generatorExpressionLoop());
        }
        if (peekToken() == 116) {
            consumeToken();
            i2 = this.ts.tokenBeg - i;
            conditionData = condition();
        } else {
            i2 = -1;
            conditionData = null;
        }
        if (!z) {
            mustMatchToken(91, "msg.no.paren.let", true);
        }
        GeneratorExpression generatorExpression = new GeneratorExpression(i, this.ts.tokenEnd - i);
        generatorExpression.setResult(astNode);
        generatorExpression.setLoops(arrayList);
        if (conditionData != null) {
            generatorExpression.setIfPosition(i2);
            generatorExpression.setFilter(conditionData.condition);
            generatorExpression.setFilterLp(conditionData.lp - i);
            generatorExpression.setFilterRp(conditionData.rp - i);
        }
        return generatorExpression;
    }

    private GeneratorExpressionLoop generatorExpressionLoop() {
        AstNode createNameNode;
        if (nextToken() != 123) {
            codeBug();
        }
        int i = this.ts.tokenBeg;
        GeneratorExpressionLoop generatorExpressionLoop = new GeneratorExpressionLoop(i);
        pushScope(generatorExpressionLoop);
        try {
            int i2 = mustMatchToken(90, "msg.no.paren.for", true) ? this.ts.tokenBeg - i : -1;
            int peekToken = peekToken();
            if (peekToken == 39) {
                consumeToken();
                createNameNode = createNameNode();
            } else if (peekToken == 86 || peekToken == 88) {
                createNameNode = destructuringPrimaryExpr();
                markDestructuring(createNameNode);
            } else {
                reportError("msg.bad.var");
                createNameNode = null;
            }
            if (createNameNode.getType() == 39) {
                defineSymbol(Token.LET, this.ts.getString(), true);
            }
            int i3 = mustMatchToken(52, "msg.in.after.for.name", true) ? this.ts.tokenBeg - i : -1;
            AstNode expr = expr($assertionsDisabled);
            int i4 = mustMatchToken(91, "msg.no.paren.for.ctrl", true) ? this.ts.tokenBeg - i : -1;
            generatorExpressionLoop.setLength(this.ts.tokenEnd - i);
            generatorExpressionLoop.setIterator(createNameNode);
            generatorExpressionLoop.setIteratedObject(expr);
            generatorExpressionLoop.setInPosition(i3);
            generatorExpressionLoop.setParens(i2, i4);
            popScope();
            return generatorExpressionLoop;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    private Comment getAndResetJsDoc() {
        Comment comment = this.currentJsDocComment;
        this.currentJsDocComment = null;
        return comment;
    }

    private static String getDirective(AstNode astNode) {
        if (!(astNode instanceof ExpressionStatement)) {
            return null;
        }
        AstNode expression = ((ExpressionStatement) astNode).getExpression();
        if (expression instanceof StringLiteral) {
            return ((StringLiteral) expression).getValue();
        }
        return null;
    }

    private AstNode getNextStatementAfterInlineComments(AstNode astNode) {
        AstNode statement = statement();
        if (165 != statement.getType()) {
            return statement;
        }
        AstNode statement2 = statement();
        if (astNode != null) {
            astNode.setInlineComment(statement);
            return statement2;
        }
        statement2.setInlineComment(statement);
        return statement2;
    }

    private static int getNodeEnd(AstNode astNode) {
        return astNode.getLength() + astNode.getPosition();
    }

    private IfStatement ifStatement() {
        int i;
        AstNode astNode;
        if (this.currentToken != 116) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        int i3 = tokenStream.lineno;
        IfStatement ifStatement = new IfStatement(i2);
        ConditionData condition = condition();
        AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(ifStatement);
        if (matchToken(Token.ELSE, true)) {
            if (peekToken() == 165) {
                List<Comment> list = this.scannedComments;
                ifStatement.setElseKeyWordInlineComment(list.get(list.size() - 1));
                consumeToken();
            }
            i = this.ts.tokenBeg - i2;
            astNode = statement();
        } else {
            i = -1;
            astNode = null;
        }
        ifStatement.setLength(getNodeEnd(astNode != null ? astNode : nextStatementAfterInlineComments) - i2);
        ifStatement.setCondition(condition.condition);
        ifStatement.setParens(condition.lp - i2, condition.rp - i2);
        ifStatement.setThenPart(nextStatementAfterInlineComments);
        ifStatement.setElsePart(astNode);
        ifStatement.setElsePosition(i);
        ifStatement.setLineno(i3);
        return ifStatement;
    }

    private AstNode let(boolean z, int i) {
        LetNode letNode = new LetNode(i);
        letNode.setLineno(this.ts.lineno);
        if (mustMatchToken(90, "msg.no.paren.after.let", true)) {
            letNode.setLp(this.ts.tokenBeg - i);
        }
        pushScope(letNode);
        try {
            letNode.setVariables(variables(Token.LET, this.ts.tokenBeg, z));
            if (mustMatchToken(91, "msg.no.paren.let", true)) {
                letNode.setRp(this.ts.tokenBeg - i);
            }
            if (z && peekToken() == 88) {
                consumeToken();
                int i2 = this.ts.tokenBeg;
                AstNode statements = statements();
                mustMatchToken(89, "msg.no.curly.let", true);
                statements.setLength(this.ts.tokenEnd - i2);
                letNode.setLength(this.ts.tokenEnd - i);
                letNode.setBody(statements);
                letNode.setType(Token.LET);
            } else {
                AstNode expr = expr($assertionsDisabled);
                letNode.setLength(getNodeEnd(expr) - i);
                letNode.setBody(expr);
                if (z) {
                    ExpressionStatement expressionStatement = new ExpressionStatement(letNode, !insideFunction());
                    expressionStatement.setLineno(letNode.getLineno());
                    popScope();
                    return expressionStatement;
                }
            }
            popScope();
            return letNode;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    private AstNode letStatement() {
        if (this.currentToken != 157) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.lineno;
        int i2 = tokenStream.tokenBeg;
        AstNode let = peekToken() == 90 ? let(true, i2) : variables(Token.LET, i2, true);
        let.setLineno(i);
        return let;
    }

    private int lineBeginningFor(int i) {
        char[] cArr = this.sourceChars;
        if (cArr == null) {
            return -1;
        }
        if (i <= 0) {
            return 0;
        }
        if (i >= cArr.length) {
            i = cArr.length - 1;
        }
        while (true) {
            int i2 = i - 1;
            if (i2 < 0) {
                return 0;
            }
            if (ScriptRuntime.isJSLineTerminator(cArr[i2])) {
                return i;
            }
            i = i2;
        }
    }

    private ErrorNode makeErrorNode() {
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        ErrorNode errorNode = new ErrorNode(i, tokenStream.tokenEnd - i);
        errorNode.setLineno(this.ts.lineno);
        return errorNode;
    }

    private LabeledStatement matchJumpLabelName() {
        if (peekTokenOrEOL() == 39) {
            consumeToken();
            Map<String, LabeledStatement> map = this.labelSet;
            r2 = map != null ? map.get(this.ts.getString()) : null;
            if (r2 == null) {
                reportError("msg.undef.label");
            }
        }
        return r2;
    }

    private boolean matchToken(int i, boolean z) {
        int peekToken = peekToken();
        while (peekToken == 165 && z) {
            consumeToken();
            peekToken = peekToken();
        }
        if (peekToken != i) {
            return $assertionsDisabled;
        }
        consumeToken();
        return true;
    }

    private AstNode memberExpr(boolean z) {
        AstNode astNode;
        int peekToken = peekToken();
        int i = this.ts.lineno;
        if (peekToken != 30) {
            astNode = primaryExpr();
        } else {
            consumeToken();
            int i2 = this.ts.tokenBeg;
            NewExpression newExpression = new NewExpression(i2);
            AstNode memberExpr = memberExpr($assertionsDisabled);
            int nodeEnd = getNodeEnd(memberExpr);
            newExpression.setTarget(memberExpr);
            if (matchToken(90, true)) {
                int i3 = this.ts.tokenBeg;
                List<AstNode> argumentList = argumentList();
                if (argumentList != null && argumentList.size() > 65536) {
                    reportError("msg.too.many.constructor.args");
                }
                TokenStream tokenStream = this.ts;
                int i4 = tokenStream.tokenBeg;
                int i5 = tokenStream.tokenEnd;
                if (argumentList != null) {
                    newExpression.setArguments(argumentList);
                }
                newExpression.setParens(i3 - i2, i4 - i2);
                nodeEnd = i5;
            }
            if (matchToken(88, true)) {
                ObjectLiteral objectLiteral = objectLiteral();
                nodeEnd = getNodeEnd(objectLiteral);
                newExpression.setInitializer(objectLiteral);
            }
            newExpression.setLength(nodeEnd - i2);
            astNode = newExpression;
        }
        astNode.setLineno(i);
        return memberExprTail(z, astNode);
    }

    private AstNode memberExprTail(boolean z, AstNode astNode) {
        AstNode astNode2;
        if (astNode == null) {
            codeBug();
        }
        int position = astNode.getPosition();
        while (true) {
            int peekToken = peekToken();
            int i = -1;
            if (peekToken == 86) {
                consumeToken();
                TokenStream tokenStream = this.ts;
                int i2 = tokenStream.tokenBeg;
                int i3 = tokenStream.lineno;
                AstNode expr = expr($assertionsDisabled);
                int nodeEnd = getNodeEnd(expr);
                if (mustMatchToken(87, "msg.no.bracket.index", true)) {
                    TokenStream tokenStream2 = this.ts;
                    i = tokenStream2.tokenBeg;
                    nodeEnd = tokenStream2.tokenEnd;
                }
                ElementGet elementGet = new ElementGet(position, nodeEnd - position);
                elementGet.setTarget(astNode);
                elementGet.setElement(expr);
                elementGet.setParens(i2, i);
                elementGet.setLineno(i3);
                astNode2 = elementGet;
            } else if (peekToken != 90) {
                if (peekToken == 112 || peekToken == 147) {
                    int i4 = this.ts.lineno;
                    astNode = propertyAccess(peekToken, astNode);
                    astNode.setLineno(i4);
                } else if (peekToken == 150) {
                    consumeToken();
                    TokenStream tokenStream3 = this.ts;
                    int i5 = tokenStream3.tokenBeg;
                    int i6 = tokenStream3.lineno;
                    mustHaveXML();
                    setRequiresActivation();
                    AstNode expr2 = expr($assertionsDisabled);
                    int nodeEnd2 = getNodeEnd(expr2);
                    if (mustMatchToken(91, "msg.no.paren", true)) {
                        TokenStream tokenStream4 = this.ts;
                        i = tokenStream4.tokenBeg;
                        nodeEnd2 = tokenStream4.tokenEnd;
                    }
                    XmlDotQuery xmlDotQuery = new XmlDotQuery(position, nodeEnd2 - position);
                    xmlDotQuery.setLeft(astNode);
                    xmlDotQuery.setRight(expr2);
                    xmlDotQuery.setOperatorPosition(i5);
                    xmlDotQuery.setRp(i - position);
                    xmlDotQuery.setLineno(i6);
                    astNode2 = xmlDotQuery;
                } else if (peekToken == 165) {
                    int i7 = this.currentFlaggedToken;
                    peekUntilNonComment(peekToken);
                    int i8 = this.currentFlaggedToken;
                    if ((i8 & 65536) != 0) {
                        i7 = i8;
                    }
                    this.currentFlaggedToken = i7;
                } else {
                    if (peekToken != 170) {
                        break;
                    }
                    consumeToken();
                    astNode = taggedTemplateLiteral(astNode);
                }
            } else {
                if (!z) {
                    break;
                }
                int i9 = this.ts.lineno;
                consumeToken();
                checkCallRequiresActivation(astNode);
                FunctionCall functionCall = new FunctionCall(position);
                functionCall.setTarget(astNode);
                functionCall.setLineno(i9);
                functionCall.setLp(this.ts.tokenBeg - position);
                List<AstNode> argumentList = argumentList();
                if (argumentList != null && argumentList.size() > 65536) {
                    reportError("msg.too.many.function.args");
                }
                functionCall.setArguments(argumentList);
                functionCall.setRp(this.ts.tokenBeg - position);
                functionCall.setLength(this.ts.tokenEnd - position);
                astNode = functionCall;
            }
            astNode = astNode2;
        }
        return astNode;
    }

    private ObjectProperty methodDefinition(int i, AstNode astNode, int i2) {
        FunctionNode function = function(2);
        Name functionName = function.getFunctionName();
        if (functionName != null && functionName.length() != 0) {
            reportError("msg.bad.prop");
        }
        ObjectProperty objectProperty = new ObjectProperty(i);
        if (i2 == 2) {
            objectProperty.setIsGetterMethod();
            function.setFunctionIsGetterMethod();
        } else if (i2 == 4) {
            objectProperty.setIsSetterMethod();
            function.setFunctionIsSetterMethod();
        } else if (i2 == 8) {
            objectProperty.setIsNormalMethod();
            function.setFunctionIsNormalMethod();
        }
        int nodeEnd = getNodeEnd(function);
        objectProperty.setLeft(astNode);
        objectProperty.setRight(function);
        objectProperty.setLength(nodeEnd - i);
        return objectProperty;
    }

    private AstNode mulExpr() {
        AstNode expExpr = expExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            switch (peekToken) {
                case 23:
                case 24:
                case 25:
                    consumeToken();
                    expExpr = new InfixExpression(peekToken, expExpr, expExpr(), i);
                default:
                    return expExpr;
            }
        }
    }

    private void mustHaveXML() {
        if (this.compilerEnv.isXmlAvailable()) {
            return;
        }
        reportError("msg.XML.not.available");
    }

    private boolean mustMatchToken(int i, String str, boolean z) {
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        return mustMatchToken(i, str, i2, tokenStream.tokenEnd - i2, z);
    }

    private AstNode name(int i, int i2) {
        String string = this.ts.getString();
        TokenStream tokenStream = this.ts;
        int i3 = tokenStream.tokenBeg;
        int i4 = tokenStream.lineno;
        if ((i & TI_CHECK_LABEL) == 0 || peekToken() != 107) {
            saveNameTokenData(i3, string, i4);
            return this.compilerEnv.isXmlAvailable() ? propertyName(-1, 0) : createNameNode(true, 39);
        }
        Label label = new Label(i3, this.ts.tokenEnd - i3);
        label.setName(string);
        label.setLineno(this.ts.lineno);
        return label;
    }

    private AstNode nameOrLabel() {
        AstNode astNode;
        if (this.currentToken != 39) {
            throw codeBug();
        }
        int i = this.ts.tokenBeg;
        this.currentFlaggedToken |= TI_CHECK_LABEL;
        AstNode expr = expr($assertionsDisabled);
        if (expr.getType() != 134) {
            ExpressionStatement expressionStatement = new ExpressionStatement(expr, !insideFunction());
            expressionStatement.lineno = expr.lineno;
            return expressionStatement;
        }
        LabeledStatement labeledStatement = new LabeledStatement(i);
        recordLabel((Label) expr, labeledStatement);
        labeledStatement.setLineno(this.ts.lineno);
        while (true) {
            if (peekToken() != 39) {
                astNode = null;
                break;
            }
            this.currentFlaggedToken |= TI_CHECK_LABEL;
            AstNode expr2 = expr($assertionsDisabled);
            if (expr2.getType() != 134) {
                astNode = new ExpressionStatement(expr2, !insideFunction());
                autoInsertSemicolon(astNode);
                break;
            }
            recordLabel((Label) expr2, labeledStatement);
        }
        try {
            this.currentLabel = labeledStatement;
            if (astNode == null) {
                astNode = statementHelper();
                if (peekToken() == 165) {
                    if (astNode.getLineno() == this.scannedComments.get(r3.size() - 1).getLineno()) {
                        astNode.setInlineComment(this.scannedComments.get(r2.size() - 1));
                        consumeToken();
                    }
                }
            }
            labeledStatement.setLength(astNode.getParent() == null ? getNodeEnd(astNode) - i : getNodeEnd(astNode));
            labeledStatement.setStatement(astNode);
            return labeledStatement;
        } finally {
            this.currentLabel = null;
            Iterator<Label> it = labeledStatement.getLabels().iterator();
            while (it.hasNext()) {
                this.labelSet.remove(it.next().getName());
            }
        }
    }

    private int nextToken() {
        int peekToken = peekToken();
        consumeToken();
        return peekToken;
    }

    private static int nodeEnd(AstNode astNode) {
        return astNode.getLength() + astNode.getPosition();
    }

    private static final boolean nowAllSet(int i, int i2, int i3) {
        if ((i & i3) == i3 || (i2 & i3) != i3) {
            return $assertionsDisabled;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d6, code lost:
    
        if (r10 != 8) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0114 A[LOOP:0: B:5:0x0024->B:41:0x0114, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011b A[EDGE_INSN: B:42:0x011b->B:43:0x011b BREAK  A[LOOP:0: B:5:0x0024->B:41:0x0114], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ObjectLiteral objectLiteral() {
        HashSet hashSet;
        HashSet hashSet2;
        boolean z;
        String string;
        int i;
        TokenStream tokenStream = this.ts;
        int i2 = tokenStream.tokenBeg;
        int i3 = tokenStream.lineno;
        ArrayList arrayList = new ArrayList();
        if (this.inUseStrictDirective) {
            hashSet = new HashSet();
            hashSet2 = new HashSet();
        } else {
            hashSet = null;
            hashSet2 = null;
        }
        Comment andResetJsDoc = getAndResetJsDoc();
        int i4 = -1;
        int i5 = -1;
        while (true) {
            int peekToken = peekToken();
            Comment andResetJsDoc2 = getAndResetJsDoc();
            if (peekToken == 165) {
                consumeToken();
                peekToken = peekUntilNonComment(peekToken);
            }
            if (peekToken == 89) {
                if (i5 != i4) {
                    warnTrailingComma(i2, arrayList, i5);
                }
                z = true;
            } else {
                AstNode objliteralProperty = objliteralProperty();
                if (objliteralProperty != null) {
                    string = this.ts.getString();
                    int i6 = this.ts.tokenBeg;
                    consumeToken();
                    int peekToken2 = peekToken();
                    if (peekToken2 == 92 || peekToken2 == 107 || peekToken2 == 89) {
                        objliteralProperty.setJsDocNode(andResetJsDoc2);
                        arrayList.add(plainProperty(objliteralProperty, peekToken));
                        i = 1;
                    } else {
                        if (peekToken2 == 90) {
                            i = 8;
                        } else {
                            if (objliteralProperty.getType() == 39) {
                                if ("get".equals(string)) {
                                    i = 2;
                                } else if ("set".equals(string)) {
                                    i = 4;
                                }
                            }
                            i = 1;
                        }
                        if (i == 2 || i == 4) {
                            objliteralProperty = objliteralProperty();
                            if (objliteralProperty == null) {
                                reportError("msg.bad.prop");
                            }
                            consumeToken();
                        }
                        if (objliteralProperty != null) {
                            string = this.ts.getString();
                            ObjectProperty methodDefinition = methodDefinition(i6, objliteralProperty, i);
                            objliteralProperty.setJsDocNode(andResetJsDoc2);
                            arrayList.add(methodDefinition);
                        }
                    }
                    if (this.inUseStrictDirective && string != null) {
                        if (i != 1) {
                            if (i == 2) {
                                if (hashSet.contains(string)) {
                                    addError("msg.dup.obj.lit.prop.strict", string);
                                }
                                hashSet.add(string);
                            } else if (i == 4) {
                                if (hashSet2.contains(string)) {
                                    addError("msg.dup.obj.lit.prop.strict", string);
                                }
                                hashSet2.add(string);
                            }
                        }
                        if (!hashSet.contains(string) || hashSet2.contains(string)) {
                            addError("msg.dup.obj.lit.prop.strict", string);
                        }
                        hashSet.add(string);
                        hashSet2.add(string);
                    }
                    getAndResetJsDoc();
                    z = true;
                    if (matchToken(92, true)) {
                        break;
                    }
                    i5 = this.ts.tokenEnd;
                    i4 = -1;
                } else {
                    reportError("msg.bad.prop");
                    i = 1;
                }
                string = null;
                if (this.inUseStrictDirective) {
                    if (i != 1) {
                    }
                    if (!hashSet.contains(string)) {
                    }
                    addError("msg.dup.obj.lit.prop.strict", string);
                    hashSet.add(string);
                    hashSet2.add(string);
                }
                getAndResetJsDoc();
                z = true;
                if (matchToken(92, true)) {
                }
            }
        }
        mustMatchToken(89, "msg.no.brace.prop", z);
        ObjectLiteral objectLiteral = new ObjectLiteral(i2, this.ts.tokenEnd - i2);
        if (andResetJsDoc != null) {
            objectLiteral.setJsDocNode(andResetJsDoc);
        }
        objectLiteral.setElements(arrayList);
        objectLiteral.setLineno(i3);
        return objectLiteral;
    }

    private AstNode objliteralProperty() {
        int peekToken = peekToken();
        if (peekToken != 83) {
            switch (peekToken) {
                case Token.NAME /* 39 */:
                    return createNameNode();
                case Token.NUMBER /* 40 */:
                    break;
                case Token.STRING /* 41 */:
                    return createStringLiteral();
                default:
                    if (this.compilerEnv.isReservedKeywordAsIdentifier() && TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective)) {
                        return createNameNode();
                    }
                    return null;
            }
        }
        return createNumericLiteral(peekToken, true);
    }

    private AstNode orExpr() {
        AstNode andExpr = andExpr();
        if (!matchToken(Token.OR, true)) {
            return andExpr;
        }
        return new InfixExpression(Token.OR, andExpr, orExpr(), this.ts.tokenBeg);
    }

    private AstNode parenExpr() {
        boolean z = this.inForInit;
        boolean z2 = $assertionsDisabled;
        this.inForInit = $assertionsDisabled;
        try {
            Comment andResetJsDoc = getAndResetJsDoc();
            TokenStream tokenStream = this.ts;
            int i = tokenStream.lineno;
            int i2 = tokenStream.tokenBeg;
            AstNode emptyExpression = peekToken() == 91 ? new EmptyExpression(i2) : expr(true);
            if (peekToken() == 123) {
                AstNode generatorExpression = generatorExpression(emptyExpression, i2);
                this.inForInit = z;
                return generatorExpression;
            }
            mustMatchToken(91, "msg.no.paren", true);
            int i3 = this.ts.tokenEnd - i2;
            if (emptyExpression.getIntProp(29, 0) == 1) {
                z2 = true;
            }
            if ((z2 || emptyExpression.getType() == 132) && peekToken() != 168) {
                reportError("msg.syntax");
                ErrorNode makeErrorNode = makeErrorNode();
                this.inForInit = z;
                return makeErrorNode;
            }
            ParenthesizedExpression parenthesizedExpression = new ParenthesizedExpression(i2, i3, emptyExpression);
            parenthesizedExpression.setLineno(i);
            if (andResetJsDoc == null) {
                andResetJsDoc = getAndResetJsDoc();
            }
            if (andResetJsDoc != null) {
                parenthesizedExpression.setJsDocNode(andResetJsDoc);
            }
            if (z2) {
                parenthesizedExpression.putIntProp(29, 1);
            }
            this.inForInit = z;
            return parenthesizedExpression;
        } catch (Throwable th) {
            this.inForInit = z;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AstRoot parse() {
        int i;
        List<Comment> list;
        AstNode statement;
        AstRoot astRoot = new AstRoot(0);
        this.currentScriptOrFn = astRoot;
        this.currentScope = astRoot;
        int i2 = this.ts.lineno;
        boolean z = this.inUseStrictDirective;
        boolean z2 = this.defaultUseStrictDirective;
        this.inUseStrictDirective = z2;
        if (z2) {
            astRoot.setInStrictMode(true);
        }
        int i3 = 0;
        boolean z3 = true;
        while (true) {
            try {
                try {
                    int peekToken = peekToken();
                    if (peekToken <= 0) {
                        break;
                    }
                    if (peekToken == 113) {
                        consumeToken();
                        try {
                            statement = function(this.calledByCompileFunction ? 2 : 1);
                        } catch (ParserException unused) {
                        }
                    } else if (peekToken == 165) {
                        List<Comment> list2 = this.scannedComments;
                        statement = list2.get(list2.size() - 1);
                        consumeToken();
                    } else {
                        statement = statement();
                        if (z3) {
                            String directive = getDirective(statement);
                            if (directive == null) {
                                z3 = false;
                            } else if (directive.equals("use strict")) {
                                this.inUseStrictDirective = true;
                                astRoot.setInStrictMode(true);
                            }
                        }
                    }
                    i3 = getNodeEnd(statement);
                    astRoot.addChildToBack(statement);
                    statement.setParent(astRoot);
                } catch (StackOverflowError unused2) {
                    String lookupMessage = lookupMessage("msg.too.deep.parser.recursion");
                    if (!this.compilerEnv.isIdeMode()) {
                        throw Context.reportRuntimeError(lookupMessage, this.sourceURI, this.ts.lineno, null, 0);
                    }
                }
                i = this.syntaxErrorCount;
                if (i != 0) {
                    String lookupMessage2 = lookupMessage("msg.got.syntax.errors", String.valueOf(i));
                    if (!this.compilerEnv.isIdeMode()) {
                        throw this.errorReporter.runtimeError(lookupMessage2, this.sourceURI, i2, null, 0);
                    }
                }
                list = this.scannedComments;
                if (list != null) {
                    i3 = Math.max(i3, getNodeEnd(this.scannedComments.get(list.size() - 1)));
                    Iterator<Comment> it = this.scannedComments.iterator();
                    while (it.hasNext()) {
                        astRoot.addComment(it.next());
                    }
                }
                astRoot.setLength(i3);
                astRoot.setSourceName(this.sourceURI);
                astRoot.setBaseLineno(i2);
                astRoot.setEndLineno(this.ts.lineno);
                return astRoot;
            } finally {
                this.inUseStrictDirective = z;
            }
        }
        i = this.syntaxErrorCount;
        if (i != 0) {
        }
        list = this.scannedComments;
        if (list != null) {
        }
        astRoot.setLength(i3);
        astRoot.setSourceName(this.sourceURI);
        astRoot.setBaseLineno(i2);
        astRoot.setEndLineno(this.ts.lineno);
        return astRoot;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(10:7|(1:9)(1:63)|10|11|(3:13|(1:15)|16)(2:26|(2:27|(3:31|(2:33|(2:35|(1:50)(2:37|(2:39|40)(2:42|(2:44|(2:46|47)(1:48))(1:49))))(2:51|52))(2:53|54)|41)(3:57|56|55)))|17|18|(1:22)|23|24)(1:6))|64|(0)(0)|10|11|(0)(0)|17|18|(2:20|22)|23|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0065, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00c4, code lost:
    
        r10.nestingOfFunction--;
        r10.inUseStrictDirective = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00cb, code lost:
    
        throw r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[Catch: all -> 0x0065, ParserException -> 0x00bc, TRY_ENTER, TryCatch #2 {ParserException -> 0x00bc, all -> 0x0065, blocks: (B:13:0x0042, B:15:0x005f, B:16:0x0067, B:27:0x006c, B:35:0x007f, B:37:0x0085, B:42:0x008d, B:44:0x0095, B:46:0x009c, B:41:0x00b8, B:51:0x00a0, B:53:0x00b1), top: B:11:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AstNode parseFunctionBody(int i, FunctionNode functionNode) {
        boolean z;
        int i2;
        Comment function;
        if (!matchToken(88, true)) {
            if (this.compilerEnv.getLanguageVersion() >= 180 || i == 4) {
                z = true;
                boolean z2 = i != 4;
                this.nestingOfFunction++;
                int i3 = this.ts.tokenBeg;
                Block block = new Block(i3);
                boolean z3 = this.inUseStrictDirective;
                this.inUseStrictDirective = $assertionsDisabled;
                block.setLineno(this.ts.lineno);
                if (z) {
                    boolean z4 = true;
                    while (true) {
                        int peekToken = peekToken();
                        if (peekToken == -1 || peekToken == 0 || peekToken == 89) {
                            break;
                        }
                        if (peekToken == 113) {
                            consumeToken();
                            function = function(1);
                        } else if (peekToken != 165) {
                            function = statement();
                            if (z4) {
                                String directive = getDirective(function);
                                if (directive == null) {
                                    z4 = false;
                                } else if (directive.equals("use strict")) {
                                    this.inUseStrictDirective = true;
                                    functionNode.setInStrictMode(true);
                                    if (!z3) {
                                        setRequiresActivation();
                                    }
                                }
                            }
                        } else {
                            consumeToken();
                            List<Comment> list = this.scannedComments;
                            function = list.get(list.size() - 1);
                        }
                        block.addStatement(function);
                    }
                } else {
                    AstNode assignExpr = assignExpr();
                    ReturnStatement returnStatement = new ReturnStatement(assignExpr.getPosition(), assignExpr.getLength(), assignExpr);
                    Boolean bool = Boolean.TRUE;
                    returnStatement.putProp(25, bool);
                    block.putProp(25, bool);
                    if (z2) {
                        returnStatement.putProp(27, bool);
                    }
                    block.addStatement(returnStatement);
                }
                this.nestingOfFunction--;
                this.inUseStrictDirective = z3;
                i2 = this.ts.tokenEnd;
                getAndResetJsDoc();
                if (!z && mustMatchToken(89, "msg.no.brace.after.body", true)) {
                    i2 = this.ts.tokenEnd;
                }
                block.setLength(i2 - i3);
                return block;
            }
            reportError("msg.no.brace.body");
        }
        z = false;
        if (i != 4) {
        }
        this.nestingOfFunction++;
        int i32 = this.ts.tokenBeg;
        Block block2 = new Block(i32);
        boolean z32 = this.inUseStrictDirective;
        this.inUseStrictDirective = $assertionsDisabled;
        block2.setLineno(this.ts.lineno);
        if (z) {
        }
        this.nestingOfFunction--;
        this.inUseStrictDirective = z32;
        i2 = this.ts.tokenEnd;
        getAndResetJsDoc();
        if (!z) {
            i2 = this.ts.tokenEnd;
        }
        block2.setLength(i2 - i32);
        return block2;
    }

    private void parseFunctionParams(FunctionNode functionNode) {
        if (matchToken(91, true)) {
            functionNode.setRp(this.ts.tokenBeg - functionNode.getPosition());
            return;
        }
        HashSet hashSet = new HashSet();
        HashMap hashMap = null;
        while (true) {
            int peekToken = peekToken();
            if (peekToken != 91) {
                boolean z = $assertionsDisabled;
                if (peekToken == 86 || peekToken == 88) {
                    if (functionNode.hasRestParameter()) {
                        TokenStream tokenStream = this.ts;
                        int i = tokenStream.tokenBeg;
                        reportError("msg.parm.after.rest", i, tokenStream.tokenEnd - i);
                    }
                    AstNode destructuringPrimaryExpr = destructuringPrimaryExpr();
                    markDestructuring(destructuringPrimaryExpr);
                    functionNode.addParam(destructuringPrimaryExpr);
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    String nextTempName = this.currentScriptOrFn.getNextTempName();
                    defineSymbol(90, nextTempName, $assertionsDisabled);
                    hashMap.put(nextTempName, destructuringPrimaryExpr);
                } else {
                    if (peekToken == 174) {
                        if (functionNode.hasRestParameter()) {
                            TokenStream tokenStream2 = this.ts;
                            int i2 = tokenStream2.tokenBeg;
                            reportError("msg.parm.after.rest", i2, tokenStream2.tokenEnd - i2);
                        }
                        functionNode.setHasRestParameter(true);
                        consumeToken();
                        z = true;
                    }
                    if (mustMatchToken(39, "msg.no.parm", true)) {
                        if (!z && functionNode.hasRestParameter()) {
                            TokenStream tokenStream3 = this.ts;
                            int i3 = tokenStream3.tokenBeg;
                            reportError("msg.parm.after.rest", i3, tokenStream3.tokenEnd - i3);
                        }
                        AstNode createNameNode = createNameNode();
                        Comment andResetJsDoc = getAndResetJsDoc();
                        if (andResetJsDoc != null) {
                            createNameNode.setJsDocNode(andResetJsDoc);
                        }
                        functionNode.addParam(createNameNode);
                        String string = this.ts.getString();
                        defineSymbol(90, string);
                        if (this.inUseStrictDirective) {
                            if ("eval".equals(string) || "arguments".equals(string)) {
                                reportError("msg.bad.id.strict", string);
                            }
                            if (hashSet.contains(string)) {
                                addError("msg.dup.param.strict", string);
                            }
                            hashSet.add(string);
                        }
                    } else {
                        functionNode.addParam(makeErrorNode());
                    }
                }
                if (!matchToken(92, true)) {
                    break;
                }
            } else {
                if (functionNode.hasRestParameter()) {
                    TokenStream tokenStream4 = this.ts;
                    int i4 = tokenStream4.tokenBeg;
                    reportError("msg.parm.after.rest", i4, tokenStream4.tokenEnd - i4);
                }
                functionNode.putIntProp(29, 1);
            }
        }
        if (hashMap != null) {
            Node node = new Node(92);
            for (Map.Entry entry : hashMap.entrySet()) {
                node.addChildToBack(createDestructuringAssignment(Token.VAR, (Node) entry.getValue(), createName((String) entry.getKey())));
            }
            functionNode.putProp(23, node);
        }
        if (mustMatchToken(91, "msg.no.paren.after.parms", true)) {
            functionNode.setRp(this.ts.tokenBeg - functionNode.getPosition());
        }
    }

    private int peekFlaggedToken() {
        peekToken();
        return this.currentFlaggedToken;
    }

    private int peekToken() {
        if (this.currentFlaggedToken != 0) {
            return this.currentToken;
        }
        int lineno = this.ts.getLineno();
        int token = this.ts.getToken();
        boolean z = false;
        while (true) {
            if (token != 1 && token != 165) {
                break;
            }
            if (token == 1) {
                lineno++;
                token = this.ts.getToken();
                z = true;
            } else {
                boolean isRecordingComments = this.compilerEnv.isRecordingComments();
                TokenStream tokenStream = this.ts;
                if (isRecordingComments) {
                    recordComment(lineno, tokenStream.getAndResetCurrentComment());
                    break;
                }
                token = tokenStream.getToken();
            }
        }
        this.currentToken = token;
        this.currentFlaggedToken = token | (z ? 65536 : 0);
        return token;
    }

    private int peekTokenOrEOL() {
        int peekToken = peekToken();
        if ((this.currentFlaggedToken & 65536) != 0) {
            return 1;
        }
        return peekToken;
    }

    private int peekUntilNonComment(int i) {
        while (i == 165) {
            consumeToken();
            i = peekToken();
        }
        return i;
    }

    private ObjectProperty plainProperty(AstNode astNode, int i) {
        int peekToken = peekToken();
        if ((peekToken != 92 && peekToken != 89) || i != 39 || this.compilerEnv.getLanguageVersion() < 180) {
            mustMatchToken(Token.COLON, "msg.no.colon.prop", true);
            ObjectProperty objectProperty = new ObjectProperty();
            objectProperty.setOperatorPosition(this.ts.tokenBeg);
            objectProperty.setLeftAndRight(astNode, assignExpr());
            return objectProperty;
        }
        if (!this.inDestructuringAssignment && this.compilerEnv.getLanguageVersion() < 200) {
            reportError("msg.bad.object.init");
        }
        Name name = new Name(astNode.getPosition(), astNode.getString());
        ObjectProperty objectProperty2 = new ObjectProperty();
        objectProperty2.putProp(26, Boolean.TRUE);
        objectProperty2.setLeftAndRight(astNode, name);
        return objectProperty2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private AstNode primaryExpr() {
        int peekFlaggedToken = peekFlaggedToken();
        int i = CLEAR_TI_MASK & peekFlaggedToken;
        if (i == -1) {
            consumeToken();
        } else if (i != 0) {
            switch (i) {
                case 24:
                case Token.ASSIGN_DIV /* 103 */:
                    consumeToken();
                    this.ts.readRegExp(i);
                    TokenStream tokenStream = this.ts;
                    int i2 = tokenStream.tokenBeg;
                    RegExpLiteral regExpLiteral = new RegExpLiteral(i2, tokenStream.tokenEnd - i2);
                    regExpLiteral.setValue(this.ts.getString());
                    regExpLiteral.setFlags(this.ts.readAndClearRegExpFlags());
                    return regExpLiteral;
                case 83:
                    consumeToken();
                    return createNumericLiteral(i, $assertionsDisabled);
                case Token.LB /* 86 */:
                    consumeToken();
                    return arrayLiteral();
                case Token.LC /* 88 */:
                    consumeToken();
                    return objectLiteral();
                case Token.LP /* 90 */:
                    consumeToken();
                    return parenExpr();
                case Token.FUNCTION /* 113 */:
                    consumeToken();
                    return function(2);
                case Token.RESERVED /* 131 */:
                    consumeToken();
                    reportError("msg.reserved.id", this.ts.getString());
                    break;
                case Token.XMLATTR /* 151 */:
                    consumeToken();
                    mustHaveXML();
                    return attributeAccess();
                case Token.LET /* 157 */:
                    consumeToken();
                    return let($assertionsDisabled, this.ts.tokenBeg);
                case 170:
                    consumeToken();
                    return templateLiteral($assertionsDisabled);
                default:
                    switch (i) {
                        case Token.NAME /* 39 */:
                            consumeToken();
                            return name(peekFlaggedToken, i);
                        case Token.NUMBER /* 40 */:
                            break;
                        case Token.STRING /* 41 */:
                            consumeToken();
                            return createStringLiteral();
                        case Token.NULL /* 42 */:
                        case Token.THIS /* 43 */:
                        case Token.FALSE /* 44 */:
                        case 45:
                            consumeToken();
                            TokenStream tokenStream2 = this.ts;
                            int i3 = tokenStream2.tokenBeg;
                            return new KeywordLiteral(i3, tokenStream2.tokenEnd - i3, i);
                        default:
                            consumeToken();
                            reportError("msg.syntax");
                            break;
                    }
            }
        } else {
            consumeToken();
            reportError("msg.unexpected.eof");
        }
        consumeToken();
        return makeErrorNode();
    }

    private AstNode propertyAccess(int i, AstNode astNode) {
        int i2;
        AstNode propertyName;
        String keywordToName;
        if (astNode == null) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i3 = tokenStream.lineno;
        int i4 = tokenStream.tokenBeg;
        consumeToken();
        if (i == 147) {
            mustHaveXML();
            i2 = 4;
        } else {
            i2 = 0;
        }
        if (!this.compilerEnv.isXmlAvailable()) {
            if (nextToken() != 39 && (!this.compilerEnv.isReservedKeywordAsIdentifier() || !TokenStream.isKeyword(this.ts.getString(), this.compilerEnv.getLanguageVersion(), this.inUseStrictDirective))) {
                reportError("msg.no.name.after.dot");
            }
            PropertyGet propertyGet = new PropertyGet(astNode, createNameNode(true, 33), i4);
            propertyGet.setLineno(i3);
            return propertyGet;
        }
        int nextToken = nextToken();
        if (nextToken == 23) {
            TokenStream tokenStream2 = this.ts;
            saveNameTokenData(tokenStream2.tokenBeg, "*", tokenStream2.lineno);
            propertyName = propertyName(-1, i2);
        } else if (nextToken == 39) {
            propertyName = propertyName(-1, i2);
        } else if (nextToken == 50) {
            TokenStream tokenStream3 = this.ts;
            saveNameTokenData(tokenStream3.tokenBeg, "throw", tokenStream3.lineno);
            propertyName = propertyName(-1, i2);
        } else if (nextToken == 131) {
            String string = this.ts.getString();
            TokenStream tokenStream4 = this.ts;
            saveNameTokenData(tokenStream4.tokenBeg, string, tokenStream4.lineno);
            propertyName = propertyName(-1, i2);
        } else if (nextToken == 151) {
            propertyName = attributeAccess();
        } else {
            if (!this.compilerEnv.isReservedKeywordAsIdentifier() || (keywordToName = Token.keywordToName(nextToken)) == null) {
                reportError("msg.no.name.after.dot");
                return makeErrorNode();
            }
            TokenStream tokenStream5 = this.ts;
            saveNameTokenData(tokenStream5.tokenBeg, keywordToName, tokenStream5.lineno);
            propertyName = propertyName(-1, i2);
        }
        boolean z = propertyName instanceof XmlRef;
        InfixExpression xmlMemberGet = z ? new XmlMemberGet() : new PropertyGet();
        if (z && i == 112) {
            xmlMemberGet.setType(Token.DOT);
        }
        int position = astNode.getPosition();
        xmlMemberGet.setPosition(position);
        xmlMemberGet.setLength(getNodeEnd(propertyName) - position);
        xmlMemberGet.setOperatorPosition(i4 - position);
        xmlMemberGet.setLineno(astNode.getLineno());
        xmlMemberGet.setLeft(astNode);
        xmlMemberGet.setRight(propertyName);
        return xmlMemberGet;
    }

    private AstNode propertyName(int i, int i2) {
        Name name;
        int i3;
        int i4 = i != -1 ? i : this.ts.tokenBeg;
        int i5 = this.ts.lineno;
        Name createNameNode = createNameNode(true, this.currentToken);
        if (matchToken(Token.COLONCOLON, true)) {
            i3 = this.ts.tokenBeg;
            int nextToken = nextToken();
            if (nextToken == 23) {
                TokenStream tokenStream = this.ts;
                saveNameTokenData(tokenStream.tokenBeg, "*", tokenStream.lineno);
                name = createNameNode($assertionsDisabled, -1);
            } else {
                if (nextToken != 39) {
                    if (nextToken == 86) {
                        return xmlElemRef(i, createNameNode, i3);
                    }
                    reportError("msg.no.name.after.coloncolon");
                    return makeErrorNode();
                }
                name = createNameNode();
            }
        } else {
            createNameNode = null;
            name = createNameNode;
            i3 = -1;
        }
        if (createNameNode == null && i2 == 0 && i == -1) {
            return name;
        }
        XmlPropRef xmlPropRef = new XmlPropRef(i4, getNodeEnd(name) - i4);
        xmlPropRef.setAtPos(i);
        xmlPropRef.setNamespace(createNameNode);
        xmlPropRef.setColonPos(i3);
        xmlPropRef.setPropName(name);
        xmlPropRef.setLineno(i5);
        return xmlPropRef;
    }

    private void recordComment(int i, String str) {
        if (this.scannedComments == null) {
            this.scannedComments = new ArrayList();
        }
        TokenStream tokenStream = this.ts;
        Comment comment = new Comment(tokenStream.tokenBeg, tokenStream.getTokenLength(), this.ts.commentType, str);
        if (this.ts.commentType == Token.CommentType.JSDOC && this.compilerEnv.isRecordingLocalJsDocComments()) {
            TokenStream tokenStream2 = this.ts;
            Comment comment2 = new Comment(tokenStream2.tokenBeg, tokenStream2.getTokenLength(), this.ts.commentType, str);
            this.currentJsDocComment = comment2;
            comment2.setLineno(i);
        }
        comment.setLineno(i);
        this.scannedComments.add(comment);
    }

    private void recordLabel(Label label, LabeledStatement labeledStatement) {
        if (peekToken() != 107) {
            codeBug();
        }
        consumeToken();
        String name = label.getName();
        Map<String, LabeledStatement> map = this.labelSet;
        if (map == null) {
            this.labelSet = new HashMap();
        } else {
            LabeledStatement labeledStatement2 = map.get(name);
            if (labeledStatement2 != null) {
                if (this.compilerEnv.isIdeMode()) {
                    Label labelByName = labeledStatement2.getLabelByName(name);
                    reportError("msg.dup.label", labelByName.getAbsolutePosition(), labelByName.getLength());
                }
                reportError("msg.dup.label", label.getPosition(), label.getLength());
            }
        }
        labeledStatement.addLabel(label);
        this.labelSet.put(name, labeledStatement);
    }

    private AstNode relExpr() {
        AstNode shiftExpr = shiftExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            if (peekToken != 52) {
                if (peekToken != 53) {
                    switch (peekToken) {
                    }
                } else {
                    continue;
                }
                consumeToken();
                shiftExpr = new InfixExpression(peekToken, shiftExpr, shiftExpr(), i);
            } else if (!this.inForInit) {
                consumeToken();
                shiftExpr = new InfixExpression(peekToken, shiftExpr, shiftExpr(), i);
            }
        }
        return shiftExpr;
    }

    private void restoreRelativeLoopPosition(Loop loop) {
        if (loop.getParent() != null) {
            loop.setRelative(loop.getParent().getPosition());
        }
    }

    private AstNode returnOrYield(int i, boolean z) {
        boolean z2;
        int i2;
        AstNode astNode;
        AstNode yield;
        if (!insideFunction()) {
            reportError(i == 4 ? "msg.bad.return" : "msg.bad.yield");
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i3 = tokenStream.lineno;
        int i4 = tokenStream.tokenBeg;
        int i5 = tokenStream.tokenEnd;
        if (i == 73 && this.compilerEnv.getLanguageVersion() >= 200 && peekToken() == 23) {
            consumeToken();
            z2 = true;
        } else {
            z2 = false;
        }
        int peekTokenOrEOL = peekTokenOrEOL();
        if (peekTokenOrEOL == -1 || peekTokenOrEOL == 0 || peekTokenOrEOL == 1 || (peekTokenOrEOL == 73 ? this.compilerEnv.getLanguageVersion() < 200 : peekTokenOrEOL == 85 || peekTokenOrEOL == 87 || peekTokenOrEOL == 89 || peekTokenOrEOL == 91)) {
            i2 = i5;
            astNode = null;
        } else {
            astNode = expr($assertionsDisabled);
            i2 = getNodeEnd(astNode);
        }
        int i6 = this.endFlags;
        if (i == 4) {
            this.endFlags = i6 | (astNode == null ? 2 : 4);
            int i7 = i2 - i4;
            yield = new ReturnStatement(i4, i7, astNode);
            if (nowAllSet(i6, this.endFlags, 6)) {
                addStrictWarning("msg.return.inconsistent", "", i4, i7);
            }
        } else {
            if (!insideFunction()) {
                reportError("msg.bad.yield");
            }
            this.endFlags |= 8;
            yield = new Yield(i4, i2 - i4, astNode, z2);
            setRequiresActivation();
            setIsGenerator();
            if (!z) {
                yield = new ExpressionStatement(yield);
            }
        }
        if (insideFunction() && nowAllSet(i6, this.endFlags, 12) && !((FunctionNode) this.currentScriptOrFn).isES6Generator()) {
            Name functionName = ((FunctionNode) this.currentScriptOrFn).getFunctionName();
            if (functionName == null || functionName.length() == 0) {
                addError("msg.anon.generator.returns", "");
            } else {
                addError("msg.generator.returns", functionName.getIdentifier());
            }
        }
        yield.setLineno(i3);
        return yield;
    }

    private void saveNameTokenData(int i, String str, int i2) {
        this.prevNameTokenStart = i;
        this.prevNameTokenString = str;
        this.prevNameTokenLineno = i2;
    }

    private AstNode shiftExpr() {
        AstNode addExpr = addExpr();
        while (true) {
            int peekToken = peekToken();
            int i = this.ts.tokenBeg;
            switch (peekToken) {
                case 18:
                case 19:
                case 20:
                    consumeToken();
                    addExpr = new InfixExpression(peekToken, addExpr, addExpr(), i);
                default:
                    return addExpr;
            }
        }
    }

    private AstNode statement() {
        int peekTokenOrEOL;
        int i = this.ts.tokenBeg;
        try {
            AstNode statementHelper = statementHelper();
            if (statementHelper != null) {
                if (this.compilerEnv.isStrictMode() && !statementHelper.hasSideEffects()) {
                    int position = statementHelper.getPosition();
                    int max = Math.max(position, lineBeginningFor(position));
                    addStrictWarning(statementHelper instanceof EmptyStatement ? "msg.extra.trailing.semi" : "msg.no.side.effects", "", max, nodeEnd(statementHelper) - max);
                }
                if (peekToken() == 165) {
                    int lineno = statementHelper.getLineno();
                    List<Comment> list = this.scannedComments;
                    if (lineno == list.get(list.size() - 1).getLineno()) {
                        List<Comment> list2 = this.scannedComments;
                        statementHelper.setInlineComment(list2.get(list2.size() - 1));
                        consumeToken();
                    }
                }
                return statementHelper;
            }
        } catch (ParserException unused) {
        }
        do {
            peekTokenOrEOL = peekTokenOrEOL();
            consumeToken();
            if (peekTokenOrEOL == -1 || peekTokenOrEOL == 0 || peekTokenOrEOL == 1) {
                break;
            }
        } while (peekTokenOrEOL != 85);
        return new EmptyStatement(i, this.ts.tokenBeg - i);
    }

    private AstNode statementHelper() {
        AstNode returnOrYield;
        LabeledStatement labeledStatement = this.currentLabel;
        if (labeledStatement != null && labeledStatement.getStatement() != null) {
            this.currentLabel = null;
        }
        int peekToken = peekToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        if (peekToken == -1) {
            consumeToken();
            return makeErrorNode();
        }
        if (peekToken != 4) {
            if (peekToken == 39) {
                returnOrYield = nameOrLabel();
                if (!(returnOrYield instanceof ExpressionStatement)) {
                    return returnOrYield;
                }
            } else if (peekToken == 50) {
                returnOrYield = throwStatement();
            } else if (peekToken != 73) {
                if (peekToken == 88) {
                    return block();
                }
                if (peekToken == 113) {
                    consumeToken();
                    return function(3);
                }
                if (peekToken == 116) {
                    return ifStatement();
                }
                if (peekToken == 118) {
                    return switchStatement();
                }
                if (peekToken == 84) {
                    return tryStatement();
                }
                if (peekToken == 85) {
                    consumeToken();
                    int i2 = this.ts.tokenBeg;
                    EmptyStatement emptyStatement = new EmptyStatement(i2, this.ts.tokenEnd - i2);
                    emptyStatement.setLineno(this.ts.lineno);
                    return emptyStatement;
                }
                if (peekToken != 157) {
                    if (peekToken != 158) {
                        if (peekToken == 164) {
                            consumeToken();
                            TokenStream tokenStream2 = this.ts;
                            int i3 = tokenStream2.tokenBeg;
                            returnOrYield = new KeywordLiteral(i3, tokenStream2.tokenEnd - i3, peekToken);
                            returnOrYield.setLineno(this.ts.lineno);
                        } else {
                            if (peekToken == 165) {
                                List<Comment> list = this.scannedComments;
                                return list.get(list.size() - 1);
                            }
                            switch (peekToken) {
                                case 120:
                                    returnOrYield = defaultXmlNamespace();
                                    break;
                                case Token.WHILE /* 121 */:
                                    return whileLoop();
                                case Token.DO /* 122 */:
                                    return doLoop();
                                case Token.FOR /* 123 */:
                                    return forLoop();
                                case Token.BREAK /* 124 */:
                                    returnOrYield = breakStatement();
                                    break;
                                case Token.CONTINUE /* 125 */:
                                    returnOrYield = continueStatement();
                                    break;
                                case Token.VAR /* 126 */:
                                    break;
                                case Token.WITH /* 127 */:
                                    if (this.inUseStrictDirective) {
                                        reportError("msg.no.with.strict");
                                    }
                                    return withStatement();
                                default:
                                    int i4 = tokenStream.lineno;
                                    returnOrYield = new ExpressionStatement(expr($assertionsDisabled), !insideFunction());
                                    returnOrYield.setLineno(i4);
                                    break;
                            }
                        }
                    }
                    consumeToken();
                    TokenStream tokenStream3 = this.ts;
                    int i5 = tokenStream3.lineno;
                    VariableDeclaration variables = variables(this.currentToken, tokenStream3.tokenBeg, true);
                    variables.setLineno(i5);
                    returnOrYield = variables;
                } else {
                    returnOrYield = letStatement();
                    if (!(returnOrYield instanceof VariableDeclaration) || peekToken() != 85) {
                        return returnOrYield;
                    }
                }
            }
            autoInsertSemicolon(returnOrYield);
            return returnOrYield;
        }
        returnOrYield = returnOrYield(peekToken, $assertionsDisabled);
        autoInsertSemicolon(returnOrYield);
        return returnOrYield;
    }

    private AstNode statements(AstNode astNode) {
        if (this.currentToken != 88 && !this.compilerEnv.isIdeMode()) {
            codeBug();
        }
        int i = this.ts.tokenBeg;
        if (astNode == null) {
            astNode = new Block(i);
        }
        astNode.setLineno(this.ts.lineno);
        while (true) {
            int peekToken = peekToken();
            if (peekToken <= 0 || peekToken == 89) {
                break;
            }
            astNode.addChild(statement());
        }
        astNode.setLength(this.ts.tokenBeg - i);
        return astNode;
    }

    private SwitchStatement switchStatement() {
        boolean z;
        AstNode astNode;
        if (this.currentToken != 118) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        SwitchStatement switchStatement = new SwitchStatement(i);
        if (mustMatchToken(90, "msg.no.paren.switch", true)) {
            switchStatement.setLp(this.ts.tokenBeg - i);
        }
        switchStatement.setLineno(this.ts.lineno);
        switchStatement.setExpression(expr($assertionsDisabled));
        enterSwitch(switchStatement);
        try {
            if (mustMatchToken(91, "msg.no.paren.after.switch", true)) {
                switchStatement.setRp(this.ts.tokenBeg - i);
            }
            mustMatchToken(88, "msg.no.brace.switch", true);
            boolean z2 = false;
            while (true) {
                int nextToken = nextToken();
                TokenStream tokenStream = this.ts;
                int i2 = tokenStream.tokenBeg;
                int i3 = tokenStream.lineno;
                if (nextToken == 89) {
                    switchStatement.setLength(tokenStream.tokenEnd - i);
                    break;
                }
                if (nextToken != 165) {
                    if (nextToken == 119) {
                        AstNode expr = expr($assertionsDisabled);
                        mustMatchToken(Token.COLON, "msg.no.colon.case", true);
                        z = z2;
                        astNode = expr;
                    } else {
                        if (nextToken != 120) {
                            reportError("msg.bad.switch");
                            break;
                        }
                        if (z2) {
                            reportError("msg.double.switch.default");
                        }
                        mustMatchToken(Token.COLON, "msg.no.colon.case", true);
                        astNode = null;
                        z = true;
                    }
                    SwitchCase switchCase = new SwitchCase(i2);
                    switchCase.setExpression(astNode);
                    switchCase.setLength(this.ts.tokenEnd - i);
                    switchCase.setLineno(i3);
                    while (true) {
                        int peekToken = peekToken();
                        if (peekToken == 89 || peekToken == 119 || peekToken == 120 || peekToken == 0) {
                            break;
                        }
                        if (peekToken == 165) {
                            List<Comment> list = this.scannedComments;
                            Comment comment = list.get(list.size() - 1);
                            if (switchCase.getInlineComment() == null && comment.getLineno() == switchCase.getLineno()) {
                                switchCase.setInlineComment(comment);
                            } else {
                                switchCase.addStatement(comment);
                            }
                            consumeToken();
                        } else {
                            switchCase.addStatement(statement());
                        }
                    }
                    switchStatement.addCase(switchCase);
                    z2 = z;
                } else {
                    List<Comment> list2 = this.scannedComments;
                    switchStatement.addChild(list2.get(list2.size() - 1));
                }
            }
            exitSwitch();
            return switchStatement;
        } catch (Throwable th) {
            exitSwitch();
            throw th;
        }
    }

    private AstNode taggedTemplateLiteral(AstNode astNode) {
        AstNode templateLiteral = templateLiteral(true);
        TaggedTemplateLiteral taggedTemplateLiteral = new TaggedTemplateLiteral();
        taggedTemplateLiteral.setTarget(astNode);
        taggedTemplateLiteral.setTemplateLiteral(templateLiteral);
        return taggedTemplateLiteral;
    }

    private AstNode templateLiteral(boolean z) {
        if (this.currentToken != 170) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int i2 = tokenStream.tokenEnd;
        ArrayList arrayList = new ArrayList();
        TemplateLiteral templateLiteral = new TemplateLiteral(i);
        TokenStream tokenStream2 = this.ts;
        int i3 = tokenStream2.tokenBeg + 1;
        int readTemplateLiteral = tokenStream2.readTemplateLiteral(z);
        while (readTemplateLiteral == 172) {
            arrayList.add(createTemplateLiteralCharacters(i3));
            arrayList.add(expr($assertionsDisabled));
            mustMatchToken(89, "msg.syntax", true);
            TokenStream tokenStream3 = this.ts;
            i3 = tokenStream3.tokenBeg + 1;
            readTemplateLiteral = tokenStream3.readTemplateLiteral(z);
        }
        if (readTemplateLiteral == -1) {
            return makeErrorNode();
        }
        arrayList.add(createTemplateLiteralCharacters(i3));
        int i4 = this.ts.tokenEnd;
        templateLiteral.setElements(arrayList);
        templateLiteral.setLength(i4 - i);
        return templateLiteral;
    }

    private ThrowStatement throwStatement() {
        if (this.currentToken != 50) {
            codeBug();
        }
        consumeToken();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int i2 = tokenStream.lineno;
        if (peekTokenOrEOL() == 1) {
            reportError("msg.bad.throw.eol");
        }
        ThrowStatement throwStatement = new ThrowStatement(i, expr($assertionsDisabled));
        throwStatement.setLineno(i2);
        return throwStatement;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private TryStatement tryStatement() {
        boolean z;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        AstNode astNode;
        int i4;
        AstNode astNode2;
        Name name;
        int i5;
        int i6;
        int i7;
        AstNode astNode3;
        if (this.currentToken != 84) {
            codeBug();
        }
        consumeToken();
        Comment andResetJsDoc = getAndResetJsDoc();
        TokenStream tokenStream = this.ts;
        int i8 = tokenStream.tokenBeg;
        int i9 = tokenStream.lineno;
        TryStatement tryStatement = new TryStatement(i8);
        int peekToken = peekToken();
        while (true) {
            z = true;
            if (peekToken != 165) {
                break;
            }
            List<Comment> list = this.scannedComments;
            tryStatement.setInlineComment(list.get(list.size() - 1));
            consumeToken();
            peekToken = peekToken();
        }
        int i10 = 88;
        if (peekToken != 88) {
            reportError("msg.no.brace.try");
        }
        AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(tryStatement);
        int nodeEnd = getNodeEnd(nextStatementAfterInlineComments);
        int peekToken2 = peekToken();
        while (peekToken2 == 165) {
            List<Comment> list2 = this.scannedComments;
            tryStatement.setInlineComment(list2.get(list2.size() - 1));
            consumeToken();
            peekToken2 = peekToken();
        }
        int i11 = Token.CATCH;
        if (peekToken2 == 128) {
            boolean z2 = $assertionsDisabled;
            arrayList = null;
            while (matchToken(i11, z)) {
                int i12 = this.ts.lineno;
                if (z2) {
                    reportError("msg.catch.unreachable");
                }
                int i13 = this.ts.tokenBeg;
                int peekToken3 = peekToken();
                try {
                    if (peekToken3 == i10) {
                        i4 = i8;
                        int i14 = i10;
                        if (this.compilerEnv.getLanguageVersion() >= 200) {
                            matchToken(i14, z);
                        } else {
                            reportError("msg.no.paren.catch");
                        }
                    } else if (peekToken3 != 90) {
                        reportError("msg.no.paren.catch");
                        i4 = i8;
                    } else {
                        matchToken(90, z);
                        i5 = this.ts.tokenBeg;
                        mustMatchToken(39, "msg.bad.catchcond", z);
                        name = createNameNode();
                        Comment andResetJsDoc2 = getAndResetJsDoc();
                        if (andResetJsDoc2 != null) {
                            name.setJsDocNode(andResetJsDoc2);
                        }
                        String identifier = name.getIdentifier();
                        if (this.inUseStrictDirective && ("eval".equals(identifier) || "arguments".equals(identifier))) {
                            reportError("msg.bad.id.strict", identifier);
                        }
                        if (matchToken(Token.IF, z)) {
                            i7 = this.ts.tokenBeg;
                            astNode3 = expr($assertionsDisabled);
                        } else {
                            z2 = z;
                            i7 = -1;
                            astNode3 = null;
                        }
                        i6 = mustMatchToken(91, "msg.bad.catchcond", z) ? this.ts.tokenBeg : -1;
                        i4 = i8;
                        mustMatchToken(88, "msg.no.brace.catchblock", z);
                        astNode2 = astNode3;
                        Scope scope = new Scope(i13);
                        CatchClause catchClause = new CatchClause(i13);
                        catchClause.setLineno(this.ts.lineno);
                        pushScope(scope);
                        statements(scope);
                        popScope();
                        int nodeEnd2 = getNodeEnd(scope);
                        catchClause.setVarName(name);
                        catchClause.setCatchCondition(astNode2);
                        catchClause.setBody(scope);
                        if (i7 != -1) {
                            catchClause.setIfPosition(i7 - i13);
                        }
                        catchClause.setParens(i5, i6);
                        catchClause.setLineno(i12);
                        nodeEnd = !mustMatchToken(89, "msg.no.brace.after.body", true) ? this.ts.tokenEnd : nodeEnd2;
                        catchClause.setLength(nodeEnd - i13);
                        if (arrayList != null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(catchClause);
                        i8 = i4;
                        i11 = Token.CATCH;
                        z = true;
                        i10 = 88;
                    }
                    statements(scope);
                    popScope();
                    int nodeEnd22 = getNodeEnd(scope);
                    catchClause.setVarName(name);
                    catchClause.setCatchCondition(astNode2);
                    catchClause.setBody(scope);
                    if (i7 != -1) {
                    }
                    catchClause.setParens(i5, i6);
                    catchClause.setLineno(i12);
                    if (!mustMatchToken(89, "msg.no.brace.after.body", true)) {
                    }
                    catchClause.setLength(nodeEnd - i13);
                    if (arrayList != null) {
                    }
                    arrayList.add(catchClause);
                    i8 = i4;
                    i11 = Token.CATCH;
                    z = true;
                    i10 = 88;
                } catch (Throwable th) {
                    popScope();
                    throw th;
                }
                i7 = -1;
                i6 = -1;
                i5 = -1;
                name = null;
                astNode2 = null;
                Scope scope2 = new Scope(i13);
                CatchClause catchClause2 = new CatchClause(i13);
                catchClause2.setLineno(this.ts.lineno);
                pushScope(scope2);
            }
            i = i8;
            i2 = Token.FINALLY;
        } else {
            i = i8;
            i2 = Token.FINALLY;
            if (peekToken2 != 129) {
                z = true;
                mustMatchToken(Token.FINALLY, "msg.try.no.catchfinally", true);
            } else {
                z = true;
            }
            arrayList = null;
        }
        if (matchToken(i2, z)) {
            i3 = this.ts.tokenBeg;
            astNode = statement();
            nodeEnd = getNodeEnd(astNode);
        } else {
            i3 = -1;
            astNode = null;
        }
        tryStatement.setLength(nodeEnd - i);
        tryStatement.setTryBlock(nextStatementAfterInlineComments);
        tryStatement.setCatchClauses(arrayList);
        tryStatement.setFinallyBlock(astNode);
        if (i3 != -1) {
            tryStatement.setFinallyPosition(i3 - i);
        }
        tryStatement.setLineno(i9);
        if (andResetJsDoc != null) {
            tryStatement.setJsDocNode(andResetJsDoc);
        }
        return tryStatement;
    }

    private AstNode unaryExpr() {
        int peekToken = peekToken();
        if (peekToken == 165) {
            consumeToken();
            peekToken = peekUntilNonComment(peekToken);
        }
        int i = this.ts.lineno;
        if (peekToken == -1) {
            consumeToken();
            return makeErrorNode();
        }
        if (peekToken != 14) {
            if (peekToken != 130) {
                if (peekToken == 21) {
                    consumeToken();
                    UnaryExpression unaryExpression = new UnaryExpression(28, this.ts.tokenBeg, unaryExpr());
                    unaryExpression.setLineno(i);
                    return unaryExpression;
                }
                if (peekToken == 22) {
                    consumeToken();
                    UnaryExpression unaryExpression2 = new UnaryExpression(29, this.ts.tokenBeg, unaryExpr());
                    unaryExpression2.setLineno(i);
                    return unaryExpression2;
                }
                if (peekToken != 26 && peekToken != 27) {
                    if (peekToken == 31) {
                        consumeToken();
                        UnaryExpression unaryExpression3 = new UnaryExpression(peekToken, this.ts.tokenBeg, unaryExpr());
                        unaryExpression3.setLineno(i);
                        return unaryExpression3;
                    }
                    if (peekToken != 32) {
                        if (peekToken == 110 || peekToken == 111) {
                            consumeToken();
                            UpdateExpression updateExpression = new UpdateExpression(peekToken, this.ts.tokenBeg, memberExpr(true));
                            updateExpression.setLineno(i);
                            checkBadIncDec(updateExpression);
                            return updateExpression;
                        }
                    }
                }
            }
            consumeToken();
            UnaryExpression unaryExpression4 = new UnaryExpression(peekToken, this.ts.tokenBeg, unaryExpr());
            unaryExpression4.setLineno(i);
            return unaryExpression4;
        }
        if (this.compilerEnv.isXmlAvailable()) {
            consumeToken();
            return memberExprTail(true, xmlInitializer());
        }
        AstNode memberExpr = memberExpr(true);
        int peekTokenOrEOL = peekTokenOrEOL();
        if (peekTokenOrEOL != 110 && peekTokenOrEOL != 111) {
            return memberExpr;
        }
        consumeToken();
        UpdateExpression updateExpression2 = new UpdateExpression(peekTokenOrEOL, this.ts.tokenBeg, memberExpr, true);
        updateExpression2.setLineno(i);
        checkBadIncDec(updateExpression2);
        return updateExpression2;
    }

    private VariableDeclaration variables(int i, int i2, boolean z) {
        AstNode destructuringPrimaryExpr;
        int i3;
        Name name;
        VariableDeclaration variableDeclaration = new VariableDeclaration(i2);
        variableDeclaration.setType(i);
        variableDeclaration.setLineno(this.ts.lineno);
        Comment andResetJsDoc = getAndResetJsDoc();
        if (andResetJsDoc != null) {
            variableDeclaration.setJsDocNode(andResetJsDoc);
        }
        do {
            int peekToken = peekToken();
            TokenStream tokenStream = this.ts;
            int i4 = tokenStream.tokenBeg;
            int i5 = tokenStream.tokenEnd;
            AstNode astNode = null;
            if (peekToken == 86 || peekToken == 88) {
                destructuringPrimaryExpr = destructuringPrimaryExpr();
                int nodeEnd = getNodeEnd(destructuringPrimaryExpr);
                if (!(destructuringPrimaryExpr instanceof DestructuringForm)) {
                    reportError("msg.bad.assign.left", i4, nodeEnd - i4);
                }
                markDestructuring(destructuringPrimaryExpr);
                i3 = nodeEnd;
                name = null;
            } else {
                mustMatchToken(39, "msg.bad.var", true);
                Name createNameNode = createNameNode();
                createNameNode.setLineno(this.ts.getLineno());
                if (this.inUseStrictDirective) {
                    String string = this.ts.getString();
                    if ("eval".equals(string) || "arguments".equals(this.ts.getString())) {
                        reportError("msg.bad.id.strict", string);
                    }
                }
                defineSymbol(i, this.ts.getString(), this.inForInit);
                i3 = i5;
                name = createNameNode;
                destructuringPrimaryExpr = null;
            }
            int i6 = this.ts.lineno;
            Comment andResetJsDoc2 = getAndResetJsDoc();
            if (matchToken(93, true)) {
                astNode = assignExpr();
                i3 = getNodeEnd(astNode);
            }
            VariableInitializer variableInitializer = new VariableInitializer(i4, i3 - i4);
            if (destructuringPrimaryExpr != null) {
                if (astNode == null && !this.inForInit) {
                    reportError("msg.destruct.assign.no.init");
                }
                variableInitializer.setTarget(destructuringPrimaryExpr);
            } else {
                variableInitializer.setTarget(name);
            }
            variableInitializer.setInitializer(astNode);
            variableInitializer.setType(i);
            variableInitializer.setJsDocNode(andResetJsDoc2);
            variableInitializer.setLineno(i6);
            variableDeclaration.addVariable(variableInitializer);
        } while (matchToken(92, true));
        variableDeclaration.setLength(i3 - i2);
        variableDeclaration.setIsStatement(z);
        return variableDeclaration;
    }

    private void warnMissingSemi(int i, int i2) {
        if (this.compilerEnv.isStrictMode()) {
            int[] iArr = new int[2];
            String line = this.ts.getLine(i2, iArr);
            if (this.compilerEnv.isIdeMode()) {
                i = Math.max(i, i2 - iArr[1]);
            }
            int i3 = i;
            if (line != null) {
                addStrictWarning("msg.missing.semi", "", i3, i2 - i3, iArr[0], line, iArr[1]);
            } else {
                addStrictWarning("msg.missing.semi", "", i3, i2 - i3);
            }
        }
    }

    private void warnTrailingComma(int i, List<?> list, int i2) {
        if (this.compilerEnv.getWarnTrailingComma()) {
            if (!list.isEmpty()) {
                i = ((AstNode) list.get(0)).getPosition();
            }
            int max = Math.max(i, lineBeginningFor(i2));
            addWarning("msg.extra.trailing.comma", max, i2 - max);
        }
    }

    private WhileLoop whileLoop() {
        if (this.currentToken != 121) {
            codeBug();
        }
        consumeToken();
        int i = this.ts.tokenBeg;
        WhileLoop whileLoop = new WhileLoop(i);
        whileLoop.setLineno(this.ts.lineno);
        enterLoop(whileLoop);
        try {
            ConditionData condition = condition();
            whileLoop.setCondition(condition.condition);
            whileLoop.setParens(condition.lp - i, condition.rp - i);
            AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(whileLoop);
            whileLoop.setLength(getNodeEnd(nextStatementAfterInlineComments) - i);
            restoreRelativeLoopPosition(whileLoop);
            whileLoop.setBody(nextStatementAfterInlineComments);
            return whileLoop;
        } finally {
            exitLoop();
        }
    }

    private WithStatement withStatement() {
        if (this.currentToken != 127) {
            codeBug();
        }
        consumeToken();
        Comment andResetJsDoc = getAndResetJsDoc();
        TokenStream tokenStream = this.ts;
        int i = tokenStream.lineno;
        int i2 = tokenStream.tokenBeg;
        int i3 = mustMatchToken(90, "msg.no.paren.with", true) ? this.ts.tokenBeg : -1;
        AstNode expr = expr($assertionsDisabled);
        int i4 = mustMatchToken(91, "msg.no.paren.after.with", true) ? this.ts.tokenBeg : -1;
        WithStatement withStatement = new WithStatement(i2);
        AstNode nextStatementAfterInlineComments = getNextStatementAfterInlineComments(withStatement);
        withStatement.setLength(getNodeEnd(nextStatementAfterInlineComments) - i2);
        withStatement.setJsDocNode(andResetJsDoc);
        withStatement.setExpression(expr);
        withStatement.setStatement(nextStatementAfterInlineComments);
        withStatement.setParens(i3, i4);
        withStatement.setLineno(i);
        return withStatement;
    }

    private XmlElemRef xmlElemRef(int i, Name name, int i2) {
        int i3 = this.ts.tokenBeg;
        int i4 = -1;
        int i5 = i != -1 ? i : i3;
        AstNode expr = expr($assertionsDisabled);
        int nodeEnd = getNodeEnd(expr);
        if (mustMatchToken(87, "msg.no.bracket.index", true)) {
            TokenStream tokenStream = this.ts;
            i4 = tokenStream.tokenBeg;
            nodeEnd = tokenStream.tokenEnd;
        }
        XmlElemRef xmlElemRef = new XmlElemRef(i5, nodeEnd - i5);
        xmlElemRef.setNamespace(name);
        xmlElemRef.setColonPos(i2);
        xmlElemRef.setAtPos(i);
        xmlElemRef.setExpression(expr);
        xmlElemRef.setBrackets(i3, i4);
        return xmlElemRef;
    }

    private AstNode xmlInitializer() {
        if (this.currentToken != 14) {
            codeBug();
        }
        TokenStream tokenStream = this.ts;
        int i = tokenStream.tokenBeg;
        int firstXMLToken = tokenStream.getFirstXMLToken();
        if (firstXMLToken != 149 && firstXMLToken != 152) {
            reportError("msg.syntax");
            return makeErrorNode();
        }
        XmlLiteral xmlLiteral = new XmlLiteral(i);
        xmlLiteral.setLineno(this.ts.lineno);
        while (firstXMLToken == 149) {
            TokenStream tokenStream2 = this.ts;
            xmlLiteral.addFragment(new XmlString(tokenStream2.tokenBeg, tokenStream2.getString()));
            mustMatchToken(88, "msg.syntax", true);
            int i2 = this.ts.tokenBeg;
            AstNode emptyExpression = peekToken() == 89 ? new EmptyExpression(i2, this.ts.tokenEnd - i2) : expr($assertionsDisabled);
            mustMatchToken(89, "msg.syntax", true);
            XmlExpression xmlExpression = new XmlExpression(i2, emptyExpression);
            xmlExpression.setIsXmlAttribute(this.ts.isXMLAttribute());
            xmlExpression.setLength(this.ts.tokenEnd - i2);
            xmlLiteral.addFragment(xmlExpression);
            firstXMLToken = this.ts.getNextXMLToken();
        }
        if (firstXMLToken != 152) {
            reportError("msg.syntax");
            return makeErrorNode();
        }
        TokenStream tokenStream3 = this.ts;
        xmlLiteral.addFragment(new XmlString(tokenStream3.tokenBeg, tokenStream3.getString()));
        return xmlLiteral;
    }

    public void addError(String str, String str2, int i, int i2) {
        String str3;
        int i3;
        int i4;
        this.syntaxErrorCount++;
        String lookupMessage = lookupMessage(str, str2);
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.error(lookupMessage, this.sourceURI, i, i2);
            return;
        }
        TokenStream tokenStream = this.ts;
        if (tokenStream != null) {
            int lineno = tokenStream.getLineno();
            str3 = this.ts.getLine();
            i4 = this.ts.getOffset();
            i3 = lineno;
        } else {
            str3 = "";
            i3 = 1;
            i4 = 1;
        }
        this.errorReporter.error(lookupMessage, this.sourceURI, i3, str3, i4);
    }

    public void addStrictWarning(String str, String str2) {
        int i;
        int i2;
        TokenStream tokenStream = this.ts;
        if (tokenStream != null) {
            i = tokenStream.tokenBeg;
            i2 = tokenStream.tokenEnd - i;
        } else {
            i = -1;
            i2 = -1;
        }
        addStrictWarning(str, str2, i, i2);
    }

    public void addWarning(String str, String str2, int i, int i2) {
        String lookupMessage = lookupMessage(str, str2);
        if (this.compilerEnv.reportWarningAsError()) {
            addError(str, str2, i, i2);
            return;
        }
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.warning(lookupMessage, this.sourceURI, i, i2);
            return;
        }
        TokenStream tokenStream = this.ts;
        ErrorReporter errorReporter = this.errorReporter;
        if (tokenStream != null) {
            errorReporter.warning(lookupMessage, this.sourceURI, tokenStream.getLineno(), this.ts.getLine(), this.ts.getOffset());
        } else {
            errorReporter.warning(lookupMessage, this.sourceURI, 1, "", 1);
        }
    }

    public void checkActivationName(String str, int i) {
        if (insideFunction()) {
            if ((!"arguments".equals(str) || ((FunctionNode) this.currentScriptOrFn).getFunctionType() == 4) && ((this.compilerEnv.getActivationNames() == null || !this.compilerEnv.getActivationNames().contains(str)) && !("length".equals(str) && i == 33 && this.compilerEnv.getLanguageVersion() == 120))) {
                return;
            }
            setRequiresActivation();
        }
    }

    public void checkMutableReference(Node node) {
        if ((node.getIntProp(16, 0) & 4) != 0) {
            reportError("msg.bad.assign.left");
        }
    }

    public Node createDestructuringAssignment(int i, Node node, Node node2) {
        String nextTempName = this.currentScriptOrFn.getNextTempName();
        Node destructuringAssignmentHelper = destructuringAssignmentHelper(i, node, node2, nextTempName);
        destructuringAssignmentHelper.getLastChild().addChildToBack(createName(nextTempName));
        return destructuringAssignmentHelper;
    }

    public Node createName(int i, String str, Node node) {
        Node createName = createName(str);
        createName.setType(i);
        if (node != null) {
            createName.addChildToBack(node);
        }
        return createName;
    }

    public Node createNumber(double d) {
        return Node.newNumber(d);
    }

    public PerFunctionVariables createPerFunctionVariables(FunctionNode functionNode) {
        return new PerFunctionVariables(functionNode);
    }

    public Scope createScopeNode(int i, int i2) {
        Scope scope = new Scope();
        scope.setType(i);
        scope.setLineno(i2);
        return scope;
    }

    public void defineSymbol(int i, String str, boolean z) {
        if (str == null) {
            if (this.compilerEnv.isIdeMode()) {
                return;
            } else {
                codeBug();
            }
        }
        Scope definingScope = this.currentScope.getDefiningScope(str);
        org.mozilla.javascript.ast.Symbol symbol = definingScope != null ? definingScope.getSymbol(str) : null;
        int declType = symbol != null ? symbol.getDeclType() : -1;
        String str2 = "msg.var.redecl";
        if (symbol != null && (declType == 158 || i == 158 || (definingScope == this.currentScope && declType == 157))) {
            if (declType == 158) {
                str2 = "msg.const.redecl";
            } else if (declType == 157) {
                str2 = "msg.let.redecl";
            } else if (declType != 126) {
                str2 = declType == 113 ? "msg.fn.redecl" : "msg.parm.redecl";
            }
            addError(str2, str);
            return;
        }
        if (i == 90) {
            if (symbol != null) {
                addWarning("msg.dup.parms", str);
            }
            this.currentScriptOrFn.putSymbol(new org.mozilla.javascript.ast.Symbol(i, str));
            return;
        }
        if (i != 113 && i != 126) {
            if (i == 157) {
                if (z || !(this.currentScope.getType() == 116 || (this.currentScope instanceof Loop))) {
                    this.currentScope.putSymbol(new org.mozilla.javascript.ast.Symbol(i, str));
                    return;
                } else {
                    addError("msg.let.decl.not.in.block");
                    return;
                }
            }
            if (i != 158) {
                throw codeBug();
            }
        }
        if (symbol == null) {
            this.currentScriptOrFn.putSymbol(new org.mozilla.javascript.ast.Symbol(i, str));
        } else if (declType == 126) {
            addStrictWarning("msg.var.redecl", str);
        } else if (declType == 90) {
            addStrictWarning("msg.var.hides.arg", str);
        }
    }

    public boolean destructuringArray(ArrayLiteral arrayLiteral, int i, String str, Node node, List<String> list) {
        int i2 = i == 158 ? Token.SETCONST : 8;
        int i3 = 0;
        boolean z = true;
        for (AstNode astNode : arrayLiteral.getElements()) {
            if (astNode.getType() == 132) {
                i3++;
            } else {
                Node node2 = new Node(36, createName(str), createNumber(i3));
                if (astNode.getType() == 39) {
                    String string = astNode.getString();
                    node.addChildToBack(new Node(i2, createName(49, string, null), node2));
                    if (i != -1) {
                        defineSymbol(i, string, true);
                        list.add(string);
                    }
                } else {
                    node.addChildToBack(destructuringAssignmentHelper(i, astNode, node2, this.currentScriptOrFn.getNextTempName()));
                }
                i3++;
                z = false;
            }
        }
        return z;
    }

    public Node destructuringAssignmentHelper(int i, Node node, Node node2, String str) {
        Parser parser;
        Scope createScopeNode = createScopeNode(Token.LETEXPR, node.getLineno());
        createScopeNode.addChildToFront(new Node(Token.LET, createName(39, str, node2)));
        try {
            pushScope(createScopeNode);
            boolean z = true;
            defineSymbol(Token.LET, str, true);
            popScope();
            Node node3 = new Node(92);
            createScopeNode.addChildToBack(node3);
            ArrayList arrayList = new ArrayList();
            int type = node.getType();
            if (type == 33 || type == 36) {
                parser = this;
                if (i == 126 || i == 157 || i == 158) {
                    parser.reportError("msg.bad.assign.left");
                }
                node3.addChildToBack(parser.simpleAssignment(node, parser.createName(str)));
            } else if (type == 66) {
                parser = this;
                z = parser.destructuringArray((ArrayLiteral) node, i, str, node3, arrayList);
            } else if (type != 67) {
                reportError("msg.bad.assign.left");
                parser = this;
            } else {
                parser = this;
                z = parser.destructuringObject((ObjectLiteral) node, i, str, node3, arrayList);
            }
            if (z) {
                node3.addChildToBack(parser.createNumber(0.0d));
            }
            createScopeNode.putProp(22, arrayList);
            return createScopeNode;
        } catch (Throwable th) {
            popScope();
            throw th;
        }
    }

    public boolean destructuringObject(ObjectLiteral objectLiteral, int i, String str, Node node, List<String> list) {
        Node node2;
        int i2 = i == 158 ? Token.SETCONST : 8;
        boolean z = true;
        for (ObjectProperty objectProperty : objectLiteral.getElements()) {
            TokenStream tokenStream = this.ts;
            int i3 = tokenStream != null ? tokenStream.lineno : 0;
            AstNode left = objectProperty.getLeft();
            if (left instanceof Name) {
                node2 = new Node(33, createName(str), Node.newString(((Name) left).getIdentifier()));
            } else if (left instanceof StringLiteral) {
                node2 = new Node(33, createName(str), Node.newString(((StringLiteral) left).getValue()));
            } else {
                if (!(left instanceof NumberLiteral)) {
                    throw codeBug();
                }
                node2 = new Node(36, createName(str), createNumber((int) ((NumberLiteral) left).getNumber()));
            }
            node2.setLineno(i3);
            AstNode right = objectProperty.getRight();
            if (right.getType() == 39) {
                String identifier = ((Name) right).getIdentifier();
                node.addChildToBack(new Node(i2, createName(49, identifier, null), node2));
                if (i != -1) {
                    defineSymbol(i, identifier, true);
                    list.add(identifier);
                }
            } else {
                node.addChildToBack(destructuringAssignmentHelper(i, right, node2, this.currentScriptOrFn.getNextTempName()));
            }
            z = false;
        }
        return z;
    }

    public boolean eof() {
        return this.ts.eof();
    }

    public boolean inUseStrictDirective() {
        return this.inUseStrictDirective;
    }

    public boolean insideFunction() {
        if (this.nestingOfFunction != 0) {
            return true;
        }
        return $assertionsDisabled;
    }

    public String lookupMessage(String str, String str2) {
        return str2 == null ? ScriptRuntime.getMessageById(str, new Object[0]) : ScriptRuntime.getMessageById(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void markDestructuring(AstNode astNode) {
        if (astNode instanceof DestructuringForm) {
            ((DestructuringForm) astNode).setIsDestructuring(true);
        } else if (astNode instanceof ParenthesizedExpression) {
            markDestructuring(((ParenthesizedExpression) astNode).getExpression());
        }
    }

    public void popScope() {
        this.currentScope = this.currentScope.getParentScope();
    }

    public void pushScope(Scope scope) {
        Scope parentScope = scope.getParentScope();
        Scope scope2 = this.currentScope;
        if (parentScope == null) {
            scope2.addChildScope(scope);
        } else if (parentScope != scope2) {
            codeBug();
        }
        this.currentScope = scope;
    }

    public AstNode removeParens(AstNode astNode) {
        while (astNode instanceof ParenthesizedExpression) {
            astNode = ((ParenthesizedExpression) astNode).getExpression();
        }
        return astNode;
    }

    public void reportError(String str, String str2, int i, int i2) {
        addError(str, str2, i, i2);
        if (!this.compilerEnv.recoverFromErrors()) {
            throw new ParserException();
        }
    }

    public void setDefaultUseStrictDirective(boolean z) {
        this.defaultUseStrictDirective = z;
    }

    public void setIsGenerator() {
        if (insideFunction()) {
            ((FunctionNode) this.currentScriptOrFn).setIsGenerator();
        }
    }

    public void setRequiresActivation() {
        if (insideFunction()) {
            ((FunctionNode) this.currentScriptOrFn).setRequiresActivation();
        }
    }

    public Node simpleAssignment(Node node, Node node2) {
        Node firstChild;
        Node lastChild;
        int i;
        int type = node.getType();
        if (type != 33 && type != 36) {
            if (type != 39) {
                if (type != 68) {
                    throw codeBug();
                }
                Node firstChild2 = node.getFirstChild();
                checkMutableReference(firstChild2);
                return new Node(69, firstChild2, node2);
            }
            String identifier = ((Name) node).getIdentifier();
            if (this.inUseStrictDirective && ("eval".equals(identifier) || "arguments".equals(identifier))) {
                reportError("msg.bad.id.strict", identifier);
            }
            node.setType(49);
            return new Node(8, node, node2);
        }
        if (node instanceof PropertyGet) {
            PropertyGet propertyGet = (PropertyGet) node;
            firstChild = propertyGet.getTarget();
            lastChild = propertyGet.getProperty();
        } else if (node instanceof ElementGet) {
            ElementGet elementGet = (ElementGet) node;
            firstChild = elementGet.getTarget();
            lastChild = elementGet.getElement();
        } else {
            firstChild = node.getFirstChild();
            lastChild = node.getLastChild();
        }
        if (type == 33) {
            lastChild.setType(41);
            i = 35;
        } else {
            i = 37;
        }
        return new Node(i, firstChild, lastChild, node2);
    }

    public Node createName(String str) {
        checkActivationName(str, 39);
        return Node.newString(39, str);
    }

    public void addStrictWarning(String str, String str2, int i, int i2) {
        if (this.compilerEnv.isStrictMode()) {
            addWarning(str, str2, i, i2);
        }
    }

    private void addStrictWarning(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        if (this.compilerEnv.isStrictMode()) {
            addWarning(str, str2, i, i2, i3, str3, i4);
        }
    }

    private boolean mustMatchToken(int i, String str, int i2, int i3, boolean z) {
        if (matchToken(i, z)) {
            return true;
        }
        reportError(str, i2, i3);
        return $assertionsDisabled;
    }

    public String lookupMessage(String str) {
        return lookupMessage(str, null);
    }

    public void reportError(String str, String str2) {
        TokenStream tokenStream = this.ts;
        if (tokenStream == null) {
            reportError(str, str2, 1, 1);
        } else {
            int i = tokenStream.tokenBeg;
            reportError(str, str2, i, tokenStream.tokenEnd - i);
        }
    }

    public void reportError(String str, int i, int i2) {
        reportError(str, null, i, i2);
    }

    public Parser(CompilerEnvirons compilerEnvirons) {
        this(compilerEnvirons, compilerEnvirons.getErrorReporter());
    }

    public void reportError(String str) {
        reportError(str, null);
    }

    public Parser() {
        this(new CompilerEnvirons());
    }

    public void addError(String str, int i, int i2) {
        addError(str, null, i, i2);
    }

    public void addError(String str, String str2) {
        TokenStream tokenStream = this.ts;
        if (tokenStream == null) {
            addError(str, str2, 0, 0);
        } else {
            int i = tokenStream.tokenBeg;
            addError(str, str2, i, tokenStream.tokenEnd - i);
        }
    }

    public void addError(String str, int i) {
        addError(str, Character.toString((char) i));
    }

    private AstNode statements() {
        return statements(null);
    }

    public void addError(String str) {
        TokenStream tokenStream = this.ts;
        if (tokenStream == null) {
            addError(str, 0, 0);
        } else {
            int i = tokenStream.tokenBeg;
            addError(str, i, tokenStream.tokenEnd - i);
        }
    }

    private Name createNameNode() {
        return createNameNode($assertionsDisabled, 39);
    }

    public void addWarning(String str, int i, int i2) {
        addWarning(str, null, i, i2);
    }

    public void addWarning(String str, String str2) {
        int i;
        int i2;
        TokenStream tokenStream = this.ts;
        if (tokenStream != null) {
            i = tokenStream.tokenBeg;
            i2 = tokenStream.tokenEnd - i;
        } else {
            i = -1;
            i2 = -1;
        }
        addWarning(str, str2, i, i2);
    }

    private void addError(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        this.syntaxErrorCount++;
        String lookupMessage = lookupMessage(str, str2);
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.error(lookupMessage, this.sourceURI, i, i2);
        } else {
            this.errorReporter.error(lookupMessage, this.sourceURI, i3, str3, i4);
        }
    }

    private void addWarning(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        String lookupMessage = lookupMessage(str, str2);
        if (this.compilerEnv.reportWarningAsError()) {
            addError(str, str2, i, i2, i3, str3, i4);
            return;
        }
        IdeErrorReporter ideErrorReporter = this.errorCollector;
        if (ideErrorReporter != null) {
            ideErrorReporter.warning(lookupMessage, this.sourceURI, i, i2);
        } else {
            this.errorReporter.warning(lookupMessage, this.sourceURI, i3, str3, i4);
        }
    }

    private AstNode generatorExpression(AstNode astNode, int i) {
        return generatorExpression(astNode, i, $assertionsDisabled);
    }

    public void defineSymbol(int i, String str) {
        defineSymbol(i, str, $assertionsDisabled);
    }

    @Deprecated
    public AstRoot parse(Reader reader, String str, int i) {
        if (!this.parseFinished) {
            if (this.compilerEnv.isIdeMode()) {
                return parse(Kit.readReader(reader), str, i);
            }
            try {
                this.sourceURI = str;
                this.ts = new TokenStream(this, reader, null, i);
                return parse();
            } finally {
                this.parseFinished = true;
            }
        }
        xd5R7wH.UgSSdblux("parser reused");
        return null;
    }

    public AstRoot parse(String str, String str2, int i) {
        if (!this.parseFinished) {
            this.sourceURI = str2;
            if (this.compilerEnv.isIdeMode()) {
                this.sourceChars = str.toCharArray();
            }
            this.ts = new TokenStream(this, null, str, i);
            try {
                try {
                    return parse();
                } catch (IOException unused) {
                    throw new IllegalStateException();
                }
            } finally {
                this.parseFinished = true;
            }
        }
        xd5R7wH.UgSSdblux("parser reused");
        return null;
    }

    private FunctionNode function(int i) {
        return function(i, $assertionsDisabled);
    }
}
