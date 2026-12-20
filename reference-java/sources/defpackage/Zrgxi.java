package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class Zrgxi implements Cloneable {
    public /* synthetic */ long[] AAWjF6fH;
    public /* synthetic */ boolean ADIKda;
    public /* synthetic */ int ETXmI;
    public /* synthetic */ Object[] QVd7WzeM;

    public Zrgxi(int i) {
        if (i == 0) {
            this.AAWjF6fH = EffectDef_AzTh91e.pCMOplmOO;
            this.QVd7WzeM = EffectDef_AzTh91e.ADIKda;
            return;
        }
        int i2 = i * 8;
        int i3 = 4;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 8;
        this.AAWjF6fH = new long[i5];
        this.QVd7WzeM = new Object[i5];
    }

    public final Object HFMOOd6dn(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ETXmI)) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.ADIKda) {
            long[] jArr = this.AAWjF6fH;
            Object[] objArr = this.QVd7WzeM;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != EffectDef_wUzRf.VqSO4Lt) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.ADIKda = false;
            this.ETXmI = i3;
        }
        return this.QVd7WzeM[i];
    }

    public final int UgSSdblux() {
        if (this.ADIKda) {
            int i = this.ETXmI;
            long[] jArr = this.AAWjF6fH;
            Object[] objArr = this.QVd7WzeM;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != EffectDef_wUzRf.VqSO4Lt) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.ADIKda = false;
            this.ETXmI = i2;
        }
        return this.ETXmI;
    }

    public final Object clone() {
        Object clone = super.clone();
        clone.getClass();
        Zrgxi zrgxi = (Zrgxi) clone;
        zrgxi.AAWjF6fH = (long[]) this.AAWjF6fH.clone();
        zrgxi.QVd7WzeM = (Object[]) this.QVd7WzeM.clone();
        return zrgxi;
    }

    public final long ezDzCv6(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.ETXmI)) {
            Analytics_hLre3N.wZgCypW(lwH0w.pCMOplmOO(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.ADIKda) {
            long[] jArr = this.AAWjF6fH;
            Object[] objArr = this.QVd7WzeM;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != EffectDef_wUzRf.VqSO4Lt) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.ADIKda = false;
            this.ETXmI = i3;
        }
        return this.AAWjF6fH[i];
    }

    public final void f6rOkeW() {
        int i = this.ETXmI;
        Object[] objArr = this.QVd7WzeM;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.ETXmI = 0;
        this.ADIKda = false;
    }

    public final void l844Z(long j) {
        int AAWjF6fH = EffectDef_AzTh91e.AAWjF6fH(this.ETXmI, j, this.AAWjF6fH);
        if (AAWjF6fH >= 0) {
            Object[] objArr = this.QVd7WzeM;
            Object obj = objArr[AAWjF6fH];
            Object obj2 = EffectDef_wUzRf.VqSO4Lt;
            if (obj != obj2) {
                objArr[AAWjF6fH] = obj2;
                this.ADIKda = true;
            }
        }
    }

    public final String toString() {
        if (UgSSdblux() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.ETXmI * 28);
        sb.append('{');
        int i = this.ETXmI;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(ezDzCv6(i2));
            sb.append('=');
            Object HFMOOd6dn = HFMOOd6dn(i2);
            if (HFMOOd6dn != sb) {
                sb.append(HFMOOd6dn);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final void ul9uLJUM(long j, Object obj) {
        Object obj2 = EffectDef_wUzRf.VqSO4Lt;
        int AAWjF6fH = EffectDef_AzTh91e.AAWjF6fH(this.ETXmI, j, this.AAWjF6fH);
        if (AAWjF6fH >= 0) {
            this.QVd7WzeM[AAWjF6fH] = obj;
            return;
        }
        int i = ~AAWjF6fH;
        int i2 = this.ETXmI;
        if (i < i2) {
            Object[] objArr = this.QVd7WzeM;
            if (objArr[i] == obj2) {
                this.AAWjF6fH[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.ADIKda) {
            long[] jArr = this.AAWjF6fH;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.QVd7WzeM;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.ADIKda = false;
                this.ETXmI = i3;
                i = ~EffectDef_AzTh91e.AAWjF6fH(i3, j, this.AAWjF6fH);
            }
        }
        int i5 = this.ETXmI;
        if (i5 >= this.AAWjF6fH.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int Ads_i8 = (1 << i7) - 12;
                if (i6 <= Ads_i8) {
                    i6 = Ads_i8;
                    break;
                }
                i7++;
            }
            int UI_i9 = i6 / 8;
            this.AAWjF6fH = Arrays.copyOf(this.AAWjF6fH, UI_i9);
            this.QVd7WzeM = Arrays.copyOf(this.QVd7WzeM, UI_i9);
        }
        int i10 = this.ETXmI;
        if (i10 - i != 0) {
            long[] jArr2 = this.AAWjF6fH;
            int i11 = i + 1;
            vgE25n5N.VIhQS3(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.QVd7WzeM;
            vgE25n5N.ABtCvv(i11, i, this.ETXmI, objArr3, objArr3);
        }
        this.AAWjF6fH[i] = j;
        this.QVd7WzeM[i] = obj;
        this.ETXmI++;
    }

    public final Object whjgU(long j) {
        Object obj;
        int AAWjF6fH = EffectDef_AzTh91e.AAWjF6fH(this.ETXmI, j, this.AAWjF6fH);
        if (AAWjF6fH < 0 || (obj = this.QVd7WzeM[AAWjF6fH]) == EffectDef_wUzRf.VqSO4Lt) {
            return null;
        }
        return obj;
    }

    public /* synthetic */ Zrgxi(Object obj) {
        this(10);
    }
}
