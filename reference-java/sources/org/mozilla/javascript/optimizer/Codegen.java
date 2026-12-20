package org.mozilla.javascript.optimizer;

import defpackage.H6OWkXZ5h;
import defpackage.TqnzqG;
import defpackage.lwH0w;
import java.util.HashMap;
import java.util.List;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Evaluator;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.GeneratedClassLoader;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeFunction;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.SecurityController;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.TemplateCharacters;

/* loaded from: classes2.dex */
public class Codegen implements Evaluator {
    static final String DEFAULT_MAIN_METHOD_CLASS = "org.mozilla.javascript.optimizer.OptRuntime";
    static final String FUNCTION_CONSTRUCTOR_SIGNATURE = "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V";
    static final String FUNCTION_INIT_SIGNATURE = "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V";
    static final String ID_FIELD_NAME = "_id";
    static final String REGEXP_INIT_METHOD_NAME = "_reInit";
    static final String REGEXP_INIT_METHOD_SIGNATURE = "(Lorg/mozilla/javascript/Context;)V";
    private static final String SUPER_CLASS_NAME = "org.mozilla.javascript.NativeFunction";
    static final String TEMPLATE_LITERAL_INIT_METHOD_NAME = "_qInit";
    static final String TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE = "()V";
    private static final Object globalLock = new Object();
    private static int globalSerialClassCounter;
    private CompilerEnvirons compilerEnv;
    private ObjArray directCallTargets;
    private double[] itsConstantList;
    private int itsConstantListSize;
    String mainClassName;
    String mainClassSignature;
    private String mainMethodClass = DEFAULT_MAIN_METHOD_CLASS;
    private ObjToIntMap scriptOrFnIndexes;
    ScriptNode[] scriptOrFnNodes;

    private static void addDoubleWrap(TqnzqG tqnzqG) {
        tqnzqG.yzolvGg("org/mozilla/javascript/optimizer/OptRuntime", "wrapDouble", 184, "(D)Ljava/lang/Double;");
    }

    public static RuntimeException badTree() {
        throw new RuntimeException("Bad tree in codegen");
    }

    private static void collectScriptNodes_r(ScriptNode scriptNode, ObjArray objArray) {
        objArray.add(scriptNode);
        int functionCount = scriptNode.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            collectScriptNodes_r(scriptNode.getFunctionNode(i), objArray);
        }
    }

    private Class<?> defineClass(Object obj, Object obj2) {
        Object[] objArr = (Object[]) obj;
        String str = (String) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        GeneratedClassLoader createLoader = SecurityController.createLoader(getClass().getClassLoader(), obj2);
        try {
            Class<?> defineClass = createLoader.defineClass(str, bArr);
            createLoader.linkClass(defineClass);
            return defineClass;
        } catch (IllegalArgumentException | SecurityException e) {
            throw new RuntimeException("Malformed optimizer package " + e);
        }
    }

    private void emitConstantDudeInitializers(TqnzqG tqnzqG) {
        int i = this.itsConstantListSize;
        if (i == 0) {
            return;
        }
        tqnzqG.nxY6Wnl("<clinit>", TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE, (short) 24);
        double[] dArr = this.itsConstantList;
        for (int i2 = 0; i2 != i; i2++) {
            double d = dArr[i2];
            String pCMOplmOO = lwH0w.pCMOplmOO(i2, "_k");
            String staticConstantWrapperType = getStaticConstantWrapperType(d);
            tqnzqG.QVd7WzeM(pCMOplmOO, staticConstantWrapperType, (short) 10);
            int i3 = (int) d;
            if (i3 == d) {
                tqnzqG.rj2oTU(i3);
                tqnzqG.yzolvGg("java/lang/Integer", "valueOf", 184, "(I)Ljava/lang/Integer;");
            } else {
                tqnzqG.qLct9R1Ik(d);
                addDoubleWrap(tqnzqG);
            }
            tqnzqG.UgSSdblux(this.mainClassName, pCMOplmOO, 179, staticConstantWrapperType);
        }
        tqnzqG.ezDzCv6(177);
        tqnzqG.vnhhF08tq((short) 0);
    }

    private void emitDirectConstructor(TqnzqG tqnzqG, OptFunctionNode optFunctionNode) {
        tqnzqG.nxY6Wnl(getDirectCtorName(optFunctionNode.fnode), getBodyMethodSignature(optFunctionNode.fnode), (short) 10);
        int paramCount = optFunctionNode.fnode.getParamCount();
        int i = paramCount * 3;
        int i2 = i + 4;
        int i3 = i + 5;
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.yzolvGg("org/mozilla/javascript/BaseFunction", "createObject", 182, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
        tqnzqG.pCMOplmOO(i3);
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.HFMOOd6dn(i3);
        for (int i4 = 0; i4 < paramCount; i4++) {
            int i5 = i4 * 3;
            tqnzqG.HFMOOd6dn(i5 + 4);
            tqnzqG.ADIKda(i5 + 5);
        }
        tqnzqG.HFMOOd6dn(i2);
        tqnzqG.yzolvGg(this.mainClassName, getBodyMethodName(optFunctionNode.fnode), 184, getBodyMethodSignature(optFunctionNode.fnode));
        int whjgU = tqnzqG.whjgU();
        tqnzqG.ezDzCv6(89);
        tqnzqG.l844Z(193, "org/mozilla/javascript/Scriptable");
        tqnzqG.ul9uLJUM(Token.TO_OBJECT, whjgU);
        tqnzqG.l844Z(192, "org/mozilla/javascript/Scriptable");
        tqnzqG.ezDzCv6(176);
        tqnzqG.JDp16(whjgU);
        tqnzqG.HFMOOd6dn(i3);
        tqnzqG.ezDzCv6(176);
        tqnzqG.vnhhF08tq((short) (i + 6));
    }

    private void emitRegExpInit(TqnzqG tqnzqG) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
            if (i2 == scriptNodeArr.length) {
                break;
            }
            i3 += scriptNodeArr[i2].getRegexpCount();
            i2++;
        }
        if (i3 == 0) {
            return;
        }
        short s = 10;
        tqnzqG.nxY6Wnl(REGEXP_INIT_METHOD_NAME, REGEXP_INIT_METHOD_SIGNATURE, (short) 10);
        tqnzqG.QVd7WzeM("_reInitDone", "Z", (short) 74);
        tqnzqG.UgSSdblux(this.mainClassName, "_reInitDone", 178, "Z");
        int whjgU = tqnzqG.whjgU();
        tqnzqG.ul9uLJUM(Token.TO_OBJECT, whjgU);
        tqnzqG.ezDzCv6(177);
        tqnzqG.JDp16(whjgU);
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.yzolvGg("org/mozilla/javascript/ScriptRuntime", "checkRegExpProxy", 184, "(Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/RegExpProxy;");
        tqnzqG.pCMOplmOO(1);
        int i4 = 0;
        while (true) {
            ScriptNode[] scriptNodeArr2 = this.scriptOrFnNodes;
            if (i4 == scriptNodeArr2.length) {
                tqnzqG.rj2oTU(1);
                tqnzqG.UgSSdblux(this.mainClassName, "_reInitDone", 179, "Z");
                tqnzqG.ezDzCv6(177);
                tqnzqG.vnhhF08tq((short) 2);
                return;
            }
            ScriptNode scriptNode = scriptNodeArr2[i4];
            int regexpCount = scriptNode.getRegexpCount();
            int i5 = i;
            while (i5 != regexpCount) {
                String compiledRegexpName = getCompiledRegexpName(scriptNode, i5);
                String regexpString = scriptNode.getRegexpString(i5);
                String regexpFlags = scriptNode.getRegexpFlags(i5);
                tqnzqG.QVd7WzeM(compiledRegexpName, "Ljava/lang/Object;", s);
                tqnzqG.HFMOOd6dn(1);
                tqnzqG.HFMOOd6dn(i);
                tqnzqG.rGxYDgGQl(regexpString);
                if (regexpFlags == null) {
                    tqnzqG.ezDzCv6(1);
                } else {
                    tqnzqG.rGxYDgGQl(regexpFlags);
                }
                tqnzqG.yzolvGg("org/mozilla/javascript/RegExpProxy", "compileRegExp", 185, "(Lorg/mozilla/javascript/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;");
                tqnzqG.UgSSdblux(this.mainClassName, compiledRegexpName, 179, "Ljava/lang/Object;");
                i5++;
                i = 0;
                s = 10;
            }
            i4++;
            i = 0;
            s = 10;
        }
    }

    private void emitTemplateLiteralInit(TqnzqG tqnzqG) {
        int i = 0;
        for (ScriptNode scriptNode : this.scriptOrFnNodes) {
            i += scriptNode.getTemplateLiteralCount();
        }
        if (i == 0) {
            return;
        }
        short s = 10;
        tqnzqG.nxY6Wnl(TEMPLATE_LITERAL_INIT_METHOD_NAME, TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE, (short) 10);
        tqnzqG.QVd7WzeM("_qInitDone", "Z", (short) 74);
        tqnzqG.UgSSdblux(this.mainClassName, "_qInitDone", 178, "Z");
        int whjgU = tqnzqG.whjgU();
        tqnzqG.ul9uLJUM(Token.TO_OBJECT, whjgU);
        tqnzqG.ezDzCv6(177);
        tqnzqG.JDp16(whjgU);
        ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
        int length = scriptNodeArr.length;
        int i2 = 0;
        while (i2 < length) {
            ScriptNode scriptNode2 = scriptNodeArr[i2];
            int templateLiteralCount = scriptNode2.getTemplateLiteralCount();
            if (templateLiteralCount != 0) {
                String templateLiteralName = getTemplateLiteralName(scriptNode2);
                tqnzqG.QVd7WzeM(templateLiteralName, "[Ljava/lang/Object;", s);
                tqnzqG.rj2oTU(templateLiteralCount);
                int i3 = 189;
                tqnzqG.l844Z(189, "java/lang/Object");
                int i4 = 0;
                while (i4 < templateLiteralCount) {
                    List<TemplateCharacters> templateLiteralStrings = scriptNode2.getTemplateLiteralStrings(i4);
                    int i5 = 89;
                    tqnzqG.ezDzCv6(89);
                    tqnzqG.rj2oTU(i4);
                    tqnzqG.rj2oTU(templateLiteralStrings.size() * 2);
                    tqnzqG.l844Z(i3, "java/lang/String");
                    int i6 = 0;
                    for (TemplateCharacters templateCharacters : templateLiteralStrings) {
                        tqnzqG.ezDzCv6(i5);
                        int i7 = i6 + 1;
                        tqnzqG.rj2oTU(i6);
                        if (templateCharacters.getValue() != null) {
                            tqnzqG.rGxYDgGQl(templateCharacters.getValue());
                        } else {
                            tqnzqG.ezDzCv6(1);
                        }
                        tqnzqG.ezDzCv6(83);
                        tqnzqG.ezDzCv6(89);
                        i6 += 2;
                        tqnzqG.rj2oTU(i7);
                        tqnzqG.rGxYDgGQl(templateCharacters.getRawValue());
                        tqnzqG.ezDzCv6(83);
                        i5 = 89;
                    }
                    tqnzqG.ezDzCv6(83);
                    i4++;
                    i3 = 189;
                }
                tqnzqG.UgSSdblux(this.mainClassName, templateLiteralName, 179, "[Ljava/lang/Object;");
            }
            i2++;
            s = 10;
        }
        tqnzqG.O6GpiiET(true);
        tqnzqG.UgSSdblux(this.mainClassName, "_qInitDone", 179, "Z");
        tqnzqG.ezDzCv6(177);
        tqnzqG.vnhhF08tq((short) 0);
    }

    private void generateCallMethod(TqnzqG tqnzqG, boolean z) {
        int i;
        int paramCount;
        tqnzqG.nxY6Wnl("call", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;", (short) 17);
        int whjgU = tqnzqG.whjgU();
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.yzolvGg("org/mozilla/javascript/ScriptRuntime", "hasTopCall", 184, "(Lorg/mozilla/javascript/Context;)Z");
        tqnzqG.ul9uLJUM(Token.TO_DOUBLE, whjgU);
        int i2 = 0;
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.HFMOOd6dn(3);
        tqnzqG.HFMOOd6dn(4);
        tqnzqG.O6GpiiET(z);
        tqnzqG.yzolvGg("org/mozilla/javascript/ScriptRuntime", "doTopCall", 184, "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Z)Ljava/lang/Object;");
        tqnzqG.ezDzCv6(176);
        tqnzqG.JDp16(whjgU);
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.HFMOOd6dn(3);
        tqnzqG.HFMOOd6dn(4);
        int length = this.scriptOrFnNodes.length;
        boolean z2 = 2 <= length;
        if (z2) {
            tqnzqG.VqSO4Lt();
            tqnzqG.UgSSdblux(tqnzqG.ul9uLJUM, ID_FIELD_NAME, Context.VERSION_1_8, "I");
            i = tqnzqG.kYyJL6z(1, length - 1);
        } else {
            i = 0;
        }
        int i3 = 0;
        short s = 0;
        while (i3 != length) {
            ScriptNode scriptNode = this.scriptOrFnNodes[i3];
            if (z2) {
                if (i3 == 0) {
                    tqnzqG.Nz1TwXGk(i);
                    s = tqnzqG.yzolvGg;
                } else {
                    tqnzqG.j8bBm6Bc(i, i3 - 1, s);
                }
            }
            if (scriptNode.getType() == 113) {
                OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode);
                if (optFunctionNode.isTargetOfDirectCall() && (paramCount = optFunctionNode.fnode.getParamCount()) != 0) {
                    for (int i4 = i2; i4 != paramCount; i4++) {
                        tqnzqG.ezDzCv6(190);
                        tqnzqG.rj2oTU(i4);
                        int whjgU2 = tqnzqG.whjgU();
                        int whjgU3 = tqnzqG.whjgU();
                        tqnzqG.ul9uLJUM(Token.DEBUGGER, whjgU2);
                        tqnzqG.HFMOOd6dn(4);
                        tqnzqG.rj2oTU(i4);
                        tqnzqG.ezDzCv6(50);
                        tqnzqG.ul9uLJUM(Token.METHOD, whjgU3);
                        tqnzqG.JDp16(whjgU2);
                        pushUndefined(tqnzqG);
                        tqnzqG.JDp16(whjgU3);
                        tqnzqG.efpUr();
                        tqnzqG.qLct9R1Ik(0.0d);
                        tqnzqG.HFMOOd6dn(4);
                    }
                }
            }
            tqnzqG.yzolvGg(this.mainClassName, getBodyMethodName(scriptNode), 184, getBodyMethodSignature(scriptNode));
            tqnzqG.ezDzCv6(176);
            i3++;
            i2 = 0;
        }
        tqnzqG.vnhhF08tq((short) 5);
    }

    private byte[] generateCode(String str) {
        boolean z = true;
        boolean z2 = this.scriptOrFnNodes[0].getType() == 140;
        ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
        if (scriptNodeArr.length <= 1 && z2) {
            z = false;
        }
        boolean isInStrictMode = scriptNodeArr[0].isInStrictMode();
        TqnzqG tqnzqG = new TqnzqG(this.mainClassName, SUPER_CLASS_NAME, this.compilerEnv.isGenerateDebugInfo() ? this.scriptOrFnNodes[0].getSourceName() : null);
        tqnzqG.QVd7WzeM(ID_FIELD_NAME, "I", (short) 2);
        if (z) {
            generateFunctionConstructor(tqnzqG);
        }
        if (z2) {
            tqnzqG.qLct9R1Ik.add(Short.valueOf(tqnzqG.QVd7WzeM.f6rOkeW("org/mozilla/javascript/Script")));
            generateScriptCtor(tqnzqG);
            generateMain(tqnzqG);
            generateExecute(tqnzqG);
        }
        generateCallMethod(tqnzqG, isInStrictMode);
        generateResumeGenerator(tqnzqG);
        generateNativeFunctionOverrides(tqnzqG, str);
        int length = this.scriptOrFnNodes.length;
        for (int i = 0; i != length; i++) {
            ScriptNode scriptNode = this.scriptOrFnNodes[i];
            BodyCodegen bodyCodegen = new BodyCodegen();
            bodyCodegen.cfw = tqnzqG;
            bodyCodegen.codegen = this;
            bodyCodegen.compilerEnv = this.compilerEnv;
            bodyCodegen.scriptOrFn = scriptNode;
            bodyCodegen.scriptOrFnIndex = i;
            bodyCodegen.generateBodyCode();
            if (scriptNode.getType() == 113) {
                OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode);
                generateFunctionInit(tqnzqG, optFunctionNode);
                if (optFunctionNode.isTargetOfDirectCall()) {
                    emitDirectConstructor(tqnzqG, optFunctionNode);
                }
            }
        }
        emitRegExpInit(tqnzqG);
        emitTemplateLiteralInit(tqnzqG);
        emitConstantDudeInitializers(tqnzqG);
        return tqnzqG.udFZ2CUi();
    }

    private static void generateExecute(TqnzqG tqnzqG) {
        tqnzqG.nxY6Wnl("exec", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;", (short) 17);
        tqnzqG.VqSO4Lt();
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.ezDzCv6(89);
        tqnzqG.ezDzCv6(1);
        tqnzqG.yzolvGg(tqnzqG.ul9uLJUM, "call", 182, "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;");
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.yzolvGg("org.mozilla.javascript.Context", "processMicrotasks", 182, TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE);
        tqnzqG.ezDzCv6(176);
        tqnzqG.vnhhF08tq((short) 3);
    }

    private void generateFunctionConstructor(TqnzqG tqnzqG) {
        int i;
        tqnzqG.nxY6Wnl("<init>", FUNCTION_CONSTRUCTOR_SIGNATURE, (short) 1);
        short s = 0;
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.yzolvGg(SUPER_CLASS_NAME, "<init>", 183, TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE);
        tqnzqG.VqSO4Lt();
        tqnzqG.ETXmI(3);
        tqnzqG.UgSSdblux(tqnzqG.ul9uLJUM, ID_FIELD_NAME, 181, "I");
        tqnzqG.VqSO4Lt();
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.HFMOOd6dn(1);
        int i2 = this.scriptOrFnNodes[0].getType() == 140 ? 1 : 0;
        int length = this.scriptOrFnNodes.length;
        if (i2 == length) {
            throw badTree();
        }
        boolean z = 2 <= length - i2;
        if (z) {
            tqnzqG.ETXmI(3);
            i = tqnzqG.kYyJL6z(i2 + 1, length - 1);
        } else {
            i = 0;
        }
        for (int i3 = i2; i3 != length; i3++) {
            if (z) {
                if (i3 == i2) {
                    tqnzqG.Nz1TwXGk(i);
                    s = tqnzqG.yzolvGg;
                } else {
                    tqnzqG.j8bBm6Bc(i, (i3 - 1) - i2, s);
                }
            }
            tqnzqG.yzolvGg(this.mainClassName, getFunctionInitMethodName(OptFunctionNode.get(this.scriptOrFnNodes[i3])), 183, FUNCTION_INIT_SIGNATURE);
            tqnzqG.ezDzCv6(177);
        }
        tqnzqG.vnhhF08tq((short) 4);
    }

    private void generateFunctionInit(TqnzqG tqnzqG, OptFunctionNode optFunctionNode) {
        tqnzqG.nxY6Wnl(getFunctionInitMethodName(optFunctionNode), FUNCTION_INIT_SIGNATURE, (short) 18);
        tqnzqG.VqSO4Lt();
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.yzolvGg("org/mozilla/javascript/NativeFunction", "initScriptFunction", 182, FUNCTION_INIT_SIGNATURE);
        if (optFunctionNode.fnode.getRegexpCount() != 0) {
            tqnzqG.HFMOOd6dn(1);
            tqnzqG.yzolvGg(this.mainClassName, REGEXP_INIT_METHOD_NAME, 184, REGEXP_INIT_METHOD_SIGNATURE);
        }
        if (optFunctionNode.fnode.getTemplateLiteralCount() != 0) {
            tqnzqG.yzolvGg(this.mainClassName, TEMPLATE_LITERAL_INIT_METHOD_NAME, 184, TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE);
        }
        tqnzqG.ezDzCv6(177);
        tqnzqG.vnhhF08tq((short) 3);
    }

    private void generateMain(TqnzqG tqnzqG) {
        tqnzqG.nxY6Wnl("main", "([Ljava/lang/String;)V", (short) 9);
        String str = tqnzqG.ul9uLJUM;
        tqnzqG.l844Z(187, str);
        tqnzqG.ezDzCv6(89);
        tqnzqG.yzolvGg(str, "<init>", 183, TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE);
        tqnzqG.ezDzCv6(42);
        tqnzqG.yzolvGg(this.mainMethodClass, "main", 184, "(Lorg/mozilla/javascript/Script;[Ljava/lang/String;)V");
        tqnzqG.ezDzCv6(177);
        tqnzqG.vnhhF08tq((short) 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void generateNativeFunctionOverrides(TqnzqG tqnzqG, String str) {
        short s;
        int length;
        int i;
        int i2;
        short s2;
        short s3;
        short s4;
        short s5 = 1;
        tqnzqG.nxY6Wnl("getLanguageVersion", "()I", (short) 1);
        tqnzqG.rj2oTU(this.compilerEnv.getLanguageVersion());
        int i3 = Token.TEMPLATE_LITERAL_SUBST;
        tqnzqG.ezDzCv6(Token.TEMPLATE_LITERAL_SUBST);
        tqnzqG.vnhhF08tq((short) 1);
        int i4 = 0;
        while (i4 != 8) {
            if (i4 == 4 && str == null) {
                s2 = s5;
            } else {
                int i5 = 3;
                switch (i4) {
                    case 0:
                        tqnzqG.nxY6Wnl("getFunctionName", "()Ljava/lang/String;", s5);
                        s = s5;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                            tqnzqG.VqSO4Lt();
                            tqnzqG.UgSSdblux(tqnzqG.ul9uLJUM, ID_FIELD_NAME, Context.VERSION_1_8, "I");
                            i = tqnzqG.kYyJL6z(s5, length - 1);
                        } else {
                            i = 0;
                        }
                        i2 = 0;
                        short s6 = 0;
                        while (i2 != length) {
                            ScriptNode scriptNode = this.scriptOrFnNodes[i2];
                            if (i2 != 0) {
                                tqnzqG.j8bBm6Bc(i, i2 - 1, s6);
                            } else if (length > s5) {
                                tqnzqG.Nz1TwXGk(i);
                                s6 = tqnzqG.yzolvGg;
                            }
                            switch (i4) {
                                case 0:
                                    s3 = s5;
                                    if (scriptNode.getType() == 140) {
                                        tqnzqG.rGxYDgGQl("");
                                    } else {
                                        tqnzqG.rGxYDgGQl(((FunctionNode) scriptNode).getName());
                                    }
                                    tqnzqG.ezDzCv6(176);
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 1:
                                    if (scriptNode.hasRestParameter()) {
                                        s3 = 1;
                                        tqnzqG.rj2oTU(scriptNode.getParamCount() - 1);
                                    } else {
                                        s3 = 1;
                                        tqnzqG.rj2oTU(scriptNode.getParamCount());
                                    }
                                    tqnzqG.ezDzCv6(i3);
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 2:
                                    tqnzqG.rj2oTU(scriptNode.getParamAndVarCount());
                                    i3 = Token.TEMPLATE_LITERAL_SUBST;
                                    tqnzqG.ezDzCv6(Token.TEMPLATE_LITERAL_SUBST);
                                    s3 = 1;
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 3:
                                    int paramAndVarCount = scriptNode.getParamAndVarCount();
                                    if (paramAndVarCount == 0) {
                                        s4 = 1;
                                        tqnzqG.ezDzCv6(1);
                                        tqnzqG.ezDzCv6(176);
                                    } else {
                                        s4 = 1;
                                        if (paramAndVarCount == 1) {
                                            tqnzqG.rGxYDgGQl(scriptNode.getParamOrVarName(0));
                                            tqnzqG.ezDzCv6(176);
                                        } else {
                                            tqnzqG.ETXmI(1);
                                            int kYyJL6z = tqnzqG.kYyJL6z(1, paramAndVarCount - 1);
                                            int i6 = 0;
                                            while (i6 != paramAndVarCount) {
                                                if (tqnzqG.yzolvGg != 0) {
                                                    Kit.codeBug();
                                                }
                                                String paramOrVarName = scriptNode.getParamOrVarName(i6);
                                                if (i6 == 0) {
                                                    tqnzqG.Nz1TwXGk(kYyJL6z);
                                                } else {
                                                    tqnzqG.j8bBm6Bc(kYyJL6z, i6 - 1, 0);
                                                }
                                                tqnzqG.rGxYDgGQl(paramOrVarName);
                                                tqnzqG.ezDzCv6(176);
                                                i6++;
                                                i3 = Token.TEMPLATE_LITERAL_SUBST;
                                            }
                                            s3 = 1;
                                            i2++;
                                            s5 = s3;
                                            i5 = 3;
                                        }
                                    }
                                    s3 = s4;
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 4:
                                    tqnzqG.rj2oTU(scriptNode.getEncodedSourceStart());
                                    tqnzqG.rj2oTU(scriptNode.getEncodedSourceEnd());
                                    tqnzqG.yzolvGg("java/lang/String", "substring", 182, "(II)Ljava/lang/String;");
                                    tqnzqG.ezDzCv6(176);
                                    s3 = 1;
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 5:
                                    int paramAndVarCount2 = scriptNode.getParamAndVarCount();
                                    boolean[] paramAndVarConst = scriptNode.getParamAndVarConst();
                                    if (paramAndVarCount2 == 0) {
                                        tqnzqG.ezDzCv6(i5);
                                        tqnzqG.ezDzCv6(i3);
                                    } else if (paramAndVarCount2 == s5) {
                                        tqnzqG.O6GpiiET(paramAndVarConst[0]);
                                        tqnzqG.ezDzCv6(i3);
                                    } else {
                                        tqnzqG.ETXmI(s5);
                                        int kYyJL6z2 = tqnzqG.kYyJL6z(s5, paramAndVarCount2 - 1);
                                        int i7 = 0;
                                        while (i7 != paramAndVarCount2) {
                                            if (tqnzqG.yzolvGg != 0) {
                                                Kit.codeBug();
                                            }
                                            if (i7 == 0) {
                                                tqnzqG.Nz1TwXGk(kYyJL6z2);
                                            } else {
                                                tqnzqG.j8bBm6Bc(kYyJL6z2, i7 - 1, 0);
                                            }
                                            tqnzqG.O6GpiiET(paramAndVarConst[i7]);
                                            tqnzqG.ezDzCv6(i3);
                                            i7++;
                                            s5 = 1;
                                        }
                                    }
                                    s3 = s5;
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 6:
                                    if (scriptNode instanceof FunctionNode) {
                                        tqnzqG.O6GpiiET(((FunctionNode) scriptNode).isES6Generator());
                                    } else {
                                        tqnzqG.ezDzCv6(i5);
                                    }
                                    tqnzqG.ezDzCv6(i3);
                                    s3 = s5;
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                case 7:
                                    tqnzqG.O6GpiiET(scriptNode.hasRestParameter());
                                    tqnzqG.ezDzCv6(i3);
                                    s3 = s5;
                                    i2++;
                                    s5 = s3;
                                    i5 = 3;
                                default:
                                    throw Kit.codeBug();
                            }
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 1:
                        tqnzqG.nxY6Wnl("getParamCount", "()I", s5);
                        s = s5;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s62 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 2:
                        tqnzqG.nxY6Wnl("getParamAndVarCount", "()I", s5);
                        s = s5;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s622 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 3:
                        tqnzqG.nxY6Wnl("getParamOrVarName", "(I)Ljava/lang/String;", s5);
                        s = 2;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s6222 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 4:
                        tqnzqG.nxY6Wnl("getEncodedSource", "()Ljava/lang/String;", s5);
                        tqnzqG.rGxYDgGQl(str);
                        s = s5;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s62222 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 5:
                        tqnzqG.nxY6Wnl("getParamOrVarConst", "(I)Z", s5);
                        s = 3;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s622222 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 6:
                        tqnzqG.nxY6Wnl("isGeneratorFunction", "()Z", (short) 4);
                        s = s5;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s6222222 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    case 7:
                        tqnzqG.nxY6Wnl("hasRestParameter", "()Z", s5);
                        s = s5;
                        length = this.scriptOrFnNodes.length;
                        if (length <= s5) {
                        }
                        i2 = 0;
                        short s62222222 = 0;
                        while (i2 != length) {
                        }
                        s2 = s5;
                        tqnzqG.vnhhF08tq(s);
                        break;
                    default:
                        throw Kit.codeBug();
                }
            }
            i4++;
            s5 = s2;
        }
    }

    private void generateResumeGenerator(TqnzqG tqnzqG) {
        int i = 0;
        boolean z = false;
        for (ScriptNode scriptNode : this.scriptOrFnNodes) {
            if (isGenerator(scriptNode)) {
                z = true;
            }
        }
        if (!z) {
            return;
        }
        tqnzqG.nxY6Wnl("resumeGenerator", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", (short) 17);
        tqnzqG.HFMOOd6dn(0);
        tqnzqG.HFMOOd6dn(1);
        tqnzqG.HFMOOd6dn(2);
        tqnzqG.HFMOOd6dn(4);
        tqnzqG.HFMOOd6dn(5);
        tqnzqG.ETXmI(3);
        tqnzqG.VqSO4Lt();
        tqnzqG.UgSSdblux(tqnzqG.ul9uLJUM, ID_FIELD_NAME, Context.VERSION_1_8, "I");
        int kYyJL6z = tqnzqG.kYyJL6z(0, this.scriptOrFnNodes.length - 1);
        tqnzqG.Nz1TwXGk(kYyJL6z);
        int whjgU = tqnzqG.whjgU();
        while (true) {
            ScriptNode[] scriptNodeArr = this.scriptOrFnNodes;
            if (i >= scriptNodeArr.length) {
                tqnzqG.JDp16(whjgU);
                pushUndefined(tqnzqG);
                tqnzqG.ezDzCv6(176);
                tqnzqG.vnhhF08tq((short) 6);
                return;
            }
            ScriptNode scriptNode2 = scriptNodeArr[i];
            tqnzqG.j8bBm6Bc(kYyJL6z, i, 6);
            if (isGenerator(scriptNode2)) {
                tqnzqG.yzolvGg(this.mainClassName, getBodyMethodName(scriptNode2) + "_gen", 184, H6OWkXZ5h.rGxYDgGQl(this.mainClassSignature, "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/lang/Object;", new StringBuilder("(")));
                tqnzqG.ezDzCv6(176);
            } else {
                tqnzqG.ul9uLJUM(Token.METHOD, whjgU);
            }
            i++;
        }
    }

    private static void generateScriptCtor(TqnzqG tqnzqG) {
        tqnzqG.nxY6Wnl("<init>", TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE, (short) 1);
        tqnzqG.VqSO4Lt();
        tqnzqG.yzolvGg(SUPER_CLASS_NAME, "<init>", 183, TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE);
        tqnzqG.VqSO4Lt();
        tqnzqG.rj2oTU(0);
        tqnzqG.UgSSdblux(tqnzqG.ul9uLJUM, ID_FIELD_NAME, 181, "I");
        tqnzqG.ezDzCv6(177);
        tqnzqG.vnhhF08tq((short) 1);
    }

    private static String getStaticConstantWrapperType(double d) {
        return ((double) ((int) d)) == d ? "Ljava/lang/Integer;" : "Ljava/lang/Double;";
    }

    private static void initOptFunctions_r(ScriptNode scriptNode) {
        int functionCount = scriptNode.getFunctionCount();
        for (int i = 0; i != functionCount; i++) {
            FunctionNode functionNode = scriptNode.getFunctionNode(i);
            new OptFunctionNode(functionNode);
            initOptFunctions_r(functionNode);
        }
    }

    private void initScriptNodesData(ScriptNode scriptNode) {
        ObjArray objArray = new ObjArray();
        collectScriptNodes_r(scriptNode, objArray);
        int size = objArray.size();
        ScriptNode[] scriptNodeArr = new ScriptNode[size];
        this.scriptOrFnNodes = scriptNodeArr;
        objArray.toArray(scriptNodeArr);
        this.scriptOrFnIndexes = new ObjToIntMap(size);
        for (int i = 0; i != size; i++) {
            this.scriptOrFnIndexes.put(this.scriptOrFnNodes[i], i);
        }
    }

    public static boolean isGenerator(ScriptNode scriptNode) {
        return scriptNode.getType() == 113 && ((FunctionNode) scriptNode).isGenerator();
    }

    public static void pushUndefined(TqnzqG tqnzqG) {
        tqnzqG.UgSSdblux("org/mozilla/javascript/Undefined", "instance", 178, "Ljava/lang/Object;");
    }

    private void transform(ScriptNode scriptNode) {
        initOptFunctions_r(scriptNode);
        int optimizationLevel = this.compilerEnv.getOptimizationLevel();
        HashMap hashMap = null;
        if (optimizationLevel > 0 && scriptNode.getType() == 140) {
            int functionCount = scriptNode.getFunctionCount();
            for (int i = 0; i != functionCount; i++) {
                OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode, i);
                if (optFunctionNode.fnode.getFunctionType() == 1) {
                    String name = optFunctionNode.fnode.getName();
                    if (name.length() != 0) {
                        if (hashMap == null) {
                            hashMap = new HashMap();
                        }
                        hashMap.put(name, optFunctionNode);
                    }
                }
            }
        }
        if (hashMap != null) {
            this.directCallTargets = new ObjArray();
        }
        new OptTransformer(hashMap, this.directCallTargets).transform(scriptNode, this.compilerEnv);
        if (optimizationLevel > 0) {
            new Optimizer().optimize(scriptNode);
        }
    }

    @Override // org.mozilla.javascript.Evaluator
    public void captureStackInfo(RhinoException rhinoException) {
        throw new UnsupportedOperationException();
    }

    public String cleanName(ScriptNode scriptNode) {
        if (!(scriptNode instanceof FunctionNode)) {
            return "script";
        }
        Name functionName = ((FunctionNode) scriptNode).getFunctionName();
        return functionName == null ? "anonymous" : functionName.getIdentifier();
    }

    @Override // org.mozilla.javascript.Evaluator
    public Object compile(CompilerEnvirons compilerEnvirons, ScriptNode scriptNode, String str, boolean z) {
        int i;
        synchronized (globalLock) {
            i = globalSerialClassCounter + 1;
            globalSerialClassCounter = i;
        }
        String str2 = "c";
        if (scriptNode.getSourceName().length() > 0) {
            str2 = scriptNode.getSourceName().replaceAll("\\W", "_");
            if (!Character.isJavaIdentifierStart(str2.charAt(0))) {
                str2 = "_".concat(str2);
            }
        }
        String str3 = "org.mozilla.javascript.gen." + str2 + "_" + i;
        return new Object[]{str3, compileToClassFile(compilerEnvirons, str3, scriptNode, str, z)};
    }

    public byte[] compileToClassFile(CompilerEnvirons compilerEnvirons, String str, ScriptNode scriptNode, String str2, boolean z) {
        this.compilerEnv = compilerEnvirons;
        transform(scriptNode);
        if (z) {
            scriptNode = scriptNode.getFunctionNode(0);
        }
        initScriptNodesData(scriptNode);
        this.mainClassName = str;
        int i = TqnzqG.YjE2wtb2;
        int length = str.length();
        int i2 = length + 1;
        int i3 = length + 2;
        char[] cArr = new char[i3];
        cArr[0] = 'L';
        cArr[i2] = ';';
        str.getChars(0, length, cArr, 1);
        for (int i4 = 1; i4 != i2; i4++) {
            if (cArr[i4] == '.') {
                cArr[i4] = '/';
            }
        }
        this.mainClassSignature = new String(cArr, 0, i3);
        return generateCode(str2);
    }

    @Override // org.mozilla.javascript.Evaluator
    public Function createFunctionObject(Context context, Scriptable scriptable, Object obj, Object obj2) {
        try {
            return (NativeFunction) defineClass(obj, obj2).getConstructors()[0].newInstance(scriptable, context, 0);
        } catch (Exception e) {
            throw new RuntimeException("Unable to instantiate compiled class:" + e.toString());
        }
    }

    @Override // org.mozilla.javascript.Evaluator
    public Script createScriptObject(Object obj, Object obj2) {
        try {
            return (Script) defineClass(obj, obj2).getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to instantiate compiled class:" + e.toString());
        }
    }

    public String getBodyMethodName(ScriptNode scriptNode) {
        return "_c_" + cleanName(scriptNode) + "_" + getIndex(scriptNode);
    }

    public String getBodyMethodSignature(ScriptNode scriptNode) {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.mainClassSignature);
        sb.append("Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;");
        if (scriptNode.getType() == 113) {
            OptFunctionNode optFunctionNode = OptFunctionNode.get(scriptNode);
            if (optFunctionNode.isTargetOfDirectCall()) {
                int paramCount = optFunctionNode.fnode.getParamCount();
                for (int i = 0; i != paramCount; i++) {
                    sb.append("Ljava/lang/Object;D");
                }
            }
        }
        sb.append("[Ljava/lang/Object;)Ljava/lang/Object;");
        return sb.toString();
    }

    public String getCompiledRegexpName(ScriptNode scriptNode, int i) {
        return "_re" + getIndex(scriptNode) + "_" + i;
    }

    public String getDirectCtorName(ScriptNode scriptNode) {
        return "_n" + getIndex(scriptNode);
    }

    public String getFunctionInitMethodName(OptFunctionNode optFunctionNode) {
        return "_i" + getIndex(optFunctionNode.fnode);
    }

    public int getIndex(ScriptNode scriptNode) {
        return this.scriptOrFnIndexes.getExisting(scriptNode);
    }

    @Override // org.mozilla.javascript.Evaluator
    public String getPatchedStack(RhinoException rhinoException, String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.mozilla.javascript.Evaluator
    public List<String> getScriptStack(RhinoException rhinoException) {
        throw new UnsupportedOperationException();
    }

    @Override // org.mozilla.javascript.Evaluator
    public String getSourcePositionFromStack(Context context, int[] iArr) {
        throw new UnsupportedOperationException();
    }

    public String getTemplateLiteralName(ScriptNode scriptNode) {
        return "_q" + getIndex(scriptNode);
    }

    public void pushNumberAsObject(TqnzqG tqnzqG, double d) {
        if (d == 0.0d) {
            if (1.0d / d > 0.0d) {
                tqnzqG.UgSSdblux("org/mozilla/javascript/ScriptRuntime", "zeroObj", 178, "Ljava/lang/Double;");
                return;
            } else {
                tqnzqG.qLct9R1Ik(d);
                addDoubleWrap(tqnzqG);
                return;
            }
        }
        if (d == 1.0d) {
            tqnzqG.UgSSdblux("org/mozilla/javascript/optimizer/OptRuntime", "oneObj", 178, "Ljava/lang/Double;");
            return;
        }
        if (d == -1.0d) {
            tqnzqG.UgSSdblux("org/mozilla/javascript/optimizer/OptRuntime", "minusOneObj", 178, "Ljava/lang/Double;");
            return;
        }
        if (Double.isNaN(d)) {
            tqnzqG.UgSSdblux("org/mozilla/javascript/ScriptRuntime", "NaNobj", 178, "Ljava/lang/Double;");
            return;
        }
        int i = this.itsConstantListSize;
        if (i >= 2000) {
            tqnzqG.qLct9R1Ik(d);
            addDoubleWrap(tqnzqG);
            return;
        }
        int i2 = 0;
        if (i == 0) {
            this.itsConstantList = new double[64];
        } else {
            double[] dArr = this.itsConstantList;
            int i3 = 0;
            while (i3 != i && dArr[i3] != d) {
                i3++;
            }
            if (i == dArr.length) {
                double[] dArr2 = new double[i * 2];
                System.arraycopy(this.itsConstantList, 0, dArr2, 0, i);
                this.itsConstantList = dArr2;
            }
            i2 = i3;
        }
        if (i2 == i) {
            this.itsConstantList[i] = d;
            this.itsConstantListSize = i + 1;
        }
        tqnzqG.UgSSdblux(this.mainClassName, lwH0w.pCMOplmOO(i2, "_k"), 178, getStaticConstantWrapperType(d));
    }

    @Override // org.mozilla.javascript.Evaluator
    public void setEvalScriptFlag(Script script) {
        throw new UnsupportedOperationException();
    }

    public void setMainMethodClass(String str) {
        this.mainMethodClass = str;
    }
}
