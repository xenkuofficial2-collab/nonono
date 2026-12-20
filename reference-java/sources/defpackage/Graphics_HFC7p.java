package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_HFC7p implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Graphics_HFC7p(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ETXmI(Object obj) {
        GH189hEdB gH189hEdB;
        float f;
        float f2;
        GH189hEdB gH189hEdB2;
        long j;
        p6aM5 p6am5;
        long j2;
        QM13DLl5f qM13DLl5f = (QM13DLl5f) this.AAWjF6fH;
        s1O9w6Ua s1o9w6ua = (s1O9w6Ua) this.QVd7WzeM;
        GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
        gH189hEdB3.getClass();
        float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)) - ((int) (qM13DLl5f.ezDzCv6 >> 32))) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L));
        float f3 = (int) (qM13DLl5f.ezDzCv6 & 4294967295L);
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits((intBitsToFloat2 - f3) / 2.0f) & 4294967295L);
        L5V0TO3 l5v0to3 = s1o9w6ua.LyrUgTu;
        float f4 = s1o9w6ua.ADIKda;
        if (l5v0to3 == null || !l5v0to3.f6rOkeW || (l5v0to3.whjgU >>> 24) == 0) {
            l5v0to3 = null;
        }
        if (l5v0to3 != null) {
            float JYycKj = gH189hEdB3.JYycKj(4.0f);
            long ezDzCv6 = Timeline_an1.ezDzCv6(l5v0to3.whjgU);
            float intBitsToFloat3 = Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) - JYycKj;
            float intBitsToFloat4 = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32);
            long floatToRawIntBits3 = (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits((2.0f * JYycKj) + ((int) (r10 >> 32))) << 32);
            float JYycKj2 = gH189hEdB3.JYycKj(3.0f);
            f2 = 4.0f;
            f = f4;
            gH189hEdB = gH189hEdB3;
            GH189hEdB.u7AVZt5(gH189hEdB, ezDzCv6, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(JYycKj2) << 32) | (Float.floatToRawIntBits(JYycKj2) & 4294967295L), null, TimelineKeyframeEngine.ezDzCv6, 240);
        } else {
            gH189hEdB = gH189hEdB3;
            f = f4;
            f2 = 4.0f;
        }
        if (f > TimelineKeyframeEngine.ezDzCv6) {
            long j3 = s1o9w6ua.pCMOplmOO;
            if ((j3 >>> 24) != 0) {
                long ezDzCv62 = Timeline_an1.ezDzCv6(j3);
                rt0wCs rt0wcs = new rt0wCs(gH189hEdB.JYycKj(EffectDef_p54LN8d.j8bBm6Bc(f * 0.35f, 1.0f, f2)), TimelineKeyframeEngine.ezDzCv6, 0, 1, null, 22);
                gH189hEdB2 = gH189hEdB;
                j = floatToRawIntBits;
                EffectDef_lpDEzQ097.v1apS(gH189hEdB2, qM13DLl5f, ezDzCv62, j, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 0, 184);
                p6am5 = s1o9w6ua.wZgCypW;
                if (p6am5 != null) {
                    if (!p6am5.f6rOkeW) {
                        p6am5 = null;
                    }
                    if (p6am5 != null) {
                        j2 = p6am5.ezDzCv6;
                        EffectDef_lpDEzQ097.v1apS(gH189hEdB2, qM13DLl5f, Timeline_an1.ezDzCv6(j2), j, TimelineKeyframeEngine.ezDzCv6, ytMFren3v.f6rOkeW, 0, 184);
                        return RHta768t.f6rOkeW;
                    }
                }
                j2 = s1o9w6ua.HFMOOd6dn;
                EffectDef_lpDEzQ097.v1apS(gH189hEdB2, qM13DLl5f, Timeline_an1.ezDzCv6(j2), j, TimelineKeyframeEngine.ezDzCv6, ytMFren3v.f6rOkeW, 0, 184);
                return RHta768t.f6rOkeW;
            }
        }
        gH189hEdB2 = gH189hEdB;
        j = floatToRawIntBits;
        p6am5 = s1o9w6ua.wZgCypW;
        if (p6am5 != null) {
        }
        j2 = s1o9w6ua.HFMOOd6dn;
        EffectDef_lpDEzQ097.v1apS(gH189hEdB2, qM13DLl5f, Timeline_an1.ezDzCv6(j2), j, TimelineKeyframeEngine.ezDzCv6, ytMFren3v.f6rOkeW, 0, 184);
        return RHta768t.f6rOkeW;
    }

    private final Object K9OlLG(Object obj) {
        return new UI_fnUWUq((makpzB) this.AAWjF6fH, 12, (xCH0laY5) this.QVd7WzeM);
    }

    private final Object LyrUgTu(Object obj) {
        EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) this.AAWjF6fH, null, Pi26iq7t.ETXmI, new SbVl8T((makpzB) this.QVd7WzeM, null), 1);
        return new w1NvmIpT(5);
    }

    private final Object QVd7WzeM(Object obj) {
        List list = (List) this.AAWjF6fH;
        List list2 = (List) this.QVd7WzeM;
        z8QOJ z8qoj = (z8QOJ) obj;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                DataModel_yluye yluyeVar = (DataModel_yluye) list.get(i);
                z8QOJ.ADIKda(z8qoj, (uOT3x3828) yluyeVar.ADIKda, ((Lk9JHt1hY) yluyeVar.AAWjF6fH).f6rOkeW);
            }
        }
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                DataModel_yluye yluyeVar2 = (DataModel_yluye) list2.get(i2);
                uOT3x3828 uot3x3828 = (uOT3x3828) yluyeVar2.ADIKda;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) yluyeVar2.AAWjF6fH;
                z8QOJ.ADIKda(z8qoj, uot3x3828, oeH2scV0n != null ? ((Lk9JHt1hY) oeH2scV0n.f6rOkeW()).f6rOkeW : 0L);
            }
        }
        return RHta768t.f6rOkeW;
    }

    private final Object VqSO4Lt(Object obj) {
        makpzB makpzb = (makpzB) this.AAWjF6fH;
        lmSQ2x lmsq2x = (lmSQ2x) this.QVd7WzeM;
        makpzb.ADIKda.add(lmsq2x);
        return new UI_fnUWUq(makpzb, 13, lmsq2x);
    }

    private final Object pCMOplmOO(Object obj) {
        mNIwt f6rOkeW;
        mNIwt f6rOkeW2;
        mNIwt f6rOkeW3;
        EMVySC3 eMVySC3 = (EMVySC3) this.AAWjF6fH;
        DataModel_rDGEZzxE rdgezzxe = ((vit9f) this.QVd7WzeM).whjgU;
        LyXbhUk lyXbhUk = (LyXbhUk) obj;
        NQEN9 nqen9 = (NQEN9) eMVySC3.f6rOkeW;
        mNIwt f6rOkeW4 = nqen9.f6rOkeW();
        lgwbZ1J lgwbz1j = null;
        lgwbZ1J lgwbz1j2 = f6rOkeW4 != null ? f6rOkeW4.f6rOkeW : null;
        lgwbZ1J lgwbz1j3 = ((rdgezzxe.HFMOOd6dn() & 1) == 0 || (f6rOkeW3 = nqen9.f6rOkeW()) == null) ? null : f6rOkeW3.whjgU;
        if (lgwbz1j2 != null) {
            lgwbz1j3 = lgwbz1j2.ezDzCv6(lgwbz1j3);
        }
        lgwbZ1J lgwbz1j4 = ((rdgezzxe.HFMOOd6dn() & 2) == 0 || (f6rOkeW2 = nqen9.f6rOkeW()) == null) ? null : f6rOkeW2.ezDzCv6;
        if (lgwbz1j3 != null) {
            lgwbz1j4 = lgwbz1j3.ezDzCv6(lgwbz1j4);
        }
        if ((rdgezzxe.HFMOOd6dn() & 4) != 0 && (f6rOkeW = nqen9.f6rOkeW()) != null) {
            lgwbz1j = f6rOkeW.ul9uLJUM;
        }
        if (lgwbz1j4 != null) {
            lgwbz1j = lgwbz1j4.ezDzCv6(lgwbz1j);
        }
        lyXbhUk.whjgU = lyXbhUk.f6rOkeW.whjgU(new XtY40Oh6S(5, new DataModel_TXEfk3(), eMVySC3, lgwbz1j));
        return RHta768t.f6rOkeW;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object ul9uLJUM(Object obj) {
        QM13DLl5f qM13DLl5f;
        OEaAD ADIKda;
        BduaJsPSy bduaJsPSy;
        z3U0iR z3u0ir;
        PoseTrack_Q0Ig1 q0Ig1 = (PoseTrack_Q0Ig1) this.AAWjF6fH;
        EMVySC3 eMVySC3 = (EMVySC3) this.QVd7WzeM;
        qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
        Zmx3Uz2p zmx3Uz2p = q0Ig1.whjgU;
        DataModel_V5wTnZ v5wTnZ = q0Ig1.f6rOkeW;
        QM13DLl5f qM13DLl5f2 = (QM13DLl5f) v5wTnZ.getValue();
        if (EffectDef_kpF3wsvz.efpUr(zmx3Uz2p, (qM13DLl5f2 == null || (z3u0ir = qM13DLl5f2.f6rOkeW) == null) ? null : z3u0ir.f6rOkeW) && (qM13DLl5f = (QM13DLl5f) v5wTnZ.getValue()) != null) {
            k7lr2I k7lr2i = qM13DLl5f.whjgU;
            EMVySC3 ezDzCv6 = PoseTrack_Q0Ig1.ezDzCv6(eMVySC3, qM13DLl5f);
            if (ezDzCv6 != null) {
                int i = ezDzCv6.ezDzCv6;
                int i2 = ezDzCv6.whjgU;
                ADIKda = qM13DLl5f.ADIKda(i2, i);
                G47j96X whjgU = qM13DLl5f.whjgU(i2);
                ADIKda.wZgCypW(((Float.floatToRawIntBits(whjgU.whjgU) & 4294967295L) | (Float.floatToRawIntBits(k7lr2i.ul9uLJUM(i2) == k7lr2i.ul9uLJUM(i - 1) ? Math.min(qM13DLl5f.whjgU(r4).f6rOkeW, whjgU.f6rOkeW) : TimelineKeyframeEngine.ezDzCv6) << 32)) ^ (-9223372034707292160L));
                bduaJsPSy = ADIKda != null ? new BduaJsPSy(ADIKda) : null;
                if (bduaJsPSy != null) {
                    qsoxjor2.qLct9R1Ik(bduaJsPSy);
                    qsoxjor2.ul9uLJUM(true);
                }
                return RHta768t.f6rOkeW;
            }
        }
        ADIKda = null;
        if (ADIKda != null) {
        }
        if (bduaJsPSy != null) {
        }
        return RHta768t.f6rOkeW;
    }

    private final Object wZgCypW(Object obj) {
        makpzB makpzb = (makpzB) this.AAWjF6fH;
        makpzB makpzb2 = (makpzB) this.QVd7WzeM;
        makpzb.AAWjF6fH.add(makpzb2);
        return new UI_fnUWUq(makpzb, 11, makpzb2);
    }

    private final Object yzolvGg(Object obj) {
        ((dLG4I) ((UI_un0) this.AAWjF6fH).ETXmI).invoke(new SQn3bu((List) this.QVd7WzeM, ((Integer) obj).intValue(), 6));
        return RHta768t.f6rOkeW;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0405 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r20v8, types: [java.lang.Throwable, java.util.List] */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        float f;
        int i;
        long j;
        FibivntCh fibivntCh;
        List list;
        Iterator it;
        kQodHQ kqodhq;
        float f2;
        kQodHQ kqodhq2;
        int EdgpIq;
        int EdgpIq2;
        Iterator it2;
        eCD0vO1o ecd0vo1o;
        Object obj2;
        int i2 = 6;
        eCD0vO1o ecd0vo1o2 = null;
        int i3 = 1;
        switch (this.ADIKda) {
            case 0:
                Context context = (Context) this.AAWjF6fH;
                String str = (String) this.QVd7WzeM;
                Bitmap bitmap = (Bitmap) obj;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                if (bitmap != null) {
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(Mw1GEbyG.QVd7WzeM), null, null, new Graphics_RyQn1YFc(context, str, bitmap, (Skjdi) null, 28), 3);
                }
                return rHta768t;
            case 1:
                PoseTrack_FyL4l fyL4l = (PoseTrack_FyL4l) this.AAWjF6fH;
                Throwable th = (Throwable) this.QVd7WzeM;
                Throwable th2 = (Throwable) obj;
                synchronized (fyL4l.whjgU) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        try {
                            if (th2 instanceof CancellationException) {
                                th2 = null;
                            }
                            if (th2 != null) {
                                AudioDecodeAAC_Merged.yzolvGg(th, th2);
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    fyL4l.ul9uLJUM = th;
                    bW8tfPp bw8tfpp = fyL4l.rGxYDgGQl;
                    a8tcdL a8tcdl = a8tcdL.ADIKda;
                    bw8tfpp.getClass();
                    bw8tfpp.AAWjF6fH(null, a8tcdl);
                }
                return RHta768t.f6rOkeW;
            case 2:
                PoseTrack_tjtcvTYgF tjtcvtygf = (PoseTrack_tjtcvTYgF) this.AAWjF6fH;
                Kbp5XgXS7 kbp5XgXS7 = (Kbp5XgXS7) this.QVd7WzeM;
                tjtcvtygf.efpUr(obj);
                if (kbp5XgXS7 != null) {
                    kbp5XgXS7.f6rOkeW(obj);
                }
                return RHta768t.f6rOkeW;
            case 3:
                int i4 = 0;
                String str2 = (String) this.QVd7WzeM;
                de0C1i de0c1i = (de0C1i) this.AAWjF6fH;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                float f3 = 0.18f;
                float f4 = 1.0f;
                switch (str2.hashCode()) {
                    case -1422598655:
                        if (str2.equals("repeater_data")) {
                            float whjgU = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            float[] fArr = {0.35f, 0.8f, 0.55f, 0.95f, 0.45f};
                            List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new FLGa5(tIm1TTabZ.LjzdkTaiR), new FLGa5(tIm1TTabZ.IexGxNR), new FLGa5(tIm1TTabZ.jFnKp), new FLGa5(tIm1TTabZ.wG8XtF), new FLGa5(tIm1TTabZ.lfEweIeJ));
                            float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) - (0.38f * min);
                            float intBitsToFloat2 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) - (0.3f * min);
                            float f5 = 0.6f * min;
                            float f6 = 5.0f;
                            float UI_f7 = f5 / 5.0f;
                            int i5 = (int) (whjgU * 5.0f * 1.25f);
                            if (i5 > 5) {
                                i5 = 5;
                            }
                            int i6 = 0;
                            for (int i7 = 5; i6 < i7; i7 = 5) {
                                float f8 = ((i6 + 0.5f) * UI_f7) + intBitsToFloat2;
                                int Ads_i8 = i6 < i5 ? 1 : i4;
                                float Ads_f9 = 0.14f * UI_f7;
                                float f10 = f3;
                                float f11 = f6;
                                int UI_i9 = i5;
                                int i10 = i6;
                                GH189hEdB.u7AVZt5(gH189hEdB, Ads_i8 != 0 ? XcKdE5p6S.nxY6Wnl : XcKdE5p6S.NypfFTf, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(f8 - Ads_f9) & 4294967295L), (Float.floatToRawIntBits((0.16f * min) * fArr[i6]) << 32) | (Float.floatToRawIntBits(0.28f * UI_f7) & 4294967295L), (Float.floatToRawIntBits(Ads_f9) << 32) | (Float.floatToRawIntBits(Ads_f9) & 4294967295L), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                long j2 = ((FLGa5) w1oFEcp8.get(i10)).f6rOkeW;
                                float f12 = UI_f7 * f10;
                                long floatToRawIntBits = Float.floatToRawIntBits((0.2f * min) + intBitsToFloat);
                                int floatToRawIntBits2 = Float.floatToRawIntBits(f8);
                                float f13 = whjgU;
                                float f14 = min;
                                GH189hEdB.nRQYckxJL(gH189hEdB, j2, f12, (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L), Ads_i8 != 0 ? 1.0f : 0.35f, null, Token.DOT);
                                i6 = i10 + 1;
                                whjgU = f13;
                                min = f14;
                                f3 = f10;
                                f6 = f11;
                                i5 = UI_i9;
                                i4 = 0;
                            }
                            float f15 = min;
                            float f16 = f6;
                            float f17 = whjgU;
                            float f18 = intBitsToFloat2 + f5;
                            float f19 = f15 * 0.06f;
                            float intBitsToFloat3 = (Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) - (0.02f * f15);
                            float f20 = 1.0f;
                            float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc((f17 - 0.88f) / 0.12f, TimelineKeyframeEngine.ezDzCv6, 1.0f);
                            int i11 = 0;
                            while (i11 < 5) {
                                float v1apS = (f20 - j8bBm6Bc) * PoseTrack_qaKvrPKX.v1apS((f17 - (i11 / 6.25f)) * f16);
                                float f21 = fArr[i11] * f5;
                                float rj2oTU = PoseTrack_qaKvrPKX.rj2oTU(v1apS);
                                if (rj2oTU < TimelineKeyframeEngine.ezDzCv6) {
                                    rj2oTU = 0.0f;
                                }
                                if (f21 * rj2oTU > 0.5f) {
                                    f = f18;
                                    i = i11;
                                    float f22 = f19 * 0.25f;
                                    GH189hEdB.u7AVZt5(gH189hEdB, ((FLGa5) w1oFEcp8.get(i11)).f6rOkeW, (Float.floatToRawIntBits(v9PYFr2V.wG8XtF(r9, f19, 1.4f, intBitsToFloat3)) << 32) | (Float.floatToRawIntBits(f18 - r10) & 4294967295L), (Float.floatToRawIntBits(f19) << 32) | (Float.floatToRawIntBits(r10) & 4294967295L), (Float.floatToRawIntBits(f22) << 32) | (Float.floatToRawIntBits(f22) & 4294967295L), null, TimelineKeyframeEngine.ezDzCv6, 240);
                                } else {
                                    f = f18;
                                    i = i11;
                                }
                                f18 = f;
                                i11 = i + 1;
                                f20 = 1.0f;
                            }
                            break;
                        }
                        break;
                    case -1422241156:
                        if (str2.equals("repeater_path")) {
                            float whjgU2 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min2 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            long floatToRawIntBits3 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) << 32);
                            for (int i12 = 0; i12 < 8; i12++) {
                                double d = ((i12 / 8.0f) + whjgU2) * 6.2831855f;
                                PoseTrack_qaKvrPKX.u7AVZt5(gH189hEdB, GXIrryl0.pCMOplmOO(floatToRawIntBits3, (Float.floatToRawIntBits((((float) Math.cos(d)) * min2) * 0.34f) << 32) | (Float.floatToRawIntBits(((float) Math.sin(d)) * min2 * 0.22f) & 4294967295L)), min2 * 0.1f, tIm1TTabZ.j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, (((float) Math.atan2(((float) Math.cos(d)) * 0.22f, (-((float) Math.sin(d))) * 0.34f)) * 180.0f) / 3.1415927f, 8);
                            }
                            break;
                        }
                        break;
                    case -1239880202:
                        if (str2.equals("repeater_stagger")) {
                            float whjgU3 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min3 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            ArrayList wZgCypW = PoseTrack_qaKvrPKX.wZgCypW(gH189hEdB, 5, 0.72f);
                            float sqrt = (((float) Math.sqrt(2.0d)) * 4.0f) / 2.0f;
                            int size = wZgCypW.size();
                            int i13 = 0;
                            while (i4 < size) {
                                Object obj3 = wZgCypW.get(i4);
                                i4++;
                                int i14 = i13 + 1;
                                if (i13 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                long j3 = ((GXIrryl0) obj3).f6rOkeW;
                                float f23 = whjgU3;
                                GH189hEdB gH189hEdB2 = gH189hEdB;
                                float j8bBm6Bc2 = EffectDef_p54LN8d.j8bBm6Bc(H6OWkXZ5h.YjE2wtb2(((float) Math.hypot((i13 % 5) - 2.0f, (i13 / 5) - 2.0f)) / sqrt, 0.55f, f23 * 1.25f, 0.25f), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                PoseTrack_qaKvrPKX.u7AVZt5(gH189hEdB2, j3, PoseTrack_qaKvrPKX.rj2oTU(j8bBm6Bc2) * min3 * 0.12f, tIm1TTabZ.lfEweIeJ, (1.0f - EffectDef_p54LN8d.j8bBm6Bc((f23 - 0.88f) / 0.12f, TimelineKeyframeEngine.ezDzCv6, 1.0f)) * j8bBm6Bc2, TimelineKeyframeEngine.ezDzCv6, 16);
                                whjgU3 = f23;
                                i13 = i14;
                                gH189hEdB = gH189hEdB2;
                            }
                            break;
                        }
                        break;
                    case -1151398932:
                        if (str2.equals("repeater_color")) {
                            float whjgU4 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min4 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            List w1oFEcp82 = oq9Xze3p.w1oFEcp8(new FLGa5(tIm1TTabZ.LjzdkTaiR), new FLGa5(tIm1TTabZ.j8bBm6Bc), new FLGa5(tIm1TTabZ.jFnKp), new FLGa5(tIm1TTabZ.vnhhF08tq));
                            ArrayList wZgCypW2 = PoseTrack_qaKvrPKX.wZgCypW(gH189hEdB, 6, 0.74f);
                            int size2 = wZgCypW2.size();
                            int i15 = 0;
                            while (i4 < size2) {
                                Object obj4 = wZgCypW2.get(i4);
                                i4++;
                                int i16 = i15 + 1;
                                if (i15 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                long j4 = ((GXIrryl0) obj4).f6rOkeW;
                                float f24 = (((i15 / 6) + (i15 % 6)) / 10.0f) + whjgU4;
                                float floor = (f24 - ((float) Math.floor(f24))) * w1oFEcp82.size();
                                int i17 = (int) floor;
                                int size3 = i17 % w1oFEcp82.size();
                                PoseTrack_qaKvrPKX.u7AVZt5(gH189hEdB, j4, min4 * 0.1f, Timeline_an1.HyZdy(floor - i17, ((FLGa5) w1oFEcp82.get(size3)).f6rOkeW, ((FLGa5) w1oFEcp82.get((size3 + 1) % w1oFEcp82.size())).f6rOkeW), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                                whjgU4 = whjgU4;
                                min4 = min4;
                                i15 = i16;
                            }
                            break;
                        }
                        break;
                    case -1142157935:
                        if (str2.equals("repeater_morph")) {
                            float whjgU5 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min5 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            ArrayList wZgCypW3 = PoseTrack_qaKvrPKX.wZgCypW(gH189hEdB, 4, 0.6f);
                            long floatToRawIntBits4 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) & 4294967295L);
                            float cos = 0.5f - (((float) Math.cos(whjgU5 * 6.2831855f)) * 0.5f);
                            int size4 = wZgCypW3.size();
                            int i18 = 0;
                            while (i4 < size4) {
                                Object obj5 = wZgCypW3.get(i4);
                                i4++;
                                int i19 = i18 + 1;
                                if (i18 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                long j5 = ((GXIrryl0) obj5).f6rOkeW;
                                float f25 = i18;
                                double size5 = ((f25 * 6.2831855f) / wZgCypW3.size()) - 1.5707964f;
                                float f26 = cos;
                                long pCMOplmOO = GXIrryl0.pCMOplmOO(floatToRawIntBits4, GXIrryl0.ADIKda((Float.floatToRawIntBits((float) Math.sin(size5)) & 4294967295L) | (Float.floatToRawIntBits((float) Math.cos(size5)) << 32), 0.33f * min5));
                                float v1apS2 = PoseTrack_qaKvrPKX.v1apS(EffectDef_p54LN8d.j8bBm6Bc((f26 - ((f25 / wZgCypW3.size()) * 0.35f)) / 0.65f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                                PoseTrack_qaKvrPKX.u7AVZt5(gH189hEdB, GXIrryl0.pCMOplmOO(j5, GXIrryl0.ADIKda(GXIrryl0.HFMOOd6dn(pCMOplmOO, j5), v1apS2)), min5 * 0.11f, tIm1TTabZ.HyZdy, TimelineKeyframeEngine.ezDzCv6, v1apS2 * 90.0f, 8);
                                cos = f26;
                                i18 = i19;
                            }
                            break;
                        }
                        break;
                    case -436781176:
                        if (str2.equals("repeater")) {
                            float whjgU6 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min6 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            long floatToRawIntBits5 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f) << 32);
                            for (int i20 = 13; -1 < i20; i20--) {
                                float f27 = i20 + whjgU6;
                                float f28 = f27 * 26.0f;
                                float efpUr = v9PYFr2V.efpUr(f27, 0.026f, 0.04f, min6);
                                double d2 = (f28 * 6.2831855f) / 360.0f;
                                PoseTrack_qaKvrPKX.kYyJL6z(gH189hEdB, GXIrryl0.pCMOplmOO(floatToRawIntBits5, (Float.floatToRawIntBits(((float) Math.sin(d2)) * efpUr) & 4294967295L) | (Float.floatToRawIntBits(((float) Math.cos(d2)) * efpUr) << 32)), 0.15f * min6 * ((float) Math.pow(0.9300000071525574d, f27)), tIm1TTabZ.LjzdkTaiR, (1.0f - (f27 / 15.0f)) * Math.min(1.0f, f27), f28);
                            }
                            break;
                        }
                        break;
                    case -190756422:
                        if (str2.equals("repeater_randomize")) {
                            float whjgU7 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min7 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            ArrayList wZgCypW4 = PoseTrack_qaKvrPKX.wZgCypW(gH189hEdB, 5, 0.72f);
                            int size6 = wZgCypW4.size();
                            int DataModel_i21 = 0;
                            while (i4 < size6) {
                                Object obj6 = wZgCypW4.get(i4);
                                i4++;
                                int i22 = DataModel_i21 + 1;
                                if (DataModel_i21 < 0) {
                                    oq9Xze3p.Je7HgT();
                                    throw null;
                                }
                                long j6 = ((GXIrryl0) obj6).f6rOkeW;
                                float f29 = whjgU7 * 6.2831855f;
                                int i23 = DataModel_i21 * 2;
                                float K9OlLG = PoseTrack_qaKvrPKX.K9OlLG(i23 + 1);
                                float K9OlLG2 = PoseTrack_qaKvrPKX.K9OlLG(i23 + 2) * 6.2831855f;
                                GH189hEdB gH189hEdB3 = gH189hEdB;
                                PoseTrack_qaKvrPKX.u7AVZt5(gH189hEdB3, GXIrryl0.pCMOplmOO(j6, (Float.floatToRawIntBits((((float) Math.sin((K9OlLG * 6.2831855f) + f29)) * min7) * 0.045f) << 32) | (Float.floatToRawIntBits(((float) Math.cos((f29 * 2.0f) + K9OlLG2)) * min7 * 0.045f) & 4294967295L)), ((PoseTrack_qaKvrPKX.K9OlLG(DataModel_i21 + 40) * 0.35f) + 0.8f) * min7 * 0.1f, tIm1TTabZ.j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, ((float) Math.sin(f29 + K9OlLG2)) * 35.0f, 8);
                                whjgU7 = whjgU7;
                                DataModel_i21 = i22;
                                gH189hEdB = gH189hEdB3;
                            }
                            break;
                        }
                        break;
                    case 146735240:
                        if (str2.equals("repeater_proximity")) {
                            float whjgU8 = PoseTrack_qaKvrPKX.whjgU(de0c1i);
                            float min8 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                            float f30 = whjgU8 * 6.2831855f;
                            long floatToRawIntBits6 = (Float.floatToRawIntBits(v9PYFr2V.wG8XtF((float) Math.cos(f30), min8, 0.24f, Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) / 2.0f)) << 32) | (Float.floatToRawIntBits(v9PYFr2V.wG8XtF((float) Math.sin(f30 * 2.0f), min8, 0.18f, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) / 2.0f)) & 4294967295L);
                            float f31 = 0.26f * min8;
                            ArrayList wZgCypW5 = PoseTrack_qaKvrPKX.wZgCypW(gH189hEdB, 7, 0.78f);
                            int size7 = wZgCypW5.size();
                            int i24 = 0;
                            while (i24 < size7) {
                                Object obj7 = wZgCypW5.get(i24);
                                i24++;
                                long j7 = ((GXIrryl0) obj7).f6rOkeW;
                                float v1apS3 = PoseTrack_qaKvrPKX.v1apS(f4 - (((float) Math.hypot(Float.intBitsToFloat((int) (j7 >> 32)) - Float.intBitsToFloat((int) (floatToRawIntBits6 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)) - Float.intBitsToFloat((int) (floatToRawIntBits6 & 4294967295L)))) / f31));
                                PoseTrack_qaKvrPKX.u7AVZt5(gH189hEdB, j7, v9PYFr2V.efpUr(v1apS3, 1.4f, f4, 0.055f * min8), Timeline_an1.HyZdy(v1apS3, XcKdE5p6S.nxY6Wnl, tIm1TTabZ.LjzdkTaiR), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 24);
                                size7 = size7;
                                f4 = 1.0f;
                                wZgCypW5 = wZgCypW5;
                            }
                            long j8 = XcKdE5p6S.lfEweIeJ;
                            GH189hEdB.nRQYckxJL(gH189hEdB, j8, f31, floatToRawIntBits6, 0.5f, new rt0wCs(gH189hEdB.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 96);
                            GH189hEdB.nRQYckxJL(gH189hEdB, j8, gH189hEdB.JYycKj(2.5f), floatToRawIntBits6, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            break;
                        }
                        break;
                }
                return RHta768t.f6rOkeW;
            case 4:
                nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) this.AAWjF6fH;
                mahuQU2fQ mahuqu2fq = (mahuQU2fQ) this.QVd7WzeM;
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                nmrkhv7x2.getClass();
                double yzolvGg = nmrKhv7X2.yzolvGg(objArr, 0, 0.0d);
                double yzolvGg2 = nmrKhv7X2.yzolvGg(objArr, 1, mahuqu2fq.pCMOplmOO);
                return Double.valueOf(yzolvGg2 != 0.0d ? yzolvGg / yzolvGg2 : 0.0d);
            case 5:
                mahuQU2fQ mahuqu2fq2 = (mahuQU2fQ) this.AAWjF6fH;
                dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return Double.valueOf(nmrKhv7X2.K9OlLG(dlg4i, nmrKhv7X2.yzolvGg(objArr2, 0, mahuqu2fq2.whjgU)));
            case 6:
                wrznDVW wrzndvw = (wrznDVW) this.AAWjF6fH;
                hykPaUvU hykpauvu = (hykPaUvU) this.QVd7WzeM;
                long longValue = ((Long) obj).longValue();
                if (longValue >= wrzndvw.pCMOplmOO) {
                    long j9 = wrzndvw.ADIKda;
                    if (j9 <= 0 || longValue < j9) {
                        j = Timeline_t78RT.vm8bbaTX(hykpauvu, wrzndvw, longValue);
                        return Long.valueOf(j);
                    }
                }
                j = -1;
                return Long.valueOf(j);
            case 7:
                AdiWBdA adiWBdA = (AdiWBdA) this.AAWjF6fH;
                PoseTrack_XWtVkYo xWtVkYo = (PoseTrack_XWtVkYo) this.QVd7WzeM;
                fGWhN fgwhn = (fGWhN) obj;
                fgwhn.getClass();
                fGWhN fgwhn2 = (fGWhN) xWtVkYo.invoke(fgwhn);
                String str3 = fgwhn.whjgU;
                adiWBdA.getClass();
                return AdiWBdA.AAWjF6fH(fgwhn2, str3);
            case 8:
                AdiWBdA adiWBdA2 = (AdiWBdA) this.AAWjF6fH;
                String str4 = (String) this.QVd7WzeM;
                fGWhN fgwhn3 = (fGWhN) obj;
                fgwhn3.getClass();
                fGWhN f6rOkeW = fGWhN.f6rOkeW(fgwhn3, str4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, 253);
                String str5 = fgwhn3.whjgU;
                adiWBdA2.getClass();
                return AdiWBdA.AAWjF6fH(f6rOkeW, str5);
            case 9:
                fGWhN fgwhn4 = (fGWhN) this.AAWjF6fH;
                Float f32 = (Float) this.QVd7WzeM;
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                FibivntCh fibivntCh2 = wrzndvw2.qLct9R1Ik;
                String str6 = fgwhn4.f6rOkeW;
                float floatValue = f32.floatValue();
                str6.getClass();
                if (fibivntCh2 != null && (list = fibivntCh2.f6rOkeW) != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = list.iterator();
                    boolean Ads_z = false;
                    while (it3.hasNext()) {
                        kQodHQ kqodhq3 = (kQodHQ) it3.next();
                        String str7 = kqodhq3.whjgU;
                        List list2 = kqodhq3.ezDzCv6;
                        if (!EffectDef_kpF3wsvz.efpUr(str7, str6) || (EdgpIq2 = EffectDef_p54LN8d.EdgpIq(floatValue, list2)) < 0) {
                            it = it3;
                            kqodhq = kqodhq3;
                        } else {
                            int size8 = list2.size();
                            if (size8 <= i3) {
                                it = it3;
                                obj2 = ecd0vo1o2;
                            } else {
                                String str8 = kqodhq3.ul9uLJUM;
                                List list3 = kqodhq3.l844Z;
                                int size9 = (str8 == null || list3.isEmpty()) ? i3 : list3.size();
                                ArrayList arrayList2 = new ArrayList((size8 - 1) * size9);
                                for (int i25 = 0; i25 < size9; i25++) {
                                    int i26 = 0;
                                    while (i26 < size8) {
                                        if (i26 != EdgpIq2) {
                                            List list4 = kqodhq3.UgSSdblux;
                                            ecd0vo1o = ecd0vo1o2;
                                            int i27 = (i25 * size8) + i26;
                                            it2 = it3;
                                            arrayList2.add((i27 < 0 || i27 >= list4.size()) ? fHqyRIS.AAWjF6fH : list4.get(i27));
                                        } else {
                                            it2 = it3;
                                            ecd0vo1o = ecd0vo1o2;
                                        }
                                        i26++;
                                        it3 = it2;
                                        ecd0vo1o2 = ecd0vo1o;
                                    }
                                }
                                it = it3;
                                ?? EffectDef_r20 = ecd0vo1o2;
                                ArrayList arrayList3 = new ArrayList();
                                int i28 = 0;
                                for (Object obj8 : list2) {
                                    int i29 = i28 + 1;
                                    if (i28 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw EffectDef_r20;
                                    }
                                    ((Number) obj8).floatValue();
                                    if (i28 != EdgpIq2) {
                                        arrayList3.add(obj8);
                                    }
                                    i28 = i29;
                                }
                                obj2 = kQodHQ.f6rOkeW(kqodhq3, arrayList3, EffectDef_r20, arrayList2, 27);
                            }
                            if (obj2 == null) {
                                f2 = floatValue;
                                kqodhq2 = null;
                                Ads_z = true;
                                if (kqodhq2 != null) {
                                    arrayList.add(kqodhq2);
                                }
                                it3 = it;
                                floatValue = f2;
                                ecd0vo1o2 = null;
                                i3 = 1;
                            } else {
                                Ads_z = true;
                                kqodhq = obj2;
                            }
                        }
                        List list5 = kqodhq.l844Z;
                        if (!EffectDef_kpF3wsvz.efpUr(kqodhq.ul9uLJUM, str6) || list5.isEmpty() || (EdgpIq = EffectDef_p54LN8d.EdgpIq(floatValue, list5)) < 0) {
                            f2 = floatValue;
                            kqodhq2 = kqodhq;
                        } else {
                            int size10 = list5.size();
                            if (size10 <= 1) {
                                f2 = floatValue;
                                kqodhq2 = null;
                            } else {
                                int size11 = kqodhq.ezDzCv6.size();
                                ArrayList arrayList4 = new ArrayList((size10 - 1) * size11);
                                int i30 = 0;
                                while (i30 < size10) {
                                    if (i30 != EdgpIq) {
                                        int i31 = 0;
                                        while (i31 < size11) {
                                            List list6 = kqodhq.UgSSdblux;
                                            int i32 = (i30 * size11) + i31;
                                            float f33 = floatValue;
                                            arrayList4.add((i32 < 0 || i32 >= list6.size()) ? fHqyRIS.AAWjF6fH : list6.get(i32));
                                            i31++;
                                            floatValue = f33;
                                        }
                                    }
                                    i30++;
                                    floatValue = floatValue;
                                }
                                f2 = floatValue;
                                ArrayList arrayList5 = new ArrayList();
                                int i33 = 0;
                                for (Object obj9 : list5) {
                                    int i34 = i33 + 1;
                                    if (i33 < 0) {
                                        oq9Xze3p.Je7HgT();
                                        throw null;
                                    }
                                    ((Number) obj9).floatValue();
                                    if (i33 != EdgpIq) {
                                        arrayList5.add(obj9);
                                    }
                                    i33 = i34;
                                }
                                kqodhq2 = kQodHQ.f6rOkeW(kqodhq, null, arrayList5, arrayList4, 15);
                            }
                            if (kqodhq2 != null) {
                                Ads_z = true;
                            }
                            kqodhq2 = null;
                            Ads_z = true;
                            if (kqodhq2 != null) {
                            }
                            it3 = it;
                            floatValue = f2;
                            ecd0vo1o2 = null;
                            i3 = 1;
                        }
                        if (kqodhq2 != kqodhq3) {
                            List list7 = kqodhq2.UgSSdblux;
                            if (!list7.isEmpty()) {
                                Iterator it4 = list7.iterator();
                                while (it4.hasNext()) {
                                    if (!((fHqyRIS) it4.next()).whjgU()) {
                                    }
                                }
                            }
                            kqodhq2 = null;
                        }
                        if (kqodhq2 != null) {
                        }
                        it3 = it;
                        floatValue = f2;
                        ecd0vo1o2 = null;
                        i3 = 1;
                    }
                    if (!Ads_z) {
                        fibivntCh = fibivntCh2;
                    } else if (!arrayList.isEmpty() || !fibivntCh2.whjgU.isEmpty()) {
                        fibivntCh = FibivntCh.f6rOkeW(fibivntCh2, arrayList, null, 2);
                    }
                    return wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, fibivntCh, null, false, null, 1966079);
                }
                fibivntCh = null;
                return wrznDVW.whjgU(wrzndvw2, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, fibivntCh, null, false, null, 1966079);
            case 10:
                String str9 = (String) this.QVd7WzeM;
                fGWhN fgwhn5 = (fGWhN) this.AAWjF6fH;
                wrznDVW wrzndvw3 = (wrznDVW) obj;
                wrzndvw3.getClass();
                eCD0vO1o ecd0vo1o3 = wrzndvw3.VqSO4Lt;
                if (ecd0vo1o3 != null) {
                    List<fGWhN> list8 = ecd0vo1o3.f6rOkeW;
                    ArrayList arrayList6 = new ArrayList(vughN.nRQYckxJL(list8, 10));
                    for (fGWhN fgwhn6 : list8) {
                        if (EffectDef_kpF3wsvz.efpUr(fgwhn6.f6rOkeW, str9)) {
                            fgwhn6 = fgwhn5;
                        }
                        arrayList6.add(fgwhn6);
                    }
                    ecd0vo1o2 = eCD0vO1o.f6rOkeW(ecd0vo1o3, arrayList6, null, 2);
                }
                return wrznDVW.whjgU(wrzndvw3, null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, ecd0vo1o2, null, null, false, null, 2031615);
            case 11:
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) this.AAWjF6fH;
                gmEdy1 gmedy1 = (gmEdy1) this.QVd7WzeM;
                LinkedHashSet linkedHashSet = yu0bm.QVd7WzeM;
                linkedHashSet.remove(gmedy1);
                if (yu0bm.ETXmI && linkedHashSet.isEmpty()) {
                    YZf6FGvH yZf6FGvH = yu0bm.rGxYDgGQl;
                    if (yZf6FGvH != null) {
                        try {
                            ((MLInfer_mFRjVOUR) yZf6FGvH).f6rOkeW.close();
                        } catch (Throwable unused) {
                        }
                    }
                    yu0bm.rGxYDgGQl = null;
                    yu0bm.rj2oTU = null;
                    yu0bm.O6GpiiET = false;
                }
                return RHta768t.f6rOkeW;
            case 12:
                ((YFwnwbi) this.AAWjF6fH).f6rOkeW.setValue(new UcXcJfg((q5Ppg) this.QVd7WzeM, (q5Ppg) obj));
                return RHta768t.f6rOkeW;
            case 13:
                UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) this.AAWjF6fH;
                PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) this.QVd7WzeM;
                long j10 = ((S38d2qAmg) obj).f6rOkeW;
                bo0vakw6.f6rOkeW(1, j2kBrMUc2.ul9uLJUM == m2OfPOg7.AAWjF6fH ? GXIrryl0.whjgU(TimelineKeyframeEngine.ezDzCv6, j10, 1) : GXIrryl0.whjgU(TimelineKeyframeEngine.ezDzCv6, j10, 2));
                return RHta768t.f6rOkeW;
            case 14:
                CxyMMlU[] cxyMMlUArr = (CxyMMlU[]) this.AAWjF6fH;
                List list9 = (List) this.QVd7WzeM;
                int intValue = ((Integer) obj).intValue();
                CxyMMlU cxyMMlU = cxyMMlUArr[intValue];
                return Boolean.valueOf(((Jga6Kqg4) list9.get(intValue)).l844Z && cxyMMlU.f6rOkeW >= 0.5f && cxyMMlU.ul9uLJUM >= 0.01f && cxyMMlU.pCMOplmOO >= 0.01f);
            case 15:
                de0C1i de0c1i2 = (de0C1i) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
                gGXc3OEx ggxc3oex = (gGXc3OEx) obj;
                float floatValue2 = ((Number) de0c1i2.getValue()).floatValue();
                float intBitsToFloat4 = Float.intBitsToFloat((int) (ggxc3oex.f6rOkeW >> 32)) * floatValue2;
                float intBitsToFloat5 = Float.intBitsToFloat((int) (ggxc3oex.f6rOkeW & 4294967295L)) * floatValue2;
                if (Float.intBitsToFloat((int) (((gGXc3OEx) bcoboemnl.getValue()).f6rOkeW >> 32)) != intBitsToFloat4 || Float.intBitsToFloat((int) (((gGXc3OEx) bcoboemnl.getValue()).f6rOkeW & 4294967295L)) != intBitsToFloat5) {
                    bcoboemnl.setValue(new gGXc3OEx((Float.floatToRawIntBits(intBitsToFloat4) << 32) | (Float.floatToRawIntBits(intBitsToFloat5) & 4294967295L)));
                }
                return RHta768t.f6rOkeW;
            case 16:
                EffectDef_gFtJR2g0.BeCsUfuE((GH189hEdB) obj, (EffectDef_ZbzY8) this.AAWjF6fH, ((FLGa5) ((F4tsXcutf) this.QVd7WzeM).ADIKda.get()).f6rOkeW);
                return RHta768t.f6rOkeW;
            case 17:
                l1ghD0sf l1ghd0sf = (l1ghD0sf) obj;
                return l1ghd0sf.whjgU(new PoseTrack_mJxlXbh(i2, new Graphics_HFC7p(((QSmcwHoKz) this.AAWjF6fH).f6rOkeW(l1ghd0sf.ADIKda.l844Z(), l1ghd0sf.ADIKda.getLayoutDirection(), l1ghd0sf), 16, (F4tsXcutf) this.QVd7WzeM)));
            case 18:
                return new UI_fnUWUq((bcOBOeMNL) this.AAWjF6fH, 9, (fz3a4) this.QVd7WzeM);
            case 19:
                Integer num = (Integer) obj;
                return Boolean.valueOf(((boolean[]) this.AAWjF6fH)[num.intValue()] && ((Boolean) ((dLG4I) this.QVd7WzeM).invoke(num)).booleanValue());
            case 20:
                return ul9uLJUM(obj);
            case 21:
                return pCMOplmOO(obj);
            case 22:
                return QVd7WzeM(obj);
            case 23:
                return ETXmI(obj);
            case 24:
                return yzolvGg(obj);
            case 25:
                return LyrUgTu(obj);
            case 26:
                return wZgCypW(obj);
            case 27:
                return K9OlLG(obj);
            case 28:
                return VqSO4Lt(obj);
            default:
                MediaCodec_y40 y40Var = (MediaCodec_y40) this.AAWjF6fH;
                nyClwh3E nyclwh3e = (nyClwh3E) this.QVd7WzeM;
                QgHYEH qgHYEH = (QgHYEH) obj;
                synchronized (((Graphics_eUIIUBuip) y40Var.AAWjF6fH)) {
                    try {
                        boolean f6rOkeW2 = qgHYEH.f6rOkeW();
                        aTQs3 atqs3 = (aTQs3) y40Var.QVd7WzeM;
                        if (f6rOkeW2) {
                        }
                    } finally {
                    }
                }
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ Graphics_HFC7p(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public /* synthetic */ Graphics_HFC7p(Object obj, String str, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = str;
        this.AAWjF6fH = obj;
    }
}
