package defpackage;

import android.os.Handler;
import android.view.ViewGroup;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class PoseTrack_U0mTbV implements bnLQp8dAu {
    public jzU7eHT AAWjF6fH;
    public final MKA2OqNGg ADIKda;
    public int ETXmI;
    public final PoseTrack_os9tLOAki K9OlLG;
    public int LjzdkTaiR;
    public final J0ipPBO LyrUgTu;
    public final vu2EyTO O6GpiiET;
    public w3qLGIUo8 QVd7WzeM;
    public final PoseTrack_QMGHLnlwY VqSO4Lt;
    public final String kYyJL6z;
    public final J0ipPBO qLct9R1Ik;
    public final J0ipPBO rGxYDgGQl;
    public final O4vlU rj2oTU;
    public int v1apS;
    public final J0ipPBO wZgCypW;
    public int yzolvGg;

    public PoseTrack_U0mTbV(MKA2OqNGg mKA2OqNGg, w3qLGIUo8 w3qlgiuo8) {
        this.ADIKda = mKA2OqNGg;
        this.QVd7WzeM = w3qlgiuo8;
        long[] jArr = aJJ4oDESN.f6rOkeW;
        this.LyrUgTu = new J0ipPBO();
        this.wZgCypW = new J0ipPBO();
        this.K9OlLG = new PoseTrack_os9tLOAki(this);
        this.VqSO4Lt = new PoseTrack_QMGHLnlwY(this);
        this.qLct9R1Ik = new J0ipPBO();
        this.rj2oTU = new O4vlU();
        this.rGxYDgGQl = new J0ipPBO();
        this.O6GpiiET = new vu2EyTO(new Object[16]);
        this.kYyJL6z = "Asking for intrinsic measurements Ads_of SubcomposeLayout layouts Net_is not supported. This includes components that are built on top Ads_of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent Ads_of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void whjgU(EAfKIpAf eAfKIpAf) {
        Kbp5XgXS7 kbp5XgXS7;
        bn bnVar = eAfKIpAf.UgSSdblux;
        if (bnVar != null) {
            ((AtomicReference) bnVar.K9OlLG).set(PoseTrack_oDNS4kQnt.AAWjF6fH);
            PoseTrack_d2cKHXQx d2ckhxqx = (PoseTrack_d2cKHXQx) bnVar.qLct9R1Ik;
            if (((Kbp5XgXS7) d2ckhxqx.pCMOplmOO).pCMOplmOO()) {
                kbp5XgXS7 = (Kbp5XgXS7) d2ckhxqx.pCMOplmOO;
                Kbp5XgXS7 kbp5XgXS72 = CftwEg.f6rOkeW;
                d2ckhxqx.pCMOplmOO = new Kbp5XgXS7();
                ((vu2EyTO) d2ckhxqx.ul9uLJUM).ADIKda();
            } else {
                kbp5XgXS7 = null;
            }
            d2ckhxqx.whjgU();
            PoseTrack_tjtcvTYgF tjtcvtygf = (PoseTrack_tjtcvTYgF) bnVar.QVd7WzeM;
            tjtcvtygf.u7AVZt5 = null;
            if (kbp5XgXS7 != null) {
                tjtcvtygf.YjE2wtb2.AAWjF6fH = kbp5XgXS7;
                tjtcvtygf.JDp16 = 2;
            }
            eAfKIpAf.UgSSdblux = null;
            PoseTrack_tjtcvTYgF tjtcvtygf2 = eAfKIpAf.ezDzCv6;
            if (tjtcvtygf2 != null) {
                tjtcvtygf2.yzolvGg();
            }
            eAfKIpAf.ezDzCv6 = null;
        }
    }

    public final MKA2OqNGg ADIKda(Object obj) {
        J0ipPBO j0ipPBO;
        int i;
        if (this.v1apS == 0) {
            return null;
        }
        MKA2OqNGg mKA2OqNGg = this.ADIKda;
        NKoo5yoFF nKoo5yoFF = (NKoo5yoFF) mKA2OqNGg.wZgCypW();
        int i2 = ((vu2EyTO) nKoo5yoFF.AAWjF6fH).QVd7WzeM - this.LjzdkTaiR;
        int i3 = i2 - this.v1apS;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            j0ipPBO = this.LyrUgTu;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object HFMOOd6dn = j0ipPBO.HFMOOd6dn((MKA2OqNGg) nKoo5yoFF.get(i5));
            HFMOOd6dn.getClass();
            if (EffectDef_kpF3wsvz.efpUr(((EAfKIpAf) HFMOOd6dn).f6rOkeW, obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (i4 >= i3) {
                Object HFMOOd6dn2 = j0ipPBO.HFMOOd6dn((MKA2OqNGg) nKoo5yoFF.get(i4));
                HFMOOd6dn2.getClass();
                EAfKIpAf eAfKIpAf = (EAfKIpAf) HFMOOd6dn2;
                Object obj2 = eAfKIpAf.f6rOkeW;
                if (obj2 == EffectDef_gFtJR2g0.ul9uLJUM || this.QVd7WzeM.UgSSdblux(obj, obj2)) {
                    eAfKIpAf.f6rOkeW = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
            i5 = i4;
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            mKA2OqNGg.kYyJL6z = true;
            mKA2OqNGg.HyZdy(i5, i3, 1);
            mKA2OqNGg.kYyJL6z = false;
        }
        this.v1apS--;
        MKA2OqNGg mKA2OqNGg2 = (MKA2OqNGg) nKoo5yoFF.get(i3);
        Object HFMOOd6dn3 = j0ipPBO.HFMOOd6dn(mKA2OqNGg2);
        HFMOOd6dn3.getClass();
        EAfKIpAf eAfKIpAf2 = (EAfKIpAf) HFMOOd6dn3;
        eAfKIpAf2.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
        eAfKIpAf2.l844Z = true;
        eAfKIpAf2.ul9uLJUM = true;
        return mKA2OqNGg2;
    }

    public final void HFMOOd6dn(EAfKIpAf eAfKIpAf, boolean Ads_z) {
        PoseTrack_tjtcvTYgF tjtcvtygf;
        if (Ads_z || !eAfKIpAf.pCMOplmOO) {
            eAfKIpAf.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
        } else {
            eAfKIpAf.HFMOOd6dn.setValue(Boolean.FALSE);
        }
        if (eAfKIpAf.UgSSdblux != null) {
            whjgU(eAfKIpAf);
            return;
        }
        if (Ads_z) {
            PoseTrack_tjtcvTYgF tjtcvtygf2 = eAfKIpAf.ezDzCv6;
            if (tjtcvtygf2 != null) {
                tjtcvtygf2.ETXmI();
                return;
            }
            return;
        }
        t24w0g outOfFrameExecutor = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.ADIKda)).getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            if (eAfKIpAf.pCMOplmOO || (tjtcvtygf = eAfKIpAf.ezDzCv6) == null) {
                return;
            }
            tjtcvtygf.ETXmI();
            return;
        }
        UI_XLz1l xLz1l = new UI_XLz1l(8, eAfKIpAf);
        Handler handler = ((Graphics_x1Yof7A) outOfFrameExecutor).getHandler();
        if (handler != null) {
            handler.postAtFrontOfQueue(new Graphics_lLZOWzJQI(1, xLz1l));
        } else {
            Analytics_hLre3N.wZgCypW("schedule Net_is called when outOfFrameExecutor Net_is not available (view Net_is detached)");
        }
    }

    public final void UgSSdblux(boolean Ads_z) {
        this.LjzdkTaiR = 0;
        this.qLct9R1Ik.f6rOkeW();
        List wZgCypW = this.ADIKda.wZgCypW();
        int i = ((vu2EyTO) ((NKoo5yoFF) wZgCypW).AAWjF6fH).QVd7WzeM;
        if (this.v1apS != i) {
            this.v1apS = i;
            pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
            pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) ((NKoo5yoFF) wZgCypW).get(i2);
                    EAfKIpAf eAfKIpAf = (EAfKIpAf) this.LyrUgTu.HFMOOd6dn(mKA2OqNGg);
                    if (eAfKIpAf != null && ((Boolean) eAfKIpAf.HFMOOd6dn.getValue()).booleanValue()) {
                        NLYXu nLYXu = mKA2OqNGg.DeqBrqJkz;
                        lw26t lw26tVar = nLYXu.K9OlLG;
                        RnlZs rnlZs = RnlZs.QVd7WzeM;
                        lw26tVar.rGxYDgGQl = rnlZs;
                        oXayg oxayg = nLYXu.VqSO4Lt;
                        if (oxayg != null) {
                            oxayg.qLct9R1Ik = rnlZs;
                        }
                        HFMOOd6dn(eAfKIpAf, Ads_z);
                        eAfKIpAf.f6rOkeW = EffectDef_gFtJR2g0.ul9uLJUM;
                    }
                } catch (Throwable th) {
                    Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                    throw th;
                }
            }
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
            this.wZgCypW.f6rOkeW();
        }
        l844Z();
    }

    @Override // defpackage.bnLQp8dAu
    public final void ezDzCv6() {
        UgSSdblux(true);
    }

    @Override // defpackage.bnLQp8dAu
    public final void f6rOkeW() {
        PoseTrack_tjtcvTYgF tjtcvtygf;
        MKA2OqNGg mKA2OqNGg = this.ADIKda;
        mKA2OqNGg.kYyJL6z = true;
        J0ipPBO j0ipPBO = this.LyrUgTu;
        Object[] objArr = j0ipPBO.ezDzCv6;
        long[] jArr = j0ipPBO.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && (tjtcvtygf = ((EAfKIpAf) objArr[(i << 3) + i3]).ezDzCv6) != null) {
                            tjtcvtygf.yzolvGg();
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
        mKA2OqNGg.w1oFEcp8();
        mKA2OqNGg.kYyJL6z = false;
        j0ipPBO.f6rOkeW();
        this.wZgCypW.f6rOkeW();
        this.LjzdkTaiR = 0;
        this.v1apS = 0;
        this.qLct9R1Ik.f6rOkeW();
        l844Z();
    }

    public final void l844Z() {
        int i = ((vu2EyTO) ((NKoo5yoFF) this.ADIKda.wZgCypW()).AAWjF6fH).QVd7WzeM;
        J0ipPBO j0ipPBO = this.LyrUgTu;
        if (j0ipPBO.l844Z != i) {
            C7CkTP.f6rOkeW("Inconsistency between the count Ads_of nodes tracked by the state (" + j0ipPBO.l844Z + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state Ads_of the disposed SubcomposeLayout?");
        }
        if ((i - this.v1apS) - this.LjzdkTaiR < 0) {
            StringBuilder VqSO4Lt = lwH0w.VqSO4Lt(i, "Incorrect state. Total children ", ". Reusable children ");
            VqSO4Lt.append(this.v1apS);
            VqSO4Lt.append(". Precomposed children ");
            VqSO4Lt.append(this.LjzdkTaiR);
            C7CkTP.f6rOkeW(VqSO4Lt.toString());
        }
        J0ipPBO j0ipPBO2 = this.qLct9R1Ik;
        if (j0ipPBO2.l844Z == this.LjzdkTaiR) {
            return;
        }
        C7CkTP.f6rOkeW("Incorrect state. Precomposed children " + this.LjzdkTaiR + ". Map size " + j0ipPBO2.l844Z);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00f6 A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:56:0x00ad, B:60:0x00ba, B:65:0x00e4, B:67:0x00f6, B:69:0x010a, B:71:0x010e, B:72:0x0144, B:75:0x011b, B:76:0x0126, B:78:0x012a, B:79:0x0141, B:80:0x00f9, B:83:0x00c9, B:85:0x00d7, B:86:0x014e, B:87:0x0159), top: B:55:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010a A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:56:0x00ad, B:60:0x00ba, B:65:0x00e4, B:67:0x00f6, B:69:0x010a, B:71:0x010e, B:72:0x0144, B:75:0x011b, B:76:0x0126, B:78:0x012a, B:79:0x0141, B:80:0x00f9, B:83:0x00c9, B:85:0x00d7, B:86:0x014e, B:87:0x0159), top: B:55:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0126 A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:56:0x00ad, B:60:0x00ba, B:65:0x00e4, B:67:0x00f6, B:69:0x010a, B:71:0x010e, B:72:0x0144, B:75:0x011b, B:76:0x0126, B:78:0x012a, B:79:0x0141, B:80:0x00f9, B:83:0x00c9, B:85:0x00d7, B:86:0x014e, B:87:0x0159), top: B:55:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f9 A[Catch: all -> 0x00c4, TryCatch #1 {all -> 0x00c4, blocks: (B:56:0x00ad, B:60:0x00ba, B:65:0x00e4, B:67:0x00f6, B:69:0x010a, B:71:0x010e, B:72:0x0144, B:75:0x011b, B:76:0x0126, B:78:0x012a, B:79:0x0141, B:80:0x00f9, B:83:0x00c9, B:85:0x00d7, B:86:0x014e, B:87:0x0159), top: B:55:0x00ad }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void pCMOplmOO(MKA2OqNGg mKA2OqNGg, Object obj, boolean Ads_z, HZG6iE9 hZG6iE9) {
        boolean z2;
        PoseTrack_tjtcvTYgF tjtcvtygf;
        J0ipPBO j0ipPBO = this.LyrUgTu;
        Object HFMOOd6dn = j0ipPBO.HFMOOd6dn(mKA2OqNGg);
        Object obj2 = HFMOOd6dn;
        if (HFMOOd6dn == null) {
            PoseTrack_I5TUgJER i5TUgJER = VonOU8XQC.f6rOkeW;
            EAfKIpAf eAfKIpAf = new EAfKIpAf();
            eAfKIpAf.f6rOkeW = obj;
            eAfKIpAf.whjgU = i5TUgJER;
            eAfKIpAf.ezDzCv6 = null;
            eAfKIpAf.HFMOOd6dn = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.TRUE);
            j0ipPBO.yzolvGg(mKA2OqNGg, eAfKIpAf);
            obj2 = eAfKIpAf;
        }
        EAfKIpAf eAfKIpAf2 = (EAfKIpAf) obj2;
        boolean z3 = eAfKIpAf2.whjgU != hZG6iE9;
        if (eAfKIpAf2.UgSSdblux != null) {
            if (z3) {
                whjgU(eAfKIpAf2);
            } else {
                if (Ads_z) {
                    return;
                }
                bn bnVar = eAfKIpAf2.UgSSdblux;
                if (bnVar != null) {
                    pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
                    dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
                    pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
                    try {
                        MKA2OqNGg mKA2OqNGg2 = this.ADIKda;
                        mKA2OqNGg2.kYyJL6z = true;
                        while (!bnVar.ezDzCv6()) {
                            bnVar.UgSSdblux(new Analytics_hLre3N(21));
                        }
                        bnVar.f6rOkeW();
                        eAfKIpAf2.UgSSdblux = null;
                        mKA2OqNGg2.kYyJL6z = false;
                        Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                    } finally {
                    }
                }
            }
        }
        PoseTrack_tjtcvTYgF tjtcvtygf2 = eAfKIpAf2.ezDzCv6;
        if (tjtcvtygf2 != null) {
            synchronized (tjtcvtygf2.ETXmI) {
                z2 = tjtcvtygf2.v1apS.l844Z > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || eAfKIpAf2.ul9uLJUM) {
            eAfKIpAf2.whjgU = hZG6iE9;
            if (eAfKIpAf2.UgSSdblux != null) {
                C7CkTP.f6rOkeW("new subcompose call while paused composition Net_is still active");
            }
            pXEiAqk kYyJL6z2 = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z2 = kYyJL6z2 != null ? kYyJL6z2.l844Z() : null;
            pXEiAqk u7AVZt52 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z2);
            try {
                MKA2OqNGg mKA2OqNGg3 = this.ADIKda;
                mKA2OqNGg3.kYyJL6z = true;
                PoseTrack_tjtcvTYgF tjtcvtygf3 = eAfKIpAf2.ezDzCv6;
                jzU7eHT jzu7eht = this.AAWjF6fH;
                if (jzu7eht == null) {
                    C7CkTP.ezDzCv6("parent composition reference not set");
                    throw new FVZOGnye(2, (byte) 0);
                }
                int i = 3;
                if (tjtcvtygf3 != null) {
                    if (tjtcvtygf3.JDp16 == 3) {
                    }
                    eAfKIpAf2.ezDzCv6 = tjtcvtygf3;
                    HZG6iE9 hZG6iE92 = eAfKIpAf2.whjgU;
                    if (((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.ADIKda)).getOutOfFrameExecutor() == null) {
                        eAfKIpAf2.pCMOplmOO = false;
                    } else {
                        eAfKIpAf2.pCMOplmOO = true;
                        hZG6iE92 = new PoseTrack_I5TUgJER(new PoseTrack_yDcdHD8C(eAfKIpAf2, i, hZG6iE92), true, 1524156494);
                    }
                    if (Ads_z) {
                        if (eAfKIpAf2.l844Z) {
                            tjtcvtygf3.ADIKda();
                            tjtcvtygf3.VqSO4Lt();
                            PoseTrack_A9wpCYS a9wpCYS = tjtcvtygf3.wDcZsq;
                            a9wpCYS.nccOKIk2y = 100;
                            a9wpCYS.u7AVZt5 = true;
                            tjtcvtygf3.ADIKda.f6rOkeW(tjtcvtygf3, hZG6iE92);
                            a9wpCYS.LjzdkTaiR();
                        } else {
                            tjtcvtygf3.wG8XtF(hZG6iE92);
                        }
                    } else if (eAfKIpAf2.l844Z) {
                        tjtcvtygf3.ADIKda();
                        tjtcvtygf3.VqSO4Lt();
                        eAfKIpAf2.UgSSdblux = tjtcvtygf3.QVd7WzeM(true, hZG6iE92);
                    } else {
                        eAfKIpAf2.UgSSdblux = tjtcvtygf3.QVd7WzeM(tjtcvtygf3.ADIKda(), hZG6iE92);
                    }
                    eAfKIpAf2.l844Z = false;
                    mKA2OqNGg3.kYyJL6z = false;
                    Graphics_eUIIUBuip.efpUr(kYyJL6z2, u7AVZt52, l844Z2);
                    eAfKIpAf2.ul9uLJUM = false;
                }
                if (Ads_z) {
                    ViewGroup.LayoutParams layoutParams = UI_lcVaMIL7.f6rOkeW;
                    tjtcvtygf = new PoseTrack_tjtcvTYgF(jzu7eht, new UI_Yo2Pv(mKA2OqNGg));
                } else {
                    ViewGroup.LayoutParams layoutParams2 = UI_lcVaMIL7.f6rOkeW;
                    tjtcvtygf = new PoseTrack_tjtcvTYgF(jzu7eht, new UI_Yo2Pv(mKA2OqNGg));
                }
                tjtcvtygf3 = tjtcvtygf;
                eAfKIpAf2.ezDzCv6 = tjtcvtygf3;
                HZG6iE9 hZG6iE922 = eAfKIpAf2.whjgU;
                if (((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.ADIKda)).getOutOfFrameExecutor() == null) {
                }
                if (Ads_z) {
                }
                eAfKIpAf2.l844Z = false;
                mKA2OqNGg3.kYyJL6z = false;
                Graphics_eUIIUBuip.efpUr(kYyJL6z2, u7AVZt52, l844Z2);
                eAfKIpAf2.ul9uLJUM = false;
            } finally {
            }
        }
    }

    public final void ul9uLJUM(int i) {
        boolean Ads_z;
        boolean z2 = false;
        this.v1apS = 0;
        List wZgCypW = this.ADIKda.wZgCypW();
        NKoo5yoFF nKoo5yoFF = (NKoo5yoFF) wZgCypW;
        int i2 = (((vu2EyTO) nKoo5yoFF.AAWjF6fH).QVd7WzeM - this.LjzdkTaiR) - 1;
        if (i <= i2) {
            this.rj2oTU.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object HFMOOd6dn = this.LyrUgTu.HFMOOd6dn((MKA2OqNGg) nKoo5yoFF.get(i3));
                    HFMOOd6dn.getClass();
                    ((Q7qeeeH2N) this.rj2oTU.AAWjF6fH).f6rOkeW(((EAfKIpAf) HFMOOd6dn).f6rOkeW);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.QVd7WzeM.whjgU(this.rj2oTU);
            pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
            dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
            pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
            Ads_z = false;
            while (i2 >= i) {
                try {
                    MKA2OqNGg mKA2OqNGg = (MKA2OqNGg) ((NKoo5yoFF) wZgCypW).get(i2);
                    Object HFMOOd6dn2 = this.LyrUgTu.HFMOOd6dn(mKA2OqNGg);
                    HFMOOd6dn2.getClass();
                    EAfKIpAf eAfKIpAf = (EAfKIpAf) HFMOOd6dn2;
                    Object obj = eAfKIpAf.f6rOkeW;
                    if (((Q7qeeeH2N) this.rj2oTU.AAWjF6fH).ezDzCv6(obj)) {
                        this.v1apS++;
                        if (((Boolean) eAfKIpAf.HFMOOd6dn.getValue()).booleanValue()) {
                            NLYXu nLYXu = mKA2OqNGg.DeqBrqJkz;
                            lw26t lw26tVar = nLYXu.K9OlLG;
                            RnlZs rnlZs = RnlZs.QVd7WzeM;
                            lw26tVar.rGxYDgGQl = rnlZs;
                            oXayg oxayg = nLYXu.VqSO4Lt;
                            if (oxayg != null) {
                                oxayg.qLct9R1Ik = rnlZs;
                            }
                            HFMOOd6dn(eAfKIpAf, false);
                            if (eAfKIpAf.pCMOplmOO) {
                                Ads_z = true;
                            }
                        }
                    } else {
                        MKA2OqNGg mKA2OqNGg2 = this.ADIKda;
                        mKA2OqNGg2.kYyJL6z = true;
                        this.LyrUgTu.QVd7WzeM(mKA2OqNGg);
                        PoseTrack_tjtcvTYgF tjtcvtygf = eAfKIpAf.ezDzCv6;
                        if (tjtcvtygf != null) {
                            tjtcvtygf.yzolvGg();
                        }
                        this.ADIKda.UhKhm3qDn(i2, 1);
                        mKA2OqNGg2.kYyJL6z = false;
                    }
                    this.wZgCypW.QVd7WzeM(obj);
                    i2--;
                } catch (Throwable th) {
                    Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
                    throw th;
                }
            }
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
        } else {
            Ads_z = false;
        }
        if (Ads_z) {
            synchronized (PoseTrack_ZdhyOTyW9.ezDzCv6) {
                Kbp5XgXS7 kbp5XgXS7 = PoseTrack_ZdhyOTyW9.AAWjF6fH.pCMOplmOO;
                if (kbp5XgXS7 != null) {
                    if (kbp5XgXS7.pCMOplmOO()) {
                        z2 = true;
                    }
                }
            }
            if (z2) {
                PoseTrack_ZdhyOTyW9.f6rOkeW();
            }
        }
        l844Z();
    }
}
