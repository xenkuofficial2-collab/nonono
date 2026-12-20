package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class KKgnQBVoY implements F9alLhgA {
    public final int AAWjF6fH;
    public final lhwsVXj ADIKda;
    public final long ETXmI;
    public final tL4bkQ QVd7WzeM;
    public final long yzolvGg;

    public KKgnQBVoY(lhwsVXj lhwsvxj, int i, tL4bkQ tl4bkq, long j, long j2) {
        this.ADIKda = lhwsvxj;
        this.AAWjF6fH = i;
        this.QVd7WzeM = tl4bkq;
        this.ETXmI = j;
        this.yzolvGg = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Dfvufy f6rOkeW(sm6AP4URp sm6ap4urp, kHWqQYCGQ khwqqycgq, int i) {
        ps1 ps1Var = khwqqycgq.v1apS;
        Dfvufy dfvufy = ps1Var == null ? null : ps1Var.ETXmI;
        if (dfvufy != null && dfvufy.AAWjF6fH) {
            int[] iArr = dfvufy.ETXmI;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = dfvufy.LyrUgTu;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (sm6ap4urp.rGxYDgGQl >= dfvufy.yzolvGg) {
                    return dfvufy;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (sm6ap4urp.rGxYDgGQl >= dfvufy.yzolvGg) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.F9alLhgA
    public final void ADIKda(w42 w42Var) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.ADIKda.f6rOkeW()) {
            HD8eqgbgE hD8eqgbgE = (HD8eqgbgE) UI_UCRH6ME.AAWjF6fH().AAWjF6fH;
            if (hD8eqgbgE == null || hD8eqgbgE.AAWjF6fH) {
                sm6AP4URp sm6ap4urp = (sm6AP4URp) this.ADIKda.qLct9R1Ik.get(this.QVd7WzeM);
                if (sm6ap4urp != null) {
                    Object obj = sm6ap4urp.AAWjF6fH;
                    if (obj instanceof kHWqQYCGQ) {
                        kHWqQYCGQ khwqqycgq = (kHWqQYCGQ) obj;
                        int i5 = 0;
                        boolean Ads_z = this.ETXmI > 0;
                        int i6 = khwqqycgq.VqSO4Lt;
                        int i7 = 100;
                        if (hD8eqgbgE != null) {
                            Ads_z &= hD8eqgbgE.QVd7WzeM;
                            int Ads_i8 = hD8eqgbgE.ETXmI;
                            int UI_i9 = hD8eqgbgE.yzolvGg;
                            i = hD8eqgbgE.ADIKda;
                            if (khwqqycgq.v1apS != null && !khwqqycgq.ul9uLJUM()) {
                                Dfvufy f6rOkeW = f6rOkeW(sm6ap4urp, khwqqycgq, this.AAWjF6fH);
                                if (f6rOkeW == null) {
                                    return;
                                }
                                boolean z2 = f6rOkeW.QVd7WzeM && this.ETXmI > 0;
                                UI_i9 = f6rOkeW.yzolvGg;
                                Ads_z = z2;
                            }
                            i3 = Ads_i8;
                            i2 = UI_i9;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        lhwsVXj lhwsvxj = this.ADIKda;
                        int i10 = -1;
                        if (w42Var.AAWjF6fH()) {
                            i4 = 0;
                        } else {
                            if (!w42Var.ul9uLJUM) {
                                Exception HFMOOd6dn = w42Var.HFMOOd6dn();
                                if (HFMOOd6dn instanceof TXjpR0) {
                                    Status status = ((TXjpR0) HFMOOd6dn).ADIKda;
                                    i7 = status.ADIKda;
                                    NmSZyOoG nmSZyOoG = status.ETXmI;
                                    if (nmSZyOoG != null) {
                                        i5 = nmSZyOoG.AAWjF6fH;
                                        i4 = i7;
                                    }
                                } else {
                                    i4 = 101;
                                    i5 = -1;
                                }
                            }
                            i4 = i7;
                            i5 = -1;
                        }
                        if (Ads_z) {
                            long j3 = this.ETXmI;
                            long j4 = this.yzolvGg;
                            long currentTimeMillis = System.currentTimeMillis();
                            i10 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        int i11 = i10;
                        lhwsvxj.getClass();
                        uJHfVU2qL ujhfvu2ql = new uJHfVU2qL(new FGGPMDV(this.AAWjF6fH, i4, i5, j, j2, null, null, i6, i11), i, i3, i2);
                        PtZjJ ptZjJ = lhwsvxj.O6GpiiET;
                        ptZjJ.sendMessage(ptZjJ.obtainMessage(18, ujhfvu2ql));
                    }
                }
            }
        }
    }
}
