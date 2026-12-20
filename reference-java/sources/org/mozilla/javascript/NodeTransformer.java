package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;

/* loaded from: classes2.dex */
public class NodeTransformer {
    private boolean hasFinally;
    private ObjArray loopEnds;
    private ObjArray loops;

    private static Node addBeforeCurrent(Node node, Node node2, Node node3, Node node4) {
        if (node2 == null) {
            if (node3 != node.getFirstChild()) {
                Kit.codeBug();
            }
            node.addChildToFront(node4);
            return node4;
        }
        if (node3 != node2.getNext()) {
            Kit.codeBug();
        }
        node.addChildAfter(node4, node2);
        return node4;
    }

    private static Node replaceCurrent(Node node, Node node2, Node node3, Node node4) {
        if (node2 == null) {
            if (node3 != node.getFirstChild()) {
                Kit.codeBug();
            }
            node.replaceChild(node3, node4);
            return node4;
        }
        if (node2.next == node3) {
            node.replaceChildAfter(node2, node4);
            return node4;
        }
        node.replaceChild(node3, node4);
        return node4;
    }

    private void transformCompilationUnit(ScriptNode scriptNode, boolean z) {
        this.loops = new ObjArray();
        this.loopEnds = new ObjArray();
        this.hasFinally = false;
        boolean z2 = scriptNode.getType() != 113 || ((FunctionNode) scriptNode).requiresActivation();
        scriptNode.flattenSymbolTable(!z2);
        transformCompilationUnit_r(scriptNode, scriptNode, scriptNode, z2, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0173  */
    /* JADX WARN: Type inference failed for: r13v7, types: [org.mozilla.javascript.ast.Scope] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void transformCompilationUnit_r(ScriptNode scriptNode, Node node, Scope scope, boolean z, boolean z2) {
        Node node2;
        int i;
        Node node3;
        Node firstChild;
        Scope definingScope;
        Node firstChild2;
        NodeTransformer nodeTransformer = this;
        ScriptNode scriptNode2 = scriptNode;
        Scope scope2 = scope;
        ?? r7 = 0;
        Node node4 = null;
        while (true) {
            if (node4 == null) {
                node4 = node.getFirstChild();
                node2 = r7;
            } else {
                node2 = node4;
                node4 = node4.getNext();
            }
            if (node4 == null) {
                return;
            }
            int type = node4.getType();
            if (z && ((type == 133 || type == 136 || type == 161) && (node4 instanceof Scope))) {
                ?? r13 = (Scope) node4;
                if (r13.getSymbolTable() != null) {
                    Node node5 = new Node(type == 161 ? 162 : 157);
                    Node node6 = new Node(Token.LET);
                    node5.addChildToBack(node6);
                    Iterator<String> it = r13.getSymbolTable().keySet().iterator();
                    while (it.hasNext()) {
                        node6.addChildToBack(Node.newString(39, it.next()));
                    }
                    r13.setSymbolTable(r7);
                    Node replaceCurrent = replaceCurrent(node, node2, node4, node5);
                    int type2 = replaceCurrent.getType();
                    node5.addChildToBack(node4);
                    node4 = replaceCurrent;
                    type = type2;
                }
            }
            if (type != 3) {
                boolean z3 = false;
                if (type != 4) {
                    if (type != 7) {
                        if (type != 8) {
                            if (type == 38) {
                                nodeTransformer.visitCall(node4, scriptNode2);
                            } else if (type != 39) {
                                if (type != 73) {
                                    if (type != 84) {
                                        if (type != 118) {
                                            if (type != 141) {
                                                if (type != 162) {
                                                    if (type != 169) {
                                                        switch (type) {
                                                            case Token.NEW /* 30 */:
                                                                nodeTransformer.visitNew(node4, scriptNode2);
                                                                break;
                                                            case Token.DELPROP /* 31 */:
                                                                break;
                                                            case 32:
                                                                break;
                                                            default:
                                                                switch (type) {
                                                                    case Token.BREAK /* 124 */:
                                                                    case Token.CONTINUE /* 125 */:
                                                                        Jump jump = (Jump) node4;
                                                                        Jump jumpStatement = jump.getJumpStatement();
                                                                        if (jumpStatement == null) {
                                                                            Kit.codeBug();
                                                                        }
                                                                        int size = nodeTransformer.loops.size();
                                                                        while (size != 0) {
                                                                            size--;
                                                                            Node node7 = (Node) nodeTransformer.loops.get(size);
                                                                            if (node7 == jumpStatement) {
                                                                                if (type == 124) {
                                                                                    jump.target = jumpStatement.target;
                                                                                } else {
                                                                                    jump.target = jumpStatement.getContinue();
                                                                                }
                                                                                jump.setType(5);
                                                                                break;
                                                                            } else {
                                                                                int type3 = node7.getType();
                                                                                if (type3 == 127) {
                                                                                    node2 = addBeforeCurrent(node, node2, node4, new Node(3));
                                                                                } else if (type3 == 84) {
                                                                                    Jump jump2 = new Jump(Token.JSR);
                                                                                    jump2.target = ((Jump) node7).getFinally();
                                                                                    node2 = addBeforeCurrent(node, node2, node4, jump2);
                                                                                }
                                                                            }
                                                                        }
                                                                        throw Kit.codeBug();
                                                                    case Token.VAR /* 126 */:
                                                                        Node node8 = new Node(Token.BLOCK);
                                                                        firstChild2 = node4.getFirstChild();
                                                                        while (firstChild2 != null) {
                                                                            Node next = firstChild2.getNext();
                                                                            if (firstChild2.getType() == 39) {
                                                                                if (firstChild2.hasChildren()) {
                                                                                    Node firstChild3 = firstChild2.getFirstChild();
                                                                                    firstChild2.removeChild(firstChild3);
                                                                                    firstChild2.setType(49);
                                                                                    firstChild2 = new Node(type == 158 ? Token.SETCONST : 8, firstChild2, firstChild3);
                                                                                } else {
                                                                                    firstChild2 = next;
                                                                                }
                                                                            } else if (firstChild2.getType() != 162) {
                                                                                throw Kit.codeBug();
                                                                            }
                                                                            node8.addChildToBack(new Node(Token.EXPR_VOID, firstChild2, node4.getLineno()));
                                                                            firstChild2 = next;
                                                                        }
                                                                        node4 = replaceCurrent(node, node2, node4, node8);
                                                                        break;
                                                                    case Token.WITH /* 127 */:
                                                                        nodeTransformer.loops.push(node4);
                                                                        Node next2 = node4.getNext();
                                                                        if (next2.getType() != 3) {
                                                                            Kit.codeBug();
                                                                        }
                                                                        nodeTransformer.loopEnds.push(next2);
                                                                        break;
                                                                    default:
                                                                        switch (type) {
                                                                            case Token.LABEL /* 134 */:
                                                                            case Token.LOOP /* 136 */:
                                                                                break;
                                                                            case Token.TARGET /* 135 */:
                                                                                break;
                                                                            default:
                                                                                switch (type) {
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                    }
                                                }
                                                if (node4.getFirstChild().getType() == 157) {
                                                    node4 = nodeTransformer.visitLet(scriptNode2.getType() != 113 || ((FunctionNode) scriptNode2).requiresActivation(), node, node2, node4);
                                                }
                                                Node node82 = new Node(Token.BLOCK);
                                                firstChild2 = node4.getFirstChild();
                                                while (firstChild2 != null) {
                                                }
                                                node4 = replaceCurrent(node, node2, node4, node82);
                                            } else {
                                                Scope definingScope2 = scope2.getDefiningScope(node4.getString());
                                                if (definingScope2 != null) {
                                                    node4.setScope(definingScope2);
                                                }
                                            }
                                        }
                                        nodeTransformer.loops.push(node4);
                                        nodeTransformer.loopEnds.push(((Jump) node4).target);
                                    } else {
                                        Node node9 = ((Jump) node4).getFinally();
                                        if (node9 != null) {
                                            nodeTransformer.hasFinally = true;
                                            nodeTransformer.loops.push(node4);
                                            nodeTransformer.loopEnds.push(node9);
                                        }
                                    }
                                }
                                ((FunctionNode) scriptNode2).addResumptionPoint(node4);
                            }
                        } else if (z2) {
                            node4.setType(74);
                        }
                        if (!z) {
                            if (type == 39) {
                                firstChild = node4;
                            } else {
                                firstChild = node4.getFirstChild();
                                if (firstChild.getType() != 49) {
                                    if (type != 31) {
                                        throw Kit.codeBug();
                                    }
                                }
                            }
                            if (firstChild.getScope() == null && (definingScope = scope2.getDefiningScope(firstChild.getString())) != null) {
                                firstChild.setScope(definingScope);
                                if (type == 39) {
                                    node4.setType(55);
                                } else if (type == 8 || type == 74) {
                                    node4.setType(56);
                                    firstChild.setType(41);
                                } else if (type == 159) {
                                    node4.setType(160);
                                    firstChild.setType(41);
                                } else {
                                    if (type != 31) {
                                        throw Kit.codeBug();
                                    }
                                    node4 = replaceCurrent(node, node2, node4, new Node(44));
                                }
                            }
                        }
                    }
                    Node firstChild4 = node4.getFirstChild();
                    if (type == 7) {
                        while (firstChild4.getType() == 26) {
                            firstChild4 = firstChild4.getFirstChild();
                        }
                        if (firstChild4.getType() == 12 || firstChild4.getType() == 13) {
                            Node firstChild5 = firstChild4.getFirstChild();
                            Node lastChild = firstChild4.getLastChild();
                            if (firstChild5.getType() == 39 && firstChild5.getString().equals("undefined")) {
                                firstChild4 = lastChild;
                            } else if (lastChild.getType() == 39 && lastChild.getString().equals("undefined")) {
                                firstChild4 = firstChild5;
                            }
                        }
                    }
                    if (firstChild4.getType() == 33) {
                        firstChild4.setType(34);
                    }
                } else {
                    if (scriptNode2.getType() == 113 && ((FunctionNode) scriptNode2).isGenerator()) {
                        z3 = true;
                    }
                    if (z3) {
                        i = 1;
                        node4.putIntProp(20, 1);
                    } else {
                        i = 1;
                    }
                    if (nodeTransformer.hasFinally) {
                        int size2 = nodeTransformer.loops.size() - i;
                        Node node10 = null;
                        while (size2 >= 0) {
                            Node node11 = (Node) nodeTransformer.loops.get(size2);
                            int type4 = node11.getType();
                            if (type4 == 84 || type4 == 127) {
                                if (type4 == 84) {
                                    Jump jump3 = new Jump(Token.JSR);
                                    jump3.target = ((Jump) node11).getFinally();
                                    node3 = jump3;
                                } else {
                                    node3 = new Node(3);
                                }
                                node10 = node10 == null ? new Node(Token.BLOCK, node4.getLineno()) : node10;
                                node10.addChildToBack(node3);
                            }
                            size2--;
                            node10 = node10;
                        }
                        if (node10 != null) {
                            Node firstChild6 = node4.getFirstChild();
                            Node replaceCurrent2 = replaceCurrent(node, node2, node4, node10);
                            if (firstChild6 == null || z3) {
                                node10.addChildToBack(node4);
                            } else {
                                Node node12 = new Node(Token.EXPR_RESULT, firstChild6);
                                node10.addChildToFront(node12);
                                node10.addChildToBack(new Node(65));
                                nodeTransformer.transformCompilationUnit_r(scriptNode2, node12, scope2, z, z2);
                            }
                            scriptNode2 = scriptNode;
                            scope2 = scope;
                            node4 = replaceCurrent2;
                            r7 = 0;
                        }
                    }
                }
                nodeTransformer.transformCompilationUnit_r(scriptNode, node4, !(node4 instanceof Scope) ? (Scope) node4 : scope, z, z2);
                nodeTransformer = this;
                scriptNode2 = scriptNode;
                scope2 = scope;
                r7 = 0;
            }
            if (!nodeTransformer.loopEnds.isEmpty() && nodeTransformer.loopEnds.peek() == node4) {
                nodeTransformer.loopEnds.pop();
                nodeTransformer.loops.pop();
            }
            nodeTransformer.transformCompilationUnit_r(scriptNode, node4, !(node4 instanceof Scope) ? (Scope) node4 : scope, z, z2);
            nodeTransformer = this;
            scriptNode2 = scriptNode;
            scope2 = scope;
            r7 = 0;
        }
    }

    public final void transform(ScriptNode scriptNode, boolean z, CompilerEnvirons compilerEnvirons) {
        if (compilerEnvirons.getLanguageVersion() >= 200 && scriptNode.isInStrictMode()) {
            z = true;
        }
        transformCompilationUnit(scriptNode, z);
        for (int i = 0; i != scriptNode.getFunctionCount(); i++) {
            transform(scriptNode.getFunctionNode(i), z, compilerEnvirons);
        }
    }

    public void visitCall(Node node, ScriptNode scriptNode) {
    }

    public Node visitLet(boolean z, Node node, Node node2, Node node3) {
        Node node4;
        Node node5;
        Node node6;
        Node node7;
        Node firstChild = node3.getFirstChild();
        Node next = firstChild.getNext();
        node3.removeChild(firstChild);
        node3.removeChild(next);
        int type = node3.getType();
        int i = Token.LETEXPR;
        boolean z2 = type == 162;
        int i2 = Token.LET;
        if (z) {
            Node replaceCurrent = replaceCurrent(node, node2, node3, new Node(z2 ? 163 : 133));
            ArrayList arrayList = new ArrayList();
            Node node8 = new Node(67);
            Node firstChild2 = firstChild.getFirstChild();
            while (firstChild2 != null) {
                if (firstChild2.getType() == i) {
                    List list = (List) firstChild2.getProp(22);
                    Node firstChild3 = firstChild2.getFirstChild();
                    if (firstChild3.getType() != i2) {
                        throw Kit.codeBug();
                    }
                    node6 = z2 ? new Node(92, firstChild3.getNext(), next) : new Node(Token.BLOCK, new Node(Token.EXPR_VOID, firstChild3.getNext()), next);
                    if (list != null) {
                        arrayList.addAll(list);
                        for (int i3 = 0; i3 < list.size(); i3++) {
                            node8.addChildToBack(new Node(130, Node.newNumber(0.0d)));
                        }
                    }
                    node7 = firstChild3.getFirstChild();
                } else {
                    node6 = next;
                    node7 = firstChild2;
                }
                if (node7.getType() != 39) {
                    throw Kit.codeBug();
                }
                arrayList.add(ScriptRuntime.getIndexObject(node7.getString()));
                Node firstChild4 = node7.getFirstChild();
                if (firstChild4 == null) {
                    firstChild4 = new Node(130, Node.newNumber(0.0d));
                }
                node8.addChildToBack(firstChild4);
                firstChild2 = firstChild2.getNext();
                next = node6;
                i = Token.LETEXPR;
                i2 = Token.LET;
            }
            node8.putProp(12, arrayList.toArray());
            replaceCurrent.addChildToBack(new Node(2, node8));
            replaceCurrent.addChildToBack(new Node(Token.WITH, next));
            replaceCurrent.addChildToBack(new Node(3));
            return replaceCurrent;
        }
        Node replaceCurrent2 = replaceCurrent(node, node2, node3, new Node(z2 ? 92 : 133));
        Node node9 = new Node(92);
        Node firstChild5 = firstChild.getFirstChild();
        while (firstChild5 != null) {
            if (firstChild5.getType() == 162) {
                Node firstChild6 = firstChild5.getFirstChild();
                if (firstChild6.getType() != 157) {
                    throw Kit.codeBug();
                }
                node4 = z2 ? new Node(92, firstChild6.getNext(), next) : new Node(Token.BLOCK, new Node(Token.EXPR_VOID, firstChild6.getNext()), next);
                Scope.joinScopes((Scope) firstChild5, (Scope) node3);
                node5 = firstChild6.getFirstChild();
            } else {
                node4 = next;
                node5 = firstChild5;
            }
            if (node5.getType() != 39) {
                throw Kit.codeBug();
            }
            Node newString = Node.newString(node5.getString());
            newString.setScope((Scope) node3);
            Node firstChild7 = node5.getFirstChild();
            if (firstChild7 == null) {
                firstChild7 = new Node(130, Node.newNumber(0.0d));
            }
            node9.addChildToBack(new Node(56, newString, firstChild7));
            firstChild5 = firstChild5.getNext();
            next = node4;
        }
        if (z2) {
            replaceCurrent2.addChildToBack(node9);
            node3.setType(92);
            replaceCurrent2.addChildToBack(node3);
            node3.addChildToBack(next);
            if (next instanceof Scope) {
                Scope scope = (Scope) next;
                Scope parentScope = scope.getParentScope();
                Scope scope2 = (Scope) node3;
                scope.setParentScope(scope2);
                scope2.setParentScope(parentScope);
                return replaceCurrent2;
            }
        } else {
            replaceCurrent2.addChildToBack(new Node(Token.EXPR_VOID, node9));
            node3.setType(Token.BLOCK);
            replaceCurrent2.addChildToBack(node3);
            node3.addChildrenToBack(next);
            if (next instanceof Scope) {
                Scope scope3 = (Scope) next;
                Scope parentScope2 = scope3.getParentScope();
                Scope scope4 = (Scope) node3;
                scope3.setParentScope(scope4);
                scope4.setParentScope(parentScope2);
            }
        }
        return replaceCurrent2;
    }

    public void visitNew(Node node, ScriptNode scriptNode) {
    }

    public final void transform(ScriptNode scriptNode, CompilerEnvirons compilerEnvirons) {
        transform(scriptNode, false, compilerEnvirons);
    }
}
