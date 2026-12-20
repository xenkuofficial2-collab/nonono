package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.RegExpProxy;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

/* loaded from: classes2.dex */
public class RegExpImpl implements RegExpProxy {
    protected String input;
    protected SubString lastMatch;
    protected SubString lastParen;
    protected SubString leftContext;
    protected boolean multiline;
    protected SubString[] parens;
    protected SubString rightContext;

    private static NativeRegExp createRegExp(Context context, Scriptable scriptable, Object[] objArr, int i, boolean z) {
        Object obj;
        String str;
        Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
        if (objArr.length == 0 || (obj = objArr[0]) == Undefined.instance) {
            return NativeRegExpInstantiator.withLanguageVersionScopeCompiled(context.getLanguageVersion(), topLevelScope, NativeRegExp.compileRE(context, "", "", false));
        }
        if (obj instanceof NativeRegExp) {
            return (NativeRegExp) obj;
        }
        String scriptRuntime = ScriptRuntime.toString(obj);
        if (i < objArr.length) {
            objArr[0] = scriptRuntime;
            str = ScriptRuntime.toString(objArr[i]);
        } else {
            str = null;
        }
        return NativeRegExpInstantiator.withLanguageVersionScopeCompiled(context.getLanguageVersion(), topLevelScope, NativeRegExp.compileRE(context, scriptRuntime, str, z));
    }

    private static void do_replace(GlobData globData, Context context, RegExpImpl regExpImpl) {
        int i;
        StringBuilder sb = globData.charBuf;
        String str = globData.repstr;
        int i2 = globData.dollar;
        int i3 = 0;
        if (i2 != -1) {
            int[] iArr = new int[1];
            int i4 = 0;
            do {
                sb.append((CharSequence) str, i4, i2);
                SubString interpretDollar = interpretDollar(context, regExpImpl, str, i2, iArr);
                if (interpretDollar != null) {
                    int i5 = interpretDollar.length;
                    if (i5 > 0) {
                        String str2 = interpretDollar.str;
                        int i6 = interpretDollar.index;
                        sb.append((CharSequence) str2, i6, i5 + i6);
                    }
                    int i7 = iArr[0];
                    int i8 = i2 + i7;
                    i = i2 + i7;
                    i4 = i8;
                } else {
                    i4 = i2;
                    i = i2 + 1;
                }
                i2 = str.indexOf(36, i);
            } while (i2 >= 0);
            i3 = i4;
        }
        int length = str.length();
        if (length > i3) {
            sb.append((CharSequence) str, i3, length);
        }
    }

    private static int find_split(Context context, Scriptable scriptable, String str, String str2, int i, RegExpProxy regExpProxy, Scriptable scriptable2, int[] iArr, int[] iArr2, boolean[] zArr, String[][] strArr) {
        int indexOf;
        int i2 = iArr[0];
        int length = str.length();
        if (i == 120 && scriptable2 == null && str2.length() == 1 && str2.charAt(0) == ' ') {
            if (i2 == 0) {
                while (i2 < length && Character.isWhitespace(str.charAt(i2))) {
                    i2++;
                }
                iArr[0] = i2;
            }
            if (i2 == length) {
                return -1;
            }
            while (i2 < length && !Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            int i3 = i2;
            while (i3 < length && Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            iArr2[0] = i3 - i2;
            return i2;
        }
        if (i2 > length) {
            return -1;
        }
        if (scriptable2 != null) {
            return regExpProxy.find_split(context, scriptable, str, str2, scriptable2, iArr, iArr2, zArr, strArr);
        }
        if (i != 0 && i < 130 && length == 0) {
            return -1;
        }
        if (str2.length() != 0) {
            int i4 = iArr[0];
            return (i4 < length && (indexOf = str.indexOf(str2, i4)) != -1) ? indexOf : length;
        }
        if (i != 120) {
            if (i2 == length) {
                return -1;
            }
            return i2 + 1;
        }
        if (i2 != length) {
            return i2 + 1;
        }
        iArr2[0] = 1;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0081 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static SubString interpretDollar(Context context, RegExpImpl regExpImpl, String str, int i, int[] iArr) {
        int length;
        int i2;
        int i3;
        int i4;
        if (str.charAt(i) != '$') {
            Kit.codeBug();
        }
        int languageVersion = context.getLanguageVersion();
        if ((languageVersion != 0 && languageVersion <= 140 && i > 0 && str.charAt(i - 1) == '\\') || (i2 = i + 1) >= (length = str.length())) {
            return null;
        }
        char charAt = str.charAt(i2);
        if (!NativeRegExp.isDigit(charAt)) {
            iArr[0] = 2;
            if (charAt == '$') {
                return new SubString("$");
            }
            if (charAt == '+') {
                return regExpImpl.lastParen;
            }
            if (charAt != '`') {
                if (charAt == '&') {
                    return regExpImpl.lastMatch;
                }
                if (charAt != '\'') {
                    return null;
                }
                return regExpImpl.rightContext;
            }
            if (languageVersion == 120) {
                SubString subString = regExpImpl.leftContext;
                subString.index = 0;
                subString.length = regExpImpl.lastMatch.index;
            }
            return regExpImpl.leftContext;
        }
        if (languageVersion != 0 && languageVersion <= 140) {
            if (charAt != '0') {
                i3 = i;
                i4 = 0;
                while (true) {
                    i3++;
                    if (i3 >= length) {
                        break;
                    }
                    char charAt2 = str.charAt(i3);
                    if (!NativeRegExp.isDigit(charAt2)) {
                        break;
                    }
                    int i5 = (charAt2 - '0') + (i4 * 10);
                    if (i5 < i4) {
                        break;
                    }
                    i4 = i5;
                }
            } else {
                return null;
            }
        } else {
            SubString[] subStringArr = regExpImpl.parens;
            int length2 = subStringArr == null ? 0 : subStringArr.length;
            int i6 = charAt - '0';
            if (i6 > length2) {
                return null;
            }
            int i7 = i + 2;
            if (i7 < length) {
                char charAt3 = str.charAt(i7);
                if (NativeRegExp.isDigit(charAt3)) {
                    int i8 = (charAt3 - '0') + (i6 * 10);
                    if (i8 <= length2) {
                        i3 = i + 3;
                        i4 = i8;
                        if (i4 == 0) {
                            return null;
                        }
                    }
                }
            }
            i3 = i7;
            i4 = i6;
            if (i4 == 0) {
            }
        }
        iArr[0] = i3 - i;
        return regExpImpl.getParenSubString(i4 - 1);
    }

    private static Object matchOrReplace(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr, RegExpImpl regExpImpl, GlobData globData, NativeRegExp nativeRegExp) {
        GlobData globData2 = globData;
        String str = globData2.str;
        boolean z = (nativeRegExp.getFlags() & 1) != 0;
        globData2.global = z;
        int[] iArr = {0};
        int i = globData2.mode;
        if (i == 4) {
            Object executeRegExp = nativeRegExp.executeRegExp(context, scriptable, regExpImpl, str, iArr, 0);
            if (executeRegExp == null || !executeRegExp.equals(Boolean.TRUE)) {
                return -1;
            }
            return Integer.valueOf(regExpImpl.leftContext.length);
        }
        if (!z) {
            return nativeRegExp.executeRegExp(context, scriptable, regExpImpl, str, iArr, i == 2 ? 0 : 1);
        }
        NativeRegExp nativeRegExp2 = nativeRegExp;
        nativeRegExp2.lastIndex = ScriptRuntime.zeroObj;
        Object obj = null;
        int i2 = 0;
        while (iArr[0] <= str.length()) {
            Object executeRegExp2 = nativeRegExp2.executeRegExp(context, scriptable, regExpImpl, str, iArr, 0);
            String str2 = str;
            int[] iArr2 = iArr;
            if (executeRegExp2 != null && executeRegExp2.equals(Boolean.TRUE)) {
                int i3 = globData2.mode;
                if (i3 == 1) {
                    match_glob(globData2, context, scriptable, i2, regExpImpl);
                } else {
                    if (i3 != 2 && i3 != 3) {
                        Kit.codeBug();
                    }
                    SubString subString = regExpImpl.lastMatch;
                    int i4 = globData2.leftIndex;
                    int i5 = subString.index;
                    globData2.leftIndex = subString.length + i5;
                    replace_glob(globData2, context, scriptable, regExpImpl, i4, i5 - i4);
                }
                if (regExpImpl.lastMatch.length == 0) {
                    if (iArr2[0] != str2.length()) {
                        iArr2[0] = iArr2[0] + 1;
                    }
                }
                i2++;
                globData2 = globData;
                nativeRegExp2 = nativeRegExp;
                obj = executeRegExp2;
                str = str2;
                iArr = iArr2;
            }
            return executeRegExp2;
        }
        return obj;
    }

    private static void match_glob(GlobData globData, Context context, Scriptable scriptable, int i, RegExpImpl regExpImpl) {
        if (globData.arrayobj == null) {
            globData.arrayobj = context.newArray(scriptable, 0);
        }
        String subString = regExpImpl.lastMatch.toString();
        Scriptable scriptable2 = globData.arrayobj;
        scriptable2.put(i, scriptable2, subString);
    }

    private static void replace_glob(GlobData globData, Context context, Scriptable scriptable, RegExpImpl regExpImpl, int i, int i2) {
        int length;
        String str;
        int i3;
        if (globData.lambda != null) {
            SubString[] subStringArr = regExpImpl.parens;
            int length2 = subStringArr == null ? 0 : subStringArr.length;
            Object[] objArr = new Object[length2 + 3];
            objArr[0] = regExpImpl.lastMatch.toString();
            for (int i4 = 0; i4 < length2; i4++) {
                SubString subString = subStringArr[i4];
                if (subString != null) {
                    objArr[i4 + 1] = subString.toString();
                } else {
                    objArr[i4 + 1] = Undefined.instance;
                }
            }
            objArr[length2 + 1] = Integer.valueOf(regExpImpl.leftContext.length);
            objArr[length2 + 2] = globData.str;
            if (regExpImpl != ScriptRuntime.getRegExpProxy(context)) {
                Kit.codeBug();
            }
            RegExpImpl regExpImpl2 = new RegExpImpl();
            regExpImpl2.multiline = regExpImpl.multiline;
            regExpImpl2.input = regExpImpl.input;
            ScriptRuntime.setRegExpProxy(context, regExpImpl2);
            try {
                Scriptable topLevelScope = ScriptableObject.getTopLevelScope(scriptable);
                str = ScriptRuntime.toString(globData.lambda.call(context, topLevelScope, topLevelScope, objArr));
                ScriptRuntime.setRegExpProxy(context, regExpImpl);
                length = str.length();
            } catch (Throwable th) {
                ScriptRuntime.setRegExpProxy(context, regExpImpl);
                throw th;
            }
        } else {
            length = globData.repstr.length();
            int i5 = globData.dollar;
            if (i5 >= 0) {
                int[] iArr = new int[1];
                do {
                    SubString interpretDollar = interpretDollar(context, regExpImpl, globData.repstr, i5, iArr);
                    if (interpretDollar != null) {
                        int i6 = interpretDollar.length;
                        int i7 = iArr[0];
                        i3 = i5 + i7;
                        length = (i6 - i7) + length;
                    } else {
                        i3 = i5 + 1;
                    }
                    i5 = globData.repstr.indexOf(36, i3);
                } while (i5 >= 0);
            }
            str = null;
        }
        int i8 = length + i2 + regExpImpl.rightContext.length;
        StringBuilder sb = globData.charBuf;
        if (sb == null) {
            sb = new StringBuilder(i8);
            globData.charBuf = sb;
        } else {
            sb.ensureCapacity(sb.length() + i8);
        }
        sb.append((CharSequence) regExpImpl.leftContext.str, i, i2 + i);
        if (globData.lambda != null) {
            sb.append(str);
        } else {
            do_replace(globData, context, regExpImpl);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0118 A[SYNTHETIC] */
    @Override // org.mozilla.javascript.RegExpProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object action(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr, int i) {
        String scriptRuntime;
        NativeRegExp nativeRegExp;
        String scriptRuntime2;
        Function function;
        RegExpImpl regExpImpl;
        int indexOf;
        int i2;
        RegExpImpl regExpImpl2;
        GlobData globData = new GlobData();
        globData.mode = i;
        globData.str = ScriptRuntime.toString(scriptable2);
        if (i == 1) {
            Object matchOrReplace = matchOrReplace(context, scriptable, scriptable2, objArr, this, globData, createRegExp(context, scriptable, objArr, context.getLanguageVersion() < 160 ? 1 : Integer.MAX_VALUE, false));
            Scriptable scriptable3 = globData.arrayobj;
            return scriptable3 == null ? matchOrReplace : scriptable3;
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                return matchOrReplace(context, scriptable, scriptable2, objArr, this, globData, createRegExp(context, scriptable, objArr, context.getLanguageVersion() < 160 ? 1 : Integer.MAX_VALUE, false));
            }
            throw Kit.codeBug();
        }
        boolean z = objArr.length > 0 && (objArr[0] instanceof NativeRegExp);
        if (context.getLanguageVersion() < 160) {
            z |= objArr.length > 2;
        }
        if (z) {
            nativeRegExp = createRegExp(context, scriptable, objArr, 2, true);
            if (3 == i && (nativeRegExp.getFlags() & 1) == 0) {
                throw ScriptRuntime.typeError("replaceAll must be called with a global RegExp");
            }
            scriptRuntime = null;
        } else {
            scriptRuntime = ScriptRuntime.toString(objArr.length < 1 ? Undefined.instance : objArr[0]);
            nativeRegExp = null;
        }
        Object obj = objArr.length < 2 ? Undefined.instance : objArr[1];
        if (!(obj instanceof Function) || (context.getLanguageVersion() >= 200 && (obj instanceof NativeRegExp))) {
            scriptRuntime2 = ScriptRuntime.toString(obj);
            function = null;
        } else {
            function = (Function) obj;
            scriptRuntime2 = null;
        }
        globData.lambda = function;
        globData.repstr = scriptRuntime2;
        globData.dollar = scriptRuntime2 == null ? -1 : scriptRuntime2.indexOf(36);
        globData.charBuf = null;
        globData.leftIndex = 0;
        if (z) {
            NativeRegExp nativeRegExp2 = nativeRegExp;
            regExpImpl = this;
            Object matchOrReplace2 = matchOrReplace(context, scriptable, scriptable2, objArr, regExpImpl, globData, nativeRegExp2);
            if (globData.charBuf == null) {
                if (globData.global || matchOrReplace2 == null || !Boolean.TRUE.equals(matchOrReplace2)) {
                    return globData.str;
                }
                SubString subString = regExpImpl.leftContext;
                replace_glob(globData, context, scriptable, this, subString.index, subString.length);
                globData = globData;
                regExpImpl = this;
            }
        } else {
            regExpImpl = this;
            String str = globData.str;
            int length = str.length();
            int length2 = scriptRuntime.length();
            int i3 = 0;
            int i4 = -1;
            while (true) {
                if (!scriptRuntime.isEmpty()) {
                    indexOf = str.indexOf(scriptRuntime, i3);
                } else if (i4 == -1) {
                    i2 = 0;
                    if (i2 == -1) {
                        regExpImpl.parens = null;
                        regExpImpl.lastParen = null;
                        regExpImpl.leftContext = new SubString(str, 0, i2);
                        regExpImpl.lastMatch = new SubString(str, i2, length2);
                        int i5 = i2 + length2;
                        regExpImpl.rightContext = new SubString(str, i5, (length - i2) - length2);
                        int i6 = i3;
                        GlobData globData2 = globData;
                        regExpImpl2 = this;
                        replace_glob(globData2, context, scriptable, regExpImpl2, i6, i2 - i6);
                        globData = globData2;
                        if (i != 3) {
                            break;
                        }
                        regExpImpl = regExpImpl2;
                        i4 = i2;
                        i3 = i5;
                    } else if (globData.charBuf == null) {
                        return str;
                    }
                } else {
                    indexOf = i3 < length ? i3 + 1 : -1;
                }
                i2 = indexOf;
                if (i2 == -1) {
                }
            }
        }
        regExpImpl2 = regExpImpl;
        SubString subString2 = regExpImpl2.rightContext;
        StringBuilder sb = globData.charBuf;
        String str2 = subString2.str;
        int i7 = subString2.index;
        sb.append((CharSequence) str2, i7, subString2.length + i7);
        return globData.charBuf.toString();
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public Object compileRegExp(Context context, String str, String str2) {
        return NativeRegExp.compileRE(context, str, str2, false);
    }

    public SubString getParenSubString(int i) {
        SubString subString;
        SubString[] subStringArr = this.parens;
        return (subStringArr == null || i >= subStringArr.length || (subString = subStringArr[i]) == null) ? new SubString() : subString;
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public boolean isRegExp(Scriptable scriptable) {
        return scriptable instanceof NativeRegExp;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r3.isRegExp(r6) != false) goto L32;
     */
    @Override // org.mozilla.javascript.RegExpProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object js_split(Context context, Scriptable scriptable, String str, Object[] objArr) {
        long j;
        Object obj;
        RegExpProxy regExpProxy;
        Scriptable scriptable2;
        String str2;
        int i = 0;
        Scriptable newArray = context.newArray(scriptable, 0);
        boolean z = objArr.length > 1 && objArr[1] != Undefined.instance;
        long j2 = 0;
        if (z) {
            long uint32 = ScriptRuntime.toUint32(objArr[1]);
            if (uint32 != 0) {
                if (uint32 <= str.length()) {
                    j = uint32;
                    if (objArr.length < 1 && (obj = objArr[0]) != Undefined.instance) {
                        int[] iArr = new int[1];
                        if (obj instanceof Scriptable) {
                            regExpProxy = ScriptRuntime.getRegExpProxy(context);
                            if (regExpProxy != null) {
                                scriptable2 = (Scriptable) objArr[0];
                            }
                            scriptable2 = null;
                        } else {
                            regExpProxy = null;
                            scriptable2 = null;
                        }
                        if (scriptable2 == null) {
                            str2 = ScriptRuntime.toString(objArr[0]);
                            iArr[0] = str2.length();
                        } else {
                            str2 = null;
                        }
                        int[] iArr2 = {0};
                        boolean[] zArr = {false};
                        String[][] strArr = {null};
                        int languageVersion = context.getLanguageVersion();
                        RegExpProxy regExpProxy2 = regExpProxy;
                        boolean z2 = z;
                        String str3 = str2;
                        Context context2 = context;
                        Scriptable scriptable3 = scriptable;
                        while (true) {
                            int find_split = find_split(context2, scriptable3, str, str3, languageVersion, regExpProxy2, scriptable2, iArr2, iArr, zArr, strArr);
                            if (find_split < 0 || ((z2 && i >= j) || find_split > str.length())) {
                                break;
                            }
                            newArray.put(i, newArray, str.length() == 0 ? str : str.substring(iArr2[0], find_split));
                            i++;
                            if (scriptable2 != null && zArr[0]) {
                                int length = strArr[0].length;
                                int i2 = 0;
                                while (i2 < length) {
                                    int i3 = length;
                                    int i4 = i2;
                                    if (z2 && i >= j) {
                                        break;
                                    }
                                    newArray.put(i, newArray, strArr[0][i4]);
                                    i++;
                                    i2 = i4 + 1;
                                    length = i3;
                                }
                                zArr[0] = false;
                            }
                            int i5 = find_split + iArr[0];
                            iArr2[0] = i5;
                            if (languageVersion < 130 && languageVersion != 0 && !z2 && i5 == str.length()) {
                                break;
                            }
                            context2 = context;
                            scriptable3 = scriptable;
                        }
                    } else {
                        newArray.put(0, newArray, str);
                        return newArray;
                    }
                } else {
                    j2 = str.length() + 1;
                }
            }
            return newArray;
        }
        j = j2;
        if (objArr.length < 1) {
        }
        newArray.put(0, newArray, str);
        return newArray;
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public Scriptable wrapRegExp(Context context, Scriptable scriptable, Object obj) {
        return NativeRegExpInstantiator.withLanguageVersionScopeCompiled(context.getLanguageVersion(), scriptable, (RECompiled) obj);
    }

    @Override // org.mozilla.javascript.RegExpProxy
    public int find_split(Context context, Scriptable scriptable, String str, String str2, Scriptable scriptable2, int[] iArr, int[] iArr2, boolean[] zArr, String[][] strArr) {
        int i;
        int i2;
        int i3 = iArr[0];
        int length = str.length();
        int languageVersion = context.getLanguageVersion();
        NativeRegExp nativeRegExp = (NativeRegExp) scriptable2;
        while (true) {
            int i4 = iArr[0];
            iArr[0] = i3;
            if (!Boolean.TRUE.equals(nativeRegExp.executeRegExp(context, scriptable, this, str, iArr, 0))) {
                iArr[0] = i4;
                iArr2[0] = 1;
                zArr[0] = false;
                return length;
            }
            i = iArr[0];
            iArr[0] = i4;
            zArr[0] = true;
            i2 = this.lastMatch.length;
            iArr2[0] = i2;
            if (i2 != 0 || i != iArr[0]) {
                break;
            }
            if (i != length) {
                i3 = i + 1;
            } else if (languageVersion == 120) {
                iArr2[0] = 1;
            } else {
                i = -1;
            }
        }
        i -= i2;
        SubString[] subStringArr = this.parens;
        int length2 = subStringArr == null ? 0 : subStringArr.length;
        strArr[0] = new String[length2];
        for (int i5 = 0; i5 < length2; i5++) {
            strArr[0][i5] = getParenSubString(i5).toString();
        }
        return i;
    }
}
