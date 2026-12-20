package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public abstract class xAhCtUKWB {
    public int AAWjF6fH;
    public L92UM8Ei[] ADIKda;
    public cJPcii97 ETXmI;
    public int QVd7WzeM;

    public final void HFMOOd6dn(L92UM8Ei l92UM8Ei) {
        cJPcii97 cjpcii97;
        int i;
        Skjdi[] whjgU;
        synchronized (this) {
            try {
                int i2 = this.AAWjF6fH - 1;
                this.AAWjF6fH = i2;
                cjpcii97 = this.ETXmI;
                if (i2 == 0) {
                    this.QVd7WzeM = 0;
                }
                l92UM8Ei.getClass();
                whjgU = l92UM8Ei.whjgU(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Skjdi skjdi : whjgU) {
            if (skjdi != null) {
                skjdi.resumeWith(RHta768t.f6rOkeW);
            }
        }
        if (cjpcii97 != null) {
            cjpcii97.LjzdkTaiR(-1);
        }
    }

    public abstract L92UM8Ei[] UgSSdblux();

    public final L92UM8Ei ezDzCv6() {
        L92UM8Ei l92UM8Ei;
        cJPcii97 cjpcii97;
        synchronized (this) {
            try {
                L92UM8Ei[] l92UM8EiArr = this.ADIKda;
                if (l92UM8EiArr == null) {
                    l92UM8EiArr = UgSSdblux();
                    this.ADIKda = l92UM8EiArr;
                } else if (this.AAWjF6fH >= l92UM8EiArr.length) {
                    Object[] copyOf = Arrays.copyOf(l92UM8EiArr, l92UM8EiArr.length * 2);
                    this.ADIKda = (L92UM8Ei[]) copyOf;
                    l92UM8EiArr = (L92UM8Ei[]) copyOf;
                }
                int i = this.QVd7WzeM;
                do {
                    l92UM8Ei = l92UM8EiArr[i];
                    if (l92UM8Ei == null) {
                        l92UM8Ei = l844Z();
                        l92UM8EiArr[i] = l92UM8Ei;
                    }
                    i++;
                    if (i >= l92UM8EiArr.length) {
                        i = 0;
                    }
                } while (!l92UM8Ei.f6rOkeW(this));
                this.QVd7WzeM = i;
                this.AAWjF6fH++;
                cjpcii97 = this.ETXmI;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (cjpcii97 != null) {
            cjpcii97.LjzdkTaiR(1);
        }
        return l92UM8Ei;
    }

    public abstract L92UM8Ei l844Z();

    public final cJPcii97 pCMOplmOO() {
        cJPcii97 cjpcii97;
        synchronized (this) {
            cjpcii97 = this.ETXmI;
            if (cjpcii97 == null) {
                int i = this.AAWjF6fH;
                cjpcii97 = new cJPcii97(1, Integer.MAX_VALUE, cLucnww.AAWjF6fH);
                cjpcii97.VqSO4Lt(Integer.valueOf(i));
                this.ETXmI = cjpcii97;
            }
        }
        return cjpcii97;
    }
}
