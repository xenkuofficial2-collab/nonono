package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class p62 implements v52, eDfWaj {
    public static final i42 NypfFTf;
    public static final Map udFZ2CUi;
    public final th1 AAWjF6fH;
    public final Uri ADIKda;
    public long BeCsUfuE;
    public int DeqBrqJkz;
    public final c62 ETXmI;
    public int HyZdy;
    public q9tsaq IexGxNR;
    public boolean JDp16;
    public final long K9OlLG;
    public final r62 LyrUgTu;
    public UI_iu0 Nz1TwXGk;
    public final Model3D_ts1 QVd7WzeM;
    public final long VqSO4Lt;
    public j6SagOvF efpUr;
    public boolean j8bBm6Bc;
    public boolean jFnKp;
    public boolean lfEweIeJ;
    public u52 nccOKIk2y;
    public boolean nxY6Wnl;
    public boolean rDKpR1;
    public final UI_SfPYoFu rj2oTU;
    public final m62 u7AVZt5;
    public boolean vnhhF08tq;
    public final mbcmDHmU wZgCypW;
    public final WorkMgr_kKz4q yzolvGg;
    public final UI_un0 qLct9R1Ik = new UI_un0(3);
    public final p60 rGxYDgGQl = new p60();
    public final XKlkEH0n O6GpiiET = new XKlkEH0n(this, 3);
    public final XKlkEH0n v1apS = new XKlkEH0n(this, 1);
    public final Handler LjzdkTaiR = to0.K9OlLG();
    public o62[] wDcZsq = new o62[0];
    public t62[] YjE2wtb2 = new t62[0];
    public k62[] wG8XtF = new k62[0];
    public final ArrayList kYyJL6z = new ArrayList();

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        udFZ2CUi = Collections.unmodifiableMap(hashMap);
        f32 f32Var = new f32();
        f32Var.f6rOkeW = "icy";
        f32Var.l844Z("application/x-icy");
        NypfFTf = new i42(f32Var);
    }

    public p62(Uri uri, th1 th1Var, UI_SfPYoFu sfPYoFu, Model3D_ts1 ts1Var, WorkMgr_kKz4q kkz4q, c62 c62Var, r62 r62Var, mbcmDHmU mbcmdhmu, int i, long j) {
        this.ADIKda = uri;
        this.AAWjF6fH = th1Var;
        this.QVd7WzeM = ts1Var;
        this.yzolvGg = kkz4q;
        this.ETXmI = c62Var;
        this.LyrUgTu = r62Var;
        this.wZgCypW = mbcmdhmu;
        this.K9OlLG = i;
        this.rj2oTU = sfPYoFu;
        this.VqSO4Lt = j;
        m62 m62Var = new m62();
        m62Var.f6rOkeW = 1;
        m62Var.ezDzCv6 = -9223372036854775807L;
        this.u7AVZt5 = m62Var;
        this.HyZdy = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6  */
    @Override // defpackage.v52
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long AAWjF6fH(long j) {
        boolean Ads_z;
        boolean z2;
        boolean K9OlLG;
        int i;
        int i2;
        int i3;
        ArrayList arrayList = this.kYyJL6z;
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            i62 i62Var = (i62) obj;
            i62Var.l844Z.clear();
            i62Var.HFMOOd6dn = null;
            i62Var.pCMOplmOO = -9223372036854775807L;
            i62Var.ADIKda = false;
            i62Var.AAWjF6fH = false;
            i62Var.ul9uLJUM.f6rOkeW();
        }
        kYyJL6z();
        boolean[] zArr = (boolean[]) this.Nz1TwXGk.QVd7WzeM;
        long j2 = true != this.IexGxNR.ul9uLJUM() ? 0L : j;
        m62 m62Var = this.u7AVZt5;
        boolean whjgU = m62Var.whjgU();
        boolean z3 = m62Var.whjgU == j2;
        int i6 = this.HyZdy;
        if (!m62Var.whjgU() && i6 != 7 && (m62Var.f6rOkeW() || (i3 = m62Var.f6rOkeW) == 2 || i3 == 5)) {
            int length = this.YjE2wtb2.length;
            int i7 = 0;
            while (i7 < length) {
                t62 t62Var = this.YjE2wtb2[i7];
                if (!this.wG8XtF[i7].ul9uLJUM.get()) {
                    int Ads_i8 = t62Var.K9OlLG;
                    if (t62Var.qLct9R1Ik + Ads_i8 != 0 || !z3) {
                        if (this.j8bBm6Bc) {
                            synchronized (t62Var) {
                                synchronized (t62Var) {
                                    t62Var.qLct9R1Ik = i4;
                                    MediaCodec_rgehlSVK rgehlsvk = t62Var.f6rOkeW;
                                    rgehlsvk.l844Z = (uJBfz2bD) rgehlsvk.ul9uLJUM;
                                }
                            }
                            int UI_i9 = t62Var.K9OlLG;
                            if (Ads_i8 >= UI_i9 && Ads_i8 <= t62Var.wZgCypW + UI_i9 && (((i = t62Var.LjzdkTaiR) == -1 || Ads_i8 < i) && ((i2 = t62Var.kYyJL6z) == -1 || Ads_i8 < i2))) {
                                t62Var.rj2oTU = Long.MIN_VALUE;
                                t62Var.qLct9R1Ik = Ads_i8 - UI_i9;
                                K9OlLG = true;
                            }
                            K9OlLG = false;
                        } else {
                            K9OlLG = t62Var.K9OlLG(j2, m62Var.f6rOkeW());
                        }
                        if (K9OlLG) {
                            continue;
                        } else if (!zArr[i7] && this.lfEweIeJ) {
                        }
                    }
                }
                i7++;
                i4 = 0;
            }
            z2 = i4;
            Ads_z = true;
            m62Var.l844Z = z2;
            m62Var.whjgU = j2;
            if (!m62Var.whjgU()) {
                m62Var.ezDzCv6 = j2;
            } else if (!Ads_z) {
                m62Var.ezDzCv6 = j2;
                m62Var.UgSSdblux = z2;
                int i10 = m62Var.f6rOkeW;
                m62Var.f6rOkeW = (i10 == 2 || i10 == 3) ? 3 : 1;
            }
            if (!Ads_z && !whjgU) {
                if (m62Var.f6rOkeW == 3) {
                    this.qLct9R1Ik.ETXmI = null;
                    for (t62 t62Var2 : this.YjE2wtb2) {
                        t62Var2.yzolvGg(false);
                    }
                } else {
                    for (t62 t62Var3 : this.YjE2wtb2) {
                        t62Var3.f6rOkeW();
                    }
                    iVNFQzFR ivnfqzfr = (iVNFQzFR) this.qLct9R1Ik.QVd7WzeM;
                    ivnfqzfr.getClass();
                    ivnfqzfr.f6rOkeW(false);
                }
            }
            return j2;
        }
        Ads_z = false;
        z2 = 0;
        m62Var.l844Z = z2;
        m62Var.whjgU = j2;
        if (!m62Var.whjgU()) {
        }
        if (!Ads_z) {
            if (m62Var.f6rOkeW == 3) {
            }
        }
        return j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r12 == Long.MIN_VALUE) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0067  */
    @Override // defpackage.v52
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long ADIKda(long j, qy1 qy1Var) {
        long j2;
        boolean Ads_z;
        kYyJL6z();
        if (!this.IexGxNR.ul9uLJUM()) {
            return 0L;
        }
        SpmWKlq whjgU = this.IexGxNR.whjgU(j);
        kxLVIrq kxlvirq = whjgU.f6rOkeW;
        kxLVIrq kxlvirq2 = whjgU.whjgU;
        long j3 = qy1Var.f6rOkeW;
        if (j3 == 0) {
            return j;
        }
        String str = to0.f6rOkeW;
        long j4 = j - j3;
        long j5 = Long.MAX_VALUE;
        long j6 = (((j ^ j4) > 0L ? 1 : ((j ^ j4) == 0L ? 0 : -1)) >= 0) | (((j3 ^ j) > 0L ? 1 : ((j3 ^ j) == 0L ? 0 : -1)) >= 0) ? j4 : ((j4 >>> 63) ^ 1) + Long.MAX_VALUE;
        long j7 = Long.MIN_VALUE;
        if (j6 == Long.MIN_VALUE) {
            if (j4 == Long.MIN_VALUE) {
                j4 = Long.MIN_VALUE;
            }
            j6 = Long.MIN_VALUE;
            if (j == Long.MIN_VALUE) {
                j7 = j;
            }
            if (j != Long.MAX_VALUE) {
                int i = (j7 > Long.MAX_VALUE ? 1 : (j7 == Long.MAX_VALUE ? 0 : -1));
            } else {
                j5 = j;
            }
            j2 = kxlvirq.f6rOkeW;
            Ads_z = j6 > j2 && j2 <= j5;
            long j8 = kxlvirq2.f6rOkeW;
            boolean z2 = j6 > j8 && j8 <= j5;
            if (Ads_z || !z2) {
                if (!Ads_z) {
                    return z2 ? j8 : j6;
                }
                return j2;
            }
            if (Math.abs(j2 - j) <= Math.abs(j8 - j)) {
                return j2;
            }
        }
        if (j6 == Long.MAX_VALUE) {
            if (j4 == Long.MAX_VALUE) {
                j6 = Long.MAX_VALUE;
            }
            j6 = Long.MIN_VALUE;
        }
        if (j == Long.MIN_VALUE) {
        }
        if (j != Long.MAX_VALUE) {
        }
        j2 = kxlvirq.f6rOkeW;
        if (j6 > j2) {
        }
        long j82 = kxlvirq2.f6rOkeW;
        if (j6 > j82) {
        }
        if (Ads_z) {
        }
        if (!Ads_z) {
        }
        return j2;
    }

    @Override // defpackage.v52
    public final void ETXmI(long j) {
        long j2;
        long QVd7WzeM;
        int i;
        if (this.j8bBm6Bc) {
            return;
        }
        kYyJL6z();
        if (this.u7AVZt5.whjgU()) {
            return;
        }
        boolean[] zArr = (boolean[]) this.Nz1TwXGk.ETXmI;
        int length = this.YjE2wtb2.length;
        int i2 = 0;
        while (i2 < length) {
            t62 t62Var = this.YjE2wtb2[i2];
            boolean Ads_z = zArr[i2];
            MediaCodec_rgehlSVK rgehlsvk = t62Var.f6rOkeW;
            synchronized (t62Var) {
                try {
                    int i3 = t62Var.wZgCypW;
                    if (i3 != 0) {
                        long[] jArr = t62Var.yzolvGg;
                        int i4 = t62Var.VqSO4Lt;
                        if (j >= jArr[i4]) {
                            j2 = j;
                            int AAWjF6fH = t62Var.AAWjF6fH(i4, j2, (!Ads_z || (i = t62Var.qLct9R1Ik) == i3) ? i3 : i + 1, false);
                            QVd7WzeM = AAWjF6fH != -1 ? t62Var.QVd7WzeM(AAWjF6fH) : -1L;
                        }
                    }
                    j2 = j;
                } finally {
                }
            }
            rgehlsvk.whjgU(QVd7WzeM);
            i2++;
            j = j2;
        }
    }

    @Override // defpackage.eDfWaj
    public final void EdgpIq(q9tsaq q9tsaqVar) {
        this.LjzdkTaiR.post(new c51(this, 12, q9tsaqVar));
    }

    @Override // defpackage.v52
    public final void HFMOOd6dn(u52 u52Var, long j) {
        this.nccOKIk2y = u52Var;
        this.rGxYDgGQl.f6rOkeW();
        rGxYDgGQl();
    }

    @Override // defpackage.v52
    public final b72 K9OlLG() {
        kYyJL6z();
        return (b72) this.Nz1TwXGk.AAWjF6fH;
    }

    @Override // defpackage.v52
    public final void LjzdkTaiR() {
        this.u7AVZt5.pCMOplmOO = true;
    }

    public final void LyrUgTu(l62 l62Var) {
        if (this.BeCsUfuE == -9223372036854775807L && this.IexGxNR != null) {
            long v1apS = v1apS(true);
            long j = v1apS == Long.MIN_VALUE ? 0L : v1apS + 10000;
            this.BeCsUfuE = j;
            this.LyrUgTu.rj2oTU(j, this.IexGxNR, this.jFnKp);
        }
        l62Var.getClass();
        Uri uri = l62Var.AAWjF6fH.f6rOkeW;
        p52 p52Var = new p52();
        long j2 = l62Var.ADIKda;
        long j3 = this.BeCsUfuE;
        c62 c62Var = this.ETXmI;
        c62Var.f6rOkeW(new Net_M1A8Hm7(29, c62Var, p52Var, new mhYgwG(-1, null, to0.rGxYDgGQl(j2), to0.rGxYDgGQl(j3)), false));
        m62 m62Var = this.u7AVZt5;
        m62Var.ezDzCv6 = -9223372036854775807L;
        m62Var.f6rOkeW = 4;
        u52 u52Var = this.nccOKIk2y;
        u52Var.getClass();
        u52Var.l844Z(this);
    }

    public final int O6GpiiET() {
        int i = 0;
        for (t62 t62Var : this.YjE2wtb2) {
            i += t62Var.K9OlLG + t62Var.wZgCypW;
        }
        return i;
    }

    @Override // defpackage.v62
    public final boolean QVd7WzeM(fx1 fx1Var) {
        boolean Ads_z = this.rDKpR1;
        int i = this.DeqBrqJkz;
        int i2 = this.u7AVZt5.f6rOkeW;
        if (i2 != 1 && i2 != 2) {
            return false;
        }
        if (Ads_z && i <= 0) {
            return false;
        }
        boolean f6rOkeW = this.rGxYDgGQl.f6rOkeW();
        if (((iVNFQzFR) this.qLct9R1Ik.QVd7WzeM) != null) {
            return f6rOkeW;
        }
        rGxYDgGQl();
        return true;
    }

    @Override // defpackage.v62
    public final long UgSSdblux() {
        return ul9uLJUM();
    }

    @Override // defpackage.eDfWaj
    public final void UhKhm3qDn() {
        this.JDp16 = true;
        this.LjzdkTaiR.post(this.O6GpiiET);
    }

    public final void VqSO4Lt(int i) {
        kYyJL6z();
        m62 m62Var = this.u7AVZt5;
        if (m62Var.f6rOkeW == 5) {
            if ((!this.lfEweIeJ || ((boolean[]) this.Nz1TwXGk.QVd7WzeM)[i]) && !this.YjE2wtb2[i].wZgCypW(false)) {
                m62Var.ezDzCv6 = 0L;
                m62Var.l844Z = true;
                m62Var.whjgU = 0L;
                m62Var.ul9uLJUM = 0;
                m62Var.f6rOkeW = 1;
                for (t62 t62Var : this.YjE2wtb2) {
                    t62Var.yzolvGg(false);
                }
                u52 u52Var = this.nccOKIk2y;
                u52Var.getClass();
                u52Var.l844Z(this);
            }
        }
    }

    public final void ezDzCv6(l62 l62Var, boolean Ads_z) {
        l62Var.getClass();
        Uri uri = l62Var.AAWjF6fH.f6rOkeW;
        p52 p52Var = new p52();
        mhYgwG mhygwg = new mhYgwG(-1, null, to0.rGxYDgGQl(l62Var.ADIKda), to0.rGxYDgGQl(this.BeCsUfuE));
        c62 c62Var = this.ETXmI;
        c62Var.f6rOkeW(new z52(c62Var, p52Var, mhygwg));
        m62 m62Var = this.u7AVZt5;
        if (Ads_z) {
            m62Var.getClass();
        } else if (m62Var.f6rOkeW == 3) {
            m62Var.f6rOkeW = 1;
        }
        if (Ads_z) {
            return;
        }
        if (m62Var.whjgU()) {
            for (t62 t62Var : this.YjE2wtb2) {
                t62Var.yzolvGg(false);
            }
        }
        if (this.DeqBrqJkz <= 0 || m62Var.f6rOkeW()) {
            return;
        }
        u52 u52Var = this.nccOKIk2y;
        u52Var.getClass();
        u52Var.l844Z(this);
    }

    @Override // defpackage.v62
    public final void f6rOkeW(long j) {
    }

    public final void kYyJL6z() {
        PoseTrack_ATPsxy9L.QsFrG(this.rDKpR1);
        this.Nz1TwXGk.getClass();
        this.IexGxNR.getClass();
    }

    @Override // defpackage.eDfWaj
    public final Y9v3dfF5 l844Z(int i, int i2) {
        return qLct9R1Ik(new o62(i, false));
    }

    @Override // defpackage.v52
    public final long nccOKIk2y() {
        int O6GpiiET = O6GpiiET();
        m62 m62Var = this.u7AVZt5;
        if (!m62Var.pCMOplmOO && m62Var.UgSSdblux) {
            m62Var.UgSSdblux = false;
        } else {
            if (!m62Var.l844Z) {
                return -9223372036854775807L;
            }
            if (!m62Var.f6rOkeW() && O6GpiiET <= m62Var.ul9uLJUM) {
                return -9223372036854775807L;
            }
            m62Var.l844Z = false;
        }
        return m62Var.whjgU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027e A[EDGE_INSN: B:142:0x027e->B:143:0x027e BREAK  A[LOOP:8: B:134:0x0264->B:140:0x027b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x023f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r8v23, types: [i62, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // defpackage.v52
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long pCMOplmOO(LyWrbTPVj[] lyWrbTPVjArr, boolean[] zArr, u62[] u62VarArr, boolean[] zArr2, long j) {
        boolean Ads_z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        int i;
        boolean Ads_z4;
        int length;
        int i2;
        int i3;
        k62[] k62VarArr;
        l51 l51Var;
        boolean z5;
        boolean z6;
        LyWrbTPVj lyWrbTPVj;
        boolean z7;
        Object obj;
        LyWrbTPVj[] lyWrbTPVjArr2 = lyWrbTPVjArr;
        kYyJL6z();
        UI_iu0 iu0Var = this.Nz1TwXGk;
        b72 b72Var = (b72) iu0Var.AAWjF6fH;
        int i4 = b72Var.f6rOkeW;
        l51 l51Var2 = b72Var.whjgU;
        boolean[] zArr3 = (boolean[]) iu0Var.ETXmI;
        int i5 = this.DeqBrqJkz;
        boolean z8 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= lyWrbTPVjArr2.length) {
                Ads_z = false;
                break;
            }
            LyWrbTPVj lyWrbTPVj2 = lyWrbTPVjArr2[i6];
            if (lyWrbTPVj2 != null) {
                int indexOf = l51Var2.indexOf(lyWrbTPVj2.f6rOkeW());
                if (indexOf < 0) {
                    indexOf = -1;
                }
                if (Objects.equals(b72Var.f6rOkeW(indexOf).ul9uLJUM[0].wZgCypW, "application/x-itut-t35")) {
                    Ads_z = true;
                    break;
                }
            }
            i6++;
        }
        int i7 = 0;
        while (true) {
            int length2 = lyWrbTPVjArr2.length;
            z2 = z8;
            arrayList = this.kYyJL6z;
            if (i7 >= length2) {
                break;
            }
            ?? r14 = u62VarArr[i7];
            if (r14 != 0) {
                if (lyWrbTPVjArr2[i7] == null || !zArr[i7]) {
                    obj = null;
                } else if (Ads_z) {
                    obj = null;
                    if (!(r14 instanceof i62)) {
                    }
                }
                if (r14 instanceof i62) {
                    i62 i62Var = (i62) r14;
                    arrayList.remove(i62Var);
                    int Ads_i8 = i62Var.f6rOkeW.f6rOkeW;
                    PoseTrack_ATPsxy9L.QsFrG(zArr3[Ads_i8]);
                    this.DeqBrqJkz--;
                    zArr3[Ads_i8] = z2;
                    int UI_i9 = i62Var.whjgU.f6rOkeW;
                    PoseTrack_ATPsxy9L.QsFrG(zArr3[UI_i9]);
                    this.DeqBrqJkz--;
                    zArr3[UI_i9] = z2;
                } else {
                    int i10 = ((n62) r14).f6rOkeW;
                    PoseTrack_ATPsxy9L.QsFrG(zArr3[i10]);
                    this.DeqBrqJkz--;
                    zArr3[i10] = z2;
                }
                u62VarArr[i7] = obj;
            }
            i7++;
            z8 = z2 ? 1 : 0;
        }
        m62 m62Var = this.u7AVZt5;
        boolean z9 = (!m62Var.HFMOOd6dn ? !(j == 0 || this.j8bBm6Bc) : i5 == 0) ? z2 ? 1 : 0 : true;
        int i11 = z2 ? 1 : 0;
        ?? r15 = i11;
        int i12 = z2;
        while (i11 < lyWrbTPVjArr2.length) {
            if (u62VarArr[i11] != 0 || (lyWrbTPVj = lyWrbTPVjArr2[i11]) == null) {
                l51Var = l51Var2;
                z5 = Ads_z;
                z6 = z9;
            } else {
                z5 = Ads_z;
                PoseTrack_ATPsxy9L.QsFrG(lyWrbTPVj.whjgU() == 1 ? true : i12);
                PoseTrack_ATPsxy9L.QsFrG(lyWrbTPVj.v1apS(i12) == 0);
                int indexOf2 = l51Var2.indexOf(lyWrbTPVj.f6rOkeW());
                if (indexOf2 < 0) {
                    indexOf2 = -1;
                }
                PoseTrack_ATPsxy9L.QsFrG(!zArr3[indexOf2]);
                this.DeqBrqJkz++;
                zArr3[indexOf2] = true;
                boolean z10 = (lyWrbTPVj.UgSSdblux().O6GpiiET ? 1 : 0) | (r15 == true ? 1 : 0);
                l51Var = l51Var2;
                n62 n62Var = new n62(this, indexOf2, lyWrbTPVj.UgSSdblux().O6GpiiET);
                int i13 = indexOf2;
                if (Build.VERSION.SDK_INT >= 37 && !z5 && n.whjgU(lyWrbTPVj.UgSSdblux().wZgCypW)) {
                    int i14 = 0;
                    z10 = z10;
                    while (i14 < i4) {
                        i42 i42Var = b72Var.f6rOkeW(i14).ul9uLJUM[0];
                        byte[] bArr = q50.f6rOkeW;
                        LyWrbTPVj lyWrbTPVj3 = lyWrbTPVj;
                        if (Objects.equals(i42Var.wZgCypW, "application/x-itut-t35")) {
                            Iterator it = i42Var.qLct9R1Ik.iterator();
                            z10 = z10;
                            while (it.hasNext()) {
                                byte[] bArr2 = (byte[]) it.next();
                                Iterator it2 = it;
                                int length3 = bArr2.length;
                                byte[] bArr3 = q50.l844Z;
                                boolean z11 = z10;
                                int length4 = bArr3.length;
                                if (length3 >= 5) {
                                    int i15 = 0;
                                    for (int i16 = 5; i15 < i16; i16 = 5) {
                                        int i17 = i15;
                                        if (bArr2[i15] != bArr3[i17]) {
                                            break;
                                        }
                                        i15 = i17 + 1;
                                    }
                                    PoseTrack_ATPsxy9L.QsFrG(!zArr3[i14]);
                                    this.DeqBrqJkz++;
                                    zArr3[i14] = true;
                                    ?? i62Var2 = new i62(n62Var, new n62(this, i14, false), lyWrbTPVj3.UgSSdblux());
                                    arrayList.add(i62Var2);
                                    n62Var = i62Var2;
                                    z7 = z11;
                                    break;
                                }
                                it = it2;
                                z10 = z11;
                            }
                        }
                        i14++;
                        lyWrbTPVj = lyWrbTPVj3;
                        z10 = z10;
                    }
                }
                z7 = z10;
                u62VarArr[i11] = n62Var;
                zArr2[i11] = true;
                if (this.wG8XtF[i13].ul9uLJUM.get()) {
                    z6 = z9 | m62Var.HFMOOd6dn;
                } else if (z9) {
                    z6 = z9;
                } else {
                    t62 t62Var = this.YjE2wtb2[i13];
                    z6 = (t62Var.K9OlLG + t62Var.qLct9R1Ik == 0 || t62Var.K9OlLG(j, true)) ? false : true;
                }
                r15 = z7;
            }
            i11++;
            z9 = z6;
            Ads_z = z5;
            l51Var2 = l51Var;
            i12 = 0;
            lyWrbTPVjArr2 = lyWrbTPVjArr;
            r15 = r15;
        }
        if (this.DeqBrqJkz == 0) {
            m62Var.l844Z = false;
            m62Var.UgSSdblux = false;
            int i18 = m62Var.f6rOkeW;
            if (i18 != 2 && i18 != 3) {
                z3 = true;
                m62Var.f6rOkeW = 1;
                m62Var.HFMOOd6dn = z3;
                i = 0;
                while (true) {
                    if (i < i4) {
                        Ads_z4 = false;
                        break;
                    }
                    if (zArr3[i] && ((boolean[]) this.Nz1TwXGk.QVd7WzeM)[i]) {
                        Ads_z4 = true;
                        break;
                    }
                    i++;
                }
                this.Nz1TwXGk.ADIKda = Ads_z4;
                length = zArr3.length;
                boolean[] zArr4 = new boolean[length];
                for (i2 = 0; i2 < length; i2++) {
                    int i19 = b72Var.f6rOkeW(i2).ezDzCv6;
                    zArr4[i2] = !(i19 == 2 || i19 == 4) || zArr3[i2];
                }
                i3 = 0;
                while (true) {
                    k62VarArr = this.wG8XtF;
                    if (i3 < k62VarArr.length) {
                        break;
                    }
                    k62 k62Var = k62VarArr[i3];
                    boolean z12 = zArr4[i3];
                    k62Var.ul9uLJUM.set(!z12);
                    if (!z12) {
                        k62Var.whjgU.f6rOkeW();
                    }
                    i3++;
                }
                if (this.DeqBrqJkz != 0) {
                    int i20 = m62Var.f6rOkeW;
                    UI_un0 un0Var = this.qLct9R1Ik;
                    if (i20 == 3) {
                        for (t62 t62Var2 : this.YjE2wtb2) {
                            t62Var2.f6rOkeW();
                        }
                        iVNFQzFR ivnfqzfr = (iVNFQzFR) un0Var.QVd7WzeM;
                        ivnfqzfr.getClass();
                        ivnfqzfr.f6rOkeW(false);
                        return j;
                    }
                    un0Var.ETXmI = null;
                    for (t62 t62Var3 : this.YjE2wtb2) {
                        t62Var3.yzolvGg(false);
                    }
                } else if (z9) {
                    long AAWjF6fH = AAWjF6fH(j);
                    for (int DataModel_i21 = 0; DataModel_i21 < u62VarArr.length; DataModel_i21++) {
                        ?? r4 = u62VarArr[DataModel_i21];
                        if (r4 != 0) {
                            zArr2[DataModel_i21] = true;
                            if (r4 instanceof i62) {
                                i62 i62Var3 = (i62) r4;
                                i62Var3.l844Z.clear();
                                i62Var3.HFMOOd6dn = null;
                                i62Var3.pCMOplmOO = -9223372036854775807L;
                                i62Var3.ADIKda = false;
                                i62Var3.AAWjF6fH = false;
                                i62Var3.ul9uLJUM.f6rOkeW();
                            }
                        }
                    }
                    return AAWjF6fH;
                }
                return j;
            }
            m62Var.f6rOkeW = 3;
        } else if (m62Var.UgSSdblux || !m62Var.HFMOOd6dn) {
            m62Var.UgSSdblux = r15;
        }
        z3 = true;
        m62Var.HFMOOd6dn = z3;
        i = 0;
        while (true) {
            if (i < i4) {
            }
            i++;
        }
        this.Nz1TwXGk.ADIKda = Ads_z4;
        length = zArr3.length;
        boolean[] zArr42 = new boolean[length];
        while (i2 < length) {
        }
        i3 = 0;
        while (true) {
            k62VarArr = this.wG8XtF;
            if (i3 < k62VarArr.length) {
            }
            i3++;
        }
        if (this.DeqBrqJkz != 0) {
        }
        return j;
    }

    public final Y9v3dfF5 qLct9R1Ik(o62 o62Var) {
        int length = this.YjE2wtb2.length;
        for (int i = 0; i < length; i++) {
            if (o62Var.equals(this.wDcZsq[i])) {
                return this.YjE2wtb2[i];
            }
        }
        if (this.JDp16) {
            int i2 = o62Var.f6rOkeW;
            StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 55);
            sb.append("Extractor added new track (id=");
            sb.append(i2);
            sb.append(") after finishing tracks.");
            EffectDef_ZbzY8.EdgpIq(sb.toString());
            return new pq0Rv();
        }
        t62 t62Var = new t62(this.wZgCypW, this.QVd7WzeM, this.yzolvGg);
        k62 k62Var = new k62(t62Var);
        t62Var.l844Z = this;
        int i3 = length + 1;
        o62[] o62VarArr = (o62[]) Arrays.copyOf(this.wDcZsq, i3);
        o62VarArr[length] = o62Var;
        String str = to0.f6rOkeW;
        this.wDcZsq = o62VarArr;
        t62[] t62VarArr = (t62[]) Arrays.copyOf(this.YjE2wtb2, i3);
        t62VarArr[length] = t62Var;
        this.YjE2wtb2 = t62VarArr;
        k62[] k62VarArr = (k62[]) Arrays.copyOf(this.wG8XtF, i3);
        k62VarArr[length] = k62Var;
        this.wG8XtF = k62VarArr;
        return k62Var;
    }

    public final void rGxYDgGQl() {
        int i;
        long j;
        m62 m62Var = this.u7AVZt5;
        boolean whjgU = m62Var.whjgU();
        long j2 = whjgU ? m62Var.ezDzCv6 : -9223372036854775807L;
        boolean Ads_z = this.rDKpR1;
        long j3 = this.BeCsUfuE;
        int O6GpiiET = O6GpiiET();
        if (!Ads_z || !m62Var.whjgU() || j3 == -9223372036854775807L || m62Var.ezDzCv6 <= j3) {
            m62Var.ul9uLJUM = O6GpiiET;
            m62Var.ezDzCv6 = -9223372036854775807L;
            i = 2;
        } else {
            m62Var.ezDzCv6 = -9223372036854775807L;
            i = 4;
        }
        m62Var.f6rOkeW = i;
        if (m62Var.f6rOkeW()) {
            return;
        }
        l62 l62Var = new l62(this, this.ADIKda, this.AAWjF6fH, this.rj2oTU, this, this.rGxYDgGQl);
        if (this.rDKpR1) {
            if (whjgU) {
                q9tsaq q9tsaqVar = this.IexGxNR;
                q9tsaqVar.getClass();
                l62Var.UgSSdblux.ADIKda = q9tsaqVar.whjgU(j2).f6rOkeW.whjgU;
                l62Var.ADIKda = j2;
                l62Var.pCMOplmOO = true;
                l62Var.ETXmI = false;
                for (t62 t62Var : this.YjE2wtb2) {
                    t62Var.rj2oTU = j2;
                }
            } else {
                kYyJL6z();
                PoseTrack_ATPsxy9L.QsFrG(this.DeqBrqJkz > 0);
                long j4 = Long.MAX_VALUE;
                int i2 = 0;
                while (true) {
                    t62[] t62VarArr = this.YjE2wtb2;
                    if (i2 < t62VarArr.length) {
                        UI_iu0 iu0Var = this.Nz1TwXGk;
                        if (((boolean[]) iu0Var.ETXmI)[i2] && (((boolean[]) iu0Var.QVd7WzeM)[i2] || !iu0Var.ADIKda)) {
                            t62 t62Var2 = t62VarArr[i2];
                            synchronized (t62Var2) {
                                j = t62Var2.v1apS;
                            }
                            if (j == Long.MIN_VALUE) {
                                j4 = m62Var.whjgU;
                                break;
                            }
                            j4 = Math.min(j4, j);
                        }
                        i2++;
                    } else {
                        PoseTrack_ATPsxy9L.QsFrG(j4 != Long.MAX_VALUE);
                    }
                }
                q9tsaq q9tsaqVar2 = this.IexGxNR;
                q9tsaqVar2.getClass();
                kxLVIrq kxlvirq = q9tsaqVar2.whjgU(j4).f6rOkeW;
                long j5 = kxlvirq.whjgU;
                long j6 = kxlvirq.f6rOkeW;
                l62Var.UgSSdblux.ADIKda = j5;
                l62Var.ADIKda = j6;
                l62Var.pCMOplmOO = true;
                l62Var.ETXmI = false;
                for (t62 t62Var3 : this.YjE2wtb2) {
                    int i3 = t62Var3.wZgCypW;
                    if (i3 > 0) {
                        t62Var3.nccOKIk2y = false;
                        int i4 = i3 - 1;
                        t62Var3.rDKpR1 = t62Var3.yzolvGg[t62Var3.ETXmI(i4)];
                        int i5 = 0;
                        while (i4 >= 0) {
                            if (Math.abs(t62Var3.yzolvGg[t62Var3.ETXmI(i4)] - t62Var3.rDKpR1) > 1000) {
                                break;
                            }
                            i5++;
                            i4--;
                        }
                        t62Var3.lfEweIeJ = i5;
                        t62Var3.JDp16 = true;
                    } else {
                        t62Var3.JDp16 = false;
                        t62Var3.lfEweIeJ = 0;
                    }
                }
            }
        }
        UI_un0 un0Var = this.qLct9R1Ik;
        un0Var.getClass();
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        un0Var.ETXmI = null;
        iVNFQzFR ivnfqzfr = new iVNFQzFR(un0Var, myLooper, l62Var, this, SystemClock.elapsedRealtime());
        UI_un0 un0Var2 = ivnfqzfr.K9OlLG;
        PoseTrack_ATPsxy9L.QsFrG(((iVNFQzFR) un0Var2.QVd7WzeM) == null);
        un0Var2.QVd7WzeM = ivnfqzfr;
        ivnfqzfr.whjgU();
    }

    public final void rj2oTU() {
        int i;
        if (this.vnhhF08tq || this.rDKpR1 || !this.JDp16 || this.IexGxNR == null) {
            return;
        }
        for (t62 t62Var : this.YjE2wtb2) {
            if (t62Var.LyrUgTu() == null) {
                return;
            }
        }
        p60 p60Var = this.rGxYDgGQl;
        synchronized (p60Var) {
            p60Var.f6rOkeW = false;
        }
        int length = this.YjE2wtb2.length;
        int i2 = -1;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            char c = 1;
            if (i3 >= length) {
                break;
            }
            i42 LyrUgTu = this.YjE2wtb2[i3].LyrUgTu();
            LyrUgTu.getClass();
            int UgSSdblux = n.UgSSdblux(LyrUgTu.wZgCypW);
            char c2 = UgSSdblux != 1 ? UgSSdblux != 2 ? UgSSdblux != 3 ? UgSSdblux != 4 ? (char) 0 : (char) 2 : (char) 1 : (char) 4 : (char) 3;
            if (i2 == 1) {
                c = 3;
            } else if (i2 == 2) {
                c = 4;
            } else if (i2 != 3) {
                c = i2 != 4 ? (char) 0 : (char) 2;
            }
            if (c2 > c) {
                i2 = UgSSdblux;
            }
            if (c2 > c) {
                i4 = i3;
            }
            i3++;
        }
        b9[] b9VarArr = new b9[length];
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            i42 LyrUgTu2 = this.YjE2wtb2[i5].LyrUgTu();
            LyrUgTu2.getClass();
            String str = LyrUgTu2.wZgCypW;
            boolean f6rOkeW = n.f6rOkeW(str);
            boolean Ads_z = f6rOkeW || n.whjgU(str);
            zArr[i5] = Ads_z;
            this.lfEweIeJ = Ads_z | this.lfEweIeJ;
            this.j8bBm6Bc = this.VqSO4Lt != -9223372036854775807L && length == 1 && n.ezDzCv6(str);
            j6SagOvF j6sagovf = this.efpUr;
            if (j6sagovf != null) {
                if (f6rOkeW || this.wDcZsq[i5].whjgU) {
                    KQeVqO kQeVqO = LyrUgTu2.ETXmI;
                    KQeVqO kQeVqO2 = kQeVqO == null ? new KQeVqO(j6sagovf) : kQeVqO.ezDzCv6(j6sagovf);
                    f32 f32Var = new f32(LyrUgTu2);
                    f32Var.QVd7WzeM = kQeVqO2;
                    LyrUgTu2 = new i42(f32Var);
                }
                if (f6rOkeW && LyrUgTu2.pCMOplmOO == -1 && LyrUgTu2.ADIKda == -1 && (i = j6sagovf.f6rOkeW) != -1) {
                    f32 f32Var2 = new f32(LyrUgTu2);
                    f32Var2.pCMOplmOO = i;
                    LyrUgTu2 = new i42(f32Var2);
                }
            }
            this.QVd7WzeM.getClass();
            int i6 = LyrUgTu2.rj2oTU != null ? 1 : 0;
            f32 f32Var3 = new f32(LyrUgTu2);
            f32Var3.nxY6Wnl = i6;
            i42 i42Var = new i42(f32Var3);
            if (i5 != i4) {
                f32 f32Var4 = new f32(i42Var);
                f32Var4.ETXmI = Integer.toString(i4);
                i42Var = new i42(f32Var4);
            }
            b9VarArr[i5] = new b9(Integer.toString(i5), i42Var);
            t62 t62Var2 = this.YjE2wtb2[i5];
            synchronized (t62Var2) {
                if (t62Var2.rGxYDgGQl != Long.MIN_VALUE) {
                    t62Var2.rGxYDgGQl = Long.MIN_VALUE;
                    t62Var2.LjzdkTaiR = -1;
                    t62Var2.kYyJL6z = -1;
                }
            }
        }
        b72 b72Var = new b72(b9VarArr);
        UI_iu0 iu0Var = new UI_iu0();
        iu0Var.AAWjF6fH = b72Var;
        iu0Var.QVd7WzeM = zArr;
        int i7 = b72Var.f6rOkeW;
        iu0Var.ETXmI = new boolean[i7];
        iu0Var.yzolvGg = new boolean[i7];
        this.Nz1TwXGk = iu0Var;
        if (this.j8bBm6Bc && this.BeCsUfuE == -9223372036854775807L) {
            this.BeCsUfuE = this.VqSO4Lt;
            this.IexGxNR = new j62(this, this.IexGxNR);
        }
        this.LyrUgTu.rj2oTU(this.BeCsUfuE, this.IexGxNR, this.jFnKp);
        this.rDKpR1 = true;
        u52 u52Var = this.nccOKIk2y;
        u52Var.getClass();
        u52Var.ezDzCv6(this);
    }

    @Override // defpackage.v62
    public final long ul9uLJUM() {
        long j;
        boolean Ads_z;
        long j2;
        kYyJL6z();
        m62 m62Var = this.u7AVZt5;
        if (m62Var.f6rOkeW() || this.DeqBrqJkz == 0) {
            return Long.MIN_VALUE;
        }
        if (m62Var.whjgU()) {
            return m62Var.ezDzCv6;
        }
        if (this.lfEweIeJ) {
            int length = this.YjE2wtb2.length;
            j = Long.MAX_VALUE;
            for (int i = 0; i < length; i++) {
                UI_iu0 iu0Var = this.Nz1TwXGk;
                if (((boolean[]) iu0Var.QVd7WzeM)[i] && ((boolean[]) iu0Var.ETXmI)[i]) {
                    t62 t62Var = this.YjE2wtb2[i];
                    synchronized (t62Var) {
                        Ads_z = t62Var.u7AVZt5;
                    }
                    if (Ads_z) {
                        continue;
                    } else {
                        t62 t62Var2 = this.YjE2wtb2[i];
                        synchronized (t62Var2) {
                            j2 = t62Var2.v1apS;
                        }
                        j = Math.min(j, j2);
                    }
                }
            }
        } else {
            j = Long.MAX_VALUE;
        }
        if (j == Long.MAX_VALUE) {
            j = v1apS(false);
        }
        return j == Long.MIN_VALUE ? m62Var.whjgU : j;
    }

    public final long v1apS(boolean Ads_z) {
        long j;
        int i = 0;
        long j2 = Long.MIN_VALUE;
        while (true) {
            t62[] t62VarArr = this.YjE2wtb2;
            if (i >= t62VarArr.length) {
                return j2;
            }
            if (!Ads_z) {
                UI_iu0 iu0Var = this.Nz1TwXGk;
                iu0Var.getClass();
                if (!((boolean[]) iu0Var.ETXmI)[i]) {
                    continue;
                    i++;
                }
            }
            t62 t62Var = t62VarArr[i];
            synchronized (t62Var) {
                j = t62Var.v1apS;
            }
            j2 = Math.max(j2, j);
            i++;
        }
    }

    public final void wZgCypW(int i) {
        kYyJL6z();
        UI_iu0 iu0Var = this.Nz1TwXGk;
        boolean[] zArr = (boolean[]) iu0Var.yzolvGg;
        if (zArr[i]) {
            return;
        }
        i42 i42Var = ((b72) iu0Var.AAWjF6fH).f6rOkeW(i).ul9uLJUM[0];
        mhYgwG mhygwg = new mhYgwG(n.UgSSdblux(i42Var.wZgCypW), i42Var, to0.rGxYDgGQl(this.u7AVZt5.whjgU), -9223372036854775807L);
        c62 c62Var = this.ETXmI;
        c62Var.f6rOkeW(new uy1(c62Var, mhygwg));
        zArr[i] = true;
    }

    @Override // defpackage.v62
    public final boolean whjgU() {
        boolean Ads_z;
        int i = this.u7AVZt5.f6rOkeW;
        if (i != 2 && i != 3) {
            return false;
        }
        p60 p60Var = this.rGxYDgGQl;
        synchronized (p60Var) {
            Ads_z = p60Var.f6rOkeW;
        }
        return Ads_z;
    }

    @Override // defpackage.v52
    public final void yzolvGg() {
        IOException iOException;
        int i = this.HyZdy == 7 ? 6 : 3;
        UI_un0 un0Var = this.qLct9R1Ik;
        IOException iOException2 = (IOException) un0Var.ETXmI;
        if (iOException2 != null) {
            throw iOException2;
        }
        iVNFQzFR ivnfqzfr = (iVNFQzFR) un0Var.QVd7WzeM;
        if (ivnfqzfr != null && (iOException = ivnfqzfr.QVd7WzeM) != null && ivnfqzfr.ETXmI > i) {
            throw iOException;
        }
        if (this.u7AVZt5.f6rOkeW() && !this.rDKpR1) {
            throw y.f6rOkeW(null, "Loading finished before preparation Net_is complete.");
        }
    }
}
