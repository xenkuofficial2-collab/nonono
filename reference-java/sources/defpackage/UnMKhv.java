package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class UnMKhv extends ml5g8EE implements HZG6iE9 {
    public long AAWjF6fH;
    public long ADIKda;
    public final /* synthetic */ TNPcmWcQq BeCsUfuE;
    public long ETXmI;
    public final /* synthetic */ PoseTrack_o4Evb IexGxNR;
    public final /* synthetic */ TvjUpNBo JDp16;
    public vAoclda6 K9OlLG;
    public Integer LjzdkTaiR;
    public Long LyrUgTu;
    public final /* synthetic */ Graphics_Ug6F1ApM Nz1TwXGk;
    public Long O6GpiiET;
    public long QVd7WzeM;
    public DataModel_EyVXRY VqSO4Lt;
    public int YjE2wtb2;
    public DataModel_TXEfk3 efpUr;
    public final /* synthetic */ MpAp3zo j8bBm6Bc;
    public DataModel_fWKegs kYyJL6z;
    public final /* synthetic */ Graphics_uIY5Upc lfEweIeJ;
    public ArrayList nccOKIk2y;
    public ArrayList qLct9R1Ik;
    public final /* synthetic */ ePIJk3pl rDKpR1;
    public DataModel_TXEfk3 rGxYDgGQl;
    public DataModel_xFIPftT rj2oTU;
    public vAoclda6 u7AVZt5;
    public Long v1apS;
    public final /* synthetic */ EXaioM wDcZsq;
    public int wG8XtF;
    public vAoclda6 wZgCypW;
    public Long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public UnMKhv(EXaioM eXaioM, TvjUpNBo tvjUpNBo, ePIJk3pl epijk3pl, Graphics_uIY5Upc uiy5upc, MpAp3zo mpAp3zo, Graphics_Ug6F1ApM ug6F1ApM, PoseTrack_o4Evb o4evb, TNPcmWcQq tNPcmWcQq, Skjdi skjdi) {
        super(2, skjdi);
        this.wDcZsq = eXaioM;
        this.JDp16 = tvjUpNBo;
        this.rDKpR1 = epijk3pl;
        this.lfEweIeJ = uiy5upc;
        this.j8bBm6Bc = mpAp3zo;
        this.Nz1TwXGk = ug6F1ApM;
        this.IexGxNR = o4evb;
        this.BeCsUfuE = tNPcmWcQq;
    }

    public static final Long ETXmI(ePIJk3pl epijk3pl, long j, boolean Ads_z) {
        if (epijk3pl == null) {
            return null;
        }
        long[] jArr = epijk3pl.ezDzCv6;
        if (!Ads_z) {
            for (long j2 : jArr) {
                if (j2 >= j) {
                    return Long.valueOf(j2);
                }
            }
            return null;
        }
        int length = jArr.length - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            long j3 = jArr[length];
            if (j3 <= j) {
                return Long.valueOf(j3);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final void QVd7WzeM(ArrayList arrayList, DataModel_xFIPftT xfipftt, DataModel_fWKegs fwkegs, Integer num, long j, PoseTrack_o4Evb o4evb, Graphics_Ug6F1ApM ug6F1ApM, TLjlLQ tLjlLQ, boolean Ads_z, long j2) {
        float f;
        float f2;
        arrayList.add(tLjlLQ);
        xfipftt.ADIKda++;
        fwkegs.ADIKda += j2;
        if (num == null || num.intValue() <= 0) {
            f = fwkegs.ADIKda;
            f2 = j;
        } else {
            f = xfipftt.ADIKda;
            f2 = num.intValue();
        }
        o4evb.invoke(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(f / f2, TimelineKeyframeEngine.ezDzCv6, 1.0f)), Boolean.valueOf(Ads_z));
        if (arrayList.size() >= 6) {
            ug6F1ApM.invoke(new ArrayList(arrayList));
            arrayList.clear();
        }
    }

    public static final boolean yzolvGg(TNPcmWcQq tNPcmWcQq, DataModel_TXEfk3 tXEfk3) {
        if (((Boolean) tNPcmWcQq.f6rOkeW()).booleanValue()) {
            tXEfk3.ADIKda = true;
        }
        return tXEfk3.ADIKda;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new UnMKhv(this.wDcZsq, this.JDp16, this.rDKpR1, this.lfEweIeJ, this.j8bBm6Bc, this.Nz1TwXGk, this.IexGxNR, this.BeCsUfuE, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((UnMKhv) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0251, code lost:
    
        if (r15 == null) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x04be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0583 -> B:10:0x0597). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TNPcmWcQq tNPcmWcQq;
        Long ETXmI;
        EXaioM eXaioM;
        int i;
        Long l;
        Graphics_uIY5Upc uiy5upc;
        MpAp3zo mpAp3zo;
        ePIJk3pl epijk3pl;
        int i2;
        TvjUpNBo tvjUpNBo;
        Long l2;
        long j;
        Long l3;
        vAoclda6 vaoclda6;
        Object whjgU;
        long j2;
        PoseTrack_o4Evb o4evb;
        Graphics_uIY5Upc uiy5upc2;
        UnMKhv unMKhv;
        vAoclda6 vaoclda62;
        long j3;
        long j4;
        Long l4;
        vAoclda6 vaoclda63;
        Object whjgU2;
        Long l5;
        int i3;
        dihi0xo dihi0xoVar;
        vAoclda6 vaoclda64;
        Graphics_Ug6F1ApM ug6F1ApM;
        Long l6;
        vAoclda6 vaoclda65;
        EXaioM eXaioM2;
        Integer num;
        cHVQD chvqd;
        int i4;
        long j5;
        long j6;
        long j7;
        DataModel_xFIPftT xfipftt;
        DataModel_fWKegs fwkegs;
        MpAp3zo mpAp3zo2;
        ArrayList arrayList;
        cHVQD chvqd2;
        Object obj2;
        boolean Ads_z;
        Graphics_uIY5Upc uiy5upc3;
        long j8;
        Integer num2;
        int i5;
        Long l7;
        vAoclda6 vaoclda66;
        DataModel_xFIPftT xfipftt2;
        DataModel_fWKegs fwkegs2;
        DataModel_EyVXRY eyVXRY;
        ArrayList arrayList2;
        DataModel_TXEfk3 tXEfk3;
        Object UgSSdblux;
        cHVQD chvqd3;
        DataModel_TXEfk3 tXEfk32;
        Long l8;
        ArrayList arrayList3;
        DataModel_xFIPftT xfipftt3;
        int i6;
        Integer num3;
        DataModel_fWKegs fwkegs3;
        long j9;
        long j10;
        int i7;
        MpAp3zo mpAp3zo3;
        Graphics_uIY5Upc uiy5upc4;
        TNPcmWcQq tNPcmWcQq2;
        PoseTrack_o4Evb o4evb2;
        cHVQD chvqd4;
        DataModel_TXEfk3 tXEfk33;
        long j11;
        DataModel_EyVXRY eyVXRY2;
        Integer num4;
        long j12;
        ArrayList arrayList4;
        Long l9;
        vAoclda6 vaoclda67;
        long j13;
        vAoclda6 vaoclda68;
        Long l10;
        Integer num5;
        ArrayList arrayList5;
        DataModel_fWKegs fwkegs4;
        DataModel_EyVXRY eyVXRY3;
        DataModel_TXEfk3 tXEfk34;
        long j14;
        DataModel_xFIPftT xfipftt4;
        PoseTrack_o4Evb o4evb3;
        Graphics_Ug6F1ApM ug6F1ApM2;
        DataModel_EyVXRY eyVXRY4;
        DataModel_TXEfk3 tXEfk35;
        Integer num6;
        long j15;
        vAoclda6 vaoclda69;
        DataModel_EyVXRY eyVXRY5;
        int Ads_i8;
        long j16;
        long longValue;
        Long l11;
        DataModel_fWKegs fwkegs5;
        ArrayList arrayList6;
        DataModel_xFIPftT xfipftt5;
        DataModel_TXEfk3 tXEfk36;
        MpAp3zo mpAp3zo4;
        UnMKhv unMKhv2 = this;
        int UI_i9 = unMKhv2.YjE2wtb2;
        Graphics_Ug6F1ApM ug6F1ApM3 = unMKhv2.Nz1TwXGk;
        PoseTrack_o4Evb o4evb4 = unMKhv2.IexGxNR;
        Graphics_uIY5Upc uiy5upc5 = unMKhv2.lfEweIeJ;
        EXaioM eXaioM3 = unMKhv2.wDcZsq;
        TNPcmWcQq tNPcmWcQq3 = unMKhv2.BeCsUfuE;
        ePIJk3pl epijk3pl2 = unMKhv2.rDKpR1;
        TvjUpNBo tvjUpNBo2 = unMKhv2.JDp16;
        MpAp3zo mpAp3zo5 = unMKhv2.j8bBm6Bc;
        cHVQD chvqd5 = cHVQD.ADIKda;
        if (UI_i9 == 0) {
            tNPcmWcQq = tNPcmWcQq3;
            UI_s6jImW7A.rGxYDgGQl(obj);
            Long ezDzCv6 = eXaioM3.ezDzCv6();
            if (ezDzCv6 == null) {
                long j17 = tvjUpNBo2.f6rOkeW;
                return new dihi0xo(j17, j17);
            }
            long longValue2 = ezDzCv6.longValue();
            Long l12 = tvjUpNBo2.ezDzCv6;
            ETXmI = l12 != null ? ETXmI(epijk3pl2, l12.longValue(), true) : null;
            Long l13 = tvjUpNBo2.ul9uLJUM;
            eXaioM = eXaioM3;
            if (l13 != null) {
                long longValue3 = l13.longValue();
                i = 0;
                l = ETXmI(epijk3pl2, longValue3, false);
            } else {
                i = 0;
                l = null;
            }
            if (ETXmI != null) {
                epijk3pl = epijk3pl2;
                long longValue4 = ETXmI.longValue();
                unMKhv2.yzolvGg = ETXmI;
                unMKhv2.LyrUgTu = l;
                unMKhv2.ADIKda = longValue2;
                unMKhv2.AAWjF6fH = longValue4;
                unMKhv2.wG8XtF = i;
                unMKhv2.YjE2wtb2 = 1;
                mpAp3zo = mpAp3zo5;
                i2 = 1;
                uiy5upc = uiy5upc5;
                tvjUpNBo = tvjUpNBo2;
                whjgU = Graphics_uIY5Upc.whjgU(uiy5upc, unMKhv2.j8bBm6Bc, unMKhv2.rDKpR1, longValue4, unMKhv2);
                if (whjgU != chvqd5) {
                    j2 = longValue2;
                }
                return chvqd5;
            }
            uiy5upc = uiy5upc5;
            mpAp3zo = mpAp3zo5;
            epijk3pl = epijk3pl2;
            i2 = 1;
            tvjUpNBo = tvjUpNBo2;
            l2 = ETXmI;
            j = longValue2;
            l3 = l;
            vaoclda6 = null;
            if (l3 != null) {
                long j18 = j;
                o4evb = o4evb4;
                uiy5upc2 = uiy5upc;
                unMKhv = unMKhv2;
                vaoclda62 = null;
                j3 = j18;
                if (tvjUpNBo.whjgU) {
                }
                DataModel_EyVXRY eyVXRY6 = new DataModel_EyVXRY();
                dihi0xoVar = eXaioM.UgSSdblux;
                if (dihi0xoVar != null) {
                }
                dihi0xoVar = new dihi0xo(j3, j3);
                eyVXRY6.ADIKda = dihi0xoVar;
                ArrayList arrayList7 = new ArrayList();
                vaoclda64 = vaoclda62;
                DataModel_xFIPftT xfipftt6 = new DataModel_xFIPftT();
                Long l14 = l2;
                DataModel_TXEfk3 tXEfk37 = new DataModel_TXEfk3();
                ug6F1ApM = ug6F1ApM3;
                if (i3 != 0) {
                }
                if (i3 != 0) {
                }
                if (epijk3pl != null) {
                }
                long j19 = 0;
                if (l6 != null) {
                }
                if (l3 != null) {
                }
                j7 = j6 + j19;
                if (j7 < 1) {
                }
                DataModel_fWKegs fwkegs6 = new DataModel_fWKegs();
                if (i4 != 0) {
                }
                j8 = j3;
                num2 = num;
                i5 = i4;
                l7 = l3;
                vaoclda66 = vaoclda65;
                xfipftt2 = xfipftt;
                fwkegs2 = fwkegs;
                eyVXRY = eyVXRY6;
                arrayList2 = arrayList;
                tXEfk3 = tXEfk37;
                if (tXEfk3.ADIKda) {
                }
                unMKhv2 = unMKhv;
                i7 = i5;
                DataModel_TXEfk3 tXEfk38 = tXEfk3;
                mpAp3zo3 = mpAp3zo2;
                uiy5upc4 = uiy5upc3;
                tNPcmWcQq2 = tNPcmWcQq;
                o4evb2 = o4evb;
                chvqd4 = chvqd2;
                tXEfk33 = tXEfk38;
                j11 = j8;
                eyVXRY2 = eyVXRY;
                num4 = num2;
                j12 = j7;
                arrayList4 = arrayList2;
                l9 = l7;
                vaoclda67 = vaoclda64;
                if (tXEfk33.ADIKda) {
                }
                o4evb3 = o4evb2;
                ug6F1ApM2 = ug6F1ApM;
                eyVXRY4 = eyVXRY2;
                if (!arrayList4.isEmpty()) {
                }
                if (!tXEfk33.ADIKda) {
                }
                return eyVXRY4.ADIKda;
            }
            vAoclda6 vaoclda610 = vaoclda6;
            long longValue5 = l3.longValue();
            unMKhv2.yzolvGg = l2;
            unMKhv2.LyrUgTu = l3;
            unMKhv2.wZgCypW = vaoclda610;
            unMKhv2.ADIKda = j;
            unMKhv2.AAWjF6fH = longValue5;
            o4evb = o4evb4;
            unMKhv2.wG8XtF = 0;
            unMKhv2.YjE2wtb2 = 2;
            j4 = j;
            l4 = l2;
            vaoclda63 = vaoclda610;
            whjgU2 = Graphics_uIY5Upc.whjgU(uiy5upc, unMKhv2.j8bBm6Bc, unMKhv2.rDKpR1, longValue5, unMKhv2);
            uiy5upc2 = uiy5upc;
            unMKhv = unMKhv2;
            if (whjgU2 != chvqd5) {
                l5 = l3;
                vaoclda62 = (vAoclda6) whjgU2;
                l3 = l5;
                l2 = l4;
                j3 = j4;
                vaoclda6 = vaoclda63;
                if (tvjUpNBo.whjgU) {
                }
                DataModel_EyVXRY eyVXRY62 = new DataModel_EyVXRY();
                dihi0xoVar = eXaioM.UgSSdblux;
                if (dihi0xoVar != null) {
                }
                dihi0xoVar = new dihi0xo(j3, j3);
                eyVXRY62.ADIKda = dihi0xoVar;
                ArrayList arrayList72 = new ArrayList();
                vaoclda64 = vaoclda62;
                DataModel_xFIPftT xfipftt62 = new DataModel_xFIPftT();
                Long l142 = l2;
                DataModel_TXEfk3 tXEfk372 = new DataModel_TXEfk3();
                ug6F1ApM = ug6F1ApM3;
                if (i3 != 0) {
                }
                if (i3 != 0) {
                }
                if (epijk3pl != null) {
                }
                long j192 = 0;
                if (l6 != null) {
                }
                if (l3 != null) {
                }
                j7 = j6 + j192;
                if (j7 < 1) {
                }
                DataModel_fWKegs fwkegs62 = new DataModel_fWKegs();
                if (i4 != 0) {
                }
                j8 = j3;
                num2 = num;
                i5 = i4;
                l7 = l3;
                vaoclda66 = vaoclda65;
                xfipftt2 = xfipftt;
                fwkegs2 = fwkegs;
                eyVXRY = eyVXRY62;
                arrayList2 = arrayList;
                tXEfk3 = tXEfk372;
                if (tXEfk3.ADIKda) {
                }
                unMKhv2 = unMKhv;
                i7 = i5;
                DataModel_TXEfk3 tXEfk382 = tXEfk3;
                mpAp3zo3 = mpAp3zo2;
                uiy5upc4 = uiy5upc3;
                tNPcmWcQq2 = tNPcmWcQq;
                o4evb2 = o4evb;
                chvqd4 = chvqd2;
                tXEfk33 = tXEfk382;
                j11 = j8;
                eyVXRY2 = eyVXRY;
                num4 = num2;
                j12 = j7;
                arrayList4 = arrayList2;
                l9 = l7;
                vaoclda67 = vaoclda64;
                if (tXEfk33.ADIKda) {
                }
                o4evb3 = o4evb2;
                ug6F1ApM2 = ug6F1ApM;
                eyVXRY4 = eyVXRY2;
                if (!arrayList4.isEmpty()) {
                }
                if (!tXEfk33.ADIKda) {
                }
                return eyVXRY4.ADIKda;
            }
            return chvqd5;
        }
        if (UI_i9 != 1) {
            if (UI_i9 == 2) {
                tNPcmWcQq = tNPcmWcQq3;
                long j20 = unMKhv2.ADIKda;
                vAoclda6 vaoclda611 = unMKhv2.wZgCypW;
                l5 = unMKhv2.LyrUgTu;
                Long l15 = unMKhv2.yzolvGg;
                UI_s6jImW7A.rGxYDgGQl(obj);
                j4 = j20;
                mpAp3zo = mpAp3zo5;
                o4evb = o4evb4;
                uiy5upc2 = uiy5upc5;
                l4 = l15;
                i2 = 1;
                vaoclda63 = vaoclda611;
                unMKhv = unMKhv2;
                eXaioM = eXaioM3;
                epijk3pl = epijk3pl2;
                tvjUpNBo = tvjUpNBo2;
                whjgU2 = obj;
                vaoclda62 = (vAoclda6) whjgU2;
                l3 = l5;
                l2 = l4;
                j3 = j4;
                vaoclda6 = vaoclda63;
                i3 = (!tvjUpNBo.whjgU || (tvjUpNBo.ezDzCv6 != null && vaoclda6 == null) || (tvjUpNBo.ul9uLJUM != null && vaoclda62 == null)) ? i2 : 0;
                DataModel_EyVXRY eyVXRY622 = new DataModel_EyVXRY();
                dihi0xoVar = eXaioM.UgSSdblux;
                if (dihi0xoVar != null) {
                    if (i3 != 0 || !dihi0xoVar.f6rOkeW(j3)) {
                        dihi0xoVar = null;
                    }
                }
                dihi0xoVar = new dihi0xo(j3, j3);
                eyVXRY622.ADIKda = dihi0xoVar;
                ArrayList arrayList722 = new ArrayList();
                vaoclda64 = vaoclda62;
                DataModel_xFIPftT xfipftt622 = new DataModel_xFIPftT();
                Long l1422 = l2;
                DataModel_TXEfk3 tXEfk3722 = new DataModel_TXEfk3();
                ug6F1ApM = ug6F1ApM3;
                l6 = i3 != 0 ? new Long(j3) : l1422;
                if (i3 != 0) {
                    l3 = new Long(j3);
                }
                if (epijk3pl != null) {
                    long[] jArr = epijk3pl.ezDzCv6;
                    vaoclda65 = vaoclda6;
                    eXaioM2 = eXaioM;
                    int i10 = 0;
                    for (long DataModel_j21 : jArr) {
                        if ((i3 != 0 && DataModel_j21 == j3) || ((l6 != null && DataModel_j21 > l6.longValue()) || (l3 != null && DataModel_j21 < l3.longValue()))) {
                            i10++;
                        }
                    }
                    num = new Integer(i10);
                } else {
                    vaoclda65 = vaoclda6;
                    eXaioM2 = eXaioM;
                    num = null;
                }
                long j1922 = 0;
                if (l6 != null) {
                    chvqd = chvqd5;
                    i4 = i3;
                    j5 = mpAp3zo.l844Z - l6.longValue();
                } else {
                    chvqd = chvqd5;
                    i4 = i3;
                    j5 = 0;
                }
                if (l3 != null) {
                    j6 = j5;
                    j1922 = l3.longValue() - mpAp3zo.ul9uLJUM;
                } else {
                    j6 = j5;
                }
                j7 = j6 + j1922;
                if (j7 < 1) {
                    j7 = 1;
                }
                DataModel_fWKegs fwkegs622 = new DataModel_fWKegs();
                if (i4 != 0) {
                    int i11 = i4;
                    TNPcmWcQq tNPcmWcQq4 = tNPcmWcQq;
                    if (!yzolvGg(tNPcmWcQq4, tXEfk3722)) {
                        tNPcmWcQq = tNPcmWcQq4;
                        unMKhv.yzolvGg = null;
                        unMKhv.LyrUgTu = null;
                        unMKhv.wZgCypW = null;
                        unMKhv.K9OlLG = null;
                        unMKhv.VqSO4Lt = eyVXRY622;
                        unMKhv.qLct9R1Ik = arrayList722;
                        unMKhv.rj2oTU = xfipftt622;
                        unMKhv.rGxYDgGQl = tXEfk3722;
                        unMKhv.O6GpiiET = l6;
                        unMKhv.v1apS = l3;
                        unMKhv.LjzdkTaiR = num;
                        unMKhv.kYyJL6z = fwkegs622;
                        unMKhv.ADIKda = j3;
                        unMKhv.wG8XtF = i11;
                        unMKhv.AAWjF6fH = j7;
                        unMKhv.YjE2wtb2 = 3;
                        UgSSdblux = uiy5upc2.UgSSdblux(mpAp3zo, j3, unMKhv);
                        chvqd3 = chvqd;
                        if (UgSSdblux == chvqd3) {
                            return chvqd3;
                        }
                        tXEfk32 = tXEfk3722;
                        l8 = l6;
                        eyVXRY = eyVXRY622;
                        l7 = l3;
                        arrayList3 = arrayList722;
                        uiy5upc5 = uiy5upc2;
                        xfipftt3 = xfipftt622;
                        i6 = i11;
                        num3 = num;
                        long j22 = j3;
                        fwkegs3 = fwkegs622;
                        j9 = j22;
                        j10 = j7;
                        XaeDjnlqw xaeDjnlqw = (XaeDjnlqw) UgSSdblux;
                        cHVQD chvqd6 = chvqd3;
                        long j23 = j9;
                        MpAp3zo mpAp3zo6 = mpAp3zo;
                        Ads_z = false;
                        DataModel_yluye ul9uLJUM = uiy5upc5.ul9uLJUM(unMKhv.j8bBm6Bc, eXaioM2, xaeDjnlqw, j23, null, null);
                        uiy5upc3 = uiy5upc5;
                        TLjlLQ tLjlLQ = (TLjlLQ) ul9uLJUM.ADIKda;
                        vaoclda64 = (vAoclda6) ul9uLJUM.AAWjF6fH;
                        obj2 = null;
                        mpAp3zo2 = mpAp3zo6;
                        arrayList2 = arrayList3;
                        DataModel_fWKegs fwkegs7 = fwkegs3;
                        num2 = num3;
                        chvqd2 = chvqd6;
                        QVd7WzeM(arrayList2, xfipftt3, fwkegs7, num2, j10, o4evb, ug6F1ApM, tLjlLQ, true, 0L);
                        xfipftt2 = xfipftt3;
                        fwkegs2 = fwkegs7;
                        j7 = j10;
                        vaoclda66 = vaoclda64;
                        j8 = j23;
                        tXEfk3 = tXEfk32;
                        i5 = i6;
                        l6 = l8;
                        if (tXEfk3.ADIKda) {
                        }
                        unMKhv2 = unMKhv;
                        i7 = i5;
                        DataModel_TXEfk3 tXEfk3822 = tXEfk3;
                        mpAp3zo3 = mpAp3zo2;
                        uiy5upc4 = uiy5upc3;
                        tNPcmWcQq2 = tNPcmWcQq;
                        o4evb2 = o4evb;
                        chvqd4 = chvqd2;
                        tXEfk33 = tXEfk3822;
                        j11 = j8;
                        eyVXRY2 = eyVXRY;
                        num4 = num2;
                        j12 = j7;
                        arrayList4 = arrayList2;
                        l9 = l7;
                        vaoclda67 = vaoclda64;
                        if (tXEfk33.ADIKda) {
                        }
                        o4evb3 = o4evb2;
                        ug6F1ApM2 = ug6F1ApM;
                        eyVXRY4 = eyVXRY2;
                        if (!arrayList4.isEmpty()) {
                        }
                        if (!tXEfk33.ADIKda) {
                        }
                        return eyVXRY4.ADIKda;
                    }
                    tNPcmWcQq = tNPcmWcQq4;
                    i4 = i11;
                    arrayList = arrayList722;
                    chvqd2 = chvqd;
                    Ads_z = false;
                    xfipftt = xfipftt622;
                    uiy5upc3 = uiy5upc2;
                    fwkegs = fwkegs622;
                    mpAp3zo2 = mpAp3zo;
                    obj2 = null;
                } else {
                    xfipftt = xfipftt622;
                    fwkegs = fwkegs622;
                    mpAp3zo2 = mpAp3zo;
                    arrayList = arrayList722;
                    chvqd2 = chvqd;
                    obj2 = null;
                    Ads_z = false;
                    uiy5upc3 = uiy5upc2;
                }
                j8 = j3;
                num2 = num;
                i5 = i4;
                l7 = l3;
                vaoclda66 = vaoclda65;
                xfipftt2 = xfipftt;
                fwkegs2 = fwkegs;
                eyVXRY = eyVXRY622;
                arrayList2 = arrayList;
                tXEfk3 = tXEfk3722;
                if (tXEfk3.ADIKda) {
                }
                unMKhv2 = unMKhv;
                i7 = i5;
                DataModel_TXEfk3 tXEfk38222 = tXEfk3;
                mpAp3zo3 = mpAp3zo2;
                uiy5upc4 = uiy5upc3;
                tNPcmWcQq2 = tNPcmWcQq;
                o4evb2 = o4evb;
                chvqd4 = chvqd2;
                tXEfk33 = tXEfk38222;
                j11 = j8;
                eyVXRY2 = eyVXRY;
                num4 = num2;
                j12 = j7;
                arrayList4 = arrayList2;
                l9 = l7;
                vaoclda67 = vaoclda64;
                if (tXEfk33.ADIKda) {
                }
                o4evb3 = o4evb2;
                ug6F1ApM2 = ug6F1ApM;
                eyVXRY4 = eyVXRY2;
                if (!arrayList4.isEmpty()) {
                }
                if (!tXEfk33.ADIKda) {
                }
                return eyVXRY4.ADIKda;
            }
            if (UI_i9 == 3) {
                tNPcmWcQq = tNPcmWcQq3;
                long j24 = unMKhv2.AAWjF6fH;
                int i12 = unMKhv2.wG8XtF;
                j9 = unMKhv2.ADIKda;
                DataModel_fWKegs fwkegs8 = unMKhv2.kYyJL6z;
                Integer num7 = unMKhv2.LjzdkTaiR;
                Long l16 = unMKhv2.v1apS;
                Long l17 = unMKhv2.O6GpiiET;
                DataModel_TXEfk3 tXEfk39 = unMKhv2.rGxYDgGQl;
                DataModel_xFIPftT xfipftt7 = unMKhv2.rj2oTU;
                ArrayList arrayList8 = unMKhv2.qLct9R1Ik;
                DataModel_EyVXRY eyVXRY7 = unMKhv2.VqSO4Lt;
                UI_s6jImW7A.rGxYDgGQl(obj);
                i6 = i12;
                l8 = l17;
                eXaioM2 = eXaioM3;
                l7 = l16;
                tXEfk32 = tXEfk39;
                i2 = 1;
                eyVXRY = eyVXRY7;
                xfipftt3 = xfipftt7;
                unMKhv = unMKhv2;
                chvqd3 = chvqd5;
                j10 = j24;
                UgSSdblux = obj;
                o4evb = o4evb4;
                num3 = num7;
                mpAp3zo = mpAp3zo5;
                fwkegs3 = fwkegs8;
                arrayList3 = arrayList8;
                ug6F1ApM = ug6F1ApM3;
                XaeDjnlqw xaeDjnlqw2 = (XaeDjnlqw) UgSSdblux;
                cHVQD chvqd62 = chvqd3;
                long j232 = j9;
                MpAp3zo mpAp3zo62 = mpAp3zo;
                Ads_z = false;
                DataModel_yluye ul9uLJUM2 = uiy5upc5.ul9uLJUM(unMKhv.j8bBm6Bc, eXaioM2, xaeDjnlqw2, j232, null, null);
                uiy5upc3 = uiy5upc5;
                TLjlLQ tLjlLQ2 = (TLjlLQ) ul9uLJUM2.ADIKda;
                vaoclda64 = (vAoclda6) ul9uLJUM2.AAWjF6fH;
                obj2 = null;
                mpAp3zo2 = mpAp3zo62;
                arrayList2 = arrayList3;
                DataModel_fWKegs fwkegs72 = fwkegs3;
                num2 = num3;
                chvqd2 = chvqd62;
                QVd7WzeM(arrayList2, xfipftt3, fwkegs72, num2, j10, o4evb, ug6F1ApM, tLjlLQ2, true, 0L);
                xfipftt2 = xfipftt3;
                fwkegs2 = fwkegs72;
                j7 = j10;
                vaoclda66 = vaoclda64;
                j8 = j232;
                tXEfk3 = tXEfk32;
                i5 = i6;
                l6 = l8;
                if (!tXEfk3.ADIKda || l6 == null || vaoclda66 == null) {
                    unMKhv2 = unMKhv;
                    i7 = i5;
                    DataModel_TXEfk3 tXEfk382222 = tXEfk3;
                    mpAp3zo3 = mpAp3zo2;
                    uiy5upc4 = uiy5upc3;
                    tNPcmWcQq2 = tNPcmWcQq;
                    o4evb2 = o4evb;
                    chvqd4 = chvqd2;
                    tXEfk33 = tXEfk382222;
                    j11 = j8;
                    eyVXRY2 = eyVXRY;
                    num4 = num2;
                    j12 = j7;
                    arrayList4 = arrayList2;
                    l9 = l7;
                    vaoclda67 = vaoclda64;
                    if (tXEfk33.ADIKda) {
                    }
                    o4evb3 = o4evb2;
                    ug6F1ApM2 = ug6F1ApM;
                    eyVXRY4 = eyVXRY2;
                    if (!arrayList4.isEmpty()) {
                    }
                    if (!tXEfk33.ADIKda) {
                    }
                    return eyVXRY4.ADIKda;
                }
                DataModel_EyVXRY eyVXRY8 = new DataModel_EyVXRY();
                eyVXRY8.ADIKda = vaoclda66;
                int i13 = i5;
                Graphics_uIY5Upc uiy5upc6 = uiy5upc3;
                j13 = j7;
                DataModel_fWKegs fwkegs9 = new DataModel_fWKegs();
                ArrayList arrayList9 = arrayList2;
                fwkegs9.ADIKda = l6.longValue();
                String str = mpAp3zo2.f6rOkeW;
                long longValue6 = l6.longValue() + 1;
                long j25 = mpAp3zo2.l844Z;
                vaoclda68 = vaoclda64;
                TNPcmWcQq tNPcmWcQq5 = tNPcmWcQq;
                PoseTrack_o4Evb o4evb5 = o4evb;
                DataModel_EyVXRY eyVXRY9 = eyVXRY;
                l10 = l7;
                MpAp3zo mpAp3zo7 = mpAp3zo2;
                num5 = num2;
                ONYEj7 oNYEj7 = new ONYEj7(uiy5upc6, mpAp3zo7, eXaioM2, eyVXRY8, fwkegs9, eyVXRY9, tNPcmWcQq5, tXEfk3, arrayList9, xfipftt2, fwkegs2, num5, j13, o4evb5, ug6F1ApM, null);
                o4evb2 = o4evb5;
                DataModel_TXEfk3 tXEfk310 = tXEfk3;
                unMKhv.yzolvGg = null;
                unMKhv.LyrUgTu = null;
                unMKhv.wZgCypW = null;
                unMKhv.K9OlLG = vaoclda68;
                unMKhv.VqSO4Lt = eyVXRY9;
                unMKhv.qLct9R1Ik = arrayList9;
                unMKhv.rj2oTU = xfipftt2;
                unMKhv.rGxYDgGQl = tXEfk310;
                unMKhv.O6GpiiET = null;
                unMKhv.v1apS = l10;
                unMKhv.LjzdkTaiR = num5;
                unMKhv.kYyJL6z = fwkegs2;
                unMKhv.u7AVZt5 = null;
                unMKhv.nccOKIk2y = null;
                long j26 = j8;
                unMKhv.ADIKda = j26;
                unMKhv.wG8XtF = i13;
                unMKhv.AAWjF6fH = j13;
                unMKhv.YjE2wtb2 = 4;
                i7 = i13;
                UnMKhv unMKhv3 = unMKhv;
                uiy5upc4 = uiy5upc6;
                tNPcmWcQq2 = tNPcmWcQq5;
                mpAp3zo3 = mpAp3zo7;
                arrayList5 = arrayList9;
                Object l844Z = uiy5upc4.l844Z(str, longValue6, j25, oNYEj7, unMKhv3);
                unMKhv2 = unMKhv3;
                chvqd4 = chvqd2;
                if (l844Z == chvqd4) {
                    return chvqd4;
                }
                fwkegs4 = fwkegs2;
                eyVXRY3 = eyVXRY9;
                tXEfk34 = tXEfk310;
                j14 = j26;
                xfipftt4 = xfipftt2;
                if (!tXEfk34.ADIKda) {
                }
                eyVXRY2 = eyVXRY3;
                fwkegs2 = fwkegs4;
                tXEfk33 = tXEfk34;
                j11 = j14;
                xfipftt2 = xfipftt4;
                num4 = num5;
                j12 = j13;
                arrayList4 = arrayList5;
                vaoclda67 = vaoclda68;
                l9 = l10;
                if (tXEfk33.ADIKda) {
                }
                o4evb3 = o4evb2;
                ug6F1ApM2 = ug6F1ApM;
                eyVXRY4 = eyVXRY2;
                if (!arrayList4.isEmpty()) {
                }
                if (!tXEfk33.ADIKda) {
                }
                return eyVXRY4.ADIKda;
            }
            if (UI_i9 == 4) {
                long j27 = unMKhv2.AAWjF6fH;
                int i14 = unMKhv2.wG8XtF;
                long j28 = unMKhv2.ADIKda;
                fwkegs4 = unMKhv2.kYyJL6z;
                Integer num8 = unMKhv2.LjzdkTaiR;
                Long l18 = unMKhv2.v1apS;
                DataModel_TXEfk3 tXEfk311 = unMKhv2.rGxYDgGQl;
                DataModel_xFIPftT xfipftt8 = unMKhv2.rj2oTU;
                ArrayList arrayList10 = unMKhv2.qLct9R1Ik;
                xfipftt4 = xfipftt8;
                DataModel_EyVXRY eyVXRY10 = unMKhv2.VqSO4Lt;
                vAoclda6 vaoclda612 = unMKhv2.K9OlLG;
                UI_s6jImW7A.rGxYDgGQl(obj);
                vaoclda68 = vaoclda612;
                i7 = i14;
                chvqd4 = chvqd5;
                ug6F1ApM = ug6F1ApM3;
                uiy5upc4 = uiy5upc5;
                eXaioM2 = eXaioM3;
                l10 = l18;
                tNPcmWcQq2 = tNPcmWcQq3;
                arrayList5 = arrayList10;
                mpAp3zo3 = mpAp3zo5;
                tXEfk34 = tXEfk311;
                j13 = j27;
                eyVXRY3 = eyVXRY10;
                Ads_z = false;
                o4evb2 = o4evb4;
                j14 = j28;
                num5 = num8;
                i2 = 1;
                if (!tXEfk34.ADIKda) {
                    eyVXRY3.ADIKda = dihi0xo.whjgU((dihi0xo) eyVXRY3.ADIKda, 0L, mpAp3zo3.l844Z, 1);
                }
                eyVXRY2 = eyVXRY3;
                fwkegs2 = fwkegs4;
                tXEfk33 = tXEfk34;
                j11 = j14;
                xfipftt2 = xfipftt4;
                num4 = num5;
                j12 = j13;
                arrayList4 = arrayList5;
                vaoclda67 = vaoclda68;
                l9 = l10;
                if (!tXEfk33.ADIKda || l9 == null || vaoclda67 == null) {
                    o4evb3 = o4evb2;
                    ug6F1ApM2 = ug6F1ApM;
                    eyVXRY4 = eyVXRY2;
                    if (!arrayList4.isEmpty()) {
                    }
                    if (!tXEfk33.ADIKda) {
                    }
                    return eyVXRY4.ADIKda;
                }
                tXEfk35 = tXEfk33;
                num6 = num4;
                j15 = j12;
                vaoclda69 = vaoclda67;
                eyVXRY5 = eyVXRY2;
                Ads_i8 = i7;
                j16 = j11;
                longValue = l9.longValue();
                l11 = l9;
                fwkegs5 = fwkegs2;
                arrayList6 = arrayList4;
                xfipftt5 = xfipftt2;
                if (longValue > mpAp3zo3.ul9uLJUM) {
                }
                o4evb3 = o4evb2;
                ug6F1ApM2 = ug6F1ApM;
                arrayList4 = arrayList6;
                l9 = l11;
                tXEfk33 = tXEfk35;
                eyVXRY4 = eyVXRY5;
                if (!arrayList4.isEmpty()) {
                }
                if (!tXEfk33.ADIKda) {
                }
                return eyVXRY4.ADIKda;
            }
            if (UI_i9 != 5) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j29 = unMKhv2.ETXmI;
            long j30 = unMKhv2.QVd7WzeM;
            long j31 = unMKhv2.AAWjF6fH;
            int i15 = unMKhv2.wG8XtF;
            long j32 = unMKhv2.ADIKda;
            DataModel_TXEfk3 tXEfk312 = unMKhv2.efpUr;
            ArrayList arrayList11 = unMKhv2.nccOKIk2y;
            vAoclda6 vaoclda613 = unMKhv2.u7AVZt5;
            DataModel_fWKegs fwkegs10 = unMKhv2.kYyJL6z;
            Integer num9 = unMKhv2.LjzdkTaiR;
            Long l19 = unMKhv2.v1apS;
            DataModel_TXEfk3 tXEfk313 = unMKhv2.rGxYDgGQl;
            DataModel_xFIPftT xfipftt9 = unMKhv2.rj2oTU;
            ArrayList arrayList12 = unMKhv2.qLct9R1Ik;
            DataModel_EyVXRY eyVXRY11 = unMKhv2.VqSO4Lt;
            UI_s6jImW7A.rGxYDgGQl(obj);
            MpAp3zo mpAp3zo8 = mpAp3zo5;
            Ads_i8 = i15;
            TNPcmWcQq tNPcmWcQq6 = tNPcmWcQq3;
            long j33 = j32;
            vAoclda6 vaoclda614 = vaoclda613;
            Integer num10 = num9;
            Long Billing_l20 = l19;
            i2 = 1;
            eyVXRY5 = eyVXRY11;
            UnMKhv unMKhv4 = unMKhv2;
            ug6F1ApM = ug6F1ApM3;
            eXaioM2 = eXaioM3;
            DataModel_TXEfk3 tXEfk314 = tXEfk313;
            cHVQD chvqd7 = chvqd5;
            long j34 = j31;
            DataModel_xFIPftT xfipftt10 = xfipftt9;
            DataModel_fWKegs fwkegs11 = fwkegs10;
            longValue = j29;
            arrayList4 = arrayList12;
            Ads_z = false;
            o4evb2 = o4evb4;
            DataModel_TXEfk3 tXEfk315 = tXEfk312;
            ArrayList arrayList13 = arrayList11;
            if (tXEfk314.ADIKda) {
                arrayList13.getClass();
                Iterator it = new MLssvD(arrayList13).iterator();
                vAoclda6 vaoclda615 = vaoclda614;
                long j35 = j30;
                while (true) {
                    ListIterator listIterator = (ListIterator) ((rjm8YnxOG) it).AAWjF6fH;
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    DataModel_yluye yluyeVar = (DataModel_yluye) listIterator.previous();
                    XaeDjnlqw xaeDjnlqw3 = (XaeDjnlqw) yluyeVar.ADIKda;
                    long longValue7 = ((Number) yluyeVar.AAWjF6fH).longValue();
                    if (yzolvGg(tNPcmWcQq6, tXEfk314)) {
                        break;
                    }
                    MpAp3zo mpAp3zo9 = unMKhv4.j8bBm6Bc;
                    DataModel_EyVXRY eyVXRY12 = eyVXRY5;
                    DataModel_yluye ul9uLJUM3 = uiy5upc5.ul9uLJUM(mpAp3zo9, eXaioM2, xaeDjnlqw3, longValue7, vaoclda615, null);
                    Graphics_uIY5Upc uiy5upc7 = uiy5upc5;
                    TLjlLQ tLjlLQ3 = (TLjlLQ) ul9uLJUM3.ADIKda;
                    vAoclda6 vaoclda616 = (vAoclda6) ul9uLJUM3.AAWjF6fH;
                    QVd7WzeM(arrayList4, xfipftt10, fwkegs11, num10, j34, o4evb2, ug6F1ApM, tLjlLQ3, false, j35 - longValue7);
                    eyVXRY12.ADIKda = dihi0xo.whjgU((dihi0xo) eyVXRY12.ADIKda, longValue7, 0L, 2);
                    tXEfk315 = tXEfk315;
                    uiy5upc5 = uiy5upc7;
                    tXEfk314 = tXEfk314;
                    arrayList13 = arrayList13;
                    chvqd7 = chvqd7;
                    j35 = longValue7;
                    mpAp3zo8 = mpAp3zo8;
                    eyVXRY5 = eyVXRY12;
                    vaoclda615 = vaoclda616;
                    unMKhv4 = this;
                }
                DataModel_TXEfk3 tXEfk316 = tXEfk315;
                cHVQD chvqd8 = chvqd7;
                ArrayList arrayList14 = arrayList13;
                vAoclda6 vaoclda617 = vaoclda615;
                MpAp3zo mpAp3zo10 = mpAp3zo8;
                o4evb3 = o4evb2;
                eyVXRY4 = eyVXRY5;
                ug6F1ApM2 = ug6F1ApM;
                Graphics_uIY5Upc uiy5upc8 = uiy5upc5;
                tXEfk36 = tXEfk314;
                boolean z2 = tXEfk36.ADIKda;
                if (z2 || tXEfk316.ADIKda) {
                    mpAp3zo4 = mpAp3zo10;
                } else {
                    mpAp3zo4 = mpAp3zo10;
                    long j36 = mpAp3zo4.ul9uLJUM;
                    if (longValue == j36) {
                        eyVXRY4.ADIKda = dihi0xo.whjgU((dihi0xo) eyVXRY4.ADIKda, j36, 0L, 2);
                    }
                }
                if (z2 || !arrayList14.isEmpty()) {
                    eyVXRY5 = eyVXRY4;
                    arrayList6 = arrayList4;
                    xfipftt5 = xfipftt10;
                    j15 = j34;
                    o4evb2 = o4evb3;
                    ug6F1ApM = ug6F1ApM2;
                    uiy5upc4 = uiy5upc8;
                    l11 = Billing_l20;
                    longValue = j35;
                } else {
                    eyVXRY5 = eyVXRY4;
                    arrayList6 = arrayList4;
                    xfipftt5 = xfipftt10;
                    j15 = j34;
                    o4evb2 = o4evb3;
                    ug6F1ApM = ug6F1ApM2;
                    uiy5upc4 = uiy5upc8;
                    l11 = Billing_l20;
                }
                chvqd4 = chvqd8;
                j16 = j33;
                tNPcmWcQq2 = tNPcmWcQq6;
                unMKhv2 = this;
                tXEfk35 = tXEfk36;
                mpAp3zo3 = mpAp3zo4;
                fwkegs5 = fwkegs11;
                num6 = num10;
                vaoclda69 = vaoclda617;
                if (longValue > mpAp3zo3.ul9uLJUM || tXEfk35.ADIKda || yzolvGg(tNPcmWcQq2, tXEfk35)) {
                    o4evb3 = o4evb2;
                    ug6F1ApM2 = ug6F1ApM;
                    arrayList4 = arrayList6;
                    l9 = l11;
                    tXEfk33 = tXEfk35;
                    eyVXRY4 = eyVXRY5;
                    if (!arrayList4.isEmpty()) {
                        ug6F1ApM2.invoke(new ArrayList(arrayList4));
                    }
                    if (!tXEfk33.ADIKda) {
                        o4evb3.invoke(new Float(1.0f), Boolean.valueOf(l9 == null ? i2 : Ads_z));
                    }
                    return eyVXRY4.ADIKda;
                }
                long j37 = longValue - 200000;
                long j38 = mpAp3zo3.ul9uLJUM;
                if (j37 >= j38) {
                    j38 = j37;
                }
                DataModel_TXEfk3 tXEfk317 = tXEfk35;
                ArrayList arrayList15 = new ArrayList();
                DataModel_TXEfk3 tXEfk318 = new DataModel_TXEfk3();
                Graphics_uIY5Upc uiy5upc9 = uiy5upc4;
                DataModel_fWKegs fwkegs12 = fwkegs5;
                TNPcmWcQq tNPcmWcQq7 = tNPcmWcQq2;
                fGT8ph fgt8ph = new fGT8ph(arrayList15, tXEfk318, tNPcmWcQq7, tXEfk317, null);
                mpAp3zo8 = mpAp3zo3;
                tNPcmWcQq6 = tNPcmWcQq7;
                unMKhv2.yzolvGg = null;
                unMKhv2.LyrUgTu = null;
                unMKhv2.wZgCypW = null;
                unMKhv2.K9OlLG = null;
                unMKhv2.VqSO4Lt = eyVXRY5;
                unMKhv2.qLct9R1Ik = arrayList6;
                unMKhv2.rj2oTU = xfipftt5;
                unMKhv2.rGxYDgGQl = tXEfk317;
                unMKhv2.O6GpiiET = null;
                unMKhv2.v1apS = l11;
                unMKhv2.LjzdkTaiR = num6;
                unMKhv2.kYyJL6z = fwkegs12;
                unMKhv2.u7AVZt5 = vaoclda69;
                unMKhv2.nccOKIk2y = arrayList15;
                unMKhv2.efpUr = tXEfk318;
                unMKhv2.ADIKda = j16;
                int i16 = Ads_i8;
                unMKhv2.wG8XtF = i16;
                long j39 = j15;
                unMKhv2.AAWjF6fH = j39;
                unMKhv2.QVd7WzeM = longValue;
                unMKhv2.ETXmI = j38;
                unMKhv2.YjE2wtb2 = 5;
                chvqd7 = chvqd4;
                j33 = j16;
                long j40 = j38;
                DataModel_xFIPftT xfipftt11 = xfipftt5;
                vaoclda614 = vaoclda69;
                UnMKhv unMKhv5 = unMKhv2;
                Object l844Z2 = uiy5upc9.l844Z(mpAp3zo3.f6rOkeW, j40, longValue - 1, fgt8ph, unMKhv5);
                num10 = num6;
                uiy5upc5 = uiy5upc9;
                unMKhv4 = unMKhv5;
                if (l844Z2 == chvqd7) {
                    return chvqd7;
                }
                arrayList4 = arrayList6;
                Billing_l20 = l11;
                tXEfk315 = tXEfk318;
                arrayList13 = arrayList15;
                Ads_i8 = i16;
                j34 = j39;
                xfipftt10 = xfipftt11;
                tXEfk314 = tXEfk317;
                fwkegs11 = fwkegs12;
                j30 = longValue;
                longValue = j40;
                if (tXEfk314.ADIKda) {
                    tXEfk36 = tXEfk314;
                    o4evb3 = o4evb2;
                    eyVXRY4 = eyVXRY5;
                    ug6F1ApM2 = ug6F1ApM;
                }
            }
            tXEfk33 = tXEfk36;
            l9 = Billing_l20;
            if (!arrayList4.isEmpty()) {
            }
            if (!tXEfk33.ADIKda) {
            }
            return eyVXRY4.ADIKda;
        }
        tNPcmWcQq = tNPcmWcQq3;
        j2 = unMKhv2.ADIKda;
        Long l21 = unMKhv2.LyrUgTu;
        Long l22 = unMKhv2.yzolvGg;
        UI_s6jImW7A.rGxYDgGQl(obj);
        mpAp3zo = mpAp3zo5;
        ETXmI = l22;
        eXaioM = eXaioM3;
        epijk3pl = epijk3pl2;
        i2 = 1;
        l = l21;
        tvjUpNBo = tvjUpNBo2;
        uiy5upc = uiy5upc5;
        whjgU = obj;
        Long l23 = l;
        vaoclda6 = (vAoclda6) whjgU;
        j = j2;
        l2 = ETXmI;
        l3 = l23;
        if (l3 != null) {
        }
    }
}
