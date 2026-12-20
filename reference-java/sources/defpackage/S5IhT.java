package defpackage;

import android.os.Build;
import android.view.ViewParent;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class S5IhT extends v9ecn1GaI implements udNi3OR, HCC68jVF, bbtW6mww {
    public static final PoseTrack_SidGeT8 ABtCvv;
    public static final Graphics_gYOzq72AO EdgpIq;
    public static final qSOxjOR2 NypfFTf;
    public static final float[] UhKhm3qDn;
    public static final hChWR w1oFEcp8;
    public hChWR BeCsUfuE;
    public PoseTrack_yDcdHD8C DeqBrqJkz;
    public aj7olK HyZdy;
    public BC2Y2x IexGxNR;
    public final MKA2OqNGg LjzdkTaiR;
    public float Nz1TwXGk;
    public RIs4oPKOG YjE2wtb2;
    public boolean efpUr;
    public OScF1WZ jFnKp;
    public S5IhT kYyJL6z;
    public MnV6U717 lfEweIeJ;
    public boolean nccOKIk2y;
    public KxXy8CJtq rDKpR1;
    public S5IhT u7AVZt5;
    public BRiN4vv udFZ2CUi;
    public boolean vnhhF08tq;
    public bf7HG wDcZsq;
    public dLG4I wG8XtF;
    public float JDp16 = 0.8f;
    public long j8bBm6Bc = 0;
    public final TvvwoYsnQ nxY6Wnl = new TvvwoYsnQ(this, 1);

    static {
        qSOxjOR2 qsoxjor2 = new qSOxjOR2();
        qsoxjor2.AAWjF6fH = 1.0f;
        qsoxjor2.QVd7WzeM = 1.0f;
        qsoxjor2.ETXmI = 1.0f;
        long j = avUcLvU.f6rOkeW;
        qsoxjor2.K9OlLG = j;
        qsoxjor2.VqSO4Lt = j;
        qsoxjor2.O6GpiiET = 8.0f;
        qsoxjor2.v1apS = FdqY23.whjgU;
        qsoxjor2.LjzdkTaiR = EffectDef_vg0.l844Z;
        qsoxjor2.u7AVZt5 = 9205357640488583168L;
        qsoxjor2.nccOKIk2y = EffectDef_b22.ul9uLJUM();
        qsoxjor2.efpUr = bf7HG.ADIKda;
        qsoxjor2.YjE2wtb2 = 3;
        NypfFTf = qsoxjor2;
        w1oFEcp8 = new hChWR();
        UhKhm3qDn = NpRM5k.f6rOkeW();
        EdgpIq = new Graphics_gYOzq72AO(1);
        ABtCvv = new PoseTrack_SidGeT8(2);
    }

    public S5IhT(MKA2OqNGg mKA2OqNGg) {
        this.LjzdkTaiR = mKA2OqNGg;
        this.YjE2wtb2 = mKA2OqNGg.rDKpR1;
        this.wDcZsq = mKA2OqNGg.lfEweIeJ;
    }

    public static S5IhT OJjKHmD(HCC68jVF hCC68jVF) {
        S5IhT s5IhT;
        SfU3y sfU3y = hCC68jVF instanceof SfU3y ? (SfU3y) hCC68jVF : null;
        if (sfU3y != null && (s5IhT = sfU3y.ADIKda.LjzdkTaiR) != null) {
            return s5IhT;
        }
        hCC68jVF.getClass();
        return (S5IhT) hCC68jVF;
    }

    @Override // defpackage.HCC68jVF
    public final boolean ADIKda() {
        return VlVBNV4cW().v1apS;
    }

    public final WPeoRG ChGta(int i) {
        boolean HFMOOd6dn = t4i8nQeR.HFMOOd6dn(i);
        WPeoRG VlVBNV4cW = VlVBNV4cW();
        if (!HFMOOd6dn && (VlVBNV4cW = VlVBNV4cW.yzolvGg) == null) {
            return null;
        }
        for (WPeoRG eV98xC0 = eV98xC0(HFMOOd6dn); eV98xC0 != null && (eV98xC0.ETXmI & i) != 0; eV98xC0 = eV98xC0.LyrUgTu) {
            if ((eV98xC0.QVd7WzeM & i) != 0) {
                return eV98xC0;
            }
            if (eV98xC0 == VlVBNV4cW) {
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.v9ecn1GaI
    public final HCC68jVF DVehOvVpO() {
        return this;
    }

    public final void Dvw0y(WPeoRG wPeoRG, e7PLrfMc0 e7plrfmc0, long j, G0TDE g0tde, int i, boolean Ads_z) {
        if (wPeoRG == null) {
            veVFw0SX(e7plrfmc0, j, g0tde, i, Ads_z);
            return;
        }
        int i2 = g0tde.QVd7WzeM;
        V4v3QFHZ v4v3QFHZ = g0tde.ADIKda;
        g0tde.UgSSdblux(i2 + 1, v4v3QFHZ.whjgU);
        g0tde.QVd7WzeM++;
        v4v3QFHZ.f6rOkeW(wPeoRG);
        g0tde.AAWjF6fH.f6rOkeW(EffectDef_yk.UgSSdblux(-1.0f, Ads_z, false));
        Dvw0y(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z);
        g0tde.QVd7WzeM = i2;
    }

    @Override // defpackage.HCC68jVF
    public final void ETXmI(float[] fArr) {
        G03L4g f6rOkeW = IB3qeDb.f6rOkeW(this.LjzdkTaiR);
        S5IhT OJjKHmD = OJjKHmD(Timeline_lEaEuxc.v1apS(this));
        YOD5Gbn6z(OJjKHmD, fArr);
        if (f6rOkeW instanceof Graphics_x1Yof7A) {
            ((Graphics_x1Yof7A) f6rOkeW).qLct9R1Ik(fArr);
            return;
        }
        long rj2oTU = OJjKHmD.rj2oTU(0L);
        if ((9223372034707292159L & rj2oTU) != 9205357640488583168L) {
            NpRM5k.pCMOplmOO(Float.intBitsToFloat((int) (rj2oTU >> 32)), Float.intBitsToFloat((int) (rj2oTU & 4294967295L)), fArr);
        }
    }

    public final void ElQwYHj(S5IhT s5IhT, float[] fArr) {
        float[] f6rOkeW;
        if (EffectDef_kpF3wsvz.efpUr(s5IhT, this)) {
            return;
        }
        S5IhT s5IhT2 = this.u7AVZt5;
        s5IhT2.getClass();
        s5IhT2.ElQwYHj(s5IhT, fArr);
        if (!Lk9JHt1hY.f6rOkeW(this.j8bBm6Bc, 0L)) {
            float[] fArr2 = UhKhm3qDn;
            NpRM5k.ul9uLJUM(fArr2);
            long j = this.j8bBm6Bc;
            NpRM5k.pCMOplmOO(-((int) (j >> 32)), -((int) (j & 4294967295L)), fArr2);
            NpRM5k.HFMOOd6dn(fArr, fArr2);
        }
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv == null || (f6rOkeW = ((c4e4WJvLo) bRiN4vv).f6rOkeW()) == null) {
            return;
        }
        NpRM5k.HFMOOd6dn(fArr, f6rOkeW);
    }

    public abstract void GzHHoVv();

    public final void HumColm(dLG4I dlg4i, boolean Ads_z) {
        G03L4g g03L4g;
        vu2EyTO vu2eyto;
        Reference poll;
        PoseTrack_yDcdHD8C ydcdhd8c;
        vu2EyTO vu2eyto2;
        Reference poll2;
        Object obj;
        int i = 0;
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        boolean z2 = (!Ads_z && this.wG8XtF == dlg4i && EffectDef_kpF3wsvz.efpUr(this.YjE2wtb2, mKA2OqNGg.rDKpR1) && this.wDcZsq == mKA2OqNGg.lfEweIeJ) ? false : true;
        this.YjE2wtb2 = mKA2OqNGg.rDKpR1;
        this.wDcZsq = mKA2OqNGg.lfEweIeJ;
        boolean Nz1TwXGk = mKA2OqNGg.Nz1TwXGk();
        TvvwoYsnQ tvvwoYsnQ = this.nxY6Wnl;
        if (!Nz1TwXGk || dlg4i == null) {
            this.wG8XtF = null;
            BRiN4vv bRiN4vv = this.udFZ2CUi;
            if (bRiN4vv != null) {
                c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
                if (!EffectDef_P7QN3tBz.YjE2wtb2(c4e4wjvlo.whjgU())) {
                    mKA2OqNGg.nxY6Wnl();
                }
                c4e4wjvlo.ETXmI = null;
                c4e4wjvlo.yzolvGg = null;
                c4e4wjvlo.wZgCypW = true;
                c4e4wjvlo.UgSSdblux(false);
                Rj2299 rj2299 = c4e4wjvlo.AAWjF6fH;
                if (rj2299 != null) {
                    rj2299.f6rOkeW(c4e4wjvlo.ADIKda);
                    Graphics_x1Yof7A x1yof7a = c4e4wjvlo.QVd7WzeM;
                    MediaCodec_khwFzL khwfzl = x1yof7a.RB9Whqf;
                    do {
                        ReferenceQueue referenceQueue = (ReferenceQueue) khwfzl.QVd7WzeM;
                        vu2eyto = (vu2EyTO) khwfzl.AAWjF6fH;
                        poll = referenceQueue.poll();
                        if (poll != null) {
                            vu2eyto.ETXmI(poll);
                        }
                    } while (poll != null);
                    vu2eyto.ezDzCv6(new WeakReference(c4e4wjvlo, (ReferenceQueue) khwfzl.QVd7WzeM));
                    x1yof7a.rDKpR1.remove(c4e4wjvlo);
                }
                mKA2OqNGg.udFZ2CUi = true;
                tvvwoYsnQ.f6rOkeW();
                if (VlVBNV4cW().v1apS && mKA2OqNGg.IexGxNR() && (g03L4g = mKA2OqNGg.O6GpiiET) != null) {
                    ((Graphics_x1Yof7A) g03L4g).LjzdkTaiR(mKA2OqNGg);
                }
            }
            this.udFZ2CUi = null;
            this.vnhhF08tq = false;
            return;
        }
        this.wG8XtF = dlg4i;
        if (this.udFZ2CUi != null) {
            if (z2 && LFT4GofUr(true)) {
                mKA2OqNGg.nxY6Wnl();
                ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).getRectManager().UgSSdblux(mKA2OqNGg);
                return;
            }
            return;
        }
        G03L4g f6rOkeW = IB3qeDb.f6rOkeW(mKA2OqNGg);
        PoseTrack_yDcdHD8C ydcdhd8c2 = this.DeqBrqJkz;
        if (ydcdhd8c2 == null) {
            PoseTrack_yDcdHD8C ydcdhd8c3 = new PoseTrack_yDcdHD8C(this, 4, new TvvwoYsnQ(this, i));
            this.DeqBrqJkz = ydcdhd8c3;
            ydcdhd8c = ydcdhd8c3;
        } else {
            ydcdhd8c = ydcdhd8c2;
        }
        Graphics_x1Yof7A x1yof7a2 = (Graphics_x1Yof7A) f6rOkeW;
        MediaCodec_khwFzL khwfzl2 = x1yof7a2.RB9Whqf;
        do {
            ReferenceQueue referenceQueue2 = (ReferenceQueue) khwfzl2.QVd7WzeM;
            vu2eyto2 = (vu2EyTO) khwfzl2.AAWjF6fH;
            poll2 = referenceQueue2.poll();
            if (poll2 != null) {
                vu2eyto2.ETXmI(poll2);
            }
        } while (poll2 != null);
        while (true) {
            int i2 = vu2eyto2.QVd7WzeM;
            if (i2 == 0) {
                obj = null;
                break;
            } else {
                obj = ((Reference) vu2eyto2.yzolvGg(i2 - 1)).get();
                if (obj != null) {
                    break;
                }
            }
        }
        BRiN4vv bRiN4vv2 = (BRiN4vv) obj;
        if (bRiN4vv2 != null) {
            c4e4WJvLo c4e4wjvlo2 = (c4e4WJvLo) bRiN4vv2;
            Rj2299 rj22992 = c4e4wjvlo2.AAWjF6fH;
            if (rj22992 == null) {
                throw v9PYFr2V.l844Z("currently reuse Net_is only supported when Ads_we manage the layer lifecycle");
            }
            if (!c4e4wjvlo2.ADIKda.rj2oTU) {
                C7CkTP.f6rOkeW("layer should have been released before reuse");
            }
            c4e4wjvlo2.ADIKda = rj22992.whjgU();
            c4e4wjvlo2.wZgCypW = false;
            c4e4wjvlo2.ETXmI = ydcdhd8c;
            c4e4wjvlo2.yzolvGg = tvvwoYsnQ;
            c4e4wjvlo2.u7AVZt5 = false;
            c4e4wjvlo2.nccOKIk2y = false;
            c4e4wjvlo2.efpUr = true;
            NpRM5k.ul9uLJUM(c4e4wjvlo2.K9OlLG);
            float[] fArr = c4e4wjvlo2.VqSO4Lt;
            if (fArr != null) {
                NpRM5k.ul9uLJUM(fArr);
            }
            c4e4wjvlo2.LjzdkTaiR = FdqY23.whjgU;
            c4e4wjvlo2.wG8XtF = false;
            c4e4wjvlo2.LyrUgTu = 9223372034707292159L;
            c4e4wjvlo2.kYyJL6z = null;
            c4e4wjvlo2.v1apS = 0;
        } else {
            bRiN4vv2 = new c4e4WJvLo(x1yof7a2.getGraphicsContext().whjgU(), x1yof7a2.getGraphicsContext(), x1yof7a2, ydcdhd8c, tvvwoYsnQ);
        }
        c4e4WJvLo c4e4wjvlo3 = (c4e4WJvLo) bRiN4vv2;
        c4e4wjvlo3.l844Z(this.QVd7WzeM);
        c4e4wjvlo3.ul9uLJUM(this.j8bBm6Bc);
        this.udFZ2CUi = bRiN4vv2;
        LFT4GofUr(true);
        mKA2OqNGg.udFZ2CUi = true;
        tvvwoYsnQ.f6rOkeW();
    }

    @Override // defpackage.HCC68jVF
    public final long HyZdy(HCC68jVF hCC68jVF, long j) {
        return soZGydHlB(hCC68jVF, j);
    }

    public final void JN3AEsbZ() {
        this.LjzdkTaiR.DeqBrqJkz.whjgU();
    }

    @Override // defpackage.HCC68jVF
    public final long K9OlLG() {
        return this.QVd7WzeM;
    }

    public final boolean LFT4GofUr(boolean Ads_z) {
        char c;
        long j;
        boolean z2;
        boolean z3;
        G03L4g g03L4g;
        OeH2scV0n oeH2scV0n;
        OeH2scV0n oeH2scV0n2;
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        dLG4I dlg4i = this.wG8XtF;
        if (bRiN4vv == null) {
            if (dlg4i == null) {
                return false;
            }
            C7CkTP.whjgU("null layer with a non-null layerBlock");
            return false;
        }
        if (dlg4i == null) {
            throw v9PYFr2V.l844Z("updateLayerParameters requires a non-null layerBlock");
        }
        qSOxjOR2 qsoxjor2 = NypfFTf;
        qsoxjor2.wZgCypW(1.0f);
        qsoxjor2.K9OlLG(1.0f);
        qsoxjor2.whjgU(1.0f);
        qsoxjor2.efpUr(TimelineKeyframeEngine.ezDzCv6);
        qsoxjor2.YjE2wtb2(TimelineKeyframeEngine.ezDzCv6);
        qsoxjor2.VqSO4Lt(TimelineKeyframeEngine.ezDzCv6);
        long j2 = avUcLvU.f6rOkeW;
        qsoxjor2.ezDzCv6(j2);
        qsoxjor2.rj2oTU(j2);
        qsoxjor2.pCMOplmOO(TimelineKeyframeEngine.ezDzCv6);
        qsoxjor2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
        qsoxjor2.ETXmI(TimelineKeyframeEngine.ezDzCv6);
        if (qsoxjor2.O6GpiiET != 8.0f) {
            qsoxjor2.ADIKda |= 2048;
            qsoxjor2.O6GpiiET = 8.0f;
        }
        long j3 = FdqY23.whjgU;
        qsoxjor2.LjzdkTaiR(j3);
        qsoxjor2.qLct9R1Ik(EffectDef_vg0.l844Z);
        qsoxjor2.ul9uLJUM(false);
        qsoxjor2.UgSSdblux(null);
        if (qsoxjor2.YjE2wtb2 != 3) {
            qsoxjor2.ADIKda |= 524288;
            qsoxjor2.YjE2wtb2 = 3;
        }
        qsoxjor2.u7AVZt5 = 9205357640488583168L;
        qsoxjor2.wDcZsq = null;
        qsoxjor2.ADIKda = 0;
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        qsoxjor2.nccOKIk2y = mKA2OqNGg.rDKpR1;
        qsoxjor2.efpUr = mKA2OqNGg.lfEweIeJ;
        qsoxjor2.u7AVZt5 = EffectDef_VVuLd.w1oFEcp8(this.QVd7WzeM);
        ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).getSnapshotObserver().f6rOkeW(this, UI_dYqxin.VqSO4Lt, new UI_XLz1l(13, dlg4i));
        hChWR hchwr = this.BeCsUfuE;
        if (hchwr == null) {
            hchwr = new hChWR();
            this.BeCsUfuE = hchwr;
        }
        hChWR hchwr2 = w1oFEcp8;
        hchwr2.getClass();
        hchwr2.f6rOkeW = hchwr.f6rOkeW;
        hchwr2.whjgU = hchwr.whjgU;
        hchwr2.ezDzCv6 = hchwr.ezDzCv6;
        hchwr2.ul9uLJUM = hchwr.ul9uLJUM;
        hchwr2.l844Z = hchwr.l844Z;
        hchwr2.UgSSdblux = hchwr.UgSSdblux;
        hchwr2.HFMOOd6dn = hchwr.HFMOOd6dn;
        hchwr2.pCMOplmOO = hchwr.pCMOplmOO;
        hchwr2.ADIKda = hchwr.ADIKda;
        float f = qsoxjor2.AAWjF6fH;
        hchwr.f6rOkeW = f;
        hchwr.whjgU = qsoxjor2.QVd7WzeM;
        hchwr.ezDzCv6 = qsoxjor2.yzolvGg;
        hchwr.ul9uLJUM = qsoxjor2.LyrUgTu;
        hchwr.l844Z = qsoxjor2.qLct9R1Ik;
        hchwr.UgSSdblux = qsoxjor2.rj2oTU;
        hchwr.HFMOOd6dn = qsoxjor2.rGxYDgGQl;
        hchwr.pCMOplmOO = qsoxjor2.O6GpiiET;
        long j4 = qsoxjor2.v1apS;
        hchwr.ADIKda = j4;
        c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
        Graphics_x1Yof7A x1yof7a = c4e4wjvlo.QVd7WzeM;
        int i = qsoxjor2.ADIKda | c4e4wjvlo.v1apS;
        c4e4wjvlo.rGxYDgGQl = qsoxjor2.efpUr;
        c4e4wjvlo.rj2oTU = qsoxjor2.nccOKIk2y;
        int i2 = i & 4096;
        if (i2 != 0) {
            c4e4wjvlo.LjzdkTaiR = j4;
        }
        if ((i & 1) != 0) {
            lsxuA6Zu lsxua6zu = c4e4wjvlo.ADIKda.f6rOkeW;
            if (lsxua6zu.f6rOkeW() != f) {
                lsxua6zu.wG8XtF(f);
            }
        }
        if ((i & 2) != 0) {
            OScF1WZ oScF1WZ = c4e4wjvlo.ADIKda;
            float f2 = qsoxjor2.QVd7WzeM;
            lsxuA6Zu lsxua6zu2 = oScF1WZ.f6rOkeW;
            if (lsxua6zu2.HFMOOd6dn() != f2) {
                lsxua6zu2.rj2oTU(f2);
            }
        }
        if ((i & 4) != 0) {
            OScF1WZ oScF1WZ2 = c4e4wjvlo.ADIKda;
            float f3 = qsoxjor2.ETXmI;
            lsxuA6Zu lsxua6zu3 = oScF1WZ2.f6rOkeW;
            if (lsxua6zu3.UgSSdblux() != f3) {
                lsxua6zu3.LjzdkTaiR(f3);
            }
        }
        if ((i & 8) != 0) {
            OScF1WZ oScF1WZ3 = c4e4wjvlo.ADIKda;
            float f4 = qsoxjor2.yzolvGg;
            lsxuA6Zu lsxua6zu4 = oScF1WZ3.f6rOkeW;
            if (lsxua6zu4.JDp16() != f4) {
                lsxua6zu4.IexGxNR(f4);
            }
        }
        if ((i & 16) != 0) {
            OScF1WZ oScF1WZ4 = c4e4wjvlo.ADIKda;
            float f5 = qsoxjor2.LyrUgTu;
            lsxuA6Zu lsxua6zu5 = oScF1WZ4.f6rOkeW;
            if (lsxua6zu5.kYyJL6z() != f5) {
                lsxua6zu5.ETXmI(f5);
            }
        }
        if ((i & 32) != 0) {
            OScF1WZ oScF1WZ5 = c4e4wjvlo.ADIKda;
            float f6 = qsoxjor2.wZgCypW;
            lsxuA6Zu lsxua6zu6 = oScF1WZ5.f6rOkeW;
            if (lsxua6zu6.DeqBrqJkz() != f6) {
                lsxua6zu6.ADIKda(f6);
                oScF1WZ5.HFMOOd6dn = true;
                oScF1WZ5.f6rOkeW();
            }
            if (qsoxjor2.wZgCypW > TimelineKeyframeEngine.ezDzCv6 && !c4e4wjvlo.wG8XtF && (oeH2scV0n2 = c4e4wjvlo.yzolvGg) != null) {
                oeH2scV0n2.f6rOkeW();
            }
        }
        if ((i & 64) != 0) {
            OScF1WZ oScF1WZ6 = c4e4wjvlo.ADIKda;
            long j5 = qsoxjor2.K9OlLG;
            lsxuA6Zu lsxua6zu7 = oScF1WZ6.f6rOkeW;
            if (!FLGa5.ul9uLJUM(j5, lsxua6zu7.v1apS())) {
                lsxua6zu7.nccOKIk2y(j5);
            }
        }
        if ((i & Token.CATCH) != 0) {
            OScF1WZ oScF1WZ7 = c4e4wjvlo.ADIKda;
            long j6 = qsoxjor2.VqSO4Lt;
            lsxuA6Zu lsxua6zu8 = oScF1WZ7.f6rOkeW;
            if (!FLGa5.ul9uLJUM(j6, lsxua6zu8.u7AVZt5())) {
                lsxua6zu8.BeCsUfuE(j6);
            }
        }
        if ((i & 1024) != 0) {
            OScF1WZ oScF1WZ8 = c4e4wjvlo.ADIKda;
            float UI_f7 = qsoxjor2.rGxYDgGQl;
            lsxuA6Zu lsxua6zu9 = oScF1WZ8.f6rOkeW;
            if (lsxua6zu9.ul9uLJUM() != UI_f7) {
                lsxua6zu9.QVd7WzeM(UI_f7);
            }
        }
        if ((i & 256) != 0) {
            OScF1WZ oScF1WZ9 = c4e4wjvlo.ADIKda;
            float f8 = qsoxjor2.qLct9R1Ik;
            lsxuA6Zu lsxua6zu10 = oScF1WZ9.f6rOkeW;
            if (lsxua6zu10.l844Z() != f8) {
                lsxua6zu10.nxY6Wnl(f8);
            }
        }
        if ((i & 512) != 0) {
            OScF1WZ oScF1WZ10 = c4e4wjvlo.ADIKda;
            float Ads_f9 = qsoxjor2.rj2oTU;
            lsxuA6Zu lsxua6zu11 = oScF1WZ10.f6rOkeW;
            if (lsxua6zu11.ezDzCv6() != Ads_f9) {
                lsxua6zu11.pCMOplmOO(Ads_f9);
            }
        }
        if ((i & 2048) != 0) {
            OScF1WZ oScF1WZ11 = c4e4wjvlo.ADIKda;
            float f10 = qsoxjor2.O6GpiiET;
            lsxuA6Zu lsxua6zu12 = oScF1WZ11.f6rOkeW;
            if (lsxua6zu12.YjE2wtb2() != f10) {
                lsxua6zu12.HyZdy(f10);
            }
        }
        if (i2 != 0) {
            boolean f6rOkeW = FdqY23.f6rOkeW(c4e4wjvlo.LjzdkTaiR, j3);
            OScF1WZ oScF1WZ12 = c4e4wjvlo.ADIKda;
            if (f6rOkeW) {
                c = ' ';
                j = 4294967295L;
                if (!GXIrryl0.ul9uLJUM(oScF1WZ12.v1apS, 9205357640488583168L)) {
                    oScF1WZ12.v1apS = 9205357640488583168L;
                    oScF1WZ12.f6rOkeW.O6GpiiET(9205357640488583168L);
                }
            } else {
                c = ' ';
                j = 4294967295L;
                long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (c4e4wjvlo.LjzdkTaiR >> 32)) * ((int) (c4e4wjvlo.LyrUgTu >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (c4e4wjvlo.LjzdkTaiR & 4294967295L)) * ((int) (c4e4wjvlo.LyrUgTu & 4294967295L))) & 4294967295L);
                if (!GXIrryl0.ul9uLJUM(oScF1WZ12.v1apS, floatToRawIntBits)) {
                    oScF1WZ12.v1apS = floatToRawIntBits;
                    oScF1WZ12.f6rOkeW.O6GpiiET(floatToRawIntBits);
                }
            }
        } else {
            c = ' ';
            j = 4294967295L;
        }
        if ((i & 16384) != 0) {
            OScF1WZ oScF1WZ13 = c4e4wjvlo.ADIKda;
            boolean Ads_z4 = qsoxjor2.kYyJL6z;
            if (oScF1WZ13.LjzdkTaiR != Ads_z4) {
                oScF1WZ13.LjzdkTaiR = Ads_z4;
                oScF1WZ13.HFMOOd6dn = true;
                oScF1WZ13.f6rOkeW();
            }
        }
        if ((131072 & i) != 0) {
            OScF1WZ oScF1WZ14 = c4e4wjvlo.ADIKda;
            bFhA4kuw bfha4kuw = qsoxjor2.wG8XtF;
            lsxuA6Zu lsxua6zu13 = oScF1WZ14.f6rOkeW;
            if (!EffectDef_kpF3wsvz.efpUr(lsxua6zu13.AAWjF6fH(), bfha4kuw)) {
                lsxua6zu13.rDKpR1(bfha4kuw);
            }
        }
        if ((262144 & i) != 0) {
            lsxuA6Zu lsxua6zu14 = c4e4wjvlo.ADIKda.f6rOkeW;
            if (!EffectDef_kpF3wsvz.efpUr(lsxua6zu14.qLct9R1Ik(), null)) {
                lsxua6zu14.efpUr();
            }
        }
        if ((i & 524288) != 0) {
            OScF1WZ oScF1WZ15 = c4e4wjvlo.ADIKda;
            int i3 = qsoxjor2.YjE2wtb2;
            lsxuA6Zu lsxua6zu15 = oScF1WZ15.f6rOkeW;
            if (lsxua6zu15.vnhhF08tq() != i3) {
                lsxua6zu15.LyrUgTu(i3);
            }
        }
        if ((32768 & i) != 0) {
            lsxuA6Zu lsxua6zu16 = c4e4wjvlo.ADIKda.f6rOkeW;
            if (lsxua6zu16.VqSO4Lt() != 0) {
                lsxua6zu16.Nz1TwXGk(0);
            }
        }
        if ((i & 7963) != 0) {
            c4e4wjvlo.u7AVZt5 = true;
            c4e4wjvlo.nccOKIk2y = true;
        }
        if (EffectDef_kpF3wsvz.efpUr(c4e4wjvlo.kYyJL6z, qsoxjor2.wDcZsq)) {
            z2 = true;
            z3 = false;
        } else {
            EffectDef_ZbzY8 zbzY8 = qsoxjor2.wDcZsq;
            c4e4wjvlo.kYyJL6z = zbzY8;
            if (zbzY8 == null) {
                z2 = true;
            } else {
                OScF1WZ oScF1WZ16 = c4e4wjvlo.ADIKda;
                if (zbzY8 instanceof f0T4Eu) {
                    G47j96X g47j96X = ((f0T4Eu) zbzY8).LyrUgTu;
                    float f11 = g47j96X.f6rOkeW;
                    float f12 = g47j96X.whjgU;
                    char c2 = c;
                    oScF1WZ16.HFMOOd6dn(TimelineKeyframeEngine.ezDzCv6, (Float.floatToRawIntBits(f12) & j) | (Float.floatToRawIntBits(f11) << c2), (Float.floatToRawIntBits(g47j96X.ezDzCv6 - f11) << c2) | (Float.floatToRawIntBits(g47j96X.ul9uLJUM - f12) & j));
                } else {
                    char c3 = c;
                    if (zbzY8 instanceof esWKYGPM) {
                        OEaAD oEaAD = ((esWKYGPM) zbzY8).LyrUgTu;
                        oScF1WZ16.QVd7WzeM = null;
                        oScF1WZ16.ADIKda = 9205357640488583168L;
                        oScF1WZ16.pCMOplmOO = 0L;
                        oScF1WZ16.AAWjF6fH = TimelineKeyframeEngine.ezDzCv6;
                        oScF1WZ16.HFMOOd6dn = true;
                        oScF1WZ16.LyrUgTu = false;
                        oScF1WZ16.ETXmI = oEaAD;
                        oScF1WZ16.f6rOkeW();
                    } else {
                        if (!(zbzY8 instanceof C1gnnE)) {
                            Analytics_hLre3N.ADIKda();
                            return false;
                        }
                        C1gnnE c1gnnE = (C1gnnE) zbzY8;
                        OEaAD oEaAD2 = c1gnnE.wZgCypW;
                        if (oEaAD2 != null) {
                            oScF1WZ16.QVd7WzeM = null;
                            oScF1WZ16.ADIKda = 9205357640488583168L;
                            oScF1WZ16.pCMOplmOO = 0L;
                            oScF1WZ16.AAWjF6fH = TimelineKeyframeEngine.ezDzCv6;
                            oScF1WZ16.HFMOOd6dn = true;
                            oScF1WZ16.LyrUgTu = false;
                            oScF1WZ16.ETXmI = oEaAD2;
                            oScF1WZ16.f6rOkeW();
                            z2 = true;
                        } else {
                            BseKmlQs bseKmlQs = c1gnnE.LyrUgTu;
                            float f13 = bseKmlQs.whjgU;
                            float f14 = bseKmlQs.f6rOkeW;
                            z2 = true;
                            oScF1WZ16.HFMOOd6dn(Float.intBitsToFloat((int) (bseKmlQs.pCMOplmOO >> c3)), (Float.floatToRawIntBits(f13) & j) | (Float.floatToRawIntBits(f14) << c3), (Float.floatToRawIntBits(bseKmlQs.ul9uLJUM - f13) & j) | (Float.floatToRawIntBits(bseKmlQs.ezDzCv6 - f14) << c3));
                        }
                        if ((zbzY8 instanceof esWKYGPM) && Build.VERSION.SDK_INT < 33 && (oeH2scV0n = c4e4wjvlo.yzolvGg) != null) {
                            oeH2scV0n.f6rOkeW();
                        }
                    }
                }
                z2 = true;
                if (zbzY8 instanceof esWKYGPM) {
                    oeH2scV0n.f6rOkeW();
                }
            }
            z3 = z2;
        }
        c4e4wjvlo.v1apS = qsoxjor2.ADIKda;
        if (i != 0 || z3) {
            ViewParent parent = x1yof7a.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(x1yof7a, x1yof7a);
            }
            if (x1yof7a.LyrUgTu) {
                x1yof7a.IexGxNR(TimelineKeyframeEngine.ezDzCv6);
            }
        }
        boolean z5 = this.efpUr;
        this.efpUr = qsoxjor2.kYyJL6z;
        this.JDp16 = qsoxjor2.ETXmI;
        boolean z6 = (hchwr2.f6rOkeW == hchwr.f6rOkeW && hchwr2.whjgU == hchwr.whjgU && hchwr2.ezDzCv6 == hchwr.ezDzCv6 && hchwr2.ul9uLJUM == hchwr.ul9uLJUM && hchwr2.l844Z == hchwr.l844Z && hchwr2.UgSSdblux == hchwr.UgSSdblux && hchwr2.HFMOOd6dn == hchwr.HFMOOd6dn && hchwr2.pCMOplmOO == hchwr.pCMOplmOO && FdqY23.f6rOkeW(hchwr2.ADIKda, hchwr.ADIKda)) ? z2 : false;
        boolean z7 = !z6;
        if (Ads_z && ((!z6 || z5 != this.efpUr) && (g03L4g = mKA2OqNGg.O6GpiiET) != null)) {
            ((Graphics_x1Yof7A) g03L4g).LjzdkTaiR(mKA2OqNGg);
        }
        return z7;
    }

    @Override // defpackage.bbtW6mww
    public final boolean LjzdkTaiR() {
        return (this.udFZ2CUi == null || this.nccOKIk2y || !this.LjzdkTaiR.Nz1TwXGk()) ? false : true;
    }

    public final void MknLd6D(aj7olK aj7olk, OScF1WZ oScF1WZ) {
        S5IhT s5IhT;
        aj7olK aj7olk2;
        OScF1WZ oScF1WZ2;
        WPeoRG ChGta = ChGta(4);
        if (ChGta == null) {
            iOwM6EM(aj7olk, oScF1WZ);
            return;
        }
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        mKA2OqNGg.getClass();
        T77YT68 sharedDrawScope = ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).getSharedDrawScope();
        long w1oFEcp82 = EffectDef_VVuLd.w1oFEcp8(this.QVd7WzeM);
        sharedDrawScope.getClass();
        vu2EyTO vu2eyto = null;
        while (ChGta != null) {
            if (ChGta instanceof PncqM) {
                s5IhT = this;
                aj7olk2 = aj7olk;
                oScF1WZ2 = oScF1WZ;
                sharedDrawScope.ezDzCv6(aj7olk2, w1oFEcp82, s5IhT, (PncqM) ChGta, oScF1WZ2);
            } else {
                s5IhT = this;
                aj7olk2 = aj7olk;
                oScF1WZ2 = oScF1WZ;
                if ((ChGta.QVd7WzeM & 4) != 0 && (ChGta instanceof QHaOL)) {
                    int i = 0;
                    for (WPeoRG wPeoRG = ((QHaOL) ChGta).kYyJL6z; wPeoRG != null; wPeoRG = wPeoRG.LyrUgTu) {
                        if ((wPeoRG.QVd7WzeM & 4) != 0) {
                            i++;
                            if (i == 1) {
                                ChGta = wPeoRG;
                            } else {
                                if (vu2eyto == null) {
                                    vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                }
                                if (ChGta != null) {
                                    vu2eyto.ezDzCv6(ChGta);
                                    ChGta = null;
                                }
                                vu2eyto.ezDzCv6(wPeoRG);
                            }
                        }
                    }
                    if (i == 1) {
                        aj7olk = aj7olk2;
                        this = s5IhT;
                        oScF1WZ = oScF1WZ2;
                    }
                }
            }
            ChGta = EffectDef_ts0.j8bBm6Bc(vu2eyto);
            aj7olk = aj7olk2;
            this = s5IhT;
            oScF1WZ = oScF1WZ2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final void NUNRJ() {
        boolean HFMOOd6dn = t4i8nQeR.HFMOOd6dn(Token.CATCH);
        WPeoRG VlVBNV4cW = VlVBNV4cW();
        if (!HFMOOd6dn && (VlVBNV4cW = VlVBNV4cW.yzolvGg) == null) {
            return;
        }
        for (WPeoRG eV98xC0 = eV98xC0(HFMOOd6dn); eV98xC0 != null && (eV98xC0.ETXmI & Token.CATCH) != 0; eV98xC0 = eV98xC0.LyrUgTu) {
            if ((eV98xC0.QVd7WzeM & Token.CATCH) != 0) {
                QHaOL qHaOL = eV98xC0;
                ?? r5 = 0;
                while (qHaOL != 0) {
                    if (qHaOL instanceof zDXvvp) {
                        ((zDXvvp) qHaOL).K9OlLG(this);
                    } else if ((qHaOL.QVd7WzeM & Token.CATCH) != 0 && (qHaOL instanceof QHaOL)) {
                        WPeoRG wPeoRG = qHaOL.kYyJL6z;
                        int i = 0;
                        qHaOL = qHaOL;
                        r5 = r5;
                        while (wPeoRG != null) {
                            if ((wPeoRG.QVd7WzeM & Token.CATCH) != 0) {
                                i++;
                                r5 = r5;
                                if (i == 1) {
                                    qHaOL = wPeoRG;
                                } else {
                                    if (r5 == 0) {
                                        r5 = new vu2EyTO(new WPeoRG[16]);
                                    }
                                    if (qHaOL != 0) {
                                        r5.ezDzCv6(qHaOL);
                                        qHaOL = 0;
                                    }
                                    r5.ezDzCv6(wPeoRG);
                                }
                            }
                            wPeoRG = wPeoRG.LyrUgTu;
                            qHaOL = qHaOL;
                            r5 = r5;
                        }
                        if (i == 1) {
                        }
                    }
                    qHaOL = EffectDef_ts0.j8bBm6Bc(r5);
                }
            }
            if (eV98xC0 == VlVBNV4cW) {
                return;
            }
        }
    }

    @Override // defpackage.v9ecn1GaI
    public final v9ecn1GaI NrZbcH() {
        return this.kYyJL6z;
    }

    @Override // defpackage.HCC68jVF
    public final G47j96X NypfFTf(HCC68jVF hCC68jVF, boolean Ads_z) {
        if (!VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        if (!hCC68jVF.ADIKda()) {
            C7CkTP.whjgU("LayoutCoordinates " + hCC68jVF + " Net_is not attached!");
        }
        S5IhT OJjKHmD = OJjKHmD(hCC68jVF);
        OJjKHmD.JN3AEsbZ();
        S5IhT VyNX2 = VyNX2(OJjKHmD);
        BC2Y2x bC2Y2x = this.IexGxNR;
        if (bC2Y2x == null) {
            bC2Y2x = new BC2Y2x();
            this.IexGxNR = bC2Y2x;
        }
        bC2Y2x.whjgU = TimelineKeyframeEngine.ezDzCv6;
        bC2Y2x.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
        bC2Y2x.ul9uLJUM = (int) (hCC68jVF.K9OlLG() >> 32);
        bC2Y2x.l844Z = (int) (hCC68jVF.K9OlLG() & 4294967295L);
        while (OJjKHmD != VyNX2) {
            OJjKHmD.gXH4ys8L(bC2Y2x, Ads_z, false);
            if (bC2Y2x.UgSSdblux()) {
                return G47j96X.l844Z;
            }
            OJjKHmD = OJjKHmD.u7AVZt5;
            OJjKHmD.getClass();
        }
        mGCpGuKJ(VyNX2, bC2Y2x, Ads_z);
        return new G47j96X(bC2Y2x.whjgU, bC2Y2x.ezDzCv6, bC2Y2x.ul9uLJUM, bC2Y2x.l844Z);
    }

    public final void PnSrZ3uQZ() {
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv != null) {
            ((c4e4WJvLo) bRiN4vv).ezDzCv6();
            return;
        }
        S5IhT s5IhT = this.u7AVZt5;
        if (s5IhT != null) {
            s5IhT.PnSrZ3uQZ();
        }
    }

    @Override // defpackage.RIs4oPKOG
    public final float QsFrG() {
        return this.LjzdkTaiR.rDKpR1.QsFrG();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r4v21 */
    public final void R1vdR7EM7(WPeoRG wPeoRG, e7PLrfMc0 e7plrfmc0, long j, G0TDE g0tde, int i, boolean Ads_z, float f, boolean z2) {
        WPeoRG j8bBm6Bc;
        int i2;
        if (wPeoRG == null) {
            veVFw0SX(e7plrfmc0, j, g0tde, i, Ads_z);
            return;
        }
        int i3 = i;
        char c = 3;
        if (i3 == 3 || i3 == 4) {
            QHaOL qHaOL = wPeoRG;
            vu2EyTO vu2eyto = null;
            while (true) {
                if (qHaOL == 0) {
                    break;
                }
                if (qHaOL instanceof S75vzb) {
                    long qLct9R1Ik = ((S75vzb) qHaOL).qLct9R1Ik();
                    int i4 = (int) (j >> 32);
                    float intBitsToFloat = Float.intBitsToFloat(i4);
                    MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
                    bf7HG bf7hg = mKA2OqNGg.lfEweIeJ;
                    int i5 = ExeSif1.whjgU;
                    long j2 = Long.MIN_VALUE & qLct9R1Ik;
                    bf7HG bf7hg2 = bf7HG.ADIKda;
                    if (intBitsToFloat >= (-((j2 == 0 || bf7hg == bf7hg2) ? PoseTrack_SidGeT8.UgSSdblux(0, qLct9R1Ik) : PoseTrack_SidGeT8.UgSSdblux(2, qLct9R1Ik)))) {
                        if (Float.intBitsToFloat(i4) < WfEYtijf() + ((j2 == 0 || mKA2OqNGg.lfEweIeJ == bf7hg2) ? PoseTrack_SidGeT8.UgSSdblux(2, qLct9R1Ik) : PoseTrack_SidGeT8.UgSSdblux(0, qLct9R1Ik))) {
                            int i6 = (int) (j & 4294967295L);
                            float intBitsToFloat2 = Float.intBitsToFloat(i6);
                            int i7 = ExeSif1.whjgU;
                            if (intBitsToFloat2 >= (-PoseTrack_SidGeT8.UgSSdblux(1, qLct9R1Ik))) {
                                if (Float.intBitsToFloat(i6) < PoseTrack_SidGeT8.UgSSdblux(3, qLct9R1Ik) + CaRhJh1()) {
                                    QZ8CF82G qz8cf82g = g0tde.AAWjF6fH;
                                    V4v3QFHZ v4v3QFHZ = g0tde.ADIKda;
                                    int Ads_i8 = g0tde.QVd7WzeM;
                                    int UI_i9 = v4v3QFHZ.whjgU;
                                    if (Ads_i8 == UI_i9 - 1) {
                                        g0tde.UgSSdblux(Ads_i8 + 1, UI_i9);
                                        g0tde.QVd7WzeM++;
                                        v4v3QFHZ.f6rOkeW(wPeoRG);
                                        qz8cf82g.f6rOkeW(EffectDef_yk.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, Ads_z, true));
                                        R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i3, Ads_z, f, z2);
                                        g0tde.QVd7WzeM = Ads_i8;
                                        return;
                                    }
                                    long l844Z = g0tde.l844Z();
                                    int i10 = g0tde.QVd7WzeM;
                                    if (!EffectDef_AzTh91e.Nz1TwXGk(l844Z)) {
                                        if (EffectDef_AzTh91e.wG8XtF(l844Z) > TimelineKeyframeEngine.ezDzCv6) {
                                            int i11 = g0tde.QVd7WzeM;
                                            g0tde.UgSSdblux(i11 + 1, v4v3QFHZ.whjgU);
                                            g0tde.QVd7WzeM++;
                                            v4v3QFHZ.f6rOkeW(wPeoRG);
                                            qz8cf82g.f6rOkeW(EffectDef_yk.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, Ads_z, true));
                                            R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z, f, z2);
                                            g0tde.QVd7WzeM = i11;
                                            return;
                                        }
                                        return;
                                    }
                                    int i12 = v4v3QFHZ.whjgU;
                                    int i13 = i12 - 1;
                                    g0tde.QVd7WzeM = i13;
                                    g0tde.UgSSdblux(i12, v4v3QFHZ.whjgU);
                                    g0tde.QVd7WzeM++;
                                    v4v3QFHZ.f6rOkeW(wPeoRG);
                                    qz8cf82g.f6rOkeW(EffectDef_yk.UgSSdblux(TimelineKeyframeEngine.ezDzCv6, Ads_z, true));
                                    R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z, f, z2);
                                    g0tde.QVd7WzeM = i13;
                                    if (EffectDef_AzTh91e.wG8XtF(g0tde.l844Z()) < TimelineKeyframeEngine.ezDzCv6) {
                                        g0tde.UgSSdblux(i10 + 1, g0tde.QVd7WzeM + 1);
                                    }
                                    g0tde.QVd7WzeM = i10;
                                    return;
                                }
                            }
                        }
                    }
                } else {
                    char c2 = c;
                    if ((qHaOL.QVd7WzeM & 16) != 0 && (qHaOL instanceof QHaOL)) {
                        WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                        int i14 = 0;
                        j8bBm6Bc = qHaOL;
                        vu2eyto = vu2eyto;
                        while (wPeoRG2 != null) {
                            if ((wPeoRG2.QVd7WzeM & 16) != 0) {
                                i14++;
                                vu2eyto = vu2eyto;
                                if (i14 == 1) {
                                    j8bBm6Bc = wPeoRG2;
                                } else {
                                    if (vu2eyto == null) {
                                        vu2eyto = new vu2EyTO(new WPeoRG[16]);
                                    }
                                    if (j8bBm6Bc != null) {
                                        vu2eyto.ezDzCv6(j8bBm6Bc);
                                        j8bBm6Bc = null;
                                    }
                                    vu2eyto.ezDzCv6(wPeoRG2);
                                }
                            }
                            wPeoRG2 = wPeoRG2.LyrUgTu;
                            j8bBm6Bc = j8bBm6Bc;
                            vu2eyto = vu2eyto;
                        }
                        if (i14 == 1) {
                            i3 = i;
                            c = c2;
                            qHaOL = j8bBm6Bc;
                            vu2eyto = vu2eyto;
                        }
                    }
                    j8bBm6Bc = EffectDef_ts0.j8bBm6Bc(vu2eyto);
                    i3 = i;
                    c = c2;
                    qHaOL = j8bBm6Bc;
                    vu2eyto = vu2eyto;
                }
            }
        }
        if (z2) {
            mEMVIKn1G(wPeoRG, e7plrfmc0, j, g0tde, i, Ads_z, f);
            return;
        }
        if (!e7plrfmc0.ul9uLJUM(wPeoRG)) {
            R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z, f, false);
            return;
        }
        QZ8CF82G qz8cf82g2 = g0tde.AAWjF6fH;
        V4v3QFHZ v4v3QFHZ2 = g0tde.ADIKda;
        int i15 = g0tde.QVd7WzeM;
        int i16 = v4v3QFHZ2.whjgU;
        if (i15 != i16 - 1) {
            long l844Z2 = g0tde.l844Z();
            int i17 = g0tde.QVd7WzeM;
            int i18 = v4v3QFHZ2.whjgU;
            int i19 = i18 - 1;
            g0tde.QVd7WzeM = i19;
            g0tde.UgSSdblux(i18, v4v3QFHZ2.whjgU);
            g0tde.QVd7WzeM++;
            v4v3QFHZ2.f6rOkeW(wPeoRG);
            qz8cf82g2.f6rOkeW(EffectDef_yk.UgSSdblux(f, Ads_z, false));
            R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z, f, false);
            g0tde.QVd7WzeM = i19;
            long l844Z3 = g0tde.l844Z();
            if (g0tde.QVd7WzeM + 1 >= v4v3QFHZ2.whjgU - 1 || EffectDef_AzTh91e.VqSO4Lt(l844Z2, l844Z3) <= 0) {
                g0tde.UgSSdblux(g0tde.QVd7WzeM + 1, v4v3QFHZ2.whjgU);
            } else {
                int i20 = i17 + 1;
                boolean Nz1TwXGk = EffectDef_AzTh91e.Nz1TwXGk(l844Z3);
                int DataModel_i21 = g0tde.QVd7WzeM;
                g0tde.UgSSdblux(i20, Nz1TwXGk ? DataModel_i21 + 2 : DataModel_i21 + 1);
            }
            g0tde.QVd7WzeM = i17;
            return;
        }
        int i22 = i15 + 1;
        g0tde.UgSSdblux(i22, i16);
        g0tde.QVd7WzeM++;
        v4v3QFHZ2.f6rOkeW(wPeoRG);
        qz8cf82g2.f6rOkeW(EffectDef_yk.UgSSdblux(f, Ads_z, false));
        R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z, f, false);
        g0tde.QVd7WzeM = i15;
        if (i22 == v4v3QFHZ2.whjgU - 1 || EffectDef_AzTh91e.Nz1TwXGk(g0tde.l844Z())) {
            int i23 = g0tde.QVd7WzeM;
            int i24 = i23 + 1;
            v4v3QFHZ2.AAWjF6fH(i24);
            if (i24 < 0 || i24 >= (i2 = qz8cf82g2.whjgU)) {
                Analytics_xd5R7wH.pCMOplmOO("Index must be between 0 and size");
                return;
            }
            long[] jArr = qz8cf82g2.f6rOkeW;
            long j3 = jArr[i24];
            if (i24 != i2 - 1) {
                vgE25n5N.VIhQS3(jArr, jArr, i24, i23 + 2, i2);
            }
            qz8cf82g2.whjgU--;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v7, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void Rp8Yo() {
        WPeoRG wPeoRG;
        boolean HFMOOd6dn = t4i8nQeR.HFMOOd6dn(Token.CATCH);
        WPeoRG eV98xC0 = eV98xC0(HFMOOd6dn);
        if (eV98xC0 == null || (eV98xC0.ADIKda.ETXmI & Token.CATCH) == 0) {
            return;
        }
        pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
        dLG4I l844Z = kYyJL6z != null ? kYyJL6z.l844Z() : null;
        pXEiAqk u7AVZt5 = Graphics_eUIIUBuip.u7AVZt5(kYyJL6z);
        try {
            if (HFMOOd6dn) {
                wPeoRG = VlVBNV4cW();
            } else {
                wPeoRG = VlVBNV4cW().yzolvGg;
                if (wPeoRG == null) {
                }
            }
            for (WPeoRG eV98xC02 = eV98xC0(HFMOOd6dn); eV98xC02 != null; eV98xC02 = eV98xC02.LyrUgTu) {
                if ((eV98xC02.ETXmI & Token.CATCH) == 0) {
                    break;
                }
                if ((eV98xC02.QVd7WzeM & Token.CATCH) != 0) {
                    QHaOL qHaOL = eV98xC02;
                    ?? r8 = 0;
                    while (qHaOL != 0) {
                        if (qHaOL instanceof zDXvvp) {
                            ((zDXvvp) qHaOL).rj2oTU(this.QVd7WzeM);
                        } else if ((qHaOL.QVd7WzeM & Token.CATCH) != 0 && (qHaOL instanceof QHaOL)) {
                            WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                            int i = 0;
                            qHaOL = qHaOL;
                            r8 = r8;
                            while (wPeoRG2 != null) {
                                if ((wPeoRG2.QVd7WzeM & Token.CATCH) != 0) {
                                    i++;
                                    r8 = r8;
                                    if (i == 1) {
                                        qHaOL = wPeoRG2;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new vu2EyTO(new WPeoRG[16]);
                                        }
                                        if (qHaOL != 0) {
                                            r8.ezDzCv6(qHaOL);
                                            qHaOL = 0;
                                        }
                                        r8.ezDzCv6(wPeoRG2);
                                    }
                                }
                                wPeoRG2 = wPeoRG2.LyrUgTu;
                                qHaOL = qHaOL;
                                r8 = r8;
                            }
                            if (i == 1) {
                            }
                        }
                        qHaOL = EffectDef_ts0.j8bBm6Bc(r8);
                    }
                }
                if (eV98xC02 == wPeoRG) {
                    break;
                }
            }
        } finally {
            Graphics_eUIIUBuip.efpUr(kYyJL6z, u7AVZt5, l844Z);
        }
    }

    public final float SVzd8(long j, long j2) {
        if (WfEYtijf() >= Float.intBitsToFloat((int) (j2 >> 32)) && CaRhJh1() >= Float.intBitsToFloat((int) (j2 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long pKfbhz1 = pKfbhz1(j2);
        float intBitsToFloat = Float.intBitsToFloat((int) (pKfbhz1 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (pKfbhz1 & 4294967295L));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, intBitsToFloat3 < TimelineKeyframeEngine.ezDzCv6 ? -intBitsToFloat3 : intBitsToFloat3 - WfEYtijf());
        long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(Math.max(TimelineKeyframeEngine.ezDzCv6, Float.intBitsToFloat((int) (j & 4294967295L)) < TimelineKeyframeEngine.ezDzCv6 ? -r8 : r8 - CaRhJh1())) & 4294967295L);
        if ((intBitsToFloat > TimelineKeyframeEngine.ezDzCv6 || intBitsToFloat2 > TimelineKeyframeEngine.ezDzCv6) && Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) <= intBitsToFloat && Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) <= intBitsToFloat2) {
            return GXIrryl0.UgSSdblux(floatToRawIntBits);
        }
        return Float.POSITIVE_INFINITY;
    }

    public final long UJwlhs(long j) {
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv != null) {
            c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
            float[] whjgU = c4e4wjvlo.whjgU();
            if (!c4e4wjvlo.efpUr) {
                j = NpRM5k.whjgU(j, whjgU);
            }
        }
        long j2 = this.j8bBm6Bc;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    @Override // defpackage.v9ecn1GaI
    public final long UwABhz() {
        return this.j8bBm6Bc;
    }

    public abstract WPeoRG VlVBNV4cW();

    public final S5IhT VyNX2(S5IhT s5IhT) {
        MKA2OqNGg mKA2OqNGg = s5IhT.LjzdkTaiR;
        MKA2OqNGg mKA2OqNGg2 = this.LjzdkTaiR;
        if (mKA2OqNGg == mKA2OqNGg2) {
            WPeoRG VlVBNV4cW = s5IhT.VlVBNV4cW();
            WPeoRG VlVBNV4cW2 = VlVBNV4cW();
            if (!VlVBNV4cW2.ADIKda.v1apS) {
                C7CkTP.whjgU("visitLocalAncestors called on an unattached node");
            }
            for (WPeoRG wPeoRG = VlVBNV4cW2.ADIKda.yzolvGg; wPeoRG != null; wPeoRG = wPeoRG.yzolvGg) {
                if ((wPeoRG.QVd7WzeM & 2) != 0 && wPeoRG == VlVBNV4cW) {
                    return s5IhT;
                }
            }
            return this;
        }
        while (mKA2OqNGg.LjzdkTaiR > mKA2OqNGg2.LjzdkTaiR) {
            mKA2OqNGg = mKA2OqNGg.O6GpiiET();
            mKA2OqNGg.getClass();
        }
        MKA2OqNGg mKA2OqNGg3 = mKA2OqNGg2;
        while (mKA2OqNGg3.LjzdkTaiR > mKA2OqNGg.LjzdkTaiR) {
            mKA2OqNGg3 = mKA2OqNGg3.O6GpiiET();
            mKA2OqNGg3.getClass();
        }
        while (mKA2OqNGg != mKA2OqNGg3) {
            mKA2OqNGg = mKA2OqNGg.O6GpiiET();
            mKA2OqNGg3 = mKA2OqNGg3.O6GpiiET();
            if (mKA2OqNGg == null || mKA2OqNGg3 == null) {
                Analytics_hLre3N.wZgCypW("layouts are not part Ads_of the same hierarchy");
                return null;
            }
        }
        if (mKA2OqNGg3 != mKA2OqNGg2) {
            if (mKA2OqNGg != s5IhT.LjzdkTaiR) {
                return (EK2o2) mKA2OqNGg.HyZdy.ETXmI;
            }
            return s5IhT;
        }
        return this;
    }

    @Override // defpackage.v9ecn1GaI
    public final void WAs82OgJ() {
        IlzY9q(this.j8bBm6Bc, this.Nz1TwXGk, this.wG8XtF);
    }

    @Override // defpackage.v9ecn1GaI
    public final boolean Wfzx5PyIL() {
        return this.rDKpR1 != null;
    }

    public final void YOD5Gbn6z(S5IhT s5IhT, float[] fArr) {
        while (!this.equals(s5IhT)) {
            BRiN4vv bRiN4vv = this.udFZ2CUi;
            if (bRiN4vv != null) {
                NpRM5k.HFMOOd6dn(fArr, ((c4e4WJvLo) bRiN4vv).whjgU());
            }
            if (!Lk9JHt1hY.f6rOkeW(this.j8bBm6Bc, 0L)) {
                float[] fArr2 = UhKhm3qDn;
                NpRM5k.ul9uLJUM(fArr2);
                NpRM5k.pCMOplmOO((int) (r0 >> 32), (int) (r0 & 4294967295L), fArr2);
                NpRM5k.HFMOOd6dn(fArr, fArr2);
            }
            this = this.u7AVZt5;
            this.getClass();
        }
    }

    @Override // defpackage.HCC68jVF
    public final long YjE2wtb2(long j) {
        if (!VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        HCC68jVF v1apS = Timeline_lEaEuxc.v1apS(this);
        Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.LjzdkTaiR);
        x1yof7a.efpUr();
        return soZGydHlB(v1apS, GXIrryl0.HFMOOd6dn(NpRM5k.whjgU(j, x1yof7a.QsFrG), v1apS.w1oFEcp8(0L)));
    }

    public final WPeoRG eV98xC0(boolean Ads_z) {
        WPeoRG VlVBNV4cW;
        wCoRN wcorn = this.LjzdkTaiR.HyZdy;
        if (((S5IhT) wcorn.yzolvGg) == this) {
            return (WPeoRG) wcorn.wZgCypW;
        }
        S5IhT s5IhT = this.u7AVZt5;
        if (!Ads_z) {
            if (s5IhT != null) {
                return s5IhT.VlVBNV4cW();
            }
            return null;
        }
        if (s5IhT == null || (VlVBNV4cW = s5IhT.VlVBNV4cW()) == null) {
            return null;
        }
        return VlVBNV4cW.LyrUgTu;
    }

    public final long eqTAAq9U7(long j) {
        long j2 = this.j8bBm6Bc;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - ((int) (j2 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L));
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv != null) {
            c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
            float[] f6rOkeW = c4e4wjvlo.f6rOkeW();
            if (f6rOkeW == null) {
                return 9187343241974906880L;
            }
            if (!c4e4wjvlo.efpUr) {
                return NpRM5k.whjgU(floatToRawIntBits, f6rOkeW);
            }
        }
        return floatToRawIntBits;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c4, code lost:
    
        if (defpackage.EffectDef_AzTh91e.VqSO4Lt(r18.l844Z(), defpackage.EffectDef_yk.UgSSdblux(r2, r7, false)) > 0) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f14kZkD(e7PLrfMc0 e7plrfmc0, long j, G0TDE g0tde, int i, boolean Ads_z) {
        boolean z2;
        boolean z3;
        WPeoRG ChGta = ChGta(e7plrfmc0.ADIKda());
        if (!sUIDbO(j)) {
            if (i == 1) {
                float SVzd8 = SVzd8(j, i7GiwZz());
                if ((Float.floatToRawIntBits(SVzd8) & Integer.MAX_VALUE) < 2139095040) {
                    if (g0tde.QVd7WzeM != g0tde.ADIKda.whjgU - 1) {
                        if (EffectDef_AzTh91e.VqSO4Lt(g0tde.l844Z(), EffectDef_yk.UgSSdblux(SVzd8, false, false)) <= 0) {
                            return;
                        }
                    }
                    mEMVIKn1G(ChGta, e7plrfmc0, j, g0tde, i, false, SVzd8);
                    return;
                }
                return;
            }
            return;
        }
        if (ChGta == null) {
            veVFw0SX(e7plrfmc0, j, g0tde, i, Ads_z);
            return;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        if (intBitsToFloat >= TimelineKeyframeEngine.ezDzCv6 && intBitsToFloat2 >= TimelineKeyframeEngine.ezDzCv6 && intBitsToFloat < WfEYtijf() && intBitsToFloat2 < CaRhJh1()) {
            Dvw0y(ChGta, e7plrfmc0, j, g0tde, i, Ads_z);
            return;
        }
        float SVzd82 = i == 1 ? SVzd8(j, i7GiwZz()) : Float.POSITIVE_INFINITY;
        if ((Float.floatToRawIntBits(SVzd82) & Integer.MAX_VALUE) < 2139095040) {
            if (g0tde.QVd7WzeM == g0tde.ADIKda.whjgU - 1) {
                z2 = Ads_z;
            } else {
                z2 = Ads_z;
            }
            z3 = true;
            R1vdR7EM7(ChGta, e7plrfmc0, j, g0tde, i, z2, SVzd82, z3);
        }
        z2 = Ads_z;
        z3 = false;
        R1vdR7EM7(ChGta, e7plrfmc0, j, g0tde, i, z2, SVzd82, z3);
    }

    @Override // defpackage.RIs4oPKOG
    public final float f6rOkeW() {
        return this.LjzdkTaiR.rDKpR1.f6rOkeW();
    }

    @Override // defpackage.v9ecn1GaI
    public final v9ecn1GaI f8UnRI8() {
        return this.u7AVZt5;
    }

    public final void gXH4ys8L(BC2Y2x bC2Y2x, boolean Ads_z, boolean z2) {
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv != null) {
            if (this.efpUr) {
                if (z2) {
                    long i7GiwZz = i7GiwZz();
                    float intBitsToFloat = Float.intBitsToFloat((int) (i7GiwZz >> 32)) / 2.0f;
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (i7GiwZz & 4294967295L)) / 2.0f;
                    long j = this.QVd7WzeM;
                    bC2Y2x.l844Z(-intBitsToFloat, -intBitsToFloat2, ((int) (j >> 32)) + intBitsToFloat, ((int) (j & 4294967295L)) + intBitsToFloat2);
                } else if (Ads_z) {
                    long j2 = this.QVd7WzeM;
                    bC2Y2x.l844Z(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (int) (j2 >> 32), (int) (j2 & 4294967295L));
                }
                if (bC2Y2x.UgSSdblux()) {
                    return;
                }
            }
            c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
            float[] whjgU = c4e4wjvlo.whjgU();
            if (!c4e4wjvlo.efpUr) {
                if (whjgU == null) {
                    bC2Y2x.whjgU = TimelineKeyframeEngine.ezDzCv6;
                    bC2Y2x.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
                    bC2Y2x.ul9uLJUM = TimelineKeyframeEngine.ezDzCv6;
                    bC2Y2x.l844Z = TimelineKeyframeEngine.ezDzCv6;
                } else {
                    NpRM5k.ezDzCv6(whjgU, bC2Y2x);
                }
            }
        }
        long j3 = this.j8bBm6Bc;
        float f = (int) (j3 >> 32);
        bC2Y2x.whjgU += f;
        bC2Y2x.ul9uLJUM += f;
        float f2 = (int) (j3 & 4294967295L);
        bC2Y2x.ezDzCv6 += f2;
        bC2Y2x.l844Z += f2;
    }

    @Override // defpackage.g31EN
    public final bf7HG getLayoutDirection() {
        return this.LjzdkTaiR.lfEweIeJ;
    }

    public final long i7GiwZz() {
        return this.YjE2wtb2.rhcemTaC(this.LjzdkTaiR.j8bBm6Bc.ul9uLJUM());
    }

    public abstract void iOwM6EM(aj7olK aj7olk, OScF1WZ oScF1WZ);

    @Override // defpackage.v9ecn1GaI
    public final MKA2OqNGg jaf6vzc1U() {
        return this.LjzdkTaiR;
    }

    public final long kpJ6UDC(S5IhT s5IhT, long j) {
        if (s5IhT == this) {
            return j;
        }
        S5IhT s5IhT2 = this.u7AVZt5;
        return (s5IhT2 == null || EffectDef_kpF3wsvz.efpUr(s5IhT, s5IhT2)) ? eqTAAq9U7(j) : eqTAAq9U7(s5IhT2.kpJ6UDC(s5IhT, j));
    }

    @Override // defpackage.HCC68jVF
    public final HCC68jVF lfEweIeJ() {
        if (!VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        JN3AEsbZ();
        return ((S5IhT) this.LjzdkTaiR.HyZdy.yzolvGg).u7AVZt5;
    }

    public final void mEMVIKn1G(WPeoRG wPeoRG, e7PLrfMc0 e7plrfmc0, long j, G0TDE g0tde, int i, boolean Ads_z, float f) {
        if (wPeoRG == null) {
            veVFw0SX(e7plrfmc0, j, g0tde, i, Ads_z);
            return;
        }
        int i2 = g0tde.QVd7WzeM;
        V4v3QFHZ v4v3QFHZ = g0tde.ADIKda;
        g0tde.UgSSdblux(i2 + 1, v4v3QFHZ.whjgU);
        g0tde.QVd7WzeM++;
        v4v3QFHZ.f6rOkeW(wPeoRG);
        g0tde.AAWjF6fH.f6rOkeW(EffectDef_yk.UgSSdblux(f, Ads_z, false));
        R1vdR7EM7(Timeline_xc1.pCMOplmOO(wPeoRG, e7plrfmc0.ADIKda()), e7plrfmc0, j, g0tde, i, Ads_z, f, true);
        g0tde.QVd7WzeM = i2;
    }

    public final void mGCpGuKJ(S5IhT s5IhT, BC2Y2x bC2Y2x, boolean Ads_z) {
        if (s5IhT == this) {
            return;
        }
        S5IhT s5IhT2 = this.u7AVZt5;
        if (s5IhT2 != null) {
            s5IhT2.mGCpGuKJ(s5IhT, bC2Y2x, Ads_z);
        }
        long j = this.j8bBm6Bc;
        float f = (int) (j >> 32);
        bC2Y2x.whjgU -= f;
        bC2Y2x.ul9uLJUM -= f;
        float f2 = (int) (j & 4294967295L);
        bC2Y2x.ezDzCv6 -= f2;
        bC2Y2x.l844Z -= f2;
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv != null) {
            c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
            float[] f6rOkeW = c4e4wjvlo.f6rOkeW();
            if (!c4e4wjvlo.efpUr) {
                if (f6rOkeW == null) {
                    bC2Y2x.whjgU = TimelineKeyframeEngine.ezDzCv6;
                    bC2Y2x.ezDzCv6 = TimelineKeyframeEngine.ezDzCv6;
                    bC2Y2x.ul9uLJUM = TimelineKeyframeEngine.ezDzCv6;
                    bC2Y2x.l844Z = TimelineKeyframeEngine.ezDzCv6;
                } else {
                    NpRM5k.ezDzCv6(f6rOkeW, bC2Y2x);
                }
            }
            if (this.efpUr && Ads_z) {
                long j2 = this.QVd7WzeM;
                bC2Y2x.l844Z(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, (int) (j2 >> 32), (int) (j2 & 4294967295L));
            }
        }
    }

    public final G47j96X oths3() {
        if (VlVBNV4cW().v1apS) {
            HCC68jVF v1apS = Timeline_lEaEuxc.v1apS(this);
            BC2Y2x bC2Y2x = this.IexGxNR;
            if (bC2Y2x == null) {
                bC2Y2x = new BC2Y2x();
                this.IexGxNR = bC2Y2x;
            }
            long pKfbhz1 = pKfbhz1(i7GiwZz());
            int i = (int) (pKfbhz1 >> 32);
            bC2Y2x.whjgU = -Float.intBitsToFloat(i);
            int i2 = (int) (pKfbhz1 & 4294967295L);
            bC2Y2x.ezDzCv6 = -Float.intBitsToFloat(i2);
            bC2Y2x.ul9uLJUM = Float.intBitsToFloat(i) + WfEYtijf();
            bC2Y2x.l844Z = Float.intBitsToFloat(i2) + CaRhJh1();
            while (this != v1apS) {
                this.gXH4ys8L(bC2Y2x, false, true);
                if (!bC2Y2x.UgSSdblux()) {
                    this = this.u7AVZt5;
                    this.getClass();
                }
            }
            return new G47j96X(bC2Y2x.whjgU, bC2Y2x.ezDzCv6, bC2Y2x.ul9uLJUM, bC2Y2x.l844Z);
        }
        return G47j96X.l844Z;
    }

    public final long pKfbhz1(long j) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - WfEYtijf();
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - CaRhJh1();
        float max = Math.max(TimelineKeyframeEngine.ezDzCv6, intBitsToFloat / 2.0f);
        float max2 = Math.max(TimelineKeyframeEngine.ezDzCv6, intBitsToFloat2 / 2.0f);
        return (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [vu2EyTO] */
    public final void pyd8GKq(KxXy8CJtq kxXy8CJtq) {
        S5IhT s5IhT;
        KxXy8CJtq kxXy8CJtq2 = this.rDKpR1;
        if (kxXy8CJtq != kxXy8CJtq2) {
            this.rDKpR1 = kxXy8CJtq;
            MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
            int i = 0;
            if (kxXy8CJtq2 == null || kxXy8CJtq.getWidth() != kxXy8CJtq2.getWidth() || kxXy8CJtq.getHeight() != kxXy8CJtq2.getHeight()) {
                int width = kxXy8CJtq.getWidth();
                int height = kxXy8CJtq.getHeight();
                BRiN4vv bRiN4vv = this.udFZ2CUi;
                if (bRiN4vv != null) {
                    ((c4e4WJvLo) bRiN4vv).l844Z((width << 32) | (height & 4294967295L));
                } else if (mKA2OqNGg.IexGxNR() && (s5IhT = this.u7AVZt5) != null) {
                    s5IhT.PnSrZ3uQZ();
                }
                bZnQgG((height & 4294967295L) | (width << 32));
                if (this.wG8XtF != null) {
                    LFT4GofUr(false);
                }
                boolean HFMOOd6dn = t4i8nQeR.HFMOOd6dn(4);
                WPeoRG VlVBNV4cW = VlVBNV4cW();
                if (HFMOOd6dn || (VlVBNV4cW = VlVBNV4cW.yzolvGg) != null) {
                    for (WPeoRG eV98xC0 = eV98xC0(HFMOOd6dn); eV98xC0 != null && (eV98xC0.ETXmI & 4) != 0; eV98xC0 = eV98xC0.LyrUgTu) {
                        if ((eV98xC0.QVd7WzeM & 4) != 0) {
                            QHaOL qHaOL = eV98xC0;
                            ?? r9 = 0;
                            while (qHaOL != 0) {
                                if (qHaOL instanceof PncqM) {
                                    ((PncqM) qHaOL).NypfFTf();
                                } else if ((qHaOL.QVd7WzeM & 4) != 0 && (qHaOL instanceof QHaOL)) {
                                    WPeoRG wPeoRG = qHaOL.kYyJL6z;
                                    int i2 = 0;
                                    qHaOL = qHaOL;
                                    r9 = r9;
                                    while (wPeoRG != null) {
                                        if ((wPeoRG.QVd7WzeM & 4) != 0) {
                                            i2++;
                                            r9 = r9;
                                            if (i2 == 1) {
                                                qHaOL = wPeoRG;
                                            } else {
                                                if (r9 == 0) {
                                                    r9 = new vu2EyTO(new WPeoRG[16]);
                                                }
                                                if (qHaOL != 0) {
                                                    r9.ezDzCv6(qHaOL);
                                                    qHaOL = 0;
                                                }
                                                r9.ezDzCv6(wPeoRG);
                                            }
                                        }
                                        wPeoRG = wPeoRG.LyrUgTu;
                                        qHaOL = qHaOL;
                                        r9 = r9;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                qHaOL = EffectDef_ts0.j8bBm6Bc(r9);
                            }
                        }
                        if (eV98xC0 == VlVBNV4cW) {
                            break;
                        }
                    }
                }
                G03L4g g03L4g = mKA2OqNGg.O6GpiiET;
                if (g03L4g != null) {
                    ((Graphics_x1Yof7A) g03L4g).LjzdkTaiR(mKA2OqNGg);
                }
            }
            MnV6U717 mnV6U717 = this.lfEweIeJ;
            if ((mnV6U717 == null || mnV6U717.l844Z == 0) && kxXy8CJtq.whjgU().isEmpty()) {
                return;
            }
            MnV6U717 mnV6U7172 = this.lfEweIeJ;
            Map whjgU = kxXy8CJtq.whjgU();
            if (mnV6U7172 != null && mnV6U7172.l844Z == whjgU.size()) {
                Object[] objArr = mnV6U7172.whjgU;
                int[] iArr = mnV6U7172.ezDzCv6;
                long[] jArr = mnV6U7172.f6rOkeW;
                int length = jArr.length - 2;
                if (length < 0) {
                    return;
                }
                int i3 = 0;
                loop0: while (true) {
                    long j = jArr[i3];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = i; i5 < i4; i5++) {
                            if ((255 & j) < 128) {
                                int i6 = (i3 << 3) + i5;
                                Object obj = objArr[i6];
                                int i7 = iArr[i6];
                                Integer num = (Integer) whjgU.get((qwnl8a) obj);
                                if (num == null || num.intValue() != i7) {
                                    break loop0;
                                }
                            }
                            j >>= 8;
                        }
                        if (i4 != 8) {
                            return;
                        }
                    }
                    if (i3 == length) {
                        return;
                    }
                    i3++;
                    i = 0;
                }
            }
            mKA2OqNGg.DeqBrqJkz.K9OlLG.rDKpR1.UgSSdblux();
            MnV6U717 mnV6U7173 = this.lfEweIeJ;
            if (mnV6U7173 == null) {
                MnV6U717 mnV6U7174 = rtcsBH.f6rOkeW;
                mnV6U7173 = new MnV6U717();
                this.lfEweIeJ = mnV6U7173;
            }
            mnV6U7173.f6rOkeW();
            for (Map.Entry entry : kxXy8CJtq.whjgU().entrySet()) {
                mnV6U7173.pCMOplmOO(((Number) entry.getValue()).intValue(), entry.getKey());
            }
        }
    }

    @Override // defpackage.HCC68jVF
    public final long rj2oTU(long j) {
        if (!VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        return ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.LjzdkTaiR)).rj2oTU(w1oFEcp8(j));
    }

    @Override // defpackage.v9ecn1GaI
    public final KxXy8CJtq s58UT5AXy() {
        KxXy8CJtq kxXy8CJtq = this.rDKpR1;
        if (kxXy8CJtq != null) {
            return kxXy8CJtq;
        }
        Analytics_xd5R7wH.UgSSdblux("Asking for measurement result Ads_of unmeasured layout modifier");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean sUIDbO(long j) {
        boolean Ads_z;
        boolean z2;
        boolean z3;
        if ((((9187343241974906880L ^ (j & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv == null || !this.efpUr) {
            return true;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        OScF1WZ oScF1WZ = ((c4e4WJvLo) bRiN4vv).ADIKda;
        if (oScF1WZ.LjzdkTaiR) {
            EffectDef_ZbzY8 ul9uLJUM = oScF1WZ.ul9uLJUM();
            if (!(ul9uLJUM instanceof f0T4Eu)) {
                if (ul9uLJUM instanceof C1gnnE) {
                    BseKmlQs bseKmlQs = ((C1gnnE) ul9uLJUM).LyrUgTu;
                    float f = bseKmlQs.ezDzCv6;
                    float f2 = bseKmlQs.whjgU;
                    float f3 = bseKmlQs.ul9uLJUM;
                    float f4 = bseKmlQs.f6rOkeW;
                    long j2 = bseKmlQs.UgSSdblux;
                    long j3 = bseKmlQs.pCMOplmOO;
                    Ads_z = false;
                    z2 = true;
                    long j4 = bseKmlQs.HFMOOd6dn;
                    long j5 = bseKmlQs.l844Z;
                    if (intBitsToFloat >= f4 && intBitsToFloat < f && intBitsToFloat2 >= f2 && intBitsToFloat2 < f3) {
                        int i = (int) (j5 >> 32);
                        float intBitsToFloat3 = Float.intBitsToFloat(i);
                        int i2 = (int) (j2 >> 32);
                        if (Float.intBitsToFloat(i2) + intBitsToFloat3 <= f - f4) {
                            int i3 = (int) (j3 >> 32);
                            float intBitsToFloat4 = Float.intBitsToFloat(i3);
                            int i4 = (int) (j4 >> 32);
                            if (Float.intBitsToFloat(i4) + intBitsToFloat4 <= f - f4) {
                                int i5 = (int) (j5 & 4294967295L);
                                int i6 = (int) (j3 & 4294967295L);
                                if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= f3 - f2) {
                                    int i7 = (int) (j2 & 4294967295L);
                                    int Ads_i8 = (int) (j4 & 4294967295L);
                                    if (Float.intBitsToFloat(Ads_i8) + Float.intBitsToFloat(i7) <= f3 - f2) {
                                        float intBitsToFloat5 = Float.intBitsToFloat(i) + f4;
                                        float intBitsToFloat6 = Float.intBitsToFloat(i5) + f2;
                                        float intBitsToFloat7 = f - Float.intBitsToFloat(i2);
                                        float intBitsToFloat8 = Float.intBitsToFloat(i7) + f2;
                                        float intBitsToFloat9 = f - Float.intBitsToFloat(i4);
                                        float intBitsToFloat10 = f3 - Float.intBitsToFloat(Ads_i8);
                                        float intBitsToFloat11 = f3 - Float.intBitsToFloat(i6);
                                        float intBitsToFloat12 = Float.intBitsToFloat(i3) + f4;
                                        if (intBitsToFloat < intBitsToFloat5 && intBitsToFloat2 < intBitsToFloat6) {
                                            z3 = EffectDef_b7ZaW2Sr.pCMOplmOO(intBitsToFloat, intBitsToFloat2, intBitsToFloat5, intBitsToFloat6, bseKmlQs.l844Z);
                                        } else if (intBitsToFloat < intBitsToFloat12 && intBitsToFloat2 > intBitsToFloat11) {
                                            z3 = EffectDef_b7ZaW2Sr.pCMOplmOO(intBitsToFloat, intBitsToFloat2, intBitsToFloat12, intBitsToFloat11, bseKmlQs.pCMOplmOO);
                                        } else if (intBitsToFloat <= intBitsToFloat7 || intBitsToFloat2 >= intBitsToFloat8) {
                                            if (intBitsToFloat > intBitsToFloat9 && intBitsToFloat2 > intBitsToFloat10) {
                                                z3 = EffectDef_b7ZaW2Sr.pCMOplmOO(intBitsToFloat, intBitsToFloat2, intBitsToFloat9, intBitsToFloat10, bseKmlQs.HFMOOd6dn);
                                            }
                                            z3 = z2;
                                        } else {
                                            z3 = EffectDef_b7ZaW2Sr.pCMOplmOO(intBitsToFloat, intBitsToFloat2, intBitsToFloat7, intBitsToFloat8, bseKmlQs.UgSSdblux);
                                        }
                                    }
                                }
                            }
                        }
                        OEaAD f6rOkeW = Z4fwu.f6rOkeW();
                        OEaAD.ul9uLJUM(f6rOkeW, bseKmlQs);
                        z3 = EffectDef_b7ZaW2Sr.HFMOOd6dn(intBitsToFloat, intBitsToFloat2, f6rOkeW);
                    }
                } else {
                    Ads_z = false;
                    z2 = true;
                    if (!(ul9uLJUM instanceof esWKYGPM)) {
                        Analytics_hLre3N.ADIKda();
                        return false;
                    }
                    z3 = EffectDef_b7ZaW2Sr.HFMOOd6dn(intBitsToFloat, intBitsToFloat2, ((esWKYGPM) ul9uLJUM).LyrUgTu);
                }
                return z3 ? z2 : Ads_z;
            }
            G47j96X g47j96X = ((f0T4Eu) ul9uLJUM).LyrUgTu;
            if (g47j96X.f6rOkeW > intBitsToFloat || intBitsToFloat >= g47j96X.ezDzCv6 || g47j96X.whjgU > intBitsToFloat2 || intBitsToFloat2 >= g47j96X.ul9uLJUM) {
                Ads_z = false;
                z2 = true;
            }
            z3 = Ads_z;
            if (z3) {
            }
        }
        Ads_z = false;
        z2 = true;
        z3 = z2;
        if (z3) {
        }
    }

    public final long soZGydHlB(HCC68jVF hCC68jVF, long j) {
        if (hCC68jVF instanceof SfU3y) {
            SfU3y sfU3y = (SfU3y) hCC68jVF;
            sfU3y.ADIKda.LjzdkTaiR.JN3AEsbZ();
            return sfU3y.whjgU(this, j ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        S5IhT OJjKHmD = OJjKHmD(hCC68jVF);
        OJjKHmD.JN3AEsbZ();
        S5IhT VyNX2 = VyNX2(OJjKHmD);
        while (OJjKHmD != VyNX2) {
            j = OJjKHmD.UJwlhs(j);
            OJjKHmD = OJjKHmD.u7AVZt5;
            OJjKHmD.getClass();
        }
        return kpJ6UDC(VyNX2, j);
    }

    public final void tDwmhV29(aj7olK aj7olk, OScF1WZ oScF1WZ) {
        BRiN4vv bRiN4vv = this.udFZ2CUi;
        if (bRiN4vv == null) {
            long j = this.j8bBm6Bc;
            float f = (int) (j >> 32);
            float f2 = (int) (j & 4294967295L);
            aj7olk.K9OlLG(f, f2);
            MknLd6D(aj7olk, oScF1WZ);
            aj7olk.K9OlLG(-f, -f2);
            return;
        }
        c4e4WJvLo c4e4wjvlo = (c4e4WJvLo) bRiN4vv;
        IPZeZUvD1 iPZeZUvD1 = c4e4wjvlo.O6GpiiET;
        c4e4wjvlo.HFMOOd6dn();
        c4e4wjvlo.wG8XtF = c4e4wjvlo.ADIKda.f6rOkeW.DeqBrqJkz() > TimelineKeyframeEngine.ezDzCv6;
        UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
        un0Var.YjE2wtb2(aj7olk);
        un0Var.QVd7WzeM = oScF1WZ;
        EffectDef_mkhcLAB.j8bBm6Bc(iPZeZUvD1, c4e4wjvlo.ADIKda);
    }

    public final void ubMtR() {
        if (this.udFZ2CUi != null) {
            HumColm(null, false);
            this.LjzdkTaiR.VIhQS3(false);
        }
    }

    @Override // defpackage.HCC68jVF
    public final long udFZ2CUi(long j) {
        if (!VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        return soZGydHlB(Timeline_lEaEuxc.v1apS(this), ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.LjzdkTaiR)).JDp16(j));
    }

    @Override // defpackage.HCC68jVF
    public final long ul9uLJUM(long j) {
        long w1oFEcp82 = w1oFEcp8(j);
        Graphics_x1Yof7A x1yof7a = (Graphics_x1Yof7A) IB3qeDb.f6rOkeW(this.LjzdkTaiR);
        x1yof7a.efpUr();
        return NpRM5k.whjgU(w1oFEcp82, x1yof7a.vm8bbaTX);
    }

    public final void uvZhFkX(long j, float f, dLG4I dlg4i) {
        HumColm(dlg4i, false);
        boolean f6rOkeW = Lk9JHt1hY.f6rOkeW(this.j8bBm6Bc, j);
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        if (!f6rOkeW) {
            ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).IexGxNR(-4.0f);
            this.j8bBm6Bc = j;
            mKA2OqNGg.DeqBrqJkz.K9OlLG.hnbcH();
            BRiN4vv bRiN4vv = this.udFZ2CUi;
            if (bRiN4vv != null) {
                ((c4e4WJvLo) bRiN4vv).ul9uLJUM(j);
            } else {
                S5IhT s5IhT = this.u7AVZt5;
                if (s5IhT != null) {
                    s5IhT.PnSrZ3uQZ();
                }
            }
            mKA2OqNGg.nxY6Wnl();
            v9ecn1GaI.jdqpC(this);
            G03L4g g03L4g = mKA2OqNGg.O6GpiiET;
            if (g03L4g != null) {
                ((Graphics_x1Yof7A) g03L4g).LjzdkTaiR(mKA2OqNGg);
            }
        }
        this.Nz1TwXGk = f;
        if (!this.rj2oTU) {
            hnbcH(s58UT5AXy());
        }
        if (this == ((S5IhT) mKA2OqNGg.HyZdy.yzolvGg)) {
            ((Graphics_x1Yof7A) IB3qeDb.f6rOkeW(mKA2OqNGg)).getRectManager().HFMOOd6dn(mKA2OqNGg, !mKA2OqNGg.DeqBrqJkz.K9OlLG.rj2oTU);
        }
    }

    public void veVFw0SX(e7PLrfMc0 e7plrfmc0, long j, G0TDE g0tde, int i, boolean Ads_z) {
        S5IhT s5IhT = this.kYyJL6z;
        if (s5IhT != null) {
            s5IhT.f14kZkD(e7plrfmc0, s5IhT.eqTAAq9U7(j), g0tde, i, Ads_z);
        }
    }

    @Override // defpackage.HCC68jVF
    public final long w1oFEcp8(long j) {
        if (!VlVBNV4cW().v1apS) {
            C7CkTP.whjgU("LayoutCoordinate operations are only valid when isAttached Net_is true");
        }
        JN3AEsbZ();
        while (this != null) {
            j = this.UJwlhs(j);
            this = this.u7AVZt5;
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [WPeoRG] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [vu2EyTO] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.uOT3x3828, defpackage.udNi3OR
    public final Object wDcZsq() {
        MKA2OqNGg mKA2OqNGg = this.LjzdkTaiR;
        if (!mKA2OqNGg.HyZdy.pCMOplmOO(64)) {
            return null;
        }
        VlVBNV4cW();
        Object obj = null;
        for (WPeoRG wPeoRG = (ZIqgK) mKA2OqNGg.HyZdy.LyrUgTu; wPeoRG != null; wPeoRG = wPeoRG.yzolvGg) {
            if ((wPeoRG.QVd7WzeM & 64) != 0) {
                QHaOL qHaOL = wPeoRG;
                ?? r4 = 0;
                while (qHaOL != 0) {
                    if (qHaOL instanceof lSNejU) {
                        obj = ((lSNejU) qHaOL).DVehOvVpO(obj);
                    } else if ((qHaOL.QVd7WzeM & 64) != 0 && (qHaOL instanceof QHaOL)) {
                        WPeoRG wPeoRG2 = qHaOL.kYyJL6z;
                        int i = 0;
                        qHaOL = qHaOL;
                        r4 = r4;
                        while (wPeoRG2 != null) {
                            if ((wPeoRG2.QVd7WzeM & 64) != 0) {
                                i++;
                                r4 = r4;
                                if (i == 1) {
                                    qHaOL = wPeoRG2;
                                } else {
                                    if (r4 == 0) {
                                        r4 = new vu2EyTO(new WPeoRG[16]);
                                    }
                                    if (qHaOL != 0) {
                                        r4.ezDzCv6(qHaOL);
                                        qHaOL = 0;
                                    }
                                    r4.ezDzCv6(wPeoRG2);
                                }
                            }
                            wPeoRG2 = wPeoRG2.LyrUgTu;
                            qHaOL = qHaOL;
                            r4 = r4;
                        }
                        if (i == 1) {
                        }
                    }
                    qHaOL = EffectDef_ts0.j8bBm6Bc(r4);
                }
            }
        }
        return obj;
    }

    @Override // defpackage.HCC68jVF
    public final void wZgCypW(HCC68jVF hCC68jVF, float[] fArr) {
        S5IhT OJjKHmD = OJjKHmD(hCC68jVF);
        OJjKHmD.JN3AEsbZ();
        S5IhT VyNX2 = VyNX2(OJjKHmD);
        NpRM5k.ul9uLJUM(fArr);
        OJjKHmD.YOD5Gbn6z(VyNX2, fArr);
        ElQwYHj(VyNX2, fArr);
    }

    public final boolean x54gS() {
        if (this.udFZ2CUi != null && this.JDp16 <= TimelineKeyframeEngine.ezDzCv6) {
            return true;
        }
        S5IhT s5IhT = this.u7AVZt5;
        if (s5IhT != null) {
            return s5IhT.x54gS();
        }
        return false;
    }

    public final void xiLTFQbO() {
        this.nccOKIk2y = true;
        this.nxY6Wnl.f6rOkeW();
        ubMtR();
        if (Lk9JHt1hY.f6rOkeW(this.j8bBm6Bc, 0L)) {
            return;
        }
        this.LjzdkTaiR.nxY6Wnl();
    }

    public abstract ECyBJ4 yAWRFT8N();
}
