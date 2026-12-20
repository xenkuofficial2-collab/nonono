package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class Zmx3Uz2p implements CharSequence {
    public final String AAWjF6fH;
    public final List ADIKda;
    public final ArrayList ETXmI;
    public final ArrayList QVd7WzeM;

    static {
        WorkMgr_kKz4q kkz4q = R1DwJQ.f6rOkeW;
    }

    public Zmx3Uz2p(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.ADIKda = list;
        this.AAWjF6fH = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                EMVySC3 eMVySC3 = (EMVySC3) list.get(i);
                Object obj = eMVySC3.f6rOkeW;
                if (obj instanceof lgwbZ1J) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(eMVySC3);
                } else if (obj instanceof DkCIqBJM) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(eMVySC3);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.QVd7WzeM = arrayList;
        this.ETXmI = arrayList2;
        List pKfbhz1 = arrayList2 != null ? BVWVeKmIb.pKfbhz1(arrayList2, new Z7Ehm3(6)) : null;
        if (pKfbhz1 == null || pKfbhz1.isEmpty()) {
            return;
        }
        int i2 = ((EMVySC3) BVWVeKmIb.K54fJgGL(pKfbhz1)).ezDzCv6;
        qBgseOMd qbgseomd = kgfsA7SX.f6rOkeW;
        qBgseOMd qbgseomd2 = new qBgseOMd(1);
        qbgseomd2.f6rOkeW(i2);
        int size2 = pKfbhz1.size();
        for (int i3 = 1; i3 < size2; i3++) {
            EMVySC3 eMVySC32 = (EMVySC3) pKfbhz1.get(i3);
            while (true) {
                if (qbgseomd2.whjgU != 0) {
                    int ul9uLJUM = qbgseomd2.ul9uLJUM();
                    int i4 = eMVySC32.whjgU;
                    int i5 = eMVySC32.ezDzCv6;
                    if (i4 >= ul9uLJUM) {
                        qbgseomd2.l844Z(qbgseomd2.whjgU - 1);
                    } else if (i5 > ul9uLJUM) {
                        ZI9iNdU.f6rOkeW("Paragraph overlap not allowed, end " + i5 + " should be less than or equal to " + ul9uLJUM);
                    }
                }
            }
            qbgseomd2.f6rOkeW(eMVySC32.ezDzCv6);
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.AAWjF6fH.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Zmx3Uz2p)) {
            return false;
        }
        Zmx3Uz2p zmx3Uz2p = (Zmx3Uz2p) obj;
        return EffectDef_kpF3wsvz.efpUr(this.AAWjF6fH, zmx3Uz2p.AAWjF6fH) && EffectDef_kpF3wsvz.efpUr(this.ADIKda, zmx3Uz2p.ADIKda);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0097, code lost:
    
        if (r2.isEmpty() != false) goto L29;
     */
    @Override // java.lang.CharSequence
    /* renamed from: ezDzCv6, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Zmx3Uz2p subSequence(int i, int i2) {
        ArrayList arrayList;
        if (!(i <= i2)) {
            ZI9iNdU.f6rOkeW("start (" + i + ") should be less or equal to end (" + i2 + ')');
        }
        String str = this.AAWjF6fH;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String substring = str.substring(i, i2);
        Zmx3Uz2p zmx3Uz2p = xzP9E.f6rOkeW;
        if (i > i2) {
            ZI9iNdU.f6rOkeW("start (" + i + ") should be less than or equal to end (" + i2 + ')');
        }
        List list = this.ADIKda;
        if (list != null) {
            arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                EMVySC3 eMVySC3 = (EMVySC3) list.get(i3);
                int i4 = eMVySC3.whjgU;
                int i5 = eMVySC3.ezDzCv6;
                if (xzP9E.whjgU(i, i2, i4, i5)) {
                    arrayList.add(new EMVySC3(Math.max(i, eMVySC3.whjgU) - i, eMVySC3.ul9uLJUM, eMVySC3.f6rOkeW, Math.min(i2, i5) - i));
                }
            }
        }
        arrayList = null;
        return new Zmx3Uz2p(arrayList, substring);
    }

    public final List f6rOkeW(int i) {
        List list = this.ADIKda;
        if (list == null) {
            return iSrlW8ZYG.ADIKda;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            EMVySC3 eMVySC3 = (EMVySC3) obj;
            if ((eMVySC3.f6rOkeW instanceof NQEN9) && xzP9E.whjgU(0, i, eMVySC3.whjgU, eMVySC3.ezDzCv6)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        int hashCode = this.AAWjF6fH.hashCode() * 31;
        List list = this.ADIKda;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.AAWjF6fH.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.AAWjF6fH;
    }

    public final Zmx3Uz2p whjgU(dLG4I dlg4i) {
        bRz34 brz34 = new bRz34(this);
        ArrayList arrayList = brz34.QVd7WzeM;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            EMVySC3 eMVySC3 = (EMVySC3) dlg4i.invoke(((ooH7E2) arrayList.get(i)).f6rOkeW(Integer.MIN_VALUE));
            Object obj = eMVySC3.f6rOkeW;
            arrayList.set(i, new ooH7E2(eMVySC3.whjgU, eMVySC3.ul9uLJUM, obj, eMVySC3.ezDzCv6));
        }
        return brz34.l844Z();
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Zmx3Uz2p(String str, ArrayList arrayList) {
        this(arrayList.isEmpty() ? null : arrayList, str);
        Zmx3Uz2p zmx3Uz2p = xzP9E.f6rOkeW;
    }

    public /* synthetic */ Zmx3Uz2p(String str) {
        this(str, iSrlW8ZYG.ADIKda);
    }

    public Zmx3Uz2p(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
