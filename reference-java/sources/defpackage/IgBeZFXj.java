package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class IgBeZFXj {
    public static final T1k1ZTfCu f6rOkeW;

    static {
        iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
        f6rOkeW = new T1k1ZTfCu(isrlw8zyg, isrlw8zyg);
    }

    public static final H2ruV UgSSdblux(float f, Gs0LuPN gs0LuPN, String str) {
        owCtUf LyrUgTu = gs0LuPN.LyrUgTu(str);
        double d = f;
        return new H2ruV((float) ((LyrUgTu != null ? LyrUgTu.pCMOplmOO(0.0d, 0) : 0.0d) * d), (float) ((LyrUgTu != null ? LyrUgTu.pCMOplmOO(0.0d, 1) : 0.0d) * d), (float) ((LyrUgTu != null ? LyrUgTu.pCMOplmOO(0.0d, 2) : 0.0d) * d));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public static defpackage.T1k1ZTfCu ezDzCv6(defpackage.Gs0LuPN r51, float r52) {
        /*
            Method dump skipped, instructions count: 1997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.IgBeZFXj.ezDzCv6(Gs0LuPN, float):T1k1ZTfCu");
    }

    public static WTz79Z f6rOkeW(ArrayList arrayList, int i, H2ruV h2ruV, float f, H2ruV h2ruV2) {
        Object qTFpCLH;
        if (arrayList.size() < 32 && f > TimelineKeyframeEngine.ezDzCv6) {
            try {
                qTFpCLH = new WTz79Z("c" + (arrayList.size() + 1), String.valueOf(i), new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV.ezDzCv6, -20000.0f, 20000.0f)), f > 20000.0f ? 20000.0f : f, h2ruV2 != null ? new H2ruV(EffectDef_p54LN8d.j8bBm6Bc(h2ruV2.f6rOkeW, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV2.whjgU, -20000.0f, 20000.0f), EffectDef_p54LN8d.j8bBm6Bc(h2ruV2.ezDzCv6, -20000.0f, 20000.0f)) : null);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            WTz79Z wTz79Z = (WTz79Z) qTFpCLH;
            if (wTz79Z != null) {
                arrayList.add(wTz79Z);
                return wTz79Z;
            }
        }
        return null;
    }

    public static ArrayList l844Z(Graphics_YAHK1u yAHK1u, ArrayList arrayList, HashSet hashSet) {
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashSet hashSet2 = new HashSet();
        JAvXTOIr7 jAvXTOIr7 = new JAvXTOIr7();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jAvXTOIr7.addLast(new DataModel_yluye(Integer.valueOf(((Number) obj).intValue()), 0));
        }
        Set veVFw0SX = BVWVeKmIb.veVFw0SX(arrayList);
        while (!jAvXTOIr7.isEmpty() && arrayList2.size() < 256) {
            DataModel_yluye yluyeVar = (DataModel_yluye) jAvXTOIr7.removeLast();
            int intValue = ((Number) yluyeVar.ADIKda).intValue();
            int intValue2 = ((Number) yluyeVar.AAWjF6fH).intValue();
            int i3 = yAHK1u.f6rOkeW;
            int[] iArr = (int[]) yAHK1u.ezDzCv6;
            if (intValue2 <= i3 && hashSet2.add(Integer.valueOf(intValue))) {
                if (intValue2 == 0 && !arrayList.isEmpty()) {
                    int size2 = arrayList.size();
                    int i4 = i;
                    while (i4 < size2) {
                        Object obj2 = arrayList.get(i4);
                        i4++;
                        int intValue3 = ((Number) obj2).intValue();
                        if (intValue3 == intValue || !veVFw0SX.contains(Integer.valueOf(intValue3)) || !yAHK1u.whjgU(intValue3, intValue)) {
                        }
                    }
                }
                if (((LinkedHashMap) yAHK1u.whjgU).containsKey(String.valueOf(intValue)) && !hashSet.contains(String.valueOf(intValue))) {
                    int i5 = iArr[intValue];
                    int i6 = i;
                    while (i5 >= 0 && !hashMap.containsKey(Integer.valueOf(i5))) {
                        int i7 = i6 + 1;
                        if (i6 > i3) {
                            break;
                        }
                        i5 = iArr[i5];
                        i6 = i7;
                    }
                    arrayList2.add(new DataModel_yluye(String.valueOf(intValue), Integer.valueOf(i5 >= 0 ? ((Number) P70L5.EdgpIq(Integer.valueOf(i5), hashMap)).intValue() : -1)));
                    hashMap.put(Integer.valueOf(intValue), Integer.valueOf(arrayList2.size() - 1));
                }
                int[] iArr2 = ((int[][]) yAHK1u.ul9uLJUM)[intValue];
                int length = iArr2.length - 1;
                if (length >= 0) {
                    while (true) {
                        int Ads_i8 = length - 1;
                        int UI_i9 = iArr2[length];
                        if (UI_i9 >= 0 && UI_i9 < i3) {
                            jAvXTOIr7.addLast(new DataModel_yluye(Integer.valueOf(UI_i9), Integer.valueOf(intValue2 + 1)));
                        }
                        if (Ads_i8 < 0) {
                            break;
                        }
                        length = Ads_i8;
                    }
                }
                i = 0;
            }
        }
        return arrayList2;
    }

    public static T1k1ZTfCu ul9uLJUM(Gs0LuPN gs0LuPN, float f) {
        Object qTFpCLH;
        try {
            qTFpCLH = ezDzCv6(gs0LuPN, f);
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (qTFpCLH instanceof DataModel_QTFpCLH) {
            qTFpCLH = null;
        }
        T1k1ZTfCu t1k1ZTfCu = (T1k1ZTfCu) qTFpCLH;
        return t1k1ZTfCu == null ? f6rOkeW : t1k1ZTfCu;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Gs0LuPN whjgU(byte[] bArr) {
        Object qTFpCLH;
        try {
        } catch (Throwable th) {
            qTFpCLH = new DataModel_QTFpCLH(th);
        }
        if (bArr.length >= 20) {
            int i = 0;
            Iterator it = new yLL1s(0, 3, 1).iterator();
            while (((vga4y9f) it).QVd7WzeM) {
                int nextInt = ((vga4y9f) it).nextInt();
                i |= (bArr[nextInt + 12] & 255) << (nextInt * 8);
            }
            if (i > 0 && i + 20 <= bArr.length) {
                qTFpCLH = new Gs0LuPN(T2AXuk0.Nz1TwXGk(20, i + 20, 4, bArr));
                return (Gs0LuPN) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
            }
        }
        qTFpCLH = null;
        return (Gs0LuPN) (qTFpCLH instanceof DataModel_QTFpCLH ? null : qTFpCLH);
    }
}
