package org.mozilla.javascript;

/* loaded from: classes2.dex */
final class NativeMath extends ScriptableObject {
    private static final Double Double32 = Double.valueOf(32.0d);
    private static final double LOG2E = 1.4426950408889634d;
    private static final String MATH_TAG = "Math";
    private static final long serialVersionUID = -8838847185801131569L;

    private NativeMath() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object abs(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        if (number == 0.0d) {
            number = 0.0d;
        } else if (number < 0.0d) {
            number = -number;
        }
        return ScriptRuntime.wrapNumber(number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object acos(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber((Double.isNaN(number) || -1.0d > number || number > 1.0d) ? Double.NaN : Math.acos(number));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object acosh(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return !Double.isNaN(number) ? Double.valueOf(Math.log(Math.sqrt((number * number) - 1.0d) + number)) : ScriptRuntime.NaNobj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object asin(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber((Double.isNaN(number) || -1.0d > number || number > 1.0d) ? Double.NaN : Math.asin(number));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object asinh(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return Double.isInfinite(number) ? Double.valueOf(number) : !Double.isNaN(number) ? number == 0.0d ? 1.0d / number > 0.0d ? ScriptRuntime.zeroObj : ScriptRuntime.negativeZeroObj : Double.valueOf(Math.log(Math.sqrt((number * number) + 1.0d) + number)) : ScriptRuntime.NaNobj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object atan(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.atan(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object atan2(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.atan2(ScriptRuntime.toNumber(objArr, 0), ScriptRuntime.toNumber(objArr, 1)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object atanh(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return (Double.isNaN(number) || -1.0d > number || number > 1.0d) ? ScriptRuntime.NaNobj : number == 0.0d ? 1.0d / number > 0.0d ? ScriptRuntime.zeroObj : ScriptRuntime.negativeZeroObj : Double.valueOf(Math.log((number + 1.0d) / (1.0d - number)) * 0.5d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object cbrt(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.cbrt(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object ceil(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.ceil(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object clz32(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        int i = 0;
        double number = ScriptRuntime.toNumber(objArr, 0);
        if (number == 0.0d || Double.isNaN(number) || Double.isInfinite(number)) {
            return Double32;
        }
        long uint32 = ScriptRuntime.toUint32(number);
        if (uint32 == 0) {
            return Double32;
        }
        if (((-65536) & uint32) != 0) {
            i = 16;
            uint32 >>>= 16;
        }
        if ((65280 & uint32) != 0) {
            i += 8;
            uint32 >>>= 8;
        }
        if ((240 & uint32) != 0) {
            i += 4;
            uint32 >>>= 4;
        }
        if ((12 & uint32) != 0) {
            i += 2;
            uint32 >>>= 2;
        }
        if ((2 & uint32) != 0) {
            i++;
            uint32 >>>= 1;
        }
        if ((uint32 & 1) != 0) {
            i++;
        }
        return Double.valueOf(32 - i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object cos(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber(Double.isInfinite(number) ? Double.NaN : Math.cos(number));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object cosh(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.cosh(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object exp(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        if (number != Double.POSITIVE_INFINITY) {
            number = number == Double.NEGATIVE_INFINITY ? 0.0d : Math.exp(number);
        }
        return ScriptRuntime.wrapNumber(number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object expm1(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.expm1(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object floor(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.floor(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object fround(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber((float) ScriptRuntime.toNumber(objArr, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object hypot(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double d = 0.0d;
        if (objArr == null) {
            return Double.valueOf(0.0d);
        }
        boolean z = false;
        boolean z2 = false;
        for (Object obj : objArr) {
            double number = ScriptRuntime.toNumber(obj);
            if (Double.isNaN(number)) {
                z2 = true;
            } else if (Double.isInfinite(number)) {
                z = true;
            } else {
                d = (number * number) + d;
            }
        }
        return z ? Double.valueOf(Double.POSITIVE_INFINITY) : z2 ? Double.valueOf(Double.NaN) : Double.valueOf(Math.sqrt(d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object imul(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        return ScriptRuntime.wrapNumber(ScriptRuntime.toInt32(objArr, 1) * ScriptRuntime.toInt32(objArr, 0));
    }

    public static void init(Scriptable scriptable, boolean z) {
        NativeMath nativeMath = new NativeMath();
        nativeMath.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        nativeMath.setParentScope(scriptable);
        final int i = 7;
        nativeMath.defineProperty("toSource", MATH_TAG, 7);
        final int i2 = 0;
        nativeMath.defineProperty(scriptable, "abs", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i2) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i3 = 2;
        nativeMath.defineProperty(scriptable, "acos", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i3) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i4 = 14;
        nativeMath.defineProperty(scriptable, "acosh", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i4) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i5 = 20;
        nativeMath.defineProperty(scriptable, "asin", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i5) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i6 = 21;
        nativeMath.defineProperty(scriptable, "asinh", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i6) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i7 = 23;
        nativeMath.defineProperty(scriptable, "atan", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i7) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i8 = 24;
        nativeMath.defineProperty(scriptable, "atanh", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i8) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i9 = 25;
        nativeMath.defineProperty(scriptable, "atan2", 2, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i9) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i10 = 26;
        nativeMath.defineProperty(scriptable, "cbrt", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i10) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i11 = 27;
        nativeMath.defineProperty(scriptable, "ceil", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i11) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i12 = 11;
        nativeMath.defineProperty(scriptable, "clz32", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i12) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i13 = 22;
        nativeMath.defineProperty(scriptable, "cos", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i13) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i14 = 28;
        nativeMath.defineProperty(scriptable, "cosh", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i14) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i15 = 29;
        nativeMath.defineProperty(scriptable, "exp", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i15) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty(scriptable, "expm1", 1, new Callable() { // from class: org.mozilla.javascript.zPXxhLAj
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object expm1;
                Object floor;
                Object fround;
                Object hypot;
                Object imul;
                switch (i2) {
                    case 0:
                        expm1 = NativeMath.expm1(context, scriptable2, scriptable3, objArr);
                        return expm1;
                    case 1:
                        floor = NativeMath.floor(context, scriptable2, scriptable3, objArr);
                        return floor;
                    case 2:
                        fround = NativeMath.fround(context, scriptable2, scriptable3, objArr);
                        return fround;
                    case 3:
                        hypot = NativeMath.hypot(context, scriptable2, scriptable3, objArr);
                        return hypot;
                    default:
                        imul = NativeMath.imul(context, scriptable2, scriptable3, objArr);
                        return imul;
                }
            }
        }, 2, 3);
        final int i16 = 1;
        nativeMath.defineProperty(scriptable, "floor", 1, new Callable() { // from class: org.mozilla.javascript.zPXxhLAj
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object expm1;
                Object floor;
                Object fround;
                Object hypot;
                Object imul;
                switch (i16) {
                    case 0:
                        expm1 = NativeMath.expm1(context, scriptable2, scriptable3, objArr);
                        return expm1;
                    case 1:
                        floor = NativeMath.floor(context, scriptable2, scriptable3, objArr);
                        return floor;
                    case 2:
                        fround = NativeMath.fround(context, scriptable2, scriptable3, objArr);
                        return fround;
                    case 3:
                        hypot = NativeMath.hypot(context, scriptable2, scriptable3, objArr);
                        return hypot;
                    default:
                        imul = NativeMath.imul(context, scriptable2, scriptable3, objArr);
                        return imul;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty(scriptable, "fround", 1, new Callable() { // from class: org.mozilla.javascript.zPXxhLAj
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object expm1;
                Object floor;
                Object fround;
                Object hypot;
                Object imul;
                switch (i3) {
                    case 0:
                        expm1 = NativeMath.expm1(context, scriptable2, scriptable3, objArr);
                        return expm1;
                    case 1:
                        floor = NativeMath.floor(context, scriptable2, scriptable3, objArr);
                        return floor;
                    case 2:
                        fround = NativeMath.fround(context, scriptable2, scriptable3, objArr);
                        return fround;
                    case 3:
                        hypot = NativeMath.hypot(context, scriptable2, scriptable3, objArr);
                        return hypot;
                    default:
                        imul = NativeMath.imul(context, scriptable2, scriptable3, objArr);
                        return imul;
                }
            }
        }, 2, 3);
        final int i17 = 3;
        nativeMath.defineProperty(scriptable, "hypot", 2, new Callable() { // from class: org.mozilla.javascript.zPXxhLAj
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object expm1;
                Object floor;
                Object fround;
                Object hypot;
                Object imul;
                switch (i17) {
                    case 0:
                        expm1 = NativeMath.expm1(context, scriptable2, scriptable3, objArr);
                        return expm1;
                    case 1:
                        floor = NativeMath.floor(context, scriptable2, scriptable3, objArr);
                        return floor;
                    case 2:
                        fround = NativeMath.fround(context, scriptable2, scriptable3, objArr);
                        return fround;
                    case 3:
                        hypot = NativeMath.hypot(context, scriptable2, scriptable3, objArr);
                        return hypot;
                    default:
                        imul = NativeMath.imul(context, scriptable2, scriptable3, objArr);
                        return imul;
                }
            }
        }, 2, 3);
        final int i18 = 4;
        nativeMath.defineProperty(scriptable, "imul", 2, new Callable() { // from class: org.mozilla.javascript.zPXxhLAj
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object expm1;
                Object floor;
                Object fround;
                Object hypot;
                Object imul;
                switch (i18) {
                    case 0:
                        expm1 = NativeMath.expm1(context, scriptable2, scriptable3, objArr);
                        return expm1;
                    case 1:
                        floor = NativeMath.floor(context, scriptable2, scriptable3, objArr);
                        return floor;
                    case 2:
                        fround = NativeMath.fround(context, scriptable2, scriptable3, objArr);
                        return fround;
                    case 3:
                        hypot = NativeMath.hypot(context, scriptable2, scriptable3, objArr);
                        return hypot;
                    default:
                        imul = NativeMath.imul(context, scriptable2, scriptable3, objArr);
                        return imul;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty(scriptable, "log", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i16) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty(scriptable, "log1p", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i17) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty(scriptable, "log10", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i18) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i19 = 5;
        nativeMath.defineProperty(scriptable, "log2", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i19) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i20 = 6;
        nativeMath.defineProperty(scriptable, "max", 2, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i20) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty(scriptable, "min", 2, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i21 = 8;
        nativeMath.defineProperty(scriptable, "pow", 2, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i21) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i22 = 9;
        nativeMath.defineProperty(scriptable, "random", 0, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i22) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i23 = 10;
        nativeMath.defineProperty(scriptable, "round", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i23) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i24 = 12;
        nativeMath.defineProperty(scriptable, "sign", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i24) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i25 = 13;
        nativeMath.defineProperty(scriptable, "sin", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i25) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i26 = 15;
        nativeMath.defineProperty(scriptable, "sinh", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i26) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i27 = 16;
        nativeMath.defineProperty(scriptable, "sqrt", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i27) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i28 = 17;
        nativeMath.defineProperty(scriptable, "tan", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i28) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i29 = 18;
        nativeMath.defineProperty(scriptable, "tanh", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i29) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        final int i30 = 19;
        nativeMath.defineProperty(scriptable, "trunc", 1, new Callable() { // from class: org.mozilla.javascript.V1u4irID
            @Override // org.mozilla.javascript.Callable
            public final Object call(Context context, Scriptable scriptable2, Scriptable scriptable3, Object[] objArr) {
                Object abs;
                Object log;
                Object acos;
                Object log1p;
                Object log10;
                Object log2;
                Object max;
                Object min;
                Object pow;
                Object random;
                Object round;
                Object clz32;
                Object sign;
                Object sin;
                Object acosh;
                Object sinh;
                Object sqrt;
                Object tan;
                Object tanh;
                Object trunc;
                Object asin;
                Object asinh;
                Object cos;
                Object atan;
                Object atanh;
                Object atan2;
                Object cbrt;
                Object ceil;
                Object cosh;
                Object exp;
                switch (i30) {
                    case 0:
                        abs = NativeMath.abs(context, scriptable2, scriptable3, objArr);
                        return abs;
                    case 1:
                        log = NativeMath.log(context, scriptable2, scriptable3, objArr);
                        return log;
                    case 2:
                        acos = NativeMath.acos(context, scriptable2, scriptable3, objArr);
                        return acos;
                    case 3:
                        log1p = NativeMath.log1p(context, scriptable2, scriptable3, objArr);
                        return log1p;
                    case 4:
                        log10 = NativeMath.log10(context, scriptable2, scriptable3, objArr);
                        return log10;
                    case 5:
                        log2 = NativeMath.log2(context, scriptable2, scriptable3, objArr);
                        return log2;
                    case 6:
                        max = NativeMath.max(context, scriptable2, scriptable3, objArr);
                        return max;
                    case 7:
                        min = NativeMath.min(context, scriptable2, scriptable3, objArr);
                        return min;
                    case 8:
                        pow = NativeMath.pow(context, scriptable2, scriptable3, objArr);
                        return pow;
                    case 9:
                        random = NativeMath.random(context, scriptable2, scriptable3, objArr);
                        return random;
                    case 10:
                        round = NativeMath.round(context, scriptable2, scriptable3, objArr);
                        return round;
                    case 11:
                        clz32 = NativeMath.clz32(context, scriptable2, scriptable3, objArr);
                        return clz32;
                    case 12:
                        sign = NativeMath.sign(context, scriptable2, scriptable3, objArr);
                        return sign;
                    case 13:
                        sin = NativeMath.sin(context, scriptable2, scriptable3, objArr);
                        return sin;
                    case 14:
                        acosh = NativeMath.acosh(context, scriptable2, scriptable3, objArr);
                        return acosh;
                    case 15:
                        sinh = NativeMath.sinh(context, scriptable2, scriptable3, objArr);
                        return sinh;
                    case 16:
                        sqrt = NativeMath.sqrt(context, scriptable2, scriptable3, objArr);
                        return sqrt;
                    case 17:
                        tan = NativeMath.tan(context, scriptable2, scriptable3, objArr);
                        return tan;
                    case 18:
                        tanh = NativeMath.tanh(context, scriptable2, scriptable3, objArr);
                        return tanh;
                    case 19:
                        trunc = NativeMath.trunc(context, scriptable2, scriptable3, objArr);
                        return trunc;
                    case 20:
                        asin = NativeMath.asin(context, scriptable2, scriptable3, objArr);
                        return asin;
                    case 21:
                        asinh = NativeMath.asinh(context, scriptable2, scriptable3, objArr);
                        return asinh;
                    case 22:
                        cos = NativeMath.cos(context, scriptable2, scriptable3, objArr);
                        return cos;
                    case 23:
                        atan = NativeMath.atan(context, scriptable2, scriptable3, objArr);
                        return atan;
                    case 24:
                        atanh = NativeMath.atanh(context, scriptable2, scriptable3, objArr);
                        return atanh;
                    case 25:
                        atan2 = NativeMath.atan2(context, scriptable2, scriptable3, objArr);
                        return atan2;
                    case 26:
                        cbrt = NativeMath.cbrt(context, scriptable2, scriptable3, objArr);
                        return cbrt;
                    case 27:
                        ceil = NativeMath.ceil(context, scriptable2, scriptable3, objArr);
                        return ceil;
                    case 28:
                        cosh = NativeMath.cosh(context, scriptable2, scriptable3, objArr);
                        return cosh;
                    default:
                        exp = NativeMath.exp(context, scriptable2, scriptable3, objArr);
                        return exp;
                }
            }
        }, 2, 3);
        nativeMath.defineProperty("E", Double.valueOf(2.718281828459045d), 7);
        nativeMath.defineProperty("PI", Double.valueOf(3.141592653589793d), 7);
        nativeMath.defineProperty("LN10", Double.valueOf(2.302585092994046d), 7);
        nativeMath.defineProperty("LN2", Double.valueOf(0.6931471805599453d), 7);
        nativeMath.defineProperty("LOG2E", Double.valueOf(LOG2E), 7);
        nativeMath.defineProperty("LOG10E", Double.valueOf(0.4342944819032518d), 7);
        nativeMath.defineProperty("SQRT1_2", Double.valueOf(0.7071067811865476d), 7);
        nativeMath.defineProperty("SQRT2", Double.valueOf(1.4142135623730951d), 7);
        nativeMath.defineProperty(SymbolKey.TO_STRING_TAG, MATH_TAG, 3);
        ScriptableObject.defineProperty(scriptable, MATH_TAG, nativeMath, 2);
        if (z) {
            nativeMath.sealObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object log(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber(number < 0.0d ? Double.NaN : Math.log(number));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object log10(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.log10(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object log1p(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.log1p(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object log2(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber(number < 0.0d ? Double.NaN : Math.log(number) * LOG2E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object max(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double d = Double.NEGATIVE_INFINITY;
        for (int i = 0; i != objArr.length; i++) {
            d = Math.max(d, ScriptRuntime.toNumber(objArr[i]));
        }
        return ScriptRuntime.wrapNumber(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object min(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double d = Double.POSITIVE_INFINITY;
        for (int i = 0; i != objArr.length; i++) {
            d = Math.min(d, ScriptRuntime.toNumber(objArr[i]));
        }
        return ScriptRuntime.wrapNumber(d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (r3 > 0.0d) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006d, code lost:
    
        if (r1 < 1.0d) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0087, code lost:
    
        if (r1 < 1.0d) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008e, code lost:
    
        if (r3 > 0.0d) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a5, code lost:
    
        if (r3 > 0.0d) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object pow(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        double number2 = ScriptRuntime.toNumber(objArr, 1);
        if (!Double.isNaN(number2)) {
            double d = 0.0d;
            if (number2 == 0.0d) {
                number2 = 1.0d;
            } else {
                double d2 = -0.0d;
                if (number == 0.0d) {
                    if (1.0d / number <= 0.0d) {
                        long j = (long) number2;
                        if (j == number2 && (j & 1) != 0) {
                            if (number2 <= 0.0d) {
                                d2 = Double.NEGATIVE_INFINITY;
                            }
                            number2 = d2;
                        } else if (number2 <= 0.0d) {
                            d = Double.POSITIVE_INFINITY;
                        }
                    }
                    number2 = d;
                } else {
                    double pow = Math.pow(number, number2);
                    if (Double.isNaN(pow)) {
                        if (number2 == Double.POSITIVE_INFINITY) {
                            if (number >= -1.0d && 1.0d >= number) {
                                if (-1.0d < number) {
                                }
                            }
                            number2 = Double.POSITIVE_INFINITY;
                        } else if (number2 == Double.NEGATIVE_INFINITY) {
                            if (number >= -1.0d && 1.0d >= number) {
                                if (-1.0d < number) {
                                }
                            }
                            number2 = d;
                        } else if (number != Double.POSITIVE_INFINITY) {
                            if (number == Double.NEGATIVE_INFINITY) {
                                long j2 = (long) number2;
                                if (j2 == number2 && (j2 & 1) != 0) {
                                    if (number2 > 0.0d) {
                                        number2 = Double.NEGATIVE_INFINITY;
                                    }
                                    number2 = d2;
                                }
                            }
                        }
                    }
                    number2 = pow;
                }
            }
        }
        return ScriptRuntime.wrapNumber(number2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object random(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.random());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object round(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        if (!Double.isNaN(number) && !Double.isInfinite(number)) {
            long round = Math.round(number);
            if (round != 0) {
                number = round;
            } else if (number < 0.0d) {
                number = ScriptRuntime.negativeZero;
            } else if (number != 0.0d) {
                number = 0.0d;
            }
        }
        return ScriptRuntime.wrapNumber(number);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object sign(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return !Double.isNaN(number) ? number == 0.0d ? 1.0d / number > 0.0d ? ScriptRuntime.zeroObj : ScriptRuntime.negativeZeroObj : Double.valueOf(Math.signum(number)) : ScriptRuntime.NaNobj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object sin(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber(Double.isInfinite(number) ? Double.NaN : Math.sin(number));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object sinh(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.sinh(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object sqrt(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.sqrt(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object tan(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.tan(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object tanh(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        return ScriptRuntime.wrapNumber(Math.tanh(ScriptRuntime.toNumber(objArr, 0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object trunc(Context context, Scriptable scriptable, Scriptable scriptable2, Object[] objArr) {
        double number = ScriptRuntime.toNumber(objArr, 0);
        return ScriptRuntime.wrapNumber(number < 0.0d ? Math.ceil(number) : Math.floor(number));
    }

    @Override // org.mozilla.javascript.ScriptableObject, org.mozilla.javascript.Scriptable
    public String getClassName() {
        return MATH_TAG;
    }
}
