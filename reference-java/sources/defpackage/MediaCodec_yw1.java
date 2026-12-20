package defpackage;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class MediaCodec_yw1 implements Handler.Callback, u52, MediaCodec_KO7sLjJW {
    public static final long krCyMP = to0.rGxYDgGQl(10000);
    public int A05T2PMh;
    public final MediaCodec_z42[] AAWjF6fH;
    public boolean ABtCvv;
    public final my1[] ADIKda;
    public boolean BeCsUfuE;
    public long CaRhJh1;
    public int DeqBrqJkz;
    public final nMQlWfB ETXmI;
    public long EdgpIq;
    public ww1 HyZdy;
    public py1 IexGxNR;
    public final rm0 JDp16;
    public float JYycKj;
    public boolean Je7HgT;
    public final kYvkGUN K9OlLG;
    public final Timeline_t78RT LjzdkTaiR;
    public final cx1 LyrUgTu;
    public long M2b6zB;
    public boolean NypfFTf;
    public qy1 Nz1TwXGk;
    public final ik0 O6GpiiET;
    public boolean OR3ZV9Ue;
    public final boolean[] QVd7WzeM;
    public long QsFrG;
    public final et1 RJNeFuOXC;
    public boolean UhKhm3qDn;
    public boolean VIhQS3;
    public final Looper VqSO4Lt;
    public hu1 WfEYtijf;
    public final boolean YjE2wtb2;
    public final long efpUr;
    public boolean j8bBm6Bc;
    public boolean jFnKp;
    public final l10 kYyJL6z;
    public final yn lfEweIeJ;
    public long nATouEU;
    public int nRQYckxJL;
    public final Ads_WhJm0pmzs nccOKIk2y;
    public dy1 nxY6Wnl;
    public boolean oi1me3gJ;
    public final o7 qLct9R1Ik;
    public final boolean rDKpR1;
    public final long rGxYDgGQl;
    public int rinpGNjq6;
    public final a7 rj2oTU;
    public ot1 tGbU5au;
    public final kx1 u7AVZt5;
    public boolean udFZ2CUi;
    public final ArrayList v1apS;
    public ww1 vm8bbaTX;
    public f vnhhF08tq;
    public boolean w1oFEcp8;
    public final MLInfer_a02 wDcZsq;
    public final s02 wG8XtF;
    public final rm0 wZgCypW;
    public final Graphics_o35Jb yzolvGg;

    public MediaCodec_yw1(Context context, MediaCodec_z42[] z42VarArr, MediaCodec_z42[] z42VarArr2, nMQlWfB nmqlwfb, Graphics_o35Jb o35jb, cx1 cx1Var, O2Vci o2Vci, MLInfer_a02 a02Var, qy1 qy1Var, et1 et1Var, long j, boolean Ads_z, Looper looper, Timeline_t78RT t78rt, l10 l10Var, s02 s02Var, boolean z2) {
        Looper looper2;
        hu1 hu1Var = hu1.f6rOkeW;
        this.nATouEU = -9223372036854775807L;
        this.kYyJL6z = l10Var;
        this.ETXmI = nmqlwfb;
        this.yzolvGg = o35jb;
        this.LyrUgTu = cx1Var;
        boolean z3 = false;
        this.A05T2PMh = 0;
        this.VIhQS3 = false;
        this.Nz1TwXGk = qy1Var;
        this.RJNeFuOXC = et1Var;
        this.efpUr = j;
        this.NypfFTf = false;
        this.YjE2wtb2 = Ads_z;
        this.LjzdkTaiR = t78rt;
        this.wG8XtF = s02Var;
        this.WfEYtijf = hu1Var;
        this.wDcZsq = a02Var;
        this.JYycKj = 1.0f;
        this.IexGxNR = py1.whjgU;
        this.j8bBm6Bc = z2;
        this.M2b6zB = -9223372036854775807L;
        this.EdgpIq = -9223372036854775807L;
        this.rGxYDgGQl = cx1Var.ezDzCv6();
        l6 l6Var = g8.f6rOkeW;
        dy1 f6rOkeW = dy1.f6rOkeW(o35jb);
        this.nxY6Wnl = f6rOkeW;
        this.vnhhF08tq = new f(f6rOkeW);
        int length = z42VarArr.length;
        this.AAWjF6fH = new MediaCodec_z42[2];
        this.QVd7WzeM = new boolean[2];
        nmqlwfb.getClass();
        this.ADIKda = new my1[2];
        boolean Ads_z4 = false;
        for (int i = 0; i < 2; i++) {
            MediaCodec_z42 z42Var = z42VarArr[i];
            z42Var.yzolvGg = i;
            z42Var.LyrUgTu = s02Var;
            z42Var.wZgCypW = t78rt;
            MediaCodec_z42[] z42VarArr3 = this.AAWjF6fH;
            z42Var.getClass();
            z42VarArr3[i] = z42Var;
            MediaCodec_z42 z42Var2 = this.AAWjF6fH[i];
            synchronized (z42Var2.ADIKda) {
                z42Var2.efpUr = nmqlwfb;
            }
            MediaCodec_z42 z42Var3 = z42VarArr2[i];
            if (z42Var3 != null) {
                z42Var3.yzolvGg = i;
                z42Var3.LyrUgTu = s02Var;
                z42Var3.wZgCypW = t78rt;
                Ads_z4 = true;
            }
            this.ADIKda[i] = new my1(z42VarArr[i], z42Var3, i);
        }
        this.rDKpR1 = Ads_z4;
        this.O6GpiiET = new ik0(this);
        this.v1apS = new ArrayList();
        this.qLct9R1Ik = new o7();
        this.rj2oTU = new a7();
        PoseTrack_ATPsxy9L.QsFrG(nmqlwfb.f6rOkeW == null);
        nmqlwfb.f6rOkeW = this;
        nmqlwfb.whjgU = o2Vci;
        nmqlwfb.l844Z = nmqlwfb.ul9uLJUM;
        this.oi1me3gJ = true;
        rm0 nATouEU = t78rt.nATouEU(looper, null);
        this.JDp16 = nATouEU;
        this.u7AVZt5 = new kx1(a02Var, nATouEU, new MediaCodec_q20(15, this));
        this.nccOKIk2y = new Ads_WhJm0pmzs(this, a02Var, nATouEU, s02Var, o2Vci);
        kYvkGUN kyvkgun = new kYvkGUN(8);
        this.K9OlLG = kyvkgun;
        synchronized (kyvkgun.QVd7WzeM) {
            try {
                if (((Looper) kyvkgun.ETXmI) == null) {
                    if (kyvkgun.AAWjF6fH == 0 && ((HandlerThread) kyvkgun.yzolvGg) == null) {
                        z3 = true;
                    }
                    PoseTrack_ATPsxy9L.QsFrG(z3);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    kyvkgun.yzolvGg = handlerThread;
                    handlerThread.start();
                    kyvkgun.ETXmI = ((HandlerThread) kyvkgun.yzolvGg).getLooper();
                }
                kyvkgun.AAWjF6fH++;
                looper2 = (Looper) kyvkgun.ETXmI;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.VqSO4Lt = looper2;
        rm0 nATouEU2 = t78rt.nATouEU(looper2, this);
        this.wZgCypW = nATouEU2;
        this.lfEweIeJ = new yn(context, looper2, this);
        nATouEU2.ezDzCv6(35, new MediaCodec_KO7sLjJW() { // from class: iw1
            @Override // defpackage.MediaCodec_KO7sLjJW
            public final /* synthetic */ void f6rOkeW(long j2, long j3, i42 i42Var, MediaFormat mediaFormat) {
                MediaCodec_yw1.this.f6rOkeW(j2, j3, i42Var, mediaFormat);
            }
        }).f6rOkeW();
        nATouEU2.ezDzCv6(39, new jw1()).f6rOkeW();
    }

    public static final boolean YjE2wtb2(hx1 hx1Var) {
        if (hx1Var != null) {
            try {
                q52 q52Var = hx1Var.f6rOkeW;
                if (hx1Var.l844Z) {
                    u62[] u62VarArr = hx1Var.ezDzCv6;
                    for (int i = 0; i < 2; i++) {
                        u62 u62Var = u62VarArr[i];
                        if (u62Var != null) {
                            u62Var.ETXmI();
                        }
                    }
                } else {
                    q52Var.yzolvGg();
                }
                if ((!hx1Var.l844Z ? 0L : q52Var.UgSSdblux()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public static int nRQYckxJL(o7 o7Var, a7 a7Var, int i, boolean Ads_z, Object obj, g8 g8Var, g8 g8Var2) {
        o7 o7Var2 = o7Var;
        g8 g8Var3 = g8Var;
        Object obj2 = g8Var3.whjgU(g8Var3.wZgCypW(obj, a7Var).ezDzCv6, o7Var, 0L).f6rOkeW;
        for (int i2 = 0; i2 < g8Var2.f6rOkeW(); i2++) {
            if (g8Var2.whjgU(i2, o7Var, 0L).f6rOkeW.equals(obj2)) {
                return i2;
            }
        }
        int l844Z = g8Var3.l844Z(obj);
        int ezDzCv6 = g8Var3.ezDzCv6();
        int i3 = -1;
        int i4 = 0;
        while (true) {
            if (i4 >= ezDzCv6 || i3 != -1) {
                break;
            }
            g8 g8Var4 = g8Var3;
            int ETXmI = g8Var4.ETXmI(l844Z, a7Var, o7Var2, i, Ads_z);
            if (ETXmI == -1) {
                i3 = -1;
                break;
            }
            i3 = g8Var2.l844Z(g8Var4.UgSSdblux(ETXmI));
            i4++;
            g8Var3 = g8Var4;
            l844Z = ETXmI;
            o7Var2 = o7Var;
        }
        if (i3 == -1) {
            return -1;
        }
        return g8Var2.ul9uLJUM(i3, a7Var, false).ezDzCv6;
    }

    public static final void wDcZsq(hx1 hx1Var) {
        for (int i = 0; i < 2; i++) {
            hx1Var.pCMOplmOO[i] = true;
        }
    }

    public static Pair wG8XtF(g8 g8Var, ww1 ww1Var, int i, boolean Ads_z, o7 o7Var, a7 a7Var) {
        g8 g8Var2 = ww1Var.f6rOkeW;
        if (g8Var.HFMOOd6dn()) {
            return null;
        }
        g8 g8Var3 = true == g8Var2.HFMOOd6dn() ? g8Var : g8Var2;
        try {
            Pair yzolvGg = g8Var3.yzolvGg(o7Var, a7Var, ww1Var.whjgU, ww1Var.ezDzCv6);
            if (!g8Var.equals(g8Var3)) {
                int l844Z = g8Var.l844Z(yzolvGg.first);
                Object obj = yzolvGg.first;
                if (l844Z == -1) {
                    int nRQYckxJL = nRQYckxJL(o7Var, a7Var, i, Ads_z, obj, g8Var3, g8Var);
                    if (nRQYckxJL != -1) {
                        return g8Var.yzolvGg(o7Var, a7Var, nRQYckxJL, -9223372036854775807L);
                    }
                    return null;
                }
                if (g8Var3.wZgCypW(obj, a7Var).l844Z && g8Var3.whjgU(a7Var.ezDzCv6, o7Var, 0L).QVd7WzeM == g8Var3.l844Z(yzolvGg.first)) {
                    return g8Var.yzolvGg(o7Var, a7Var, g8Var.wZgCypW(yzolvGg.first, a7Var).ezDzCv6, ww1Var.ezDzCv6);
                }
            }
            return yzolvGg;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public final long A05T2PMh(long j) {
        hx1 hx1Var = this.u7AVZt5.QVd7WzeM;
        if (hx1Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.QsFrG - hx1Var.K9OlLG));
    }

    public final void AAWjF6fH() {
        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
        if (hx1Var == null) {
            return;
        }
        Graphics_o35Jb o35jb = hx1Var.wZgCypW;
        for (int i = 0; i < 2; i++) {
            if (o35jb.Nz1TwXGk(i)) {
                this.ADIKda[i].rj2oTU();
            }
        }
    }

    public final void ABtCvv(boolean Ads_z) {
        hx1 hx1Var = this.u7AVZt5.QVd7WzeM;
        w52 w52Var = hx1Var == null ? this.nxY6Wnl.whjgU : hx1Var.HFMOOd6dn.f6rOkeW;
        boolean equals = this.nxY6Wnl.QVd7WzeM.equals(w52Var);
        if (!equals) {
            this.nxY6Wnl = this.nxY6Wnl.HFMOOd6dn(w52Var);
        }
        dy1 dy1Var = this.nxY6Wnl;
        dy1Var.VqSO4Lt = hx1Var == null ? dy1Var.rj2oTU : hx1Var.ul9uLJUM();
        dy1 dy1Var2 = this.nxY6Wnl;
        dy1Var2.qLct9R1Ik = A05T2PMh(dy1Var2.VqSO4Lt);
        if ((!equals || Ads_z) && hx1Var != null && hx1Var.l844Z) {
            VIhQS3(hx1Var.HFMOOd6dn.f6rOkeW, hx1Var.LyrUgTu, hx1Var.wZgCypW);
        }
    }

    public final void ADIKda(boolean Ads_z) {
        w52 w52Var = this.u7AVZt5.pCMOplmOO.HFMOOd6dn.f6rOkeW;
        long rj2oTU = rj2oTU(w52Var, this.nxY6Wnl.rj2oTU, true, false);
        if (rj2oTU != this.nxY6Wnl.rj2oTU) {
            dy1 dy1Var = this.nxY6Wnl;
            this.nxY6Wnl = w1oFEcp8(w52Var, rj2oTU, dy1Var.ezDzCv6, dy1Var.ul9uLJUM, Ads_z, 5);
        }
    }

    public final void BeCsUfuE(g8 g8Var, w52 w52Var, g8 g8Var2, w52 w52Var2, long j, boolean Ads_z) {
        if (!K9OlLG(g8Var, w52Var)) {
            b1 b1Var = w52Var.whjgU() ? b1.ul9uLJUM : this.nxY6Wnl.wZgCypW;
            ik0 ik0Var = this.O6GpiiET;
            if (ik0Var.pCMOplmOO().equals(b1Var)) {
                return;
            }
            this.wZgCypW.UgSSdblux(16);
            ik0Var.whjgU(b1Var);
            vnhhF08tq(this.nxY6Wnl.wZgCypW, b1Var.f6rOkeW, false, false);
            return;
        }
        Object obj = w52Var.f6rOkeW;
        a7 a7Var = this.rj2oTU;
        int i = g8Var.wZgCypW(obj, a7Var).ezDzCv6;
        o7 o7Var = this.qLct9R1Ik;
        g8Var.whjgU(i, o7Var, 0L);
        PLv4YlV pLv4YlV = o7Var.pCMOplmOO;
        String str = to0.f6rOkeW;
        et1 et1Var = this.RJNeFuOXC;
        et1Var.getClass();
        pLv4YlV.getClass();
        long O6GpiiET = to0.O6GpiiET(-9223372036854775807L);
        et1Var.ezDzCv6 = O6GpiiET;
        et1Var.UgSSdblux = O6GpiiET;
        et1Var.HFMOOd6dn = O6GpiiET;
        et1Var.f6rOkeW();
        if (j != -9223372036854775807L) {
            et1Var.ul9uLJUM = wZgCypW(g8Var, obj, j);
            et1Var.f6rOkeW();
            return;
        }
        if (!Objects.equals(!g8Var2.HFMOOd6dn() ? g8Var2.whjgU(g8Var2.wZgCypW(w52Var2.f6rOkeW, a7Var).ezDzCv6, o7Var, 0L).f6rOkeW : null, o7Var.f6rOkeW) || Ads_z) {
            et1Var.ul9uLJUM = -9223372036854775807L;
            et1Var.f6rOkeW();
        }
    }

    public final boolean DeqBrqJkz() {
        for (int i = 0; i < 2; i++) {
            kx1 kx1Var = this.u7AVZt5;
            if (kx1Var.pCMOplmOO != kx1Var.ADIKda[i]) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    public final void ETXmI() {
        long j;
        ?? r11;
        boolean Ads_z;
        long j2;
        long j3;
        long max;
        kx1 kx1Var = this.u7AVZt5;
        hx1 hx1Var = kx1Var.pCMOplmOO;
        if (hx1Var == null) {
            return;
        }
        long nccOKIk2y = hx1Var.l844Z ? hx1Var.f6rOkeW.nccOKIk2y() : -9223372036854775807L;
        if (nccOKIk2y != -9223372036854775807L) {
            if (!hx1Var.whjgU()) {
                kx1Var.kYyJL6z(hx1Var);
                lfEweIeJ();
                ABtCvv(false);
                udFZ2CUi();
            }
            rGxYDgGQl(nccOKIk2y, true);
            if (nccOKIk2y != this.nxY6Wnl.rj2oTU) {
                dy1 dy1Var = this.nxY6Wnl;
                j = -9223372036854775807L;
                r11 = 0;
                this.nxY6Wnl = w1oFEcp8(dy1Var.whjgU, nccOKIk2y, dy1Var.ezDzCv6, nccOKIk2y, true, 5);
            } else {
                j = -9223372036854775807L;
                r11 = 0;
            }
        } else {
            j = -9223372036854775807L;
            boolean z2 = false;
            ik0 ik0Var = this.O6GpiiET;
            boolean DeqBrqJkz = DeqBrqJkz();
            df dfVar = (df) ik0Var.QVd7WzeM;
            MediaCodec_z42 z42Var = (MediaCodec_z42) ik0Var.yzolvGg;
            if (z42Var == null || z42Var.IexGxNR() || ((DeqBrqJkz && ((MediaCodec_z42) ik0Var.yzolvGg).K9OlLG != 2) || (!((MediaCodec_z42) ik0Var.yzolvGg).Nz1TwXGk() && (DeqBrqJkz || ((MediaCodec_z42) ik0Var.yzolvGg).vMWSEP5G())))) {
                ik0Var.ADIKda = true;
                if (ik0Var.AAWjF6fH && !dfVar.AAWjF6fH) {
                    dfVar.ETXmI = SystemClock.elapsedRealtime();
                    dfVar.AAWjF6fH = true;
                }
            } else {
                gx1 gx1Var = (gx1) ik0Var.LyrUgTu;
                gx1Var.getClass();
                long l844Z = gx1Var.l844Z();
                if (ik0Var.ADIKda) {
                    if (l844Z >= dfVar.l844Z()) {
                        ik0Var.ADIKda = false;
                        if (ik0Var.AAWjF6fH && !dfVar.AAWjF6fH) {
                            dfVar.ETXmI = SystemClock.elapsedRealtime();
                            dfVar.AAWjF6fH = true;
                        }
                    } else if (dfVar.AAWjF6fH) {
                        dfVar.f6rOkeW(dfVar.l844Z());
                        dfVar.AAWjF6fH = false;
                    }
                }
                dfVar.f6rOkeW(l844Z);
                b1 pCMOplmOO = gx1Var.pCMOplmOO();
                if (!pCMOplmOO.equals((b1) dfVar.yzolvGg)) {
                    dfVar.whjgU(pCMOplmOO);
                    ((MediaCodec_yw1) ik0Var.ETXmI).wZgCypW.ezDzCv6(16, pCMOplmOO).f6rOkeW();
                }
            }
            long l844Z2 = ik0Var.l844Z();
            this.QsFrG = l844Z2;
            long j4 = l844Z2 - hx1Var.K9OlLG;
            long j5 = this.nxY6Wnl.rj2oTU;
            ArrayList arrayList = this.v1apS;
            if (!arrayList.isEmpty() && !this.nxY6Wnl.whjgU.whjgU()) {
                if (this.oi1me3gJ) {
                    this.oi1me3gJ = false;
                }
                dy1 dy1Var2 = this.nxY6Wnl;
                dy1Var2.f6rOkeW.l844Z(dy1Var2.whjgU.f6rOkeW);
                int min = Math.min(this.rinpGNjq6, arrayList.size());
                if (min > 0 && arrayList.get(min - 1) != null) {
                    Analytics_hLre3N.K9OlLG();
                    return;
                } else {
                    if (min < arrayList.size() && arrayList.get(min) != null) {
                        Analytics_hLre3N.K9OlLG();
                        return;
                    }
                    this.rinpGNjq6 = min;
                }
            }
            if (ik0Var.HFMOOd6dn()) {
                boolean z3 = !this.vnhhF08tq.ezDzCv6;
                dy1 dy1Var3 = this.nxY6Wnl;
                this.nxY6Wnl = w1oFEcp8(dy1Var3.whjgU, j4, dy1Var3.ezDzCv6, j4, z3, 6);
                r11 = z2;
            } else {
                dy1 dy1Var4 = this.nxY6Wnl;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                dy1Var4.O6GpiiET++;
                dy1Var4.rj2oTU = j4;
                dy1Var4.rGxYDgGQl = elapsedRealtime;
                dy1Var4.O6GpiiET++;
                r11 = z2;
            }
        }
        this.nxY6Wnl.VqSO4Lt = kx1Var.QVd7WzeM.ul9uLJUM();
        dy1 dy1Var5 = this.nxY6Wnl;
        dy1Var5.qLct9R1Ik = A05T2PMh(dy1Var5.VqSO4Lt);
        dy1 dy1Var6 = this.nxY6Wnl;
        if (dy1Var6.ETXmI && dy1Var6.l844Z == 3 && K9OlLG(dy1Var6.f6rOkeW, dy1Var6.whjgU)) {
            dy1 dy1Var7 = this.nxY6Wnl;
            float f = 1.0f;
            if (dy1Var7.wZgCypW.f6rOkeW == 1.0f) {
                et1 et1Var = this.RJNeFuOXC;
                long wZgCypW = wZgCypW(dy1Var7.f6rOkeW, dy1Var7.whjgU.f6rOkeW, dy1Var7.rj2oTU);
                long j6 = this.nxY6Wnl.qLct9R1Ik;
                if (et1Var.ezDzCv6 != j) {
                    long j7 = wZgCypW - j6;
                    long j8 = et1Var.QVd7WzeM;
                    if (j8 == j) {
                        et1Var.QVd7WzeM = j7;
                        et1Var.ETXmI = 0L;
                        Ads_z = 2;
                    } else {
                        Ads_z = 2;
                        et1Var.QVd7WzeM = Math.max(j7, (long) ((j7 * 9.999871E-4f) + (j8 * 0.999f)));
                        et1Var.ETXmI = (long) ((Math.abs(j7 - r12) * 9.999871E-4f) + (et1Var.ETXmI * 0.999f));
                    }
                    if (et1Var.AAWjF6fH != j) {
                        j2 = 1000;
                        if (SystemClock.elapsedRealtime() - et1Var.AAWjF6fH < 1000) {
                            f = et1Var.ADIKda;
                        }
                    } else {
                        j2 = 1000;
                    }
                    et1Var.AAWjF6fH = SystemClock.elapsedRealtime();
                    long j9 = (et1Var.ETXmI * 3) + et1Var.QVd7WzeM;
                    if (et1Var.pCMOplmOO > j9) {
                        long O6GpiiET = to0.O6GpiiET(j2);
                        boolean Ads_z4 = Ads_z;
                        float f2 = et1Var.ADIKda - 1.0f;
                        long j10 = et1Var.l844Z;
                        j3 = wZgCypW;
                        float f3 = O6GpiiET;
                        long j11 = et1Var.pCMOplmOO - (((long) (f2 * f3)) + ((long) (0.029999971f * f3)));
                        long[] jArr = new long[3];
                        jArr[r11] = j9;
                        jArr[1] = j10;
                        jArr[Ads_z4 ? 1 : 0] = j11;
                        max = jArr[r11];
                        for (int i = 1; i < 3; i++) {
                            long j12 = jArr[i];
                            if (j12 > max) {
                                max = j12;
                            }
                        }
                        et1Var.pCMOplmOO = max;
                    } else {
                        j3 = wZgCypW;
                        long max2 = j3 - ((long) (Math.max(TimelineKeyframeEngine.ezDzCv6, et1Var.ADIKda - 1.0f) / 1.0E-7f));
                        long j13 = et1Var.pCMOplmOO;
                        String str = to0.f6rOkeW;
                        max = Math.max(j13, Math.min(max2, j9));
                        et1Var.pCMOplmOO = max;
                        long j14 = et1Var.HFMOOd6dn;
                        if (j14 != j && max > j14) {
                            et1Var.pCMOplmOO = j14;
                            max = j14;
                        }
                    }
                    long j15 = j3 - max;
                    if (Math.abs(j15) < et1Var.f6rOkeW) {
                        et1Var.ADIKda = 1.0f;
                        f = 1.0f;
                    } else {
                        f = Math.max(0.97f, Math.min((j15 * 1.0E-7f) + 1.0f, 1.03f));
                        et1Var.ADIKda = f;
                    }
                }
                ik0 ik0Var2 = this.O6GpiiET;
                if (ik0Var2.pCMOplmOO().f6rOkeW != f) {
                    b1 b1Var = new b1(f, this.nxY6Wnl.wZgCypW.whjgU);
                    this.wZgCypW.UgSSdblux(16);
                    this.O6GpiiET.whjgU(b1Var);
                    vnhhF08tq(this.nxY6Wnl.wZgCypW, ik0Var2.pCMOplmOO().f6rOkeW, r11, r11);
                }
            }
        }
    }

    public final void EdgpIq(hx1 hx1Var, int i, boolean Ads_z, long j) {
        int i2;
        int i3;
        my1 my1Var = this.ADIKda[i];
        if (my1Var.UgSSdblux()) {
            return;
        }
        boolean z2 = hx1Var == this.u7AVZt5.pCMOplmOO;
        Graphics_o35Jb o35jb = hx1Var.wZgCypW;
        ly1 ly1Var = ((ly1[]) o35jb.QVd7WzeM)[i];
        LyWrbTPVj lyWrbTPVj = ((LyWrbTPVj[]) o35jb.ETXmI)[i];
        boolean z3 = Je7HgT() && this.nxY6Wnl.l844Z == 3;
        boolean Ads_z4 = !Ads_z && z3;
        this.nRQYckxJL++;
        u62 u62Var = hx1Var.ezDzCv6[i];
        long j2 = hx1Var.K9OlLG;
        w52 w52Var = hx1Var.HFMOOd6dn.f6rOkeW;
        if (lyWrbTPVj != null) {
            i2 = lyWrbTPVj.whjgU();
            i3 = 0;
        } else {
            i2 = 0;
            i3 = 0;
        }
        i42[] i42VarArr = new i42[i2];
        while (i3 < i2) {
            lyWrbTPVj.getClass();
            i42VarArr[i3] = lyWrbTPVj.kYyJL6z(i3);
            i3++;
        }
        int i4 = my1Var.ul9uLJUM;
        ik0 ik0Var = this.O6GpiiET;
        if (i4 == 0 || i4 == 2 || i4 == 5) {
            my1Var.l844Z = true;
            MediaCodec_z42 z42Var = my1Var.f6rOkeW;
            PoseTrack_ATPsxy9L.QsFrG(z42Var.K9OlLG == 0);
            z42Var.ETXmI = ly1Var;
            z42Var.u7AVZt5 = w52Var;
            z42Var.K9OlLG = 1;
            z42Var.Jtx7w0m(Ads_z4, z2);
            z42Var.tbvUv(i42VarArr, u62Var, j, j2, w52Var);
            z42Var.DeqBrqJkz(j, Ads_z4, true);
            ik0Var.ezDzCv6(z42Var);
        } else {
            my1Var.UgSSdblux = true;
            MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
            z42Var2.getClass();
            PoseTrack_ATPsxy9L.QsFrG(z42Var2.K9OlLG == 0);
            z42Var2.ETXmI = ly1Var;
            z42Var2.u7AVZt5 = w52Var;
            z42Var2.K9OlLG = 1;
            z42Var2.Jtx7w0m(Ads_z4, z2);
            z42Var2.tbvUv(i42VarArr, u62Var, j, j2, w52Var);
            z42Var2.DeqBrqJkz(j, Ads_z4, true);
            ik0Var.ezDzCv6(z42Var2);
        }
        hw1 hw1Var = new hw1(this);
        MediaCodec_z42 ETXmI = my1Var.ETXmI(hx1Var);
        ETXmI.getClass();
        ETXmI.ezDzCv6(11, hw1Var);
        if (z3 && z2) {
            my1Var.rj2oTU();
        }
    }

    public final void HFMOOd6dn(float f) {
        this.JYycKj = f;
        float f2 = f * this.lfEweIeJ.HFMOOd6dn;
        for (int i = 0; i < 2; i++) {
            my1 my1Var = this.ADIKda[i];
            MediaCodec_z42 z42Var = my1Var.f6rOkeW;
            if (z42Var.AAWjF6fH == 1) {
                Float valueOf = Float.valueOf(f2);
                z42Var.ezDzCv6(2, valueOf);
                MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
                if (z42Var2 != null) {
                    z42Var2.ezDzCv6(2, valueOf);
                }
            }
        }
    }

    public final void HyZdy() {
        boolean Ads_z;
        kx1 kx1Var = this.u7AVZt5;
        kx1Var.u7AVZt5();
        hx1 hx1Var = kx1Var.ETXmI;
        if (hx1Var != null) {
            q52 q52Var = hx1Var.f6rOkeW;
            if ((!hx1Var.ul9uLJUM || hx1Var.l844Z) && !q52Var.whjgU()) {
                g8 g8Var = this.nxY6Wnl.f6rOkeW;
                if (hx1Var.l844Z) {
                    q52Var.ul9uLJUM();
                }
                if (this.LyrUgTu.pCMOplmOO()) {
                    if (!hx1Var.ul9uLJUM) {
                        long j = hx1Var.HFMOOd6dn.whjgU;
                        hx1Var.ul9uLJUM = true;
                        q52Var.HFMOOd6dn(this, j);
                        return;
                    }
                    dx1 dx1Var = new dx1();
                    dx1Var.f6rOkeW = this.QsFrG - hx1Var.K9OlLG;
                    float f = this.O6GpiiET.pCMOplmOO().f6rOkeW;
                    PoseTrack_ATPsxy9L.IexGxNR(f > TimelineKeyframeEngine.ezDzCv6 || f == -3.4028235E38f);
                    dx1Var.whjgU = f;
                    long j2 = this.EdgpIq;
                    if (j2 >= 0) {
                        Ads_z = true;
                    } else if (j2 == -9223372036854775807L) {
                        Ads_z = true;
                        j2 = -9223372036854775807L;
                    } else {
                        Ads_z = false;
                    }
                    PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
                    dx1Var.ezDzCv6 = j2;
                    fx1 fx1Var = new fx1(dx1Var);
                    PoseTrack_ATPsxy9L.QsFrG(hx1Var.yzolvGg == null);
                    q52Var.QVd7WzeM(fx1Var);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:238:0x02b5, code lost:
    
        r13.UgSSdblux.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0238, code lost:
    
        if (r14 != r18) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x033f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0476  */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void IexGxNR(g8 g8Var, boolean Ads_z) {
        long j;
        boolean z2;
        boolean z3;
        long j2;
        kx1 kx1Var;
        a7 a7Var;
        w52 w52Var;
        g8 g8Var2;
        Object obj;
        long j3;
        int i;
        int i2;
        Object obj2;
        long j4;
        boolean Ads_z4;
        boolean z5;
        boolean z6;
        int i3;
        boolean z7;
        a7 a7Var2;
        dy1 dy1Var;
        kx1 kx1Var2;
        Object obj3;
        long j5;
        boolean z8;
        long j6;
        g8 g8Var3;
        boolean z9;
        w52 whjgU;
        dy1 dy1Var2;
        kx1 kx1Var3;
        g8 g8Var4;
        boolean z10;
        int i4;
        boolean z11;
        w52 w52Var2;
        boolean z12;
        boolean z13;
        boolean z14;
        int i5;
        long j7;
        boolean z15;
        boolean z16;
        boolean z17;
        int i6;
        Object obj4;
        boolean z18;
        int i7;
        long j8;
        boolean z19;
        boolean z20;
        boolean z21;
        w52 w52Var3;
        boolean z22;
        g8 g8Var5;
        int Ads_i8;
        int UI_i9;
        int[] iArr;
        int i10;
        long longValue;
        Object obj5;
        int i11;
        boolean z23;
        boolean z24;
        g8 g8Var6;
        boolean z25;
        int i12;
        w52 w52Var4;
        Throwable th;
        long j9;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        kx1 kx1Var4;
        g8 g8Var7;
        boolean z26;
        int i13;
        boolean z27;
        kx1 kx1Var5 = this.u7AVZt5;
        dy1 dy1Var3 = this.nxY6Wnl;
        ww1 ww1Var = this.vm8bbaTX;
        a7 a7Var3 = this.rj2oTU;
        int i14 = this.A05T2PMh;
        boolean z28 = this.VIhQS3;
        boolean z29 = this.j8bBm6Bc;
        if (g8Var.HFMOOd6dn()) {
            w52 w52Var5 = dy1.v1apS;
            w52 w52Var6 = dy1Var3.whjgU;
            boolean z30 = (w52Var5.equals(w52Var6) && dy1Var3.rj2oTU == 0) ? false : true;
            if (z30 && Ads_z) {
                g8 g8Var8 = dy1Var3.f6rOkeW;
                if (!g8Var8.HFMOOd6dn() && !g8Var8.wZgCypW(w52Var6.f6rOkeW, a7Var3).l844Z) {
                    z27 = true;
                    w52Var3 = w52Var5;
                    z21 = z27;
                    z20 = z30;
                    j8 = 0;
                    z22 = false;
                    j = -9223372036854775807L;
                    z12 = true;
                    j5 = -9223372036854775807L;
                    g8Var4 = g8Var;
                    kx1Var3 = kx1Var5;
                    i7 = 4;
                    z19 = false;
                }
            }
            z27 = false;
            w52Var3 = w52Var5;
            z21 = z27;
            z20 = z30;
            j8 = 0;
            z22 = false;
            j = -9223372036854775807L;
            z12 = true;
            j5 = -9223372036854775807L;
            g8Var4 = g8Var;
            kx1Var3 = kx1Var5;
            i7 = 4;
            z19 = false;
        } else {
            w52 w52Var7 = dy1Var3.whjgU;
            Object obj6 = w52Var7.f6rOkeW;
            g8 g8Var9 = dy1Var3.f6rOkeW;
            if (g8Var9.HFMOOd6dn()) {
                j = -9223372036854775807L;
            } else {
                j = -9223372036854775807L;
                if (!g8Var9.wZgCypW(w52Var7.f6rOkeW, a7Var3).l844Z) {
                    z2 = false;
                    if (!w52Var7.whjgU() || z2) {
                        z3 = z2;
                        j2 = dy1Var3.ezDzCv6;
                    } else {
                        z3 = z2;
                        j2 = dy1Var3.rj2oTU;
                    }
                    o7 o7Var = this.qLct9R1Ik;
                    if (ww1Var == null) {
                        g8Var2 = g8Var;
                        Pair wG8XtF = wG8XtF(g8Var2, ww1Var, i14, z28, o7Var, a7Var3);
                        if (wG8XtF == null) {
                            kx1Var = kx1Var5;
                            i11 = g8Var2.QVd7WzeM(z28);
                            obj = obj6;
                            w52Var = w52Var7;
                            longValue = j2;
                            z24 = false;
                            z6 = true;
                            z23 = false;
                        } else {
                            w52Var = w52Var7;
                            long j13 = ww1Var.ezDzCv6;
                            Object obj7 = wG8XtF.first;
                            if (j13 == j) {
                                i11 = g8Var2.wZgCypW(obj7, a7Var3).ezDzCv6;
                                obj5 = obj6;
                                longValue = j2;
                                z23 = false;
                            } else {
                                longValue = ((Long) wG8XtF.second).longValue();
                                obj5 = obj7;
                                i11 = -1;
                                z23 = true;
                            }
                            kx1Var = kx1Var5;
                            z24 = dy1Var3.l844Z == 4;
                            obj = obj5;
                            z6 = false;
                        }
                        i2 = i11;
                        j3 = longValue;
                        a7Var = a7Var3;
                        z5 = z24;
                        Ads_z4 = z23;
                        i = -1;
                    } else {
                        kx1Var = kx1Var5;
                        a7Var = a7Var3;
                        w52Var = w52Var7;
                        g8Var2 = g8Var;
                        g8 g8Var10 = dy1Var3.f6rOkeW;
                        if (g8Var10.HFMOOd6dn()) {
                            i2 = g8Var2.QVd7WzeM(z28);
                            obj = obj6;
                            j3 = j2;
                            i = -1;
                            z5 = false;
                            z6 = false;
                        } else if (g8Var2.l844Z(obj6) == -1) {
                            int nRQYckxJL = nRQYckxJL(o7Var, a7Var, i14, z28, obj6, g8Var10, g8Var2);
                            o7Var = o7Var;
                            g8Var2 = g8Var2;
                            obj6 = obj6;
                            if (nRQYckxJL == -1) {
                                i3 = g8Var2.QVd7WzeM(z28);
                                z7 = true;
                            } else {
                                i3 = nRQYckxJL;
                                z7 = false;
                            }
                            z6 = z7;
                            i2 = i3;
                            obj = obj6;
                            j3 = j2;
                            i = -1;
                            z5 = false;
                        } else {
                            if (j2 == j) {
                                i2 = g8Var2.wZgCypW(obj6, a7Var).ezDzCv6;
                                obj = obj6;
                                j3 = j2;
                                i = -1;
                            } else if (z3) {
                                g8Var10.wZgCypW(obj6, a7Var);
                                if (g8Var10.whjgU(a7Var.ezDzCv6, o7Var, 0L).QVd7WzeM == g8Var10.l844Z(obj6)) {
                                    Pair yzolvGg = g8Var2.yzolvGg(o7Var, a7Var, g8Var2.wZgCypW(obj6, a7Var).ezDzCv6, j2);
                                    o7Var = o7Var;
                                    a7Var = a7Var;
                                    obj2 = yzolvGg.first;
                                    j4 = ((Long) yzolvGg.second).longValue();
                                } else if (g8Var2.wZgCypW(obj6, a7Var).ul9uLJUM != j) {
                                    long j14 = a7Var.ul9uLJUM - 1;
                                    String str = to0.f6rOkeW;
                                    j4 = Math.max(0L, Math.min(j2, j14));
                                    obj2 = obj6;
                                } else {
                                    obj2 = obj6;
                                    j4 = j2;
                                }
                                long j15 = j4;
                                obj = obj2;
                                j3 = j15;
                                Ads_z4 = true;
                                i = -1;
                                i2 = -1;
                                z5 = false;
                                z6 = false;
                            } else {
                                obj = obj6;
                                j3 = j2;
                                i = -1;
                                i2 = -1;
                            }
                            z5 = false;
                            z6 = false;
                        }
                        Ads_z4 = false;
                    }
                    if (i2 == i) {
                        a7 a7Var4 = a7Var;
                        Pair yzolvGg2 = g8Var2.yzolvGg(o7Var, a7Var4, i2, -9223372036854775807L);
                        Object obj8 = yzolvGg2.first;
                        long longValue2 = ((Long) yzolvGg2.second).longValue();
                        a7Var2 = a7Var4;
                        dy1Var = dy1Var3;
                        obj3 = obj8;
                        z8 = z29;
                        kx1Var2 = kx1Var;
                        j6 = longValue2;
                        j5 = j;
                        z9 = z3;
                        g8Var3 = g8Var;
                    } else {
                        a7Var2 = a7Var;
                        dy1Var = dy1Var3;
                        kx1Var2 = kx1Var;
                        obj3 = obj;
                        j5 = j3;
                        z8 = z29;
                        j6 = j5;
                        g8Var3 = g8Var;
                        z9 = z3;
                    }
                    whjgU = kx1Var2.whjgU(dy1Var, g8Var3, obj3, z8, z9);
                    dy1Var2 = dy1Var;
                    kx1Var3 = kx1Var2;
                    g8Var4 = g8Var3;
                    z10 = z9;
                    i4 = whjgU.l844Z;
                    if (i4 == i) {
                        z11 = z5;
                        w52Var2 = w52Var;
                        z12 = z6;
                        int i15 = w52Var2.l844Z;
                        if (i15 == i || i4 < i15) {
                            z13 = false;
                            a7 wZgCypW = g8Var4.wZgCypW(obj3, a7Var2);
                            z14 = z13;
                            i5 = w52Var2.l844Z;
                            if (i5 == i) {
                                j7 = j2;
                            } else {
                                tl tlVar = wZgCypW.UgSSdblux;
                                tlVar.getClass();
                                if (i5 >= 0) {
                                    j7 = j2;
                                } else {
                                    tlVar.f6rOkeW(i5).getClass();
                                    j7 = j2;
                                    long j16 = wZgCypW.ul9uLJUM;
                                    if (j16 < 0) {
                                    }
                                }
                                z15 = false;
                                boolean equals = obj6.equals(obj3);
                                z16 = (equals || w52Var2.whjgU() || whjgU.whjgU() || !z15 || !z14) ? false : true;
                                a7 wZgCypW2 = g8Var4.wZgCypW(obj3, a7Var2);
                                if (!z10 && j7 == j5 && obj6.equals(whjgU.f6rOkeW)) {
                                    if (w52Var2.whjgU()) {
                                        wZgCypW2.ezDzCv6(w52Var2.whjgU);
                                    }
                                    if (whjgU.whjgU()) {
                                        wZgCypW2.ezDzCv6(whjgU.whjgU);
                                    }
                                }
                                if (true == z16) {
                                    whjgU = w52Var2;
                                }
                                if (whjgU.whjgU()) {
                                    if (equals && w52Var2.whjgU()) {
                                        KHmGwwjzt f6rOkeW = g8Var4.wZgCypW(obj3, a7Var2).UgSSdblux.f6rOkeW(w52Var2.whjgU);
                                        f6rOkeW.getClass();
                                        long j17 = dy1Var2.ezDzCv6;
                                        if (j17 == j || j17 < 0) {
                                            int i16 = f6rOkeW.f6rOkeW;
                                            int i17 = w52Var2.ezDzCv6;
                                            if (i16 > i17 && f6rOkeW.ul9uLJUM[i17] == 2) {
                                                long j18 = g8Var4.wZgCypW(obj3, a7Var2).ul9uLJUM;
                                                if (j18 != j) {
                                                    j6 = Math.min(j18 - 1, j6);
                                                }
                                                j5 = j6;
                                            }
                                        }
                                    }
                                } else if (whjgU.equals(w52Var2)) {
                                    j6 = dy1Var2.rj2oTU;
                                } else {
                                    g8Var4.wZgCypW(whjgU.f6rOkeW, a7Var2);
                                    int i18 = whjgU.ezDzCv6;
                                    KHmGwwjzt f6rOkeW2 = a7Var2.UgSSdblux.f6rOkeW(whjgU.whjgU);
                                    int i19 = 0;
                                    while (true) {
                                        int[] iArr2 = f6rOkeW2.ul9uLJUM;
                                        if (i19 >= iArr2.length || (i10 = iArr2[i19]) == 0 || i10 == 1) {
                                            break;
                                        } else {
                                            i19++;
                                        }
                                    }
                                    j6 = 0;
                                }
                                z17 = whjgU.equals(w52Var2) || j6 != dy1Var2.rj2oTU;
                                i6 = g8Var4.l844Z(obj6) != -1 ? 4 : 3;
                                obj4 = whjgU.f6rOkeW;
                                if (obj4.equals(obj6) && (Ads_i8 = whjgU.whjgU) != -1) {
                                    KHmGwwjzt f6rOkeW3 = g8Var4.wZgCypW(obj4, a7Var2).UgSSdblux.f6rOkeW(Ads_i8);
                                    UI_i9 = whjgU.ezDzCv6;
                                    iArr = f6rOkeW3.ul9uLJUM;
                                    if (UI_i9 < iArr.length || iArr[UI_i9] != 2) {
                                        i6 = 0;
                                    }
                                }
                                if (z17 && Ads_z) {
                                    g8Var5 = dy1Var2.f6rOkeW;
                                    if (!g8Var5.HFMOOd6dn() && !g8Var5.wZgCypW(obj6, a7Var2).l844Z) {
                                        z18 = true;
                                        i7 = i6;
                                        j8 = j6;
                                        z19 = Ads_z4;
                                        z20 = z17;
                                        z21 = z18;
                                        w52Var3 = whjgU;
                                        z22 = z11;
                                    }
                                }
                                z18 = false;
                                i7 = i6;
                                j8 = j6;
                                z19 = Ads_z4;
                                z20 = z17;
                                z21 = z18;
                                w52Var3 = whjgU;
                                z22 = z11;
                            }
                            z15 = true;
                            boolean equals2 = obj6.equals(obj3);
                            if (equals2) {
                            }
                            a7 wZgCypW22 = g8Var4.wZgCypW(obj3, a7Var2);
                            if (!z10) {
                                if (w52Var2.whjgU()) {
                                }
                                if (whjgU.whjgU()) {
                                }
                            }
                            if (true == z16) {
                            }
                            if (whjgU.whjgU()) {
                            }
                            if (whjgU.equals(w52Var2)) {
                            }
                            if (g8Var4.l844Z(obj6) != -1) {
                            }
                            obj4 = whjgU.f6rOkeW;
                            if (obj4.equals(obj6)) {
                                KHmGwwjzt f6rOkeW32 = g8Var4.wZgCypW(obj4, a7Var2).UgSSdblux.f6rOkeW(Ads_i8);
                                UI_i9 = whjgU.ezDzCv6;
                                iArr = f6rOkeW32.ul9uLJUM;
                                if (UI_i9 < iArr.length) {
                                }
                                i6 = 0;
                            }
                            if (z17) {
                                g8Var5 = dy1Var2.f6rOkeW;
                                if (!g8Var5.HFMOOd6dn()) {
                                    z18 = true;
                                    i7 = i6;
                                    j8 = j6;
                                    z19 = Ads_z4;
                                    z20 = z17;
                                    z21 = z18;
                                    w52Var3 = whjgU;
                                    z22 = z11;
                                }
                            }
                            z18 = false;
                            i7 = i6;
                            j8 = j6;
                            z19 = Ads_z4;
                            z20 = z17;
                            z21 = z18;
                            w52Var3 = whjgU;
                            z22 = z11;
                        }
                    } else {
                        z11 = z5;
                        w52Var2 = w52Var;
                        z12 = z6;
                    }
                    z13 = true;
                    a7 wZgCypW3 = g8Var4.wZgCypW(obj3, a7Var2);
                    z14 = z13;
                    i5 = w52Var2.l844Z;
                    if (i5 == i) {
                    }
                    z15 = true;
                    boolean equals22 = obj6.equals(obj3);
                    if (equals22) {
                    }
                    a7 wZgCypW222 = g8Var4.wZgCypW(obj3, a7Var2);
                    if (!z10) {
                    }
                    if (true == z16) {
                    }
                    if (whjgU.whjgU()) {
                    }
                    if (whjgU.equals(w52Var2)) {
                    }
                    if (g8Var4.l844Z(obj6) != -1) {
                    }
                    obj4 = whjgU.f6rOkeW;
                    if (obj4.equals(obj6)) {
                    }
                    if (z17) {
                    }
                    z18 = false;
                    i7 = i6;
                    j8 = j6;
                    z19 = Ads_z4;
                    z20 = z17;
                    z21 = z18;
                    w52Var3 = whjgU;
                    z22 = z11;
                }
            }
            z2 = true;
            if (w52Var7.whjgU()) {
            }
            z3 = z2;
            j2 = dy1Var3.ezDzCv6;
            o7 o7Var2 = this.qLct9R1Ik;
            if (ww1Var == null) {
            }
            if (i2 == i) {
            }
            whjgU = kx1Var2.whjgU(dy1Var, g8Var3, obj3, z8, z9);
            dy1Var2 = dy1Var;
            kx1Var3 = kx1Var2;
            g8Var4 = g8Var3;
            z10 = z9;
            i4 = whjgU.l844Z;
            if (i4 == i) {
            }
            z13 = true;
            a7 wZgCypW32 = g8Var4.wZgCypW(obj3, a7Var2);
            z14 = z13;
            i5 = w52Var2.l844Z;
            if (i5 == i) {
            }
            z15 = true;
            boolean equals222 = obj6.equals(obj3);
            if (equals222) {
            }
            a7 wZgCypW2222 = g8Var4.wZgCypW(obj3, a7Var2);
            if (!z10) {
            }
            if (true == z16) {
            }
            if (whjgU.whjgU()) {
            }
            if (whjgU.equals(w52Var2)) {
            }
            if (g8Var4.l844Z(obj6) != -1) {
            }
            obj4 = whjgU.f6rOkeW;
            if (obj4.equals(obj6)) {
            }
            if (z17) {
            }
            z18 = false;
            i7 = i6;
            j8 = j6;
            z19 = Ads_z4;
            z20 = z17;
            z21 = z18;
            w52Var3 = whjgU;
            z22 = z11;
        }
        if (z12) {
            try {
                if (this.nxY6Wnl.l844Z != 1) {
                    ul9uLJUM(4);
                }
                LjzdkTaiR(false, false, false, true);
            } catch (Throwable th2) {
                th = th2;
                int i20 = i7;
                z25 = z20;
                i12 = i20;
                g8Var6 = g8Var4;
                w52Var4 = w52Var3;
                dy1 dy1Var4 = this.nxY6Wnl;
                g8 g8Var11 = dy1Var4.f6rOkeW;
                w52 w52Var8 = dy1Var4.whjgU;
                w52 w52Var9 = w52Var4;
                BeCsUfuE(g8Var6, w52Var9, g8Var11, w52Var8, true != z19 ? j : j8, false);
                if (!z25) {
                }
                if (z21) {
                }
                this.nxY6Wnl = w1oFEcp8(w52Var9, j10, j5, j9, z21, i12);
                nxY6Wnl();
                JDp16(g8Var6, this.nxY6Wnl.f6rOkeW);
                this.nxY6Wnl = this.nxY6Wnl.ezDzCv6(g8Var6);
                if (!g8Var6.HFMOOd6dn()) {
                }
                ABtCvv(false);
                this.wZgCypW.l844Z(2);
                throw th;
            }
        }
        my1[] my1VarArr = this.ADIKda;
        ?? r7 = 0;
        while (r7 < 2) {
            my1 my1Var = my1VarArr[r7];
            MediaCodec_z42 z42Var = my1Var.f6rOkeW;
            if (Objects.equals(z42Var.kYyJL6z, g8Var4)) {
                z26 = z22;
            } else {
                z42Var.kYyJL6z = g8Var4;
                z42Var.vnhhF08tq();
                z26 = z22;
                z42Var.bZnQgG().l844Z = z42Var.nccOKIk2y;
            }
            MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
            if (z42Var2 == null || Objects.equals(z42Var2.kYyJL6z, g8Var4)) {
                i13 = r7;
            } else {
                z42Var2.kYyJL6z = g8Var4;
                z42Var2.vnhhF08tq();
                i13 = r7;
                z42Var2.bZnQgG().l844Z = z42Var2.nccOKIk2y;
            }
            z22 = z26;
            r7 = i13 + 1;
        }
        boolean z31 = z22;
        try {
            if (z20) {
                g8 g8Var12 = g8Var4;
                kx1 kx1Var6 = kx1Var3;
                if (!g8Var12.HFMOOd6dn()) {
                    try {
                        for (hx1 hx1Var = kx1Var6.pCMOplmOO; hx1Var != null; hx1Var = hx1Var.yzolvGg) {
                            if (hx1Var.HFMOOd6dn.f6rOkeW.equals(w52Var3)) {
                                hx1Var.HFMOOd6dn = kx1Var6.f6rOkeW(g8Var12, hx1Var.HFMOOd6dn);
                            }
                        }
                        w52Var4 = w52Var3;
                        long j19 = j8;
                        try {
                            j8 = rj2oTU(w52Var4, j19, DeqBrqJkz(), z31);
                            dy1 dy1Var5 = this.nxY6Wnl;
                            w52 w52Var10 = w52Var4;
                            BeCsUfuE(g8Var, w52Var10, dy1Var5.f6rOkeW, dy1Var5.whjgU, true == z19 ? j : j8, false);
                            if (!z20 || j5 != this.nxY6Wnl.ezDzCv6) {
                                if (z21) {
                                    j11 = this.nxY6Wnl.ul9uLJUM;
                                    j12 = j8;
                                } else {
                                    j12 = j8;
                                    j11 = j12;
                                }
                                this.nxY6Wnl = w1oFEcp8(w52Var10, j12, j5, j11, z21, i7);
                            }
                            nxY6Wnl();
                            JDp16(g8Var, this.nxY6Wnl.f6rOkeW);
                            this.nxY6Wnl = this.nxY6Wnl.ezDzCv6(g8Var);
                            if (!g8Var.HFMOOd6dn()) {
                                this.vm8bbaTX = null;
                            }
                            ABtCvv(false);
                            this.wZgCypW.l844Z(2);
                        } catch (Throwable th3) {
                            th = th3;
                            j8 = j19;
                            int DataModel_i21 = i7;
                            z25 = z20;
                            i12 = DataModel_i21;
                            g8Var6 = g8Var12;
                            dy1 dy1Var42 = this.nxY6Wnl;
                            g8 g8Var112 = dy1Var42.f6rOkeW;
                            w52 w52Var82 = dy1Var42.whjgU;
                            w52 w52Var92 = w52Var4;
                            BeCsUfuE(g8Var6, w52Var92, g8Var112, w52Var82, true != z19 ? j : j8, false);
                            if (!z25 || j5 != this.nxY6Wnl.ezDzCv6) {
                                if (z21) {
                                    j10 = j8;
                                    j9 = j10;
                                } else {
                                    j9 = this.nxY6Wnl.ul9uLJUM;
                                    j10 = j8;
                                }
                                this.nxY6Wnl = w1oFEcp8(w52Var92, j10, j5, j9, z21, i12);
                            }
                            nxY6Wnl();
                            JDp16(g8Var6, this.nxY6Wnl.f6rOkeW);
                            this.nxY6Wnl = this.nxY6Wnl.ezDzCv6(g8Var6);
                            if (!g8Var6.HFMOOd6dn()) {
                                this.vm8bbaTX = null;
                            }
                            ABtCvv(false);
                            this.wZgCypW.l844Z(2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        w52Var4 = w52Var3;
                    }
                }
            } else {
                int i22 = 2;
                try {
                    jArr = new long[2];
                    int i23 = 0;
                    while (i23 < i22) {
                        jArr[i23] = jFnKp(kx1Var3.ADIKda[i23], i23);
                        i23++;
                        i22 = 2;
                    }
                    jArr2 = new long[i22];
                    int i24 = 0;
                    while (i24 < i22) {
                        jArr2[i24] = jFnKp(kx1Var3.AAWjF6fH[i24], i24);
                        i24++;
                        i22 = 2;
                    }
                    kx1Var4 = kx1Var3;
                    g8Var7 = g8Var4;
                } catch (Throwable th5) {
                    th = th5;
                    r7 = g8Var4;
                }
                try {
                    int wG8XtF2 = kx1Var4.wG8XtF(g8Var7, this.QsFrG, jArr, jArr2);
                    if ((wG8XtF2 & 1) != 0) {
                        ADIKda(false);
                    } else if ((wG8XtF2 & 2) != 0) {
                        lfEweIeJ();
                    }
                } catch (Throwable th6) {
                    th = th6;
                    r7 = g8Var7;
                    int i25 = i7;
                    z25 = z20;
                    i12 = i25;
                    g8Var6 = r7;
                    w52Var4 = w52Var3;
                    dy1 dy1Var422 = this.nxY6Wnl;
                    g8 g8Var1122 = dy1Var422.f6rOkeW;
                    w52 w52Var822 = dy1Var422.whjgU;
                    w52 w52Var922 = w52Var4;
                    BeCsUfuE(g8Var6, w52Var922, g8Var1122, w52Var822, true != z19 ? j : j8, false);
                    if (!z25) {
                    }
                    if (z21) {
                    }
                    this.nxY6Wnl = w1oFEcp8(w52Var922, j10, j5, j9, z21, i12);
                    nxY6Wnl();
                    JDp16(g8Var6, this.nxY6Wnl.f6rOkeW);
                    this.nxY6Wnl = this.nxY6Wnl.ezDzCv6(g8Var6);
                    if (!g8Var6.HFMOOd6dn()) {
                    }
                    ABtCvv(false);
                    this.wZgCypW.l844Z(2);
                    throw th;
                }
            }
            w52Var4 = w52Var3;
            dy1 dy1Var52 = this.nxY6Wnl;
            w52 w52Var102 = w52Var4;
            BeCsUfuE(g8Var, w52Var102, dy1Var52.f6rOkeW, dy1Var52.whjgU, true == z19 ? j : j8, false);
            if (!z20) {
            }
            if (z21) {
            }
            this.nxY6Wnl = w1oFEcp8(w52Var102, j12, j5, j11, z21, i7);
            nxY6Wnl();
            JDp16(g8Var, this.nxY6Wnl.f6rOkeW);
            this.nxY6Wnl = this.nxY6Wnl.ezDzCv6(g8Var);
            if (!g8Var.HFMOOd6dn()) {
            }
            ABtCvv(false);
            this.wZgCypW.l844Z(2);
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public final void JDp16(g8 g8Var, g8 g8Var2) {
        if (g8Var.HFMOOd6dn() && g8Var2.HFMOOd6dn()) {
            return;
        }
        ArrayList arrayList = this.v1apS;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            Analytics_hLre3N.K9OlLG();
        }
    }

    public final boolean Je7HgT() {
        dy1 dy1Var = this.nxY6Wnl;
        return dy1Var.ETXmI && dy1Var.LyrUgTu == 0;
    }

    public final boolean K9OlLG(g8 g8Var, w52 w52Var) {
        if (w52Var.whjgU() || g8Var.HFMOOd6dn()) {
            return false;
        }
        int i = g8Var.wZgCypW(w52Var.f6rOkeW, this.rj2oTU).ezDzCv6;
        o7 o7Var = this.qLct9R1Ik;
        g8Var.whjgU(i, o7Var, 0L);
        return o7Var.whjgU() && o7Var.HFMOOd6dn && o7Var.ul9uLJUM != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c4, code lost:
    
        if (r2.equals(r33.nxY6Wnl.whjgU) == false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ed A[LOOP:1: B:42:0x00ea->B:44:0x00ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void LjzdkTaiR(boolean Ads_z, boolean z2, boolean z3, boolean Ads_z4) {
        long j;
        g8 g8Var;
        w52 w52Var;
        List list;
        g8[] g8VarArr;
        int i;
        this.wZgCypW.UgSSdblux(2);
        dy1 dy1Var = this.nxY6Wnl;
        if (dy1Var.K9OlLG) {
            this.nxY6Wnl = dy1Var.ADIKda(SystemClock.elapsedRealtime());
        }
        this.jFnKp = false;
        boolean z5 = true;
        if (this.HyZdy != null) {
            this.vnhhF08tq.whjgU(1);
            this.HyZdy = null;
        }
        this.tGbU5au = null;
        efpUr(false, true);
        ik0 ik0Var = this.O6GpiiET;
        ik0Var.AAWjF6fH = false;
        df dfVar = (df) ik0Var.QVd7WzeM;
        if (dfVar.AAWjF6fH) {
            dfVar.f6rOkeW(dfVar.l844Z());
            dfVar.AAWjF6fH = false;
        }
        this.QsFrG = 1000000000000L;
        try {
            rDKpR1();
        } catch (RuntimeException | ot1 e) {
            EffectDef_ZbzY8.VIhQS3("Disable failed.", e);
        }
        if (Ads_z) {
            my1[] my1VarArr = this.ADIKda;
            for (int i2 = 0; i2 < 2; i2++) {
                try {
                    my1VarArr[i2].f6rOkeW();
                } catch (RuntimeException e2) {
                    EffectDef_ZbzY8.VIhQS3("Reset failed.", e2);
                }
            }
        }
        this.nRQYckxJL = 0;
        dy1 dy1Var2 = this.nxY6Wnl;
        w52 w52Var2 = dy1Var2.whjgU;
        long j2 = dy1Var2.rj2oTU;
        if (!this.nxY6Wnl.whjgU.whjgU()) {
            dy1 dy1Var3 = this.nxY6Wnl;
            a7 a7Var = this.rj2oTU;
            w52 w52Var3 = dy1Var3.whjgU;
            g8 g8Var2 = dy1Var3.f6rOkeW;
            if (!g8Var2.HFMOOd6dn() && !g8Var2.wZgCypW(w52Var3.f6rOkeW, a7Var).l844Z) {
                j = this.nxY6Wnl.rj2oTU;
                if (z2) {
                    this.vm8bbaTX = null;
                    Pair kYyJL6z = kYyJL6z(this.nxY6Wnl.f6rOkeW);
                    w52Var2 = (w52) kYyJL6z.first;
                    j2 = ((Long) kYyJL6z.second).longValue();
                    j = -9223372036854775807L;
                }
                z5 = false;
                long j3 = j2;
                long j4 = j;
                kx1 kx1Var = this.u7AVZt5;
                kx1Var.efpUr();
                this.ABtCvv = false;
                g8Var = this.nxY6Wnl.f6rOkeW;
                if (z3 && (g8Var instanceof iy1)) {
                    iy1 iy1Var = (iy1) g8Var;
                    w62 w62Var = (w62) this.nccOKIk2y.rGxYDgGQl;
                    g8VarArr = iy1Var.pCMOplmOO;
                    g8[] g8VarArr2 = new g8[g8VarArr.length];
                    for (i = 0; i < g8VarArr.length; i++) {
                        g8VarArr2[i] = new hy1(iy1Var, g8VarArr[i]);
                    }
                    g8Var = new iy1(g8VarArr2, iy1Var.ADIKda, w62Var);
                    if (w52Var2.whjgU != -1) {
                        Object obj = w52Var2.f6rOkeW;
                        a7 a7Var2 = this.rj2oTU;
                        g8Var.wZgCypW(obj, a7Var2);
                        o7 o7Var = this.qLct9R1Ik;
                        g8Var.whjgU(a7Var2.ezDzCv6, o7Var, 0L);
                        if (o7Var.whjgU()) {
                            w52Var = new w52(obj, w52Var2.ul9uLJUM);
                            g8 g8Var3 = g8Var;
                            dy1 dy1Var4 = this.nxY6Wnl;
                            int i3 = dy1Var4.l844Z;
                            ot1 ot1Var = Ads_z4 ? null : dy1Var4.UgSSdblux;
                            b72 b72Var = z5 ? b72.ul9uLJUM : dy1Var4.pCMOplmOO;
                            Graphics_o35Jb o35jb = z5 ? this.yzolvGg : dy1Var4.ADIKda;
                            if (z5) {
                                d41 d41Var = h41.AAWjF6fH;
                                list = l51.yzolvGg;
                            } else {
                                list = dy1Var4.AAWjF6fH;
                            }
                            this.nxY6Wnl = new dy1(g8Var3, w52Var, j4, j3, i3, ot1Var, false, b72Var, o35jb, list, w52Var, dy1Var4.ETXmI, dy1Var4.yzolvGg, dy1Var4.LyrUgTu, dy1Var4.wZgCypW, j3, 0L, j3, 0L, false);
                            if (z3) {
                                kx1Var.qLct9R1Ik();
                                Ads_WhJm0pmzs whJm0pmzs = this.nccOKIk2y;
                                HashMap hashMap = (HashMap) whJm0pmzs.K9OlLG;
                                for (sx1 sx1Var : hashMap.values()) {
                                    try {
                                        sx1Var.f6rOkeW.VqSO4Lt(sx1Var.whjgU);
                                    } catch (RuntimeException e3) {
                                        EffectDef_ZbzY8.VIhQS3("Failed to release child source.", e3);
                                    }
                                    e52 e52Var = sx1Var.f6rOkeW;
                                    qx1 qx1Var = sx1Var.ezDzCv6;
                                    e52Var.ETXmI(qx1Var);
                                    e52Var.yzolvGg(qx1Var);
                                }
                                hashMap.clear();
                                ((HashSet) whJm0pmzs.VqSO4Lt).clear();
                                whJm0pmzs.ADIKda = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                w52Var = w52Var2;
                g8 g8Var32 = g8Var;
                dy1 dy1Var42 = this.nxY6Wnl;
                int i32 = dy1Var42.l844Z;
                if (Ads_z4) {
                }
                b72 b72Var2 = z5 ? b72.ul9uLJUM : dy1Var42.pCMOplmOO;
                Graphics_o35Jb o35jb2 = z5 ? this.yzolvGg : dy1Var42.ADIKda;
                if (z5) {
                }
                this.nxY6Wnl = new dy1(g8Var32, w52Var, j4, j3, i32, ot1Var, false, b72Var2, o35jb2, list, w52Var, dy1Var42.ETXmI, dy1Var42.yzolvGg, dy1Var42.LyrUgTu, dy1Var42.wZgCypW, j3, 0L, j3, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.nxY6Wnl.ezDzCv6;
        if (z2) {
        }
        z5 = false;
        long j32 = j2;
        long j42 = j;
        kx1 kx1Var2 = this.u7AVZt5;
        kx1Var2.efpUr();
        this.ABtCvv = false;
        g8Var = this.nxY6Wnl.f6rOkeW;
        if (z3) {
            iy1 iy1Var2 = (iy1) g8Var;
            w62 w62Var2 = (w62) this.nccOKIk2y.rGxYDgGQl;
            g8VarArr = iy1Var2.pCMOplmOO;
            g8[] g8VarArr22 = new g8[g8VarArr.length];
            while (i < g8VarArr.length) {
            }
            g8Var = new iy1(g8VarArr22, iy1Var2.ADIKda, w62Var2);
            if (w52Var2.whjgU != -1) {
            }
        }
        w52Var = w52Var2;
        g8 g8Var322 = g8Var;
        dy1 dy1Var422 = this.nxY6Wnl;
        int i322 = dy1Var422.l844Z;
        if (Ads_z4) {
        }
        b72 b72Var22 = z5 ? b72.ul9uLJUM : dy1Var422.pCMOplmOO;
        Graphics_o35Jb o35jb22 = z5 ? this.yzolvGg : dy1Var422.ADIKda;
        if (z5) {
        }
        this.nxY6Wnl = new dy1(g8Var322, w52Var, j42, j32, i322, ot1Var, false, b72Var22, o35jb22, list, w52Var, dy1Var422.ETXmI, dy1Var422.yzolvGg, dy1Var422.LyrUgTu, dy1Var422.wZgCypW, j32, 0L, j32, 0L, false);
        if (z3) {
        }
    }

    public final void LyrUgTu(int i, boolean Ads_z) {
        boolean[] zArr = this.QVd7WzeM;
        if (zArr[i] != Ads_z) {
            zArr[i] = Ads_z;
            this.JDp16.HFMOOd6dn(new WorkMgr_MmKZ60O(this, i, Ads_z));
        }
    }

    public final void NypfFTf() {
        hx1 hx1Var = this.u7AVZt5.QVd7WzeM;
        boolean Ads_z = true;
        if (!this.ABtCvv && (hx1Var == null || !hx1Var.f6rOkeW.whjgU())) {
            Ads_z = false;
        }
        dy1 dy1Var = this.nxY6Wnl;
        if (Ads_z != dy1Var.HFMOOd6dn) {
            this.nxY6Wnl = dy1Var.UgSSdblux(Ads_z);
        }
    }

    public final boolean Nz1TwXGk() {
        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
        long j = hx1Var.HFMOOd6dn.l844Z;
        if (hx1Var.l844Z) {
            return j == -9223372036854775807L || this.nxY6Wnl.rj2oTU < j || !Je7HgT();
        }
        return false;
    }

    public final void O6GpiiET() {
        for (int i = 0; i < 2; i++) {
            my1 my1Var = this.ADIKda[i];
            py1 py1Var = this.BeCsUfuE ? this.IexGxNR : null;
            my1Var.f6rOkeW.ezDzCv6(18, py1Var);
            MediaCodec_z42 z42Var = my1Var.ezDzCv6;
            if (z42Var != null) {
                z42Var.ezDzCv6(18, py1Var);
            }
        }
    }

    public final void QVd7WzeM() {
        ik0 ik0Var = this.O6GpiiET;
        ik0Var.AAWjF6fH = false;
        df dfVar = (df) ik0Var.QVd7WzeM;
        if (dfVar.AAWjF6fH) {
            dfVar.f6rOkeW(dfVar.l844Z());
            dfVar.AAWjF6fH = false;
        }
        for (int i = 0; i < 2; i++) {
            my1 my1Var = this.ADIKda[i];
            MediaCodec_z42 z42Var = my1Var.f6rOkeW;
            if (my1.QVd7WzeM(z42Var)) {
                my1.yzolvGg(z42Var);
            }
            MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
            if (z42Var2 != null && z42Var2.K9OlLG != 0) {
                my1.yzolvGg(z42Var2);
            }
        }
    }

    public final void UgSSdblux(int i) {
        f fVar = this.vnhhF08tq;
        dy1 dy1Var = this.nxY6Wnl;
        int i2 = 1;
        boolean Ads_z = fVar.f6rOkeW | (((dy1) fVar.l844Z) != dy1Var);
        fVar.f6rOkeW = Ads_z;
        fVar.l844Z = dy1Var;
        if (Ads_z) {
            if (!dy1Var.f6rOkeW.HFMOOd6dn()) {
                dy1 dy1Var2 = this.nxY6Wnl;
                boolean z2 = dy1Var2.f6rOkeW.l844Z(dy1Var2.whjgU.f6rOkeW) != -1;
                Locale locale = Locale.US;
                dy1 dy1Var3 = this.nxY6Wnl;
                PoseTrack_ATPsxy9L.rinpGNjq6(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", dy1Var3.whjgU.f6rOkeW, dy1Var3.f6rOkeW.getClass().getName(), Integer.valueOf(this.nxY6Wnl.f6rOkeW.f6rOkeW()), Integer.valueOf(i)), z2);
            }
            f fVar2 = this.vnhhF08tq;
            MLInfer_gw1 gw1Var = (MLInfer_gw1) this.kYyJL6z.AAWjF6fH;
            gw1Var.qLct9R1Ik.HFMOOd6dn(new wt1(gw1Var, i2, fVar2));
            this.vnhhF08tq = new f(this.nxY6Wnl);
        }
    }

    public final void UhKhm3qDn(long j, boolean[] zArr) {
        my1[] my1VarArr;
        MediaCodec_yw1 yw1Var;
        long j2;
        PoseTrack_ATPsxy9L.QsFrG(!DeqBrqJkz());
        hx1 O6GpiiET = this.u7AVZt5.O6GpiiET();
        Graphics_o35Jb o35jb = O6GpiiET.wZgCypW;
        int i = 0;
        while (true) {
            my1VarArr = this.ADIKda;
            if (i >= 2) {
                break;
            }
            if (!o35jb.Nz1TwXGk(i)) {
                my1VarArr[i].f6rOkeW();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < 2) {
            if (!o35jb.Nz1TwXGk(i2) || my1VarArr[i2].VqSO4Lt(O6GpiiET)) {
                yw1Var = this;
                j2 = j;
            } else {
                yw1Var = this;
                j2 = j;
                yw1Var.EdgpIq(O6GpiiET, i2, zArr[i2], j2);
            }
            i2++;
            this = yw1Var;
            j = j2;
        }
    }

    public final void VIhQS3(w52 w52Var, b72 b72Var, Graphics_o35Jb o35jb) {
        hx1 hx1Var = this.u7AVZt5.QVd7WzeM;
        hx1Var.getClass();
        long A05T2PMh = A05T2PMh(hx1Var.ul9uLJUM());
        long j = K9OlLG(this.nxY6Wnl.f6rOkeW, hx1Var.HFMOOd6dn.f6rOkeW) ? this.RJNeFuOXC.pCMOplmOO : -9223372036854775807L;
        g8 g8Var = this.nxY6Wnl.f6rOkeW;
        float f = this.O6GpiiET.pCMOplmOO().f6rOkeW;
        boolean Ads_z = this.nxY6Wnl.ETXmI;
        this.LyrUgTu.HFMOOd6dn(new bx1(this.wG8XtF, g8Var, w52Var, A05T2PMh, f, this.UhKhm3qDn, j), (LyWrbTPVj[]) o35jb.ETXmI);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void VqSO4Lt(long j) {
        boolean Ads_z;
        boolean z2;
        dy1 dy1Var;
        if (!this.YjE2wtb2) {
            if (!this.BeCsUfuE) {
                Ads_z = false;
                dy1 dy1Var2 = this.nxY6Wnl;
                if (!Ads_z) {
                    UI_r6 = dy1Var2.l844Z != 3 ? krCyMP : 1000L;
                    my1[] my1VarArr = this.ADIKda;
                    for (int i = 0; i < 2; i++) {
                        my1 my1Var = my1VarArr[i];
                        long j2 = this.QsFrG;
                        MediaCodec_z42 z42Var = my1Var.f6rOkeW;
                        long UhKhm3qDn = my1.QVd7WzeM(z42Var) ? z42Var.UhKhm3qDn(j2) : Long.MAX_VALUE;
                        MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
                        if (z42Var2 != null && z42Var2.K9OlLG != 0) {
                            UhKhm3qDn = Math.min(UhKhm3qDn, z42Var2.UhKhm3qDn(j2));
                        }
                        UI_r6 = Math.min(UI_r6, to0.rGxYDgGQl(UhKhm3qDn));
                    }
                    if (this.nxY6Wnl.QVd7WzeM()) {
                        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
                        if ((hx1Var != null ? hx1Var.yzolvGg : null) != null) {
                            if (this.QsFrG + (to0.O6GpiiET(UI_r6) * this.nxY6Wnl.wZgCypW.f6rOkeW) >= r1.f6rOkeW()) {
                                UI_r6 = Math.min(UI_r6, krCyMP);
                            }
                        }
                    }
                } else if (dy1Var2.l844Z != 3 || Je7HgT()) {
                    UI_r6 = krCyMP;
                }
                z2 = !Je7HgT() && UI_r6 > krCyMP;
                dy1Var = this.nxY6Wnl;
                if (dy1Var.K9OlLG != z2) {
                    this.nxY6Wnl = new dy1(dy1Var.f6rOkeW, dy1Var.whjgU, dy1Var.ezDzCv6, dy1Var.ul9uLJUM, dy1Var.l844Z, dy1Var.UgSSdblux, dy1Var.HFMOOd6dn, dy1Var.pCMOplmOO, dy1Var.ADIKda, dy1Var.AAWjF6fH, dy1Var.QVd7WzeM, dy1Var.ETXmI, dy1Var.yzolvGg, dy1Var.LyrUgTu, dy1Var.wZgCypW, dy1Var.VqSO4Lt, dy1Var.qLct9R1Ik, dy1Var.rj2oTU, dy1Var.rGxYDgGQl, z2);
                }
                this.wZgCypW.f6rOkeW.sendEmptyMessageAtTime(2, j + UI_r6);
            }
            this.IexGxNR.getClass();
        }
        Ads_z = true;
        dy1 dy1Var22 = this.nxY6Wnl;
        if (!Ads_z) {
        }
        if (Je7HgT()) {
        }
        dy1Var = this.nxY6Wnl;
        if (dy1Var.K9OlLG != z2) {
        }
        this.wZgCypW.f6rOkeW.sendEmptyMessageAtTime(2, j + UI_r6);
    }

    public final void efpUr(boolean Ads_z, boolean z2) {
        this.UhKhm3qDn = Ads_z;
        long j = -9223372036854775807L;
        if (Ads_z && !z2) {
            j = SystemClock.elapsedRealtime();
        }
        this.EdgpIq = j;
    }

    @Override // defpackage.u52
    public final void ezDzCv6(v52 v52Var) {
        this.wZgCypW.ezDzCv6(8, v52Var).f6rOkeW();
    }

    @Override // defpackage.MediaCodec_KO7sLjJW
    public final void f6rOkeW(long j, long j2, i42 i42Var, MediaFormat mediaFormat) {
        if (this.jFnKp) {
            this.wZgCypW.whjgU(37).f6rOkeW();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0628  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0722  */
    /* JADX WARN: Type inference failed for: r14v0, types: [yn] */
    /* JADX WARN: Type inference failed for: r14v23 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r5v0, types: [my1[]] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v20 */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean handleMessage(Message message) {
        boolean Ads_z;
        my1[] my1VarArr;
        rm0 rm0Var;
        int i;
        yn ynVar;
        yn ynVar2;
        int i2;
        int i3;
        rm0 rm0Var2;
        ot1 ot1Var;
        rm0 rm0Var3;
        yn ynVar3;
        boolean z2;
        int i4;
        w52 w52Var;
        int i5;
        hx1 hx1Var;
        hx1 rGxYDgGQl;
        kz kzVar;
        rm0 rm0Var4;
        rm0 rm0Var5;
        yn ynVar4;
        dy1 dy1Var;
        w52 w52Var2;
        long j;
        kYvkGUN kyvkgun = this.K9OlLG;
        ik0 ik0Var = this.O6GpiiET;
        nMQlWfB nmqlwfb = this.ETXmI;
        s02 s02Var = this.wG8XtF;
        cx1 cx1Var = this.LyrUgTu;
        ?? r14 = this.lfEweIeJ;
        Ads_WhJm0pmzs whJm0pmzs = this.nccOKIk2y;
        kx1 kx1Var = this.u7AVZt5;
        ?? r5 = this.ADIKda;
        rm0 rm0Var6 = this.wZgCypW;
        try {
            try {
                try {
                    kzVar = null;
                    try {
                        try {
                            try {
                                try {
                                } catch (ot1 e) {
                                    e = e;
                                }
                            } catch (ot1 e2) {
                                e = e2;
                            }
                        } catch (e42 e3) {
                            e = e3;
                            Ads_z = r14;
                        } catch (RuntimeException e4) {
                            e = e4;
                            Ads_z = r14;
                        } catch (ui1 e5) {
                            e = e5;
                            Ads_z = r14;
                        } catch (y PoseTrack_e6) {
                            e = PoseTrack_e6;
                            Ads_z = r14;
                        } catch (IOException e7) {
                            e = e7;
                            Ads_z = r14;
                        }
                    } catch (e42 e8) {
                        e = e8;
                        Ads_z = true;
                    } catch (RuntimeException e9) {
                        e = e9;
                        ynVar2 = r14;
                        Ads_z = true;
                    } catch (ot1 e10) {
                        e = e10;
                        my1VarArr = r5;
                        rm0Var2 = rm0Var6;
                        i3 = 2;
                        ynVar = r14;
                        Ads_z = true;
                    } catch (ui1 UI_e11) {
                        e = UI_e11;
                        Ads_z = true;
                    } catch (y e12) {
                        e = e12;
                        Ads_z = true;
                    } catch (IOException e13) {
                        e = e13;
                        Ads_z = true;
                    }
                } catch (ot1 e14) {
                    e = e14;
                    my1VarArr = r5;
                    rm0Var = rm0Var6;
                    i = 2;
                    ynVar = r14;
                }
            } catch (RuntimeException e15) {
                e = e15;
            }
        } catch (e42 e16) {
            e = e16;
            Ads_z = true;
        } catch (ui1 e17) {
            e = e17;
            Ads_z = true;
        } catch (y e18) {
            e = e18;
            Ads_z = true;
        } catch (IOException e19) {
            e = e19;
            Ads_z = true;
        }
        switch (message.what) {
            case 1:
                Ads_z = true;
                boolean z3 = message.arg1 != 0;
                int i6 = message.arg2;
                this.vnhhF08tq.whjgU(1);
                pCMOplmOO(this.lfEweIeJ.whjgU(this.nxY6Wnl.l844Z, z3), i6 >> 4, i6 & 15, z3);
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 2:
                Ads_z = true;
                yzolvGg();
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 3:
                Ads_z = true;
                qLct9R1Ik((ww1) message.obj);
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 4:
                Ads_z = true;
                b1 b1Var = (b1) message.obj;
                rm0Var6.UgSSdblux(16);
                this.O6GpiiET.whjgU(b1Var);
                b1 pCMOplmOO = ik0Var.pCMOplmOO();
                vnhhF08tq(pCMOplmOO, pCMOplmOO.f6rOkeW, true, true);
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 5:
                Ads_z = true;
                this.Nz1TwXGk = (qy1) message.obj;
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 6:
                Ads_z = true;
                v1apS(true);
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 7:
                my1VarArr = r5;
                r14 = 1;
                try {
                    p60 p60Var = (p60) message.obj;
                    try {
                        LjzdkTaiR(true, false, true, false);
                        for (int i7 = 0; i7 < 2; i7++) {
                            try {
                                this.AAWjF6fH[i7].fOimT();
                                my1VarArr[i7].whjgU();
                            } catch (Throwable th) {
                                th = th;
                                rm0Var4 = rm0Var6;
                                rm0Var4.f6rOkeW.removeCallbacksAndMessages(null);
                                kyvkgun.QVd7WzeM();
                                p60Var.f6rOkeW();
                                throw th;
                            }
                        }
                        cx1Var.f6rOkeW(s02Var);
                        r14.ezDzCv6();
                        nmqlwfb.l844Z();
                        ul9uLJUM(1);
                        rm0Var6.f6rOkeW.removeCallbacksAndMessages(null);
                        kyvkgun.QVd7WzeM();
                        p60Var.f6rOkeW();
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        rm0Var4 = rm0Var6;
                    }
                } catch (ot1 e20) {
                    e = e20;
                    nmqlwfb = rm0Var6;
                    r5 = 2;
                    ynVar = r14;
                    rm0Var2 = nmqlwfb;
                    i3 = r5;
                    Ads_z = r14;
                    if (e.QVd7WzeM == Ads_z) {
                        my1 my1Var = my1VarArr[e.yzolvGg];
                        rGxYDgGQl = kx1Var.rGxYDgGQl();
                        while (rGxYDgGQl != null) {
                            rGxYDgGQl = rGxYDgGQl.yzolvGg;
                            break;
                        }
                        if (rGxYDgGQl == null) {
                        }
                        if (rGxYDgGQl != null) {
                        }
                        break;
                    }
                    if (e.QVd7WzeM != Ads_z) {
                        break;
                    }
                    ot1Var = this.tGbU5au;
                    if (ot1Var != null) {
                    }
                    if (e.QVd7WzeM == Ads_z) {
                    }
                    rm0Var3 = rm0Var2;
                    ynVar3 = ynVar;
                    if (!e.VqSO4Lt) {
                    }
                    EffectDef_ZbzY8.VIhQS3("Playback error", e);
                    z2 = true;
                    LjzdkTaiR(true, false, true, false);
                    this.vnhhF08tq.whjgU(0);
                    cx1Var.UgSSdblux(s02Var);
                    ynVar3.whjgU(1, this.nxY6Wnl.ETXmI);
                    ul9uLJUM(1);
                    this.nxY6Wnl = this.nxY6Wnl.l844Z(e);
                    UgSSdblux(message.what);
                    return z2;
                }
                break;
            case 8:
                try {
                    v52 v52Var = (v52) message.obj;
                    hx1 hx1Var2 = kx1Var.QVd7WzeM;
                    try {
                        if (hx1Var2 != null && hx1Var2.f6rOkeW == v52Var) {
                            hx1 rj2oTU = kx1Var.rj2oTU();
                            if (rj2oTU == null) {
                                throw null;
                            }
                            if (!rj2oTU.l844Z) {
                                float f = ik0Var.pCMOplmOO().f6rOkeW;
                                rj2oTU.l844Z(this.nxY6Wnl.f6rOkeW);
                            }
                            VIhQS3(rj2oTU.HFMOOd6dn.f6rOkeW, rj2oTU.ADIKda(), rj2oTU.AAWjF6fH());
                            if (rj2oTU == kx1Var.rGxYDgGQl()) {
                                try {
                                    try {
                                        rGxYDgGQl(rj2oTU.HFMOOd6dn.whjgU, true);
                                        try {
                                            PoseTrack_ATPsxy9L.QsFrG(!DeqBrqJkz());
                                            UhKhm3qDn(this.u7AVZt5.O6GpiiET().f6rOkeW(), new boolean[2]);
                                            wDcZsq(rj2oTU);
                                            dy1Var = this.nxY6Wnl;
                                            w52Var2 = dy1Var.whjgU;
                                            j = rj2oTU.HFMOOd6dn.whjgU;
                                        } catch (ot1 e21) {
                                            e = e21;
                                            my1VarArr = r5;
                                            rm0Var5 = rm0Var6;
                                        }
                                        try {
                                            Ads_z = true;
                                            this.nxY6Wnl = w1oFEcp8(w52Var2, j, dy1Var.ezDzCv6, j, false, 5);
                                        } catch (ot1 e22) {
                                            e = e22;
                                            rm0Var5 = rm0Var6;
                                            my1VarArr = r5;
                                            ynVar4 = r14;
                                            r14 = 1;
                                            ynVar = ynVar4;
                                            rm0Var2 = rm0Var5;
                                            i3 = 2;
                                            Ads_z = r14;
                                            if (e.QVd7WzeM == Ads_z && e.K9OlLG == null) {
                                                my1 my1Var2 = my1VarArr[e.yzolvGg];
                                                rGxYDgGQl = kx1Var.rGxYDgGQl();
                                                while (rGxYDgGQl != null && !my1Var2.VqSO4Lt(rGxYDgGQl)) {
                                                    rGxYDgGQl = rGxYDgGQl.yzolvGg;
                                                }
                                                if (rGxYDgGQl == null) {
                                                    rGxYDgGQl = kx1Var.O6GpiiET();
                                                }
                                                if (rGxYDgGQl != null) {
                                                    e = e.whjgU(rGxYDgGQl.HFMOOd6dn.f6rOkeW);
                                                }
                                            }
                                            if (e.QVd7WzeM != Ads_z && (w52Var = e.K9OlLG) != null && (hx1Var = kx1Var.AAWjF6fH[(i5 = e.yzolvGg)]) != null && hx1Var.HFMOOd6dn.f6rOkeW.equals(w52Var) && my1VarArr[i5].qLct9R1Ik(kx1Var.AAWjF6fH[i5])) {
                                                this.OR3ZV9Ue = Ads_z;
                                                lfEweIeJ();
                                                hx1 hx1Var3 = kx1Var.AAWjF6fH[i5];
                                                hx1 rGxYDgGQl2 = kx1Var.rGxYDgGQl();
                                                if (kx1Var.rGxYDgGQl() != hx1Var3) {
                                                    while (rGxYDgGQl2 != null) {
                                                        hx1 hx1Var4 = rGxYDgGQl2.yzolvGg;
                                                        if (hx1Var4 != hx1Var3) {
                                                            rGxYDgGQl2 = hx1Var4;
                                                        }
                                                    }
                                                }
                                                kx1Var.kYyJL6z(rGxYDgGQl2);
                                                if (this.nxY6Wnl.l844Z != 4) {
                                                    udFZ2CUi();
                                                    rm0Var2.l844Z(i3);
                                                }
                                                z2 = Ads_z;
                                                UgSSdblux(message.what);
                                                return z2;
                                            }
                                            ot1Var = this.tGbU5au;
                                            if (ot1Var != null) {
                                                ot1Var.addSuppressed(e);
                                                e = this.tGbU5au;
                                            }
                                            if (e.QVd7WzeM == Ads_z) {
                                                hx1 rGxYDgGQl3 = kx1Var.rGxYDgGQl();
                                                hx1[] hx1VarArr = kx1Var.ADIKda;
                                                hx1 hx1Var5 = hx1VarArr[0];
                                                for (hx1 hx1Var6 = kx1Var.pCMOplmOO; hx1Var6 != null; hx1Var6 = hx1Var6.yzolvGg) {
                                                    int Ads_i8 = 0;
                                                    while (true) {
                                                        if (Ads_i8 >= i3) {
                                                            break;
                                                        }
                                                        if (hx1Var6 != hx1VarArr[Ads_i8]) {
                                                            Ads_i8++;
                                                        } else {
                                                            hx1Var5 = hx1Var6;
                                                        }
                                                    }
                                                }
                                                if (rGxYDgGQl3 != hx1Var5) {
                                                    hx1 rGxYDgGQl4 = kx1Var.rGxYDgGQl();
                                                    while (rGxYDgGQl4 != null && !Objects.equals(rGxYDgGQl4.HFMOOd6dn.f6rOkeW, e.K9OlLG)) {
                                                        rGxYDgGQl4 = rGxYDgGQl4.yzolvGg;
                                                    }
                                                    if (rGxYDgGQl4 == null) {
                                                        rGxYDgGQl4 = kx1Var.O6GpiiET();
                                                    }
                                                    while (kx1Var.rGxYDgGQl() != rGxYDgGQl4) {
                                                        kx1Var.LjzdkTaiR();
                                                    }
                                                    hx1 rGxYDgGQl5 = kx1Var.rGxYDgGQl();
                                                    rGxYDgGQl5.getClass();
                                                    UgSSdblux(message.what);
                                                    jx1 jx1Var = rGxYDgGQl5.HFMOOd6dn;
                                                    w52 w52Var3 = jx1Var.f6rOkeW;
                                                    rm0 rm0Var7 = rm0Var2;
                                                    long j2 = jx1Var.whjgU;
                                                    ynVar3 = ynVar;
                                                    rm0Var3 = rm0Var7;
                                                    this.nxY6Wnl = w1oFEcp8(w52Var3, j2, jx1Var.ul9uLJUM, j2, true, 0);
                                                    if (!e.VqSO4Lt && (this.tGbU5au == null || (i4 = e.ADIKda) == 5004 || i4 == 5003)) {
                                                        EffectDef_ZbzY8.ABtCvv("Recoverable renderer error", e);
                                                        if (this.tGbU5au == null) {
                                                            this.tGbU5au = e;
                                                        }
                                                        rm0Var3.ul9uLJUM(rm0Var3.ezDzCv6(25, e));
                                                        z2 = true;
                                                        UgSSdblux(message.what);
                                                        return z2;
                                                    }
                                                    EffectDef_ZbzY8.VIhQS3("Playback error", e);
                                                    z2 = true;
                                                    LjzdkTaiR(true, false, true, false);
                                                    this.vnhhF08tq.whjgU(0);
                                                    cx1Var.UgSSdblux(s02Var);
                                                    ynVar3.whjgU(1, this.nxY6Wnl.ETXmI);
                                                    ul9uLJUM(1);
                                                    this.nxY6Wnl = this.nxY6Wnl.l844Z(e);
                                                    UgSSdblux(message.what);
                                                    return z2;
                                                }
                                            }
                                            rm0Var3 = rm0Var2;
                                            ynVar3 = ynVar;
                                            if (!e.VqSO4Lt) {
                                            }
                                            EffectDef_ZbzY8.VIhQS3("Playback error", e);
                                            z2 = true;
                                            LjzdkTaiR(true, false, true, false);
                                            this.vnhhF08tq.whjgU(0);
                                            cx1Var.UgSSdblux(s02Var);
                                            ynVar3.whjgU(1, this.nxY6Wnl.ETXmI);
                                            ul9uLJUM(1);
                                            this.nxY6Wnl = this.nxY6Wnl.l844Z(e);
                                            UgSSdblux(message.what);
                                            return z2;
                                        }
                                    } catch (ot1 e23) {
                                        e = e23;
                                        my1VarArr = r5;
                                        rm0Var5 = rm0Var6;
                                    }
                                } catch (e42 e24) {
                                    e = e24;
                                    Ads_z = true;
                                    whjgU(e, e.ADIKda);
                                    z2 = Ads_z;
                                    UgSSdblux(message.what);
                                    return z2;
                                } catch (RuntimeException e25) {
                                    e = e25;
                                    ynVar2 = r14;
                                    Ads_z = true;
                                    i2 = 1004;
                                    if (!(e instanceof IllegalStateException)) {
                                        i2 = 1000;
                                        break;
                                    }
                                    ot1 f6rOkeW = ot1.f6rOkeW(e, i2);
                                    EffectDef_ZbzY8.VIhQS3("Playback error", f6rOkeW);
                                    LjzdkTaiR(Ads_z, false, Ads_z, false);
                                    this.vnhhF08tq.whjgU(0);
                                    cx1Var.UgSSdblux(s02Var);
                                    ynVar2.whjgU(Ads_z ? 1 : 0, this.nxY6Wnl.ETXmI);
                                    ul9uLJUM(Ads_z ? 1 : 0);
                                    this.nxY6Wnl = this.nxY6Wnl.l844Z(f6rOkeW);
                                    z2 = Ads_z;
                                    UgSSdblux(message.what);
                                    return z2;
                                } catch (ui1 e26) {
                                    e = e26;
                                    Ads_z = true;
                                    whjgU(e, e.ADIKda);
                                    z2 = Ads_z;
                                    UgSSdblux(message.what);
                                    return z2;
                                } catch (y e27) {
                                    e = e27;
                                    Ads_z = true;
                                    whjgU(e, e.AAWjF6fH == Ads_z ? Ads_z != e.ADIKda ? 3003 : 3001 : 1000);
                                    z2 = Ads_z;
                                    UgSSdblux(message.what);
                                    return z2;
                                } catch (IOException e28) {
                                    e = e28;
                                    Ads_z = true;
                                    whjgU(e, 2000);
                                    z2 = Ads_z;
                                    UgSSdblux(message.what);
                                    return z2;
                                }
                            } else {
                                Ads_z = true;
                            }
                            udFZ2CUi();
                        } else {
                            Ads_z = true;
                            Ads_z = true;
                            Ads_z = true;
                            hx1 nccOKIk2y = kx1Var.nccOKIk2y(v52Var);
                            if (nccOKIk2y != null) {
                                PoseTrack_ATPsxy9L.QsFrG(!nccOKIk2y.l844Z);
                                float f2 = ik0Var.pCMOplmOO().f6rOkeW;
                                nccOKIk2y.l844Z(this.nxY6Wnl.f6rOkeW);
                                hx1 hx1Var7 = kx1Var.ETXmI;
                                if (hx1Var7 != null && hx1Var7.f6rOkeW == v52Var) {
                                    HyZdy();
                                }
                            }
                        }
                    } catch (ot1 e29) {
                        e = e29;
                    }
                } catch (ot1 e30) {
                    e = e30;
                    my1VarArr = r5;
                    rm0Var5 = rm0Var6;
                    ynVar4 = r14;
                    r14 = 1;
                }
                z2 = Ads_z;
                UgSSdblux(message.what);
                return z2;
            case 9:
                v52 v52Var2 = (v52) message.obj;
                hx1 hx1Var8 = kx1Var.QVd7WzeM;
                if (hx1Var8 != null && hx1Var8.f6rOkeW == v52Var2) {
                    kx1Var.VqSO4Lt(this.QsFrG);
                    udFZ2CUi();
                } else {
                    hx1 hx1Var9 = kx1Var.ETXmI;
                    if (hx1Var9 != null && hx1Var9.f6rOkeW == v52Var2) {
                        HyZdy();
                    }
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 10:
                nmqlwfb.ul9uLJUM((md) message.obj);
                j8bBm6Bc();
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 11:
                try {
                    int UI_i9 = message.arg1;
                    this.A05T2PMh = UI_i9;
                    int LyrUgTu = kx1Var.LyrUgTu(this.nxY6Wnl.f6rOkeW, UI_i9);
                    if ((LyrUgTu & 1) != 0) {
                        ADIKda(true);
                    } else if ((LyrUgTu & 2) != 0) {
                        lfEweIeJ();
                    }
                    ABtCvv(false);
                } catch (RuntimeException e31) {
                    e = e31;
                    ynVar2 = r14;
                    Ads_z = true;
                    i2 = 1004;
                    if (!(e instanceof IllegalStateException) && !(e instanceof IllegalArgumentException)) {
                        i2 = 1000;
                    }
                    ot1 f6rOkeW2 = ot1.f6rOkeW(e, i2);
                    EffectDef_ZbzY8.VIhQS3("Playback error", f6rOkeW2);
                    LjzdkTaiR(Ads_z, false, Ads_z, false);
                    this.vnhhF08tq.whjgU(0);
                    cx1Var.UgSSdblux(s02Var);
                    ynVar2.whjgU(Ads_z ? 1 : 0, this.nxY6Wnl.ETXmI);
                    ul9uLJUM(Ads_z ? 1 : 0);
                    this.nxY6Wnl = this.nxY6Wnl.l844Z(f6rOkeW2);
                    z2 = Ads_z;
                    UgSSdblux(message.what);
                    return z2;
                } catch (ot1 e32) {
                    e = e32;
                    my1VarArr = r5;
                    rm0Var = rm0Var6;
                    ynVar = r14;
                    i = 2;
                    Ads_z = true;
                    rm0Var2 = rm0Var;
                    i3 = i;
                    if (e.QVd7WzeM == Ads_z) {
                    }
                    if (e.QVd7WzeM != Ads_z) {
                    }
                    ot1Var = this.tGbU5au;
                    if (ot1Var != null) {
                    }
                    if (e.QVd7WzeM == Ads_z) {
                    }
                    rm0Var3 = rm0Var2;
                    ynVar3 = ynVar;
                    if (!e.VqSO4Lt) {
                    }
                    EffectDef_ZbzY8.VIhQS3("Playback error", e);
                    z2 = true;
                    LjzdkTaiR(true, false, true, false);
                    this.vnhhF08tq.whjgU(0);
                    cx1Var.UgSSdblux(s02Var);
                    ynVar3.whjgU(1, this.nxY6Wnl.ETXmI);
                    ul9uLJUM(1);
                    this.nxY6Wnl = this.nxY6Wnl.l844Z(e);
                    UgSSdblux(message.what);
                    return z2;
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 12:
                boolean Ads_z4 = message.arg1 != 0;
                this.VIhQS3 = Ads_z4;
                int wZgCypW = kx1Var.wZgCypW(this.nxY6Wnl.f6rOkeW, Ads_z4);
                if ((wZgCypW & 1) != 0) {
                    ADIKda(true);
                } else if ((wZgCypW & 2) != 0) {
                    lfEweIeJ();
                }
                ABtCvv(false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 13:
                boolean z5 = message.arg1 != 0;
                p60 p60Var2 = (p60) message.obj;
                if (this.Je7HgT != z5) {
                    this.Je7HgT = z5;
                    if (!z5) {
                        for (int i10 = 0; i10 < 2; i10++) {
                            r5[i10].f6rOkeW();
                        }
                    }
                }
                if (p60Var2 != null) {
                    p60Var2.f6rOkeW();
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 14:
                gy1 gy1Var = (gy1) message.obj;
                if (gy1Var.l844Z == this.VqSO4Lt) {
                    synchronized (gy1Var) {
                    }
                    try {
                        gy1Var.f6rOkeW.ezDzCv6(gy1Var.ezDzCv6, gy1Var.ul9uLJUM);
                        gy1Var.whjgU(true);
                        int i11 = this.nxY6Wnl.l844Z;
                        if (i11 == 3 || i11 == 2) {
                            rm0Var6.l844Z(2);
                        }
                    } catch (Throwable th3) {
                        gy1Var.whjgU(true);
                        throw th3;
                    }
                } else {
                    rm0Var6.ezDzCv6(15, gy1Var).f6rOkeW();
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 15:
                gy1 gy1Var2 = (gy1) message.obj;
                Looper looper = gy1Var2.l844Z;
                if (looper.getThread().isAlive()) {
                    this.LjzdkTaiR.nATouEU(looper, null).HFMOOd6dn(new Net_rs0(16, gy1Var2));
                } else {
                    EffectDef_ZbzY8.EdgpIq("Trying to send message on a dead thread.");
                    gy1Var2.whjgU(false);
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 16:
                b1 b1Var2 = (b1) message.obj;
                vnhhF08tq(b1Var2, b1Var2.f6rOkeW, true, false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 17:
                nw1 nw1Var = (nw1) message.obj;
                this.vnhhF08tq.whjgU(1);
                if (nw1Var.whjgU != -1) {
                    this.vm8bbaTX = new ww1(new iy1(nw1Var.f6rOkeW, nw1Var.ul9uLJUM), nw1Var.whjgU, nw1Var.f6rOkeW());
                }
                IexGxNR(whJm0pmzs.HFMOOd6dn(nw1Var.f6rOkeW, nw1Var.ul9uLJUM), false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 18:
                nw1 nw1Var2 = (nw1) message.obj;
                int i12 = message.arg1;
                this.vnhhF08tq.whjgU(1);
                if (i12 == -1) {
                    i12 = ((ArrayList) whJm0pmzs.ETXmI).size();
                }
                IexGxNR(whJm0pmzs.pCMOplmOO(i12, nw1Var2.f6rOkeW, nw1Var2.ul9uLJUM), false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 19:
                lwH0w.kYyJL6z(message.obj);
                this.vnhhF08tq.whjgU(1);
                throw null;
            case 20:
                int i13 = message.arg1;
                int i14 = message.arg2;
                w62 w62Var = (w62) message.obj;
                this.vnhhF08tq.whjgU(1);
                IexGxNR(whJm0pmzs.ADIKda(i13, i14, w62Var), false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 21:
                w62 w62Var2 = (w62) message.obj;
                this.vnhhF08tq.whjgU(1);
                IexGxNR(whJm0pmzs.QVd7WzeM(w62Var2), false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 22:
                IexGxNR(whJm0pmzs.UgSSdblux(), true);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 23:
                this.NypfFTf = message.arg1 != 0;
                nxY6Wnl();
                if (this.w1oFEcp8 && DeqBrqJkz()) {
                    ADIKda(true);
                    ABtCvv(false);
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 24:
                this.j8bBm6Bc = message.arg1 != 0;
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 25:
                j8bBm6Bc();
                ADIKda(true);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 26:
                j8bBm6Bc();
                ADIKda(true);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 27:
                int i15 = message.arg1;
                int i16 = message.arg2;
                List list = (List) message.obj;
                this.vnhhF08tq.whjgU(1);
                IexGxNR(whJm0pmzs.ezDzCv6(i15, list, i16), false);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 28:
                hu1 hu1Var = (hu1) message.obj;
                this.WfEYtijf = hu1Var;
                g8 g8Var = this.nxY6Wnl.f6rOkeW;
                kx1Var.K9OlLG(hu1Var);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 29:
                this.vnhhF08tq.whjgU(1);
                LjzdkTaiR(false, false, false, true);
                cx1Var.ADIKda(s02Var);
                ul9uLJUM(true != this.nxY6Wnl.f6rOkeW.HFMOOd6dn() ? 2 : 4);
                dy1 dy1Var2 = this.nxY6Wnl;
                boolean z6 = dy1Var2.ETXmI;
                pCMOplmOO(this.lfEweIeJ.whjgU(dy1Var2.l844Z, z6), dy1Var2.LyrUgTu, dy1Var2.yzolvGg, z6);
                whJm0pmzs.l844Z();
                rm0Var6.l844Z(2);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.NEW /* 30 */:
                Pair pair = (Pair) message.obj;
                Object obj = pair.first;
                p60 p60Var3 = (p60) pair.second;
                for (int i17 = 0; i17 < 2; i17++) {
                    r5[i17].ezDzCv6(obj);
                }
                int i18 = this.nxY6Wnl.l844Z;
                if (i18 == 3 || i18 == 2) {
                    rm0Var6.l844Z(2);
                }
                if (p60Var3 != null) {
                    p60Var3.f6rOkeW();
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.DELPROP /* 31 */:
                kz kzVar2 = (kz) message.obj;
                int i19 = message.arg1;
                nmqlwfb.UgSSdblux(kzVar2);
                if (i19 != 0) {
                    kzVar = kzVar2;
                }
                r14.f6rOkeW(kzVar);
                dy1 dy1Var3 = this.nxY6Wnl;
                boolean z7 = dy1Var3.ETXmI;
                pCMOplmOO(this.lfEweIeJ.whjgU(dy1Var3.l844Z, z7), dy1Var3.LyrUgTu, dy1Var3.yzolvGg, z7);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case 32:
                HFMOOd6dn(((Float) message.obj).floatValue());
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.GETPROP /* 33 */:
                int i20 = message.arg1;
                dy1 dy1Var4 = this.nxY6Wnl;
                pCMOplmOO(i20, dy1Var4.LyrUgTu, dy1Var4.yzolvGg, dy1Var4.ETXmI);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.GETPROPNOWARN /* 34 */:
                HFMOOd6dn(this.JYycKj);
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.SETPROP /* 35 */:
                MediaCodec_KO7sLjJW kO7sLjJW = (MediaCodec_KO7sLjJW) message.obj;
                for (int DataModel_i21 = 0; DataModel_i21 < 2; DataModel_i21++) {
                    r5[DataModel_i21].ul9uLJUM(kO7sLjJW);
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.GETELEM /* 36 */:
                boolean booleanValue = ((Boolean) message.obj).booleanValue();
                if (!booleanValue) {
                    if (this.HyZdy != null && this.jFnKp && !rm0Var6.f6rOkeW()) {
                        this.DeqBrqJkz++;
                    }
                    int i22 = this.DeqBrqJkz;
                    if (i22 > 0) {
                        this.JDp16.HFMOOd6dn(new Net_rs0(this, i22));
                    }
                    this.DeqBrqJkz = 0;
                    this.jFnKp = false;
                    rm0Var6.UgSSdblux(37);
                    ww1 ww1Var = this.HyZdy;
                    if (ww1Var != null) {
                        qLct9R1Ik(ww1Var);
                        this.HyZdy = null;
                        this.jFnKp = false;
                    }
                }
                this.BeCsUfuE = booleanValue;
                O6GpiiET();
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.SETELEM /* 37 */:
                this.jFnKp = false;
                ww1 ww1Var2 = this.HyZdy;
                if (ww1Var2 != null) {
                    qLct9R1Ik(ww1Var2);
                    this.HyZdy = null;
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.CALL /* 38 */:
                this.IexGxNR = (py1) message.obj;
                O6GpiiET();
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.NAME /* 39 */:
                for (int i23 = 0; i23 < 2; i23++) {
                    r5[i23].K9OlLG();
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            case Token.NUMBER /* 40 */:
                int i24 = message.arg1;
                for (int i25 = 0; i25 < 2; i25++) {
                    r5[i25].l844Z(i24);
                }
                z2 = true;
                UgSSdblux(message.what);
                return z2;
            default:
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j8bBm6Bc() {
        int i;
        int i2;
        ik0 ik0Var = this.O6GpiiET;
        float f = ik0Var.pCMOplmOO().f6rOkeW;
        kx1 kx1Var = this.u7AVZt5;
        hx1 hx1Var = kx1Var.pCMOplmOO;
        hx1[] hx1VarArr = kx1Var.ADIKda;
        int i3 = 0;
        hx1 hx1Var2 = hx1VarArr[0];
        hx1 hx1Var3 = hx1Var;
        while (true) {
            if (hx1Var3 == null) {
                break;
            }
            int i4 = 0;
            while (true) {
                if (i4 >= 2) {
                    break;
                }
                if (hx1Var3 == hx1VarArr[i4]) {
                    hx1Var2 = hx1Var3;
                    break;
                }
                i4++;
            }
            hx1Var3 = hx1Var3.yzolvGg;
        }
        Graphics_o35Jb o35jb = null;
        hx1 hx1Var4 = hx1Var;
        boolean Ads_z = true;
        while (hx1Var4 != null && hx1Var4.l844Z) {
            Graphics_o35Jb UgSSdblux = hx1Var4.UgSSdblux(this.nxY6Wnl.f6rOkeW);
            Graphics_o35Jb o35jb2 = hx1Var4 == kx1Var.pCMOplmOO ? UgSSdblux : o35jb;
            Graphics_o35Jb o35jb3 = hx1Var4.wZgCypW;
            if (o35jb3 != null) {
                LyWrbTPVj[] lyWrbTPVjArr = (LyWrbTPVj[]) UgSSdblux.ETXmI;
                if (((LyWrbTPVj[]) o35jb3.ETXmI).length == lyWrbTPVjArr.length) {
                    for (int i5 = 0; i5 < lyWrbTPVjArr.length; i5++) {
                        if (UgSSdblux.IexGxNR(o35jb3, i5)) {
                        }
                    }
                    Ads_z &= hx1Var4 != hx1Var2;
                    hx1Var4 = hx1Var4.yzolvGg;
                    o35jb = o35jb2;
                }
            }
            if (Ads_z) {
                hx1 hx1Var5 = kx1Var.pCMOplmOO;
                int kYyJL6z = kx1Var.kYyJL6z(hx1Var5) & 1;
                my1[] my1VarArr = this.ADIKda;
                boolean[] zArr = new boolean[2];
                o35jb2.getClass();
                long HFMOOd6dn = hx1Var5.HFMOOd6dn(o35jb2, this.nxY6Wnl.rj2oTU, 1 == kYyJL6z, zArr);
                dy1 dy1Var = this.nxY6Wnl;
                boolean z2 = (dy1Var.l844Z == 4 || HFMOOd6dn == dy1Var.rj2oTU) ? false : true;
                dy1 dy1Var2 = this.nxY6Wnl;
                this.nxY6Wnl = w1oFEcp8(dy1Var2.whjgU, HFMOOd6dn, dy1Var2.ezDzCv6, dy1Var2.ul9uLJUM, z2, 5);
                if (z2) {
                    rGxYDgGQl(HFMOOd6dn, true);
                }
                lfEweIeJ();
                boolean[] zArr2 = new boolean[2];
                int i6 = 0;
                for (i = 2; i6 < i; i = 2) {
                    int wZgCypW = my1VarArr[i6].wZgCypW();
                    zArr2[i6] = my1VarArr[i6].UgSSdblux();
                    my1 my1Var = my1VarArr[i6];
                    u62 u62Var = hx1Var5.ezDzCv6[i6];
                    long j = this.QsFrG;
                    boolean z3 = zArr[i6];
                    MediaCodec_z42 z42Var = my1Var.f6rOkeW;
                    if (my1.QVd7WzeM(z42Var)) {
                        if (u62Var != z42Var.VqSO4Lt) {
                            my1Var.pCMOplmOO(z42Var, ik0Var);
                        } else if (z3) {
                            z42Var.DeqBrqJkz(j, false, true);
                        }
                    }
                    MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
                    if (z42Var2 != null && my1.QVd7WzeM(z42Var2)) {
                        if (u62Var != z42Var2.VqSO4Lt) {
                            my1Var.pCMOplmOO(z42Var2, ik0Var);
                        } else if (z3) {
                            z42Var2.DeqBrqJkz(j, false, true);
                        }
                    }
                    if (wZgCypW - my1VarArr[i6].wZgCypW() > 0) {
                        LyrUgTu(i6, false);
                    }
                    this.nRQYckxJL -= wZgCypW - my1VarArr[i6].wZgCypW();
                    i6++;
                }
                UhKhm3qDn(this.QsFrG, zArr2);
                wDcZsq(hx1Var5);
            } else {
                kx1Var.kYyJL6z(hx1Var4);
                if (hx1Var4.l844Z) {
                    long max = Math.max(hx1Var4.HFMOOd6dn.whjgU, this.QsFrG - hx1Var4.K9OlLG);
                    if (this.rDKpR1) {
                        while (true) {
                            my1[] my1VarArr2 = this.ADIKda;
                            if (i3 >= 2) {
                                break;
                            }
                            if (kx1Var.AAWjF6fH[i3] == hx1Var4 && my1VarArr2[i3].qLct9R1Ik(hx1Var4)) {
                                lfEweIeJ();
                                break;
                            }
                            i3++;
                        }
                    }
                    i2 = 2;
                    hx1Var4.HFMOOd6dn(UgSSdblux, max, false, new boolean[2]);
                    ABtCvv(true);
                    if (this.nxY6Wnl.l844Z == 4) {
                        udFZ2CUi();
                        ETXmI();
                        this.wZgCypW.l844Z(i2);
                        return;
                    }
                    return;
                }
            }
            i2 = 2;
            ABtCvv(true);
            if (this.nxY6Wnl.l844Z == 4) {
            }
        }
    }

    public final long jFnKp(hx1 hx1Var, int i) {
        if (hx1Var == null) {
            return 0L;
        }
        if (hx1Var.l844Z) {
            my1[] my1VarArr = this.ADIKda;
            if (my1VarArr[i].VqSO4Lt(hx1Var)) {
                MediaCodec_z42 ETXmI = my1VarArr[i].ETXmI(hx1Var);
                Objects.requireNonNull(ETXmI);
                return ETXmI.O6GpiiET;
            }
        }
        return hx1Var.K9OlLG;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        r5.UgSSdblux.getClass();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair kYyJL6z(g8 g8Var) {
        int i;
        long j = 0;
        if (g8Var.HFMOOd6dn()) {
            return Pair.create(dy1.v1apS, 0L);
        }
        int QVd7WzeM = g8Var.QVd7WzeM(this.VIhQS3);
        o7 o7Var = this.qLct9R1Ik;
        a7 a7Var = this.rj2oTU;
        Pair yzolvGg = g8Var.yzolvGg(o7Var, a7Var, QVd7WzeM, -9223372036854775807L);
        w52 whjgU = this.u7AVZt5.whjgU(this.nxY6Wnl, g8Var, yzolvGg.first, true, false);
        long longValue = ((Long) yzolvGg.second).longValue();
        if (whjgU.whjgU()) {
            g8Var.wZgCypW(whjgU.f6rOkeW, a7Var);
            int i2 = whjgU.ezDzCv6;
            KHmGwwjzt f6rOkeW = a7Var.UgSSdblux.f6rOkeW(whjgU.whjgU);
            int i3 = 0;
            while (true) {
                int[] iArr = f6rOkeW.ul9uLJUM;
                if (i3 >= iArr.length || (i = iArr[i3]) == 0 || i == 1) {
                    break;
                }
                i3++;
            }
        } else {
            j = longValue;
        }
        return Pair.create(whjgU, Long.valueOf(j));
    }

    @Override // defpackage.u52
    public final /* bridge */ /* synthetic */ void l844Z(v62 v62Var) {
        this.wZgCypW.ezDzCv6(9, (v52) v62Var).f6rOkeW();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003f A[Catch: RuntimeException -> 0x003d, TryCatch #1 {RuntimeException -> 0x003d, blocks: (B:39:0x003a, B:21:0x0043, B:19:0x003f, B:31:0x0048), top: B:38:0x003a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void lfEweIeJ() {
        boolean Ads_z;
        MediaCodec_z42 z42Var;
        if (!this.rDKpR1 || !nccOKIk2y()) {
            return;
        }
        int i = 0;
        while (true) {
            int i2 = 2;
            if (i >= 2) {
                this.nATouEU = -9223372036854775807L;
                return;
            }
            my1 my1Var = this.ADIKda[i];
            int wZgCypW = my1Var.wZgCypW();
            ik0 ik0Var = this.O6GpiiET;
            if (my1Var.LyrUgTu()) {
                int i3 = my1Var.ul9uLJUM;
                int i4 = 1;
                if (i3 == 5) {
                    i2 = i3;
                } else if (i3 != 2) {
                    i2 = i3;
                    Ads_z = false;
                    if (i2 != 5 && i2 != 3) {
                        i4 = 0;
                    }
                    if (Ads_z) {
                        z42Var = my1Var.ezDzCv6;
                        if (z42Var == null) {
                            throw null;
                        }
                        my1Var.pCMOplmOO(z42Var, ik0Var);
                        my1Var.ADIKda(Ads_z);
                        my1Var.ul9uLJUM = i4;
                    } else {
                        try {
                            z42Var = my1Var.f6rOkeW;
                            my1Var.pCMOplmOO(z42Var, ik0Var);
                        } catch (RuntimeException e) {
                            EffectDef_ZbzY8.VIhQS3("Disable prewarming failed.", e);
                        }
                        try {
                            my1Var.ADIKda(Ads_z);
                        } catch (RuntimeException e2) {
                            EffectDef_ZbzY8.VIhQS3("Reset prewarming failed.", e2);
                        }
                        my1Var.ul9uLJUM = i4;
                    }
                }
                Ads_z = true;
                if (i2 != 5) {
                    i4 = 0;
                }
                if (Ads_z) {
                }
            }
            this.nRQYckxJL -= wZgCypW - my1Var.wZgCypW();
            i++;
        }
    }

    public final boolean nccOKIk2y() {
        if (!this.rDKpR1) {
            return false;
        }
        for (int i = 0; i < 2; i++) {
            if (this.ADIKda[i].LyrUgTu()) {
                return true;
            }
        }
        return false;
    }

    public final void nxY6Wnl() {
        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
        boolean Ads_z = false;
        if (hx1Var != null && hx1Var.HFMOOd6dn.HFMOOd6dn && this.NypfFTf) {
            Ads_z = true;
        }
        this.w1oFEcp8 = Ads_z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(int i, int i2, int i3, boolean Ads_z) {
        boolean z2;
        dy1 dy1Var;
        hx1 hx1Var;
        if (Ads_z) {
            if (i != -1) {
                z2 = true;
                if (i != -1) {
                    i3 = 2;
                } else if (i3 == 2) {
                    i3 = 1;
                }
                boolean z3 = this.BeCsUfuE;
                if (i != 0) {
                    i2 = 1;
                } else if (i2 == 1) {
                    i2 = z3 ? 4 : 0;
                }
                dy1Var = this.nxY6Wnl;
                if (dy1Var.ETXmI != z2 && dy1Var.LyrUgTu == i2 && dy1Var.yzolvGg == i3) {
                    return;
                }
                this.nxY6Wnl = dy1Var.pCMOplmOO(i3, i2, z2);
                efpUr(false, false);
                kx1 kx1Var = this.u7AVZt5;
                for (hx1Var = kx1Var.pCMOplmOO; hx1Var != null; hx1Var = hx1Var.yzolvGg) {
                    for (LyWrbTPVj lyWrbTPVj : (LyWrbTPVj[]) hx1Var.wZgCypW.ETXmI) {
                    }
                }
                if (Je7HgT()) {
                    QVd7WzeM();
                    ETXmI();
                    this.nxY6Wnl.getClass();
                    kx1Var.VqSO4Lt(this.QsFrG);
                    return;
                }
                int i4 = this.nxY6Wnl.l844Z;
                rm0 rm0Var = this.wZgCypW;
                if (i4 != 3) {
                    if (i4 == 2) {
                        rm0Var.l844Z(2);
                        return;
                    }
                    return;
                }
                ik0 ik0Var = this.O6GpiiET;
                ik0Var.AAWjF6fH = true;
                df dfVar = (df) ik0Var.QVd7WzeM;
                if (!dfVar.AAWjF6fH) {
                    dfVar.ETXmI = SystemClock.elapsedRealtime();
                    dfVar.AAWjF6fH = true;
                }
                AAWjF6fH();
                rm0Var.l844Z(2);
                return;
            }
            i = -1;
        }
        z2 = false;
        if (i != -1) {
        }
        boolean MediaCodec_z32 = this.BeCsUfuE;
        if (i != 0) {
        }
        dy1Var = this.nxY6Wnl;
        if (dy1Var.ETXmI != z2) {
        }
        this.nxY6Wnl = dy1Var.pCMOplmOO(i3, i2, z2);
        efpUr(false, false);
        kx1 kx1Var2 = this.u7AVZt5;
        while (hx1Var != null) {
        }
        if (Je7HgT()) {
        }
    }

    public final void qLct9R1Ik(ww1 ww1Var) {
        long longValue;
        long j;
        long j2;
        w52 whjgU;
        boolean Ads_z;
        long j3;
        int i;
        long j4;
        boolean z2;
        long j5;
        long j6;
        dy1 dy1Var;
        w52 w52Var;
        g8 g8Var;
        long j7;
        long j8;
        long j9;
        boolean z3;
        dy1 dy1Var2;
        int i2;
        if (this.jFnKp) {
            if (this.HyZdy != null) {
                this.DeqBrqJkz++;
                this.vnhhF08tq.whjgU(1);
            }
            this.HyZdy = ww1Var;
            return;
        }
        this.vnhhF08tq.whjgU(1);
        g8 g8Var2 = this.nxY6Wnl.f6rOkeW;
        int i3 = this.A05T2PMh;
        boolean Ads_z4 = this.VIhQS3;
        o7 o7Var = this.qLct9R1Ik;
        a7 a7Var = this.rj2oTU;
        Pair wG8XtF = wG8XtF(g8Var2, ww1Var, i3, Ads_z4, o7Var, a7Var);
        if (wG8XtF == null) {
            Pair kYyJL6z = kYyJL6z(this.nxY6Wnl.f6rOkeW);
            w52 w52Var2 = (w52) kYyJL6z.first;
            longValue = ((Long) kYyJL6z.second).longValue();
            Ads_z = !this.nxY6Wnl.f6rOkeW.HFMOOd6dn();
            whjgU = w52Var2;
            j3 = -9223372036854775807L;
            j = -9223372036854775807L;
        } else {
            Object obj = wG8XtF.first;
            longValue = ((Long) wG8XtF.second).longValue();
            long j10 = ww1Var.ezDzCv6;
            if (j10 == -9223372036854775807L) {
                j2 = -9223372036854775807L;
                j = -9223372036854775807L;
            } else {
                j = -9223372036854775807L;
                j2 = longValue;
            }
            kx1 kx1Var = this.u7AVZt5;
            long j11 = j2;
            dy1 dy1Var3 = this.nxY6Wnl;
            whjgU = kx1Var.whjgU(dy1Var3, dy1Var3.f6rOkeW, obj, true, false);
            if (whjgU.whjgU()) {
                this.nxY6Wnl.f6rOkeW.wZgCypW(whjgU.f6rOkeW, a7Var);
                int i4 = whjgU.whjgU;
                KHmGwwjzt f6rOkeW = a7Var.UgSSdblux.f6rOkeW(i4);
                int i5 = 0;
                while (true) {
                    int[] iArr = f6rOkeW.ul9uLJUM;
                    if (i5 >= iArr.length || (i = iArr[i5]) == 0 || i == 1) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 == whjgU.ezDzCv6) {
                    a7Var.UgSSdblux.getClass();
                }
                a7Var.UgSSdblux.f6rOkeW(i4).getClass();
                j3 = Math.max(j11, 0L);
                longValue = 0;
                Ads_z = true;
            } else {
                Ads_z = j10 == -9223372036854775807L;
                j3 = j11;
            }
        }
        try {
            if (this.nxY6Wnl.f6rOkeW.HFMOOd6dn()) {
                this.vm8bbaTX = ww1Var;
            } else {
                dy1 dy1Var4 = this.nxY6Wnl;
                if (wG8XtF != null) {
                    if (whjgU.equals(dy1Var4.whjgU)) {
                        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
                        if (hx1Var == null || !hx1Var.l844Z || longValue == 0) {
                            j6 = longValue;
                        } else {
                            q52 q52Var = hx1Var.f6rOkeW;
                            long j12 = o7Var.AAWjF6fH;
                            if (this.BeCsUfuE && j12 != j) {
                                this.IexGxNR.getClass();
                            }
                            j6 = q52Var.ADIKda(longValue, this.Nz1TwXGk);
                        }
                        if (to0.rGxYDgGQl(j6) == to0.rGxYDgGQl(this.nxY6Wnl.rj2oTU) && ((i2 = (dy1Var2 = this.nxY6Wnl).l844Z) == 2 || i2 == 3)) {
                            longValue = dy1Var2.rj2oTU;
                        }
                    } else {
                        j6 = longValue;
                    }
                    long rj2oTU = rj2oTU(whjgU, j6, DeqBrqJkz(), this.nxY6Wnl.l844Z == 4);
                    boolean z5 = Ads_z | (longValue != rj2oTU);
                    try {
                        dy1Var = this.nxY6Wnl;
                        w52Var = whjgU;
                        try {
                            g8Var = dy1Var.f6rOkeW;
                            j7 = j3;
                        } catch (Throwable th) {
                            th = th;
                            whjgU = w52Var;
                            j4 = j3;
                            j5 = rj2oTU;
                            z2 = z5;
                            this.nxY6Wnl = w1oFEcp8(whjgU, j5, j4, j5, z2, 2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        BeCsUfuE(g8Var, w52Var, g8Var, dy1Var.whjgU, j7, true);
                        whjgU = w52Var;
                        j8 = j7;
                        j9 = rj2oTU;
                        z3 = z5;
                        this.nxY6Wnl = w1oFEcp8(whjgU, j9, j8, j9, z3, 2);
                    } catch (Throwable th3) {
                        th = th3;
                        whjgU = w52Var;
                        j4 = j7;
                        j5 = rj2oTU;
                        z2 = z5;
                        this.nxY6Wnl = w1oFEcp8(whjgU, j5, j4, j5, z2, 2);
                        throw th;
                    }
                }
                if (dy1Var4.l844Z != 1) {
                    ul9uLJUM(4);
                }
                LjzdkTaiR(false, true, false, true);
            }
            z3 = Ads_z;
            j9 = longValue;
            j8 = j3;
            this.nxY6Wnl = w1oFEcp8(whjgU, j9, j8, j9, z3, 2);
        } catch (Throwable th4) {
            th = th4;
            j4 = j3;
            z2 = Ads_z;
            j5 = longValue;
        }
    }

    public final void rDKpR1() {
        for (int i = 0; i < 2; i++) {
            my1[] my1VarArr = this.ADIKda;
            int wZgCypW = my1VarArr[i].wZgCypW();
            my1 my1Var = my1VarArr[i];
            MediaCodec_z42 z42Var = my1Var.f6rOkeW;
            MediaCodec_z42 z42Var2 = my1Var.ezDzCv6;
            ik0 ik0Var = this.O6GpiiET;
            my1Var.pCMOplmOO(z42Var, ik0Var);
            if (z42Var2 != null) {
                int i2 = my1Var.ul9uLJUM;
                boolean Ads_z = true;
                if (i2 != 5 && i2 != 1 && i2 != 3) {
                    Ads_z = false;
                }
                my1Var.pCMOplmOO(z42Var2, ik0Var);
                my1Var.ADIKda(false);
                if (Ads_z) {
                    MediaCodec_z42 z42Var3 = my1Var.f6rOkeW;
                    z42Var2.getClass();
                    z42Var2.ezDzCv6(17, z42Var3);
                }
            }
            my1Var.ul9uLJUM = 0;
            LyrUgTu(i, false);
            this.nRQYckxJL -= wZgCypW;
        }
        this.nATouEU = -9223372036854775807L;
    }

    public final void rGxYDgGQl(long j, boolean Ads_z) {
        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
        long j2 = j + (hx1Var == null ? 1000000000000L : hx1Var.K9OlLG);
        this.QsFrG = j2;
        ((df) this.O6GpiiET.QVd7WzeM).f6rOkeW(j2);
        for (int i = 0; i < 2; i++) {
            my1 my1Var = this.ADIKda[i];
            long j3 = this.QsFrG;
            MediaCodec_z42 ETXmI = my1Var.ETXmI(hx1Var);
            if (ETXmI != null) {
                ETXmI.DeqBrqJkz(j3, false, Ads_z);
            }
        }
        for (hx1 hx1Var2 = r0.pCMOplmOO; hx1Var2 != null; hx1Var2 = hx1Var2.yzolvGg) {
            for (LyWrbTPVj lyWrbTPVj : (LyWrbTPVj[]) hx1Var2.wZgCypW.ETXmI) {
            }
        }
    }

    public final long rj2oTU(w52 w52Var, long j, boolean Ads_z, boolean z2) {
        QVd7WzeM();
        boolean z3 = true;
        efpUr(false, true);
        if (z2 || this.nxY6Wnl.l844Z == 3) {
            ul9uLJUM(2);
        }
        kx1 kx1Var = this.u7AVZt5;
        hx1 hx1Var = kx1Var.pCMOplmOO;
        hx1 hx1Var2 = hx1Var;
        while (hx1Var2 != null && !w52Var.equals(hx1Var2.HFMOOd6dn.f6rOkeW)) {
            hx1Var2 = hx1Var2.yzolvGg;
        }
        if (Ads_z || hx1Var != hx1Var2 || (hx1Var2 != null && hx1Var2.K9OlLG + j < 0)) {
            rDKpR1();
            if (hx1Var2 != null) {
                while (kx1Var.pCMOplmOO != hx1Var2) {
                    kx1Var.LjzdkTaiR();
                }
                kx1Var.kYyJL6z(hx1Var2);
                hx1Var2.K9OlLG = 1000000000000L;
                PoseTrack_ATPsxy9L.QsFrG(!DeqBrqJkz());
                UhKhm3qDn(this.u7AVZt5.O6GpiiET().f6rOkeW(), new boolean[2]);
                wDcZsq(hx1Var2);
            }
        }
        lfEweIeJ();
        if (this.BeCsUfuE) {
            my1[] my1VarArr = this.ADIKda;
            int i = 0;
            while (true) {
                if (i >= 2) {
                    break;
                }
                my1 my1Var = my1VarArr[i];
                if (my1Var.UgSSdblux() && my1Var.f6rOkeW.AAWjF6fH == 2) {
                    this.jFnKp = true;
                    break;
                }
                i++;
            }
        }
        if (hx1Var2 != null) {
            kx1Var.kYyJL6z(hx1Var2);
            if (!hx1Var2.l844Z) {
                hx1Var2.HFMOOd6dn = hx1Var2.HFMOOd6dn.f6rOkeW(j, -9223372036854775807L);
            } else if (hx1Var2.UgSSdblux) {
                if (this.BeCsUfuE) {
                    this.IexGxNR.getClass();
                    if (!this.nxY6Wnl.f6rOkeW.HFMOOd6dn() && hx1Var2.HFMOOd6dn.f6rOkeW.equals(this.nxY6Wnl.whjgU)) {
                        long j2 = hx1Var2.K9OlLG + j;
                        my1[] my1VarArr2 = this.ADIKda;
                        boolean Ads_z4 = true;
                        for (int i2 = 0; i2 < 2; i2++) {
                            my1 my1Var2 = my1VarArr2[i2];
                            if (my1Var2.UgSSdblux()) {
                                MediaCodec_z42 ETXmI = my1Var2.ETXmI(hx1Var2);
                                Ads_z4 &= ETXmI != null && ETXmI.VqSO4Lt(j2);
                            }
                        }
                        if (Ads_z4) {
                            q52 q52Var = hx1Var2.f6rOkeW;
                            long j3 = this.nxY6Wnl.rj2oTU;
                            qy1 qy1Var = qy1.whjgU;
                            if (q52Var.ADIKda(j3, qy1Var) == q52Var.ADIKda(j, qy1Var)) {
                                z3 = false;
                            }
                        }
                    }
                }
                q52 q52Var2 = hx1Var2.f6rOkeW;
                j = q52Var2.AAWjF6fH(j);
                q52Var2.ETXmI(j - this.rGxYDgGQl);
            }
            rGxYDgGQl(j, z3);
            udFZ2CUi();
        } else {
            kx1Var.efpUr();
            rGxYDgGQl(j, true);
        }
        ABtCvv(false);
        this.wZgCypW.l844Z(2);
        return j;
    }

    public final void u7AVZt5(int i) {
        my1 my1Var = this.ADIKda[i];
        try {
            hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
            if (hx1Var == null) {
                throw null;
            }
            MediaCodec_z42 ETXmI = my1Var.ETXmI(hx1Var);
            ETXmI.getClass();
            u62 u62Var = ETXmI.VqSO4Lt;
            u62Var.getClass();
            u62Var.ETXmI();
        } catch (IOException | RuntimeException e) {
            int i2 = my1Var.f6rOkeW.AAWjF6fH;
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void udFZ2CUi() {
        boolean whjgU;
        boolean Ads_z;
        kx1 kx1Var = this.u7AVZt5;
        long j = -9223372036854775807L;
        if (YjE2wtb2(kx1Var.QVd7WzeM)) {
            hx1 hx1Var = kx1Var.QVd7WzeM;
            long A05T2PMh = A05T2PMh(!hx1Var.l844Z ? 0L : hx1Var.f6rOkeW.UgSSdblux());
            long j2 = K9OlLG(this.nxY6Wnl.f6rOkeW, hx1Var.HFMOOd6dn.f6rOkeW) ? this.RJNeFuOXC.pCMOplmOO : -9223372036854775807L;
            s02 s02Var = this.wG8XtF;
            g8 g8Var = this.nxY6Wnl.f6rOkeW;
            w52 w52Var = hx1Var.HFMOOd6dn.f6rOkeW;
            float f = this.O6GpiiET.pCMOplmOO().f6rOkeW;
            boolean z2 = this.nxY6Wnl.ETXmI;
            bx1 bx1Var = new bx1(s02Var, g8Var, w52Var, A05T2PMh, f, this.UhKhm3qDn, j2);
            cx1 cx1Var = this.LyrUgTu;
            whjgU = cx1Var.whjgU(bx1Var);
            hx1 hx1Var2 = kx1Var.pCMOplmOO;
            if (!whjgU && hx1Var2.l844Z && A05T2PMh < 500000 && this.rGxYDgGQl > 0) {
                hx1Var2.f6rOkeW.ETXmI(this.nxY6Wnl.rj2oTU);
                whjgU = cx1Var.whjgU(bx1Var);
            }
        } else {
            whjgU = false;
        }
        this.ABtCvv = whjgU;
        if (whjgU) {
            hx1 hx1Var3 = kx1Var.QVd7WzeM;
            hx1Var3.getClass();
            dx1 dx1Var = new dx1();
            dx1Var.f6rOkeW = this.QsFrG - hx1Var3.K9OlLG;
            float f2 = this.O6GpiiET.pCMOplmOO().f6rOkeW;
            PoseTrack_ATPsxy9L.IexGxNR(f2 > TimelineKeyframeEngine.ezDzCv6 || f2 == -3.4028235E38f);
            dx1Var.whjgU = f2;
            long j3 = this.EdgpIq;
            if (j3 >= 0) {
                j = j3;
            } else if (j3 != -9223372036854775807L) {
                Ads_z = false;
                j = j3;
                PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
                dx1Var.ezDzCv6 = j;
                fx1 fx1Var = new fx1(dx1Var);
                PoseTrack_ATPsxy9L.QsFrG(hx1Var3.yzolvGg == null);
                hx1Var3.f6rOkeW.QVd7WzeM(fx1Var);
            }
            Ads_z = true;
            PoseTrack_ATPsxy9L.IexGxNR(Ads_z);
            dx1Var.ezDzCv6 = j;
            fx1 fx1Var2 = new fx1(dx1Var);
            PoseTrack_ATPsxy9L.QsFrG(hx1Var3.yzolvGg == null);
            hx1Var3.f6rOkeW.QVd7WzeM(fx1Var2);
        }
        NypfFTf();
    }

    public final void ul9uLJUM(int i) {
        dy1 dy1Var = this.nxY6Wnl;
        if (dy1Var.l844Z != i) {
            if (i != 2) {
                this.M2b6zB = -9223372036854775807L;
            }
            this.nxY6Wnl = dy1Var.ul9uLJUM(i);
        }
    }

    public final void v1apS(boolean Ads_z) {
        LjzdkTaiR(!this.Je7HgT, false, true, false);
        this.vnhhF08tq.whjgU(Ads_z ? 1 : 0);
        this.LyrUgTu.UgSSdblux(this.wG8XtF);
        this.lfEweIeJ.whjgU(1, this.nxY6Wnl.ETXmI);
        ul9uLJUM(1);
    }

    public final void vnhhF08tq(b1 b1Var, float f, boolean Ads_z, boolean z2) {
        int i;
        if (Ads_z) {
            if (z2) {
                this.vnhhF08tq.whjgU(1);
            }
            dy1 dy1Var = this.nxY6Wnl;
            if (dy1Var.K9OlLG) {
                this.nxY6Wnl = dy1Var.ADIKda(SystemClock.elapsedRealtime());
            }
            dy1 dy1Var2 = this.nxY6Wnl;
            this.nxY6Wnl = new dy1(dy1Var2.f6rOkeW, dy1Var2.whjgU, dy1Var2.ezDzCv6, dy1Var2.ul9uLJUM, dy1Var2.l844Z, dy1Var2.UgSSdblux, dy1Var2.HFMOOd6dn, dy1Var2.pCMOplmOO, dy1Var2.ADIKda, dy1Var2.AAWjF6fH, dy1Var2.QVd7WzeM, dy1Var2.ETXmI, dy1Var2.yzolvGg, dy1Var2.LyrUgTu, b1Var, dy1Var2.VqSO4Lt, dy1Var2.qLct9R1Ik, dy1Var2.rj2oTU, dy1Var2.rGxYDgGQl, dy1Var2.K9OlLG);
        }
        float f2 = b1Var.f6rOkeW;
        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
        while (true) {
            i = 0;
            if (hx1Var == null) {
                break;
            }
            LyWrbTPVj[] lyWrbTPVjArr = (LyWrbTPVj[]) hx1Var.wZgCypW.ETXmI;
            int length = lyWrbTPVjArr.length;
            while (i < length) {
                LyWrbTPVj lyWrbTPVj = lyWrbTPVjArr[i];
                i++;
            }
            hx1Var = hx1Var.yzolvGg;
        }
        my1[] my1VarArr = this.ADIKda;
        while (i < 2) {
            my1 my1Var = my1VarArr[i];
            my1Var.f6rOkeW.qLct9R1Ik(f, f2);
            MediaCodec_z42 z42Var = my1Var.ezDzCv6;
            if (z42Var != null) {
                z42Var.qLct9R1Ik(f, f2);
            }
            i++;
        }
    }

    public final dy1 w1oFEcp8(w52 w52Var, long j, long j2, long j3, boolean Ads_z, int i) {
        b72 b72Var;
        Graphics_o35Jb o35jb;
        List list;
        l51 l51Var;
        hx1 hx1Var;
        this.oi1me3gJ = (!this.oi1me3gJ && j == this.nxY6Wnl.rj2oTU && w52Var.equals(this.nxY6Wnl.whjgU)) ? false : true;
        nxY6Wnl();
        dy1 dy1Var = this.nxY6Wnl;
        b72 b72Var2 = dy1Var.pCMOplmOO;
        Graphics_o35Jb o35jb2 = dy1Var.ADIKda;
        List list2 = dy1Var.AAWjF6fH;
        if (this.nccOKIk2y.ADIKda) {
            kx1 kx1Var = this.u7AVZt5;
            hx1 hx1Var2 = kx1Var.pCMOplmOO;
            b72 b72Var3 = hx1Var2 == null ? b72.ul9uLJUM : hx1Var2.LyrUgTu;
            Graphics_o35Jb o35jb3 = hx1Var2 == null ? this.yzolvGg : hx1Var2.wZgCypW;
            LyWrbTPVj[] lyWrbTPVjArr = (LyWrbTPVj[]) o35jb3.ETXmI;
            c41 c41Var = new c41(4);
            boolean z2 = false;
            for (LyWrbTPVj lyWrbTPVj : lyWrbTPVjArr) {
                if (lyWrbTPVj != null) {
                    KQeVqO kQeVqO = lyWrbTPVj.kYyJL6z(0).ETXmI;
                    if (kQeVqO == null) {
                        c41Var.f6rOkeW(new KQeVqO(new b0RV0Gzu[0]));
                    } else {
                        c41Var.f6rOkeW(kQeVqO);
                        z2 = true;
                    }
                }
            }
            if (z2) {
                l51Var = c41Var.UgSSdblux();
            } else {
                d41 d41Var = h41.AAWjF6fH;
                l51Var = l51.yzolvGg;
            }
            if (hx1Var2 != null) {
                jx1 jx1Var = hx1Var2.HFMOOd6dn;
                long j4 = jx1Var.ul9uLJUM;
                if (j4 != j2) {
                    if (j2 != j4) {
                        jx1Var = new jx1(jx1Var.f6rOkeW, jx1Var.whjgU, jx1Var.ezDzCv6, j2, jx1Var.l844Z, jx1Var.UgSSdblux, jx1Var.HFMOOd6dn, jx1Var.pCMOplmOO);
                    }
                    hx1Var2.HFMOOd6dn = jx1Var;
                }
            }
            if (!DeqBrqJkz() && (hx1Var = kx1Var.pCMOplmOO) != null) {
                Graphics_o35Jb o35jb4 = hx1Var.wZgCypW;
                int i2 = 0;
                while (true) {
                    my1[] my1VarArr = this.ADIKda;
                    if (i2 >= 2) {
                        break;
                    }
                    if (o35jb4.Nz1TwXGk(i2)) {
                        if (my1VarArr[i2].f6rOkeW.AAWjF6fH != 1) {
                            break;
                        }
                        ((ly1[]) o35jb4.QVd7WzeM)[i2].getClass();
                    }
                    i2++;
                }
            }
            b72Var = b72Var3;
            o35jb = o35jb3;
            list = l51Var;
        } else {
            if (!w52Var.equals(dy1Var.whjgU)) {
                o35jb2 = this.yzolvGg;
                b72Var2 = b72.ul9uLJUM;
                list2 = l51.yzolvGg;
            }
            b72Var = b72Var2;
            o35jb = o35jb2;
            list = list2;
        }
        if (Ads_z) {
            f fVar = this.vnhhF08tq;
            if (!fVar.ezDzCv6 || fVar.ul9uLJUM == 5) {
                fVar.f6rOkeW = true;
                fVar.ezDzCv6 = true;
                fVar.ul9uLJUM = i;
            } else {
                PoseTrack_ATPsxy9L.IexGxNR(i == 5);
            }
        }
        dy1 dy1Var2 = this.nxY6Wnl;
        return dy1Var2.whjgU(w52Var, j, j2, j3, A05T2PMh(dy1Var2.VqSO4Lt), SystemClock.elapsedRealtime(), b72Var, o35jb, list);
    }

    public final long wZgCypW(g8 g8Var, Object obj, long j) {
        int i = g8Var.wZgCypW(obj, this.rj2oTU).ezDzCv6;
        o7 o7Var = this.qLct9R1Ik;
        g8Var.whjgU(i, o7Var, 0L);
        if (o7Var.ul9uLJUM == -9223372036854775807L || !o7Var.whjgU() || !o7Var.HFMOOd6dn) {
            return -9223372036854775807L;
        }
        long j2 = o7Var.l844Z;
        String str = to0.f6rOkeW;
        return to0.O6GpiiET((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - o7Var.ul9uLJUM) - j;
    }

    public final void whjgU(IOException iOException, int i) {
        ot1 ot1Var = new ot1(0, iOException, i, null, -1, null, 4, null, false);
        hx1 hx1Var = this.u7AVZt5.pCMOplmOO;
        if (hx1Var != null) {
            ot1Var = ot1Var.whjgU(hx1Var.HFMOOd6dn.f6rOkeW);
        }
        EffectDef_ZbzY8.VIhQS3("Playback error", ot1Var);
        v1apS(false);
        this.nxY6Wnl = this.nxY6Wnl.l844Z(ot1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:236:0x0830, code lost:
    
        if (r3 != false) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:461:0x030b, code lost:
    
        if (((long) ((r2.f6rOkeW() - r35.QsFrG) / r35.O6GpiiET.pCMOplmOO().f6rOkeW)) <= 10000000) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0378, code lost:
    
        if (r35.nATouEU == (-9223372036854775807L)) goto L178;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x08bc  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0932 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0610 A[EDGE_INSN: B:399:0x0610->B:400:0x0610 BREAK  A[LOOP:12: B:362:0x05b6->B:368:0x060d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0521 A[EDGE_INSN: B:431:0x0521->B:432:0x0521 BREAK  A[LOOP:2: B:89:0x04b1->B:93:0x051d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void yzolvGg() {
        rm0 rm0Var;
        boolean Ads_z;
        boolean z2;
        boolean z3;
        long j;
        boolean Ads_z4;
        boolean z5;
        int i;
        boolean l844Z;
        my1[] my1VarArr;
        boolean z6;
        boolean z7;
        rm0 rm0Var2;
        boolean z8;
        kx1 kx1Var;
        jx1 HFMOOd6dn;
        hx1 hx1Var;
        kx1 kx1Var2;
        int i2;
        char c;
        hx1[] hx1VarArr;
        int i3;
        int i4;
        int i5;
        long j2;
        int i6;
        int i7;
        hx1 O6GpiiET;
        boolean z9;
        hx1 hx1Var2;
        hx1 hx1Var3;
        int Ads_i8;
        hx1 LjzdkTaiR;
        boolean z10;
        int UI_i9;
        my1[] my1VarArr2;
        int i10;
        int i11;
        hx1 v1apS;
        hx1 hx1Var4;
        boolean z11;
        int i12;
        rm0 rm0Var3 = this.wZgCypW;
        long uptimeMillis = SystemClock.uptimeMillis();
        rm0Var3.UgSSdblux(2);
        dy1 dy1Var = this.nxY6Wnl;
        int i13 = dy1Var.l844Z;
        if (i13 == 1 || i13 == 4) {
            return;
        }
        if (dy1Var.f6rOkeW.HFMOOd6dn() || !this.nccOKIk2y.ADIKda) {
            rm0Var = rm0Var3;
            Ads_z = false;
        } else {
            kx1 kx1Var3 = this.u7AVZt5;
            kx1Var3.VqSO4Lt(this.QsFrG);
            hx1 hx1Var5 = kx1Var3.QVd7WzeM;
            if (hx1Var5 == null || (!hx1Var5.HFMOOd6dn.pCMOplmOO && hx1Var5.whjgU() && kx1Var3.QVd7WzeM.HFMOOd6dn.l844Z != -9223372036854775807L && kx1Var3.yzolvGg < 100)) {
                long j3 = this.QsFrG;
                dy1 dy1Var2 = this.nxY6Wnl;
                hx1 hx1Var6 = kx1Var3.QVd7WzeM;
                if (hx1Var6 == null) {
                    g8 g8Var = dy1Var2.f6rOkeW;
                    w52 w52Var = dy1Var2.whjgU;
                    long j4 = dy1Var2.ezDzCv6;
                    rm0Var2 = rm0Var3;
                    long j5 = dy1Var2.rj2oTU;
                    Object obj = w52Var.f6rOkeW;
                    g8Var.wZgCypW(obj, kx1Var3.f6rOkeW);
                    if (w52Var.whjgU()) {
                        z8 = true;
                        kx1Var2 = kx1Var3;
                        HFMOOd6dn = kx1Var2.pCMOplmOO(g8Var, obj, w52Var.whjgU, w52Var.ezDzCv6, j4, w52Var.ul9uLJUM);
                    } else {
                        kx1Var2 = kx1Var3;
                        z8 = true;
                        HFMOOd6dn = kx1Var2.ADIKda(g8Var, obj, j5, -9223372036854775807L, j4, w52Var.ul9uLJUM);
                    }
                    kx1Var = kx1Var2;
                } else {
                    rm0Var2 = rm0Var3;
                    z8 = true;
                    kx1Var = kx1Var3;
                    HFMOOd6dn = kx1Var.HFMOOd6dn(dy1Var2.f6rOkeW, hx1Var6, j3);
                }
                if (HFMOOd6dn != null) {
                    hx1 hx1Var7 = kx1Var.QVd7WzeM;
                    long j6 = hx1Var7 == null ? 1000000000000L : (hx1Var7.K9OlLG + hx1Var7.HFMOOd6dn.l844Z) - HFMOOd6dn.whjgU;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= kx1Var.K9OlLG.size()) {
                            hx1Var = null;
                            break;
                        }
                        jx1 jx1Var = ((hx1) kx1Var.K9OlLG.get(i14)).HFMOOd6dn;
                        long j7 = jx1Var.l844Z;
                        long j8 = HFMOOd6dn.l844Z;
                        if ((j7 == -9223372036854775807L || j7 == j8) && jx1Var.whjgU == HFMOOd6dn.whjgU && jx1Var.f6rOkeW.equals(HFMOOd6dn.f6rOkeW)) {
                            hx1Var = (hx1) kx1Var.K9OlLG.remove(i14);
                            break;
                        }
                        i14++;
                    }
                    if (hx1Var == null) {
                        MediaCodec_yw1 yw1Var = (MediaCodec_yw1) kx1Var.VqSO4Lt.AAWjF6fH;
                        mbcmDHmU ul9uLJUM = yw1Var.LyrUgTu.ul9uLJUM(yw1Var.wG8XtF);
                        yw1Var.WfEYtijf.getClass();
                        hx1Var = new hx1(yw1Var.AAWjF6fH, j6, yw1Var.ETXmI, ul9uLJUM, yw1Var.nccOKIk2y, HFMOOd6dn, yw1Var.yzolvGg);
                    } else {
                        hx1Var.HFMOOd6dn = HFMOOd6dn;
                        hx1Var.K9OlLG = j6;
                    }
                    hx1 hx1Var8 = kx1Var.QVd7WzeM;
                    if (hx1Var8 == null) {
                        kx1Var.pCMOplmOO = hx1Var;
                        Arrays.fill(kx1Var.ADIKda, hx1Var);
                        Arrays.fill(kx1Var.AAWjF6fH, hx1Var);
                    } else if (hx1Var != hx1Var8.yzolvGg) {
                        hx1Var8.QVd7WzeM();
                        hx1Var8.yzolvGg = hx1Var;
                    }
                    kx1Var.LyrUgTu = null;
                    kx1Var.QVd7WzeM = hx1Var;
                    kx1Var.yzolvGg++;
                    kx1Var.ul9uLJUM();
                    if (!hx1Var.ul9uLJUM) {
                        long j9 = HFMOOd6dn.whjgU;
                        hx1Var.ul9uLJUM = z8;
                        hx1Var.f6rOkeW.HFMOOd6dn(this, j9);
                    } else if (hx1Var.l844Z) {
                        rm0Var = rm0Var2;
                        rm0Var.ezDzCv6(8, hx1Var.f6rOkeW).f6rOkeW();
                        if (kx1Var.pCMOplmOO == hx1Var) {
                            rGxYDgGQl(HFMOOd6dn.whjgU, true);
                        }
                        ABtCvv(false);
                    }
                    rm0Var = rm0Var2;
                    if (kx1Var.pCMOplmOO == hx1Var) {
                    }
                    ABtCvv(false);
                } else {
                    rm0Var = rm0Var2;
                }
            } else {
                rm0Var = rm0Var3;
                kx1Var = kx1Var3;
            }
            if (this.ABtCvv) {
                this.ABtCvv = YjE2wtb2(kx1Var.QVd7WzeM);
                NypfFTf();
            } else {
                udFZ2CUi();
            }
            if (!this.w1oFEcp8 && this.rDKpR1 && !this.OR3ZV9Ue && !nccOKIk2y() && (v1apS = kx1Var.v1apS()) != null && v1apS == kx1Var.O6GpiiET() && (hx1Var4 = v1apS.yzolvGg) != null && (z11 = hx1Var4.l844Z)) {
                PoseTrack_ATPsxy9L.QsFrG(z11);
                if (((long) ((hx1Var4.f6rOkeW() - this.QsFrG) / this.O6GpiiET.pCMOplmOO().f6rOkeW)) <= 10000000) {
                    int i15 = 0;
                    while (true) {
                        hx1[] hx1VarArr2 = kx1Var.AAWjF6fH;
                        if (i15 >= 2) {
                            break;
                        }
                        hx1 hx1Var9 = hx1VarArr2[i15];
                        hx1Var9.getClass();
                        hx1VarArr2[i15] = hx1Var9.yzolvGg;
                        kx1Var.ul9uLJUM();
                        i15++;
                    }
                    hx1 v1apS2 = kx1Var.v1apS();
                    if (v1apS2 != null) {
                        Graphics_o35Jb o35jb = v1apS2.wZgCypW;
                        int i16 = 0;
                        while (true) {
                            my1[] my1VarArr3 = this.ADIKda;
                            if (i16 >= 2) {
                                break;
                            }
                            if (o35jb.Nz1TwXGk(i16)) {
                                my1 my1Var = my1VarArr3[i16];
                                if (my1Var.ezDzCv6 != null && !my1Var.LyrUgTu()) {
                                    my1 my1Var2 = my1VarArr3[i16];
                                    PoseTrack_ATPsxy9L.QsFrG(!my1Var2.LyrUgTu());
                                    if (my1.QVd7WzeM(my1Var2.f6rOkeW)) {
                                        i12 = 4;
                                    } else {
                                        MediaCodec_z42 z42Var = my1Var2.ezDzCv6;
                                        i12 = (z42Var == null || z42Var.K9OlLG == 0) ? my1Var2.ul9uLJUM == 0 ? 2 : 3 : 5;
                                    }
                                    my1Var2.ul9uLJUM = i12;
                                    EdgpIq(v1apS2, i16, false, v1apS2.f6rOkeW());
                                }
                            }
                            i16++;
                        }
                        if (nccOKIk2y()) {
                            this.nATouEU = v1apS2.f6rOkeW.nccOKIk2y();
                            if (!v1apS2.whjgU()) {
                                kx1Var.kYyJL6z(v1apS2);
                                ABtCvv(false);
                                udFZ2CUi();
                            }
                        }
                    }
                }
            }
            hx1 O6GpiiET2 = kx1Var.O6GpiiET();
            if (O6GpiiET2 != null) {
                if (O6GpiiET2.yzolvGg == null || this.w1oFEcp8) {
                    i2 = 3;
                    c = 5;
                    if (O6GpiiET2.HFMOOd6dn.pCMOplmOO || this.w1oFEcp8) {
                        my1[] my1VarArr4 = this.ADIKda;
                        for (int i17 = 0; i17 < 2; i17++) {
                            my1 my1Var3 = my1VarArr4[i17];
                            if (my1Var3.VqSO4Lt(O6GpiiET2)) {
                                MediaCodec_z42 ETXmI = my1Var3.ETXmI(O6GpiiET2);
                                ETXmI.getClass();
                                if (ETXmI.vMWSEP5G()) {
                                    MediaCodec_z42 ETXmI2 = my1Var3.ETXmI(O6GpiiET2);
                                    ETXmI2.getClass();
                                    ETXmI2.v1apS = true;
                                }
                            }
                        }
                    }
                } else {
                    hx1 O6GpiiET3 = kx1Var.O6GpiiET();
                    if (O6GpiiET3.l844Z) {
                        my1[] my1VarArr5 = this.ADIKda;
                        int i18 = 0;
                        while (true) {
                            if (i18 < 2) {
                                my1 my1Var4 = my1VarArr5[i18];
                                if (!my1Var4.HFMOOd6dn(O6GpiiET3, my1Var4.f6rOkeW) || !my1Var4.HFMOOd6dn(O6GpiiET3, my1Var4.ezDzCv6)) {
                                    break;
                                } else {
                                    i18++;
                                }
                            } else if (!nccOKIk2y() || kx1Var.v1apS() != kx1Var.O6GpiiET()) {
                                hx1 hx1Var10 = O6GpiiET2.yzolvGg;
                                if (hx1Var10.l844Z || this.QsFrG >= hx1Var10.f6rOkeW()) {
                                    boolean z12 = O6GpiiET2.yzolvGg.l844Z;
                                    if (z12) {
                                        PoseTrack_ATPsxy9L.QsFrG(z12);
                                    }
                                    Graphics_o35Jb o35jb2 = O6GpiiET2.wZgCypW;
                                    int i19 = 0;
                                    while (true) {
                                        hx1VarArr = kx1Var.ADIKda;
                                        if (i19 >= 2) {
                                            break;
                                        }
                                        hx1[] hx1VarArr3 = kx1Var.AAWjF6fH;
                                        hx1 hx1Var11 = hx1VarArr3[i19];
                                        hx1 hx1Var12 = hx1VarArr[i19];
                                        if (hx1Var11 == hx1Var12) {
                                            hx1Var12.getClass();
                                            hx1VarArr3[i19] = hx1Var12.yzolvGg;
                                        }
                                        hx1 hx1Var13 = hx1VarArr[i19];
                                        hx1Var13.getClass();
                                        hx1VarArr[i19] = hx1Var13.yzolvGg;
                                        kx1Var.ul9uLJUM();
                                        hx1VarArr[i19].getClass();
                                        i19++;
                                    }
                                    hx1 hx1Var14 = hx1VarArr[0];
                                    hx1Var14.getClass();
                                    Graphics_o35Jb o35jb3 = hx1Var14.wZgCypW;
                                    g8 g8Var2 = this.nxY6Wnl.f6rOkeW;
                                    BeCsUfuE(g8Var2, hx1Var14.HFMOOd6dn.f6rOkeW, g8Var2, O6GpiiET2.HFMOOd6dn.f6rOkeW, -9223372036854775807L, false);
                                    if (hx1Var14.l844Z) {
                                        boolean z13 = this.rDKpR1;
                                        if (z13) {
                                            j2 = -9223372036854775807L;
                                        } else {
                                            j2 = -9223372036854775807L;
                                        }
                                        i2 = hx1Var14.f6rOkeW.nccOKIk2y() == j2 ? 3 : 3;
                                        this.nATouEU = j2;
                                        if (z13 && !this.OR3ZV9Ue) {
                                            for (int i20 = 0; i20 < 2; i20++) {
                                                if (o35jb3.Nz1TwXGk(i20)) {
                                                    int DataModel_i21 = my1VarArr5[i20].f6rOkeW.AAWjF6fH;
                                                    LyWrbTPVj[] lyWrbTPVjArr = (LyWrbTPVj[]) o35jb3.ETXmI;
                                                    if (!n.ul9uLJUM(lyWrbTPVjArr[i20].UgSSdblux().wZgCypW, lyWrbTPVjArr[i20].UgSSdblux().QVd7WzeM) && !my1VarArr5[i20].LyrUgTu()) {
                                                    }
                                                }
                                            }
                                            i4 = 2;
                                            i3 = 0;
                                            i2 = 3;
                                            c = 5;
                                            while (i3 < i4) {
                                                my1 my1Var5 = my1VarArr5[i3];
                                                MediaCodec_z42 z42Var2 = my1Var5.f6rOkeW;
                                                int i22 = my1Var5.whjgU;
                                                boolean Nz1TwXGk = o35jb2.Nz1TwXGk(i22);
                                                boolean Nz1TwXGk2 = o35jb3.Nz1TwXGk(i22);
                                                MediaCodec_z42 z42Var3 = my1Var5.ezDzCv6;
                                                if (z42Var3 == null || (i5 = my1Var5.ul9uLJUM) == 4 || i5 == i2 || (i5 == 0 && my1.QVd7WzeM(z42Var2))) {
                                                    z42Var3 = z42Var2;
                                                }
                                                if (Nz1TwXGk && !z42Var3.v1apS) {
                                                    int i23 = z42Var2.AAWjF6fH;
                                                    ly1 ly1Var = ((ly1[]) o35jb2.QVd7WzeM)[i22];
                                                    ly1 ly1Var2 = ((ly1[]) o35jb3.QVd7WzeM)[i22];
                                                    if (!Nz1TwXGk2 || !Objects.equals(ly1Var2, ly1Var) || my1Var5.LyrUgTu()) {
                                                        z42Var3.v1apS = true;
                                                    }
                                                }
                                                i3++;
                                                i4 = 2;
                                            }
                                        }
                                        for (int i24 = 0; i24 < 2; i24++) {
                                            my1 my1Var6 = my1VarArr5[i24];
                                            MediaCodec_z42 z42Var4 = my1Var6.f6rOkeW;
                                            if (my1.QVd7WzeM(z42Var4) && (i7 = my1Var6.ul9uLJUM) != 5 && i7 != 2) {
                                                z42Var4.v1apS = true;
                                            }
                                            MediaCodec_z42 z42Var5 = my1Var6.ezDzCv6;
                                            if (z42Var5 != null && z42Var5.K9OlLG != 0 && (i6 = my1Var6.ul9uLJUM) != 4) {
                                                if (i6 != 3) {
                                                    z42Var5.v1apS = true;
                                                }
                                            }
                                        }
                                        i2 = 3;
                                        if (!hx1Var14.whjgU()) {
                                            kx1Var.kYyJL6z(hx1Var14);
                                            ABtCvv(false);
                                            udFZ2CUi();
                                        }
                                        c = 5;
                                    }
                                    c = 5;
                                    i3 = 0;
                                    i4 = 2;
                                    while (i3 < i4) {
                                    }
                                }
                            }
                        }
                    }
                }
                O6GpiiET = kx1Var.O6GpiiET();
                if (O6GpiiET != null && kx1Var.pCMOplmOO != O6GpiiET) {
                    i11 = 0;
                    while (true) {
                        if (i11 < 2) {
                            break;
                        }
                        if (O6GpiiET.pCMOplmOO[i11]) {
                            i11++;
                        } else {
                            hx1 O6GpiiET4 = kx1Var.O6GpiiET();
                            Graphics_o35Jb o35jb4 = O6GpiiET4.wZgCypW;
                            my1[] my1VarArr6 = this.ADIKda;
                            int i25 = 0;
                            int i26 = 1;
                            for (int i27 = 2; i25 < i27; i27 = 2) {
                                my1 my1Var7 = my1VarArr6[i25];
                                int wZgCypW = my1Var7.wZgCypW();
                                ik0 ik0Var = this.O6GpiiET;
                                int AAWjF6fH = my1Var7.AAWjF6fH(my1Var7.f6rOkeW, O6GpiiET4, o35jb4, ik0Var);
                                int AAWjF6fH2 = my1Var7.AAWjF6fH(my1Var7.ezDzCv6, O6GpiiET4, o35jb4, ik0Var);
                                if (AAWjF6fH == 1) {
                                    AAWjF6fH = AAWjF6fH2;
                                }
                                this.nRQYckxJL -= wZgCypW - my1Var7.wZgCypW();
                                i26 &= AAWjF6fH & 1;
                                i25++;
                            }
                            if (i26 != 0) {
                                for (int i28 = 0; i28 < 2; i28++) {
                                    if (o35jb4.Nz1TwXGk(i28) && !my1VarArr6[i28].VqSO4Lt(O6GpiiET4)) {
                                        EdgpIq(O6GpiiET4, i28, false, O6GpiiET4.f6rOkeW());
                                    }
                                }
                                wDcZsq(kx1Var.O6GpiiET());
                            }
                        }
                    }
                    z9 = false;
                    loop5: while (Je7HgT() && !this.w1oFEcp8 && (hx1Var2 = kx1Var.pCMOplmOO) != null && (hx1Var3 = hx1Var2.yzolvGg) != null && this.QsFrG >= hx1Var3.f6rOkeW()) {
                        for (Ads_i8 = 0; Ads_i8 < 2; Ads_i8++) {
                            if (!hx1Var3.pCMOplmOO[Ads_i8]) {
                                break loop5;
                            }
                        }
                        if (z9) {
                            UgSSdblux(-1);
                        }
                        this.OR3ZV9Ue = false;
                        LjzdkTaiR = kx1Var.LjzdkTaiR();
                        LjzdkTaiR.getClass();
                        if (this.nxY6Wnl.whjgU.f6rOkeW.equals(LjzdkTaiR.HFMOOd6dn.f6rOkeW.f6rOkeW)) {
                            w52 w52Var2 = this.nxY6Wnl.whjgU;
                            if (w52Var2.whjgU == -1) {
                                w52 w52Var3 = LjzdkTaiR.HFMOOd6dn.f6rOkeW;
                                if (w52Var3.whjgU == -1 && w52Var2.l844Z != w52Var3.l844Z) {
                                    z10 = true;
                                    jx1 jx1Var2 = LjzdkTaiR.HFMOOd6dn;
                                    w52 w52Var4 = jx1Var2.f6rOkeW;
                                    long j10 = jx1Var2.whjgU;
                                    this.nxY6Wnl = w1oFEcp8(w52Var4, j10, jx1Var2.ul9uLJUM, j10, !z10, 0);
                                    nxY6Wnl();
                                    ETXmI();
                                    UI_i9 = 0;
                                    while (true) {
                                        my1VarArr2 = this.ADIKda;
                                        if (UI_i9 >= 2) {
                                            break;
                                        }
                                        if (this.rDKpR1 && my1VarArr2[UI_i9].LyrUgTu() && LjzdkTaiR == kx1Var.AAWjF6fH[UI_i9]) {
                                            my1 my1Var8 = my1VarArr2[UI_i9];
                                            int i29 = my1Var8.ul9uLJUM;
                                            if (i29 == 4 || i29 == 5) {
                                                boolean z14 = i29 == 5;
                                                MediaCodec_z42 z42Var6 = my1Var8.f6rOkeW;
                                                MediaCodec_z42 z42Var7 = my1Var8.ezDzCv6;
                                                if (z14) {
                                                    z42Var7.getClass();
                                                    z42Var7.ezDzCv6(17, z42Var6);
                                                } else {
                                                    z42Var7.getClass();
                                                    z42Var6.ezDzCv6(17, z42Var7);
                                                }
                                                my1Var8.ul9uLJUM = my1Var8.ul9uLJUM == 5 ? 0 : 1;
                                            } else if (i29 == 2) {
                                                my1Var8.ul9uLJUM = 0;
                                            } else if (i29 == 3) {
                                                my1Var8.ul9uLJUM = 1;
                                            }
                                        }
                                        UI_i9++;
                                    }
                                    if (this.nxY6Wnl.l844Z == 3) {
                                        AAWjF6fH();
                                    }
                                    Graphics_o35Jb o35jb5 = kx1Var.pCMOplmOO.wZgCypW;
                                    for (i10 = 0; i10 < 2; i10++) {
                                        if (o35jb5.Nz1TwXGk(i10)) {
                                            my1 my1Var9 = my1VarArr2[i10];
                                            MediaCodec_z42 z42Var8 = my1Var9.f6rOkeW;
                                            if (my1.QVd7WzeM(z42Var8)) {
                                                z42Var8.rj2oTU();
                                            } else {
                                                MediaCodec_z42 z42Var9 = my1Var9.ezDzCv6;
                                                if (z42Var9 != null && z42Var9.K9OlLG != 0) {
                                                    z42Var9.rj2oTU();
                                                }
                                            }
                                        }
                                    }
                                    c = 5;
                                    z9 = true;
                                }
                            }
                        }
                        z10 = false;
                        jx1 jx1Var22 = LjzdkTaiR.HFMOOd6dn;
                        w52 w52Var42 = jx1Var22.f6rOkeW;
                        long j102 = jx1Var22.whjgU;
                        this.nxY6Wnl = w1oFEcp8(w52Var42, j102, jx1Var22.ul9uLJUM, j102, !z10, 0);
                        nxY6Wnl();
                        ETXmI();
                        UI_i9 = 0;
                        while (true) {
                            my1VarArr2 = this.ADIKda;
                            if (UI_i9 >= 2) {
                            }
                            UI_i9++;
                        }
                        if (this.nxY6Wnl.l844Z == 3) {
                        }
                        Graphics_o35Jb o35jb52 = kx1Var.pCMOplmOO.wZgCypW;
                        while (i10 < 2) {
                        }
                        c = 5;
                        z9 = true;
                    }
                    Ads_z = false;
                    this.WfEYtijf.getClass();
                }
                z9 = false;
                loop5: while (Je7HgT()) {
                    while (Ads_i8 < 2) {
                    }
                    if (z9) {
                    }
                    this.OR3ZV9Ue = false;
                    LjzdkTaiR = kx1Var.LjzdkTaiR();
                    LjzdkTaiR.getClass();
                    if (this.nxY6Wnl.whjgU.f6rOkeW.equals(LjzdkTaiR.HFMOOd6dn.f6rOkeW.f6rOkeW)) {
                    }
                    z10 = false;
                    jx1 jx1Var222 = LjzdkTaiR.HFMOOd6dn;
                    w52 w52Var422 = jx1Var222.f6rOkeW;
                    long j1022 = jx1Var222.whjgU;
                    this.nxY6Wnl = w1oFEcp8(w52Var422, j1022, jx1Var222.ul9uLJUM, j1022, !z10, 0);
                    nxY6Wnl();
                    ETXmI();
                    UI_i9 = 0;
                    while (true) {
                        my1VarArr2 = this.ADIKda;
                        if (UI_i9 >= 2) {
                        }
                        UI_i9++;
                    }
                    if (this.nxY6Wnl.l844Z == 3) {
                    }
                    Graphics_o35Jb o35jb522 = kx1Var.pCMOplmOO.wZgCypW;
                    while (i10 < 2) {
                    }
                    c = 5;
                    z9 = true;
                }
                Ads_z = false;
                this.WfEYtijf.getClass();
            }
            i2 = 3;
            c = 5;
            O6GpiiET = kx1Var.O6GpiiET();
            if (O6GpiiET != null) {
                i11 = 0;
                while (true) {
                    if (i11 < 2) {
                    }
                    i11++;
                }
                z9 = false;
                loop5: while (Je7HgT()) {
                }
                Ads_z = false;
                this.WfEYtijf.getClass();
            }
            z9 = false;
            loop5: while (Je7HgT()) {
            }
            Ads_z = false;
            this.WfEYtijf.getClass();
        }
        kx1 kx1Var4 = this.u7AVZt5;
        hx1 hx1Var15 = kx1Var4.pCMOplmOO;
        if (hx1Var15 == null) {
            VqSO4Lt(uptimeMillis);
            return;
        }
        Trace.beginSection("doSomeWork");
        ETXmI();
        if (hx1Var15.l844Z) {
            this.CaRhJh1 = to0.O6GpiiET(SystemClock.elapsedRealtime());
            hx1Var15.f6rOkeW.ETXmI(this.nxY6Wnl.rj2oTU - this.rGxYDgGQl);
            int i30 = Ads_z;
            boolean z15 = true;
            z2 = true;
            while (true) {
                my1VarArr = this.ADIKda;
                if (i30 >= 2) {
                    break;
                }
                my1 my1Var10 = my1VarArr[i30];
                if (my1Var10.wZgCypW() == 0) {
                    LyrUgTu(i30, Ads_z);
                } else {
                    long j11 = this.QsFrG;
                    boolean z16 = z15;
                    long j12 = this.CaRhJh1;
                    MediaCodec_z42 z42Var10 = my1Var10.f6rOkeW;
                    if (my1.QVd7WzeM(z42Var10)) {
                        z42Var10.j8bBm6Bc(j11, j12);
                    }
                    MediaCodec_z42 z42Var11 = my1Var10.ezDzCv6;
                    if (z42Var11 != null && z42Var11.K9OlLG != 0) {
                        z42Var11.j8bBm6Bc(j11, j12);
                    }
                    if (z2) {
                        MediaCodec_z42 z42Var12 = my1Var10.f6rOkeW;
                        boolean IexGxNR = my1.QVd7WzeM(z42Var12) ? z42Var12.IexGxNR() : true;
                        MediaCodec_z42 z42Var13 = my1Var10.ezDzCv6;
                        if (z42Var13 != null && z42Var13.K9OlLG != 0) {
                            IexGxNR &= z42Var13.IexGxNR();
                        }
                        if (IexGxNR) {
                            z6 = true;
                            MediaCodec_z42 ETXmI3 = my1Var10.ETXmI(hx1Var15);
                            z7 = ETXmI3 != null || ETXmI3.vMWSEP5G() || ETXmI3.Nz1TwXGk() || ETXmI3.IexGxNR();
                            LyrUgTu(i30, z7);
                            boolean z17 = !z16 && z7;
                            if (!z7) {
                                u7AVZt5(i30);
                            }
                            z15 = z17;
                            z2 = z6;
                        }
                    }
                    z6 = false;
                    MediaCodec_z42 ETXmI32 = my1Var10.ETXmI(hx1Var15);
                    if (ETXmI32 != null) {
                    }
                    LyrUgTu(i30, z7);
                    if (z16) {
                    }
                    if (!z7) {
                    }
                    z15 = z17;
                    z2 = z6;
                }
                i30++;
                Ads_z = false;
            }
            z3 = z15;
            if (this.jFnKp && !rm0Var.f6rOkeW.hasMessages(37)) {
                int i31 = 0;
                while (true) {
                    if (i31 >= 2) {
                        rm0Var.whjgU(37).f6rOkeW();
                        break;
                    }
                    my1 my1Var11 = my1VarArr[i31];
                    if (my1Var11.UgSSdblux()) {
                        MediaCodec_z42 z42Var14 = my1Var11.f6rOkeW;
                        if (z42Var14.AAWjF6fH == 2) {
                            boolean IexGxNR2 = my1.QVd7WzeM(z42Var14) ? z42Var14.IexGxNR() : true;
                            MediaCodec_z42 z42Var15 = my1Var11.ezDzCv6;
                            if (z42Var15 != null && z42Var15.K9OlLG != 0) {
                                IexGxNR2 &= z42Var15.IexGxNR();
                            }
                            if (!IexGxNR2) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                    i31++;
                }
            }
        } else {
            hx1Var15.f6rOkeW.yzolvGg();
            z2 = true;
            z3 = true;
        }
        long j13 = hx1Var15.HFMOOd6dn.l844Z;
        if (z2 && hx1Var15.l844Z) {
            j = -9223372036854775807L;
            if (j13 == -9223372036854775807L || j13 <= this.nxY6Wnl.rj2oTU) {
                if (this.w1oFEcp8) {
                    this.w1oFEcp8 = false;
                    int i32 = this.nxY6Wnl.LyrUgTu;
                    this.vnhhF08tq.whjgU(0);
                    pCMOplmOO(this.lfEweIeJ.whjgU(this.nxY6Wnl.l844Z, false), i32, 5, false);
                }
                if (hx1Var15.HFMOOd6dn.pCMOplmOO) {
                    ul9uLJUM(4);
                    QVd7WzeM();
                    Ads_z4 = true;
                    int i33 = 2;
                    if (this.nxY6Wnl.l844Z == 2) {
                        int i34 = 0;
                        while (true) {
                            my1[] my1VarArr7 = this.ADIKda;
                            if (i34 >= i33) {
                                break;
                            }
                            if (my1VarArr7[i34].VqSO4Lt(hx1Var15)) {
                                u7AVZt5(i34);
                            }
                            i34++;
                            i33 = 2;
                        }
                        dy1 dy1Var3 = this.nxY6Wnl;
                        if (!dy1Var3.HFMOOd6dn && dy1Var3.qLct9R1Ik < 500000 && YjE2wtb2(kx1Var4.QVd7WzeM) && Je7HgT()) {
                            if (this.M2b6zB == j) {
                                this.M2b6zB = SystemClock.elapsedRealtime();
                            } else if (SystemClock.elapsedRealtime() - this.M2b6zB >= 4000) {
                                throw new ul0(0, 4000);
                            }
                            z5 = false;
                            boolean z18 = (Je7HgT() || this.nxY6Wnl.l844Z != 3) ? z5 : Ads_z4;
                            this.nxY6Wnl.getClass();
                            i = this.nxY6Wnl.l844Z;
                            if (i != 4 && (z18 || i == 2 || (i == 3 && this.nRQYckxJL != 0))) {
                                VqSO4Lt(uptimeMillis);
                            }
                            Trace.endSection();
                        }
                    }
                    z5 = false;
                    this.M2b6zB = j;
                    if (Je7HgT()) {
                    }
                    this.nxY6Wnl.getClass();
                    i = this.nxY6Wnl.l844Z;
                    if (i != 4) {
                        VqSO4Lt(uptimeMillis);
                    }
                    Trace.endSection();
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        dy1 dy1Var4 = this.nxY6Wnl;
        if (dy1Var4.l844Z == 2) {
            if (this.nRQYckxJL == 0) {
                l844Z = Nz1TwXGk();
            } else if (z3) {
                if (dy1Var4.HFMOOd6dn) {
                    hx1 hx1Var16 = kx1Var4.pCMOplmOO;
                    long j14 = K9OlLG(dy1Var4.f6rOkeW, hx1Var16.HFMOOd6dn.f6rOkeW) ? this.RJNeFuOXC.pCMOplmOO : j;
                    hx1 hx1Var17 = kx1Var4.QVd7WzeM;
                    boolean z19 = hx1Var17.whjgU() && hx1Var17.HFMOOd6dn.pCMOplmOO;
                    boolean z20 = hx1Var17.HFMOOd6dn.f6rOkeW.whjgU() && !hx1Var17.l844Z;
                    if (!z19 && !z20) {
                        long A05T2PMh = A05T2PMh(hx1Var17.ul9uLJUM());
                        cx1 cx1Var = this.LyrUgTu;
                        s02 s02Var = this.wG8XtF;
                        g8 g8Var3 = this.nxY6Wnl.f6rOkeW;
                        w52 w52Var5 = hx1Var16.HFMOOd6dn.f6rOkeW;
                        float f = this.O6GpiiET.pCMOplmOO().f6rOkeW;
                        boolean z21 = this.nxY6Wnl.ETXmI;
                        l844Z = cx1Var.l844Z(new bx1(s02Var, g8Var3, w52Var5, A05T2PMh, f, this.UhKhm3qDn, j14));
                    }
                }
                ul9uLJUM(3);
                this.tGbU5au = null;
                if (Je7HgT()) {
                    efpUr(false, false);
                    ik0 ik0Var2 = this.O6GpiiET;
                    Ads_z4 = true;
                    ik0Var2.AAWjF6fH = true;
                    df dfVar = (df) ik0Var2.QVd7WzeM;
                    if (!dfVar.AAWjF6fH) {
                        dfVar.ETXmI = SystemClock.elapsedRealtime();
                        dfVar.AAWjF6fH = true;
                    }
                    AAWjF6fH();
                    int i332 = 2;
                    if (this.nxY6Wnl.l844Z == 2) {
                    }
                    z5 = false;
                    this.M2b6zB = j;
                    if (Je7HgT()) {
                    }
                    this.nxY6Wnl.getClass();
                    i = this.nxY6Wnl.l844Z;
                    if (i != 4) {
                    }
                    Trace.endSection();
                }
                Ads_z4 = true;
                int i3322 = 2;
                if (this.nxY6Wnl.l844Z == 2) {
                }
                z5 = false;
                this.M2b6zB = j;
                if (Je7HgT()) {
                }
                this.nxY6Wnl.getClass();
                i = this.nxY6Wnl.l844Z;
                if (i != 4) {
                }
                Trace.endSection();
            }
        }
        Ads_z4 = true;
        if (this.nxY6Wnl.l844Z == 3 && (this.nRQYckxJL != 0 ? !z3 : !Nz1TwXGk())) {
            efpUr(Je7HgT(), false);
            ul9uLJUM(2);
            if (this.UhKhm3qDn) {
                for (hx1 hx1Var18 = kx1Var4.pCMOplmOO; hx1Var18 != null; hx1Var18 = hx1Var18.yzolvGg) {
                    for (LyWrbTPVj lyWrbTPVj : (LyWrbTPVj[]) hx1Var18.wZgCypW.ETXmI) {
                    }
                }
                et1 et1Var = this.RJNeFuOXC;
                long j15 = et1Var.pCMOplmOO;
                if (j15 != j) {
                    long j16 = j15 + et1Var.whjgU;
                    et1Var.pCMOplmOO = j16;
                    long j17 = et1Var.HFMOOd6dn;
                    if (j17 != j && j16 > j17) {
                        et1Var.pCMOplmOO = j17;
                    }
                    et1Var.AAWjF6fH = j;
                }
            }
            QVd7WzeM();
        }
        int i33222 = 2;
        if (this.nxY6Wnl.l844Z == 2) {
        }
        z5 = false;
        this.M2b6zB = j;
        if (Je7HgT()) {
        }
        this.nxY6Wnl.getClass();
        i = this.nxY6Wnl.l844Z;
        if (i != 4) {
        }
        Trace.endSection();
    }
}
