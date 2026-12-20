package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class kW45Td1 extends XKP1i implements HZG6iE9 {
    public NwW454 AAWjF6fH;
    public int ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ bcOBOeMNL LyrUgTu;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public String QVd7WzeM;
    public final /* synthetic */ float VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL qLct9R1Ik;
    public final /* synthetic */ bcOBOeMNL rGxYDgGQl;
    public final /* synthetic */ bcOBOeMNL rj2oTU;
    public final /* synthetic */ float wZgCypW;
    public /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public kW45Td1(bcOBOeMNL bcoboemnl, float f, long j, float f2, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5, Skjdi skjdi) {
        super(2, skjdi);
        this.LyrUgTu = bcoboemnl;
        this.wZgCypW = f;
        this.K9OlLG = j;
        this.VqSO4Lt = f2;
        this.qLct9R1Ik = bcoboemnl2;
        this.rj2oTU = bcoboemnl3;
        this.rGxYDgGQl = bcoboemnl4;
        this.O6GpiiET = bcoboemnl5;
    }

    public static final void QVd7WzeM(String str, float f, long j, float f2, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, long j2) {
        Model3D_eCfmV ecfmv = (Model3D_eCfmV) bcoboemnl.getValue();
        float f3 = EffectDef_uz.j8bBm6Bc(ecfmv, str, (Rm7UYhg) bcoboemnl2.getValue(), f).ezDzCv6;
        float f4 = TimelineKeyframeEngine.ezDzCv6;
        boolean Ads_z = f3 < TimelineKeyframeEngine.ezDzCv6;
        float intBitsToFloat = (Float.intBitsToFloat((int) (j2 >> 32)) - Float.intBitsToFloat((int) (j >> 32))) / f2;
        float intBitsToFloat2 = (Float.intBitsToFloat((int) (j2 & 4294967295L)) - Float.intBitsToFloat((int) (j & 4294967295L))) / f2;
        float sqrt = (float) Math.sqrt((intBitsToFloat2 * intBitsToFloat2) + (intBitsToFloat * intBitsToFloat));
        if (sqrt > 0.999f) {
            float f5 = 0.999f / sqrt;
            intBitsToFloat *= f5;
            intBitsToFloat2 *= f5;
        }
        float f6 = (1.0f - (intBitsToFloat * intBitsToFloat)) - (intBitsToFloat2 * intBitsToFloat2);
        if (f6 >= TimelineKeyframeEngine.ezDzCv6) {
            f4 = f6;
        }
        ((dLG4I) bcoboemnl3.getValue()).invoke(ecfmv.lfEweIeJ(str, EffectDef_uz.lfEweIeJ(ecfmv, new H2ruV(intBitsToFloat, intBitsToFloat2, ((float) Math.sqrt(f4)) * (Ads_z ? -1.0f : 1.0f)), (Rm7UYhg) bcoboemnl2.getValue(), f)));
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        kW45Td1 kw45td1 = new kW45Td1(this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, skjdi);
        kw45td1.yzolvGg = obj;
        return kw45td1;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((kW45Td1) create((IGCTEN) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0206, code lost:
    
        if (r14.ul9uLJUM == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0167, code lost:
    
        if (defpackage.GXIrryl0.l844Z(defpackage.GXIrryl0.HFMOOd6dn(defpackage.GXIrryl0.pCMOplmOO(r11, defpackage.GXIrryl0.ADIKda((java.lang.Float.floatToRawIntBits(r3.whjgU) & 4294967295L) | (java.lang.Float.floatToRawIntBits(r4) << 32), UI_r6)), r2.ezDzCv6)) < r1.JYycKj(28.0f)) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x003f, code lost:
    
        if (r2 == r15) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x01d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x01bd -> B:6:0x01c2). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object whjgU;
        NwW454 nwW454;
        Object next;
        bcOBOeMNL bcoboemnl;
        bcOBOeMNL bcoboemnl2;
        String str;
        Object whjgU2;
        Iterator it;
        Object obj2;
        NwW454 nwW4542;
        IGCTEN igcten = (IGCTEN) this.yzolvGg;
        int i = this.ETXmI;
        bcOBOeMNL bcoboemnl3 = this.O6GpiiET;
        bcOBOeMNL bcoboemnl4 = this.LyrUgTu;
        bcOBOeMNL bcoboemnl5 = this.qLct9R1Ik;
        cHVQD chvqd = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            this.yzolvGg = igcten;
            this.ETXmI = 1;
            whjgU = PvRAL9.whjgU(igcten, (r3 & 1) != 0, (r3 & 2) != 0 ? gLc475y7.AAWjF6fH : gLc475y7.ADIKda, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str2 = this.QVd7WzeM;
                NwW454 nwW4543 = this.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                str = str2;
                nwW454 = nwW4543;
                whjgU2 = obj;
                it = ((X2nRp) whjgU2).f6rOkeW.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (EffectDef_VVuLd.rGxYDgGQl(((NwW454) obj2).f6rOkeW, nwW454.f6rOkeW)) {
                        break;
                    }
                }
                nwW4542 = (NwW454) obj2;
                if (nwW4542 != null) {
                    if (!GXIrryl0.ul9uLJUM(EffectDef_AzTh91e.udFZ2CUi(nwW4542, false), 0L)) {
                        QVd7WzeM(str, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, bcoboemnl4, bcoboemnl5, bcoboemnl3, nwW4542.ezDzCv6);
                    }
                    nwW4542.f6rOkeW();
                }
                return RHta768t.f6rOkeW;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
            whjgU = obj;
        }
        nwW454 = (NwW454) whjgU;
        Model3D_eCfmV ecfmv = (Model3D_eCfmV) bcoboemnl4.getValue();
        List list = ecfmv.ul9uLJUM.ETXmI.UgSSdblux;
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(((KluSSK) it2.next()).f6rOkeW);
        }
        Iterator it3 = arrayList.iterator();
        boolean hasNext = it3.hasNext();
        float f = this.VqSO4Lt;
        long j = this.K9OlLG;
        float f2 = this.wZgCypW;
        if (hasNext) {
            next = it3.next();
            if (it3.hasNext()) {
                H2ruV j8bBm6Bc = EffectDef_uz.j8bBm6Bc(ecfmv, (String) next, (Rm7UYhg) bcoboemnl5.getValue(), f2);
                float l844Z = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda((Float.floatToRawIntBits(j8bBm6Bc.f6rOkeW) << 32) | (Float.floatToRawIntBits(j8bBm6Bc.whjgU) & 4294967295L), f)), nwW454.ezDzCv6));
                next = next;
                while (true) {
                    Object next2 = it3.next();
                    Object obj3 = next;
                    H2ruV j8bBm6Bc2 = EffectDef_uz.j8bBm6Bc(ecfmv, (String) next2, (Rm7UYhg) bcoboemnl5.getValue(), f2);
                    bcoboemnl = bcoboemnl4;
                    bcoboemnl2 = bcoboemnl5;
                    long pCMOplmOO = GXIrryl0.pCMOplmOO(j, GXIrryl0.ADIKda((Float.floatToRawIntBits(j8bBm6Bc2.f6rOkeW) << 32) | (Float.floatToRawIntBits(j8bBm6Bc2.whjgU) & 4294967295L), f));
                    next = next2;
                    float l844Z2 = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(pCMOplmOO, nwW454.ezDzCv6));
                    if (Float.compare(l844Z, l844Z2) > 0) {
                        l844Z = l844Z2;
                    } else {
                        next = obj3;
                    }
                    if (!it3.hasNext()) {
                        break;
                    }
                    bcoboemnl4 = bcoboemnl;
                    bcoboemnl5 = bcoboemnl2;
                }
            } else {
                bcoboemnl = bcoboemnl4;
                bcoboemnl2 = bcoboemnl5;
            }
        } else {
            bcoboemnl = bcoboemnl4;
            bcoboemnl2 = bcoboemnl5;
            next = null;
        }
        String str3 = (String) next;
        if (str3 != null) {
            float f3 = EffectDef_uz.j8bBm6Bc(ecfmv, str3, (Rm7UYhg) bcoboemnl2.getValue(), f2).f6rOkeW;
        }
        str3 = null;
        bcOBOeMNL bcoboemnl6 = this.rj2oTU;
        String str4 = str3 == null ? (String) bcoboemnl6.getValue() : str3;
        if (!EffectDef_kpF3wsvz.efpUr(str4, (String) bcoboemnl6.getValue())) {
            ((dLG4I) this.rGxYDgGQl.getValue()).invoke(str4);
        }
        if (str3 == null) {
            str = str4;
            bcoboemnl4 = bcoboemnl;
            bcoboemnl5 = bcoboemnl2;
            QVd7WzeM(str, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, bcoboemnl4, bcoboemnl5, bcoboemnl3, nwW454.ezDzCv6);
        } else {
            str = str4;
            bcoboemnl4 = bcoboemnl;
            bcoboemnl5 = bcoboemnl2;
        }
        String str5 = str;
        NwW454 nwW4544 = nwW454;
        this.yzolvGg = igcten;
        this.AAWjF6fH = nwW4544;
        this.QVd7WzeM = str5;
        this.ETXmI = 2;
        whjgU2 = igcten.whjgU(gLc475y7.AAWjF6fH, this);
        if (whjgU2 != chvqd) {
            str = str5;
            nwW454 = nwW4544;
            it = ((X2nRp) whjgU2).f6rOkeW.iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            nwW4542 = (NwW454) obj2;
            if (nwW4542 != null) {
            }
            return RHta768t.f6rOkeW;
        }
        return chvqd;
    }
}
