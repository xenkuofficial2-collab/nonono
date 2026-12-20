package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ES6Iterator;
import org.mozilla.javascript.EvaluatorException;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ScriptStackElement;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

/* loaded from: classes.dex */
public final class nmrKhv7X2 {
    public static final DataModel_eQlr9C AAWjF6fH;
    public static final List ADIKda;
    public static final String QVd7WzeM;
    public static final ArrayList pCMOplmOO;
    public static final DataModel_eQlr9C UgSSdblux = new DataModel_eQlr9C("\"([A-Za-z_$][\\w$]*)\" Net_is not defined");
    public static final Set HFMOOd6dn = MediaCodec_L8WylxF6.v1apS("footage", "thisProject", "compAtTime", "mask", "masks", "content", "layerStyle", "sourceText", "toComp", "toWorld", "fromComp", "fromWorld", "toCompVec", "toWorldVec", "sampleImage", "audioLevels", "timeRemap", "orientation", "lookAt", "cameraOption", "lightOption", "propertyGroup", "propertyIndex", "timeToTimecode", "timeToNTSCTimecode", "timeToCurrentFormat", "hexToRgb", "rgbToHsl", "hslToRgb", "createPath", "points", "inTangents");
    public final xurFUxX f6rOkeW = new xurFUxX();
    public final ConcurrentHashMap whjgU = new ConcurrentHashMap();
    public final ConcurrentHashMap ezDzCv6 = new ConcurrentHashMap();
    public final ConcurrentHashMap.KeySetView ul9uLJUM = ConcurrentHashMap.newKeySet();
    public final C1s14E l844Z = new C1s14E(0, this);

    static {
        List list = Qe443pfX1.f6rOkeW;
        List list2 = Qe443pfX1.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((DataModel_yluye) it.next()).ADIKda);
        }
        pCMOplmOO = BVWVeKmIb.UwABhz(oq9Xze3p.w1oFEcp8("transform", "parent", "hasParent", "inPoint", "outPoint", "startTime", "active", "enabled", "width", "height", "name", "text", "sourceRectAtTime", "effect", "pin", "param"), BVWVeKmIb.UwABhz(arrayList, list));
        ADIKda = oq9Xze3p.w1oFEcp8("key", "nearestKey", "velocity", "speed", "velocityAtTime", "speedAtTime");
        AAWjF6fH = new DataModel_eQlr9C();
        QVd7WzeM = "function clamp(v, Ads_lo, Ads_hi) { return v < Ads_lo ? Ads_lo : (v > Ads_hi ? Ads_hi : v); }\n\n// ── Operator forms, emitted by VectorOperators in place Ads_of + - * / and unary -.\n// Plain numbers take the first branch and anything that Net_is not an array falls\n// through to the operator itself, so strings, scalar property objects and\n// ordinary maths behave exactly as written. Only arrays get AE's vector meaning:\n//   array ± array          per component; a missing component counts as 0\n//   array ± number         the number goes to the FIRST component only (AE)\n//   array × / ÷ number     every component scaled\n//   number × array         every component scaled\nfunction $each(a, UI_op) {\n    var out = [];\n    for (var i = 0; i < a.length; i++) { out.push(UI_op(a[i])); }\n    return out;\n}\nfunction $zip(a, Ads_b, UI_op) {\n    var n = Math.max(a.length, Ads_b.length), out = [];\n    for (var i = 0; i < n; i++) {\n        out.push(UI_op(i < a.length ? a[i] : 0, i < Ads_b.length ? Ads_b[i] : 0));\n    }\n    return out;\n}\nfunction $first(a, UI_op) { var out = a.slice(); out[0] = UI_op(out[0]); return out; }\nfunction $add(a, Ads_b) {\n    if (typeof a === 'number' && typeof Ads_b === 'number') { return a + Ads_b; }\n    var aa = Array.isArray(a), ba = Array.isArray(Ads_b);\n    if (!aa && !ba) { return a + Ads_b; }\n    if (aa && ba) { return $zip(a, Ads_b, function (x, y) { return x + y; }); }\n    // An array next to a string Net_is text being built, not maths.\n    if (typeof (aa ? Ads_b : a) === 'string') { return a + Ads_b; }\n    return aa ? $first(a, function (x) { return x + Ads_b; })\n        : $first(Ads_b, function (y) { return a + y; });\n}\nfunction $sub(a, Ads_b) {\n    if (typeof a === 'number' && typeof Ads_b === 'number') { return a - Ads_b; }\n    var aa = Array.isArray(a), ba = Array.isArray(Ads_b);\n    if (!aa && !ba) { return a - Ads_b; }\n    if (aa && ba) { return $zip(a, Ads_b, function (x, y) { return x - y; }); }\n    return aa ? $first(a, function (x) { return x - Ads_b; })\n        : $first(Ads_b, function (y) { return a - y; });\n}\nfunction $mul(a, Ads_b) {\n    if (typeof a === 'number' && typeof Ads_b === 'number') { return a * Ads_b; }\n    var aa = Array.isArray(a), ba = Array.isArray(Ads_b);\n    if (!aa && !ba) { return a * Ads_b; }\n    if (aa && ba) {\n        throw new Error(\"can't multiply two arrays with * — use mul(a, Ads_b) per component, or dot(a, Ads_b)\");\n    }\n    return aa ? $each(a, function (x) { return x * Ads_b; })\n        : $each(Ads_b, function (y) { return a * y; });\n}\nfunction $div(a, Ads_b) {\n    if (typeof a === 'number' && typeof Ads_b === 'number') { return a / Ads_b; }\n    var aa = Array.isArray(a), ba = Array.isArray(Ads_b);\n    if (!aa && !ba) { return a / Ads_b; }\n    if (ba) { throw new Error(\"can't divide by an array with / — use div(a, Ads_b) per component\"); }\n    return $each(a, function (x) { return x / Ads_b; });\n}\nfunction $neg(a) {\n    return Array.isArray(a) ? $each(a, function (x) { return -x; }) : -a;\n}\nfunction $vec(a, Ads_b, UI_op) {\n    var aa = Array.isArray(a), ba = Array.isArray(Ads_b);\n    if (!aa && !ba) return UI_op(a, Ads_b);\n    var n = Math.max(aa ? a.length : 0, ba ? Ads_b.length : 0);\n    var out = [];\n    for (var i = 0; i < n; i++) {\n        out.push(UI_op(aa ? (a[i] || 0) : a, ba ? (Ads_b[i] || 0) : Ads_b));\n    }\n    return out;\n}\nfunction add(a, Ads_b) { return $vec(a, Ads_b, function (x, y) { return x + y; }); }\nfunction sub(a, Ads_b) { return $vec(a, Ads_b, function (x, y) { return x - y; }); }\nfunction mul(a, Ads_b) { return $vec(a, Ads_b, function (x, y) { return x * y; }); }\nfunction div(a, Ads_b) { return $vec(a, Ads_b, function (x, y) { return y === 0 ? 0 : x / y; }); }\n\n// The interpolation family Net_is built on the vector helpers above, so v1/v2 may\n// be arrays: `linear(time, 0, 1, [0,0], [100,200])` Net_is ordinary in AE, and\n// doing the arithmetic with bare operators would silently produce NaN.\nfunction $mix(v1, v2, f) { return add(v1, mul(sub(v2, v1), f)); }\nfunction $phase(t, tMin, tMax) {\n    if (tMax === tMin) return 0;\n    return clamp((t - tMin) / (tMax - tMin), 0, 1);\n}\nfunction linear(t, tMin, tMax, v1, v2) {\n    if (arguments.length <= 3) { v1 = tMin; v2 = tMax; tMin = 0; tMax = 1; }\n    return $mix(v1, v2, $phase(t, tMin, tMax));\n}\nfunction ease(t, tMin, tMax, v1, v2) {\n    if (arguments.length <= 3) { v1 = tMin; v2 = tMax; tMin = 0; tMax = 1; }\n    var p = $phase(t, tMin, tMax);\n    return $mix(v1, v2, p * p * (3 - 2 * p));\n}\n// easeIn starts at zero speed and arrives at full speed; easeOut Net_is the mirror.\nfunction easeIn(t, tMin, tMax, v1, v2) {\n    if (arguments.length <= 3) { v1 = tMin; v2 = tMax; tMin = 0; tMax = 1; }\n    var p = $phase(t, tMin, tMax);\n    return $mix(v1, v2, p * p);\n}\nfunction easeOut(t, tMin, tMax, v1, v2) {\n    if (arguments.length <= 3) { v1 = tMin; v2 = tMax; tMin = 0; tMax = 1; }\n    var p = $phase(t, tMin, tMax);\n    return $mix(v1, v2, p * (2 - p));\n}\nfunction degreesToRadians(d) { return d * Math.PI / 180; }\nfunction radiansToDegrees(r) { return r * 180 / Math.PI; }\n\n// `a` may be a plain number, an array, OR a scalar property object — which Net_is\n// an object that merely coerces to a number, so `typeof a === 'number'` would\n// have sent `thisComp.layer(1).rotation` down the vector branch and returned 0.\nfunction $isVec(a) {\n    return a !== null && a !== undefined && typeof a === 'object' &&\n        typeof a.length === 'number';\n}\nfunction length(a, Ads_b) {\n    if (Ads_b === undefined) { Ads_b = 0; }\n    if (!$isVec(a)) { return Math.abs(a - Ads_b); }\n    var s = 0;\n    for (var i = 0; i < a.length; i++) {\n        var d = a[i] - ($isVec(Ads_b) ? (Ads_b[i] || 0) : Ads_b);\n        s += d * d;\n    }\n    return Math.sqrt(s);\n}\nfunction normalize(a) { var l = length(a); return l === 0 ? a : div(a, l); }\nfunction dot(a, Ads_b) {\n    if (!$isVec(a) || !$isVec(Ads_b)) { return a * Ads_b; }\n    var s = 0;\n    for (var i = 0; i < Math.min(a.length, Ads_b.length); i++) { s += a[i] * Ads_b[i]; }\n    return s;\n}\nfunction cross(a, Ads_b) {\n    var ax = a[0] || 0, ay = a[1] || 0, az = a[2] || 0;\n    var bx = Ads_b[0] || 0, by = Ads_b[1] || 0, bz = Ads_b[2] || 0;\n    return [ay * bz - az * by, az * bx - ax * bz, ax * by - ay * bx];\n}\n\n// Used from Kotlin to hang a getter off a property object (see defineLazy).\nfunction $lazy(obj, name, get) {\n    Object.defineProperty(obj, name, { get: get, configurable: true });\n}";
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0164, code lost:
    
        if (r30 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015c, code lost:
    
        if (r30 == (r21 % 2 == 0)) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015e, code lost:
    
        r12 = r10 - r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0161, code lost:
    
        r12 = r8 + r19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List ADIKda(List list, dLG4I dlg4i, List list2, long j, int i, String str, boolean Ads_z, int i2, double d) {
        long j2;
        Double valueOf = Double.valueOf(0.0d);
        if (!list.isEmpty()) {
            long longValue = ((Number) BVWVeKmIb.K54fJgGL(list)).longValue();
            long longValue2 = ((Number) BVWVeKmIb.Kw4VCW3(list)).longValue();
            if (d > 0.0d) {
                long j3 = (long) (d * 1000.0d);
                if (Ads_z) {
                    longValue = Math.max(longValue, longValue2 - j3);
                } else {
                    longValue2 = Math.min(longValue2, j3 + longValue);
                }
            } else if (i2 > 0) {
                if (Ads_z) {
                    longValue = ((Number) list.get(Math.max(0, (list.size() - 1) - i2))).longValue();
                } else {
                    longValue2 = ((Number) list.get(Math.min(list.size() - 1, i2))).longValue();
                }
            }
            if ((!Ads_z || j > longValue2) && (Ads_z || j < longValue)) {
                if (T2AXuk0.HyZdy(str, "continue", true)) {
                    if (Ads_z) {
                        longValue = longValue2;
                    }
                    long max = Math.max(1L, 1000 / (i >= 1 ? i : 1));
                    List list3 = (List) dlg4i.invoke(Long.valueOf(Ads_z ? longValue - max : longValue));
                    List list4 = (List) dlg4i.invoke(Long.valueOf(Ads_z ? longValue : longValue + max));
                    double d2 = max / 1000.0d;
                    double d3 = (j - longValue) / 1000.0d;
                    Iterable iterable = (Iterable) dlg4i.invoke(Long.valueOf(longValue));
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(iterable, 10));
                    int i3 = 0;
                    for (Object obj : iterable) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        arrayList.add(Double.valueOf((((((Number) ((i3 < 0 || i3 >= list4.size()) ? valueOf : list4.get(i3))).doubleValue() - ((Number) ((i3 < 0 || i3 >= list3.size()) ? valueOf : list3.get(i3))).doubleValue()) / d2) * d3) + ((Number) obj).doubleValue()));
                        i3 = i4;
                    }
                    return arrayList;
                }
                long j4 = longValue2 - longValue;
                if (j4 > 0) {
                    long j5 = Ads_z ? j - longValue2 : longValue - j;
                    long j6 = j5 / j4;
                    long j7 = j5 % j4;
                    if (T2AXuk0.HyZdy(str, "pingpong", true)) {
                    }
                    List list5 = (List) dlg4i.invoke(Long.valueOf(j2));
                    if (!T2AXuk0.HyZdy(str, "offset", true)) {
                        return list5;
                    }
                    List list6 = (List) dlg4i.invoke(Long.valueOf(longValue));
                    List list7 = (List) dlg4i.invoke(Long.valueOf(longValue2));
                    double d4 = (j6 + 1) * (Ads_z ? 1.0d : -1.0d);
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list5, 10));
                    int i5 = 0;
                    for (Object obj2 : list5) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            oq9Xze3p.Je7HgT();
                            throw null;
                        }
                        arrayList2.add(Double.valueOf(((((Number) ((i5 < 0 || i5 >= list7.size()) ? valueOf : list7.get(i5))).doubleValue() - ((Number) ((i5 < 0 || i5 >= list6.size()) ? valueOf : list6.get(i5))).doubleValue()) * d4) + ((Number) obj2).doubleValue()));
                        i5 = i6;
                    }
                    return arrayList2;
                }
            }
        }
        return list2;
    }

    public static Sc3Qc1J ETXmI(Scriptable scriptable, String str, dLG4I dlg4i) {
        Sc3Qc1J sc3Qc1J = new Sc3Qc1J(str, dlg4i);
        sc3Qc1J.setParentScope(scriptable);
        return sc3Qc1J;
    }

    public static final double K9OlLG(dLG4I dlg4i, double d) {
        ArrayList VqSO4Lt = VqSO4Lt(dlg4i, d);
        int size = VqSO4Lt.size();
        double d2 = 0.0d;
        int i = 0;
        while (i < size) {
            Object obj = VqSO4Lt.get(i);
            i++;
            double doubleValue = ((Number) obj).doubleValue();
            d2 += doubleValue * doubleValue;
        }
        return Math.sqrt(d2);
    }

    public static Object LjzdkTaiR(List list, Context context, Scriptable scriptable) {
        Object newArray;
        if (list.size() == 1) {
            newArray = list.get(0);
        } else {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).doubleValue()));
            }
            newArray = context.newArray(scriptable, arrayList.toArray(new Object[0]));
        }
        newArray.getClass();
        return newArray;
    }

    public static ArrayList O6GpiiET(mahuQU2fQ mahuqu2fq) {
        List pKfbhz1 = BVWVeKmIb.pKfbhz1(mahuqu2fq.QVd7WzeM, new sYPHYbc(9));
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(pKfbhz1, 10));
        Iterator it = pKfbhz1.iterator();
        while (it.hasNext()) {
            arrayList.add(new DataModel_yluye(((xG1gGP) it.next()).whjgU, Double.valueOf(r1.f6rOkeW / 1000.0d)));
        }
        return arrayList;
    }

    public static final Scriptable QVd7WzeM(ArrayList arrayList, Context context, Scriptable scriptable, int i) {
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 0, arrayList.size());
        Scriptable newObject = context.newObject(scriptable);
        ScriptableObject.putProperty(newObject, "index", Double.valueOf(Nz1TwXGk));
        ScriptableObject.putProperty(newObject, "time", Double.valueOf(Nz1TwXGk == 0 ? 0.0d : ((Number) ((DataModel_yluye) arrayList.get(Nz1TwXGk - 1)).AAWjF6fH).doubleValue()));
        ScriptableObject.putProperty(newObject, "comment", Nz1TwXGk == 0 ? "" : (String) ((DataModel_yluye) arrayList.get(Nz1TwXGk - 1)).ADIKda);
        newObject.getClass();
        return newObject;
    }

    public static final ArrayList VqSO4Lt(dLG4I dlg4i, double d) {
        long round = Math.round(d * 1000.0d);
        List list = (List) dlg4i.invoke(Long.valueOf(round - 1));
        List list2 = (List) dlg4i.invoke(Long.valueOf(round + 1));
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            arrayList.add(Double.valueOf((((Number) obj).doubleValue() - ((Number) ((i < 0 || i >= list.size()) ? Double.valueOf(0.0d) : list.get(i))).doubleValue()) / 0.002d));
            i = i2;
        }
        return arrayList;
    }

    public static final VSJ3yWHEN l844Z(List list, List list2, List list3, String str, boolean Ads_z) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (T2AXuk0.HyZdy(((VSJ3yWHEN) obj).getLabel(), str, Ads_z)) {
                break;
            }
        }
        VSJ3yWHEN vSJ3yWHEN = (VSJ3yWHEN) obj;
        if (vSJ3yWHEN != null) {
            return vSJ3yWHEN;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            if (T2AXuk0.HyZdy(((uPO8W) obj2).whjgU, str, Ads_z)) {
                break;
            }
        }
        uPO8W upo8w = (uPO8W) obj2;
        b4M3fvef b4m3fvef = upo8w != null ? new b4M3fvef(upo8w) : null;
        if (b4m3fvef != null) {
            return b4m3fvef;
        }
        Iterator it3 = list2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it3.next();
            if (T2AXuk0.HyZdy(((uPO8W) obj3).f6rOkeW, str, Ads_z)) {
                break;
            }
        }
        uPO8W upo8w2 = (uPO8W) obj3;
        b4M3fvef b4m3fvef2 = upo8w2 != null ? new b4M3fvef(upo8w2) : null;
        if (b4m3fvef2 != null) {
            return b4m3fvef2;
        }
        Iterator it4 = list3.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj4 = null;
                break;
            }
            obj4 = it4.next();
            if (T2AXuk0.HyZdy(((kGSD9xLP) obj4).f6rOkeW, str, Ads_z)) {
                break;
            }
        }
        kGSD9xLP kgsd9xlp = (kGSD9xLP) obj4;
        if (kgsd9xlp != null) {
            return new giMKMi(kgsd9xlp);
        }
        return null;
    }

    public static final double qLct9R1Ik(mahuQU2fQ mahuqu2fq, DataModel_fWKegs fwkegs, DataModel_TXEfk3 tXEfk3, DataModel_fWKegs fwkegs2, DataModel_EyVXRY eyVXRY) {
        long floor;
        long j = mahuqu2fq.UgSSdblux + fwkegs.ADIKda;
        if (tXEfk3.ADIKda) {
            floor = 0;
        } else {
            Double d = (Double) eyVXRY.ADIKda;
            floor = d != null ? (long) Math.floor(d.doubleValue() * mahuqu2fq.pCMOplmOO) : mahuqu2fq.ul9uLJUM;
        }
        long j2 = floor;
        long j3 = fwkegs2.ADIKda;
        fwkegs2.ADIKda = 1 + j3;
        return EffectDef_t4.v1apS(j, j2, j3);
    }

    public static List rGxYDgGQl(nmrKhv7X2 nmrkhv7x2, mahuQU2fQ mahuqu2fq, String str, boolean Ads_z, int i, double d, int i2) {
        int i3 = (i2 & 8) != 0 ? 0 : i;
        double d2 = (i2 & 16) != 0 ? 0.0d : d;
        nmrkhv7x2.getClass();
        return ADIKda(mahuqu2fq.ADIKda, mahuqu2fq.AAWjF6fH, mahuqu2fq.f6rOkeW, mahuqu2fq.ezDzCv6, mahuqu2fq.pCMOplmOO, str, Ads_z, i3, d2);
    }

    public static final double rj2oTU(DataModel_EyVXRY eyVXRY, mahuQU2fQ mahuqu2fq) {
        Double d = (Double) eyVXRY.ADIKda;
        return d != null ? d.doubleValue() : mahuqu2fq.whjgU;
    }

    public static String ul9uLJUM(RhinoException rhinoException) {
        ScriptStackElement scriptStackElement;
        String str;
        String details = rhinoException.details();
        if (details == null && (details = rhinoException.getMessage()) == null) {
            details = "expression error";
        }
        ScriptStackElement[] scriptStack = rhinoException.getScriptStack();
        scriptStack.getClass();
        int length = scriptStack.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                scriptStackElement = null;
                break;
            }
            scriptStackElement = scriptStack[i];
            if (EffectDef_kpF3wsvz.efpUr(scriptStackElement.fileName, "expression")) {
                break;
            }
            i++;
        }
        int lineNumber = scriptStackElement != null ? scriptStackElement.lineNumber : rhinoException.lineNumber();
        String QVd7WzeM2 = lineNumber > 0 ? x81uH1X.QVd7WzeM(details, " (line ", lineNumber, ")") : details;
        DataModel_eQlr9C eqlr9c = UgSSdblux;
        eqlr9c.getClass();
        Matcher matcher = eqlr9c.ADIKda.matcher(details);
        matcher.getClass();
        R9L5E r9l5e = matcher.find(0) ? new R9L5E(matcher, details) : null;
        String str2 = "";
        if (r9l5e != null && (str = (String) ((lfRFENUDn) r9l5e.f6rOkeW()).get(1)) != null && HFMOOd6dn.contains(str)) {
            str2 = " — After Effects feature not supported yet";
        }
        return QVd7WzeM2.concat(str2);
    }

    public static String v1apS(Object[] objArr) {
        Object K54fJgGL = vgE25n5N.K54fJgGL(0, objArr);
        if (K54fJgGL == null || (K54fJgGL instanceof Undefined)) {
            return "cycle";
        }
        String scriptRuntime = ScriptRuntime.toString(K54fJgGL);
        scriptRuntime.getClass();
        return scriptRuntime;
    }

    public static final Scriptable wZgCypW(List list, Context context, Scriptable scriptable, dLG4I dlg4i, int i) {
        long longValue;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(i, 0, list.size());
        if (Nz1TwXGk == 0) {
            Long l = (Long) BVWVeKmIb.Jtx7w0m(list);
            longValue = l != null ? l.longValue() : 0L;
        } else {
            longValue = ((Number) list.get(Nz1TwXGk - 1)).longValue();
        }
        Scriptable newObject = context.newObject(scriptable);
        ScriptableObject.putProperty(newObject, "index", Double.valueOf(Nz1TwXGk));
        ScriptableObject.putProperty(newObject, "time", Double.valueOf(longValue / 1000.0d));
        ScriptableObject.putProperty(newObject, ES6Iterator.VALUE_PROPERTY, LjzdkTaiR((List) dlg4i.invoke(Long.valueOf(longValue)), context, scriptable));
        newObject.getClass();
        return newObject;
    }

    public static double yzolvGg(Object[] objArr, int i, double d) {
        Object K54fJgGL = vgE25n5N.K54fJgGL(i, objArr);
        if (K54fJgGL != null && !(K54fJgGL instanceof Undefined)) {
            double number = Context.toNumber(K54fJgGL);
            if (Math.abs(number) <= Double.MAX_VALUE) {
                return number;
            }
        }
        return d;
    }

    public final Scriptable AAWjF6fH(Context context, Scriptable scriptable, mahuQU2fQ mahuqu2fq) {
        ArrayList O6GpiiET = O6GpiiET(mahuqu2fq);
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(O6GpiiET, 10));
        int size = O6GpiiET.size();
        int i = 0;
        while (i < size) {
            Object obj = O6GpiiET.get(i);
            i++;
            arrayList.add(Double.valueOf(((Number) ((DataModel_yluye) obj).AAWjF6fH).doubleValue()));
        }
        Scriptable newObject = context.newObject(scriptable);
        ScriptableObject.putProperty(newObject, "numKeys", Double.valueOf(arrayList.size()));
        ScriptableObject.putProperty(newObject, "key", ETXmI(scriptable, "key", new GLRender_wD1oe4(this, O6GpiiET, context, scriptable, 16)));
        ScriptableObject.putProperty(newObject, "nearestKey", ETXmI(scriptable, "nearestKey", new Graphics_In05yeQw((Object) this, (Object) mahuqu2fq, (Object) arrayList, (Object) O6GpiiET, (Object) context, (Object) scriptable, 12)));
        newObject.getClass();
        return newObject;
    }

    public final Scriptable HFMOOd6dn(Context context, Scriptable scriptable, mahuQU2fQ mahuqu2fq, String str, String str2, int i) {
        List ChGta;
        AssetMgmt_rZXh6A5 rzxh6a5 = mahuqu2fq.LyrUgTu;
        if (rzxh6a5 == null) {
            return null;
        }
        fnXdGT fnxdgt = new fnXdGT(rzxh6a5, str, str2, i, 3);
        List list = (List) fnxdgt.invoke(Long.valueOf(mahuqu2fq.ezDzCv6));
        if (list.isEmpty()) {
            return null;
        }
        hykPaUvU hykpauvu = (hykPaUvU) rzxh6a5.ADIKda;
        str.getClass();
        str2.getClass();
        List IexGxNR = EffectDef_dw.IexGxNR(str2);
        int i2 = 0;
        if (IexGxNR != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = IexGxNR.iterator();
            while (it.hasNext()) {
                kD6XDyk.rinpGNjq6(hykpauvu.UgSSdblux(str, (String) it.next()), arrayList);
            }
            ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                arrayList2.add(Long.valueOf(((AXn6vn2N) obj).AAWjF6fH));
            }
            ChGta = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList2)));
        } else if (str2.startsWith("param:") && T2AXuk0.BeCsUfuE(str2, ":value", false)) {
            List UgSSdblux2 = hykpauvu.UgSSdblux(str, str2);
            ArrayList arrayList3 = new ArrayList(vughN.nRQYckxJL(UgSSdblux2, 10));
            Iterator it2 = UgSSdblux2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Long.valueOf(((AXn6vn2N) it2.next()).AAWjF6fH));
            }
            ChGta = BVWVeKmIb.kpJ6UDC(BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList3)));
        } else {
            BeBZNROm.ETXmI.getClass();
            BeBZNROm ETXmI = as1.ETXmI(str2);
            if (ETXmI == null) {
                ChGta = iSrlW8ZYG.ADIKda;
            } else {
                ArrayList pCMOplmOO2 = Timeline_DK9QFO.pCMOplmOO(hykpauvu, str, ETXmI);
                ArrayList arrayList4 = new ArrayList(vughN.nRQYckxJL(pCMOplmOO2, 10));
                int size2 = pCMOplmOO2.size();
                while (i2 < size2) {
                    Object obj2 = pCMOplmOO2.get(i2);
                    i2++;
                    arrayList4.add(Long.valueOf(((AXn6vn2N) obj2).AAWjF6fH));
                }
                ChGta = BVWVeKmIb.ChGta(BVWVeKmIb.f14kZkD(arrayList4));
            }
        }
        return LyrUgTu(context, scriptable, mahuqu2fq, str2, ChGta, fnxdgt, list);
    }

    public final Scriptable LyrUgTu(final Context context, final Scriptable scriptable, final mahuQU2fQ mahuqu2fq, String str, final List list, final dLG4I dlg4i, final List list2) {
        Scriptable newArray;
        if (list2.size() == 1) {
            newArray = new dHQfs(((Number) list2.get(0)).doubleValue(), scriptable);
        } else {
            ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((Number) it.next()).doubleValue()));
            }
            newArray = context.newArray(scriptable, arrayList.toArray(new Object[0]));
            newArray.getClass();
        }
        Scriptable scriptable2 = newArray;
        ScriptableObject.putProperty(scriptable2, ES6Iterator.VALUE_PROPERTY, LjzdkTaiR(list2, context, scriptable));
        ScriptableObject.putProperty(scriptable2, "name", str);
        ScriptableObject.putProperty(scriptable2, "numKeys", Double.valueOf(list.size()));
        ScriptableObject.putProperty(scriptable2, "valueAtTime", ETXmI(scriptable, "valueAtTime", new WYZaHo(dlg4i, this, mahuqu2fq, context, scriptable)));
        ScriptableObject.putProperty(scriptable2, "key", ETXmI(scriptable, "key", new GLRender_wD1oe4(this, list, context, scriptable, dlg4i)));
        ScriptableObject.putProperty(scriptable2, "nearestKey", ETXmI(scriptable, "nearestKey", new QdmiphM(this, list, mahuqu2fq, context, scriptable, dlg4i)));
        ScriptableObject.putProperty(scriptable2, "velocityAtTime", ETXmI(scriptable, "velocityAtTime", new WYZaHo(this, mahuqu2fq, dlg4i, context, scriptable)));
        ScriptableObject.putProperty(scriptable2, "speedAtTime", ETXmI(scriptable, "speedAtTime", new Graphics_HFC7p(5, this, mahuqu2fq, dlg4i)));
        final int i = 0;
        ScriptableObject.putProperty(scriptable2, "loopOut", ETXmI(scriptable, "loopOut", new dLG4I(this) { // from class: R9rCw
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                int i2 = i;
                Scriptable scriptable3 = scriptable;
                Context context2 = context;
                mahuQU2fQ mahuqu2fq2 = mahuqu2fq;
                switch (i2) {
                    case 0:
                        Object[] objArr = (Object[]) obj;
                        objArr.getClass();
                        return nmrKhv7X2.LjzdkTaiR(nmrKhv7X2.ADIKda(list, dlg4i, list2, mahuqu2fq2.ezDzCv6, mahuqu2fq2.pCMOplmOO, nmrKhv7X2.v1apS(objArr), true, (int) nmrKhv7X2.yzolvGg(objArr, 1, 0.0d), 0.0d), context2, scriptable3);
                    default:
                        Object[] objArr2 = (Object[]) obj;
                        objArr2.getClass();
                        return nmrKhv7X2.LjzdkTaiR(nmrKhv7X2.ADIKda(list, dlg4i, list2, mahuqu2fq2.ezDzCv6, mahuqu2fq2.pCMOplmOO, nmrKhv7X2.v1apS(objArr2), false, (int) nmrKhv7X2.yzolvGg(objArr2, 1, 0.0d), 0.0d), context2, scriptable3);
                }
            }
        }));
        final int i2 = 1;
        ScriptableObject.putProperty(scriptable2, "loopIn", ETXmI(scriptable, "loopIn", new dLG4I(this) { // from class: R9rCw
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                int i22 = i2;
                Scriptable scriptable3 = scriptable;
                Context context2 = context;
                mahuQU2fQ mahuqu2fq2 = mahuqu2fq;
                switch (i22) {
                    case 0:
                        Object[] objArr = (Object[]) obj;
                        objArr.getClass();
                        return nmrKhv7X2.LjzdkTaiR(nmrKhv7X2.ADIKda(list, dlg4i, list2, mahuqu2fq2.ezDzCv6, mahuqu2fq2.pCMOplmOO, nmrKhv7X2.v1apS(objArr), true, (int) nmrKhv7X2.yzolvGg(objArr, 1, 0.0d), 0.0d), context2, scriptable3);
                    default:
                        Object[] objArr2 = (Object[]) obj;
                        objArr2.getClass();
                        return nmrKhv7X2.LjzdkTaiR(nmrKhv7X2.ADIKda(list, dlg4i, list2, mahuqu2fq2.ezDzCv6, mahuqu2fq2.pCMOplmOO, nmrKhv7X2.v1apS(objArr2), false, (int) nmrKhv7X2.yzolvGg(objArr2, 1, 0.0d), 0.0d), context2, scriptable3);
                }
            }
        }));
        ezDzCv6(context, scriptable, scriptable2, "velocity", new tvhOt(dlg4i, this, mahuqu2fq, context, scriptable));
        ezDzCv6(context, scriptable, scriptable2, "speed", new NjTMcn(mahuqu2fq, 6, dlg4i));
        return scriptable2;
    }

    public final o3CWQvii UgSSdblux(String str, mahuQU2fQ mahuqu2fq) {
        nmrKhv7X2 nmrkhv7x2;
        str.getClass();
        if (FrFCZD.M2b6zB(str)) {
            return new u6EvGvD(mahuqu2fq.f6rOkeW);
        }
        String str2 = (String) this.ezDzCv6.get(str);
        if (str2 != null) {
            return new DmxohrdXO(str2);
        }
        gUgBW1mY gugbw1my = Ugh3Qh5.f6rOkeW;
        boolean Ads_z = Ugh3Qh5.whjgU > 0;
        if (Ads_z && this.ul9uLJUM.contains(str)) {
            return new DmxohrdXO("expression ran too long");
        }
        DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
        try {
            try {
                nmrkhv7x2 = this;
                try {
                    return (o3CWQvii) nmrkhv7x2.kYyJL6z(new RFi0NoM(nmrkhv7x2, mahuqu2fq, tXEfk3, Ads_z, whjgU(str), 6));
                } catch (eIfBHj e) {
                    e = e;
                    eIfBHj eifbhj = e;
                    if (Ads_z && tXEfk3.ADIKda) {
                        ConcurrentHashMap.KeySetView keySetView = nmrkhv7x2.ul9uLJUM;
                        keySetView.getClass();
                        keySetView.add(str);
                    }
                    String message = eifbhj.getMessage();
                    if (message == null) {
                        message = "expression timed out";
                    }
                    return new DmxohrdXO(message);
                } catch (RhinoException e2) {
                    e = e2;
                    RhinoException rhinoException = e;
                    if (rhinoException instanceof EvaluatorException) {
                        nmrkhv7x2.ezDzCv6.put(str, ul9uLJUM(rhinoException));
                    }
                    return new DmxohrdXO(ul9uLJUM(rhinoException));
                }
            } catch (eIfBHj e3) {
                e = e3;
                nmrkhv7x2 = this;
            } catch (RhinoException e4) {
                e = e4;
                nmrkhv7x2 = this;
            }
        } catch (Exception e5) {
            String message2 = e5.getMessage();
            if (message2 == null) {
                message2 = e5.getClass().getSimpleName();
            }
            return new DmxohrdXO(message2);
        } catch (OutOfMemoryError unused) {
            return new DmxohrdXO("expression used too much memory");
        } catch (StackOverflowError unused2) {
            return new DmxohrdXO("expression recursed too deeply");
        }
    }

    public final void ezDzCv6(Context context, Scriptable scriptable, Scriptable scriptable2, String str, OeH2scV0n oeH2scV0n) {
        Object obj = this.l844Z.get();
        obj.getClass();
        Object property = ScriptableObject.getProperty((Scriptable) obj, "$lazy");
        Function function = property instanceof Function ? (Function) property : null;
        if (function == null) {
            return;
        }
        function.call(context, scriptable, scriptable, new Object[]{scriptable2, str, ETXmI(scriptable, str, new Graphics_e2XuJ(12, oeH2scV0n))});
    }

    public final PtqBrJ f6rOkeW(Context context, Scriptable scriptable, mahuQU2fQ mahuqu2fq) {
        S0HUl s0HUl = mahuqu2fq.ETXmI;
        PtqBrJ ptqBrJ = new PtqBrJ();
        ptqBrJ.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        ptqBrJ.setParentScope(scriptable);
        ScriptableObject.putProperty(ptqBrJ, "name", s0HUl.f6rOkeW);
        ScriptableObject.putProperty(ptqBrJ, "width", Double.valueOf(s0HUl.whjgU));
        ScriptableObject.putProperty(ptqBrJ, "height", Double.valueOf(s0HUl.ezDzCv6));
        ScriptableObject.putProperty(ptqBrJ, "duration", Double.valueOf(s0HUl.ul9uLJUM / 1000.0d));
        int i = mahuqu2fq.pCMOplmOO;
        ScriptableObject.putProperty(ptqBrJ, "frameDuration", Double.valueOf(1.0d / (i >= 1 ? i : 1)));
        ScriptableObject.putProperty(ptqBrJ, "frameRate", Double.valueOf(i));
        ScriptableObject.putProperty(ptqBrJ, "numLayers", Double.valueOf(s0HUl.l844Z.size()));
        ScriptableObject.putProperty(ptqBrJ, "displayStartTime", Double.valueOf(0.0d));
        ScriptableObject.putProperty(ptqBrJ, "pixelAspect", Double.valueOf(1.0d));
        ScriptableObject.putProperty(ptqBrJ, "layer", ETXmI(scriptable, "layer", new QdmiphM(s0HUl, this, context, scriptable, mahuqu2fq, 17)));
        ptqBrJ.ADIKda.put("marker", new FXYQQ(this, context, scriptable, mahuqu2fq, 0));
        return ptqBrJ;
    }

    public final Object kYyJL6z(dLG4I dlg4i) {
        Context enterContext = this.f6rOkeW.enterContext();
        try {
            enterContext.getClass();
            return dlg4i.invoke(enterContext);
        } finally {
            Context.exit();
        }
    }

    public final PtqBrJ pCMOplmOO(final Context context, final Scriptable scriptable, final mahuQU2fQ mahuqu2fq, final o9bWH9am o9bwh9am) {
        PtqBrJ ptqBrJ = new PtqBrJ();
        ptqBrJ.setPrototype(ScriptableObject.getObjectPrototype(scriptable));
        ptqBrJ.setParentScope(scriptable);
        ScriptableObject.putProperty(ptqBrJ, "index", Double.valueOf(o9bwh9am.ezDzCv6));
        ScriptableObject.putProperty(ptqBrJ, "name", o9bwh9am.whjgU);
        long j = o9bwh9am.ul9uLJUM;
        ScriptableObject.putProperty(ptqBrJ, "inPoint", Double.valueOf(j / 1000.0d));
        long j2 = o9bwh9am.l844Z;
        ScriptableObject.putProperty(ptqBrJ, "outPoint", Double.valueOf(j2 / 1000.0d));
        ScriptableObject.putProperty(ptqBrJ, "startTime", Double.valueOf(0.0d));
        ScriptableObject.putProperty(ptqBrJ, "width", Double.valueOf(o9bwh9am.UgSSdblux));
        ScriptableObject.putProperty(ptqBrJ, "height", Double.valueOf(o9bwh9am.HFMOOd6dn));
        int i = 0;
        ScriptableObject.putProperty(ptqBrJ, "hasParent", Boolean.valueOf(o9bwh9am.pCMOplmOO != null));
        long j3 = mahuqu2fq.ezDzCv6;
        ScriptableObject.putProperty(ptqBrJ, "active", Boolean.valueOf(j3 >= j && j3 <= j2));
        ScriptableObject.putProperty(ptqBrJ, "enabled", Boolean.TRUE);
        final int i2 = 0;
        ScriptableObject.putProperty(ptqBrJ, "effect", ETXmI(scriptable, "effect", new dLG4I(this) { // from class: DJ29x2R
            public final /* synthetic */ nmrKhv7X2 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v4 */
            /* JADX WARN: Type inference failed for: r9v5 */
            /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                List list;
                Object obj2;
                HyAptSK hyAptSK;
                HyAptSK hyAptSK2;
                Object obj3;
                T0fXqus9l t0fXqus9l;
                Object obj4;
                cOhUU cohuu;
                int i3 = i2;
                o9bWH9am o9bwh9am2 = o9bwh9am;
                switch (i3) {
                    case 0:
                        Object[] objArr = (Object[]) obj;
                        objArr.getClass();
                        Object K54fJgGL = vgE25n5N.K54fJgGL(0, objArr);
                        nmrKhv7X2 nmrkhv7x2 = this.AAWjF6fH;
                        nmrkhv7x2.getClass();
                        mahuQU2fQ mahuqu2fq2 = mahuqu2fq;
                        AssetMgmt_rZXh6A5 rzxh6a5 = mahuqu2fq2.LyrUgTu;
                        o9bWH9am o9bwh9am3 = o9bwh9am;
                        if (rzxh6a5 != null) {
                            String str = o9bwh9am3.f6rOkeW;
                            str.getClass();
                            list = ((hykPaUvU) rzxh6a5.ADIKda).QVd7WzeM(str);
                        } else {
                            list = null;
                        }
                        List list2 = iSrlW8ZYG.ADIKda;
                        if (list == null) {
                            list = list2;
                        }
                        String scriptRuntime = ScriptRuntime.toString(K54fJgGL);
                        if (K54fJgGL instanceof Number) {
                            hyAptSK = (HyAptSK) BVWVeKmIb.rhcemTaC(list, ((Number) K54fJgGL).intValue() - 1);
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj2 = it.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj2).ul9uLJUM(), scriptRuntime)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            hyAptSK = (HyAptSK) obj2;
                            if (hyAptSK == null) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        hyAptSK2 = it2.next();
                                        if (T2AXuk0.HyZdy(((HyAptSK) hyAptSK2).ul9uLJUM(), scriptRuntime, true)) {
                                        }
                                    } else {
                                        hyAptSK2 = 0;
                                    }
                                }
                                hyAptSK = hyAptSK2;
                            }
                        }
                        if (hyAptSK == null) {
                            throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("effect \"", scriptRuntime, "\" not found on layer \"", o9bwh9am3.whjgU, "\""));
                        }
                        ObpsH UgSSdblux2 = hyAptSK.UgSSdblux();
                        List list3 = UgSSdblux2 != null ? UgSSdblux2.ul9uLJUM : null;
                        List list4 = list3 == null ? list2 : list3;
                        List list5 = UgSSdblux2 != null ? UgSSdblux2.K9OlLG : null;
                        List list6 = list5 == null ? list2 : list5;
                        r7 = UgSSdblux2 != null ? EffectDef_s4.RJNeFuOXC(UgSSdblux2) : null;
                        List list7 = r7 == null ? list2 : r7;
                        String ul9uLJUM = hyAptSK.ul9uLJUM();
                        Context context2 = context;
                        Scriptable scriptable2 = scriptable;
                        HyAptSK hyAptSK3 = hyAptSK;
                        Sc3Qc1J ETXmI = nmrKhv7X2.ETXmI(scriptable2, ul9uLJUM, new M9hQ5Cyr(list7, hyAptSK3, mahuqu2fq2, nmrkhv7x2, context2, scriptable2, list4, list6, rzxh6a5, o9bwh9am3, 1));
                        ScriptableObject.putProperty(ETXmI, "name", hyAptSK3.ul9uLJUM());
                        ScriptableObject.putProperty(ETXmI, "active", Boolean.valueOf(hyAptSK3.ezDzCv6));
                        ScriptableObject.putProperty(ETXmI, "param", ETXmI);
                        return ETXmI;
                    case 1:
                        Object[] objArr2 = (Object[]) obj;
                        objArr2.getClass();
                        Object K54fJgGL2 = vgE25n5N.K54fJgGL(0, objArr2);
                        nmrKhv7X2 nmrkhv7x22 = this.AAWjF6fH;
                        nmrkhv7x22.getClass();
                        String scriptRuntime2 = ScriptRuntime.toString(K54fJgGL2);
                        boolean Ads_z = K54fJgGL2 instanceof Number;
                        List list8 = o9bwh9am2.AAWjF6fH;
                        if (Ads_z) {
                            t0fXqus9l = (T0fXqus9l) BVWVeKmIb.rhcemTaC(list8, ((Number) K54fJgGL2).intValue() - 1);
                        } else {
                            Iterator it3 = list8.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    obj3 = it3.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((T0fXqus9l) obj3).whjgU, scriptRuntime2)) {
                                    }
                                } else {
                                    obj3 = null;
                                }
                            }
                            t0fXqus9l = (T0fXqus9l) obj3;
                            if (t0fXqus9l == null) {
                                Iterator it4 = list8.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        ?? next = it4.next();
                                        if (T2AXuk0.HyZdy(((T0fXqus9l) next).whjgU, scriptRuntime2, true)) {
                                            r7 = next;
                                        }
                                    }
                                }
                                t0fXqus9l = (T0fXqus9l) r7;
                            }
                        }
                        if (t0fXqus9l != null) {
                            return nmrkhv7x22.HFMOOd6dn(context, scriptable, mahuqu2fq, o9bwh9am2.f6rOkeW, H6OWkXZ5h.VqSO4Lt("pin:", t0fXqus9l.f6rOkeW, ":pos"), -1);
                        }
                        throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("pin \"", scriptRuntime2, "\" not found on layer \"", o9bwh9am2.whjgU, "\""));
                    default:
                        Object[] objArr3 = (Object[]) obj;
                        objArr3.getClass();
                        Object K54fJgGL3 = vgE25n5N.K54fJgGL(0, objArr3);
                        nmrKhv7X2 nmrkhv7x23 = this.AAWjF6fH;
                        nmrkhv7x23.getClass();
                        String scriptRuntime3 = ScriptRuntime.toString(K54fJgGL3);
                        boolean z2 = K54fJgGL3 instanceof Number;
                        List list9 = o9bwh9am2.QVd7WzeM;
                        if (z2) {
                            cohuu = (cOhUU) BVWVeKmIb.rhcemTaC(list9, ((Number) K54fJgGL3).intValue() - 1);
                        } else {
                            Iterator it5 = list9.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    obj4 = it5.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((cOhUU) obj4).ezDzCv6, scriptRuntime3)) {
                                    }
                                } else {
                                    obj4 = null;
                                }
                            }
                            cohuu = (cOhUU) obj4;
                            if (cohuu == null) {
                                Iterator it6 = list9.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        ?? next2 = it6.next();
                                        if (T2AXuk0.HyZdy(((cOhUU) next2).ezDzCv6, scriptRuntime3, true)) {
                                            r7 = next2;
                                        }
                                    }
                                }
                                cohuu = (cOhUU) r7;
                            }
                        }
                        if (cohuu == null) {
                            throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("parameter \"", scriptRuntime3, "\" not found for layer \"", o9bwh9am2.whjgU, "\""));
                        }
                        String str2 = cohuu.f6rOkeW;
                        String str3 = cohuu.whjgU;
                        return nmrkhv7x23.HFMOOd6dn(context, scriptable, mahuqu2fq, str2, x81uH1X.ETXmI(str3, "param:", str3, ":value"), -1);
                }
            }
        }));
        final int i3 = 1;
        ScriptableObject.putProperty(ptqBrJ, "pin", ETXmI(scriptable, "pin", new dLG4I(this) { // from class: DJ29x2R
            public final /* synthetic */ nmrKhv7X2 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v4 */
            /* JADX WARN: Type inference failed for: r9v5 */
            /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                List list;
                Object obj2;
                HyAptSK hyAptSK;
                HyAptSK hyAptSK2;
                Object obj3;
                T0fXqus9l t0fXqus9l;
                Object obj4;
                cOhUU cohuu;
                int i32 = i3;
                o9bWH9am o9bwh9am2 = o9bwh9am;
                switch (i32) {
                    case 0:
                        Object[] objArr = (Object[]) obj;
                        objArr.getClass();
                        Object K54fJgGL = vgE25n5N.K54fJgGL(0, objArr);
                        nmrKhv7X2 nmrkhv7x2 = this.AAWjF6fH;
                        nmrkhv7x2.getClass();
                        mahuQU2fQ mahuqu2fq2 = mahuqu2fq;
                        AssetMgmt_rZXh6A5 rzxh6a5 = mahuqu2fq2.LyrUgTu;
                        o9bWH9am o9bwh9am3 = o9bwh9am;
                        if (rzxh6a5 != null) {
                            String str = o9bwh9am3.f6rOkeW;
                            str.getClass();
                            list = ((hykPaUvU) rzxh6a5.ADIKda).QVd7WzeM(str);
                        } else {
                            list = null;
                        }
                        List list2 = iSrlW8ZYG.ADIKda;
                        if (list == null) {
                            list = list2;
                        }
                        String scriptRuntime = ScriptRuntime.toString(K54fJgGL);
                        if (K54fJgGL instanceof Number) {
                            hyAptSK = (HyAptSK) BVWVeKmIb.rhcemTaC(list, ((Number) K54fJgGL).intValue() - 1);
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj2 = it.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj2).ul9uLJUM(), scriptRuntime)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            hyAptSK = (HyAptSK) obj2;
                            if (hyAptSK == null) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        hyAptSK2 = it2.next();
                                        if (T2AXuk0.HyZdy(((HyAptSK) hyAptSK2).ul9uLJUM(), scriptRuntime, true)) {
                                        }
                                    } else {
                                        hyAptSK2 = 0;
                                    }
                                }
                                hyAptSK = hyAptSK2;
                            }
                        }
                        if (hyAptSK == null) {
                            throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("effect \"", scriptRuntime, "\" not found on layer \"", o9bwh9am3.whjgU, "\""));
                        }
                        ObpsH UgSSdblux2 = hyAptSK.UgSSdblux();
                        List list3 = UgSSdblux2 != null ? UgSSdblux2.ul9uLJUM : null;
                        List list4 = list3 == null ? list2 : list3;
                        List list5 = UgSSdblux2 != null ? UgSSdblux2.K9OlLG : null;
                        List list6 = list5 == null ? list2 : list5;
                        r7 = UgSSdblux2 != null ? EffectDef_s4.RJNeFuOXC(UgSSdblux2) : null;
                        List list7 = r7 == null ? list2 : r7;
                        String ul9uLJUM = hyAptSK.ul9uLJUM();
                        Context context2 = context;
                        Scriptable scriptable2 = scriptable;
                        HyAptSK hyAptSK3 = hyAptSK;
                        Sc3Qc1J ETXmI = nmrKhv7X2.ETXmI(scriptable2, ul9uLJUM, new M9hQ5Cyr(list7, hyAptSK3, mahuqu2fq2, nmrkhv7x2, context2, scriptable2, list4, list6, rzxh6a5, o9bwh9am3, 1));
                        ScriptableObject.putProperty(ETXmI, "name", hyAptSK3.ul9uLJUM());
                        ScriptableObject.putProperty(ETXmI, "active", Boolean.valueOf(hyAptSK3.ezDzCv6));
                        ScriptableObject.putProperty(ETXmI, "param", ETXmI);
                        return ETXmI;
                    case 1:
                        Object[] objArr2 = (Object[]) obj;
                        objArr2.getClass();
                        Object K54fJgGL2 = vgE25n5N.K54fJgGL(0, objArr2);
                        nmrKhv7X2 nmrkhv7x22 = this.AAWjF6fH;
                        nmrkhv7x22.getClass();
                        String scriptRuntime2 = ScriptRuntime.toString(K54fJgGL2);
                        boolean Ads_z = K54fJgGL2 instanceof Number;
                        List list8 = o9bwh9am2.AAWjF6fH;
                        if (Ads_z) {
                            t0fXqus9l = (T0fXqus9l) BVWVeKmIb.rhcemTaC(list8, ((Number) K54fJgGL2).intValue() - 1);
                        } else {
                            Iterator it3 = list8.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    obj3 = it3.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((T0fXqus9l) obj3).whjgU, scriptRuntime2)) {
                                    }
                                } else {
                                    obj3 = null;
                                }
                            }
                            t0fXqus9l = (T0fXqus9l) obj3;
                            if (t0fXqus9l == null) {
                                Iterator it4 = list8.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        ?? next = it4.next();
                                        if (T2AXuk0.HyZdy(((T0fXqus9l) next).whjgU, scriptRuntime2, true)) {
                                            r7 = next;
                                        }
                                    }
                                }
                                t0fXqus9l = (T0fXqus9l) r7;
                            }
                        }
                        if (t0fXqus9l != null) {
                            return nmrkhv7x22.HFMOOd6dn(context, scriptable, mahuqu2fq, o9bwh9am2.f6rOkeW, H6OWkXZ5h.VqSO4Lt("pin:", t0fXqus9l.f6rOkeW, ":pos"), -1);
                        }
                        throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("pin \"", scriptRuntime2, "\" not found on layer \"", o9bwh9am2.whjgU, "\""));
                    default:
                        Object[] objArr3 = (Object[]) obj;
                        objArr3.getClass();
                        Object K54fJgGL3 = vgE25n5N.K54fJgGL(0, objArr3);
                        nmrKhv7X2 nmrkhv7x23 = this.AAWjF6fH;
                        nmrkhv7x23.getClass();
                        String scriptRuntime3 = ScriptRuntime.toString(K54fJgGL3);
                        boolean z2 = K54fJgGL3 instanceof Number;
                        List list9 = o9bwh9am2.QVd7WzeM;
                        if (z2) {
                            cohuu = (cOhUU) BVWVeKmIb.rhcemTaC(list9, ((Number) K54fJgGL3).intValue() - 1);
                        } else {
                            Iterator it5 = list9.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    obj4 = it5.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((cOhUU) obj4).ezDzCv6, scriptRuntime3)) {
                                    }
                                } else {
                                    obj4 = null;
                                }
                            }
                            cohuu = (cOhUU) obj4;
                            if (cohuu == null) {
                                Iterator it6 = list9.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        ?? next2 = it6.next();
                                        if (T2AXuk0.HyZdy(((cOhUU) next2).ezDzCv6, scriptRuntime3, true)) {
                                            r7 = next2;
                                        }
                                    }
                                }
                                cohuu = (cOhUU) r7;
                            }
                        }
                        if (cohuu == null) {
                            throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("parameter \"", scriptRuntime3, "\" not found for layer \"", o9bwh9am2.whjgU, "\""));
                        }
                        String str2 = cohuu.f6rOkeW;
                        String str3 = cohuu.whjgU;
                        return nmrkhv7x23.HFMOOd6dn(context, scriptable, mahuqu2fq, str2, x81uH1X.ETXmI(str3, "param:", str3, ":value"), -1);
                }
            }
        }));
        final int i4 = 2;
        ScriptableObject.putProperty(ptqBrJ, "param", ETXmI(scriptable, "param", new dLG4I(this) { // from class: DJ29x2R
            public final /* synthetic */ nmrKhv7X2 AAWjF6fH;

            {
                this.AAWjF6fH = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v9, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v20, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r9v4 */
            /* JADX WARN: Type inference failed for: r9v5 */
            /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
            @Override // defpackage.dLG4I
            public final Object invoke(Object obj) {
                List list;
                Object obj2;
                HyAptSK hyAptSK;
                HyAptSK hyAptSK2;
                Object obj3;
                T0fXqus9l t0fXqus9l;
                Object obj4;
                cOhUU cohuu;
                int i32 = i4;
                o9bWH9am o9bwh9am2 = o9bwh9am;
                switch (i32) {
                    case 0:
                        Object[] objArr = (Object[]) obj;
                        objArr.getClass();
                        Object K54fJgGL = vgE25n5N.K54fJgGL(0, objArr);
                        nmrKhv7X2 nmrkhv7x2 = this.AAWjF6fH;
                        nmrkhv7x2.getClass();
                        mahuQU2fQ mahuqu2fq2 = mahuqu2fq;
                        AssetMgmt_rZXh6A5 rzxh6a5 = mahuqu2fq2.LyrUgTu;
                        o9bWH9am o9bwh9am3 = o9bwh9am;
                        if (rzxh6a5 != null) {
                            String str = o9bwh9am3.f6rOkeW;
                            str.getClass();
                            list = ((hykPaUvU) rzxh6a5.ADIKda).QVd7WzeM(str);
                        } else {
                            list = null;
                        }
                        List list2 = iSrlW8ZYG.ADIKda;
                        if (list == null) {
                            list = list2;
                        }
                        String scriptRuntime = ScriptRuntime.toString(K54fJgGL);
                        if (K54fJgGL instanceof Number) {
                            hyAptSK = (HyAptSK) BVWVeKmIb.rhcemTaC(list, ((Number) K54fJgGL).intValue() - 1);
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj2 = it.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((HyAptSK) obj2).ul9uLJUM(), scriptRuntime)) {
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            hyAptSK = (HyAptSK) obj2;
                            if (hyAptSK == null) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        hyAptSK2 = it2.next();
                                        if (T2AXuk0.HyZdy(((HyAptSK) hyAptSK2).ul9uLJUM(), scriptRuntime, true)) {
                                        }
                                    } else {
                                        hyAptSK2 = 0;
                                    }
                                }
                                hyAptSK = hyAptSK2;
                            }
                        }
                        if (hyAptSK == null) {
                            throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("effect \"", scriptRuntime, "\" not found on layer \"", o9bwh9am3.whjgU, "\""));
                        }
                        ObpsH UgSSdblux2 = hyAptSK.UgSSdblux();
                        List list3 = UgSSdblux2 != null ? UgSSdblux2.ul9uLJUM : null;
                        List list4 = list3 == null ? list2 : list3;
                        List list5 = UgSSdblux2 != null ? UgSSdblux2.K9OlLG : null;
                        List list6 = list5 == null ? list2 : list5;
                        r7 = UgSSdblux2 != null ? EffectDef_s4.RJNeFuOXC(UgSSdblux2) : null;
                        List list7 = r7 == null ? list2 : r7;
                        String ul9uLJUM = hyAptSK.ul9uLJUM();
                        Context context2 = context;
                        Scriptable scriptable2 = scriptable;
                        HyAptSK hyAptSK3 = hyAptSK;
                        Sc3Qc1J ETXmI = nmrKhv7X2.ETXmI(scriptable2, ul9uLJUM, new M9hQ5Cyr(list7, hyAptSK3, mahuqu2fq2, nmrkhv7x2, context2, scriptable2, list4, list6, rzxh6a5, o9bwh9am3, 1));
                        ScriptableObject.putProperty(ETXmI, "name", hyAptSK3.ul9uLJUM());
                        ScriptableObject.putProperty(ETXmI, "active", Boolean.valueOf(hyAptSK3.ezDzCv6));
                        ScriptableObject.putProperty(ETXmI, "param", ETXmI);
                        return ETXmI;
                    case 1:
                        Object[] objArr2 = (Object[]) obj;
                        objArr2.getClass();
                        Object K54fJgGL2 = vgE25n5N.K54fJgGL(0, objArr2);
                        nmrKhv7X2 nmrkhv7x22 = this.AAWjF6fH;
                        nmrkhv7x22.getClass();
                        String scriptRuntime2 = ScriptRuntime.toString(K54fJgGL2);
                        boolean Ads_z = K54fJgGL2 instanceof Number;
                        List list8 = o9bwh9am2.AAWjF6fH;
                        if (Ads_z) {
                            t0fXqus9l = (T0fXqus9l) BVWVeKmIb.rhcemTaC(list8, ((Number) K54fJgGL2).intValue() - 1);
                        } else {
                            Iterator it3 = list8.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    obj3 = it3.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((T0fXqus9l) obj3).whjgU, scriptRuntime2)) {
                                    }
                                } else {
                                    obj3 = null;
                                }
                            }
                            t0fXqus9l = (T0fXqus9l) obj3;
                            if (t0fXqus9l == null) {
                                Iterator it4 = list8.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        ?? next = it4.next();
                                        if (T2AXuk0.HyZdy(((T0fXqus9l) next).whjgU, scriptRuntime2, true)) {
                                            r7 = next;
                                        }
                                    }
                                }
                                t0fXqus9l = (T0fXqus9l) r7;
                            }
                        }
                        if (t0fXqus9l != null) {
                            return nmrkhv7x22.HFMOOd6dn(context, scriptable, mahuqu2fq, o9bwh9am2.f6rOkeW, H6OWkXZ5h.VqSO4Lt("pin:", t0fXqus9l.f6rOkeW, ":pos"), -1);
                        }
                        throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("pin \"", scriptRuntime2, "\" not found on layer \"", o9bwh9am2.whjgU, "\""));
                    default:
                        Object[] objArr3 = (Object[]) obj;
                        objArr3.getClass();
                        Object K54fJgGL3 = vgE25n5N.K54fJgGL(0, objArr3);
                        nmrKhv7X2 nmrkhv7x23 = this.AAWjF6fH;
                        nmrkhv7x23.getClass();
                        String scriptRuntime3 = ScriptRuntime.toString(K54fJgGL3);
                        boolean z2 = K54fJgGL3 instanceof Number;
                        List list9 = o9bwh9am2.QVd7WzeM;
                        if (z2) {
                            cohuu = (cOhUU) BVWVeKmIb.rhcemTaC(list9, ((Number) K54fJgGL3).intValue() - 1);
                        } else {
                            Iterator it5 = list9.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    obj4 = it5.next();
                                    if (EffectDef_kpF3wsvz.efpUr(((cOhUU) obj4).ezDzCv6, scriptRuntime3)) {
                                    }
                                } else {
                                    obj4 = null;
                                }
                            }
                            cohuu = (cOhUU) obj4;
                            if (cohuu == null) {
                                Iterator it6 = list9.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        ?? next2 = it6.next();
                                        if (T2AXuk0.HyZdy(((cOhUU) next2).ezDzCv6, scriptRuntime3, true)) {
                                            r7 = next2;
                                        }
                                    }
                                }
                                cohuu = (cOhUU) r7;
                            }
                        }
                        if (cohuu == null) {
                            throw ScriptRuntime.constructError("ReferenceError", cJndfciT.qLct9R1Ik("parameter \"", scriptRuntime3, "\" not found for layer \"", o9bwh9am2.whjgU, "\""));
                        }
                        String str2 = cohuu.f6rOkeW;
                        String str3 = cohuu.whjgU;
                        return nmrkhv7x23.HFMOOd6dn(context, scriptable, mahuqu2fq, str2, x81uH1X.ETXmI(str3, "param:", str3, ":value"), -1);
                }
            }
        }));
        ScriptableObject.putProperty(ptqBrJ, "sourceRectAtTime", ETXmI(scriptable, "sourceRectAtTime", new XtY40Oh6S(i, context, scriptable, o9bwh9am)));
        GLRender_S7kOENk s7kOENk = new GLRender_S7kOENk(mahuqu2fq, o9bwh9am, this, context, scriptable, 15);
        HashMap hashMap = ptqBrJ.ADIKda;
        hashMap.put("parent", s7kOENk);
        hashMap.put("transform", new GLRender_N2FX9(20, ptqBrJ));
        hashMap.put("marker", new FXYQQ(this, context, scriptable, mahuqu2fq, 1));
        hashMap.put("text", new NjTMcn(scriptable, 7, o9bwh9am));
        for (String str : Qe443pfX1.f6rOkeW) {
            ptqBrJ.l844Z(new LMY0lHDq(this, context, scriptable, mahuqu2fq, o9bwh9am, str, 13), str);
        }
        for (DataModel_yluye yluyeVar : Qe443pfX1.whjgU) {
            ptqBrJ.l844Z(new C1SoM(this, context, scriptable, mahuqu2fq, o9bwh9am, ((Number) yluyeVar.AAWjF6fH).intValue()), (String) yluyeVar.ADIKda);
        }
        return ptqBrJ;
    }

    public final Script whjgU(String str) {
        ConcurrentHashMap concurrentHashMap = this.whjgU;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            Script script = (Script) kYyJL6z(new kBLQA7O(this, str, 29));
            Object putIfAbsent = concurrentHashMap.putIfAbsent(str, script);
            obj = putIfAbsent == null ? script : putIfAbsent;
        }
        obj.getClass();
        return (Script) obj;
    }
}
