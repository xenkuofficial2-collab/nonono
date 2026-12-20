package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class kx1 {
    public hx1 ETXmI;
    public boolean HFMOOd6dn;
    public Object LyrUgTu;
    public hx1 QVd7WzeM;
    public int UgSSdblux;
    public final MediaCodec_q20 VqSO4Lt;
    public final MLInfer_a02 ezDzCv6;
    public long l844Z;
    public hx1 pCMOplmOO;
    public final rm0 ul9uLJUM;
    public long wZgCypW;
    public int yzolvGg;
    public final a7 f6rOkeW = new a7();
    public final o7 whjgU = new o7();
    public ArrayList K9OlLG = new ArrayList();
    public final hx1[] ADIKda = new hx1[2];
    public final hx1[] AAWjF6fH = new hx1[2];

    public kx1(MLInfer_a02 a02Var, rm0 rm0Var, MediaCodec_q20 q20Var) {
        this.ezDzCv6 = a02Var;
        this.ul9uLJUM = rm0Var;
        this.VqSO4Lt = q20Var;
    }

    public static w52 ezDzCv6(g8 g8Var, Object obj, long j, o7 o7Var, a7 a7Var) {
        g8Var.wZgCypW(obj, a7Var);
        g8Var.whjgU(a7Var.ezDzCv6, o7Var, 0L);
        g8Var.l844Z(obj);
        a7Var.UgSSdblux.getClass();
        g8Var.wZgCypW(obj, a7Var);
        a7Var.UgSSdblux.f6rOkeW(-1);
        return new w52(obj, j, -1);
    }

    public static final boolean yzolvGg(hx1[] hx1VarArr, long[] jArr, hx1 hx1Var, long j) {
        for (int i = 0; i < 2; i++) {
            hx1 hx1Var2 = hx1VarArr[i];
            if (hx1Var2 != null) {
                for (hx1 hx1Var3 = hx1Var.yzolvGg; hx1Var3 != null; hx1Var3 = hx1Var3.yzolvGg) {
                    if (hx1Var3 == hx1Var2) {
                        return true;
                    }
                }
                if (hx1Var2 != hx1Var) {
                    continue;
                } else {
                    long j2 = jArr[i];
                    if (j2 == Long.MIN_VALUE || j2 >= j) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean AAWjF6fH(g8 g8Var, w52 w52Var) {
        if (!w52Var.whjgU() && w52Var.l844Z == -1) {
            Object obj = w52Var.f6rOkeW;
            int i = g8Var.wZgCypW(obj, this.f6rOkeW).ezDzCv6;
            if (g8Var.whjgU(i, this.whjgU, 0L).ETXmI == g8Var.l844Z(obj)) {
                return true;
            }
        }
        return false;
    }

    public final jx1 ADIKda(g8 g8Var, Object obj, long j, long j2, long j3, long j4) {
        a7 a7Var = this.f6rOkeW;
        g8Var.wZgCypW(obj, a7Var);
        a7Var.getClass();
        w52 w52Var = new w52(obj, j4, -1);
        boolean Ads_z = !w52Var.whjgU();
        boolean AAWjF6fH = AAWjF6fH(g8Var, w52Var);
        boolean QVd7WzeM = QVd7WzeM(g8Var, w52Var, Ads_z);
        long ETXmI = ETXmI(g8Var, w52Var);
        return new jx1(w52Var, (ETXmI == -9223372036854775807L || j < ETXmI) ? j : Math.max(0L, (-1) + ETXmI), j2, j3, ETXmI, Ads_z, AAWjF6fH, QVd7WzeM);
    }

    public final long ETXmI(g8 g8Var, w52 w52Var) {
        Object obj = w52Var.f6rOkeW;
        a7 a7Var = this.f6rOkeW;
        g8Var.wZgCypW(obj, a7Var);
        if (w52Var.whjgU()) {
            return a7Var.whjgU(w52Var.whjgU, w52Var.ezDzCv6);
        }
        int i = w52Var.l844Z;
        if (i == -1) {
            return a7Var.ul9uLJUM;
        }
        a7Var.UgSSdblux.f6rOkeW(i).getClass();
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0194 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jx1 HFMOOd6dn(g8 g8Var, hx1 hx1Var, long j) {
        int i;
        KHmGwwjzt f6rOkeW;
        int i2;
        int[] iArr;
        int i3;
        g8 g8Var2;
        a7 a7Var;
        long j2;
        long j3;
        Pair LyrUgTu;
        int i4;
        g8 g8Var3;
        o7 o7Var;
        Object obj;
        long j4;
        long j5;
        a7 a7Var2;
        long j6;
        long j7;
        Pair LyrUgTu2;
        o7 o7Var2;
        jx1 jx1Var = hx1Var.HFMOOd6dn;
        long j8 = hx1Var.K9OlLG;
        long j9 = jx1Var.l844Z;
        boolean Ads_z = jx1Var.UgSSdblux;
        long j10 = (j8 + j9) - j;
        w52 w52Var = jx1Var.f6rOkeW;
        a7 a7Var3 = this.f6rOkeW;
        long j11 = -9223372036854775807L;
        if (Ads_z) {
            Object obj2 = w52Var.f6rOkeW;
            int l844Z = g8Var.l844Z(obj2);
            int i5 = this.UgSSdblux;
            boolean z2 = this.HFMOOd6dn;
            a7 a7Var4 = this.f6rOkeW;
            o7 o7Var3 = this.whjgU;
            int ETXmI = g8Var.ETXmI(l844Z, a7Var4, o7Var3, i5, z2);
            if (ETXmI == -1) {
                return null;
            }
            int i6 = g8Var.ul9uLJUM(ETXmI, a7Var4, true).ezDzCv6;
            Object obj3 = a7Var4.whjgU;
            obj3.getClass();
            long j12 = w52Var.ul9uLJUM;
            if (g8Var.whjgU(i6, o7Var3, 0L).QVd7WzeM == ETXmI) {
                int i7 = a7Var4.ezDzCv6;
                if (a7Var4.ul9uLJUM == -9223372036854775807L) {
                    g8Var.whjgU(i7, o7Var3, 0L);
                    if (o7Var3.HFMOOd6dn && !o7Var3.ADIKda) {
                        j4 = Math.max(0L, j10);
                        LyrUgTu2 = g8Var.LyrUgTu(o7Var3, a7Var4, i6, -9223372036854775807L, j4);
                        if (LyrUgTu2 != null) {
                            return null;
                        }
                        Object obj4 = LyrUgTu2.first;
                        long longValue = ((Long) LyrUgTu2.second).longValue();
                        hx1 hx1Var2 = hx1Var.yzolvGg;
                        if (hx1Var2 == null || !hx1Var2.whjgU.equals(obj4)) {
                            long l844Z2 = l844Z(obj4);
                            if (l844Z2 == -1) {
                                l844Z2 = this.l844Z;
                                o7Var2 = o7Var3;
                                this.l844Z = l844Z2 + 1;
                            } else {
                                o7Var2 = o7Var3;
                            }
                            g8Var3 = g8Var;
                            obj = obj4;
                            j7 = -9223372036854775807L;
                            a7Var2 = a7Var4;
                            o7Var = o7Var2;
                            j6 = l844Z2;
                            j5 = longValue;
                        } else {
                            o7Var = o7Var3;
                            obj = obj4;
                            a7Var2 = a7Var4;
                            j6 = hx1Var2.HFMOOd6dn.f6rOkeW.ul9uLJUM;
                            j5 = longValue;
                            g8Var3 = g8Var;
                            j7 = -9223372036854775807L;
                        }
                    }
                }
                j4 = -9223372036854775807L;
                LyrUgTu2 = g8Var.LyrUgTu(o7Var3, a7Var4, i6, -9223372036854775807L, j4);
                if (LyrUgTu2 != null) {
                }
            } else {
                g8Var3 = g8Var;
                o7Var = o7Var3;
                obj = obj3;
                j4 = -9223372036854775807L;
                j5 = 0;
                a7Var2 = a7Var4;
                j6 = j12;
                j7 = 0;
            }
            w52 ezDzCv6 = ezDzCv6(g8Var3, obj, j6, o7Var, a7Var2);
            a7 a7Var5 = a7Var2;
            if (j7 != -9223372036854775807L && jx1Var.ul9uLJUM != -9223372036854775807L) {
                g8Var3.wZgCypW(obj2, a7Var5).UgSSdblux.getClass();
                a7Var5.UgSSdblux.getClass();
            }
            Object obj5 = ezDzCv6.f6rOkeW;
            g8Var3.wZgCypW(obj5, a7Var3);
            boolean whjgU = ezDzCv6.whjgU();
            long j13 = ezDzCv6.ul9uLJUM;
            return whjgU ? pCMOplmOO(g8Var3, obj5, -1, -1, j7, j13) : ADIKda(g8Var3, obj5, j5, j4, j7, j13);
        }
        Object obj6 = w52Var.f6rOkeW;
        g8Var.wZgCypW(obj6, a7Var3);
        if (w52Var.whjgU()) {
            int Ads_i8 = w52Var.whjgU;
            if (a7Var3.UgSSdblux.f6rOkeW(Ads_i8).f6rOkeW == -1) {
                return null;
            }
            int UI_i9 = w52Var.ezDzCv6;
            KHmGwwjzt f6rOkeW2 = a7Var3.UgSSdblux.f6rOkeW(Ads_i8);
            int i10 = UI_i9 + 1;
            while (true) {
                int[] iArr2 = f6rOkeW2.ul9uLJUM;
                if (i10 >= iArr2.length || (i4 = iArr2[i10]) == 0 || i4 == 1) {
                    break;
                }
                i10++;
            }
            long j14 = jx1Var.ul9uLJUM;
            if (i10 < 0) {
                return pCMOplmOO(g8Var, obj6, Ads_i8, i10, j14, w52Var.ul9uLJUM);
            }
            if (j14 == -9223372036854775807L) {
                int i11 = a7Var3.ezDzCv6;
                long j15 = a7Var3.ul9uLJUM;
                o7 o7Var4 = this.whjgU;
                if (j15 == -9223372036854775807L) {
                    g8Var.whjgU(i11, o7Var4, 0L);
                    if (o7Var4.HFMOOd6dn && !o7Var4.ADIKda) {
                        j3 = Math.max(0L, j10);
                        g8Var2 = g8Var;
                        a7Var = a7Var3;
                        LyrUgTu = g8Var2.LyrUgTu(o7Var4, a7Var, a7Var3.ezDzCv6, -9223372036854775807L, j3);
                        if (LyrUgTu != null) {
                            return null;
                        }
                        j11 = j3;
                        j2 = -9223372036854775807L;
                        j14 = ((Long) LyrUgTu.second).longValue();
                    }
                }
                j3 = -9223372036854775807L;
                g8Var2 = g8Var;
                a7Var = a7Var3;
                LyrUgTu = g8Var2.LyrUgTu(o7Var4, a7Var, a7Var3.ezDzCv6, -9223372036854775807L, j3);
                if (LyrUgTu != null) {
                }
            } else {
                g8Var2 = g8Var;
                a7Var = a7Var3;
                j2 = j14;
            }
            g8Var2.wZgCypW(obj6, a7Var);
            a7Var.UgSSdblux.f6rOkeW(Ads_i8).getClass();
            a7Var.UgSSdblux.f6rOkeW(Ads_i8).getClass();
            return ADIKda(g8Var2, obj6, Math.max(0L, j14), j11, j2, w52Var.ul9uLJUM);
        }
        int i12 = w52Var.l844Z;
        if (i12 != -1) {
            a7Var3.UgSSdblux.getClass();
            if (i12 == -1) {
                a7Var3.UgSSdblux.f6rOkeW(-1);
                i = -1;
                f6rOkeW = a7Var3.UgSSdblux.f6rOkeW(i);
                i2 = 0;
                while (true) {
                    iArr = f6rOkeW.ul9uLJUM;
                    if (i2 >= iArr.length || (i3 = iArr[i2]) == 0 || i3 == 1) {
                        break;
                    }
                    i2++;
                }
                a7Var3.ezDzCv6(i);
                if (i2 == a7Var3.UgSSdblux.f6rOkeW(i).f6rOkeW) {
                    return pCMOplmOO(g8Var, obj6, i, i2, j9, w52Var.ul9uLJUM);
                }
                g8Var.wZgCypW(obj6, a7Var3);
                a7Var3.UgSSdblux.f6rOkeW(i).getClass();
                a7Var3.UgSSdblux.f6rOkeW(i).getClass();
                return ADIKda(g8Var, obj6, 0L, -9223372036854775807L, j9, w52Var.ul9uLJUM);
            }
        }
        i = i12;
        f6rOkeW = a7Var3.UgSSdblux.f6rOkeW(i);
        i2 = 0;
        while (true) {
            iArr = f6rOkeW.ul9uLJUM;
            if (i2 >= iArr.length) {
                break;
            }
            break;
            i2++;
        }
        a7Var3.ezDzCv6(i);
        if (i2 == a7Var3.UgSSdblux.f6rOkeW(i).f6rOkeW) {
        }
    }

    public final void K9OlLG(hu1 hu1Var) {
        hu1Var.getClass();
        qLct9R1Ik();
    }

    public final hx1 LjzdkTaiR() {
        hx1 hx1Var;
        hx1 hx1Var2;
        if (this.pCMOplmOO == null) {
            return null;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            hx1Var = this.pCMOplmOO;
            if (i2 >= 2) {
                break;
            }
            hx1[] hx1VarArr = this.ADIKda;
            if (hx1Var.equals(hx1VarArr[i2])) {
                hx1VarArr[i2] = this.pCMOplmOO.yzolvGg;
            }
            i2++;
        }
        hx1Var.getClass();
        while (true) {
            hx1Var2 = this.pCMOplmOO;
            if (i >= 2) {
                break;
            }
            hx1[] hx1VarArr2 = this.AAWjF6fH;
            if (hx1Var2.equals(hx1VarArr2[i])) {
                hx1VarArr2[i] = this.pCMOplmOO.yzolvGg;
            }
            i++;
        }
        hx1Var2.getClass();
        hx1Var2.pCMOplmOO();
        int i3 = this.yzolvGg - 1;
        this.yzolvGg = i3;
        if (i3 == 0) {
            this.QVd7WzeM = null;
            hx1 hx1Var3 = this.pCMOplmOO;
            this.LyrUgTu = hx1Var3.whjgU;
            this.wZgCypW = hx1Var3.HFMOOd6dn.f6rOkeW.ul9uLJUM;
        }
        this.pCMOplmOO = this.pCMOplmOO.yzolvGg;
        ul9uLJUM();
        return this.pCMOplmOO;
    }

    public final int LyrUgTu(g8 g8Var, int i) {
        this.UgSSdblux = i;
        return UgSSdblux(g8Var);
    }

    public final hx1 O6GpiiET() {
        for (hx1 hx1Var = this.pCMOplmOO; hx1Var != null; hx1Var = hx1Var.yzolvGg) {
            for (int i = 0; i < 2; i++) {
                if (hx1Var == this.ADIKda[i]) {
                    return hx1Var;
                }
            }
        }
        return null;
    }

    public final boolean QVd7WzeM(g8 g8Var, w52 w52Var, boolean Ads_z) {
        int l844Z = g8Var.l844Z(w52Var.f6rOkeW);
        a7 a7Var = this.f6rOkeW;
        int i = g8Var.ul9uLJUM(l844Z, a7Var, false).ezDzCv6;
        o7 o7Var = this.whjgU;
        return !g8Var.whjgU(i, o7Var, 0L).HFMOOd6dn && g8Var.ETXmI(l844Z, a7Var, o7Var, this.UgSSdblux, this.HFMOOd6dn) == -1 && Ads_z;
    }

    public final int UgSSdblux(g8 g8Var) {
        g8 g8Var2;
        hx1 hx1Var;
        hx1 hx1Var2 = this.pCMOplmOO;
        if (hx1Var2 == null) {
            return 0;
        }
        int l844Z = g8Var.l844Z(hx1Var2.whjgU);
        while (true) {
            g8Var2 = g8Var;
            l844Z = g8Var2.ETXmI(l844Z, this.f6rOkeW, this.whjgU, this.UgSSdblux, this.HFMOOd6dn);
            while (true) {
                hx1Var = hx1Var2.yzolvGg;
                if (hx1Var == null || hx1Var2.HFMOOd6dn.UgSSdblux) {
                    break;
                }
                hx1Var2 = hx1Var;
            }
            if (l844Z == -1 || hx1Var == null || g8Var2.l844Z(hx1Var.whjgU) != l844Z) {
                break;
            }
            hx1Var2 = hx1Var;
            g8Var = g8Var2;
        }
        int kYyJL6z = kYyJL6z(hx1Var2);
        hx1Var2.HFMOOd6dn = f6rOkeW(g8Var2, hx1Var2.HFMOOd6dn);
        return kYyJL6z;
    }

    public final void VqSO4Lt(long j) {
        hx1 hx1Var = this.QVd7WzeM;
        if (hx1Var != null) {
            PoseTrack_ATPsxy9L.QsFrG(hx1Var.yzolvGg == null);
            if (hx1Var.l844Z) {
                hx1Var.f6rOkeW.f6rOkeW(j - hx1Var.K9OlLG);
            }
        }
    }

    public final void efpUr() {
        if (this.yzolvGg == 0) {
            return;
        }
        hx1 hx1Var = this.pCMOplmOO;
        hx1Var.getClass();
        this.LyrUgTu = hx1Var.whjgU;
        this.wZgCypW = hx1Var.HFMOOd6dn.f6rOkeW.ul9uLJUM;
        while (hx1Var != null) {
            hx1Var.pCMOplmOO();
            hx1Var = hx1Var.yzolvGg;
        }
        this.pCMOplmOO = null;
        this.QVd7WzeM = null;
        Arrays.fill(this.ADIKda, (Object) null);
        Arrays.fill(this.AAWjF6fH, (Object) null);
        this.yzolvGg = 0;
        ul9uLJUM();
    }

    public final jx1 f6rOkeW(g8 g8Var, jx1 jx1Var) {
        w52 w52Var = jx1Var.f6rOkeW;
        boolean whjgU = w52Var.whjgU();
        int i = w52Var.l844Z;
        boolean Ads_z = !whjgU && i == -1;
        boolean AAWjF6fH = AAWjF6fH(g8Var, w52Var);
        boolean QVd7WzeM = QVd7WzeM(g8Var, w52Var, Ads_z);
        long ETXmI = ETXmI(g8Var, w52Var);
        Object obj = w52Var.f6rOkeW;
        a7 a7Var = this.f6rOkeW;
        g8Var.wZgCypW(obj, a7Var);
        if (w52Var.whjgU()) {
            a7Var.ezDzCv6(w52Var.whjgU);
        } else if (i != -1) {
            a7Var.ezDzCv6(i);
        }
        return new jx1(w52Var, jx1Var.whjgU, jx1Var.ezDzCv6, jx1Var.ul9uLJUM, ETXmI, Ads_z, AAWjF6fH, QVd7WzeM);
    }

    public final int kYyJL6z(hx1 hx1Var) {
        hx1[] hx1VarArr;
        hx1[] hx1VarArr2;
        hx1Var.getClass();
        int i = 0;
        if (hx1Var == this.QVd7WzeM) {
            return 0;
        }
        this.QVd7WzeM = hx1Var;
        int i2 = 0;
        while (true) {
            hx1Var = hx1Var.yzolvGg;
            if (hx1Var == null) {
                break;
            }
            int i3 = 0;
            while (true) {
                hx1VarArr = this.AAWjF6fH;
                hx1VarArr2 = this.ADIKda;
                if (i3 >= 2) {
                    break;
                }
                if (hx1Var == hx1VarArr2[i3]) {
                    hx1 hx1Var2 = this.pCMOplmOO;
                    hx1VarArr2[i3] = hx1Var2;
                    hx1VarArr[i3] = hx1Var2;
                    i2 = 3;
                }
                i3++;
            }
            for (int i4 = 0; i4 < 2; i4++) {
                if (hx1Var == hx1VarArr[i4]) {
                    hx1VarArr[i4] = hx1VarArr2[i4];
                    i2 |= 2;
                }
            }
            hx1Var.pCMOplmOO();
            this.yzolvGg--;
        }
        hx1 hx1Var3 = this.QVd7WzeM;
        hx1Var3.getClass();
        if (hx1Var3.yzolvGg != null) {
            hx1Var3.QVd7WzeM();
            hx1Var3.yzolvGg = null;
            while (true) {
                Graphics_o35Jb o35jb = hx1Var3.wZgCypW;
                if (i >= o35jb.AAWjF6fH) {
                    break;
                }
                o35jb.Nz1TwXGk(i);
                LyWrbTPVj lyWrbTPVj = ((LyWrbTPVj[]) hx1Var3.wZgCypW.ETXmI)[i];
                i++;
            }
        }
        ul9uLJUM();
        return i2;
    }

    public final long l844Z(Object obj) {
        for (int i = 0; i < this.K9OlLG.size(); i++) {
            hx1 hx1Var = (hx1) this.K9OlLG.get(i);
            if (hx1Var.whjgU.equals(obj)) {
                return hx1Var.HFMOOd6dn.f6rOkeW.ul9uLJUM;
            }
        }
        return -1L;
    }

    public final hx1 nccOKIk2y(v52 v52Var) {
        for (int i = 0; i < this.K9OlLG.size(); i++) {
            hx1 hx1Var = (hx1) this.K9OlLG.get(i);
            if (hx1Var.f6rOkeW == v52Var) {
                return hx1Var;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        r13.UgSSdblux.getClass();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final jx1 pCMOplmOO(g8 g8Var, Object obj, int i, int i2, long j, long j2) {
        int i3;
        w52 w52Var = new w52(obj, i, i2, j2, -1);
        a7 a7Var = this.f6rOkeW;
        long whjgU = g8Var.wZgCypW(obj, a7Var).whjgU(i, i2);
        KHmGwwjzt f6rOkeW = a7Var.UgSSdblux.f6rOkeW(i);
        int i4 = 0;
        while (true) {
            int[] iArr = f6rOkeW.ul9uLJUM;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        a7Var.ezDzCv6(i);
        long j3 = 0;
        if (whjgU != -9223372036854775807L && whjgU <= 0) {
            j3 = Math.max(0L, (-1) + whjgU);
        }
        return new jx1(w52Var, j3, -9223372036854775807L, j, whjgU, false, false, false);
    }

    public final void qLct9R1Ik() {
        if (this.K9OlLG.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.K9OlLG.size(); i++) {
            ((hx1) this.K9OlLG.get(i)).pCMOplmOO();
        }
        this.K9OlLG = arrayList;
        this.ETXmI = null;
        u7AVZt5();
    }

    public final hx1 rGxYDgGQl() {
        return this.pCMOplmOO;
    }

    public final hx1 rj2oTU() {
        return this.QVd7WzeM;
    }

    public final void u7AVZt5() {
        hx1 hx1Var = this.ETXmI;
        if (hx1Var == null || hx1Var.ezDzCv6()) {
            this.ETXmI = null;
            for (int i = 0; i < this.K9OlLG.size(); i++) {
                hx1 hx1Var2 = (hx1) this.K9OlLG.get(i);
                if (!hx1Var2.ezDzCv6()) {
                    this.ETXmI = hx1Var2;
                    return;
                }
            }
        }
    }

    public final void ul9uLJUM() {
        d41 d41Var = h41.AAWjF6fH;
        c41 c41Var = new c41(4);
        for (hx1 hx1Var = this.pCMOplmOO; hx1Var != null; hx1Var = hx1Var.yzolvGg) {
            c41Var.f6rOkeW(hx1Var.HFMOOd6dn.f6rOkeW);
        }
        hx1 hx1Var2 = this.ADIKda[0];
        this.ul9uLJUM.HFMOOd6dn(new WorkMgr_Kbtp3P(27, this, c41Var, hx1Var2 == null ? null : hx1Var2.HFMOOd6dn.f6rOkeW));
    }

    public final hx1 v1apS() {
        for (hx1 hx1Var = this.pCMOplmOO; hx1Var != null; hx1Var = hx1Var.yzolvGg) {
            for (int i = 0; i < 2; i++) {
                if (hx1Var == this.AAWjF6fH[i]) {
                    return hx1Var;
                }
            }
        }
        return null;
    }

    public final int wG8XtF(g8 g8Var, long j, long[] jArr, long[] jArr2) {
        long j2;
        jx1 jx1Var;
        int i;
        jx1 f6rOkeW;
        jx1 jx1Var2;
        g8 g8Var2 = g8Var;
        hx1 hx1Var = this.pCMOplmOO;
        hx1 hx1Var2 = null;
        while (hx1Var != null) {
            jx1 jx1Var3 = hx1Var.HFMOOd6dn;
            w52 w52Var = jx1Var3.f6rOkeW;
            if (hx1Var2 != null) {
                jx1 HFMOOd6dn = HFMOOd6dn(g8Var2, hx1Var2, j);
                if (HFMOOd6dn != null) {
                    long j3 = jx1Var3.ezDzCv6;
                    if (w52Var.equals(HFMOOd6dn.f6rOkeW)) {
                        long j4 = jx1Var3.whjgU;
                        j2 = -9223372036854775807L;
                        long j5 = HFMOOd6dn.whjgU;
                        if (j4 == j5) {
                            jx1Var = jx1Var3;
                            i = 0;
                        } else if (j3 != -9223372036854775807L) {
                            jx1Var = jx1Var3;
                            i = 0;
                            long j6 = HFMOOd6dn.ezDzCv6;
                            if (j6 != -9223372036854775807L) {
                                if (Math.abs((j5 - j6) - (j4 - j3)) >= 5000000) {
                                }
                            }
                        }
                        f6rOkeW = j4 != j5 ? HFMOOd6dn.f6rOkeW(j4, j3) : HFMOOd6dn;
                        jx1Var2 = jx1Var;
                    }
                }
                return kYyJL6z(hx1Var2);
            }
            f6rOkeW = f6rOkeW(g8Var2, jx1Var3);
            jx1Var2 = jx1Var3;
            j2 = -9223372036854775807L;
            i = 0;
            long j7 = jx1Var2.ul9uLJUM;
            hx1Var.HFMOOd6dn = j7 == f6rOkeW.ul9uLJUM ? f6rOkeW : new jx1(f6rOkeW.f6rOkeW, f6rOkeW.whjgU, f6rOkeW.ezDzCv6, j7, f6rOkeW.l844Z, f6rOkeW.UgSSdblux, f6rOkeW.HFMOOd6dn, f6rOkeW.pCMOplmOO);
            long j8 = jx1Var2.l844Z;
            long j9 = f6rOkeW.l844Z;
            if (j8 != j9) {
                long j10 = j9 == j2 ? Long.MAX_VALUE : j9 + hx1Var.K9OlLG;
                boolean yzolvGg = yzolvGg(this.ADIKda, jArr, hx1Var, j10);
                boolean yzolvGg2 = yzolvGg(this.AAWjF6fH, jArr2, hx1Var, j10);
                int kYyJL6z = kYyJL6z(hx1Var);
                if (kYyJL6z != 0) {
                    return kYyJL6z;
                }
                int i2 = (!yzolvGg || (j8 == j2 && w52Var.l844Z == -1)) ? i : 1;
                return yzolvGg2 ? i2 | 2 : i2;
            }
            hx1Var2 = hx1Var;
            hx1Var = hx1Var.yzolvGg;
            g8Var2 = g8Var;
        }
        return 0;
    }

    public final int wZgCypW(g8 g8Var, boolean Ads_z) {
        this.HFMOOd6dn = Ads_z;
        return UgSSdblux(g8Var);
    }

    public final w52 whjgU(dy1 dy1Var, g8 g8Var, Object obj, boolean Ads_z, boolean z2) {
        long l844Z;
        int l844Z2;
        a7 a7Var = this.f6rOkeW;
        int i = g8Var.wZgCypW(obj, a7Var).ezDzCv6;
        Object obj2 = this.LyrUgTu;
        if (obj2 == null || (l844Z2 = g8Var.l844Z(obj2)) == -1 || g8Var.ul9uLJUM(l844Z2, a7Var, false).ezDzCv6 != i) {
            hx1 hx1Var = this.pCMOplmOO;
            while (true) {
                if (hx1Var == null) {
                    hx1 hx1Var2 = this.pCMOplmOO;
                    while (true) {
                        if (hx1Var2 != null) {
                            int l844Z3 = g8Var.l844Z(hx1Var2.whjgU);
                            if (l844Z3 != -1 && g8Var.ul9uLJUM(l844Z3, a7Var, false).ezDzCv6 == i) {
                                l844Z = hx1Var2.HFMOOd6dn.f6rOkeW.ul9uLJUM;
                                break;
                            }
                            hx1Var2 = hx1Var2.yzolvGg;
                        } else {
                            l844Z = l844Z(obj);
                            if (l844Z == -1) {
                                l844Z = this.l844Z;
                                this.l844Z = 1 + l844Z;
                                if (this.pCMOplmOO == null) {
                                    this.LyrUgTu = obj;
                                    this.wZgCypW = l844Z;
                                }
                            }
                        }
                    }
                } else {
                    if (hx1Var.whjgU.equals(obj)) {
                        l844Z = hx1Var.HFMOOd6dn.f6rOkeW.ul9uLJUM;
                        break;
                    }
                    hx1Var = hx1Var.yzolvGg;
                }
            }
        } else {
            l844Z = this.wZgCypW;
        }
        if (!Ads_z && !z2) {
            w52 w52Var = dy1Var.whjgU;
            w52 ezDzCv6 = ezDzCv6(g8Var, obj, l844Z, this.whjgU, a7Var);
            if (w52Var.whjgU() && w52Var.equals(ezDzCv6)) {
                return w52Var;
            }
            g8Var.wZgCypW(obj, a7Var);
            return new w52(obj, l844Z, -1);
        }
        g8Var.wZgCypW(obj, a7Var);
        int i2 = a7Var.ezDzCv6;
        o7 o7Var = this.whjgU;
        g8Var.whjgU(i2, o7Var, 0L);
        for (int l844Z4 = g8Var.l844Z(obj); l844Z4 >= o7Var.QVd7WzeM; l844Z4--) {
            g8Var.ul9uLJUM(l844Z4, a7Var, true);
            a7Var.UgSSdblux.getClass();
            a7Var.UgSSdblux.f6rOkeW(-1);
        }
        return ezDzCv6(g8Var, obj, l844Z, o7Var, a7Var);
    }
}
