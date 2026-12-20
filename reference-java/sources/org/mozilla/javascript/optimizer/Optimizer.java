package org.mozilla.javascript.optimizer;

import org.mozilla.javascript.Node;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.ScriptNode;

/* loaded from: classes2.dex */
class Optimizer {
    static final int AnyType = 3;
    static final int NoType = 0;
    static final int NumberType = 1;
    private boolean inDirectCallFunction;
    private boolean parameterUsedInNumberContext;
    OptFunctionNode theFunction;

    private static void buildStatementList_r(Node node, ObjArray objArray) {
        int type = node.getType();
        if (type != 133 && type != 145 && type != 136 && type != 113) {
            objArray.add(node);
            return;
        }
        for (Node firstChild = node.getFirstChild(); firstChild != null; firstChild = firstChild.getNext()) {
            buildStatementList_r(firstChild, objArray);
        }
    }

    private boolean convertParameter(Node node) {
        if (!this.inDirectCallFunction || node.getType() != 55) {
            return false;
        }
        if (!this.theFunction.isParameter(this.theFunction.getVarIndex(node))) {
            return false;
        }
        node.removeProp(8);
        return true;
    }

    private void markDCPNumberContext(Node node) {
        if (this.inDirectCallFunction && node.getType() == 55) {
            if (this.theFunction.isParameter(this.theFunction.getVarIndex(node))) {
                this.parameterUsedInNumberContext = true;
            }
        }
    }

    private void optimizeFunction(OptFunctionNode optFunctionNode) {
        if (optFunctionNode.fnode.requiresActivation()) {
            return;
        }
        this.inDirectCallFunction = optFunctionNode.isTargetOfDirectCall();
        this.theFunction = optFunctionNode;
        ObjArray objArray = new ObjArray();
        buildStatementList_r(optFunctionNode.fnode, objArray);
        int size = objArray.size();
        Node[] nodeArr = new Node[size];
        objArray.toArray(nodeArr);
        Block.runFlowAnalyzes(optFunctionNode, nodeArr);
        if (optFunctionNode.fnode.requiresActivation()) {
            return;
        }
        this.parameterUsedInNumberContext = false;
        for (int i = 0; i < size; i++) {
            rewriteForNumberVariables(nodeArr[i], 1);
        }
        optFunctionNode.setParameterNumberContext(this.parameterUsedInNumberContext);
    }

    private void rewriteAsObjectChildren(Node node, Node node2) {
        while (node2 != null) {
            Node next = node2.getNext();
            if (rewriteForNumberVariables(node2, 0) == 1 && !convertParameter(node2)) {
                node.removeChild(node2);
                Node node3 = new Node(Token.TO_OBJECT, node2);
                if (next == null) {
                    node.addChildToBack(node3);
                } else {
                    node.addChildBefore(node3, next);
                }
            }
            node2 = next;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0251 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int rewriteForNumberVariables(Node node, int i) {
        int rewriteForNumberVariables;
        int type = node.getType();
        if (type == 40) {
            node.putIntProp(8, 0);
            return 1;
        }
        if (type != 75) {
            if (type == 137) {
                if (rewriteForNumberVariables(node.getFirstChild(), 1) == 1) {
                    node.putIntProp(8, 0);
                }
                return 0;
            }
            if (type != 144) {
                if (type != 160) {
                    if (type == 55) {
                        int varIndex = this.theFunction.getVarIndex(node);
                        if (this.inDirectCallFunction && this.theFunction.isParameter(varIndex) && i == 1) {
                            node.putIntProp(8, 0);
                            return 1;
                        }
                        if (!this.theFunction.isNumberVar(varIndex)) {
                            return 0;
                        }
                        node.putIntProp(8, 0);
                        return 1;
                    }
                    if (type != 56) {
                        if (type == 110 || type == 111) {
                            Node firstChild = node.getFirstChild();
                            int rewriteForNumberVariables2 = rewriteForNumberVariables(firstChild, 1);
                            if (firstChild.getType() != 55) {
                                if (firstChild.getType() == 36 || firstChild.getType() == 33) {
                                    return rewriteForNumberVariables2;
                                }
                                return 0;
                            }
                            if (rewriteForNumberVariables2 != 1 || convertParameter(firstChild)) {
                                return 0;
                            }
                            node.putIntProp(8, 0);
                            markDCPNumberContext(firstChild);
                            return 1;
                        }
                        switch (type) {
                            default:
                                switch (type) {
                                    case 14:
                                    case 15:
                                    case 16:
                                    case 17:
                                        Node firstChild2 = node.getFirstChild();
                                        Node next = firstChild2.getNext();
                                        int rewriteForNumberVariables3 = rewriteForNumberVariables(firstChild2, 1);
                                        int rewriteForNumberVariables4 = rewriteForNumberVariables(next, 1);
                                        markDCPNumberContext(firstChild2);
                                        markDCPNumberContext(next);
                                        if (!convertParameter(firstChild2)) {
                                            if (!convertParameter(next)) {
                                                if (rewriteForNumberVariables3 != 1) {
                                                    if (rewriteForNumberVariables4 == 1) {
                                                        node.putIntProp(8, 2);
                                                        break;
                                                    }
                                                } else if (rewriteForNumberVariables4 != 1) {
                                                    node.putIntProp(8, 1);
                                                    break;
                                                } else {
                                                    node.putIntProp(8, 0);
                                                    break;
                                                }
                                            } else if (rewriteForNumberVariables3 == 1) {
                                                node.putIntProp(8, 1);
                                                break;
                                            }
                                        } else if (!convertParameter(next) && rewriteForNumberVariables4 == 1) {
                                            node.putIntProp(8, 2);
                                            break;
                                        }
                                        break;
                                    default:
                                        switch (type) {
                                            case 21:
                                                Node firstChild3 = node.getFirstChild();
                                                Node next2 = firstChild3.getNext();
                                                int rewriteForNumberVariables5 = rewriteForNumberVariables(firstChild3, 1);
                                                int rewriteForNumberVariables6 = rewriteForNumberVariables(next2, 1);
                                                if (!convertParameter(firstChild3)) {
                                                    if (!convertParameter(next2)) {
                                                        if (rewriteForNumberVariables5 != 1) {
                                                            if (rewriteForNumberVariables6 == 1) {
                                                                node.putIntProp(8, 2);
                                                                break;
                                                            }
                                                        } else if (rewriteForNumberVariables6 != 1) {
                                                            node.putIntProp(8, 1);
                                                            break;
                                                        } else {
                                                            node.putIntProp(8, 0);
                                                            break;
                                                        }
                                                    } else if (rewriteForNumberVariables5 == 1) {
                                                        node.putIntProp(8, 1);
                                                        break;
                                                    }
                                                } else if (!convertParameter(next2) && rewriteForNumberVariables6 == 1) {
                                                    node.putIntProp(8, 2);
                                                    break;
                                                }
                                                break;
                                            case 22:
                                            case 23:
                                            case 24:
                                            case 25:
                                                break;
                                            default:
                                                switch (type) {
                                                    case 27:
                                                    case 28:
                                                    case 29:
                                                        Node firstChild4 = node.getFirstChild();
                                                        if (rewriteForNumberVariables(firstChild4, 1) == 1 && !convertParameter(firstChild4)) {
                                                            node.putIntProp(8, 0);
                                                            markDCPNumberContext(firstChild4);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        switch (type) {
                                                            case Token.GETELEM /* 36 */:
                                                                Node firstChild5 = node.getFirstChild();
                                                                Node next3 = firstChild5.getNext();
                                                                if (rewriteForNumberVariables(firstChild5, 1) == 1 && !convertParameter(firstChild5)) {
                                                                    node.removeChild(firstChild5);
                                                                    node.addChildToFront(new Node(Token.TO_OBJECT, firstChild5));
                                                                }
                                                                if (rewriteForNumberVariables(next3, 1) == 1 && !convertParameter(next3)) {
                                                                    node.putIntProp(8, 2);
                                                                    break;
                                                                }
                                                                break;
                                                            case Token.SETELEM /* 37 */:
                                                                break;
                                                            case Token.CALL /* 38 */:
                                                                Node firstChild6 = node.getFirstChild();
                                                                rewriteAsObjectChildren(firstChild6, firstChild6.getFirstChild());
                                                                Node next4 = firstChild6.getNext();
                                                                if (((OptFunctionNode) node.getProp(9)) == null) {
                                                                    rewriteAsObjectChildren(node, next4);
                                                                    break;
                                                                } else {
                                                                    while (next4 != null) {
                                                                        if (rewriteForNumberVariables(next4, 1) == 1) {
                                                                            markDCPNumberContext(next4);
                                                                        }
                                                                        next4 = next4.getNext();
                                                                    }
                                                                    break;
                                                                }
                                                            default:
                                                                rewriteAsObjectChildren(node, node.getFirstChild());
                                                                break;
                                                        }
                                                }
                                        }
                                    case 18:
                                    case 19:
                                        Node firstChild7 = node.getFirstChild();
                                        Node next5 = firstChild7.getNext();
                                        rewriteForNumberVariables = rewriteForNumberVariables(firstChild7, 1);
                                        int rewriteForNumberVariables7 = rewriteForNumberVariables(next5, 1);
                                        markDCPNumberContext(firstChild7);
                                        markDCPNumberContext(next5);
                                        if (rewriteForNumberVariables == 1) {
                                            if (rewriteForNumberVariables7 == 1) {
                                                if (!convertParameter(firstChild7)) {
                                                    node.removeChild(firstChild7);
                                                    node.addChildToFront(new Node(Token.TO_DOUBLE, firstChild7));
                                                    node.putIntProp(8, 0);
                                                    break;
                                                }
                                            }
                                        } else if (rewriteForNumberVariables7 != 1) {
                                            if (!convertParameter(next5)) {
                                                node.removeChild(next5);
                                                node.addChildToBack(new Node(Token.TO_DOUBLE, next5));
                                                node.putIntProp(8, 0);
                                                break;
                                            }
                                        } else {
                                            node.putIntProp(8, 0);
                                            break;
                                        }
                                        break;
                                }
                            case 9:
                            case 10:
                            case 11:
                                break;
                        }
                        return 0;
                    }
                }
                Node next6 = node.getFirstChild().getNext();
                int rewriteForNumberVariables8 = rewriteForNumberVariables(next6, 1);
                int varIndex2 = this.theFunction.getVarIndex(node);
                if (this.inDirectCallFunction && this.theFunction.isParameter(varIndex2)) {
                    if (rewriteForNumberVariables8 != 1) {
                        return rewriteForNumberVariables8;
                    }
                    if (convertParameter(next6)) {
                        markDCPNumberContext(next6);
                        return 0;
                    }
                    node.putIntProp(8, 0);
                    return 1;
                }
                if (!this.theFunction.isNumberVar(varIndex2)) {
                    if (rewriteForNumberVariables8 == 1 && !convertParameter(next6)) {
                        node.removeChild(next6);
                        node.addChildToBack(new Node(Token.TO_OBJECT, next6));
                    }
                    return 0;
                }
                if (rewriteForNumberVariables8 != 1) {
                    node.removeChild(next6);
                    node.addChildToBack(new Node(Token.TO_DOUBLE, next6));
                }
                node.putIntProp(8, 0);
                markDCPNumberContext(next6);
                return 1;
            }
            Node firstChild8 = node.getFirstChild();
            Node next7 = firstChild8.getNext();
            Node next8 = next7.getNext();
            if (rewriteForNumberVariables(firstChild8, 1) == 1 && !convertParameter(firstChild8)) {
                node.removeChild(firstChild8);
                node.addChildToFront(new Node(Token.TO_OBJECT, firstChild8));
            }
            if (rewriteForNumberVariables(next7, 1) == 1 && !convertParameter(next7)) {
                node.putIntProp(8, 1);
            }
            if (rewriteForNumberVariables(next8, 1) == 1 && !convertParameter(next8)) {
                node.removeChild(next8);
                node.addChildToBack(new Node(Token.TO_OBJECT, next8));
            }
            return 0;
        }
        Node firstChild72 = node.getFirstChild();
        Node next52 = firstChild72.getNext();
        rewriteForNumberVariables = rewriteForNumberVariables(firstChild72, 1);
        int rewriteForNumberVariables72 = rewriteForNumberVariables(next52, 1);
        markDCPNumberContext(firstChild72);
        markDCPNumberContext(next52);
        if (rewriteForNumberVariables == 1) {
        }
    }

    public void optimize(ScriptNode scriptNode) {
        int functionCount = scriptNode.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            optimizeFunction(OptFunctionNode.get(scriptNode, i));
        }
    }
}
