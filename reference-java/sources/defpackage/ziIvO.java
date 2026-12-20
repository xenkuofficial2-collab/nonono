package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class ziIvO extends UI_s6jImW7A {
    public static String nccOKIk2y(String str) {
        str.getClass();
        List JYycKj = FrFCZD.JYycKj(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : JYycKj) {
            if (!FrFCZD.M2b6zB((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                if (!EffectDef_ahYTF0COw.nxY6Wnl(str2.charAt(i3))) {
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
                i3 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i3));
        }
        Integer num = (Integer) BVWVeKmIb.OOSfM96gc(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        JYycKj.size();
        int size2 = JYycKj.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = JYycKj.iterator();
        while (true) {
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length2);
                BVWVeKmIb.hnbcH(arrayList3, sb, null, Token.BREAK);
                return sb.toString();
            }
            Object next = it.next();
            int i4 = i + 1;
            if (i < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            String str3 = (String) next;
            String A05T2PMh = ((i == 0 || i == size2) && FrFCZD.M2b6zB(str3)) ? null : FrFCZD.A05T2PMh(intValue, str3);
            if (A05T2PMh != null) {
                arrayList3.add(A05T2PMh);
            }
            i = i4;
        }
    }
}
