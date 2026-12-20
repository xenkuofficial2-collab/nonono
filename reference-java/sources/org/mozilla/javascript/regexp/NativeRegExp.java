package org.mozilla.javascript.regexp;

import defpackage.H6OWkXZ5h;
import defpackage.hLre3N;
import defpackage.xd5R7wH;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Symbol;
import org.mozilla.javascript.SymbolKey;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.TopLevel;
import org.mozilla.javascript.Undefined;

/* loaded from: classes2.dex */
public class NativeRegExp extends IdScriptableObject {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int ANCHOR_BOL = -2;
    private static final int INDEX_LEN = 2;
    private static final int Id_compile = 1;
    private static final int Id_dotAll = 7;
    private static final int Id_exec = 4;
    private static final int Id_flags = 3;
    private static final int Id_global = 4;
    private static final int Id_ignoreCase = 5;
    private static final int Id_lastIndex = 1;
    private static final int Id_multiline = 6;
    private static final int Id_prefix = 6;
    private static final int Id_source = 2;
    private static final int Id_sticky = 8;
    private static final int Id_test = 5;
    private static final int Id_toSource = 3;
    private static final int Id_toString = 2;
    public static final int JSREG_DOTALL = 8;
    public static final int JSREG_FOLD = 2;
    public static final int JSREG_GLOB = 1;
    public static final int JSREG_MULTILINE = 4;
    public static final int JSREG_STICKY = 16;
    public static final int MATCH = 1;
    private static final int MAX_INSTANCE_ID = 8;
    private static final int MAX_PROTOTYPE_ID = 8;
    public static final int PREFIX = 2;
    private static final Object REGEXP_TAG = new Object();
    private static final byte REOP_ALNUM = 9;
    private static final byte REOP_ALT = 31;
    private static final byte REOP_ALTPREREQ = 53;
    private static final byte REOP_ALTPREREQ2 = 55;
    private static final byte REOP_ALTPREREQi = 54;
    private static final byte REOP_ASSERT = 41;
    private static final byte REOP_ASSERTNOTTEST = 44;
    private static final byte REOP_ASSERTTEST = 43;
    private static final byte REOP_ASSERT_NOT = 42;
    private static final byte REOP_BACKREF = 13;
    private static final byte REOP_BOL = 2;
    private static final byte REOP_CLASS = 22;
    private static final byte REOP_DIGIT = 7;
    private static final byte REOP_DOT = 6;
    private static final byte REOP_EMPTY = 1;
    private static final byte REOP_END = 57;
    private static final byte REOP_ENDCHILD = 49;
    private static final byte REOP_EOL = 3;
    private static final byte REOP_FLAT = 14;
    private static final byte REOP_FLAT1 = 15;
    private static final byte REOP_FLAT1i = 17;
    private static final byte REOP_FLATi = 16;
    private static final byte REOP_JUMP = 32;
    private static final byte REOP_LPAREN = 29;
    private static final byte REOP_MINIMALOPT = 47;
    private static final byte REOP_MINIMALPLUS = 46;
    private static final byte REOP_MINIMALQUANT = 48;
    private static final byte REOP_MINIMALREPEAT = 52;
    private static final byte REOP_MINIMALSTAR = 45;
    private static final byte REOP_NCLASS = 23;
    private static final byte REOP_NONALNUM = 10;
    private static final byte REOP_NONDIGIT = 8;
    private static final byte REOP_NONSPACE = 12;
    private static final byte REOP_OPT = 28;
    private static final byte REOP_PLUS = 27;
    private static final byte REOP_QUANT = 25;
    private static final byte REOP_REPEAT = 51;
    private static final byte REOP_RPAREN = 30;
    private static final byte REOP_SIMPLE_END = 23;
    private static final byte REOP_SIMPLE_START = 1;
    private static final byte REOP_SPACE = 11;
    private static final byte REOP_STAR = 26;
    private static final byte REOP_UCFLAT1 = 18;
    private static final byte REOP_UCFLAT1i = 19;
    private static final byte REOP_WBDRY = 4;
    private static final byte REOP_WNONBDRY = 5;
    private static final int SymbolId_match = 7;
    private static final int SymbolId_search = 8;
    public static final int TEST = 0;
    private static final boolean debug = false;
    private static final long serialVersionUID = 4965263491464903264L;
    Object lastIndex;
    private int lastIndexAttr;
    private RECompiled re;

    public NativeRegExp(Scriptable scriptable, RECompiled rECompiled) {
        Double d = ScriptRuntime.zeroObj;
        this.lastIndex = d;
        this.lastIndexAttr = 6;
        this.re = rECompiled;
        setLastIndex(d);
        ScriptRuntime.setBuiltinProtoAndParent(this, scriptable, TopLevel.Builtins.RegExp);
    }

    private static void addCharacterRangeToCharSet(RECharSet rECharSet, char c, char c2) {
        int i = c / '\b';
        int i2 = c2 / '\b';
        if (c2 >= rECharSet.length || c > c2) {
            throw ScriptRuntime.constructError("SyntaxError", "invalid range in character class");
        }
        char c3 = (char) (c & 7);
        char c4 = (char) (c2 & 7);
        byte[] bArr = rECharSet.bits;
        if (i == i2) {
            bArr[i] = (byte) (bArr[i] | ((255 >> (7 - (c4 - c3))) << c3));
            return;
        }
        bArr[i] = (byte) ((255 << c3) | bArr[i]);
        while (true) {
            i++;
            byte[] bArr2 = rECharSet.bits;
            if (i >= i2) {
                bArr2[i2] = (byte) (bArr2[i2] | (255 >> (7 - c4)));
                return;
            }
            bArr2[i] = -1;
        }
    }

    private static void addCharacterToCharSet(RECharSet rECharSet, char c) {
        int i = c / '\b';
        if (c >= rECharSet.length) {
            throw ScriptRuntime.constructError("SyntaxError", "invalid range in character class");
        }
        byte[] bArr = rECharSet.bits;
        bArr[i] = (byte) ((1 << (c & 7)) | bArr[i]);
    }

    private static int addIndex(byte[] bArr, int i, int i2) {
        if (i2 < 0) {
            throw Kit.codeBug();
        }
        if (i2 > 65535) {
            throw Context.reportRuntimeError("Too complex regexp");
        }
        bArr[i] = (byte) (i2 >> 8);
        bArr[i + 1] = (byte) i2;
        return i + 2;
    }

    private void appendFlags(StringBuilder sb) {
        if ((this.re.flags & 1) != 0) {
            sb.append('g');
        }
        if ((this.re.flags & 2) != 0) {
            sb.append('i');
        }
        if ((this.re.flags & 4) != 0) {
            sb.append('m');
        }
        if ((this.re.flags & 8) != 0) {
            sb.append('s');
        }
        if ((this.re.flags & 16) != 0) {
            sb.append('y');
        }
    }

    private static boolean backrefMatcher(REGlobalData rEGlobalData, int i, String str, int i2) {
        long[] jArr = rEGlobalData.parens;
        if (jArr == null || i >= jArr.length) {
            return false;
        }
        int parensIndex = rEGlobalData.parensIndex(i);
        if (parensIndex == -1) {
            return true;
        }
        int parensLength = rEGlobalData.parensLength(i);
        int i3 = rEGlobalData.cp;
        if (i3 + parensLength > i2) {
            return false;
        }
        if ((rEGlobalData.regexp.flags & 2) != 0) {
            for (int i4 = 0; i4 < parensLength; i4++) {
                char charAt = str.charAt(parensIndex + i4);
                char charAt2 = str.charAt(rEGlobalData.cp + i4);
                if (charAt != charAt2 && upcase(charAt) != upcase(charAt2)) {
                    return false;
                }
            }
        } else if (!str.regionMatches(parensIndex, str, i3, parensLength)) {
            return false;
        }
        rEGlobalData.cp += parensLength;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0067 A[LOOP:1: B:56:0x0053->B:60:0x0067, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v10, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r9v10, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean calculateBitmapSize(CompilerState compilerState, RENode rENode, char[] cArr, int i, int i2) {
        char c;
        char c2;
        int i3;
        int i4;
        ?? r9;
        rENode.bmsize = 0;
        rENode.sense = true;
        if (i == i2) {
            return true;
        }
        if (cArr[i] == '^') {
            i++;
            rENode.sense = false;
        }
        char c3 = 0;
        boolean z = false;
        char c4 = 0;
        while (i != i2) {
            char c5 = cArr[i];
            ?? r6 = 92;
            if (c5 == '\\') {
                int i5 = i + 2;
                char c6 = cArr[i + 1];
                if (c6 != 'D' && c6 != 'S' && c6 != 'W') {
                    if (c6 != 'f') {
                        c = c6;
                        if (c6 != 'n') {
                            switch (c6) {
                                case Token.REGEXP /* 48 */:
                                case Token.BINDNAME /* 49 */:
                                case Token.THROW /* 50 */:
                                case Token.RETHROW /* 51 */:
                                case Token.IN /* 52 */:
                                case Token.INSTANCEOF /* 53 */:
                                case Token.LOCAL_LOAD /* 54 */:
                                case Token.GETVAR /* 55 */:
                                    ?? r5 = c6 - '0';
                                    char c7 = cArr[i5];
                                    c = r5;
                                    if ('0' <= c7) {
                                        c = r5;
                                        if (c7 <= '7') {
                                            i5 = i + 3;
                                            r6 = (c7 - '0') + (r5 * 8);
                                            char c8 = cArr[i5];
                                            if ('0' <= c8 && c8 <= '7') {
                                                i5 = i + 4;
                                                ?? r52 = (c8 - '0') + (r6 * 8);
                                                c = r52;
                                                if (r52 > 255) {
                                                    i5 = i + 3;
                                                }
                                            }
                                            c = r6;
                                            break;
                                        }
                                    }
                                    break;
                                default:
                                    switch (c6) {
                                        case Token.ASSIGN_RSH /* 98 */:
                                            c = '\b';
                                            break;
                                        case Token.ASSIGN_URSH /* 99 */:
                                            if (i5 >= i2 || !isControlLetter(cArr[i5])) {
                                                i++;
                                            } else {
                                                i += 3;
                                                char c9 = cArr[i5];
                                            }
                                            c2 = '\\';
                                            break;
                                        case 'd':
                                            if (!z) {
                                                c = '9';
                                                break;
                                            } else {
                                                rENode.bmsize = Parser.ARGC_LIMIT;
                                                break;
                                            }
                                        default:
                                            switch (c6) {
                                                case Token.EXPORT /* 114 */:
                                                    c = '\r';
                                                    break;
                                                case Token.IF /* 116 */:
                                                    c = '\t';
                                                    break;
                                                case Token.ELSE /* 117 */:
                                                    i3 = 4;
                                                    i4 = 0;
                                                    r9 = 0;
                                                    while (i4 < i3 && i5 < i2) {
                                                        int i6 = i5 + 1;
                                                        r9 = Kit.xDigitToInt(cArr[i5], r9);
                                                        if (r9 >= 0) {
                                                            i5 = i6 - (i4 + 1);
                                                            c = r6;
                                                            break;
                                                        } else {
                                                            i4++;
                                                            i5 = i6;
                                                        }
                                                    }
                                                    c = r9;
                                                    break;
                                                case Token.SWITCH /* 118 */:
                                                    c = 11;
                                                    break;
                                                case 'x':
                                                    i3 = 2;
                                                    i4 = 0;
                                                    r9 = 0;
                                                    while (i4 < i3) {
                                                        int i62 = i5 + 1;
                                                        r9 = Kit.xDigitToInt(cArr[i5], r9);
                                                        if (r9 >= 0) {
                                                        }
                                                    }
                                                    c = r9;
                                                    break;
                                            }
                                    }
                            }
                            return true;
                        }
                        c = '\n';
                    } else {
                        c = '\f';
                    }
                    i = i5;
                    c2 = c;
                }
                rENode.bmsize = Parser.ARGC_LIMIT;
                return true;
            }
            i++;
            c2 = c5;
            if (z) {
                if (c4 > c2) {
                    reportError("msg.bad.range", "");
                    return false;
                }
                z = false;
            } else if (i < i2 - 1 && cArr[i] == '-') {
                i++;
                c4 = c2;
                z = true;
            }
            char c10 = c2;
            if ((compilerState.flags & 2) != 0) {
                char c11 = c2;
                char upcase = upcase(c11);
                char downcase = downcase(c11);
                c10 = downcase;
                if (upcase >= downcase) {
                    c10 = upcase;
                }
            }
            if (c10 > c3) {
                c3 = c10;
            }
        }
        rENode.bmsize = c3 + 1;
        return true;
    }

    private static boolean classMatcher(REGlobalData rEGlobalData, RECharSet rECharSet, char c) {
        if (!rECharSet.converted) {
            processCharSet(rEGlobalData, rECharSet);
        }
        int i = c >> 3;
        int i2 = rECharSet.length;
        boolean z = true;
        if (i2 != 0 && c < i2 && (rECharSet.bits[i] & (1 << (c & 7))) != 0) {
            z = false;
        }
        return rECharSet.sense ^ z;
    }

    public static RECompiled compileRE(Context context, String str, String str2, boolean z) {
        int i;
        int i2;
        RECompiled rECompiled = new RECompiled(str);
        int length = str.length();
        if (str2 != null) {
            i = 0;
            for (int i3 = 0; i3 < str2.length(); i3++) {
                char charAt = str2.charAt(i3);
                if (charAt == 'g') {
                    i2 = 1;
                } else if (charAt == 'i') {
                    i2 = 2;
                } else if (charAt == 'm') {
                    i2 = 4;
                } else if (charAt == 's') {
                    i2 = 8;
                } else if (charAt == 'y') {
                    i2 = 16;
                } else {
                    reportError("msg.invalid.re.flag", String.valueOf(charAt));
                    i2 = 0;
                }
                if ((i & i2) != 0) {
                    reportError("msg.invalid.re.flag", String.valueOf(charAt));
                }
                i |= i2;
            }
        } else {
            i = 0;
        }
        rECompiled.flags = i;
        CompilerState compilerState = new CompilerState(context, rECompiled.source, length, i);
        if (z && length > 0) {
            RENode rENode = new RENode(REOP_FLAT);
            compilerState.result = rENode;
            rENode.chr = compilerState.cpbegin[0];
            rENode.length = length;
            rENode.flatIndex = 0;
            compilerState.progLength += 5;
        } else {
            if (!parseDisjunction(compilerState)) {
                return null;
            }
            if (compilerState.maxBackReference > compilerState.parenCount) {
                compilerState = new CompilerState(context, rECompiled.source, length, i);
                compilerState.backReferenceLimit = compilerState.parenCount;
                if (!parseDisjunction(compilerState)) {
                    return null;
                }
            }
        }
        rECompiled.program = new byte[compilerState.progLength + 1];
        int i4 = compilerState.classCount;
        if (i4 != 0) {
            rECompiled.classList = new RECharSet[i4];
            rECompiled.classCount = i4;
        }
        int emitREBytecode = emitREBytecode(compilerState, rECompiled, 0, compilerState.result);
        byte[] bArr = rECompiled.program;
        bArr[emitREBytecode] = REOP_END;
        rECompiled.parenCount = compilerState.parenCount;
        byte b = bArr[0];
        if (b == 2) {
            rECompiled.anchorCh = ANCHOR_BOL;
            return rECompiled;
        }
        if (b != 31) {
            switch (b) {
                case 14:
                case 16:
                    rECompiled.anchorCh = rECompiled.source[getIndex(bArr, 1)];
                    break;
                case 15:
                case 17:
                    rECompiled.anchorCh = (char) (bArr[1] & 255);
                    break;
                case 18:
                case 19:
                    rECompiled.anchorCh = (char) getIndex(bArr, 1);
                    break;
            }
            return null;
        }
        RENode rENode2 = compilerState.result;
        if (rENode2.kid.op == 2 && rENode2.kid2.op == 2) {
            rECompiled.anchorCh = ANCHOR_BOL;
        }
        return rECompiled;
    }

    private static void doFlat(CompilerState compilerState, char c) {
        RENode rENode = new RENode(REOP_FLAT);
        compilerState.result = rENode;
        rENode.chr = c;
        rENode.length = 1;
        rENode.flatIndex = -1;
        compilerState.progLength += 3;
    }

    private static char downcase(char c) {
        if (c >= 128) {
            char lowerCase = Character.toLowerCase(c);
            if (lowerCase >= 128) {
                return lowerCase;
            }
        } else if ('A' <= c && c <= 'Z') {
            return (char) (c + ' ');
        }
        return c;
    }

    private static int emitREBytecode(CompilerState compilerState, RECompiled rECompiled, int i, RENode rENode) {
        int i2;
        byte[] bArr = rECompiled.program;
        while (rENode != null) {
            int i3 = i + 1;
            byte b = rENode.op;
            bArr[i] = b;
            if (b != 1) {
                if (b != 22) {
                    if (b == 25) {
                        int i4 = rENode.min;
                        if (i4 == 0 && rENode.max == -1) {
                            bArr[i] = rENode.greedy ? REOP_STAR : REOP_MINIMALSTAR;
                        } else if (i4 == 0 && rENode.max == 1) {
                            bArr[i] = rENode.greedy ? REOP_OPT : REOP_MINIMALOPT;
                        } else if (i4 == 1 && rENode.max == -1) {
                            bArr[i] = rENode.greedy ? REOP_PLUS : REOP_MINIMALPLUS;
                        } else {
                            if (!rENode.greedy) {
                                bArr[i] = REOP_MINIMALQUANT;
                            }
                            i3 = addIndex(bArr, addIndex(bArr, i3, i4), rENode.max + 1);
                        }
                        int addIndex = addIndex(bArr, addIndex(bArr, i3, rENode.parenCount), rENode.parenIndex);
                        int emitREBytecode = emitREBytecode(compilerState, rECompiled, addIndex + 2, rENode.kid);
                        i2 = emitREBytecode + 1;
                        bArr[emitREBytecode] = REOP_ENDCHILD;
                        resolveForwardJump(bArr, addIndex, i2);
                    } else if (b != 29) {
                        if (b != 31) {
                            if (b == 13) {
                                i = addIndex(bArr, i3, rENode.parenIndex);
                            } else if (b == 14) {
                                if (rENode.flatIndex != -1) {
                                    while (true) {
                                        RENode rENode2 = rENode.next;
                                        if (rENode2 != null && rENode2.op == 14) {
                                            int i5 = rENode.flatIndex;
                                            int i6 = rENode.length;
                                            if (i5 + i6 == rENode2.flatIndex) {
                                                rENode.length = i6 + rENode2.length;
                                                rENode.next = rENode2.next;
                                            }
                                        }
                                    }
                                }
                                int i7 = rENode.flatIndex;
                                if (i7 == -1 || rENode.length <= 1) {
                                    char c = rENode.chr;
                                    if (c < 256) {
                                        if ((compilerState.flags & 2) != 0) {
                                            bArr[i] = REOP_FLAT1i;
                                        } else {
                                            bArr[i] = REOP_FLAT1;
                                        }
                                        i += 2;
                                        bArr[i3] = (byte) c;
                                    } else {
                                        if ((compilerState.flags & 2) != 0) {
                                            bArr[i] = REOP_UCFLAT1i;
                                        } else {
                                            bArr[i] = REOP_UCFLAT1;
                                        }
                                        i = addIndex(bArr, i3, c);
                                    }
                                } else {
                                    if ((compilerState.flags & 2) != 0) {
                                        bArr[i] = REOP_FLATi;
                                    } else {
                                        bArr[i] = REOP_FLAT;
                                    }
                                    i = addIndex(bArr, addIndex(bArr, i3, i7), rENode.length);
                                }
                            } else if (b == 41) {
                                int emitREBytecode2 = emitREBytecode(compilerState, rECompiled, i + 3, rENode.kid);
                                i2 = emitREBytecode2 + 1;
                                bArr[emitREBytecode2] = REOP_ASSERTTEST;
                                resolveForwardJump(bArr, i3, i2);
                            } else if (b != 42) {
                                switch (b) {
                                    case Token.INSTANCEOF /* 53 */:
                                    case Token.LOCAL_LOAD /* 54 */:
                                    case Token.GETVAR /* 55 */:
                                        boolean z = b == 54;
                                        char c2 = rENode.chr;
                                        if (z) {
                                            c2 = upcase(c2);
                                        }
                                        addIndex(bArr, i3, c2);
                                        int i8 = i + 3;
                                        int i9 = rENode.index;
                                        if (z) {
                                            i9 = upcase((char) i9);
                                        }
                                        addIndex(bArr, i8, i9);
                                        i3 = i + 5;
                                        break;
                                    default:
                                        i = i3;
                                        continue;
                                }
                            } else {
                                int emitREBytecode3 = emitREBytecode(compilerState, rECompiled, i + 3, rENode.kid);
                                i2 = emitREBytecode3 + 1;
                                bArr[emitREBytecode3] = REOP_ASSERTNOTTEST;
                                resolveForwardJump(bArr, i3, i2);
                            }
                        }
                        RENode rENode3 = rENode.kid2;
                        int emitREBytecode4 = emitREBytecode(compilerState, rECompiled, i3 + 2, rENode.kid);
                        int i10 = emitREBytecode4 + 1;
                        bArr[emitREBytecode4] = REOP_JUMP;
                        int i11 = emitREBytecode4 + 3;
                        resolveForwardJump(bArr, i3, i11);
                        int emitREBytecode5 = emitREBytecode(compilerState, rECompiled, i11, rENode3);
                        int i12 = emitREBytecode5 + 1;
                        bArr[emitREBytecode5] = REOP_JUMP;
                        i = emitREBytecode5 + 3;
                        resolveForwardJump(bArr, i10, i);
                        resolveForwardJump(bArr, i12, i);
                    } else {
                        int emitREBytecode6 = emitREBytecode(compilerState, rECompiled, addIndex(bArr, i3, rENode.parenIndex), rENode.kid);
                        bArr[emitREBytecode6] = REOP_RPAREN;
                        i = addIndex(bArr, emitREBytecode6 + 1, rENode.parenIndex);
                    }
                    i = i2;
                } else {
                    if (!rENode.sense) {
                        bArr[i] = 23;
                    }
                    i = addIndex(bArr, i3, rENode.index);
                    rECompiled.classList[rENode.index] = new RECharSet(rENode.bmsize, rENode.startIndex, rENode.kidlen, rENode.sense);
                }
            }
            rENode = rENode.next;
        }
        return i;
    }

    private static String escapeRegExp(Object obj) {
        String scriptRuntime = ScriptRuntime.toString(obj);
        StringBuilder sb = null;
        int i = 0;
        for (int indexOf = scriptRuntime.indexOf(47); indexOf > -1; indexOf = scriptRuntime.indexOf(47, indexOf + 1)) {
            if (indexOf == i || scriptRuntime.charAt(indexOf - 1) != '\\') {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append((CharSequence) scriptRuntime, i, indexOf);
                sb.append("\\/");
                i = indexOf + 1;
            }
        }
        if (sb == null) {
            return scriptRuntime;
        }
        sb.append((CharSequence) scriptRuntime, i, scriptRuntime.length());
        return sb.toString();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private static boolean executeREBytecode(org.mozilla.javascript.Context r19, org.mozilla.javascript.regexp.REGlobalData r20, java.lang.String r21, int r22) {
        /*
            Method dump skipped, instructions count: 1218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.regexp.NativeRegExp.executeREBytecode(org.mozilla.javascript.Context, org.mozilla.javascript.regexp.REGlobalData, java.lang.String, int):boolean");
    }

    private static boolean flatNIMatcher(REGlobalData rEGlobalData, int i, int i2, String str, int i3) {
        if (rEGlobalData.cp + i2 > i3) {
            return false;
        }
        char[] cArr = rEGlobalData.regexp.source;
        for (int i4 = 0; i4 < i2; i4++) {
            char c = cArr[i + i4];
            char charAt = str.charAt(rEGlobalData.cp + i4);
            if (c != charAt && upcase(c) != upcase(charAt)) {
                return false;
            }
        }
        rEGlobalData.cp += i2;
        return true;
    }

    private static boolean flatNMatcher(REGlobalData rEGlobalData, int i, int i2, String str, int i3) {
        if (rEGlobalData.cp + i2 > i3) {
            return false;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            if (rEGlobalData.regexp.source[i + i4] != str.charAt(rEGlobalData.cp + i4)) {
                return false;
            }
        }
        rEGlobalData.cp += i2;
        return true;
    }

    private static int getDecimalValue(char c, CompilerState compilerState, int i, String str) {
        int i2 = compilerState.cp;
        char[] cArr = compilerState.cpbegin;
        int i3 = c - 48;
        boolean z = false;
        while (true) {
            int i4 = compilerState.cp;
            if (i4 == compilerState.cpend) {
                break;
            }
            char c2 = cArr[i4];
            if (!isDigit(c2)) {
                break;
            }
            if (!z) {
                int i5 = (c2 - '0') + (i3 * 10);
                if (i5 < i) {
                    i3 = i5;
                } else {
                    i3 = i;
                    z = true;
                }
            }
            compilerState.cp++;
        }
        if (z) {
            reportError(str, String.valueOf(cArr, i2, compilerState.cp - i2));
        }
        return i3;
    }

    private static RegExpImpl getImpl(Context context) {
        return (RegExpImpl) ScriptRuntime.getRegExpProxy(context);
    }

    private static int getIndex(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    private static int getOffset(byte[] bArr, int i) {
        return getIndex(bArr, i);
    }

    public static void init(Context context, Scriptable scriptable, boolean z) {
        NativeRegExp withLanguageVersion = NativeRegExpInstantiator.withLanguageVersion(context.getLanguageVersion());
        withLanguageVersion.re = compileRE(context, "", null, false);
        withLanguageVersion.activatePrototypeMap(8);
        withLanguageVersion.setParentScope(scriptable);
        withLanguageVersion.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        NativeRegExpCtor nativeRegExpCtor = new NativeRegExpCtor();
        withLanguageVersion.defineProperty("constructor", nativeRegExpCtor, 2);
        ScriptRuntime.setFunctionProtoAndParent(nativeRegExpCtor, context, scriptable);
        nativeRegExpCtor.setImmunePrototypeProperty(withLanguageVersion);
        if (z) {
            withLanguageVersion.sealObject();
            nativeRegExpCtor.sealObject();
        }
        ScriptableObject.defineProperty(scriptable, "RegExp", nativeRegExpCtor, 2);
        ScriptRuntimeES6.addSymbolSpecies(context, scriptable, nativeRegExpCtor);
    }

    private static boolean isControlLetter(char c) {
        if ('a' > c || c > 'z') {
            return 'A' <= c && c <= 'Z';
        }
        return true;
    }

    public static boolean isDigit(char c) {
        return '0' <= c && c <= '9';
    }

    private static boolean isLineTerm(char c) {
        return ScriptRuntime.isJSLineTerminator(c);
    }

    private static boolean isREWhiteSpace(int i) {
        return ScriptRuntime.isJSWhitespaceOrLineTerminator(i);
    }

    private static boolean isWord(char c) {
        if ('a' > c || c > 'z') {
            return ('A' <= c && c <= 'Z') || isDigit(c) || c == '_';
        }
        return true;
    }

    private static boolean matchRegExp(Context context, REGlobalData rEGlobalData, RECompiled rECompiled, String str, int i, int i2, boolean z) {
        int i3 = rECompiled.parenCount;
        if (i3 != 0) {
            rEGlobalData.parens = new long[i3];
        } else {
            rEGlobalData.parens = null;
        }
        rEGlobalData.backTrackStackTop = null;
        rEGlobalData.stateStackTop = null;
        rEGlobalData.multiline = z || (rECompiled.flags & 4) != 0;
        rEGlobalData.regexp = rECompiled;
        int i4 = rECompiled.anchorCh;
        int i5 = i;
        while (i5 <= i2) {
            if (i4 >= 0) {
                while (i5 != i2) {
                    char charAt = str.charAt(i5);
                    if (charAt != i4 && ((rEGlobalData.regexp.flags & 2) == 0 || upcase(charAt) != upcase((char) i4))) {
                        if ((rEGlobalData.regexp.flags & 16) != 0) {
                            return false;
                        }
                        i5++;
                    }
                }
                return false;
            }
            rEGlobalData.cp = i5;
            rEGlobalData.skipped = i5 - i;
            for (int i6 = 0; i6 < rECompiled.parenCount; i6++) {
                rEGlobalData.parens[i6] = -1;
            }
            boolean executeREBytecode = executeREBytecode(context, rEGlobalData, str, i2);
            rEGlobalData.backTrackStackTop = null;
            rEGlobalData.stateStackTop = null;
            if (executeREBytecode) {
                return true;
            }
            if (i4 == ANCHOR_BOL && !rEGlobalData.multiline) {
                rEGlobalData.skipped = i2;
                return false;
            }
            if ((rEGlobalData.regexp.flags & 16) != 0) {
                return false;
            }
            i5 = rEGlobalData.skipped + i + 1;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0031, code lost:
    
        if (r1 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        r5.result = new org.mozilla.javascript.regexp.RENode((byte) 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r5.result = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean parseAlternative(CompilerState compilerState) {
        char c;
        char[] cArr = compilerState.cpbegin;
        RENode rENode = null;
        RENode rENode2 = null;
        while (true) {
            int i = compilerState.cp;
            if (i == compilerState.cpend || (c = cArr[i]) == '|' || (compilerState.parenNesting != 0 && c == ')')) {
                break;
            }
            if (!parseTerm(compilerState)) {
                return false;
            }
            RENode rENode3 = compilerState.result;
            if (rENode == null) {
                rENode = rENode3;
                rENode2 = rENode;
            } else {
                rENode2.next = rENode3;
            }
            while (true) {
                RENode rENode4 = rENode2.next;
                if (rENode4 != null) {
                    rENode2 = rENode4;
                }
            }
        }
    }

    private static boolean parseDisjunction(CompilerState compilerState) {
        int i;
        int i2;
        if (!parseAlternative(compilerState)) {
            return false;
        }
        char[] cArr = compilerState.cpbegin;
        int i3 = compilerState.cp;
        if (i3 != cArr.length && cArr[i3] == '|') {
            compilerState.cp = i3 + 1;
            RENode rENode = new RENode(REOP_ALT);
            rENode.kid = compilerState.result;
            if (!parseDisjunction(compilerState)) {
                return false;
            }
            RENode rENode2 = compilerState.result;
            rENode.kid2 = rENode2;
            compilerState.result = rENode;
            RENode rENode3 = rENode.kid;
            byte b = rENode3.op;
            if (b == 14 && rENode2.op == 14) {
                rENode.op = (compilerState.flags & 2) == 0 ? REOP_ALTPREREQ : REOP_ALTPREREQi;
                rENode.chr = rENode3.chr;
                rENode.index = rENode2.chr;
                compilerState.progLength += 13;
            } else if (b == 22 && (i2 = rENode3.index) < 256 && rENode2.op == 14 && (compilerState.flags & 2) == 0) {
                rENode.op = REOP_ALTPREREQ2;
                rENode.chr = rENode2.chr;
                rENode.index = i2;
                compilerState.progLength += 13;
            } else if (b == 14 && rENode2.op == 22 && (i = rENode2.index) < 256 && (compilerState.flags & 2) == 0) {
                rENode.op = REOP_ALTPREREQ2;
                rENode.chr = rENode3.chr;
                rENode.index = i;
                compilerState.progLength += 13;
            } else {
                compilerState.progLength += 9;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0165 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x03fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean parseTerm(CompilerState compilerState) {
        int i;
        int i2;
        boolean z;
        char c;
        int i3;
        char c2;
        int i4;
        char c3;
        int xDigitToInt;
        RENode rENode;
        char c4;
        char[] cArr = compilerState.cpbegin;
        int i5 = compilerState.cp;
        int i6 = i5 + 1;
        compilerState.cp = i6;
        char c5 = cArr[i5];
        int i7 = compilerState.parenCount;
        if (c5 == '$') {
            compilerState.result = new RENode(REOP_EOL);
            compilerState.progLength++;
            return true;
        }
        if (c5 != '.') {
            if (c5 == '?') {
                z = false;
            } else {
                if (c5 == '^') {
                    compilerState.result = new RENode(REOP_BOL);
                    compilerState.progLength++;
                    return true;
                }
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                z = false;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                i = 0;
                char c6 = '\\';
                if (c5 != '[') {
                    int i8 = 4;
                    if (c5 != '\\') {
                        switch (c5) {
                            case Token.NUMBER /* 40 */:
                                if (i5 + 2 < compilerState.cpend && cArr[i6] == '?' && ((c4 = cArr[i5 + 2]) == '=' || c4 == '!' || c4 == ':')) {
                                    compilerState.cp = i5 + 3;
                                    if (c4 == '=') {
                                        rENode = new RENode(REOP_ASSERT);
                                        compilerState.progLength += 4;
                                    } else if (c4 == '!') {
                                        rENode = new RENode(REOP_ASSERT_NOT);
                                        compilerState.progLength += 4;
                                    } else {
                                        rENode = null;
                                    }
                                } else {
                                    rENode = new RENode(REOP_LPAREN);
                                    compilerState.progLength += 6;
                                    int i9 = compilerState.parenCount;
                                    compilerState.parenCount = i9 + 1;
                                    rENode.parenIndex = i9;
                                }
                                compilerState.parenNesting++;
                                if (!parseDisjunction(compilerState)) {
                                    return false;
                                }
                                int i10 = compilerState.cp;
                                if (i10 != compilerState.cpend && cArr[i10] == ')') {
                                    compilerState.cp = i10 + 1;
                                    compilerState.parenNesting--;
                                    if (rENode != null) {
                                        rENode.kid = compilerState.result;
                                        compilerState.result = rENode;
                                        break;
                                    }
                                } else {
                                    reportError("msg.unterm.paren", "");
                                    return false;
                                }
                                break;
                            case Token.STRING /* 41 */:
                                reportError("msg.re.unmatched.right.paren", "");
                                return false;
                            case Token.NULL /* 42 */:
                            case Token.THIS /* 43 */:
                                break;
                            default:
                                RENode rENode2 = new RENode(REOP_FLAT);
                                compilerState.result = rENode2;
                                rENode2.chr = c5;
                                rENode2.length = 1;
                                rENode2.flatIndex = compilerState.cp - 1;
                                compilerState.progLength += 3;
                                break;
                        }
                    } else {
                        int i11 = compilerState.cpend;
                        if (i6 >= i11) {
                            reportError("msg.trail.backslash", "");
                            return false;
                        }
                        int i12 = i5 + 2;
                        compilerState.cp = i12;
                        char c7 = cArr[i6];
                        if (c7 == 'B') {
                            compilerState.result = new RENode(REOP_WNONBDRY);
                            compilerState.progLength++;
                            return true;
                        }
                        if (c7 == 'D') {
                            compilerState.result = new RENode(REOP_NONDIGIT);
                            compilerState.progLength++;
                        } else if (c7 == 'S') {
                            compilerState.result = new RENode(REOP_NONSPACE);
                            compilerState.progLength++;
                        } else if (c7 == 'W') {
                            compilerState.result = new RENode(REOP_NONALNUM);
                            compilerState.progLength++;
                        } else if (c7 == 'f') {
                            doFlat(compilerState, '\f');
                        } else if (c7 != 'n') {
                            switch (c7) {
                                case Token.REGEXP /* 48 */:
                                    reportWarning(compilerState.cx, "msg.bad.backref", "");
                                    int i13 = 0;
                                    while (i13 < 32) {
                                        int i14 = compilerState.cp;
                                        if (i14 < compilerState.cpend && (c = cArr[i14]) >= '0' && c <= '7') {
                                            compilerState.cp = i14 + 1;
                                            i13 = (i13 * 8) + (c - '0');
                                        }
                                        doFlat(compilerState, (char) i13);
                                    }
                                    doFlat(compilerState, (char) i13);
                                    break;
                                case Token.BINDNAME /* 49 */:
                                case Token.THROW /* 50 */:
                                case Token.RETHROW /* 51 */:
                                case Token.IN /* 52 */:
                                case Token.INSTANCEOF /* 53 */:
                                case Token.LOCAL_LOAD /* 54 */:
                                case Token.GETVAR /* 55 */:
                                case Token.SETVAR /* 56 */:
                                case Token.CATCH_SCOPE /* 57 */:
                                    int i15 = i5 + 1;
                                    int decimalValue = getDecimalValue(c7, compilerState, 65535, "msg.overlarge.backref");
                                    if (decimalValue > compilerState.backReferenceLimit) {
                                        reportWarning(compilerState.cx, "msg.bad.backref", "");
                                    }
                                    if (decimalValue <= compilerState.backReferenceLimit) {
                                        RENode rENode3 = new RENode(REOP_BACKREF);
                                        compilerState.result = rENode3;
                                        rENode3.parenIndex = decimalValue - 1;
                                        compilerState.progLength += 3;
                                        if (compilerState.maxBackReference < decimalValue) {
                                            compilerState.maxBackReference = decimalValue;
                                            break;
                                        }
                                    } else {
                                        compilerState.cp = i15;
                                        if (c7 >= '8') {
                                            doFlat(compilerState, '\\');
                                            break;
                                        } else {
                                            compilerState.cp = i5 + 2;
                                            int i16 = c7 - '0';
                                            while (i16 < 32 && (i3 = compilerState.cp) < compilerState.cpend && (c2 = cArr[i3]) >= '0' && c2 <= '7') {
                                                compilerState.cp = i3 + 1;
                                                i16 = (i16 * 8) + (c2 - '0');
                                            }
                                            doFlat(compilerState, (char) i16);
                                        }
                                    }
                                    break;
                                default:
                                    switch (c7) {
                                        case Token.ASSIGN_RSH /* 98 */:
                                            compilerState.result = new RENode(REOP_WBDRY);
                                            compilerState.progLength++;
                                            return true;
                                        case Token.ASSIGN_URSH /* 99 */:
                                            if (i12 >= i11 || !isControlLetter(cArr[i12])) {
                                                compilerState.cp--;
                                            } else {
                                                int i17 = compilerState.cp;
                                                compilerState.cp = i17 + 1;
                                                c6 = (char) (cArr[i17] & 31);
                                            }
                                            doFlat(compilerState, c6);
                                            break;
                                        case 'd':
                                            compilerState.result = new RENode(REOP_DIGIT);
                                            compilerState.progLength++;
                                            break;
                                        default:
                                            switch (c7) {
                                                case Token.EXPORT /* 114 */:
                                                    doFlat(compilerState, '\r');
                                                    break;
                                                case Token.IMPORT /* 115 */:
                                                    compilerState.result = new RENode(REOP_SPACE);
                                                    compilerState.progLength++;
                                                    break;
                                                case Token.IF /* 116 */:
                                                    doFlat(compilerState, '\t');
                                                    break;
                                                case Token.ELSE /* 117 */:
                                                    i4 = 0;
                                                    c3 = 0;
                                                    while (true) {
                                                        if (i4 < i8) {
                                                            int i18 = compilerState.cp;
                                                            if (i18 < compilerState.cpend) {
                                                                compilerState.cp = i18 + 1;
                                                                xDigitToInt = Kit.xDigitToInt(cArr[i18], c3);
                                                                if (xDigitToInt < 0) {
                                                                    int i19 = compilerState.cp - (i4 + 2);
                                                                    compilerState.cp = i19 + 1;
                                                                    c3 = cArr[i19];
                                                                } else {
                                                                    i4++;
                                                                    c3 = xDigitToInt;
                                                                }
                                                            }
                                                        }
                                                    }
                                                    doFlat(compilerState, c3);
                                                    break;
                                                case Token.SWITCH /* 118 */:
                                                    doFlat(compilerState, (char) 11);
                                                    break;
                                                case Token.CASE /* 119 */:
                                                    compilerState.result = new RENode(REOP_ALNUM);
                                                    compilerState.progLength++;
                                                    break;
                                                case 'x':
                                                    i8 = 2;
                                                    i4 = 0;
                                                    c3 = 0;
                                                    while (true) {
                                                        if (i4 < i8) {
                                                        }
                                                        i4++;
                                                        c3 = xDigitToInt;
                                                    }
                                                    doFlat(compilerState, c3);
                                                    break;
                                                default:
                                                    RENode rENode4 = new RENode(REOP_FLAT);
                                                    compilerState.result = rENode4;
                                                    rENode4.chr = c7;
                                                    rENode4.length = 1;
                                                    rENode4.flatIndex = compilerState.cp - 1;
                                                    compilerState.progLength += 3;
                                                    break;
                                            }
                                    }
                            }
                        } else {
                            doFlat(compilerState, '\n');
                        }
                    }
                } else {
                    RENode rENode5 = new RENode(REOP_CLASS);
                    compilerState.result = rENode5;
                    int i20 = compilerState.cp;
                    rENode5.startIndex = i20;
                    while (true) {
                        int i21 = compilerState.cp;
                        if (i21 == compilerState.cpend) {
                            reportError("msg.unterm.class", "");
                            return false;
                        }
                        char c8 = cArr[i21];
                        if (c8 == '\\') {
                            compilerState.cp = i21 + 1;
                        } else if (c8 == ']') {
                            RENode rENode6 = compilerState.result;
                            rENode6.kidlen = i21 - i20;
                            int i22 = compilerState.classCount;
                            compilerState.classCount = i22 + 1;
                            rENode6.index = i22;
                            compilerState.cp = i21 + 1;
                            if (!calculateBitmapSize(compilerState, rENode6, cArr, i20, i21)) {
                                return false;
                            }
                            compilerState.progLength += 3;
                        }
                        compilerState.cp++;
                    }
                }
            }
            reportError("msg.bad.quant", String.valueOf(cArr[i5]));
            return z;
        }
        i = 0;
        compilerState.result = new RENode(REOP_DOT);
        compilerState.progLength++;
        RENode rENode7 = compilerState.result;
        int i23 = compilerState.cp;
        if (i23 == compilerState.cpend) {
            return true;
        }
        char c9 = cArr[i23];
        int i24 = -1;
        if (c9 == '*') {
            RENode rENode8 = new RENode(REOP_QUANT);
            compilerState.result = rENode8;
            rENode8.min = 0;
            rENode8.max = -1;
            compilerState.progLength += 8;
        } else if (c9 == '+') {
            RENode rENode9 = new RENode(REOP_QUANT);
            compilerState.result = rENode9;
            rENode9.min = 1;
            rENode9.max = -1;
            compilerState.progLength += 8;
        } else {
            if (c9 != '?') {
                if (c9 != '{') {
                    i2 = i;
                } else {
                    int i25 = i23 + 1;
                    compilerState.cp = i25;
                    if (i25 < cArr.length) {
                        char c10 = cArr[i25];
                        if (isDigit(c10)) {
                            compilerState.cp++;
                            int decimalValue2 = getDecimalValue(c10, compilerState, 65535, "msg.overlarge.min");
                            int i26 = compilerState.cp;
                            if (i26 < cArr.length) {
                                char c11 = cArr[i26];
                                if (c11 == ',') {
                                    int i27 = i26 + 1;
                                    compilerState.cp = i27;
                                    if (i27 < cArr.length) {
                                        c11 = cArr[i27];
                                        if (isDigit(c11)) {
                                            int i28 = compilerState.cp + 1;
                                            compilerState.cp = i28;
                                            if (i28 < cArr.length) {
                                                i24 = getDecimalValue(c11, compilerState, 65535, "msg.overlarge.max");
                                                c11 = cArr[compilerState.cp];
                                                if (decimalValue2 > i24) {
                                                    throw ScriptRuntime.constructError("SyntaxError", ScriptRuntime.getMessageById("msg.max.lt.min", Integer.valueOf(i24), Integer.valueOf(decimalValue2)));
                                                }
                                            }
                                        }
                                        if (c11 == '}') {
                                            RENode rENode10 = new RENode(REOP_QUANT);
                                            compilerState.result = rENode10;
                                            rENode10.min = decimalValue2;
                                            rENode10.max = i24;
                                            compilerState.progLength += 12;
                                            i2 = true;
                                            if (i2 == false) {
                                                compilerState.cp = i23;
                                            }
                                        }
                                    }
                                }
                                i24 = decimalValue2;
                                if (c11 == '}') {
                                }
                            }
                        }
                    }
                    i2 = i;
                    if (i2 == false) {
                    }
                }
                if (i2 == true) {
                    return true;
                }
                int i29 = compilerState.cp;
                int i30 = i29 + 1;
                compilerState.cp = i30;
                RENode rENode11 = compilerState.result;
                rENode11.kid = rENode7;
                rENode11.parenIndex = i7;
                rENode11.parenCount = compilerState.parenCount - i7;
                if (i30 >= compilerState.cpend || cArr[i30] != '?') {
                    rENode11.greedy = true;
                } else {
                    compilerState.cp = i29 + 2;
                    rENode11.greedy = false;
                }
                return true;
            }
            RENode rENode12 = new RENode(REOP_QUANT);
            compilerState.result = rENode12;
            rENode12.min = i;
            rENode12.max = 1;
            compilerState.progLength += 8;
        }
        i2 = true;
        if (i2 == true) {
        }
    }

    private static REProgState popProgState(REGlobalData rEGlobalData) {
        REProgState rEProgState = rEGlobalData.stateStackTop;
        rEGlobalData.stateStackTop = rEProgState.previous;
        return rEProgState;
    }

    private static void processCharSet(REGlobalData rEGlobalData, RECharSet rECharSet) {
        synchronized (rECharSet) {
            try {
                if (!rECharSet.converted) {
                    processCharSetImpl(rEGlobalData, rECharSet);
                    rECharSet.converted = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x005a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x005d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009c A[LOOP:4: B:85:0x0085->B:89:0x009c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0097 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void processCharSetImpl(REGlobalData rEGlobalData, RECharSet rECharSet) {
        int i;
        int i2;
        int aSCIIHexDigit;
        int i3 = rECharSet.startIndex;
        int i4 = rECharSet.strlength + i3;
        char c = '\b';
        rECharSet.bits = new byte[(rECharSet.length + 7) / 8];
        if (i3 == i4) {
            return;
        }
        if (rEGlobalData.regexp.source[i3] == '^') {
            i3++;
        }
        boolean z = false;
        char c2 = 0;
        while (i3 != i4) {
            char[] cArr = rEGlobalData.regexp.source;
            char c3 = cArr[i3];
            int i5 = 92;
            if (c3 != '\\') {
                i3++;
            } else {
                int i6 = i3 + 2;
                c3 = cArr[i3 + 1];
                if (c3 == 'D') {
                    if (z) {
                        addCharacterToCharSet(rECharSet, '-');
                        z = false;
                    }
                    addCharacterRangeToCharSet(rECharSet, (char) 0, '/');
                    addCharacterRangeToCharSet(rECharSet, ':', (char) (rECharSet.length - 1));
                } else if (c3 == 'S') {
                    if (z) {
                        addCharacterToCharSet(rECharSet, '-');
                        z = false;
                    }
                    for (int i7 = rECharSet.length - 1; i7 >= 0; i7--) {
                        if (!isREWhiteSpace(i7)) {
                            addCharacterToCharSet(rECharSet, (char) i7);
                        }
                    }
                } else if (c3 != 'W') {
                    if (c3 == 'f') {
                        c3 = '\f';
                    } else if (c3 != 'n') {
                        switch (c3) {
                            case Token.REGEXP /* 48 */:
                            case Token.BINDNAME /* 49 */:
                            case Token.THROW /* 50 */:
                            case Token.RETHROW /* 51 */:
                            case Token.IN /* 52 */:
                            case Token.INSTANCEOF /* 53 */:
                            case Token.LOCAL_LOAD /* 54 */:
                            case Token.GETVAR /* 55 */:
                                int i8 = c3 - '0';
                                char c4 = cArr[i6];
                                if ('0' <= c4 && c4 <= '7') {
                                    i6 = i3 + 3;
                                    i8 = (i8 * 8) + (c4 - '0');
                                    char c5 = cArr[i6];
                                    if ('0' <= c5 && c5 <= '7') {
                                        i6 = i3 + 4;
                                        int i9 = (i8 * 8) + (c5 - '0');
                                        if (i9 <= 255) {
                                            i8 = i9;
                                        } else {
                                            i6 = i3 + 3;
                                        }
                                    }
                                }
                                c3 = (char) i8;
                                break;
                            default:
                                switch (c3) {
                                    case Token.ASSIGN_RSH /* 98 */:
                                        c3 = c;
                                        break;
                                    case Token.ASSIGN_URSH /* 99 */:
                                        if (i6 >= i4 || !isControlLetter(cArr[i6])) {
                                            i3++;
                                            c3 = '\\';
                                            break;
                                        } else {
                                            i3 += 3;
                                            c3 = (char) (rEGlobalData.regexp.source[i6] & 31);
                                            break;
                                        }
                                        break;
                                    case 'd':
                                        if (z) {
                                            addCharacterToCharSet(rECharSet, '-');
                                            z = false;
                                        }
                                        addCharacterRangeToCharSet(rECharSet, '0', '9');
                                        i3 = i6;
                                        break;
                                    default:
                                        switch (c3) {
                                            case Token.EXPORT /* 114 */:
                                                c3 = '\r';
                                                break;
                                            case Token.IMPORT /* 115 */:
                                                if (z) {
                                                    addCharacterToCharSet(rECharSet, '-');
                                                    z = false;
                                                }
                                                for (int i10 = rECharSet.length - 1; i10 >= 0; i10--) {
                                                    if (isREWhiteSpace(i10)) {
                                                        addCharacterToCharSet(rECharSet, (char) i10);
                                                    }
                                                }
                                                i3 = i6;
                                                break;
                                            case Token.IF /* 116 */:
                                                c3 = '\t';
                                                break;
                                            case Token.ELSE /* 117 */:
                                                i = 4;
                                                i2 = 0;
                                                int i11 = 0;
                                                while (i2 < i && i6 < i4) {
                                                    int i12 = i6 + 1;
                                                    aSCIIHexDigit = toASCIIHexDigit(rEGlobalData.regexp.source[i6]);
                                                    if (aSCIIHexDigit >= 0) {
                                                        i6 = i12 - (i2 + 1);
                                                        c3 = (char) i5;
                                                        break;
                                                    } else {
                                                        i11 = (i11 << 4) | aSCIIHexDigit;
                                                        i2++;
                                                        i6 = i12;
                                                    }
                                                }
                                                i5 = i11;
                                                c3 = (char) i5;
                                            case Token.SWITCH /* 118 */:
                                                c3 = 11;
                                                break;
                                            case Token.CASE /* 119 */:
                                                if (z) {
                                                    addCharacterToCharSet(rECharSet, '-');
                                                    z = false;
                                                }
                                                for (int i13 = rECharSet.length - 1; i13 >= 0; i13--) {
                                                    char c6 = (char) i13;
                                                    if (isWord(c6)) {
                                                        addCharacterToCharSet(rECharSet, c6);
                                                    }
                                                }
                                                i3 = i6;
                                                break;
                                            case 'x':
                                                i = 2;
                                                i2 = 0;
                                                int i112 = 0;
                                                while (i2 < i) {
                                                    int i122 = i6 + 1;
                                                    aSCIIHexDigit = toASCIIHexDigit(rEGlobalData.regexp.source[i6]);
                                                    if (aSCIIHexDigit >= 0) {
                                                    }
                                                }
                                                i5 = i112;
                                                c3 = (char) i5;
                                                break;
                                        }
                                        break;
                                }
                        }
                    } else {
                        c3 = '\n';
                    }
                    i3 = i6;
                } else {
                    if (z) {
                        addCharacterToCharSet(rECharSet, '-');
                        z = false;
                    }
                    for (int i14 = rECharSet.length - 1; i14 >= 0; i14--) {
                        char c7 = (char) i14;
                        if (!isWord(c7)) {
                            addCharacterToCharSet(rECharSet, c7);
                        }
                    }
                }
                i3 = i6;
                c = '\b';
            }
            RECompiled rECompiled = rEGlobalData.regexp;
            if (z) {
                if ((rECompiled.flags & 2) != 0) {
                    char c8 = c2;
                    while (c8 <= c3) {
                        addCharacterToCharSet(rECharSet, c8);
                        char upcase = upcase(c8);
                        char downcase = downcase(c8);
                        if (c8 != upcase) {
                            addCharacterToCharSet(rECharSet, upcase);
                        }
                        if (c8 != downcase) {
                            addCharacterToCharSet(rECharSet, downcase);
                        }
                        c8 = (char) (c8 + 1);
                        if (c8 == 0) {
                        }
                    }
                } else {
                    addCharacterRangeToCharSet(rECharSet, c2, c3);
                }
                z = false;
            } else {
                if ((rECompiled.flags & 2) != 0) {
                    addCharacterToCharSet(rECharSet, upcase(c3));
                    addCharacterToCharSet(rECharSet, downcase(c3));
                } else {
                    addCharacterToCharSet(rECharSet, c3);
                }
                if (i3 < i4 - 1 && rEGlobalData.regexp.source[i3] == '-') {
                    i3++;
                    c2 = c3;
                    z = true;
                }
            }
            c = '\b';
        }
    }

    private static void pushBackTrackState(REGlobalData rEGlobalData, byte b, int i) {
        REProgState rEProgState = rEGlobalData.stateStackTop;
        rEGlobalData.backTrackStackTop = new REBackTrackData(rEGlobalData, b, i, rEGlobalData.cp, rEProgState.continuationOp, rEProgState.continuationPc);
    }

    private static void pushProgState(REGlobalData rEGlobalData, int i, int i2, int i3, REBackTrackData rEBackTrackData, int i4, int i5) {
        rEGlobalData.stateStackTop = new REProgState(rEGlobalData.stateStackTop, i, i2, i3, rEBackTrackData, i4, i5);
    }

    private static NativeRegExp realThis(Scriptable scriptable, IdFunctionObject idFunctionObject) {
        return (NativeRegExp) IdScriptableObject.ensureType(scriptable, NativeRegExp.class, idFunctionObject);
    }

    private static boolean reopIsSimple(int i) {
        return i >= 1 && i <= 23;
    }

    private static void reportError(String str, String str2) {
        throw ScriptRuntime.constructError("SyntaxError", ScriptRuntime.getMessageById(str, str2));
    }

    private static void reportWarning(Context context, String str, String str2) {
        if (context.hasFeature(11)) {
            Context.reportWarning(ScriptRuntime.getMessageById(str, str2));
        }
    }

    private static void resolveForwardJump(byte[] bArr, int i, int i2) {
        if (i > i2) {
            throw Kit.codeBug();
        }
        addIndex(bArr, i, i2 - i);
    }

    private void setLastIndex(Object obj) {
        if ((this.lastIndexAttr & 1) != 0) {
            throw ScriptRuntime.typeErrorById("msg.modify.readonly", "lastIndex");
        }
        this.lastIndex = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c8, code lost:
    
        if (isLineTerm(r4.charAt(r0 - 1)) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0180, code lost:
    
        if (isWord(r4.charAt(r6)) != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a4, code lost:
    
        if (isWord(r4.charAt(r6)) != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b5, code lost:
    
        if (isLineTerm(r4.charAt(r0)) == false) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int simpleMatch(REGlobalData rEGlobalData, String str, int i, byte[] bArr, int i2, int i3, boolean z) {
        boolean z2;
        int i4;
        char charAt;
        int i5 = rEGlobalData.cp;
        boolean z3 = true;
        switch (i) {
            case 1:
                if (z3) {
                    rEGlobalData.cp = i5;
                    return -1;
                }
                if (!z) {
                    rEGlobalData.cp = i5;
                }
                return i2;
            case 2:
                if (i5 != 0) {
                    if (rEGlobalData.multiline) {
                        break;
                    }
                    z3 = false;
                }
                if (z3) {
                }
                break;
            case 3:
                if (i5 != i3) {
                    if (rEGlobalData.multiline) {
                        break;
                    }
                    z3 = false;
                }
                if (z3) {
                }
                break;
            case 4:
                z2 = i5 == 0 || !isWord(str.charAt(i5 + (-1)));
                int i6 = rEGlobalData.cp;
                if (i6 < i3) {
                    break;
                }
                z3 ^= z2;
                if (z3) {
                }
                break;
            case 5:
                z2 = i5 == 0 || !isWord(str.charAt(i5 + (-1)));
                int i7 = rEGlobalData.cp;
                if (i7 < i3) {
                    break;
                }
                z3 = false;
                z3 ^= z2;
                if (z3) {
                }
                break;
            case 6:
                if (i5 != i3 && ((rEGlobalData.regexp.flags & 8) != 0 || !isLineTerm(str.charAt(i5)))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 7:
                if (i5 != i3 && isDigit(str.charAt(i5))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 8:
                if (i5 != i3 && !isDigit(str.charAt(i5))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 9:
                if (i5 != i3 && isWord(str.charAt(i5))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 10:
                if (i5 != i3 && !isWord(str.charAt(i5))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 11:
                if (i5 != i3 && isREWhiteSpace(str.charAt(i5))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 12:
                if (i5 != i3 && !isREWhiteSpace(str.charAt(i5))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 13:
                int index = getIndex(bArr, i2);
                i2 += 2;
                z3 = backrefMatcher(rEGlobalData, index, str, i3);
                if (z3) {
                }
                break;
            case 14:
                int index2 = getIndex(bArr, i2);
                int index3 = getIndex(bArr, i2 + 2);
                i2 += 4;
                z3 = flatNMatcher(rEGlobalData, index2, index3, str, i3);
                if (z3) {
                }
                break;
            case 15:
                i4 = i2 + 1;
                char c = (char) (bArr[i2] & 255);
                if (i5 != i3 && str.charAt(i5) == c) {
                    rEGlobalData.cp++;
                    i2 = i4;
                    if (z3) {
                    }
                }
                i2 = i4;
                z3 = false;
                if (z3) {
                }
                break;
            case 16:
                int index4 = getIndex(bArr, i2);
                int index5 = getIndex(bArr, i2 + 2);
                i2 += 4;
                z3 = flatNIMatcher(rEGlobalData, index4, index5, str, i3);
                if (z3) {
                }
                break;
            case 17:
                i4 = i2 + 1;
                char c2 = (char) (bArr[i2] & 255);
                if (i5 != i3) {
                    char charAt2 = str.charAt(i5);
                    if (c2 == charAt2 || upcase(c2) == upcase(charAt2)) {
                        rEGlobalData.cp++;
                    } else {
                        z3 = false;
                    }
                    i2 = i4;
                    if (z3) {
                    }
                }
                i2 = i4;
                z3 = false;
                if (z3) {
                }
                break;
            case 18:
                char index6 = (char) getIndex(bArr, i2);
                i2 += 2;
                int i8 = rEGlobalData.cp;
                if (i8 != i3 && str.charAt(i8) == index6) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 19:
                char index7 = (char) getIndex(bArr, i2);
                i2 += 2;
                int i9 = rEGlobalData.cp;
                if (i9 != i3 && (index7 == (charAt = str.charAt(i9)) || upcase(index7) == upcase(charAt))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
            case 20:
            case 21:
            default:
                throw Kit.codeBug();
            case 22:
            case 23:
                int index8 = getIndex(bArr, i2);
                i2 += 2;
                int i10 = rEGlobalData.cp;
                if (i10 != i3 && classMatcher(rEGlobalData, rEGlobalData.regexp.classList[index8], str.charAt(i10))) {
                    rEGlobalData.cp++;
                    if (z3) {
                    }
                }
                z3 = false;
                if (z3) {
                }
                break;
        }
    }

    private static int toASCIIHexDigit(int i) {
        if (i < 48) {
            return -1;
        }
        if (i <= 57) {
            return i - 48;
        }
        int i2 = i | 32;
        if (97 > i2 || i2 > 102) {
            return -1;
        }
        return i2 - 87;
    }

    private static char upcase(char c) {
        if (c >= 128) {
            char upperCase = Character.toUpperCase(c);
            if (upperCase >= 128) {
                return upperCase;
            }
        } else if ('a' <= c && c <= 'z') {
            return (char) (c - ' ');
        }
        return c;
    }

    public Scriptable compile(Context context, Scriptable scriptable, Object[] objArr) {
        String str;
        Object obj;
        if (objArr.length > 0) {
            Object obj2 = objArr[0];
            if (obj2 instanceof NativeRegExp) {
                if (objArr.length > 1 && objArr[1] != Undefined.instance) {
                    throw ScriptRuntime.typeErrorById("msg.bad.regexp.compile", new Object[0]);
                }
                NativeRegExp nativeRegExp = (NativeRegExp) obj2;
                this.re = nativeRegExp.re;
                setLastIndex(nativeRegExp.lastIndex);
                return this;
            }
        }
        if (objArr.length != 0) {
            Object obj3 = objArr[0];
            if (!(obj3 instanceof Undefined)) {
                str = escapeRegExp(obj3);
                this.re = compileRE(context, str, (objArr.length > 1 || (obj = objArr[1]) == Undefined.instance) ? null : ScriptRuntime.toString(obj), false);
                setLastIndex(ScriptRuntime.zeroObj);
                return this;
            }
        }
        str = "";
        this.re = compileRE(context, str, (objArr.length > 1 || (obj = objArr[1]) == Undefined.instance) ? null : ScriptRuntime.toString(obj), false);
        setLastIndex(ScriptRuntime.zeroObj);
        return this;
    }

    @Override // org.mozilla.javascript.IdScriptableObject, org.mozilla.javascript.IdFunctionCall
    public Object execIdCall(IdFunctionObject idFunctionObject, Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (!idFunctionObject.hasTag(REGEXP_TAG)) {
            return super.execIdCall(idFunctionObject, context, scriptable, scriptable2, objArr);
        }
        int methodId = idFunctionObject.methodId();
        switch (methodId) {
            case 1:
                return realThis(scriptable2, idFunctionObject).compile(context, scriptable, objArr);
            case 2:
                if (scriptable2 == scriptable || !(scriptable2 instanceof NativeObject)) {
                    return realThis(scriptable2, idFunctionObject).toString();
                }
                Object obj = scriptable2.get("source", scriptable2);
                Object obj2 = Scriptable.NOT_FOUND;
                String escapeRegExp = obj.equals(obj2) ? "undefined" : escapeRegExp(obj);
                Object obj3 = scriptable2.get("flags", scriptable2);
                return H6OWkXZ5h.rj2oTU("/", escapeRegExp, "/", obj3.equals(obj2) ? "undefined" : obj3.toString());
            case 3:
                return realThis(scriptable2, idFunctionObject).toString();
            case 4:
                return realThis(scriptable2, idFunctionObject).execSub(context, scriptable, objArr, 1);
            case 5:
                Object execSub = realThis(scriptable2, idFunctionObject).execSub(context, scriptable, objArr, 0);
                Boolean bool = Boolean.TRUE;
                return bool.equals(execSub) ? bool : Boolean.FALSE;
            case 6:
                return realThis(scriptable2, idFunctionObject).execSub(context, scriptable, objArr, 2);
            case 7:
                return realThis(scriptable2, idFunctionObject).execSub(context, scriptable, objArr, 1);
            case 8:
                Scriptable scriptable3 = (Scriptable) realThis(scriptable2, idFunctionObject).execSub(context, scriptable, objArr, 1);
                if (scriptable3 == null) {
                    return -1;
                }
                return scriptable3.get("index", scriptable3);
            default:
                hLre3N.wZgCypW(String.valueOf(methodId));
                return null;
        }
    }

    public Object execSub(Context context, Scriptable scriptable, Object[] objArr, int i) {
        String scriptRuntime;
        RegExpImpl impl = getImpl(context);
        if (objArr.length == 0) {
            scriptRuntime = impl.input;
            if (scriptRuntime == null) {
                scriptRuntime = ScriptRuntime.toString(Undefined.instance);
            }
        } else {
            scriptRuntime = ScriptRuntime.toString(objArr[0]);
        }
        String str = scriptRuntime;
        int i2 = this.re.flags;
        boolean z = ((i2 & 1) == 0 && (i2 & 16) == 0) ? false : true;
        double d = 0.0d;
        if (z) {
            double integer = ScriptRuntime.toInteger(this.lastIndex);
            if (integer < 0.0d || str.length() < integer) {
                setLastIndex(ScriptRuntime.zeroObj);
                return null;
            }
            d = integer;
        }
        Object executeRegExp = executeRegExp(context, scriptable, impl, str, new int[]{(int) d}, i);
        if (z) {
            if (executeRegExp != null && executeRegExp != Undefined.instance) {
                setLastIndex(Double.valueOf(r5[0]));
                return executeRegExp;
            }
            setLastIndex(ScriptRuntime.zeroObj);
        }
        return executeRegExp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Boolean] */
    public Object executeRegExp(Context context, Scriptable scriptable, RegExpImpl regExpImpl, String str, int[] iArr, int i) {
        Context context2;
        Scriptable newArray;
        Scriptable scriptable2;
        NativeRegExp nativeRegExp = this;
        REGlobalData rEGlobalData = new REGlobalData();
        int i2 = iArr[0];
        int length = str.length();
        int i3 = i2 > length ? length : i2;
        SubString subString = null;
        if (!matchRegExp(context, rEGlobalData, nativeRegExp.re, str, i3, length, regExpImpl.multiline)) {
            if (i != 2) {
                return null;
            }
            return Undefined.instance;
        }
        int i4 = rEGlobalData.cp;
        iArr[0] = i4;
        int i5 = i4 - (rEGlobalData.skipped + i3);
        int i6 = i4 - i5;
        if (i == 0) {
            scriptable2 = null;
            newArray = Boolean.TRUE;
            context2 = context;
        } else {
            context2 = context;
            newArray = context2.newArray(scriptable, 0);
            newArray.put(0, newArray, str.substring(i6, i6 + i5));
            scriptable2 = newArray;
        }
        int i7 = nativeRegExp.re.parenCount;
        if (i7 == 0) {
            regExpImpl.parens = null;
            regExpImpl.lastParen = new SubString();
        } else {
            regExpImpl.parens = new SubString[i7];
            int i8 = 0;
            while (i8 < nativeRegExp.re.parenCount) {
                int parensIndex = rEGlobalData.parensIndex(i8);
                if (parensIndex != -1) {
                    subString = new SubString(str, parensIndex, rEGlobalData.parensLength(i8));
                    regExpImpl.parens[i8] = subString;
                    if (i != 0) {
                        scriptable2.put(i8 + 1, scriptable2, subString.toString());
                    }
                } else if (i != 0) {
                    scriptable2.put(i8 + 1, scriptable2, Undefined.instance);
                }
                i8++;
                nativeRegExp = this;
            }
            regExpImpl.lastParen = subString;
        }
        if (i != 0) {
            scriptable2.put("index", scriptable2, Integer.valueOf(rEGlobalData.skipped + i3));
            scriptable2.put("input", scriptable2, str);
        }
        if (regExpImpl.lastMatch == null) {
            regExpImpl.lastMatch = new SubString();
            regExpImpl.leftContext = new SubString();
            regExpImpl.rightContext = new SubString();
        }
        SubString subString2 = regExpImpl.lastMatch;
        subString2.str = str;
        subString2.index = i6;
        subString2.length = i5;
        regExpImpl.leftContext.str = str;
        int languageVersion = context2.getLanguageVersion();
        SubString subString3 = regExpImpl.leftContext;
        if (languageVersion == 120) {
            subString3.index = i3;
            subString3.length = rEGlobalData.skipped;
        } else {
            subString3.index = 0;
            subString3.length = i3 + rEGlobalData.skipped;
        }
        SubString subString4 = regExpImpl.rightContext;
        subString4.str = str;
        subString4.index = i4;
        subString4.length = length - i4;
        return newArray;
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findInstanceIdInfo(String str) {
        int i;
        str.getClass();
        i = 6;
        int i2 = 7;
        switch (str) {
            case "dotAll":
                i = 7;
                break;
            case "global":
                i = 4;
                break;
            case "multiline":
                break;
            case "source":
                i = 2;
                break;
            case "sticky":
                i = 8;
                break;
            case "flags":
                i = 3;
                break;
            case "ignoreCase":
                i = 5;
                break;
            case "lastIndex":
                i = 1;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return super.findInstanceIdInfo(str);
        }
        switch (i) {
            case 1:
                i2 = this.lastIndexAttr;
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                xd5R7wH.ADIKda();
                return 0;
        }
        return IdScriptableObject.instanceIdInfo(i2, i);
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(String str) {
        str.getClass();
        switch (str) {
            case "toSource":
                return 3;
            case "toString":
                return 2;
            case "prefix":
                return 6;
            case "exec":
                return 4;
            case "test":
                return 5;
            case "compile":
                return 1;
            default:
                return 0;
        }
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return "RegExp";
    }

    public int getFlags() {
        return this.re.flags;
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public String getInstanceIdName(int i) {
        switch (i) {
            case 1:
                return "lastIndex";
            case 2:
                return "source";
            case 3:
                return "flags";
            case 4:
                return "global";
            case 5:
                return "ignoreCase";
            case 6:
                return "multiline";
            case 7:
                return "dotAll";
            case 8:
                return "sticky";
            default:
                return super.getInstanceIdName(i);
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public Object getInstanceIdValue(int i) {
        switch (i) {
            case 1:
                return this.lastIndex;
            case 2:
                return new String(this.re.source);
            case 3:
                StringBuilder sb = new StringBuilder();
                appendFlags(sb);
                return sb.toString();
            case 4:
                return ScriptRuntime.wrapBoolean((this.re.flags & 1) != 0);
            case 5:
                return ScriptRuntime.wrapBoolean((this.re.flags & 2) != 0);
            case 6:
                return ScriptRuntime.wrapBoolean((this.re.flags & 4) != 0);
            case 7:
                return ScriptRuntime.wrapBoolean((this.re.flags & 8) != 0);
            case 8:
                return ScriptRuntime.wrapBoolean((this.re.flags & 16) != 0);
            default:
                return super.getInstanceIdValue(i);
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int getMaxInstanceId() {
        return 8;
    }

    @Override // org.mozilla.javascript.ScriptableObject
    public String getTypeOf() {
        return "object";
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void initPrototypeId(int i) {
        String str;
        String str2;
        if (i == 7) {
            initPrototypeMethod(REGEXP_TAG, i, SymbolKey.MATCH, "[Symbol.match]", 1);
        }
        if (i == 8) {
            initPrototypeMethod(REGEXP_TAG, i, SymbolKey.SEARCH, "[Symbol.search]", 1);
            return;
        }
        int i2 = 0;
        int i3 = 1;
        switch (i) {
            case 1:
                i2 = 2;
                str = "compile";
                String str3 = str;
                i3 = i2;
                str2 = str3;
                initPrototypeMethod(REGEXP_TAG, i, str2, i3);
                break;
            case 2:
                str = "toString";
                String str32 = str;
                i3 = i2;
                str2 = str32;
                initPrototypeMethod(REGEXP_TAG, i, str2, i3);
                break;
            case 3:
                str = "toSource";
                String str322 = str;
                i3 = i2;
                str2 = str322;
                initPrototypeMethod(REGEXP_TAG, i, str2, i3);
                break;
            case 4:
                str2 = "exec";
                initPrototypeMethod(REGEXP_TAG, i, str2, i3);
                break;
            case 5:
                str2 = "test";
                initPrototypeMethod(REGEXP_TAG, i, str2, i3);
                break;
            case 6:
                str2 = "prefix";
                initPrototypeMethod(REGEXP_TAG, i, str2, i3);
                break;
            default:
                hLre3N.wZgCypW(String.valueOf(i));
                break;
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void setInstanceIdAttributes(int i, int i2) {
        if (i != 1) {
            super.setInstanceIdAttributes(i, i2);
        } else {
            this.lastIndexAttr = i2;
        }
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public void setInstanceIdValue(int i, Object obj) {
        switch (i) {
            case 1:
                setLastIndex(obj);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                super.setInstanceIdValue(i, obj);
                break;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('/');
        char[] cArr = this.re.source;
        if (cArr.length != 0) {
            sb.append(cArr);
        } else {
            sb.append("(?:)");
        }
        sb.append('/');
        appendFlags(sb);
        return sb.toString();
    }

    private static void pushBackTrackState(REGlobalData rEGlobalData, byte b, int i, int i2, int i3, int i4) {
        rEGlobalData.backTrackStackTop = new REBackTrackData(rEGlobalData, b, i, i2, i3, i4);
    }

    public NativeRegExp() {
        this.lastIndex = ScriptRuntime.zeroObj;
        this.lastIndexAttr = 6;
    }

    @Override // org.mozilla.javascript.IdScriptableObject
    public int findPrototypeId(Symbol symbol) {
        if (SymbolKey.MATCH.equals(symbol)) {
            return 7;
        }
        return SymbolKey.SEARCH.equals(symbol) ? 8 : 0;
    }
}
