package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class xKWtec {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("(?:thisComp\\s*\\.\\s*layer\\s*\\(\\s*(?:\"(?:[^\"\\\\\\n]|\\\\.)*\"|'(?:[^'\\\\\\n]|\\\\.)*')\\s*\\)\\s*\\.\\s*)?effect\\s*\\(\\s*(?:\"(?:[^\"\\\\\\n]|\\\\.)*\"|'(?:[^'\\\\\\n]|\\\\.)*')\\s*\\)\\s*\\(\\s*(?:\"(?:[^\"\\\\\\n]|\\\\.)*\"|'(?:[^'\\\\\\n]|\\\\.)*')\\s*\\)(?:\\s*\\[\\s*\\d+\\s*\\])?");
    public static final DataModel_eQlr9C whjgU;

    static {
        List list = Qe443pfX1.f6rOkeW;
        List list2 = Qe443pfX1.whjgU;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((DataModel_yluye) it.next()).ADIKda);
        }
        whjgU = new DataModel_eQlr9C(H6OWkXZ5h.VqSO4Lt("thisComp\\s*\\.\\s*layer\\s*\\(\\s*(?:\"(?:[^\"\\\\\\n]|\\\\.)*\"|'(?:[^'\\\\\\n]|\\\\.)*')\\s*\\)\\s*\\.\\s*(", BVWVeKmIb.RB9Whqf(BVWVeKmIb.pKfbhz1(BVWVeKmIb.UwABhz(arrayList, list), new hmdnWs(6)), "|", null, null, null, 62), ")((?:\\s*\\[\\s*\\d+\\s*\\])?)"));
    }

    public static JODv1dJpL f6rOkeW(int i, int i2, String str) {
        Object obj;
        str.getClass();
        int i3 = 0;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(Math.min(i, i2), 0, str.length());
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(Math.max(i, i2), 0, str.length());
        ArrayList arrayList = new ArrayList();
        W4jPN9 w4jPN9 = new W4jPN9(DataModel_eQlr9C.whjgU(f6rOkeW, str));
        while (w4jPN9.hasNext()) {
            R9L5E r9l5e = (R9L5E) w4jPN9.next();
            int i4 = r9l5e.whjgU().ADIKda;
            if (whjgU(i4, str)) {
                arrayList.add(new JODv1dJpL(i4, r9l5e.whjgU().AAWjF6fH + 1));
            }
        }
        W4jPN9 w4jPN92 = new W4jPN9(DataModel_eQlr9C.whjgU(whjgU, str));
        while (w4jPN92.hasNext()) {
            R9L5E r9l5e2 = (R9L5E) w4jPN92.next();
            int i5 = r9l5e2.whjgU().ADIKda;
            if (whjgU(i5, str)) {
                int i6 = r9l5e2.whjgU().AAWjF6fH + 1;
                int length = i6 - ((String) ((lfRFENUDn) r9l5e2.f6rOkeW()).get(2)).length();
                if (length < str.length()) {
                    char charAt = str.charAt(length);
                    if (!Character.isLetterOrDigit(charAt) && charAt != '_' && charAt != '$') {
                    }
                }
                arrayList.add(new JODv1dJpL(i5, i6));
            }
        }
        int size = arrayList.size();
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i3);
            i3++;
            JODv1dJpL jODv1dJpL = (JODv1dJpL) obj;
            if (Nz1TwXGk != Nz1TwXGk2) {
                if (jODv1dJpL.f6rOkeW <= Nz1TwXGk && Nz1TwXGk2 <= jODv1dJpL.whjgU) {
                    break;
                }
            } else if (jODv1dJpL.f6rOkeW < Nz1TwXGk && Nz1TwXGk < jODv1dJpL.whjgU) {
                break;
            }
        }
        return (JODv1dJpL) obj;
    }

    public static boolean whjgU(int i, String str) {
        int i2 = i - 1;
        if (i2 >= 0) {
            char charAt = str.charAt(i2);
            if (Character.isLetterOrDigit(charAt) || charAt == '_' || charAt == '$') {
                return false;
            }
        }
        while (i2 >= 0 && (str.charAt(i2) == ' ' || str.charAt(i2) == '\t')) {
            i2--;
        }
        return i2 < 0 || str.charAt(i2) != '.';
    }
}
