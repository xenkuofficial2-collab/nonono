package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Mf87a6 extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public long ETXmI;
    public final /* synthetic */ bcOBOeMNL K9OlLG;
    public /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public nF7oh QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ DataModel_rDGEZzxE rGxYDgGQl;
    public final /* synthetic */ float rj2oTU;
    public final /* synthetic */ float v1apS;
    public final /* synthetic */ bcOBOeMNL wZgCypW;
    public int yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Mf87a6(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, float f, DataModel_rDGEZzxE rdgezzxe, bcOBOeMNL bcoboemnl5, float f2, Skjdi skjdi) {
        super(2, skjdi);
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
        this.VqSO4Lt = bcoboemnl3;
        this.qLct9R1Ik = bcoboemnl4;
        this.rj2oTU = f;
        this.rGxYDgGQl = rdgezzxe;
        this.O6GpiiET = bcoboemnl5;
        this.v1apS = f2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void QVd7WzeM(bcOBOeMNL bcoboemnl, float f, IGCTEN igcten, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, nF7oh nf7oh, bcOBOeMNL bcoboemnl4, long j) {
        Object obj;
        boolean Ads_z;
        Iterator it;
        List list = (List) bcoboemnl.getValue();
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it2.next();
                if (((nF7oh) obj).f6rOkeW == nf7oh.f6rOkeW) {
                    break;
                }
            }
        }
        nF7oh nf7oh2 = (nF7oh) obj;
        if (nf7oh2 == null) {
            return;
        }
        int i = nf7oh2.f6rOkeW;
        boolean z2 = nf7oh2.ul9uLJUM;
        int i2 = 0;
        if (z2) {
            int i3 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i3) < (-f) || Float.intBitsToFloat(i3) > ((int) (igcten.LyrUgTu.lfEweIeJ & 4294967295L)) + f) {
                Ads_z = true;
                bcoboemnl4.setValue(Boolean.valueOf(Ads_z));
                NXTPZLloP nXTPZLloP = (NXTPZLloP) bcoboemnl2.getValue();
                float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / ((int) (igcten.LyrUgTu.lfEweIeJ >> 32));
                float intBitsToFloat2 = 1.0f - (Float.intBitsToFloat((int) (j & 4294967295L)) / ((int) (igcten.LyrUgTu.lfEweIeJ & 4294967295L)));
                long longValue = ((Number) bcoboemnl3.getValue()).longValue();
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((nF7oh) it.next()).f6rOkeW == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
                float f2 = i2 <= 0 ? ((nF7oh) list.get(i2 - 1)).whjgU + 0.003921569f : 0.0f;
                float f3 = (i2 >= 0 || i2 >= list.size() - 1) ? 1.0f : ((nF7oh) list.get(i2 + 1)).whjgU - 0.003921569f;
                float j8bBm6Bc = f3 > f2 ? (f2 + f3) * 0.5f : EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat, f2, f3);
                FNAX0rFvI fNAX0rFvI = (FNAX0rFvI) nXTPZLloP.f6rOkeW.get(i);
                fNAX0rFvI.f6rOkeW.f6rOkeW(Math.round(EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f), longValue);
                fNAX0rFvI.whjgU.f6rOkeW(Math.round(EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat2, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f), longValue);
            }
        }
        Ads_z = false;
        bcoboemnl4.setValue(Boolean.valueOf(Ads_z));
        NXTPZLloP nXTPZLloP2 = (NXTPZLloP) bcoboemnl2.getValue();
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32)) / ((int) (igcten.LyrUgTu.lfEweIeJ >> 32));
        float intBitsToFloat22 = 1.0f - (Float.intBitsToFloat((int) (j & 4294967295L)) / ((int) (igcten.LyrUgTu.lfEweIeJ & 4294967295L)));
        long longValue2 = ((Number) bcoboemnl3.getValue()).longValue();
        it = list.iterator();
        while (true) {
            if (it.hasNext()) {
            }
            i2++;
        }
        if (i2 <= 0) {
        }
        if (i2 >= 0) {
        }
        if (f3 > f2) {
        }
        FNAX0rFvI fNAX0rFvI2 = (FNAX0rFvI) nXTPZLloP2.f6rOkeW.get(i);
        fNAX0rFvI2.f6rOkeW.f6rOkeW(Math.round(EffectDef_p54LN8d.j8bBm6Bc(j8bBm6Bc, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f), longValue2);
        fNAX0rFvI2.whjgU.f6rOkeW(Math.round(EffectDef_p54LN8d.j8bBm6Bc(intBitsToFloat22, TimelineKeyframeEngine.ezDzCv6, 1.0f) * 255.0f), longValue2);
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        Mf87a6 mf87a6 = new Mf87a6(this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, skjdi);
        mf87a6.LyrUgTu = obj;
        return mf87a6;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((Mf87a6) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0089, code lost:
    
        if (r2 == r11) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x02e7, code lost:
    
        if (r0 == r11) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0137, code lost:
    
        if (r5 != r11) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0294  */
    /* JADX WARN: Type inference failed for: r0v26, types: [DzgBfVgY] */
    /* JADX WARN: Type inference failed for: r15v0, types: [bcOBOeMNL] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0137 -> B:44:0x013b). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        Object whjgU;
        bcOBOeMNL bcoboemnl3;
        bcOBOeMNL bcoboemnl4;
        bcOBOeMNL bcoboemnl5;
        Object l844Z;
        nF7oh nf7oh;
        long j;
        NwW454 nwW454;
        long j2;
        Object whjgU2;
        long j3;
        Object obj2;
        int i;
        int i2;
        NwW454 nwW4542;
        RHta768t rHta768t;
        bcOBOeMNL bcoboemnl6;
        bcOBOeMNL bcoboemnl7;
        bcOBOeMNL bcoboemnl8;
        nF7oh nf7oh2;
        Object ETXmI;
        ?? r0;
        IGCTEN igcten = (IGCTEN) this.LyrUgTu;
        int i3 = this.yzolvGg;
        bcOBOeMNL bcoboemnl9 = this.VqSO4Lt;
        bcOBOeMNL bcoboemnl10 = this.K9OlLG;
        bcOBOeMNL bcoboemnl11 = this.wZgCypW;
        DataModel_rDGEZzxE rdgezzxe = this.rGxYDgGQl;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl12 = this.qLct9R1Ik;
        ?? r15 = this.O6GpiiET;
        nF7oh nf7oh3 = null;
        cHVQD chvqd = cHVQD.ADIKda;
        try {
            if (i3 == 0) {
                bcoboemnl2 = bcoboemnl11;
                UI_s6jImW7A.rGxYDgGQl(obj);
                this.LyrUgTu = igcten;
                this.yzolvGg = 1;
                whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            nF7oh nf7oh4 = this.QVd7WzeM;
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            nf7oh2 = nf7oh4;
                            bcoboemnl8 = bcoboemnl9;
                            rHta768t = rHta768t2;
                            bcoboemnl6 = bcoboemnl12;
                            bcoboemnl7 = r15;
                            r15 = 0;
                            ETXmI = obj;
                            if (((Boolean) ETXmI).booleanValue() && ((Boolean) bcoboemnl7.getValue()).booleanValue() && (r0 = ((FNAX0rFvI) ((NXTPZLloP) bcoboemnl10.getValue()).f6rOkeW.get(nf7oh2.f6rOkeW)).ezDzCv6) != 0) {
                                r0.f6rOkeW(r15, ((Number) bcoboemnl8.getValue()).longValue());
                                ((dLG4I) bcoboemnl6.getValue()).invoke(new Integer(-1));
                            }
                            rdgezzxe.ADIKda(-1);
                            bcoboemnl7.setValue(Boolean.FALSE);
                            return rHta768t;
                        }
                        long j4 = this.ETXmI;
                        nF7oh nf7oh5 = this.QVd7WzeM;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        bcoboemnl3 = bcoboemnl11;
                        bcoboemnl4 = bcoboemnl10;
                        bcoboemnl5 = bcoboemnl9;
                        j = j4;
                        nf7oh = nf7oh5;
                        l844Z = obj;
                        nwW4542 = (NwW454) l844Z;
                        if (nwW4542 != null) {
                            rdgezzxe.ADIKda(nf7oh.f6rOkeW);
                            r15.setValue(Boolean.FALSE);
                            long j5 = j;
                            rHta768t = rHta768t2;
                            bcoboemnl6 = bcoboemnl12;
                            bcoboemnl7 = r15;
                            bcOBOeMNL bcoboemnl13 = bcoboemnl3;
                            r15 = 0;
                            bcOBOeMNL bcoboemnl14 = bcoboemnl4;
                            bcOBOeMNL bcoboemnl15 = bcoboemnl5;
                            try {
                                QVd7WzeM(bcoboemnl13, this.v1apS, igcten, bcoboemnl14, bcoboemnl15, nf7oh, this.O6GpiiET, nwW4542.ezDzCv6);
                                long j6 = nwW4542.f6rOkeW;
                                nF7oh nf7oh6 = nf7oh;
                                Graphics_szUOpf szuopf = new Graphics_szUOpf(bcoboemnl13, this.v1apS, igcten, bcoboemnl14, bcoboemnl15, nf7oh6, this.O6GpiiET);
                                bcoboemnl10 = bcoboemnl14;
                                bcoboemnl8 = bcoboemnl15;
                                nf7oh2 = nf7oh6;
                                this.LyrUgTu = null;
                                this.AAWjF6fH = null;
                                this.QVd7WzeM = nf7oh2;
                                this.ETXmI = j5;
                                this.yzolvGg = 4;
                                ETXmI = StY3WZPBH.ETXmI(igcten, j6, szuopf, this);
                                chvqd = chvqd;
                            } catch (Throwable th) {
                                th = th;
                                bcoboemnl = bcoboemnl7;
                                rdgezzxe.ADIKda(-1);
                                bcoboemnl.setValue(Boolean.FALSE);
                                throw th;
                            }
                        }
                        return rHta768t2;
                    }
                    j2 = this.ETXmI;
                    nwW454 = this.AAWjF6fH;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    bcoboemnl3 = bcoboemnl11;
                    bcoboemnl4 = bcoboemnl10;
                    bcoboemnl5 = bcoboemnl9;
                    whjgU2 = obj;
                    Iterator it = ((X2nRp) whjgU2).f6rOkeW.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            j3 = j2;
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        j3 = j2;
                        if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj2).f6rOkeW, nwW454.f6rOkeW)) {
                            break;
                        }
                        j2 = j3;
                    }
                    NwW454 nwW4543 = (NwW454) obj2;
                    if (nwW4543 != null) {
                        long j7 = nwW4543.ezDzCv6;
                        if (!nwW4543.whjgU() && GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(j7, nwW454.ezDzCv6)) <= igcten.ul9uLJUM().UgSSdblux()) {
                            int i4 = (int) (j3 >> 32);
                            float intBitsToFloat = Float.intBitsToFloat(i4);
                            int i5 = (int) (j7 >> 32);
                            float intBitsToFloat2 = Float.intBitsToFloat(i5);
                            if (TimelineKeyframeEngine.ezDzCv6 <= intBitsToFloat2 && intBitsToFloat2 <= intBitsToFloat) {
                                cHVQD chvqd2 = chvqd;
                                float intBitsToFloat3 = Float.intBitsToFloat((int) (j3 & 4294967295L));
                                float intBitsToFloat4 = Float.intBitsToFloat((int) (j7 & 4294967295L));
                                if (TimelineKeyframeEngine.ezDzCv6 <= intBitsToFloat4 && intBitsToFloat4 <= intBitsToFloat3) {
                                    if (nwW4543.ul9uLJUM) {
                                        j2 = j3;
                                        chvqd = chvqd2;
                                        nf7oh3 = null;
                                        this.LyrUgTu = igcten;
                                        this.AAWjF6fH = nwW454;
                                        this.QVd7WzeM = nf7oh3;
                                        this.ETXmI = j2;
                                        this.yzolvGg = 2;
                                        whjgU2 = igcten.whjgU(gLc475y7.AAWjF6fH, this);
                                    } else {
                                        nwW4543.f6rOkeW();
                                        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i4), TimelineKeyframeEngine.ezDzCv6, 1.0f);
                                        NXTPZLloP nXTPZLloP = (NXTPZLloP) bcoboemnl4.getValue();
                                        List list = (List) bcoboemnl3.getValue();
                                        long longValue = ((Number) bcoboemnl5.getValue()).longValue();
                                        ArrayList arrayList = nXTPZLloP.f6rOkeW;
                                        int size = arrayList.size();
                                        int i6 = 0;
                                        int i7 = 0;
                                        while (true) {
                                            if (i6 >= size) {
                                                i = -1;
                                                break;
                                            }
                                            Object obj3 = arrayList.get(i6);
                                            i6++;
                                            DzgBfVgY dzgBfVgY = ((FNAX0rFvI) obj3).ezDzCv6;
                                            if (dzgBfVgY != null && dzgBfVgY != null && dzgBfVgY.ETXmI(longValue) < 1) {
                                                i = i7;
                                                break;
                                            }
                                            i7++;
                                        }
                                        if (i < 0) {
                                            i2 = -1;
                                        } else {
                                            float f6rOkeW = EffectDef_IbZHUkiv.RJNeFuOXC(list).f6rOkeW(j8bBm6Bc);
                                            FNAX0rFvI fNAX0rFvI = (FNAX0rFvI) nXTPZLloP.f6rOkeW.get(i);
                                            fNAX0rFvI.f6rOkeW.f6rOkeW(Math.round(j8bBm6Bc * 255.0f), longValue);
                                            fNAX0rFvI.whjgU.f6rOkeW(Math.round(f6rOkeW * 255.0f), longValue);
                                            DzgBfVgY dzgBfVgY2 = fNAX0rFvI.ezDzCv6;
                                            if (dzgBfVgY2 != null) {
                                                dzgBfVgY2.f6rOkeW(1, longValue);
                                            }
                                            i2 = i;
                                        }
                                        if (i2 >= 0) {
                                            ((dLG4I) bcoboemnl12.getValue()).invoke(new Integer(i2));
                                            return rHta768t2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return rHta768t2;
                }
                bcoboemnl2 = bcoboemnl11;
                UI_s6jImW7A.rGxYDgGQl(obj);
                whjgU = obj;
            }
            NwW454 nwW4544 = (NwW454) whjgU;
            long j8 = igcten.LyrUgTu.lfEweIeJ;
            long floatToRawIntBits = (Float.floatToRawIntBits((int) (j8 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j8 >> 32)) << 32);
            long j9 = nwW4544.ezDzCv6;
            float f = this.rj2oTU;
            nF7oh nf7oh7 = null;
            for (nF7oh nf7oh8 : (List) bcoboemnl2.getValue()) {
                bcOBOeMNL bcoboemnl16 = bcoboemnl2;
                bcOBOeMNL bcoboemnl17 = bcoboemnl10;
                bcOBOeMNL bcoboemnl18 = bcoboemnl9;
                long j10 = j9;
                float hypot = (float) Math.hypot((Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) * nf7oh8.whjgU) - Float.intBitsToFloat((int) (j9 >> 32)), (Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) * (1.0f - nf7oh8.ezDzCv6)) - Float.intBitsToFloat((int) (j10 & 4294967295L)));
                if (hypot < f) {
                    nf7oh7 = nf7oh8;
                    f = hypot;
                }
                bcoboemnl10 = bcoboemnl17;
                bcoboemnl2 = bcoboemnl16;
                bcoboemnl9 = bcoboemnl18;
                j9 = j10;
            }
            bcoboemnl3 = bcoboemnl2;
            bcoboemnl4 = bcoboemnl10;
            bcoboemnl5 = bcoboemnl9;
            if (nf7oh7 != null) {
                nwW4544.f6rOkeW();
                ((dLG4I) bcoboemnl12.getValue()).invoke(new Integer(nf7oh7.f6rOkeW));
                long j11 = nwW4544.f6rOkeW;
                EffectDef_XjXER xjXER = new EffectDef_XjXER(21);
                this.LyrUgTu = igcten;
                this.AAWjF6fH = null;
                this.QVd7WzeM = nf7oh7;
                this.ETXmI = floatToRawIntBits;
                this.yzolvGg = 3;
                l844Z = StY3WZPBH.l844Z(igcten, j11, xjXER, this);
                if (l844Z != chvqd) {
                    nf7oh = nf7oh7;
                    j = floatToRawIntBits;
                    nwW4542 = (NwW454) l844Z;
                    if (nwW4542 != null) {
                    }
                    return rHta768t2;
                }
                return chvqd;
            }
            nwW454 = nwW4544;
            j2 = floatToRawIntBits;
            this.LyrUgTu = igcten;
            this.AAWjF6fH = nwW454;
            this.QVd7WzeM = nf7oh3;
            this.ETXmI = j2;
            this.yzolvGg = 2;
            whjgU2 = igcten.whjgU(gLc475y7.AAWjF6fH, this);
        } catch (Throwable th2) {
            th = th2;
            bcoboemnl = r15;
        }
    }
}
