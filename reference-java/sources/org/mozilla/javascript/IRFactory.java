package org.mozilla.javascript;

import defpackage.w0AmcI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Parser;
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
import org.mozilla.javascript.ast.ConditionalExpression;
import org.mozilla.javascript.ast.ContinueStatement;
import org.mozilla.javascript.ast.DestructuringForm;
import org.mozilla.javascript.ast.DoLoop;
import org.mozilla.javascript.ast.ElementGet;
import org.mozilla.javascript.ast.EmptyExpression;
import org.mozilla.javascript.ast.ExpressionStatement;
import org.mozilla.javascript.ast.ForInLoop;
import org.mozilla.javascript.ast.ForLoop;
import org.mozilla.javascript.ast.FunctionCall;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.GeneratorExpression;
import org.mozilla.javascript.ast.GeneratorExpressionLoop;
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
import org.mozilla.javascript.ast.XmlFragment;
import org.mozilla.javascript.ast.XmlLiteral;
import org.mozilla.javascript.ast.XmlMemberGet;
import org.mozilla.javascript.ast.XmlPropRef;
import org.mozilla.javascript.ast.XmlRef;
import org.mozilla.javascript.ast.XmlString;
import org.mozilla.javascript.ast.Yield;

/* loaded from: classes2.dex */
public final class IRFactory {
    private static final int ALWAYS_FALSE_BOOLEAN = -1;
    private static final int ALWAYS_TRUE_BOOLEAN = 1;
    private static final int LOOP_DO_WHILE = 0;
    private static final int LOOP_FOR = 2;
    private static final int LOOP_WHILE = 1;
    private Decompiler decompiler;
    private Parser parser;

    public IRFactory(CompilerEnvirons compilerEnvirons, ErrorReporter errorReporter) {
        this.decompiler = new Decompiler();
        this.parser = new Parser(compilerEnvirons, errorReporter);
    }

    private static void addSwitchCase(Node node, Node node2, Node node3) {
        if (node.getType() != 133) {
            throw Kit.codeBug();
        }
        Jump jump = (Jump) node.getFirstChild();
        if (jump.getType() != 118) {
            throw Kit.codeBug();
        }
        Node newTarget = Node.newTarget();
        if (node2 != null) {
            Jump jump2 = new Jump(Token.CASE, node2);
            jump2.target = newTarget;
            jump.addChildToBack(jump2);
        } else {
            jump.setDefault(newTarget);
        }
        node.addChildToBack(newTarget);
        node.addChildToBack(node3);
    }

    private Node arrayCompTransformHelper(ArrayComprehension arrayComprehension, String str) {
        String str2;
        this.decompiler.addToken(86);
        int lineno = arrayComprehension.getLineno();
        Node transform = transform(arrayComprehension.getResult());
        List<ArrayComprehensionLoop> loops = arrayComprehension.getLoops();
        int size = loops.size();
        Node[] nodeArr = new Node[size];
        Node[] nodeArr2 = new Node[size];
        int i = 0;
        Node node = transform;
        for (int i2 = 0; i2 < size; i2++) {
            ArrayComprehensionLoop arrayComprehensionLoop = loops.get(i2);
            this.decompiler.addName(" ");
            this.decompiler.addToken(Token.FOR);
            if (arrayComprehensionLoop.isForEach()) {
                this.decompiler.addName("each ");
            }
            this.decompiler.addToken(90);
            AstNode iterator = arrayComprehensionLoop.getIterator();
            if (iterator.getType() == 39) {
                str2 = iterator.getString();
                this.decompiler.addName(str2);
            } else {
                decompile(iterator);
                String nextTempName = this.parser.currentScriptOrFn.getNextTempName();
                this.parser.defineSymbol(90, nextTempName, false);
                node = createBinary(92, createAssignment(93, iterator, this.parser.createName(nextTempName)), node);
                str2 = nextTempName;
            }
            Node createName = this.parser.createName(str2);
            this.parser.defineSymbol(Token.LET, str2, false);
            nodeArr[i2] = createName;
            boolean isForOf = arrayComprehensionLoop.isForOf();
            Decompiler decompiler = this.decompiler;
            if (isForOf) {
                decompiler.addName("of ");
            } else {
                decompiler.addToken(52);
            }
            nodeArr2[i2] = transform(arrayComprehensionLoop.getIteratedObject());
            this.decompiler.addToken(91);
        }
        Node createCallOrNew = createCallOrNew(38, createPropertyGet(this.parser.createName(str), null, "push", 0));
        Node node2 = new Node(Token.EXPR_VOID, createCallOrNew, lineno);
        if (arrayComprehension.getFilter() != null) {
            this.decompiler.addName(" ");
            this.decompiler.addToken(Token.IF);
            this.decompiler.addToken(90);
            node2 = createIf(transform(arrayComprehension.getFilter()), node2, null, lineno);
            this.decompiler.addToken(91);
        }
        Node node3 = node2;
        int i3 = size - 1;
        int i4 = 0;
        while (i3 >= 0) {
            try {
                ArrayComprehensionLoop arrayComprehensionLoop2 = loops.get(i3);
                Scope createLoopNode = createLoopNode(null, arrayComprehensionLoop2.getLineno());
                this.parser.pushScope(createLoopNode);
                int i5 = i4 + 1;
                try {
                    node3 = createForIn(Token.LET, createLoopNode, nodeArr[i3], nodeArr2[i3], node3, arrayComprehensionLoop2.isForEach(), arrayComprehensionLoop2.isForOf());
                    i3--;
                    i4 = i5;
                } catch (Throwable th) {
                    th = th;
                    i4 = i5;
                    while (i < i4) {
                        this.parser.popScope();
                        i++;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        while (i < i4) {
            this.parser.popScope();
            i++;
        }
        this.decompiler.addToken(87);
        createCallOrNew.addChildToBack(node);
        return node3;
    }

    private static void closeSwitch(Node node) {
        if (node.getType() != 133) {
            throw Kit.codeBug();
        }
        Jump jump = (Jump) node.getFirstChild();
        if (jump.getType() != 118) {
            throw Kit.codeBug();
        }
        Node newTarget = Node.newTarget();
        jump.target = newTarget;
        Node node2 = jump.getDefault();
        if (node2 == null) {
            node2 = newTarget;
        }
        node.addChildAfter(makeJump(5, node2), jump);
        node.addChildToBack(newTarget);
    }

    private Node createAssignment(int i, Node node, Node node2) {
        int i2;
        Node makeReference = makeReference(node);
        if (makeReference == null) {
            if (node.getType() != 66 && node.getType() != 67) {
                this.parser.reportError("msg.bad.assign.left");
                return node2;
            }
            Parser parser = this.parser;
            if (i == 93) {
                return parser.createDestructuringAssignment(-1, node, node2);
            }
            parser.reportError("msg.bad.destruct.op");
            return node2;
        }
        switch (i) {
            case 93:
                return this.parser.simpleAssignment(makeReference, node2);
            case Token.ASSIGN_BITOR /* 94 */:
                i2 = 9;
                break;
            case Token.ASSIGN_BITXOR /* 95 */:
                i2 = 10;
                break;
            case Token.ASSIGN_BITAND /* 96 */:
                i2 = 11;
                break;
            case Token.ASSIGN_LSH /* 97 */:
                i2 = 18;
                break;
            case Token.ASSIGN_RSH /* 98 */:
                i2 = 19;
                break;
            case Token.ASSIGN_URSH /* 99 */:
                i2 = 20;
                break;
            case 100:
                i2 = 21;
                break;
            case Token.ASSIGN_SUB /* 101 */:
                i2 = 22;
                break;
            case Token.ASSIGN_MUL /* 102 */:
                i2 = 23;
                break;
            case Token.ASSIGN_DIV /* 103 */:
                i2 = 24;
                break;
            case Token.ASSIGN_MOD /* 104 */:
                i2 = 25;
                break;
            case 105:
                i2 = 75;
                break;
            default:
                throw Kit.codeBug();
        }
        int type = makeReference.getType();
        if (type == 33 || type == 36) {
            return new Node(type == 33 ? Token.SETPROP_OP : Token.SETELEM_OP, makeReference.getFirstChild(), makeReference.getLastChild(), new Node(i2, new Node(Token.USE_STACK), node2));
        }
        if (type == 39) {
            return new Node(8, Node.newString(49, makeReference.getString()), new Node(i2, makeReference, node2));
        }
        if (type != 68) {
            throw Kit.codeBug();
        }
        Node firstChild = makeReference.getFirstChild();
        this.parser.checkMutableReference(firstChild);
        return new Node(Token.SET_REF_OP, firstChild, new Node(i2, new Node(Token.USE_STACK), node2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f1, code lost:
    
        if (r0 == 1) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fd, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00fb, code lost:
    
        if (r0 == (-1)) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Node createBinary(int i, Node node, Node node2) {
        String numberToString;
        if (i == 108) {
            int isAlwaysDefinedBoolean = isAlwaysDefinedBoolean(node);
            if (isAlwaysDefinedBoolean != 1) {
            }
            return node;
        }
        if (i == 109) {
            int isAlwaysDefinedBoolean2 = isAlwaysDefinedBoolean(node);
            if (isAlwaysDefinedBoolean2 != -1) {
            }
            return node;
        }
        switch (i) {
            case 21:
                int i2 = node.type;
                if (i2 == 41) {
                    int i3 = node2.type;
                    if (i3 == 41) {
                        numberToString = node2.getString();
                    } else if (i3 == 40) {
                        numberToString = ScriptRuntime.numberToString(node2.getDouble(), 10);
                    }
                    node.setString(node.getString().concat(numberToString));
                    return node;
                }
                if (i2 == 40) {
                    int i4 = node2.type;
                    if (i4 == 40) {
                        node.setDouble(node2.getDouble() + node.getDouble());
                        return node;
                    }
                    if (i4 == 41) {
                        node2.setString(ScriptRuntime.numberToString(node.getDouble(), 10).concat(node2.getString()));
                        return node2;
                    }
                }
                break;
            case 22:
                if (node.type == 40) {
                    double d = node.getDouble();
                    if (node2.type == 40) {
                        node.setDouble(d - node2.getDouble());
                        return node;
                    }
                    if (d == 0.0d) {
                        return new Node(29, node2);
                    }
                } else if (node2.type == 40 && node2.getDouble() == 0.0d) {
                    return new Node(28, node);
                }
                break;
            case 23:
                if (node.type == 40) {
                    double d2 = node.getDouble();
                    if (node2.type == 40) {
                        node.setDouble(node2.getDouble() * d2);
                        return node;
                    }
                    if (d2 == 1.0d) {
                        return new Node(28, node2);
                    }
                } else if (node2.type == 40 && node2.getDouble() == 1.0d) {
                    return new Node(28, node);
                }
                break;
            case 24:
                if (node2.type == 40) {
                    double d3 = node2.getDouble();
                    if (node.type == 40) {
                        node.setDouble(node.getDouble() / d3);
                        return node;
                    }
                    if (d3 == 1.0d) {
                        return new Node(28, node);
                    }
                }
                break;
        }
        return new Node(i, node, node2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r7.getLastChild().getString().equals("eval") != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Node createCallOrNew(int i, Node node) {
        int i2 = 1;
        if (node.getType() == 39) {
            String string = node.getString();
            if (!string.equals("eval")) {
                if (string.equals("With")) {
                    i2 = 2;
                }
                i2 = 0;
            }
        } else {
            if (node.getType() == 33) {
            }
            i2 = 0;
        }
        Node node2 = new Node(i, node);
        if (i2 != 0) {
            this.parser.setRequiresActivation();
            node2.putIntProp(10, i2);
        }
        return node2;
    }

    private Node createCatch(Node node, Node node2, Node node3, int i) {
        if (node == null) {
            node = new Node(Token.EMPTY);
        }
        Node node4 = node;
        if (node2 == null) {
            node2 = new Node(Token.EMPTY);
        }
        return new Node(Token.CATCH, node4, node2, node3, i);
    }

    private static Node createCondExpr(Node node, Node node2, Node node3) {
        int isAlwaysDefinedBoolean = isAlwaysDefinedBoolean(node);
        return isAlwaysDefinedBoolean == 1 ? node2 : isAlwaysDefinedBoolean == -1 ? node3 : new Node(Token.HOOK, node, node2, node3);
    }

    private Node createElementGet(Node node, String str, Node node2, int i) {
        if (str != null || i != 0) {
            return createMemberRefGet(node, str, node2, i);
        }
        if (node != null) {
            return new Node(36, node, node2);
        }
        throw Kit.codeBug();
    }

    private static Node createExprStatementNoReturn(Node node, int i) {
        return new Node(Token.EXPR_VOID, node, i);
    }

    private static Node createFor(Scope scope, Node node, Node node2, Node node3, Node node4) {
        if (node.getType() != 157) {
            return createLoop(scope, 2, node4, node2, node, node3);
        }
        Scope splitScope = Scope.splitScope(scope);
        splitScope.setType(Token.LET);
        splitScope.addChildrenToBack(node);
        splitScope.addChildToBack(createLoop(scope, 2, node4, node2, new Node(Token.EMPTY), node3));
        return splitScope;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Node createForIn(int i, Node node, Node node2, Node node3, Node node4, boolean z, boolean z2) {
        int type;
        Node node5;
        Node simpleAssignment;
        int type2 = node2.getType();
        if (type2 != 126 && type2 != 157) {
            if (type2 == 66 || type2 == 67) {
                r9 = node2 instanceof ArrayLiteral ? ((ArrayLiteral) node2).getDestructuringLength() : 0;
                node5 = node2;
                type = type2;
                Node node6 = new Node(Token.LOCAL_BLOCK);
                Node node7 = new Node(!z ? 59 : z2 ? 61 : type2 != -1 ? 60 : 58, node3);
                node7.putProp(3, node6);
                Node node8 = new Node(62);
                node8.putProp(3, node6);
                Node node9 = new Node(63);
                node9.putProp(3, node6);
                Node node10 = new Node(Token.BLOCK);
                Parser parser = this.parser;
                if (type2 == -1) {
                }
                node10.addChildToBack(new Node(Token.EXPR_VOID, simpleAssignment));
                node10.addChildToBack(node4);
                Node createLoop = createLoop((Jump) node, 1, node10, node8, null, null);
                createLoop.addChildToFront(node7);
                if (type != 126) {
                }
                createLoop.addChildToFront(node2);
                node6.addChildToBack(createLoop);
                return node6;
            }
            node5 = makeReference(node2);
            if (node5 == null) {
                this.parser.reportError("msg.bad.for.in.lhs");
                return null;
            }
            type = type2;
            type2 = -1;
            Node node62 = new Node(Token.LOCAL_BLOCK);
            Node node72 = new Node(!z ? 59 : z2 ? 61 : type2 != -1 ? 60 : 58, node3);
            node72.putProp(3, node62);
            Node node82 = new Node(62);
            node82.putProp(3, node62);
            Node node92 = new Node(63);
            node92.putProp(3, node62);
            Node node102 = new Node(Token.BLOCK);
            Parser parser2 = this.parser;
            if (type2 == -1) {
            }
            node102.addChildToBack(new Node(Token.EXPR_VOID, simpleAssignment));
            node102.addChildToBack(node4);
            Node createLoop2 = createLoop((Jump) node, 1, node102, node82, null, null);
            createLoop2.addChildToFront(node72);
            if (type != 126) {
            }
            createLoop2.addChildToFront(node2);
            node62.addChildToBack(createLoop2);
            return node62;
        }
        Node lastChild = node2.getLastChild();
        type = lastChild.getType();
        if (type != 66 && type != 67) {
            if (type != 39) {
                this.parser.reportError("msg.bad.for.in.lhs");
                return null;
            }
            type = type2;
            node5 = Node.newString(39, lastChild.getString());
            type2 = -1;
            Node node622 = new Node(Token.LOCAL_BLOCK);
            Node node722 = new Node(!z ? 59 : z2 ? 61 : type2 != -1 ? 60 : 58, node3);
            node722.putProp(3, node622);
            Node node822 = new Node(62);
            node822.putProp(3, node622);
            Node node922 = new Node(63);
            node922.putProp(3, node622);
            Node node1022 = new Node(Token.BLOCK);
            Parser parser22 = this.parser;
            if (type2 == -1) {
            }
            node1022.addChildToBack(new Node(Token.EXPR_VOID, simpleAssignment));
            node1022.addChildToBack(node4);
            Node createLoop22 = createLoop((Jump) node, 1, node1022, node822, null, null);
            createLoop22.addChildToFront(node722);
            if (type != 126) {
            }
            createLoop22.addChildToFront(node2);
            node622.addChildToBack(createLoop22);
            return node622;
        }
        r9 = lastChild instanceof ArrayLiteral ? ((ArrayLiteral) lastChild).getDestructuringLength() : 0;
        node5 = lastChild;
        type2 = type;
        Node node6222 = new Node(Token.LOCAL_BLOCK);
        Node node7222 = new Node(!z ? 59 : z2 ? 61 : type2 != -1 ? 60 : 58, node3);
        node7222.putProp(3, node6222);
        Node node8222 = new Node(62);
        node8222.putProp(3, node6222);
        Node node9222 = new Node(63);
        node9222.putProp(3, node6222);
        Node node10222 = new Node(Token.BLOCK);
        Parser parser222 = this.parser;
        if (type2 == -1) {
            simpleAssignment = parser222.createDestructuringAssignment(i, node5, node9222);
            if (!z && !z2 && (type2 == 67 || r9 != 2)) {
                this.parser.reportError("msg.bad.for.in.destruct");
            }
        } else {
            simpleAssignment = parser222.simpleAssignment(node5, node9222);
        }
        node10222.addChildToBack(new Node(Token.EXPR_VOID, simpleAssignment));
        node10222.addChildToBack(node4);
        Node createLoop222 = createLoop((Jump) node, 1, node10222, node8222, null, null);
        createLoop222.addChildToFront(node7222);
        if (type != 126 || type == 157) {
            createLoop222.addChildToFront(node2);
        }
        node6222.addChildToBack(createLoop222);
        return node6222;
    }

    private static Node createIf(Node node, Node node2, Node node3, int i) {
        int isAlwaysDefinedBoolean = isAlwaysDefinedBoolean(node);
        if (isAlwaysDefinedBoolean == 1) {
            return node2;
        }
        if (isAlwaysDefinedBoolean == -1) {
            return node3 != null ? node3 : new Node(Token.BLOCK, i);
        }
        Node node4 = new Node(Token.BLOCK, i);
        Node newTarget = Node.newTarget();
        Jump jump = new Jump(7, node);
        jump.target = newTarget;
        node4.addChildToBack(jump);
        node4.addChildrenToBack(node2);
        if (node3 == null) {
            node4.addChildToBack(newTarget);
            return node4;
        }
        Node newTarget2 = Node.newTarget();
        node4.addChildToBack(makeJump(5, newTarget2));
        node4.addChildToBack(newTarget);
        node4.addChildrenToBack(node3);
        node4.addChildToBack(newTarget2);
        return node4;
    }

    private static Node createIncDec(int i, boolean z, Node node) {
        Node makeReference = makeReference(node);
        int type = makeReference.getType();
        if (type != 33 && type != 36 && type != 39 && type != 68) {
            throw Kit.codeBug();
        }
        Node node2 = new Node(i, makeReference);
        int i2 = i == 111 ? 1 : 0;
        if (z) {
            i2 |= 2;
        }
        node2.putIntProp(13, i2);
        return node2;
    }

    private static Node createLoop(Jump jump, int i, Node node, Node node2, Node node3, Node node4) {
        Node newTarget = Node.newTarget();
        Node newTarget2 = Node.newTarget();
        if (i == 2 && node2.getType() == 132) {
            node2 = new Node(45);
        }
        Jump jump2 = new Jump(6, node2);
        jump2.target = newTarget;
        Node newTarget3 = Node.newTarget();
        jump.addChildToBack(newTarget);
        jump.addChildrenToBack(node);
        if (i == 1 || i == 2) {
            jump.addChildrenToBack(new Node(Token.EMPTY, jump.getLineno()));
        }
        jump.addChildToBack(newTarget2);
        jump.addChildToBack(jump2);
        jump.addChildToBack(newTarget3);
        jump.target = newTarget3;
        if (i == 1 || i == 2) {
            jump.addChildToFront(makeJump(5, newTarget2));
            if (i == 2) {
                int type = node3.getType();
                if (type != 132) {
                    if (type != 126 && type != 157) {
                        node3 = new Node(Token.EXPR_VOID, node3);
                    }
                    jump.addChildToFront(node3);
                }
                newTarget2 = Node.newTarget();
                jump.addChildAfter(newTarget2, node);
                if (node4.getType() != 132) {
                    jump.addChildAfter(new Node(Token.EXPR_VOID, node4), newTarget2);
                }
            }
        }
        jump.setContinue(newTarget2);
        return jump;
    }

    private Scope createLoopNode(Node node, int i) {
        Scope createScopeNode = this.parser.createScopeNode(Token.LOOP, i);
        if (node != null) {
            ((Jump) node).setLoop(createScopeNode);
        }
        return createScopeNode;
    }

    private Node createMemberRefGet(Node node, String str, Node node2, int i) {
        Node node3 = str != null ? str.equals("*") ? new Node(42) : this.parser.createName(str) : null;
        Node node4 = node == null ? str == null ? new Node(81, node2) : new Node(82, node3, node2) : str == null ? new Node(79, node, node2) : new Node(80, node, node3, node2);
        if (i != 0) {
            node4.putIntProp(16, i);
        }
        return new Node(68, node4);
    }

    private Node createPropertyGet(Node node, String str, String str2, int i) {
        if (str != null || i != 0) {
            return createMemberRefGet(node, str, Node.newString(str2), i | 1);
        }
        Parser parser = this.parser;
        if (node == null) {
            return parser.createName(str2);
        }
        parser.checkActivationName(str2, 33);
        if (!ScriptRuntime.isSpecialProperty(str2)) {
            return new Node(33, node, Node.newString(str2));
        }
        Node node2 = new Node(72, node);
        node2.putProp(17, str2);
        return new Node(68, node2);
    }

    private static Node createString(String str) {
        return Node.newString(str);
    }

    private Node createTryCatchFinally(Node node, Node node2, Node node3, int i) {
        boolean z = false;
        boolean z2 = node3 != null && (node3.getType() != 133 || node3.hasChildren());
        if (node.getType() != 133 || node.hasChildren() || z2) {
            boolean hasChildren = node2.hasChildren();
            if (z2 || hasChildren) {
                Node node4 = new Node(Token.LOCAL_BLOCK);
                Jump jump = new Jump(84, node, i);
                jump.putProp(3, node4);
                int i2 = 5;
                if (hasChildren) {
                    Node newTarget = Node.newTarget();
                    jump.addChildToBack(makeJump(5, newTarget));
                    Node newTarget2 = Node.newTarget();
                    jump.target = newTarget2;
                    jump.addChildToBack(newTarget2);
                    Node node5 = new Node(Token.LOCAL_BLOCK);
                    Node firstChild = node2.getFirstChild();
                    int i3 = 0;
                    while (firstChild != null) {
                        int lineno = firstChild.getLineno();
                        Node firstChild2 = firstChild.getFirstChild();
                        Node next = firstChild2.getNext();
                        Node next2 = next.getNext();
                        firstChild.removeChild(firstChild2);
                        firstChild.removeChild(next);
                        firstChild.removeChild(next2);
                        next2.addChildToBack(new Node(3));
                        next2.addChildToBack(makeJump(i2, newTarget));
                        if (next.getType() == 132) {
                            z = true;
                        } else {
                            next2 = createIf(next, next2, null, lineno);
                        }
                        Node node6 = new Node(57, firstChild2, createUseLocal(node4));
                        node6.putProp(3, node5);
                        node6.putIntProp(14, i3);
                        node5.addChildToBack(node6);
                        node5.addChildToBack(createWith(createUseLocal(node5), next2, lineno));
                        firstChild = firstChild.getNext();
                        i3++;
                        i2 = 5;
                    }
                    jump.addChildToBack(node5);
                    if (!z) {
                        Node node7 = new Node(51);
                        node7.putProp(3, node4);
                        jump.addChildToBack(node7);
                    }
                    jump.addChildToBack(newTarget);
                }
                if (z2) {
                    Node newTarget3 = Node.newTarget();
                    jump.setFinally(newTarget3);
                    jump.addChildToBack(makeJump(Token.JSR, newTarget3));
                    Node newTarget4 = Node.newTarget();
                    jump.addChildToBack(makeJump(5, newTarget4));
                    jump.addChildToBack(newTarget3);
                    Node node8 = new Node(Token.FINALLY, node3);
                    node8.putProp(3, node4);
                    jump.addChildToBack(node8);
                    jump.addChildToBack(newTarget4);
                }
                node4.addChildToBack(jump);
                return node4;
            }
        }
        return node;
    }

    private static Node createUnary(int i, Node node) {
        int type = node.getType();
        switch (i) {
            case 26:
                int isAlwaysDefinedBoolean = isAlwaysDefinedBoolean(node);
                if (isAlwaysDefinedBoolean != 0) {
                    int i2 = isAlwaysDefinedBoolean == 1 ? 44 : 45;
                    if (type != 45 && type != 44) {
                        return new Node(i2);
                    }
                    node.setType(i2);
                    return node;
                }
                break;
            case 27:
                if (type == 40) {
                    node.setDouble(~ScriptRuntime.toInt32(node.getDouble()));
                    return node;
                }
                break;
            case 29:
                if (type == 40) {
                    node.setDouble(-node.getDouble());
                    return node;
                }
                break;
            case Token.DELPROP /* 31 */:
                if (type == 39) {
                    node.setType(49);
                    return new Node(i, node, Node.newString(node.getString()));
                }
                if (type == 33 || type == 36) {
                    Node firstChild = node.getFirstChild();
                    Node lastChild = node.getLastChild();
                    node.removeChild(firstChild);
                    node.removeChild(lastChild);
                    return new Node(i, firstChild, lastChild);
                }
                if (type != 68) {
                    return new Node(i, new Node(45), node);
                }
                Node firstChild2 = node.getFirstChild();
                node.removeChild(firstChild2);
                return new Node(70, firstChild2);
            case 32:
                if (type == 39) {
                    node.setType(Token.TYPEOFNAME);
                    return node;
                }
                break;
        }
        return new Node(i, node);
    }

    private static Node createUseLocal(Node node) {
        if (145 != node.getType()) {
            throw Kit.codeBug();
        }
        Node node2 = new Node(54);
        node2.putProp(3, node);
        return node2;
    }

    private Node createWith(Node node, Node node2, int i) {
        this.parser.setRequiresActivation();
        Node node3 = new Node(Token.BLOCK, i);
        node3.addChildToBack(new Node(2, node));
        node3.addChildrenToBack(new Node(Token.WITH, node2, i));
        node3.addChildToBack(new Node(3));
        return node3;
    }

    private Node genExprTransformHelper(GeneratorExpression generatorExpression) {
        GeneratorExpressionLoop generatorExpressionLoop;
        Scope createLoopNode;
        int i;
        String str;
        this.decompiler.addToken(90);
        int lineno = generatorExpression.getLineno();
        Node transform = transform(generatorExpression.getResult());
        List<GeneratorExpressionLoop> loops = generatorExpression.getLoops();
        int size = loops.size();
        Node[] nodeArr = new Node[size];
        Node[] nodeArr2 = new Node[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            GeneratorExpressionLoop generatorExpressionLoop2 = loops.get(i3);
            this.decompiler.addName(" ");
            this.decompiler.addToken(Token.FOR);
            this.decompiler.addToken(90);
            AstNode iterator = generatorExpressionLoop2.getIterator();
            if (iterator.getType() == 39) {
                str = iterator.getString();
                this.decompiler.addName(str);
            } else {
                decompile(iterator);
                String nextTempName = this.parser.currentScriptOrFn.getNextTempName();
                this.parser.defineSymbol(90, nextTempName, false);
                transform = createBinary(92, createAssignment(93, iterator, this.parser.createName(nextTempName)), transform);
                str = nextTempName;
            }
            Node createName = this.parser.createName(str);
            this.parser.defineSymbol(Token.LET, str, false);
            nodeArr[i3] = createName;
            boolean isForOf = generatorExpressionLoop2.isForOf();
            Decompiler decompiler = this.decompiler;
            if (isForOf) {
                decompiler.addName("of ");
            } else {
                decompiler.addToken(52);
            }
            nodeArr2[i3] = transform(generatorExpressionLoop2.getIteratedObject());
            this.decompiler.addToken(91);
        }
        Node node = new Node(Token.EXPR_VOID, new Node(73, transform, generatorExpression.getLineno()), lineno);
        if (generatorExpression.getFilter() != null) {
            this.decompiler.addName(" ");
            this.decompiler.addToken(Token.IF);
            this.decompiler.addToken(90);
            node = createIf(transform(generatorExpression.getFilter()), node, null, lineno);
            this.decompiler.addToken(91);
        }
        Node node2 = node;
        int i4 = size - 1;
        int i5 = 0;
        while (i4 >= 0) {
            try {
                generatorExpressionLoop = loops.get(i4);
                createLoopNode = createLoopNode(null, generatorExpressionLoop.getLineno());
                this.parser.pushScope(createLoopNode);
                i = i5 + 1;
            } catch (Throwable th) {
                th = th;
            }
            try {
                node2 = createForIn(Token.LET, createLoopNode, nodeArr[i4], nodeArr2[i4], node2, generatorExpressionLoop.isForEach(), generatorExpressionLoop.isForOf());
                i4--;
                i5 = i;
            } catch (Throwable th2) {
                th = th2;
                i5 = i;
                while (i2 < i5) {
                    this.parser.popScope();
                    i2++;
                }
                throw th;
            }
        }
        while (i2 < i5) {
            this.parser.popScope();
            i2++;
        }
        this.decompiler.addToken(91);
        return node2;
    }

    private Object getPropKey(Node node) {
        if (node instanceof Name) {
            String identifier = ((Name) node).getIdentifier();
            this.decompiler.addName(identifier);
            return ScriptRuntime.getIndexObject(identifier);
        }
        if (node instanceof StringLiteral) {
            String value = ((StringLiteral) node).getValue();
            this.decompiler.addString(value);
            return ScriptRuntime.getIndexObject(value);
        }
        if (!(node instanceof NumberLiteral)) {
            throw Kit.codeBug();
        }
        double number = ((NumberLiteral) node).getNumber();
        this.decompiler.addNumber(number);
        return ScriptRuntime.getIndexObject(number);
    }

    private static Node initFunction(FunctionNode functionNode, int i, Node node, int i2) {
        Name functionName;
        functionNode.setFunctionType(i2);
        functionNode.addChildToBack(node);
        if (functionNode.getFunctionCount() != 0) {
            functionNode.setRequiresActivation();
        }
        if (i2 == 2 && (functionName = functionNode.getFunctionName()) != null && functionName.length() != 0 && functionNode.getSymbol(functionName.getIdentifier()) == null) {
            functionNode.putSymbol(new org.mozilla.javascript.ast.Symbol(Token.FUNCTION, functionName.getIdentifier()));
            node.addChildrenToFront(new Node(Token.EXPR_VOID, new Node(8, Node.newString(49, functionName.getIdentifier()), new Node(64))));
        }
        Node lastChild = node.getLastChild();
        if (lastChild == null || lastChild.getType() != 4) {
            node.addChildToBack(new Node(4));
        }
        Node newString = Node.newString(Token.FUNCTION, functionNode.getName());
        newString.putIntProp(1, i);
        return newString;
    }

    private static int isAlwaysDefinedBoolean(Node node) {
        int type = node.getType();
        if (type == 40) {
            double d = node.getDouble();
            return (Double.isNaN(d) || d == 0.0d) ? -1 : 1;
        }
        if (type == 42 || type == 44) {
            return -1;
        }
        return type != 45 ? 0 : 1;
    }

    private static Jump makeJump(int i, Node node) {
        Jump jump = new Jump(i);
        jump.target = node;
        return jump;
    }

    private static Node makeReference(Node node) {
        int type = node.getType();
        if (type != 33 && type != 36 && type != 68) {
            if (type == 38) {
                node.setType(71);
                return new Node(68, node);
            }
            if (type != 39) {
                return null;
            }
        }
        return node;
    }

    private Node transformArrayComp(ArrayComprehension arrayComprehension) {
        int lineno = arrayComprehension.getLineno();
        Scope createScopeNode = this.parser.createScopeNode(Token.ARRAYCOMP, lineno);
        String nextTempName = this.parser.currentScriptOrFn.getNextTempName();
        this.parser.pushScope(createScopeNode);
        try {
            this.parser.defineSymbol(Token.LET, nextTempName, false);
            Node node = new Node(Token.BLOCK, lineno);
            node.addChildToBack(new Node(Token.EXPR_VOID, createAssignment(93, this.parser.createName(nextTempName), createCallOrNew(30, this.parser.createName("Array"))), lineno));
            node.addChildToBack(arrayCompTransformHelper(arrayComprehension, nextTempName));
            createScopeNode.addChildToBack(node);
            createScopeNode.addChildToBack(this.parser.createName(nextTempName));
            return createScopeNode;
        } finally {
            this.parser.popScope();
        }
    }

    private Node transformArrayLiteral(ArrayLiteral arrayLiteral) {
        if (arrayLiteral.isDestructuring()) {
            return arrayLiteral;
        }
        this.decompiler.addToken(86);
        List<AstNode> elements = arrayLiteral.getElements();
        Node node = new Node(66);
        ArrayList arrayList = null;
        for (int i = 0; i < elements.size(); i++) {
            AstNode astNode = elements.get(i);
            if (astNode.getType() != 132) {
                node.addChildToBack(transform(astNode));
            } else {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(Integer.valueOf(i));
            }
            if (i < elements.size() - 1) {
                this.decompiler.addToken(92);
            }
        }
        this.decompiler.addToken(87);
        node.putIntProp(21, arrayLiteral.getDestructuringLength());
        if (arrayList != null) {
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            node.putProp(11, iArr);
        }
        return node;
    }

    private Node transformAssignment(Assignment assignment) {
        AstNode astNode;
        AstNode right = assignment.getRight();
        AstNode transformAssignmentLeft = transformAssignmentLeft(assignment, this.parser.removeParens(assignment.getLeft()), right);
        if (isDestructuring(transformAssignmentLeft)) {
            decompile(transformAssignmentLeft);
            astNode = transformAssignmentLeft;
        } else {
            astNode = transform(transformAssignmentLeft);
        }
        this.decompiler.addToken(assignment.getType());
        return createAssignment(assignment.getType(), astNode, transform(right));
    }

    private AstNode transformAssignmentLeft(Assignment assignment, AstNode astNode, AstNode astNode2) {
        Name functionName;
        if (astNode2.getType() == 42 && assignment.getType() == 93 && (astNode instanceof Name) && (astNode2 instanceof KeywordLiteral)) {
            String identifier = ((Name) astNode).getIdentifier();
            for (AstNode parent = assignment.getParent(); parent != null; parent = parent.getParent()) {
                if ((parent instanceof FunctionNode) && (functionName = ((FunctionNode) parent).getFunctionName()) != null && functionName.getIdentifier().equals(identifier)) {
                    PropertyGet propertyGet = new PropertyGet();
                    KeywordLiteral keywordLiteral = new KeywordLiteral();
                    keywordLiteral.setType(43);
                    propertyGet.setLeft(keywordLiteral);
                    propertyGet.setRight(astNode);
                    assignment.setLeft(propertyGet);
                    return propertyGet;
                }
            }
        }
        return astNode;
    }

    private Node transformBigInt(BigIntLiteral bigIntLiteral) {
        this.decompiler.addBigInt(bigIntLiteral.getBigInt());
        return bigIntLiteral;
    }

    private Node transformBlock(AstNode astNode) {
        boolean z = astNode instanceof Scope;
        if (z) {
            this.parser.pushScope((Scope) astNode);
        }
        try {
            ArrayList arrayList = new ArrayList();
            Iterator<Node> it = astNode.iterator();
            while (it.hasNext()) {
                arrayList.add(transform((AstNode) it.next()));
            }
            astNode.removeChildren();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                astNode.addChildToBack((Node) obj);
            }
            if (astNode instanceof Scope) {
                this.parser.popScope();
            }
            return astNode;
        } catch (Throwable th) {
            if (z) {
                this.parser.popScope();
            }
            throw th;
        }
    }

    private Node transformBreak(BreakStatement breakStatement) {
        this.decompiler.addToken(Token.BREAK);
        if (breakStatement.getBreakLabel() != null) {
            this.decompiler.addName(breakStatement.getBreakLabel().getIdentifier());
        }
        this.decompiler.addEOL(85);
        return breakStatement;
    }

    private Node transformCondExpr(ConditionalExpression conditionalExpression) {
        Node transform = transform(conditionalExpression.getTestExpression());
        this.decompiler.addToken(Token.HOOK);
        Node transform2 = transform(conditionalExpression.getTrueExpression());
        this.decompiler.addToken(Token.COLON);
        return createCondExpr(transform, transform2, transform(conditionalExpression.getFalseExpression()));
    }

    private Node transformContinue(ContinueStatement continueStatement) {
        this.decompiler.addToken(Token.CONTINUE);
        if (continueStatement.getLabel() != null) {
            this.decompiler.addName(continueStatement.getLabel().getIdentifier());
        }
        this.decompiler.addEOL(85);
        return continueStatement;
    }

    private Node transformDefaultXmlNamepace(UnaryExpression unaryExpression) {
        this.decompiler.addToken(120);
        this.decompiler.addName(" xml");
        this.decompiler.addName(" namespace");
        this.decompiler.addToken(93);
        return createUnary(76, transform(unaryExpression.getOperand()));
    }

    private Node transformDoLoop(DoLoop doLoop) {
        doLoop.setType(Token.LOOP);
        this.parser.pushScope(doLoop);
        try {
            this.decompiler.addToken(Token.DO);
            this.decompiler.addEOL(88);
            Node transform = transform(doLoop.getBody());
            this.decompiler.addToken(89);
            this.decompiler.addToken(Token.WHILE);
            this.decompiler.addToken(90);
            Node transform2 = transform(doLoop.getCondition());
            this.decompiler.addToken(91);
            this.decompiler.addEOL(85);
            return createLoop(doLoop, 0, transform, transform2, null, null);
        } finally {
            this.parser.popScope();
        }
    }

    private Node transformElementGet(ElementGet elementGet) {
        Node transform = transform(elementGet.getTarget());
        this.decompiler.addToken(86);
        Node transform2 = transform(elementGet.getElement());
        this.decompiler.addToken(87);
        return new Node(36, transform, transform2);
    }

    private Node transformExprStmt(ExpressionStatement expressionStatement) {
        Node transform = transform(expressionStatement.getExpression());
        this.decompiler.addEOL(85);
        return new Node(expressionStatement.getType(), transform, expressionStatement.getLineno());
    }

    private Node transformForInLoop(ForInLoop forInLoop) {
        IRFactory iRFactory;
        Throwable th;
        int type;
        this.decompiler.addToken(Token.FOR);
        if (forInLoop.isForEach()) {
            this.decompiler.addName("each ");
        }
        this.decompiler.addToken(90);
        forInLoop.setType(Token.LOOP);
        this.parser.pushScope(forInLoop);
        try {
            AstNode iterator = forInLoop.getIterator();
            if (iterator instanceof VariableDeclaration) {
                try {
                    type = iterator.getType();
                } catch (Throwable th2) {
                    th = th2;
                    iRFactory = this;
                    iRFactory.parser.popScope();
                    throw th;
                }
            } else {
                type = -1;
            }
            int i = type;
            Node transform = transform(iterator);
            boolean isForOf = forInLoop.isForOf();
            Decompiler decompiler = this.decompiler;
            if (isForOf) {
                decompiler.addName("of ");
            } else {
                decompiler.addToken(52);
            }
            Node transform2 = transform(forInLoop.getIteratedObject());
            this.decompiler.addToken(91);
            this.decompiler.addEOL(88);
            Node transform3 = transform(forInLoop.getBody());
            this.decompiler.addEOL(89);
            iRFactory = this;
            try {
                Node createForIn = iRFactory.createForIn(i, forInLoop, transform, transform2, transform3, forInLoop.isForEach(), forInLoop.isForOf());
                iRFactory.parser.popScope();
                return createForIn;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                iRFactory.parser.popScope();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            iRFactory = this;
        }
    }

    private Node transformForLoop(ForLoop forLoop) {
        this.decompiler.addToken(Token.FOR);
        this.decompiler.addToken(90);
        forLoop.setType(Token.LOOP);
        Parser parser = this.parser;
        Scope scope = parser.currentScope;
        parser.currentScope = forLoop;
        try {
            Node transform = transform(forLoop.getInitializer());
            this.decompiler.addToken(85);
            Node transform2 = transform(forLoop.getCondition());
            this.decompiler.addToken(85);
            Node transform3 = transform(forLoop.getIncrement());
            this.decompiler.addToken(91);
            this.decompiler.addEOL(88);
            Node transform4 = transform(forLoop.getBody());
            this.decompiler.addEOL(89);
            return createFor(forLoop, transform, transform2, transform3, transform4);
        } finally {
            this.parser.currentScope = scope;
        }
    }

    private Node transformFunction(FunctionNode functionNode) {
        int functionType = functionNode.getFunctionType();
        int markFunctionStart = this.decompiler.markFunctionStart(functionType, functionNode.isES6Generator());
        Node decompileFunctionHeader = decompileFunctionHeader(functionNode);
        int addFunction = this.parser.currentScriptOrFn.addFunction(functionNode);
        Parser.PerFunctionVariables createPerFunctionVariables = this.parser.createPerFunctionVariables(functionNode);
        try {
            Node node = (Node) functionNode.getProp(23);
            functionNode.removeProp(23);
            int lineno = functionNode.getBody().getLineno();
            this.parser.nestingOfFunction++;
            Node transform = transform(functionNode.getBody());
            if (!functionNode.isExpressionClosure()) {
                this.decompiler.addToken(89);
            }
            functionNode.setEncodedSourceBounds(markFunctionStart, this.decompiler.markFunctionEnd(markFunctionStart));
            if (functionType != 2 && !functionNode.isExpressionClosure()) {
                this.decompiler.addToken(1);
            }
            if (node != null) {
                transform.addChildToFront(new Node(Token.EXPR_VOID, node, lineno));
            }
            int functionType2 = functionNode.getFunctionType();
            Node initFunction = initFunction(functionNode, addFunction, transform, functionType2);
            if (decompileFunctionHeader != null) {
                initFunction = createAssignment(93, decompileFunctionHeader, initFunction);
                if (functionType2 != 2) {
                    initFunction = createExprStatementNoReturn(initFunction, functionNode.getLineno());
                }
            }
            this.parser.nestingOfFunction--;
            createPerFunctionVariables.restore();
            return initFunction;
        } catch (Throwable th) {
            this.parser.nestingOfFunction--;
            createPerFunctionVariables.restore();
            throw th;
        }
    }

    private Node transformFunctionCall(FunctionCall functionCall) {
        Node createCallOrNew = createCallOrNew(38, transform(functionCall.getTarget()));
        createCallOrNew.setLineno(functionCall.getLineno());
        this.decompiler.addToken(90);
        List<AstNode> arguments = functionCall.getArguments();
        for (int i = 0; i < arguments.size(); i++) {
            createCallOrNew.addChildToBack(transform(arguments.get(i)));
            if (i < arguments.size() - 1) {
                this.decompiler.addToken(92);
            }
        }
        this.decompiler.addToken(91);
        return createCallOrNew;
    }

    private Node transformGenExpr(GeneratorExpression generatorExpression) {
        FunctionNode functionNode = new FunctionNode();
        functionNode.setSourceName(this.parser.currentScriptOrFn.getNextTempName());
        functionNode.setIsGenerator();
        functionNode.setFunctionType(2);
        functionNode.setRequiresActivation();
        int functionType = functionNode.getFunctionType();
        int markFunctionStart = this.decompiler.markFunctionStart(functionType, false);
        Node decompileFunctionHeader = decompileFunctionHeader(functionNode);
        int addFunction = this.parser.currentScriptOrFn.addFunction(functionNode);
        Parser.PerFunctionVariables createPerFunctionVariables = this.parser.createPerFunctionVariables(functionNode);
        try {
            Node node = (Node) functionNode.getProp(23);
            functionNode.removeProp(23);
            int i = generatorExpression.lineno;
            this.parser.nestingOfFunction++;
            Node genExprTransformHelper = genExprTransformHelper(generatorExpression);
            if (!functionNode.isExpressionClosure()) {
                this.decompiler.addToken(89);
            }
            functionNode.setEncodedSourceBounds(markFunctionStart, this.decompiler.markFunctionEnd(markFunctionStart));
            if (functionType != 2 && !functionNode.isExpressionClosure()) {
                this.decompiler.addToken(1);
            }
            if (node != null) {
                genExprTransformHelper.addChildToFront(new Node(Token.EXPR_VOID, node, i));
            }
            int functionType2 = functionNode.getFunctionType();
            Node initFunction = initFunction(functionNode, addFunction, genExprTransformHelper, functionType2);
            if (decompileFunctionHeader != null) {
                initFunction = createAssignment(93, decompileFunctionHeader, initFunction);
                if (functionType2 != 2) {
                    initFunction = createExprStatementNoReturn(initFunction, functionNode.getLineno());
                }
            }
            this.parser.nestingOfFunction--;
            createPerFunctionVariables.restore();
            Node createCallOrNew = createCallOrNew(38, initFunction);
            createCallOrNew.setLineno(generatorExpression.getLineno());
            this.decompiler.addToken(90);
            this.decompiler.addToken(91);
            return createCallOrNew;
        } catch (Throwable th) {
            this.parser.nestingOfFunction--;
            createPerFunctionVariables.restore();
            throw th;
        }
    }

    private Node transformIf(IfStatement ifStatement) {
        Node node;
        this.decompiler.addToken(Token.IF);
        this.decompiler.addToken(90);
        Node transform = transform(ifStatement.getCondition());
        this.decompiler.addToken(91);
        this.decompiler.addEOL(88);
        Node transform2 = transform(ifStatement.getThenPart());
        if (ifStatement.getElsePart() != null) {
            this.decompiler.addToken(89);
            this.decompiler.addToken(Token.ELSE);
            this.decompiler.addEOL(88);
            node = transform(ifStatement.getElsePart());
        } else {
            node = null;
        }
        this.decompiler.addEOL(89);
        return createIf(transform, transform2, node, ifStatement.getLineno());
    }

    private Node transformInfix(InfixExpression infixExpression) {
        Node transform = transform(infixExpression.getLeft());
        this.decompiler.addToken(infixExpression.getType());
        Node transform2 = transform(infixExpression.getRight());
        if (infixExpression instanceof XmlDotQuery) {
            this.decompiler.addToken(91);
        }
        return createBinary(infixExpression.getType(), transform, transform2);
    }

    private Node transformLabeledStatement(LabeledStatement labeledStatement) {
        Label firstLabel = labeledStatement.getFirstLabel();
        List<Label> labels = labeledStatement.getLabels();
        this.decompiler.addName(firstLabel.getName());
        if (labels.size() > 1) {
            for (Label label : labels.subList(1, labels.size())) {
                this.decompiler.addEOL(Token.COLON);
                this.decompiler.addName(label.getName());
            }
        }
        int type = labeledStatement.getStatement().getType();
        Decompiler decompiler = this.decompiler;
        if (type == 133) {
            decompiler.addToken(67);
            this.decompiler.addEOL(88);
        } else {
            decompiler.addEOL(Token.COLON);
        }
        Node transform = transform(labeledStatement.getStatement());
        if (labeledStatement.getStatement().getType() == 133) {
            this.decompiler.addEOL(89);
        }
        Node newTarget = Node.newTarget();
        Node node = new Node(Token.BLOCK, firstLabel, transform, newTarget);
        firstLabel.target = newTarget;
        return node;
    }

    private Node transformLetNode(LetNode letNode) {
        this.parser.pushScope(letNode);
        try {
            this.decompiler.addToken(Token.LET);
            this.decompiler.addToken(90);
            Node transformVariableInitializers = transformVariableInitializers(letNode.getVariables());
            this.decompiler.addToken(91);
            letNode.addChildToBack(transformVariableInitializers);
            boolean z = letNode.getType() == 162;
            if (letNode.getBody() != null) {
                Decompiler decompiler = this.decompiler;
                if (z) {
                    decompiler.addName(" ");
                } else {
                    decompiler.addEOL(88);
                }
                letNode.addChildToBack(transform(letNode.getBody()));
                if (!z) {
                    this.decompiler.addEOL(89);
                }
            }
            this.parser.popScope();
            return letNode;
        } catch (Throwable th) {
            this.parser.popScope();
            throw th;
        }
    }

    private Node transformLiteral(AstNode astNode) {
        this.decompiler.addToken(astNode.getType());
        return astNode;
    }

    private Node transformName(Name name) {
        this.decompiler.addName(name.getIdentifier());
        return name;
    }

    private Node transformNewExpr(NewExpression newExpression) {
        this.decompiler.addToken(30);
        Node createCallOrNew = createCallOrNew(30, transform(newExpression.getTarget()));
        createCallOrNew.setLineno(newExpression.getLineno());
        List<AstNode> arguments = newExpression.getArguments();
        this.decompiler.addToken(90);
        for (int i = 0; i < arguments.size(); i++) {
            createCallOrNew.addChildToBack(transform(arguments.get(i)));
            if (i < arguments.size() - 1) {
                this.decompiler.addToken(92);
            }
        }
        this.decompiler.addToken(91);
        if (newExpression.getInitializer() != null) {
            createCallOrNew.addChildToBack(transformObjectLiteral(newExpression.getInitializer()));
        }
        return createCallOrNew;
    }

    private Node transformNumber(NumberLiteral numberLiteral) {
        this.decompiler.addNumber(numberLiteral.getNumber());
        return numberLiteral;
    }

    private Node transformObjectLiteral(ObjectLiteral objectLiteral) {
        Object[] objArr;
        if (objectLiteral.isDestructuring()) {
            return objectLiteral;
        }
        this.decompiler.addToken(88);
        List<ObjectProperty> elements = objectLiteral.getElements();
        Node node = new Node(67);
        if (elements.isEmpty()) {
            objArr = ScriptRuntime.emptyArgs;
        } else {
            int size = elements.size();
            Object[] objArr2 = new Object[size];
            int i = 0;
            for (ObjectProperty objectProperty : elements) {
                if (objectProperty.isGetterMethod()) {
                    this.decompiler.addToken(Token.GET);
                } else if (objectProperty.isSetterMethod()) {
                    this.decompiler.addToken(Token.SET);
                } else if (objectProperty.isNormalMethod()) {
                    this.decompiler.addToken(Token.METHOD);
                }
                int i2 = i + 1;
                objArr2[i] = getPropKey(objectProperty.getLeft());
                if (!objectProperty.isMethod()) {
                    this.decompiler.addToken(67);
                }
                Node transform = transform(objectProperty.getRight());
                if (objectProperty.isGetterMethod()) {
                    transform = createUnary(Token.GET, transform);
                } else if (objectProperty.isSetterMethod()) {
                    transform = createUnary(Token.SET, transform);
                } else if (objectProperty.isNormalMethod()) {
                    transform = createUnary(Token.METHOD, transform);
                }
                node.addChildToBack(transform);
                if (i2 < size) {
                    this.decompiler.addToken(92);
                }
                i = i2;
            }
            objArr = objArr2;
        }
        this.decompiler.addToken(89);
        node.putProp(12, objArr);
        return node;
    }

    private Node transformParenExpr(ParenthesizedExpression parenthesizedExpression) {
        AstNode expression = parenthesizedExpression.getExpression();
        this.decompiler.addToken(90);
        int i = 1;
        while (expression instanceof ParenthesizedExpression) {
            this.decompiler.addToken(90);
            i++;
            expression = ((ParenthesizedExpression) expression).getExpression();
        }
        Node transform = transform(expression);
        for (int i2 = 0; i2 < i; i2++) {
            this.decompiler.addToken(91);
        }
        transform.putProp(19, Boolean.TRUE);
        return transform;
    }

    private Node transformPropertyGet(PropertyGet propertyGet) {
        Node transform = transform(propertyGet.getTarget());
        String identifier = propertyGet.getProperty().getIdentifier();
        this.decompiler.addToken(Token.DOT);
        this.decompiler.addName(identifier);
        return createPropertyGet(transform, null, identifier, 0);
    }

    private Node transformRegExp(RegExpLiteral regExpLiteral) {
        this.decompiler.addRegexp(regExpLiteral.getValue(), regExpLiteral.getFlags());
        this.parser.currentScriptOrFn.addRegExp(regExpLiteral);
        return regExpLiteral;
    }

    private Node transformReturn(ReturnStatement returnStatement) {
        Boolean bool = Boolean.TRUE;
        boolean equals = bool.equals(returnStatement.getProp(25));
        boolean equals2 = bool.equals(returnStatement.getProp(27));
        if (!equals) {
            this.decompiler.addToken(4);
        } else if (!equals2) {
            this.decompiler.addName(" ");
        }
        AstNode returnValue = returnStatement.getReturnValue();
        Node transform = returnValue == null ? null : transform(returnValue);
        if (!equals) {
            this.decompiler.addEOL(85);
        }
        return returnValue == null ? new Node(4, returnStatement.getLineno()) : new Node(4, transform, returnStatement.getLineno());
    }

    private Node transformScript(ScriptNode scriptNode) {
        this.decompiler.addToken(140);
        if (this.parser.currentScope != null) {
            Kit.codeBug();
        }
        this.parser.currentScope = scriptNode;
        Node node = new Node(Token.BLOCK);
        Iterator<Node> it = scriptNode.iterator();
        while (it.hasNext()) {
            node.addChildToBack(transform((AstNode) it.next()));
        }
        scriptNode.removeChildren();
        Node firstChild = node.getFirstChild();
        if (firstChild != null) {
            scriptNode.addChildrenToBack(firstChild);
        }
        return scriptNode;
    }

    private Node transformString(StringLiteral stringLiteral) {
        this.decompiler.addString(stringLiteral.getValue());
        return Node.newString(stringLiteral.getValue());
    }

    private Node transformSwitch(SwitchStatement switchStatement) {
        Node node;
        this.decompiler.addToken(Token.SWITCH);
        this.decompiler.addToken(90);
        Node transform = transform(switchStatement.getExpression());
        this.decompiler.addToken(91);
        switchStatement.addChildToBack(transform);
        Node node2 = new Node(Token.BLOCK, switchStatement, switchStatement.getLineno());
        this.decompiler.addEOL(88);
        for (SwitchCase switchCase : switchStatement.getCases()) {
            AstNode expression = switchCase.getExpression();
            Decompiler decompiler = this.decompiler;
            if (expression != null) {
                decompiler.addToken(Token.CASE);
                node = transform(expression);
            } else {
                decompiler.addToken(120);
                node = null;
            }
            this.decompiler.addEOL(Token.COLON);
            List<AstNode> statements = switchCase.getStatements();
            Block block = new Block();
            if (statements != null) {
                Iterator<AstNode> it = statements.iterator();
                while (it.hasNext()) {
                    block.addChildToBack(transform(it.next()));
                }
            }
            addSwitchCase(node2, node, block);
        }
        this.decompiler.addEOL(89);
        closeSwitch(node2);
        return node2;
    }

    private Node transformTemplateLiteral(TemplateLiteral templateLiteral) {
        this.decompiler.addToken(170);
        List<AstNode> elements = templateLiteral.getElements();
        Node newString = Node.newString("");
        for (AstNode astNode : elements) {
            if (astNode.getType() != 171) {
                this.decompiler.addToken(Token.TEMPLATE_LITERAL_SUBST);
                newString = createBinary(21, newString, transform(astNode));
                this.decompiler.addToken(89);
            } else {
                TemplateCharacters templateCharacters = (TemplateCharacters) astNode;
                this.decompiler.addTemplateLiteral(templateCharacters.getRawValue());
                String value = templateCharacters.getValue();
                if (value.length() > 0) {
                    newString = createBinary(21, newString, Node.newString(value));
                }
            }
        }
        this.decompiler.addToken(170);
        return newString;
    }

    private Node transformTemplateLiteralCall(TaggedTemplateLiteral taggedTemplateLiteral) {
        Node createCallOrNew = createCallOrNew(38, transform(taggedTemplateLiteral.getTarget()));
        createCallOrNew.setLineno(taggedTemplateLiteral.getLineno());
        this.decompiler.addToken(170);
        TemplateLiteral templateLiteral = (TemplateLiteral) taggedTemplateLiteral.getTemplateLiteral();
        List<AstNode> elements = templateLiteral.getElements();
        createCallOrNew.addChildToBack(templateLiteral);
        for (AstNode astNode : elements) {
            if (astNode.getType() != 171) {
                this.decompiler.addToken(Token.TEMPLATE_LITERAL_SUBST);
                createCallOrNew.addChildToBack(transform(astNode));
                this.decompiler.addToken(89);
            } else {
                this.decompiler.addTemplateLiteral(((TemplateCharacters) astNode).getRawValue());
            }
        }
        this.parser.currentScriptOrFn.addTemplateLiteral(templateLiteral);
        this.decompiler.addToken(170);
        return createCallOrNew;
    }

    private Node transformThrow(ThrowStatement throwStatement) {
        this.decompiler.addToken(50);
        Node transform = transform(throwStatement.getExpression());
        this.decompiler.addEOL(85);
        return new Node(50, transform, throwStatement.getLineno());
    }

    private Node transformTry(TryStatement tryStatement) {
        Node node;
        Node node2;
        this.decompiler.addToken(84);
        this.decompiler.addEOL(88);
        Node transform = transform(tryStatement.getTryBlock());
        this.decompiler.addEOL(89);
        Block block = new Block();
        Iterator<CatchClause> it = tryStatement.getCatchClauses().iterator();
        while (true) {
            node = null;
            if (!it.hasNext()) {
                break;
            }
            CatchClause next = it.next();
            this.decompiler.addToken(Token.CATCH);
            Name varName = next.getVarName();
            if (varName != null) {
                this.decompiler.addToken(90);
                this.decompiler.addName(varName.getIdentifier());
                node = this.parser.createName(varName.getIdentifier());
                AstNode catchCondition = next.getCatchCondition();
                if (catchCondition != null) {
                    this.decompiler.addName(" ");
                    this.decompiler.addToken(Token.IF);
                    node2 = transform(catchCondition);
                } else {
                    node2 = new EmptyExpression();
                }
                this.decompiler.addToken(91);
            } else {
                node2 = null;
            }
            this.decompiler.addEOL(88);
            Node transform2 = transform(next.getBody());
            this.decompiler.addEOL(89);
            block.addChildToBack(createCatch(node, node2, transform2, next.getLineno()));
        }
        if (tryStatement.getFinallyBlock() != null) {
            this.decompiler.addToken(Token.FINALLY);
            this.decompiler.addEOL(88);
            node = transform(tryStatement.getFinallyBlock());
            this.decompiler.addEOL(89);
        }
        return createTryCatchFinally(transform, block, node, tryStatement.getLineno());
    }

    private Node transformUnary(UnaryExpression unaryExpression) {
        int type = unaryExpression.getType();
        if (type == 76) {
            return transformDefaultXmlNamepace(unaryExpression);
        }
        this.decompiler.addToken(type);
        return createUnary(type, transform(unaryExpression.getOperand()));
    }

    private Node transformUpdate(UpdateExpression updateExpression) {
        int type = updateExpression.getType();
        if (updateExpression.isPrefix()) {
            this.decompiler.addToken(type);
        }
        Node transform = transform(updateExpression.getOperand());
        if (updateExpression.isPostfix()) {
            this.decompiler.addToken(type);
        }
        return createIncDec(type, updateExpression.isPostfix(), transform);
    }

    private Node transformVariableInitializers(VariableDeclaration variableDeclaration) {
        Node node;
        Node node2;
        List<VariableInitializer> variables = variableDeclaration.getVariables();
        int size = variables.size();
        int i = 0;
        for (VariableInitializer variableInitializer : variables) {
            AstNode target = variableInitializer.getTarget();
            AstNode initializer = variableInitializer.getInitializer();
            if (variableInitializer.isDestructuring()) {
                decompile(target);
                node = target;
            } else {
                node = transform(target);
            }
            if (initializer != null) {
                this.decompiler.addToken(93);
                node2 = transform(initializer);
            } else {
                node2 = null;
            }
            if (!variableInitializer.isDestructuring()) {
                if (node2 != null) {
                    node.addChildToBack(node2);
                }
                variableDeclaration.addChildToBack(node);
            } else if (node2 == null) {
                variableDeclaration.addChildToBack(node);
            } else {
                variableDeclaration.addChildToBack(this.parser.createDestructuringAssignment(variableDeclaration.getType(), node, node2));
            }
            int i2 = i + 1;
            if (i < size - 1) {
                this.decompiler.addToken(92);
            }
            i = i2;
        }
        return variableDeclaration;
    }

    private Node transformVariables(VariableDeclaration variableDeclaration) {
        this.decompiler.addToken(variableDeclaration.getType());
        transformVariableInitializers(variableDeclaration);
        AstNode parent = variableDeclaration.getParent();
        if (!(parent instanceof Loop) && !(parent instanceof LetNode)) {
            this.decompiler.addEOL(85);
        }
        return variableDeclaration;
    }

    private Node transformWhileLoop(WhileLoop whileLoop) {
        this.decompiler.addToken(Token.WHILE);
        whileLoop.setType(Token.LOOP);
        this.parser.pushScope(whileLoop);
        try {
            this.decompiler.addToken(90);
            Node transform = transform(whileLoop.getCondition());
            this.decompiler.addToken(91);
            this.decompiler.addEOL(88);
            Node transform2 = transform(whileLoop.getBody());
            this.decompiler.addEOL(89);
            return createLoop(whileLoop, 1, transform2, transform, null, null);
        } finally {
            this.parser.popScope();
        }
    }

    private Node transformWith(WithStatement withStatement) {
        this.decompiler.addToken(Token.WITH);
        this.decompiler.addToken(90);
        Node transform = transform(withStatement.getExpression());
        this.decompiler.addToken(91);
        this.decompiler.addEOL(88);
        Node transform2 = transform(withStatement.getStatement());
        this.decompiler.addEOL(89);
        return createWith(transform, transform2, withStatement.getLineno());
    }

    private Node transformXmlLiteral(XmlLiteral xmlLiteral) {
        Node node = new Node(30, xmlLiteral.getLineno());
        List<XmlFragment> fragments = xmlLiteral.getFragments();
        node.addChildToBack(this.parser.createName(((XmlString) fragments.get(0)).getXml().trim().startsWith("<>") ? "XMLList" : "XML"));
        Node node2 = null;
        for (XmlFragment xmlFragment : fragments) {
            if (xmlFragment instanceof XmlString) {
                String xml = ((XmlString) xmlFragment).getXml();
                this.decompiler.addName(xml);
                node2 = node2 == null ? createString(xml) : createBinary(21, node2, createString(xml));
            } else {
                XmlExpression xmlExpression = (XmlExpression) xmlFragment;
                boolean isXmlAttribute = xmlExpression.isXmlAttribute();
                this.decompiler.addToken(88);
                Node createString = xmlExpression.getExpression() instanceof EmptyExpression ? createString("") : transform(xmlExpression.getExpression());
                this.decompiler.addToken(89);
                node2 = createBinary(21, node2, isXmlAttribute ? createBinary(21, createBinary(21, createString("\""), createUnary(77, createString)), createString("\"")) : createUnary(78, createString));
            }
        }
        node.addChildToBack(node2);
        return node;
    }

    private Node transformXmlMemberGet(XmlMemberGet xmlMemberGet) {
        XmlRef memberRef = xmlMemberGet.getMemberRef();
        Node transform = transform(xmlMemberGet.getLeft());
        int i = memberRef.isAttributeAccess() ? 2 : 0;
        int type = xmlMemberGet.getType();
        Decompiler decompiler = this.decompiler;
        if (type == 147) {
            i |= 4;
            decompiler.addToken(Token.DOTDOT);
        } else {
            decompiler.addToken(Token.DOT);
        }
        return transformXmlRef(transform, memberRef, i);
    }

    private Node transformXmlRef(Node node, XmlRef xmlRef, int i) {
        if ((i & 2) != 0) {
            this.decompiler.addToken(Token.XMLATTR);
        }
        Name namespace = xmlRef.getNamespace();
        String identifier = namespace != null ? namespace.getIdentifier() : null;
        if (identifier != null) {
            this.decompiler.addName(identifier);
            this.decompiler.addToken(Token.COLONCOLON);
        }
        if (xmlRef instanceof XmlPropRef) {
            String identifier2 = ((XmlPropRef) xmlRef).getPropName().getIdentifier();
            this.decompiler.addName(identifier2);
            return createPropertyGet(node, identifier, identifier2, i);
        }
        this.decompiler.addToken(86);
        Node transform = transform(((XmlElemRef) xmlRef).getExpression());
        this.decompiler.addToken(87);
        return createElementGet(node, identifier, transform, i);
    }

    private Node transformYield(Yield yield) {
        this.decompiler.addToken(yield.getType());
        Node transform = yield.getValue() == null ? null : transform(yield.getValue());
        return transform != null ? new Node(yield.getType(), transform, yield.getLineno()) : new Node(yield.getType(), yield.getLineno());
    }

    public void decompile(AstNode astNode) {
        int type = astNode.getType();
        if (type == 33) {
            decompilePropertyGet((PropertyGet) astNode);
            return;
        }
        if (type == 36) {
            decompileElementGet((ElementGet) astNode);
            return;
        }
        if (type == 43) {
            this.decompiler.addToken(astNode.getType());
            return;
        }
        if (type == 83) {
            this.decompiler.addBigInt(astNode.getBigInt());
            return;
        }
        if (type != 132) {
            if (type == 66) {
                decompileArrayLiteral((ArrayLiteral) astNode);
                return;
            }
            if (type == 67) {
                decompileObjectLiteral((ObjectLiteral) astNode);
                return;
            }
            switch (type) {
                case Token.NAME /* 39 */:
                    this.decompiler.addName(((Name) astNode).getIdentifier());
                    break;
                case Token.NUMBER /* 40 */:
                    this.decompiler.addNumber(((NumberLiteral) astNode).getNumber());
                    break;
                case Token.STRING /* 41 */:
                    this.decompiler.addString(((StringLiteral) astNode).getValue());
                    break;
                default:
                    Kit.codeBug("unexpected token: " + Token.typeToName(astNode.getType()));
                    break;
            }
        }
    }

    public void decompileArrayLiteral(ArrayLiteral arrayLiteral) {
        this.decompiler.addToken(86);
        List<AstNode> elements = arrayLiteral.getElements();
        int size = elements.size();
        for (int i = 0; i < size; i++) {
            decompile(elements.get(i));
            if (i < size - 1) {
                this.decompiler.addToken(92);
            }
        }
        this.decompiler.addToken(87);
    }

    public void decompileElementGet(ElementGet elementGet) {
        decompile(elementGet.getTarget());
        this.decompiler.addToken(86);
        decompile(elementGet.getElement());
        this.decompiler.addToken(87);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Node decompileFunctionHeader(FunctionNode functionNode) {
        Node transform;
        int i;
        boolean z;
        boolean z2;
        int size;
        if (functionNode.getFunctionName() != null) {
            this.decompiler.addName(functionNode.getName());
        } else if (functionNode.getMemberExprNode() != null) {
            transform = transform(functionNode.getMemberExprNode());
            z = functionNode.getFunctionType() != 4;
            z2 = !z && functionNode.getLp() == -1;
            if (!z2) {
                this.decompiler.addToken(90);
            }
            List<AstNode> params = functionNode.getParams();
            size = params.size() - 1;
            for (i = 0; i <= size; i++) {
                if (i > 0) {
                    this.decompiler.addToken(92);
                }
                if (functionNode.hasRestParameter() && i == size) {
                    this.decompiler.addToken(174);
                }
                decompile(params.get(i));
            }
            if (!z2) {
                this.decompiler.addToken(91);
            }
            if (z) {
                this.decompiler.addToken(Token.ARROW);
            }
            if (!functionNode.isExpressionClosure()) {
                this.decompiler.addEOL(88);
            }
            return transform;
        }
        transform = null;
        if (functionNode.getFunctionType() != 4) {
        }
        if (z) {
        }
        if (!z2) {
        }
        List<AstNode> params2 = functionNode.getParams();
        size = params2.size() - 1;
        while (i <= size) {
        }
        if (!z2) {
        }
        if (z) {
        }
        if (!functionNode.isExpressionClosure()) {
        }
        return transform;
    }

    public void decompileObjectLiteral(ObjectLiteral objectLiteral) {
        this.decompiler.addToken(88);
        List<ObjectProperty> elements = objectLiteral.getElements();
        int size = elements.size();
        for (int i = 0; i < size; i++) {
            ObjectProperty objectProperty = elements.get(i);
            boolean equals = Boolean.TRUE.equals(objectProperty.getProp(26));
            decompile(objectProperty.getLeft());
            if (!equals) {
                this.decompiler.addToken(Token.COLON);
                decompile(objectProperty.getRight());
            }
            if (i < size - 1) {
                this.decompiler.addToken(92);
            }
        }
        this.decompiler.addToken(89);
    }

    public void decompilePropertyGet(PropertyGet propertyGet) {
        decompile(propertyGet.getTarget());
        this.decompiler.addToken(Token.DOT);
        decompile(propertyGet.getProperty());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isDestructuring(Node node) {
        return (node instanceof DestructuringForm) && ((DestructuringForm) node).isDestructuring();
    }

    public Node transform(AstNode astNode) {
        int type = astNode.getType();
        if (type == 66) {
            return transformArrayLiteral((ArrayLiteral) astNode);
        }
        if (type == 67) {
            return transformObjectLiteral((ObjectLiteral) astNode);
        }
        if (type == 83) {
            return transformBigInt((BigIntLiteral) astNode);
        }
        if (type == 84) {
            return transformTry((TryStatement) astNode);
        }
        if (type != 132) {
            if (type == 133) {
                return transformBlock(astNode);
            }
            if (type != 169) {
                if (type == 170) {
                    return transformTemplateLiteral((TemplateLiteral) astNode);
                }
                switch (type) {
                    case 4:
                        return transformReturn((ReturnStatement) astNode);
                    case Token.NEW /* 30 */:
                        return transformNewExpr((NewExpression) astNode);
                    case Token.GETPROP /* 33 */:
                        return transformPropertyGet((PropertyGet) astNode);
                    case Token.GETELEM /* 36 */:
                        return transformElementGet((ElementGet) astNode);
                    case Token.REGEXP /* 48 */:
                        return transformRegExp((RegExpLiteral) astNode);
                    case Token.THROW /* 50 */:
                        return transformThrow((ThrowStatement) astNode);
                    case Token.YIELD /* 73 */:
                        break;
                    case Token.HOOK /* 106 */:
                        return transformCondExpr((ConditionalExpression) astNode);
                    case Token.FUNCTION /* 113 */:
                        return transformFunction((FunctionNode) astNode);
                    case Token.IF /* 116 */:
                        return transformIf((IfStatement) astNode);
                    case Token.SWITCH /* 118 */:
                        return transformSwitch((SwitchStatement) astNode);
                    case Token.WITH /* 127 */:
                        return transformWith((WithStatement) astNode);
                    case 140:
                        return transformScript((ScriptNode) astNode);
                    case Token.ARRAYCOMP /* 161 */:
                        return transformArrayComp((ArrayComprehension) astNode);
                    case Token.TAGGED_TEMPLATE_LITERAL /* 173 */:
                        return transformTemplateLiteralCall((TaggedTemplateLiteral) astNode);
                    default:
                        switch (type) {
                            case Token.CALL /* 38 */:
                                return transformFunctionCall((FunctionCall) astNode);
                            case Token.NAME /* 39 */:
                                return transformName((Name) astNode);
                            case Token.NUMBER /* 40 */:
                                return transformNumber((NumberLiteral) astNode);
                            case Token.STRING /* 41 */:
                                return transformString((StringLiteral) astNode);
                            default:
                                switch (type) {
                                    case Token.WHILE /* 121 */:
                                        return transformWhileLoop((WhileLoop) astNode);
                                    case Token.DO /* 122 */:
                                        return transformDoLoop((DoLoop) astNode);
                                    case Token.FOR /* 123 */:
                                        return astNode instanceof ForInLoop ? transformForInLoop((ForInLoop) astNode) : transformForLoop((ForLoop) astNode);
                                    case Token.BREAK /* 124 */:
                                        return transformBreak((BreakStatement) astNode);
                                    case Token.CONTINUE /* 125 */:
                                        return transformContinue((ContinueStatement) astNode);
                                    default:
                                        switch (type) {
                                            case Token.DEBUGGER /* 164 */:
                                                break;
                                            case Token.COMMENT /* 165 */:
                                                break;
                                            case Token.GENEXPR /* 166 */:
                                                return transformGenExpr((GeneratorExpression) astNode);
                                            default:
                                                if (astNode instanceof ExpressionStatement) {
                                                    return transformExprStmt((ExpressionStatement) astNode);
                                                }
                                                if (astNode instanceof Assignment) {
                                                    return transformAssignment((Assignment) astNode);
                                                }
                                                if (astNode instanceof UnaryExpression) {
                                                    return transformUnary((UnaryExpression) astNode);
                                                }
                                                if (astNode instanceof UpdateExpression) {
                                                    return transformUpdate((UpdateExpression) astNode);
                                                }
                                                if (astNode instanceof XmlMemberGet) {
                                                    return transformXmlMemberGet((XmlMemberGet) astNode);
                                                }
                                                if (astNode instanceof InfixExpression) {
                                                    return transformInfix((InfixExpression) astNode);
                                                }
                                                if (astNode instanceof VariableDeclaration) {
                                                    return transformVariables((VariableDeclaration) astNode);
                                                }
                                                if (astNode instanceof ParenthesizedExpression) {
                                                    return transformParenExpr((ParenthesizedExpression) astNode);
                                                }
                                                if (astNode instanceof LabeledStatement) {
                                                    return transformLabeledStatement((LabeledStatement) astNode);
                                                }
                                                if (astNode instanceof LetNode) {
                                                    return transformLetNode((LetNode) astNode);
                                                }
                                                if (astNode instanceof XmlRef) {
                                                    return transformXmlRef((XmlRef) astNode);
                                                }
                                                if (astNode instanceof XmlLiteral) {
                                                    return transformXmlLiteral((XmlLiteral) astNode);
                                                }
                                                w0AmcI.VqSO4Lt(astNode, "Can't transform: ");
                                                return null;
                                        }
                                }
                            case Token.NULL /* 42 */:
                            case Token.THIS /* 43 */:
                            case Token.FALSE /* 44 */:
                            case 45:
                                return transformLiteral(astNode);
                        }
                }
            }
            return transformYield((Yield) astNode);
        }
        return astNode;
    }

    public ScriptNode transformTree(AstRoot astRoot) {
        Parser parser = this.parser;
        parser.currentScriptOrFn = astRoot;
        parser.inUseStrictDirective = astRoot.isInStrictMode();
        int currentOffset = this.decompiler.getCurrentOffset();
        ScriptNode scriptNode = (ScriptNode) transform(astRoot);
        scriptNode.setEncodedSourceBounds(currentOffset, this.decompiler.getCurrentOffset());
        if (this.parser.compilerEnv.isGeneratingSource()) {
            scriptNode.setEncodedSource(this.decompiler.getEncodedSource());
        }
        this.decompiler = null;
        return scriptNode;
    }

    public IRFactory(CompilerEnvirons compilerEnvirons) {
        this(compilerEnvirons, compilerEnvirons.getErrorReporter());
    }

    private Node transformXmlRef(XmlRef xmlRef) {
        return transformXmlRef(null, xmlRef, xmlRef.isAttributeAccess() ? 2 : 0);
    }
}
