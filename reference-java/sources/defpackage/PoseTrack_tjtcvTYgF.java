package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class PoseTrack_tjtcvTYgF implements CNz0M {
    public final UI_Yo2Pv AAWjF6fH;
    public final jzU7eHT ADIKda;
    public int JDp16;
    public final Kbp5XgXS7 K9OlLG;
    public boolean LjzdkTaiR;
    public final C5oBVE LyrUgTu;
    public final J0ipPBO O6GpiiET;
    public final Kbp5XgXS7 VqSO4Lt;
    public final PoseTrack_d2cKHXQx YjE2wtb2;
    public int efpUr;
    public Analytics_hLre3N kYyJL6z;
    public PoseTrack_tjtcvTYgF nccOKIk2y;
    public final J0ipPBO qLct9R1Ik;
    public final H96bl9DI0 rGxYDgGQl;
    public final H96bl9DI0 rj2oTU;
    public bn u7AVZt5;
    public J0ipPBO v1apS;
    public final PoseTrack_A9wpCYS wDcZsq;
    public final WorkMgr_ODfsaj wG8XtF;
    public final J0ipPBO wZgCypW;
    public final p0kxOuM yzolvGg;
    public final AtomicReference QVd7WzeM = new AtomicReference(null);
    public final Object ETXmI = new Object();

    public PoseTrack_tjtcvTYgF(jzU7eHT jzu7eht, UI_Yo2Pv yo2Pv) {
        this.ADIKda = jzu7eht;
        this.AAWjF6fH = yo2Pv;
        p0kxOuM p0kxoum = new p0kxOuM(new Kbp5XgXS7());
        this.yzolvGg = p0kxoum;
        C5oBVE c5oBVE = new C5oBVE();
        if (jzu7eht.ul9uLJUM()) {
            c5oBVE.rj2oTU = new Gd97N();
        }
        if (jzu7eht.UgSSdblux()) {
            c5oBVE.UgSSdblux();
        }
        this.LyrUgTu = c5oBVE;
        this.wZgCypW = UI_s6jImW7A.pCMOplmOO();
        this.K9OlLG = new Kbp5XgXS7();
        this.VqSO4Lt = new Kbp5XgXS7();
        this.qLct9R1Ik = UI_s6jImW7A.pCMOplmOO();
        H96bl9DI0 h96bl9DI0 = new H96bl9DI0();
        this.rj2oTU = h96bl9DI0;
        H96bl9DI0 h96bl9DI02 = new H96bl9DI0();
        this.rGxYDgGQl = h96bl9DI02;
        this.O6GpiiET = UI_s6jImW7A.pCMOplmOO();
        this.v1apS = UI_s6jImW7A.pCMOplmOO();
        WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(4, jzu7eht);
        this.wG8XtF = oDfsaj;
        this.YjE2wtb2 = new PoseTrack_d2cKHXQx();
        PoseTrack_A9wpCYS a9wpCYS = new PoseTrack_A9wpCYS(yo2Pv, jzu7eht, c5oBVE, p0kxoum, h96bl9DI0, h96bl9DI02, oDfsaj, this);
        jzu7eht.wZgCypW(a9wpCYS);
        this.wDcZsq = a9wpCYS;
        int i = t0q5NALo.f6rOkeW;
    }

    public final void AAWjF6fH(HZG6iE9 hZG6iE9) {
        try {
            synchronized (this.ETXmI) {
                LyrUgTu();
                J0ipPBO j0ipPBO = this.v1apS;
                this.v1apS = UI_s6jImW7A.pCMOplmOO();
                try {
                    PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
                    Analytics_hLre3N hlre3n = this.kYyJL6z;
                    if (!a9wpCYS.l844Z.rGxYDgGQl.DVehOvVpO()) {
                        PoseTrack_ozfQRXd.ezDzCv6("Expected applyChanges() to have been called");
                    }
                    a9wpCYS.vnhhF08tq = hlre3n;
                    try {
                        a9wpCYS.wZgCypW(j0ipPBO, hZG6iE9);
                    } finally {
                        a9wpCYS.vnhhF08tq = null;
                    }
                } catch (Throwable th) {
                    this.v1apS = j0ipPBO;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                    PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
                    try {
                        d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                        d2ckhxqx.whjgU();
                        d2ckhxqx.f6rOkeW();
                    } catch (Throwable th3) {
                        d2ckhxqx.f6rOkeW();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                f6rOkeW();
                throw th4;
            }
        }
    }

    public final boolean ADIKda() {
        boolean Ads_z;
        synchronized (this.ETXmI) {
            Ads_z = true;
            if (this.JDp16 != 1) {
                Ads_z = false;
            }
            if (Ads_z) {
                this.JDp16 = 0;
            }
        }
        return Ads_z;
    }

    public final void ETXmI() {
        PoseTrack_d2cKHXQx d2ckhxqx;
        synchronized (this.ETXmI) {
            try {
                if (this.u7AVZt5 != null) {
                    brlA9J.whjgU("Deactivate Net_is not supported while pausable composition Net_is in progress");
                }
                int i = 1;
                boolean Ads_z = this.LyrUgTu.AAWjF6fH > 0;
                try {
                    try {
                        if (!Ads_z) {
                            if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                            }
                            this.wZgCypW.f6rOkeW();
                            this.qLct9R1Ik.f6rOkeW();
                            this.v1apS.f6rOkeW();
                            this.rj2oTU.rGxYDgGQl.Kw4VCW3();
                            this.rGxYDgGQl.rGxYDgGQl.Kw4VCW3();
                            PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
                            a9wpCYS.JDp16.clear();
                            a9wpCYS.rj2oTU.clear();
                            a9wpCYS.l844Z.rGxYDgGQl.Kw4VCW3();
                            a9wpCYS.v1apS = null;
                            this.JDp16 = 1;
                        }
                        d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                        if (Ads_z) {
                            yCstJF ETXmI = this.LyrUgTu.ETXmI();
                            try {
                                ETXmI.LyrUgTu(ETXmI.rGxYDgGQl, new PoseTrack_IBowIUW(this.YjE2wtb2, i, ETXmI));
                                ETXmI.l844Z(true);
                                this.AAWjF6fH.wZgCypW();
                                d2ckhxqx.ezDzCv6();
                            } catch (Throwable th) {
                                ETXmI.l844Z(false);
                                throw th;
                            }
                        }
                        d2ckhxqx.whjgU();
                        d2ckhxqx.f6rOkeW();
                        this.wZgCypW.f6rOkeW();
                        this.qLct9R1Ik.f6rOkeW();
                        this.v1apS.f6rOkeW();
                        this.rj2oTU.rGxYDgGQl.Kw4VCW3();
                        this.rGxYDgGQl.rGxYDgGQl.Kw4VCW3();
                        PoseTrack_A9wpCYS a9wpCYS2 = this.wDcZsq;
                        a9wpCYS2.JDp16.clear();
                        a9wpCYS2.rj2oTU.clear();
                        a9wpCYS2.l844Z.rGxYDgGQl.Kw4VCW3();
                        a9wpCYS2.v1apS = null;
                        this.JDp16 = 1;
                    } catch (Throwable th2) {
                        d2ckhxqx.f6rOkeW();
                        throw th2;
                    }
                    d2ckhxqx = this.YjE2wtb2;
                } finally {
                    Trace.endSection();
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void HFMOOd6dn() {
        PoseTrack_d2cKHXQx d2ckhxqx;
        synchronized (this.ETXmI) {
            try {
                this.wDcZsq.v1apS = null;
                if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                    d2ckhxqx = this.YjE2wtb2;
                    try {
                        d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                        d2ckhxqx.whjgU();
                        d2ckhxqx.f6rOkeW();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                        d2ckhxqx = this.YjE2wtb2;
                        try {
                            d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                            d2ckhxqx.whjgU();
                            d2ckhxqx.f6rOkeW();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    f6rOkeW();
                    throw th2;
                }
            }
        }
    }

    public final void K9OlLG() {
        u3kuG u3kug = u3kuG.ADIKda;
        AtomicReference atomicReference = this.QVd7WzeM;
        Object andSet = atomicReference.getAndSet(u3kug);
        if (EffectDef_kpF3wsvz.efpUr(andSet, EffectDef_P7QN3tBz.ADIKda) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            ezDzCv6((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            PoseTrack_ozfQRXd.ul9uLJUM("corrupt pendingModifications drain: " + atomicReference);
            Analytics_xd5R7wH.AAWjF6fH();
            return;
        }
        for (Set set : (Set[]) andSet) {
            ezDzCv6(set, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean LjzdkTaiR(Set set) {
        boolean Ads_z = set instanceof VBnGb;
        J0ipPBO j0ipPBO = this.qLct9R1Ik;
        J0ipPBO j0ipPBO2 = this.wZgCypW;
        if (Ads_z) {
            Kbp5XgXS7 kbp5XgXS7 = ((VBnGb) set).ADIKda;
            Object[] objArr = kbp5XgXS7.whjgU;
            long[] jArr = kbp5XgXS7.f6rOkeW;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                Object obj = objArr[(i << 3) + i3];
                                if (j0ipPBO2.ezDzCv6(obj) || j0ipPBO.ezDzCv6(obj)) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        } else {
            for (Object obj2 : set) {
                if (j0ipPBO2.ezDzCv6(obj2) || j0ipPBO.ezDzCv6(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LyrUgTu() {
        Object obj = EffectDef_P7QN3tBz.ADIKda;
        AtomicReference atomicReference = this.QVd7WzeM;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (andSet.equals(obj)) {
                PoseTrack_ozfQRXd.ul9uLJUM("pending composition has not been applied");
                Analytics_xd5R7wH.AAWjF6fH();
                return;
            }
            if (andSet instanceof Set) {
                ezDzCv6((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                PoseTrack_ozfQRXd.ul9uLJUM("corrupt pendingModifications drain: " + atomicReference);
                Analytics_xd5R7wH.AAWjF6fH();
                return;
            }
            for (Set set : (Set[]) andSet) {
                ezDzCv6(set, true);
            }
        }
    }

    public final lTu7nlCX O6GpiiET(d1j8kzvbl d1j8kzvblVar, mZqYa7MrZ mzqya7mrz, Object obj) {
        PoseTrack_tjtcvTYgF tjtcvtygf;
        int i;
        synchronized (this.ETXmI) {
            try {
                PoseTrack_tjtcvTYgF tjtcvtygf2 = this.nccOKIk2y;
                if (tjtcvtygf2 != null) {
                    C5oBVE c5oBVE = this.LyrUgTu;
                    int i2 = this.efpUr;
                    if (c5oBVE.wZgCypW) {
                        PoseTrack_ozfQRXd.ezDzCv6("Writer Net_is active");
                    }
                    if (i2 < 0 || i2 >= c5oBVE.AAWjF6fH) {
                        PoseTrack_ozfQRXd.ezDzCv6("Invalid group index");
                    }
                    if (c5oBVE.yzolvGg(mzqya7mrz)) {
                        int i3 = c5oBVE.ADIKda[(i2 * 5) + 3] + i2;
                        int i4 = mzqya7mrz.f6rOkeW;
                        tjtcvtygf = (i2 <= i4 && i4 < i3) ? tjtcvtygf2 : null;
                    }
                    tjtcvtygf2 = null;
                }
                if (tjtcvtygf == null) {
                    PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
                    if (a9wpCYS.rDKpR1 && a9wpCYS.OR3ZV9Ue(d1j8kzvblVar, obj)) {
                        return lTu7nlCX.ETXmI;
                    }
                    if (obj == null) {
                        this.v1apS.yzolvGg(d1j8kzvblVar, DepthMeshTextureRenderer.vnhhF08tq);
                    } else {
                        boolean Ads_z = obj instanceof RYpepIW;
                        J0ipPBO j0ipPBO = this.v1apS;
                        if (Ads_z) {
                            Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(d1j8kzvblVar);
                            if (HFMOOd6dn != null) {
                                if (HFMOOd6dn instanceof Kbp5XgXS7) {
                                    Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) HFMOOd6dn;
                                    Object[] objArr = kbp5XgXS7.whjgU;
                                    long[] jArr = kbp5XgXS7.f6rOkeW;
                                    int length = jArr.length - 2;
                                    if (length >= 0) {
                                        int i5 = 0;
                                        loop0: while (true) {
                                            long j = jArr[i5];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i6 = 8;
                                                int i7 = 8 - ((~(i5 - length)) >>> 31);
                                                int Ads_i8 = 0;
                                                while (Ads_i8 < i7) {
                                                    if ((j & 255) < 128) {
                                                        i = i6;
                                                        if (objArr[(i5 << 3) + Ads_i8] == DepthMeshTextureRenderer.vnhhF08tq) {
                                                            break loop0;
                                                        }
                                                    } else {
                                                        i = i6;
                                                    }
                                                    j >>= i;
                                                    Ads_i8++;
                                                    i6 = i;
                                                }
                                                if (i7 != i6) {
                                                    break;
                                                }
                                            }
                                            if (i5 == length) {
                                                break;
                                            }
                                            i5++;
                                        }
                                    }
                                } else if (HFMOOd6dn == DepthMeshTextureRenderer.vnhhF08tq) {
                                }
                            }
                            UI_s6jImW7A.UgSSdblux(this.v1apS, d1j8kzvblVar, obj);
                        } else {
                            j0ipPBO.yzolvGg(d1j8kzvblVar, DepthMeshTextureRenderer.vnhhF08tq);
                        }
                    }
                }
                if (tjtcvtygf != null) {
                    return tjtcvtygf.O6GpiiET(d1j8kzvblVar, mzqya7mrz, obj);
                }
                this.ADIKda.QVd7WzeM(this);
                return this.wDcZsq.rDKpR1 ? lTu7nlCX.QVd7WzeM : lTu7nlCX.AAWjF6fH;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final bn QVd7WzeM(boolean Ads_z, HZG6iE9 hZG6iE9) {
        if (this.u7AVZt5 != null) {
            brlA9J.whjgU("A pausable composition Net_is in progress");
        }
        bn bnVar = new bn(this, this.ADIKda, this.wDcZsq, this.yzolvGg, hZG6iE9, Ads_z, this.AAWjF6fH, this.ETXmI);
        this.u7AVZt5 = bnVar;
        return bnVar;
    }

    public final void UgSSdblux() {
        synchronized (this.ETXmI) {
            try {
                if (this.rGxYDgGQl.rGxYDgGQl.KGq6Kc274()) {
                    l844Z(this.rGxYDgGQl);
                }
            } catch (Throwable th) {
                try {
                    if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                        PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
                        try {
                            d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                            d2ckhxqx.whjgU();
                            d2ckhxqx.f6rOkeW();
                        } catch (Throwable th2) {
                            d2ckhxqx.f6rOkeW();
                            throw th2;
                        }
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public final void VqSO4Lt() {
        int i = this.JDp16;
        if (i != 0) {
            brlA9J.whjgU(i != 1 ? i != 2 ? i != 3 ? "" : "The composition Net_is disposed" : "A previous pausable composition for this composition was cancelled. This composition must be disposed." : "The composition should be activated before setting content.");
        }
        if (this.u7AVZt5 == null) {
            return;
        }
        brlA9J.whjgU("A pausable composition Net_is in progress");
    }

    public final void efpUr(Object obj) {
        synchronized (this.ETXmI) {
            try {
                v1apS(obj);
                Object HFMOOd6dn = this.qLct9R1Ik.HFMOOd6dn(obj);
                if (HFMOOd6dn != null) {
                    if (HFMOOd6dn instanceof Kbp5XgXS7) {
                        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) HFMOOd6dn;
                        Object[] objArr = kbp5XgXS7.whjgU;
                        long[] jArr = kbp5XgXS7.f6rOkeW;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8 - ((~(i - length)) >>> 31);
                                    for (int i3 = 0; i3 < i2; i3++) {
                                        if ((255 & j) < 128) {
                                            v1apS((RYpepIW) objArr[(i << 3) + i3]);
                                        }
                                        j >>= 8;
                                    }
                                    if (i2 != 8) {
                                        break;
                                    }
                                }
                                if (i == length) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        v1apS((RYpepIW) HFMOOd6dn);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ezDzCv6(Set set, boolean Ads_z) {
        long j;
        long j2;
        long j3;
        char c;
        int i;
        long[] jArr;
        long[] jArr2;
        long j4;
        boolean ezDzCv6;
        long[] jArr3;
        long j5;
        long[] jArr4;
        long[] jArr5;
        long j6;
        boolean z2;
        long[] jArr6;
        long j7;
        long[] jArr7;
        long[] jArr8;
        char c2;
        long j8;
        int i2;
        int i3;
        long[] jArr9;
        boolean z3 = set instanceof VBnGb;
        J0ipPBO j0ipPBO = this.qLct9R1Ik;
        Object obj = null;
        int i4 = 8;
        if (z3) {
            Kbp5XgXS7 kbp5XgXS7 = ((VBnGb) set).ADIKda;
            Object[] objArr = kbp5XgXS7.whjgU;
            long[] jArr10 = kbp5XgXS7.f6rOkeW;
            int length = jArr10.length - 2;
            if (length >= 0) {
                int i5 = 0;
                j = 128;
                j2 = 255;
                while (true) {
                    long j9 = jArr10[i5];
                    char c3 = 7;
                    j3 = -9187201950435737472L;
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((j9 & 255) < 128) {
                                Object obj2 = objArr[(i5 << 3) + i7];
                                c2 = c3;
                                if (obj2 instanceof d1j8kzvbl) {
                                    ((d1j8kzvbl) obj2).whjgU(obj);
                                } else {
                                    whjgU(obj2, Ads_z);
                                    Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(obj2);
                                    if (HFMOOd6dn != null) {
                                        if (HFMOOd6dn instanceof Kbp5XgXS7) {
                                            Kbp5XgXS7 kbp5XgXS72 = (Kbp5XgXS7) HFMOOd6dn;
                                            Object[] objArr2 = kbp5XgXS72.whjgU;
                                            long[] jArr11 = kbp5XgXS72.f6rOkeW;
                                            int length2 = jArr11.length - 2;
                                            if (length2 >= 0) {
                                                int Ads_i8 = i4;
                                                i2 = length;
                                                int UI_i9 = 0;
                                                while (true) {
                                                    long j10 = jArr11[UI_i9];
                                                    j8 = j9;
                                                    long[] jArr12 = jArr11;
                                                    if ((((~j10) << c2) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i10 = 8 - ((~(UI_i9 - length2)) >>> 31);
                                                        int i11 = 0;
                                                        while (i11 < i10) {
                                                            if ((j10 & 255) < 128) {
                                                                jArr9 = jArr10;
                                                                whjgU((RYpepIW) objArr2[(UI_i9 << 3) + i11], Ads_z);
                                                            } else {
                                                                jArr9 = jArr10;
                                                            }
                                                            j10 >>= Ads_i8;
                                                            i11++;
                                                            jArr10 = jArr9;
                                                        }
                                                        jArr8 = jArr10;
                                                        if (i10 != Ads_i8) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr8 = jArr10;
                                                    }
                                                    if (UI_i9 == length2) {
                                                        break;
                                                    }
                                                    UI_i9++;
                                                    jArr11 = jArr12;
                                                    j9 = j8;
                                                    jArr10 = jArr8;
                                                    Ads_i8 = 8;
                                                }
                                            }
                                        } else {
                                            jArr8 = jArr10;
                                            j8 = j9;
                                            i2 = length;
                                            whjgU((RYpepIW) HFMOOd6dn, Ads_z);
                                        }
                                        i3 = 8;
                                    }
                                }
                                jArr8 = jArr10;
                                j8 = j9;
                                i2 = length;
                                i3 = 8;
                            } else {
                                jArr8 = jArr10;
                                c2 = c3;
                                j8 = j9;
                                i2 = length;
                                i3 = i4;
                            }
                            j9 = j8 >> i3;
                            i7++;
                            length = i2;
                            i4 = i3;
                            c3 = c2;
                            jArr10 = jArr8;
                            obj = null;
                        }
                        jArr7 = jArr10;
                        c = c3;
                        int i12 = length;
                        if (i6 != i4) {
                            break;
                        } else {
                            length = i12;
                        }
                    } else {
                        jArr7 = jArr10;
                        c = 7;
                    }
                    if (i5 == length) {
                        break;
                    }
                    i5++;
                    jArr10 = jArr7;
                    obj = null;
                    i4 = 8;
                }
            } else {
                j = 128;
                j2 = 255;
                j3 = -9187201950435737472L;
                c = 7;
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof d1j8kzvbl) {
                    ((d1j8kzvbl) obj3).whjgU(null);
                } else {
                    whjgU(obj3, Ads_z);
                    Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn(obj3);
                    if (HFMOOd6dn2 != null) {
                        if (HFMOOd6dn2 instanceof Kbp5XgXS7) {
                            Kbp5XgXS7 kbp5XgXS73 = (Kbp5XgXS7) HFMOOd6dn2;
                            Object[] objArr3 = kbp5XgXS73.whjgU;
                            long[] jArr13 = kbp5XgXS73.f6rOkeW;
                            int length3 = jArr13.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j11 = jArr13[i];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8 - ((~(i - length3)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j11 & 255) < 128) {
                                                whjgU((RYpepIW) objArr3[(i << 3) + i14], Ads_z);
                                            }
                                            j11 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                    }
                                    i = i != length3 ? i + 1 : 0;
                                }
                            }
                        } else {
                            whjgU((RYpepIW) HFMOOd6dn2, Ads_z);
                        }
                    }
                }
            }
        }
        J0ipPBO j0ipPBO2 = this.wZgCypW;
        Kbp5XgXS7 kbp5XgXS74 = this.K9OlLG;
        if (Ads_z) {
            Kbp5XgXS7 kbp5XgXS75 = this.VqSO4Lt;
            if (kbp5XgXS75.pCMOplmOO()) {
                long[] jArr14 = j0ipPBO2.f6rOkeW;
                int length4 = jArr14.length - 2;
                if (length4 >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j12 = jArr14[i15];
                        if ((((~j12) << c) & j12 & j3) != j3) {
                            int i16 = 8 - ((~(i15 - length4)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j12 & j2) < j) {
                                    int i18 = (i15 << 3) + i17;
                                    Object obj4 = j0ipPBO2.whjgU[i18];
                                    Object obj5 = j0ipPBO2.ezDzCv6[i18];
                                    if (obj5 instanceof Kbp5XgXS7) {
                                        Kbp5XgXS7 kbp5XgXS76 = (Kbp5XgXS7) obj5;
                                        Object[] objArr4 = kbp5XgXS76.whjgU;
                                        long[] jArr15 = kbp5XgXS76.f6rOkeW;
                                        int length5 = jArr15.length - 2;
                                        if (length5 >= 0) {
                                            j6 = j12;
                                            int i19 = 0;
                                            while (true) {
                                                long j13 = jArr15[i19];
                                                Object[] objArr5 = objArr4;
                                                long[] jArr16 = jArr15;
                                                if ((((~j13) << c) & j13 & j3) != j3) {
                                                    int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                    int DataModel_i21 = 0;
                                                    while (DataModel_i21 < i20) {
                                                        if ((j13 & j2) < j) {
                                                            jArr6 = jArr14;
                                                            int i22 = (i19 << 3) + DataModel_i21;
                                                            j7 = j13;
                                                            d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) objArr5[i22];
                                                            if (kbp5XgXS75.ezDzCv6(d1j8kzvblVar) || kbp5XgXS74.ezDzCv6(d1j8kzvblVar)) {
                                                                kbp5XgXS76.yzolvGg(i22);
                                                            }
                                                        } else {
                                                            jArr6 = jArr14;
                                                            j7 = j13;
                                                        }
                                                        j13 = j7 >> 8;
                                                        DataModel_i21++;
                                                        jArr14 = jArr6;
                                                    }
                                                    jArr5 = jArr14;
                                                    if (i20 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr14;
                                                }
                                                if (i19 == length5) {
                                                    break;
                                                }
                                                i19++;
                                                objArr4 = objArr5;
                                                jArr15 = jArr16;
                                                jArr14 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr14;
                                            j6 = j12;
                                        }
                                        z2 = kbp5XgXS76.HFMOOd6dn();
                                    } else {
                                        jArr5 = jArr14;
                                        j6 = j12;
                                        obj5.getClass();
                                        d1j8kzvbl d1j8kzvblVar2 = (d1j8kzvbl) obj5;
                                        z2 = kbp5XgXS75.ezDzCv6(d1j8kzvblVar2) || kbp5XgXS74.ezDzCv6(d1j8kzvblVar2);
                                    }
                                    if (z2) {
                                        j0ipPBO2.ETXmI(i18);
                                    }
                                } else {
                                    jArr5 = jArr14;
                                    j6 = j12;
                                }
                                j12 = j6 >> 8;
                                i17++;
                                jArr14 = jArr5;
                            }
                            jArr4 = jArr14;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            jArr4 = jArr14;
                        }
                        if (i15 == length4) {
                            break;
                        }
                        i15++;
                        jArr14 = jArr4;
                    }
                }
                kbp5XgXS75.whjgU();
                pCMOplmOO();
                return;
            }
        }
        if (kbp5XgXS74.pCMOplmOO()) {
            long[] jArr17 = j0ipPBO2.f6rOkeW;
            int length6 = jArr17.length - 2;
            if (length6 >= 0) {
                int i23 = 0;
                while (true) {
                    long j14 = jArr17[i23];
                    if ((((~j14) << c) & j14 & j3) != j3) {
                        int i24 = 8 - ((~(i23 - length6)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & j2) < j) {
                                int i26 = (i23 << 3) + i25;
                                Object obj6 = j0ipPBO2.whjgU[i26];
                                Object obj7 = j0ipPBO2.ezDzCv6[i26];
                                if (obj7 instanceof Kbp5XgXS7) {
                                    Kbp5XgXS7 kbp5XgXS77 = (Kbp5XgXS7) obj7;
                                    Object[] objArr6 = kbp5XgXS77.whjgU;
                                    long[] jArr18 = kbp5XgXS77.f6rOkeW;
                                    int length7 = jArr18.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j14;
                                        int i27 = 0;
                                        while (true) {
                                            long j15 = jArr18[i27];
                                            Object[] objArr7 = objArr6;
                                            long[] jArr19 = jArr18;
                                            if ((((~j15) << c) & j15 & j3) != j3) {
                                                int i28 = 8 - ((~(i27 - length7)) >>> 31);
                                                int i29 = 0;
                                                while (i29 < i28) {
                                                    if ((j15 & j2) < j) {
                                                        jArr3 = jArr17;
                                                        int i30 = (i27 << 3) + i29;
                                                        j5 = j15;
                                                        if (kbp5XgXS74.ezDzCv6((d1j8kzvbl) objArr7[i30])) {
                                                            kbp5XgXS77.yzolvGg(i30);
                                                        }
                                                    } else {
                                                        jArr3 = jArr17;
                                                        j5 = j15;
                                                    }
                                                    j15 = j5 >> 8;
                                                    i29++;
                                                    jArr17 = jArr3;
                                                }
                                                jArr2 = jArr17;
                                                if (i28 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr17;
                                            }
                                            if (i27 == length7) {
                                                break;
                                            }
                                            i27++;
                                            objArr6 = objArr7;
                                            jArr18 = jArr19;
                                            jArr17 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr17;
                                        j4 = j14;
                                    }
                                    ezDzCv6 = kbp5XgXS77.HFMOOd6dn();
                                } else {
                                    jArr2 = jArr17;
                                    j4 = j14;
                                    obj7.getClass();
                                    ezDzCv6 = kbp5XgXS74.ezDzCv6((d1j8kzvbl) obj7);
                                }
                                if (ezDzCv6) {
                                    j0ipPBO2.ETXmI(i26);
                                }
                            } else {
                                jArr2 = jArr17;
                                j4 = j14;
                            }
                            j14 = j4 >> 8;
                            i25++;
                            jArr17 = jArr2;
                        }
                        jArr = jArr17;
                        if (i24 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr17;
                    }
                    if (i23 == length6) {
                        break;
                    }
                    i23++;
                    jArr17 = jArr;
                }
            }
            pCMOplmOO();
            kbp5XgXS74.whjgU();
        }
    }

    public final void f6rOkeW() {
        this.QVd7WzeM.set(null);
        this.rj2oTU.rGxYDgGQl.Kw4VCW3();
        this.rGxYDgGQl.rGxYDgGQl.Kw4VCW3();
        p0kxOuM p0kxoum = this.yzolvGg;
        if (p0kxoum.ADIKda.HFMOOd6dn()) {
            return;
        }
        PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
        try {
            d2ckhxqx.HFMOOd6dn(p0kxoum, this.wDcZsq.wDcZsq());
            d2ckhxqx.whjgU();
        } finally {
            d2ckhxqx.f6rOkeW();
        }
    }

    public final boolean kYyJL6z() {
        synchronized (this.ETXmI) {
            bn bnVar = this.u7AVZt5;
            boolean Ads_z = false;
            if (bnVar != null && ((AtomicReference) bnVar.K9OlLG).get() != PoseTrack_oDNS4kQnt.yzolvGg) {
                bnVar.l844Z();
                return false;
            }
            LyrUgTu();
            try {
                J0ipPBO j0ipPBO = this.v1apS;
                this.v1apS = UI_s6jImW7A.pCMOplmOO();
                try {
                    PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
                    Analytics_hLre3N hlre3n = this.kYyJL6z;
                    GtD5mWqR gtD5mWqR = a9wpCYS.l844Z.rGxYDgGQl;
                    if (!gtD5mWqR.DVehOvVpO()) {
                        PoseTrack_ozfQRXd.ezDzCv6("Expected applyChanges() to have been called");
                    }
                    if (j0ipPBO.l844Z > 0 || !a9wpCYS.rj2oTU.isEmpty()) {
                        a9wpCYS.vnhhF08tq = hlre3n;
                        try {
                            a9wpCYS.wZgCypW(j0ipPBO, null);
                            a9wpCYS.vnhhF08tq = null;
                            Ads_z = gtD5mWqR.KGq6Kc274();
                        } catch (Throwable th) {
                            a9wpCYS.vnhhF08tq = null;
                            throw th;
                        }
                    }
                    if (!Ads_z) {
                        wZgCypW();
                    }
                    return Ads_z;
                } catch (Throwable th2) {
                    this.v1apS = j0ipPBO;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                        PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
                        try {
                            d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                            d2ckhxqx.whjgU();
                            d2ckhxqx.f6rOkeW();
                        } catch (Throwable th4) {
                            d2ckhxqx.f6rOkeW();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    f6rOkeW();
                    throw th5;
                }
            }
        }
    }

    public final void l844Z(H96bl9DI0 h96bl9DI0) {
        DyJKHc dyJKHc;
        PoseTrack_d2cKHXQx d2ckhxqx;
        PoseTrack_d2cKHXQx d2ckhxqx2;
        long[] jArr;
        int i;
        long[] jArr2;
        PoseTrack_d2cKHXQx d2ckhxqx3;
        long j;
        char c;
        long j2;
        int i2;
        boolean Ads_z;
        long j3;
        H96bl9DI0 h96bl9DI02 = this.rGxYDgGQl;
        PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
        WIsvMq74b wDcZsq = a9wpCYS.wDcZsq();
        PoseTrack_d2cKHXQx d2ckhxqx4 = this.YjE2wtb2;
        d2ckhxqx4.HFMOOd6dn(this.yzolvGg, wDcZsq);
        try {
            if (h96bl9DI0.rGxYDgGQl.DVehOvVpO()) {
                try {
                    if (h96bl9DI02.rGxYDgGQl.DVehOvVpO() && this.u7AVZt5 == null) {
                        d2ckhxqx4.whjgU();
                    }
                    return;
                } finally {
                }
            }
            try {
                Trace.beginSection("Compose:applyChanges");
                try {
                    bn bnVar = this.u7AVZt5;
                    if (bnVar == null || (dyJKHc = (AfPiZ) bnVar.rj2oTU) == null) {
                        dyJKHc = this.AAWjF6fH;
                    }
                    if (bnVar == null || (d2ckhxqx = (PoseTrack_d2cKHXQx) bnVar.qLct9R1Ik) == null) {
                        d2ckhxqx = d2ckhxqx4;
                    }
                    yCstJF ETXmI = this.LyrUgTu.ETXmI();
                    int i3 = 0;
                    try {
                        h96bl9DI0.Kw4VCW3(dyJKHc, ETXmI, d2ckhxqx, a9wpCYS.wDcZsq());
                        ETXmI.l844Z(true);
                        dyJKHc.wZgCypW();
                        Trace.endSection();
                        d2ckhxqx4.ezDzCv6();
                        d2ckhxqx4.ul9uLJUM();
                        if (this.LjzdkTaiR) {
                            Trace.beginSection("Compose:unobserve");
                            try {
                                this.LjzdkTaiR = false;
                                J0ipPBO j0ipPBO = this.wZgCypW;
                                long[] jArr3 = j0ipPBO.f6rOkeW;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i4 = 0;
                                    while (true) {
                                        long j4 = jArr3[i4];
                                        char c2 = 7;
                                        long j5 = -9187201950435737472L;
                                        if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i5 = 8;
                                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                                            int i7 = i3;
                                            while (i7 < i6) {
                                                if ((j4 & 255) < 128) {
                                                    c = c2;
                                                    int Ads_i8 = (i4 << 3) + i7;
                                                    j2 = j5;
                                                    Object obj = j0ipPBO.whjgU[Ads_i8];
                                                    Object obj2 = j0ipPBO.ezDzCv6[Ads_i8];
                                                    if (obj2 instanceof Kbp5XgXS7) {
                                                        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) obj2;
                                                        Object[] objArr = kbp5XgXS7.whjgU;
                                                        long[] jArr4 = kbp5XgXS7.f6rOkeW;
                                                        int UI_i9 = i5;
                                                        int length2 = jArr4.length - 2;
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        d2ckhxqx3 = d2ckhxqx4;
                                                        if (length2 >= 0) {
                                                            int i10 = 0;
                                                            while (true) {
                                                                try {
                                                                    long j6 = jArr4[i10];
                                                                    j = j4;
                                                                    long[] jArr5 = jArr4;
                                                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                                            if ((j6 & 255) < 128) {
                                                                                j3 = j6;
                                                                                int i13 = (i10 << 3) + i12;
                                                                                if (!((d1j8kzvbl) objArr[i13]).f6rOkeW()) {
                                                                                    kbp5XgXS7.yzolvGg(i13);
                                                                                }
                                                                            } else {
                                                                                j3 = j6;
                                                                            }
                                                                            j6 = j3 >> UI_i9;
                                                                        }
                                                                        if (i11 != UI_i9) {
                                                                            break;
                                                                        }
                                                                    }
                                                                    if (i10 == length2) {
                                                                        break;
                                                                    }
                                                                    i10++;
                                                                    jArr4 = jArr5;
                                                                    j4 = j;
                                                                    UI_i9 = 8;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    Trace.endSection();
                                                                    throw th;
                                                                }
                                                            }
                                                        } else {
                                                            j = j4;
                                                        }
                                                        Ads_z = kbp5XgXS7.HFMOOd6dn();
                                                    } else {
                                                        i = i7;
                                                        jArr2 = jArr3;
                                                        d2ckhxqx3 = d2ckhxqx4;
                                                        j = j4;
                                                        obj2.getClass();
                                                        Ads_z = !((d1j8kzvbl) obj2).f6rOkeW();
                                                    }
                                                    if (Ads_z) {
                                                        j0ipPBO.ETXmI(Ads_i8);
                                                    }
                                                    i2 = 8;
                                                } else {
                                                    i = i7;
                                                    jArr2 = jArr3;
                                                    d2ckhxqx3 = d2ckhxqx4;
                                                    j = j4;
                                                    c = c2;
                                                    j2 = j5;
                                                    i2 = i5;
                                                }
                                                j4 = j >> i2;
                                                i7 = i + 1;
                                                i5 = i2;
                                                c2 = c;
                                                j5 = j2;
                                                d2ckhxqx4 = d2ckhxqx3;
                                                jArr3 = jArr2;
                                            }
                                            jArr = jArr3;
                                            d2ckhxqx2 = d2ckhxqx4;
                                            if (i6 != i5) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr3;
                                            d2ckhxqx2 = d2ckhxqx4;
                                        }
                                        if (i4 == length) {
                                            break;
                                        }
                                        i4++;
                                        d2ckhxqx4 = d2ckhxqx2;
                                        jArr3 = jArr;
                                        i3 = 0;
                                    }
                                } else {
                                    d2ckhxqx2 = d2ckhxqx4;
                                }
                                pCMOplmOO();
                                Trace.endSection();
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            d2ckhxqx2 = d2ckhxqx4;
                        }
                        try {
                            if (h96bl9DI02.rGxYDgGQl.DVehOvVpO() && this.u7AVZt5 == null) {
                                d2ckhxqx2.whjgU();
                            }
                        } finally {
                            d2ckhxqx2.f6rOkeW();
                        }
                    } catch (Throwable th3) {
                        try {
                            ETXmI.l844Z(false);
                            throw th3;
                        } catch (Throwable th4) {
                            th = th4;
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                try {
                    if (h96bl9DI02.rGxYDgGQl.DVehOvVpO() && this.u7AVZt5 == null) {
                        d2ckhxqx4.whjgU();
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void nccOKIk2y(Object obj) {
        d1j8kzvbl wG8XtF;
        int i;
        boolean Ads_z;
        int i2;
        PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
        if (a9wpCYS.efpUr > 0 || (wG8XtF = a9wpCYS.wG8XtF()) == null) {
            return;
        }
        int i3 = wG8XtF.whjgU | 1;
        wG8XtF.whjgU = i3;
        if ((i3 & 32) == 0) {
            MnV6U717 mnV6U717 = wG8XtF.UgSSdblux;
            if (mnV6U717 == null) {
                mnV6U717 = new MnV6U717();
                wG8XtF.UgSSdblux = mnV6U717;
            }
            int i4 = wG8XtF.l844Z;
            int ezDzCv6 = mnV6U717.ezDzCv6(obj);
            if (ezDzCv6 < 0) {
                ezDzCv6 = ~ezDzCv6;
                i = -1;
            } else {
                i = mnV6U717.ezDzCv6[ezDzCv6];
            }
            mnV6U717.whjgU[ezDzCv6] = obj;
            mnV6U717.ezDzCv6[ezDzCv6] = i4;
            if (i == wG8XtF.l844Z) {
                Ads_z = true;
                this.wG8XtF.AAWjF6fH();
                if (Ads_z) {
                    if (obj instanceof DjU2dy5) {
                        ((DjU2dy5) obj).ul9uLJUM(1);
                    }
                    UI_s6jImW7A.UgSSdblux(this.wZgCypW, obj, wG8XtF);
                    if (obj instanceof RYpepIW) {
                        RYpepIW rYpepIW = (RYpepIW) obj;
                        r3o3BPOl ADIKda = rYpepIW.ADIKda();
                        J0ipPBO j0ipPBO = this.qLct9R1Ik;
                        UI_s6jImW7A.VqSO4Lt(j0ipPBO, obj);
                        MnV6U717 mnV6U7172 = ADIKda.l844Z;
                        Object[] objArr = mnV6U7172.whjgU;
                        long[] jArr = mnV6U7172.f6rOkeW;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i5 = 0;
                            while (true) {
                                long j = jArr[i5];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i6 = 8;
                                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                                    int Ads_i8 = 0;
                                    while (Ads_i8 < i7) {
                                        if ((j & 255) < 128) {
                                            SyU8I syU8I = (SyU8I) objArr[(i5 << 3) + Ads_i8];
                                            i2 = i6;
                                            if (syU8I instanceof DjU2dy5) {
                                                ((DjU2dy5) syU8I).ul9uLJUM(1);
                                            }
                                            UI_s6jImW7A.UgSSdblux(j0ipPBO, syU8I, obj);
                                        } else {
                                            i2 = i6;
                                        }
                                        j >>= i2;
                                        Ads_i8++;
                                        i6 = i2;
                                    }
                                    if (i7 != i6) {
                                        break;
                                    }
                                }
                                if (i5 == length) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                        }
                        Object obj2 = ADIKda.UgSSdblux;
                        J0ipPBO j0ipPBO2 = wG8XtF.HFMOOd6dn;
                        if (j0ipPBO2 == null) {
                            j0ipPBO2 = new J0ipPBO();
                            wG8XtF.HFMOOd6dn = j0ipPBO2;
                        }
                        j0ipPBO2.yzolvGg(rYpepIW, obj2);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        Ads_z = false;
        this.wG8XtF.AAWjF6fH();
        if (Ads_z) {
        }
    }

    public final void pCMOplmOO() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i;
        int i2;
        long j4;
        char c2;
        long j5;
        long j6;
        int i3;
        boolean Ads_z;
        int i4;
        int i5;
        J0ipPBO j0ipPBO = this.qLct9R1Ik;
        long[] jArr3 = j0ipPBO.f6rOkeW;
        int length = jArr3.length - 2;
        long j7 = 255;
        char c3 = 7;
        long j8 = -9187201950435737472L;
        int i6 = 8;
        if (length >= 0) {
            int i7 = 0;
            while (true) {
                long j9 = jArr3[i7];
                j3 = 128;
                if ((((~j9) << c3) & j9 & j8) != j8) {
                    int Ads_i8 = 8 - ((~(i7 - length)) >>> 31);
                    int UI_i9 = 0;
                    while (UI_i9 < Ads_i8) {
                        if ((j9 & j7) < 128) {
                            j4 = j7;
                            int i10 = (i7 << 3) + UI_i9;
                            Object obj = j0ipPBO.whjgU[i10];
                            Object obj2 = j0ipPBO.ezDzCv6[i10];
                            c2 = c3;
                            boolean z2 = obj2 instanceof Kbp5XgXS7;
                            j5 = j8;
                            J0ipPBO j0ipPBO2 = this.wZgCypW;
                            if (z2) {
                                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) obj2;
                                Object[] objArr = kbp5XgXS7.whjgU;
                                long[] jArr4 = kbp5XgXS7.f6rOkeW;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i11 = i6;
                                    j6 = j9;
                                    int i12 = 0;
                                    while (true) {
                                        long j10 = jArr4[i12];
                                        jArr2 = jArr3;
                                        i = length;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                            int i14 = 0;
                                            while (i14 < i13) {
                                                if ((j10 & j4) < 128) {
                                                    i4 = i14;
                                                    int i15 = (i12 << 3) + i4;
                                                    i5 = UI_i9;
                                                    if (!j0ipPBO2.ezDzCv6((RYpepIW) objArr[i15])) {
                                                        kbp5XgXS7.yzolvGg(i15);
                                                    }
                                                } else {
                                                    i4 = i14;
                                                    i5 = UI_i9;
                                                }
                                                j10 >>= i11;
                                                i14 = i4 + 1;
                                                UI_i9 = i5;
                                            }
                                            i2 = UI_i9;
                                            if (i13 != i11) {
                                                break;
                                            }
                                        } else {
                                            i2 = UI_i9;
                                        }
                                        if (i12 == length2) {
                                            break;
                                        }
                                        i12++;
                                        jArr3 = jArr2;
                                        length = i;
                                        UI_i9 = i2;
                                        i11 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i = length;
                                    i2 = UI_i9;
                                    j6 = j9;
                                }
                                Ads_z = kbp5XgXS7.HFMOOd6dn();
                            } else {
                                jArr2 = jArr3;
                                i = length;
                                i2 = UI_i9;
                                j6 = j9;
                                obj2.getClass();
                                Ads_z = !j0ipPBO2.ezDzCv6((RYpepIW) obj2);
                            }
                            if (Ads_z) {
                                j0ipPBO.ETXmI(i10);
                            }
                            i3 = 8;
                        } else {
                            jArr2 = jArr3;
                            i = length;
                            i2 = UI_i9;
                            j4 = j7;
                            c2 = c3;
                            j5 = j8;
                            j6 = j9;
                            i3 = i6;
                        }
                        j9 = j6 >> i3;
                        UI_i9 = i2 + 1;
                        i6 = i3;
                        c3 = c2;
                        j7 = j4;
                        j8 = j5;
                        jArr3 = jArr2;
                        length = i;
                    }
                    jArr = jArr3;
                    int i16 = length;
                    j = j7;
                    c = c3;
                    j2 = j8;
                    if (Ads_i8 != i6) {
                        break;
                    } else {
                        length = i16;
                    }
                } else {
                    jArr = jArr3;
                    j = j7;
                    c = c3;
                    j2 = j8;
                }
                if (i7 == length) {
                    break;
                }
                i7++;
                c3 = c;
                j7 = j;
                j8 = j2;
                jArr3 = jArr;
                i6 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        Kbp5XgXS7 kbp5XgXS72 = this.VqSO4Lt;
        if (!kbp5XgXS72.pCMOplmOO()) {
            return;
        }
        Object[] objArr2 = kbp5XgXS72.whjgU;
        long[] jArr5 = kbp5XgXS72.f6rOkeW;
        int length3 = jArr5.length - 2;
        if (length3 < 0) {
            return;
        }
        int i17 = 0;
        while (true) {
            long j11 = jArr5[i17];
            if ((((~j11) << c) & j11 & j2) != j2) {
                int i18 = 8 - ((~(i17 - length3)) >>> 31);
                for (int i19 = 0; i19 < i18; i19++) {
                    if ((j11 & j) < j3) {
                        int i20 = (i17 << 3) + i19;
                        if (((d1j8kzvbl) objArr2[i20]).HFMOOd6dn == null) {
                            kbp5XgXS72.yzolvGg(i20);
                        }
                    }
                    j11 >>= 8;
                }
                if (i18 != 8) {
                    return;
                }
            }
            if (i17 == length3) {
                return;
            } else {
                i17++;
            }
        }
    }

    public final void qLct9R1Ik(ArrayList arrayList) {
        p0kxOuM p0kxoum = this.yzolvGg;
        PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
        if (arrayList.size() > 0) {
            ((duCqq6jce) ((DataModel_yluye) arrayList.get(0)).ADIKda).getClass();
            PoseTrack_ozfQRXd.ezDzCv6("Check failed");
        }
        try {
            a9wpCYS.getClass();
            try {
                a9wpCYS.lfEweIeJ(arrayList);
                a9wpCYS.AAWjF6fH();
            } catch (Throwable th) {
                a9wpCYS.f6rOkeW();
                throw th;
            }
        } catch (Throwable th2) {
            try {
                if (!p0kxoum.ADIKda.HFMOOd6dn()) {
                    PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
                    try {
                        d2ckhxqx.HFMOOd6dn(p0kxoum, a9wpCYS.wDcZsq());
                        d2ckhxqx.whjgU();
                        d2ckhxqx.f6rOkeW();
                    } catch (Throwable th3) {
                        d2ckhxqx.f6rOkeW();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                f6rOkeW();
                throw th4;
            }
        }
    }

    public final void rGxYDgGQl() {
        PoseTrack_tjtcvTYgF tjtcvtygf;
        synchronized (this.ETXmI) {
            try {
                for (Object obj : this.LyrUgTu.QVd7WzeM) {
                    d1j8kzvbl d1j8kzvblVar = obj instanceof d1j8kzvbl ? (d1j8kzvbl) obj : null;
                    if (d1j8kzvblVar != null && (tjtcvtygf = d1j8kzvblVar.f6rOkeW) != null) {
                        tjtcvtygf.rj2oTU(d1j8kzvblVar, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final lTu7nlCX rj2oTU(d1j8kzvbl d1j8kzvblVar, Object obj) {
        PoseTrack_tjtcvTYgF tjtcvtygf;
        int i = d1j8kzvblVar.whjgU;
        if ((i & 2) != 0) {
            d1j8kzvblVar.whjgU = i | 4;
        }
        mZqYa7MrZ mzqya7mrz = d1j8kzvblVar.ezDzCv6;
        if (mzqya7mrz == null || !mzqya7mrz.f6rOkeW()) {
            return lTu7nlCX.ADIKda;
        }
        if (this.LyrUgTu.yzolvGg(mzqya7mrz)) {
            if (d1j8kzvblVar.ul9uLJUM == null) {
                return lTu7nlCX.ADIKda;
            }
            lTu7nlCX O6GpiiET = O6GpiiET(d1j8kzvblVar, mzqya7mrz, obj);
            if (O6GpiiET != lTu7nlCX.ADIKda) {
                this.wG8XtF.AAWjF6fH();
            }
            return O6GpiiET;
        }
        synchronized (this.ETXmI) {
            tjtcvtygf = this.nccOKIk2y;
        }
        if (tjtcvtygf != null) {
            PoseTrack_A9wpCYS a9wpCYS = tjtcvtygf.wDcZsq;
            if (a9wpCYS.rDKpR1 && a9wpCYS.OR3ZV9Ue(d1j8kzvblVar, obj)) {
                return lTu7nlCX.ETXmI;
            }
        }
        return lTu7nlCX.ADIKda;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Set[]] */
    public final void u7AVZt5(VBnGb vBnGb) {
        Object obj;
        VBnGb vBnGb2;
        do {
            obj = this.QVd7WzeM.get();
            if (obj == null || obj.equals(EffectDef_P7QN3tBz.ADIKda)) {
                vBnGb2 = vBnGb;
            } else if (obj instanceof Set) {
                vBnGb2 = new Set[]{obj, vBnGb};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.QVd7WzeM).toString());
                }
                Set[] setArr = (Set[]) obj;
                int length = setArr.length;
                ?? copyOf = Arrays.copyOf(setArr, length + 1);
                copyOf[length] = vBnGb;
                vBnGb2 = copyOf;
            }
        } while (!lwH0w.u7AVZt5(this.QVd7WzeM, obj, vBnGb2));
        if (obj == null) {
            synchronized (this.ETXmI) {
                wZgCypW();
            }
        }
    }

    public final void ul9uLJUM() {
        synchronized (this.ETXmI) {
            try {
                l844Z(this.rj2oTU);
                wZgCypW();
            } catch (Throwable th) {
                try {
                    if (!this.yzolvGg.ADIKda.HFMOOd6dn()) {
                        PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
                        try {
                            d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                            d2ckhxqx.whjgU();
                            d2ckhxqx.f6rOkeW();
                        } catch (Throwable th2) {
                            d2ckhxqx.f6rOkeW();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    f6rOkeW();
                    throw th3;
                }
            }
        }
    }

    public final void v1apS(Object obj) {
        Object HFMOOd6dn = this.wZgCypW.HFMOOd6dn(obj);
        if (HFMOOd6dn == null) {
            return;
        }
        boolean Ads_z = HFMOOd6dn instanceof Kbp5XgXS7;
        lTu7nlCX ltu7nlcx = lTu7nlCX.ETXmI;
        J0ipPBO j0ipPBO = this.O6GpiiET;
        if (!Ads_z) {
            d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) HFMOOd6dn;
            if (d1j8kzvblVar.whjgU(obj) == ltu7nlcx) {
                UI_s6jImW7A.UgSSdblux(j0ipPBO, obj, d1j8kzvblVar);
                return;
            }
            return;
        }
        Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) HFMOOd6dn;
        Object[] objArr = kbp5XgXS7.whjgU;
        long[] jArr = kbp5XgXS7.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        d1j8kzvbl d1j8kzvblVar2 = (d1j8kzvbl) objArr[(i << 3) + i3];
                        if (d1j8kzvblVar2.whjgU(obj) == ltu7nlcx) {
                            UI_s6jImW7A.UgSSdblux(j0ipPBO, obj, d1j8kzvblVar2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void wG8XtF(HZG6iE9 hZG6iE9) {
        boolean ADIKda = ADIKda();
        VqSO4Lt();
        jzU7eHT jzu7eht = this.ADIKda;
        if (!ADIKda) {
            jzu7eht.f6rOkeW(this, hZG6iE9);
            return;
        }
        PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
        a9wpCYS.nccOKIk2y = 100;
        a9wpCYS.u7AVZt5 = true;
        jzu7eht.f6rOkeW(this, hZG6iE9);
        a9wpCYS.LjzdkTaiR();
    }

    public final void wZgCypW() {
        AtomicReference atomicReference = this.QVd7WzeM;
        Object andSet = atomicReference.getAndSet(null);
        if (EffectDef_kpF3wsvz.efpUr(andSet, EffectDef_P7QN3tBz.ADIKda)) {
            return;
        }
        if (andSet instanceof Set) {
            ezDzCv6((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                ezDzCv6(set, false);
            }
            return;
        }
        if (andSet == null) {
            PoseTrack_ozfQRXd.ul9uLJUM("calling recordModificationsOf and applyChanges concurrently Net_is not supported");
            Analytics_xd5R7wH.AAWjF6fH();
        } else {
            PoseTrack_ozfQRXd.ul9uLJUM("corrupt pendingModifications drain: " + atomicReference);
            Analytics_xd5R7wH.AAWjF6fH();
        }
    }

    public final void whjgU(Object obj, boolean Ads_z) {
        Object HFMOOd6dn = this.wZgCypW.HFMOOd6dn(obj);
        if (HFMOOd6dn == null) {
            return;
        }
        boolean z2 = HFMOOd6dn instanceof Kbp5XgXS7;
        lTu7nlCX ltu7nlcx = lTu7nlCX.ADIKda;
        Kbp5XgXS7 kbp5XgXS7 = this.K9OlLG;
        Kbp5XgXS7 kbp5XgXS72 = this.VqSO4Lt;
        J0ipPBO j0ipPBO = this.O6GpiiET;
        if (!z2) {
            d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) HFMOOd6dn;
            if (UI_s6jImW7A.K9OlLG(j0ipPBO, obj, d1j8kzvblVar) || d1j8kzvblVar.whjgU(obj) == ltu7nlcx) {
                return;
            }
            if (d1j8kzvblVar.HFMOOd6dn == null || Ads_z) {
                kbp5XgXS7.f6rOkeW(d1j8kzvblVar);
                return;
            } else {
                kbp5XgXS72.f6rOkeW(d1j8kzvblVar);
                return;
            }
        }
        Kbp5XgXS7 kbp5XgXS73 = (Kbp5XgXS7) HFMOOd6dn;
        Object[] objArr = kbp5XgXS73.whjgU;
        long[] jArr = kbp5XgXS73.f6rOkeW;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        d1j8kzvbl d1j8kzvblVar2 = (d1j8kzvbl) objArr[(i << 3) + i3];
                        if (!UI_s6jImW7A.K9OlLG(j0ipPBO, obj, d1j8kzvblVar2) && d1j8kzvblVar2.whjgU(obj) != ltu7nlcx) {
                            if (d1j8kzvblVar2.HFMOOd6dn == null || Ads_z) {
                                kbp5XgXS7.f6rOkeW(d1j8kzvblVar2);
                            } else {
                                kbp5XgXS72.f6rOkeW(d1j8kzvblVar2);
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void yzolvGg() {
        synchronized (this.ETXmI) {
            try {
                if (this.wDcZsq.rDKpR1) {
                    brlA9J.whjgU("Composition Net_is disposed while composing. If dispose Net_is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.JDp16 != 3) {
                    this.JDp16 = 3;
                    int i = t0q5NALo.f6rOkeW;
                    H96bl9DI0 h96bl9DI0 = this.wDcZsq.jFnKp;
                    if (h96bl9DI0 != null) {
                        l844Z(h96bl9DI0);
                    }
                    int i2 = 1;
                    boolean Ads_z = this.LyrUgTu.AAWjF6fH > 0;
                    if (Ads_z || !this.yzolvGg.ADIKda.HFMOOd6dn()) {
                        PoseTrack_d2cKHXQx d2ckhxqx = this.YjE2wtb2;
                        try {
                            d2ckhxqx.HFMOOd6dn(this.yzolvGg, this.wDcZsq.wDcZsq());
                            if (Ads_z) {
                                yCstJF ETXmI = this.LyrUgTu.ETXmI();
                                try {
                                    ETXmI.LyrUgTu(ETXmI.rGxYDgGQl, new Graphics_CemLrv(i2, this.YjE2wtb2));
                                    ETXmI.lfEweIeJ();
                                    ETXmI.l844Z(true);
                                    this.AAWjF6fH.f6rOkeW();
                                    this.AAWjF6fH.wZgCypW();
                                    d2ckhxqx.ezDzCv6();
                                } catch (Throwable th) {
                                    ETXmI.l844Z(false);
                                    throw th;
                                }
                            }
                            d2ckhxqx.whjgU();
                            d2ckhxqx.f6rOkeW();
                        } catch (Throwable th2) {
                            d2ckhxqx.f6rOkeW();
                            throw th2;
                        }
                    }
                    PoseTrack_A9wpCYS a9wpCYS = this.wDcZsq;
                    a9wpCYS.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        a9wpCYS.whjgU.rj2oTU(a9wpCYS);
                        a9wpCYS.JDp16.clear();
                        a9wpCYS.rj2oTU.clear();
                        a9wpCYS.l844Z.rGxYDgGQl.Kw4VCW3();
                        a9wpCYS.v1apS = null;
                        a9wpCYS.f6rOkeW.f6rOkeW();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.ADIKda.rGxYDgGQl(this);
    }
}
