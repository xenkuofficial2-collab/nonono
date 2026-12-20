package defpackage;

import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class b4K2c6 extends ml5g8EE implements HZG6iE9 {
    public EXaioM AAWjF6fH;
    public Graphics_uIY5Upc ADIKda;
    public boolean ETXmI;
    public final /* synthetic */ AssetMgmt_Yu0bm K9OlLG;
    public final /* synthetic */ float[] LjzdkTaiR;
    public int LyrUgTu;
    public final /* synthetic */ boolean O6GpiiET;
    public MpAp3zo QVd7WzeM;
    public final /* synthetic */ Graphics_VfGLH9F VqSO4Lt;
    public final /* synthetic */ float[] kYyJL6z;
    public final /* synthetic */ String qLct9R1Ik;
    public final /* synthetic */ long rGxYDgGQl;
    public final /* synthetic */ String rj2oTU;
    public final /* synthetic */ float v1apS;
    public /* synthetic */ Object wZgCypW;
    public long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public b4K2c6(AssetMgmt_Yu0bm yu0bm, Graphics_VfGLH9F vfGLH9F, String str, String str2, long j, boolean Ads_z, float f, float[] fArr, float[] fArr2, Skjdi skjdi) {
        super(2, skjdi);
        this.K9OlLG = yu0bm;
        this.VqSO4Lt = vfGLH9F;
        this.qLct9R1Ik = str;
        this.rj2oTU = str2;
        this.rGxYDgGQl = j;
        this.O6GpiiET = Ads_z;
        this.v1apS = f;
        this.LjzdkTaiR = fArr;
        this.kYyJL6z = fArr2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        b4K2c6 b4k2c6 = new b4K2c6(this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, this.v1apS, this.LjzdkTaiR, this.kYyJL6z, skjdi);
        b4k2c6.wZgCypW = obj;
        return b4k2c6;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((b4K2c6) create((OeH2scV0n) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f5  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object f6rOkeW;
        EXaioM ul9uLJUM;
        MpAp3zo mpAp3zo;
        Object K54fJgGL;
        cHVQD chvqd;
        boolean Ads_z;
        Graphics_uIY5Upc uiy5upc;
        Graphics_uIY5Upc uiy5upc2;
        Graphics_VfGLH9F vfGLH9F;
        Object whjgU;
        long j;
        b4K2c6 b4k2c6 = this;
        OeH2scV0n oeH2scV0n = (OeH2scV0n) b4k2c6.wZgCypW;
        int i = b4k2c6.LyrUgTu;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = b4k2c6.rj2oTU;
        String str2 = b4k2c6.qLct9R1Ik;
        AssetMgmt_Yu0bm yu0bm = b4k2c6.K9OlLG;
        Graphics_VfGLH9F vfGLH9F2 = b4k2c6.VqSO4Lt;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            b4k2c6.wZgCypW = oeH2scV0n;
            b4k2c6.LyrUgTu = 1;
            f6rOkeW = AssetMgmt_Yu0bm.f6rOkeW(yu0bm, vfGLH9F2, b4k2c6);
            if (f6rOkeW == chvqd2) {
                return chvqd2;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            UI_s6jImW7A.rGxYDgGQl(obj);
                            return rHta768t;
                        }
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    long j2 = b4k2c6.yzolvGg;
                    boolean z2 = b4k2c6.ETXmI;
                    Graphics_uIY5Upc uiy5upc3 = b4k2c6.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    Ads_z = z2;
                    uiy5upc2 = uiy5upc3;
                    chvqd = chvqd2;
                    j = j2;
                    vfGLH9F = vfGLH9F2;
                    whjgU = obj;
                    if (((Boolean) whjgU).booleanValue() && Ads_z && ((Boolean) oeH2scV0n.f6rOkeW()).booleanValue()) {
                        b4k2c6.wZgCypW = null;
                        b4k2c6.ADIKda = null;
                        b4k2c6.AAWjF6fH = null;
                        b4k2c6.QVd7WzeM = null;
                        b4k2c6.ETXmI = Ads_z;
                        b4k2c6.yzolvGg = j;
                        b4k2c6.LyrUgTu = 4;
                        if (AssetMgmt_Yu0bm.ezDzCv6(b4k2c6.K9OlLG, vfGLH9F, b4k2c6.qLct9R1Ik, b4k2c6.rj2oTU, uiy5upc2, b4k2c6) != chvqd) {
                            return chvqd;
                        }
                    }
                    return rHta768t;
                }
                boolean z3 = b4k2c6.ETXmI;
                mpAp3zo = b4k2c6.QVd7WzeM;
                ul9uLJUM = b4k2c6.AAWjF6fH;
                uiy5upc = b4k2c6.ADIKda;
                UI_s6jImW7A.rGxYDgGQl(obj);
                Ads_z = z3;
                chvqd = chvqd2;
                K54fJgGL = obj;
                long longValue = ((Number) K54fJgGL).longValue();
                yu0bm.getClass();
                if (Graphics_lc1.pCMOplmOO(ul9uLJUM, AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str2, str))) {
                    ((PoseTrack_YaAnWTbN) vfGLH9F2.yzolvGg).whjgU(str2, str, new nhC0oikW(new uheUD(longValue, b4k2c6.O6GpiiET, b4k2c6.v1apS, b4k2c6.LjzdkTaiR, b4k2c6.kYyJL6z), 2));
                    EXaioM ul9uLJUM2 = AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str2, str);
                    if (ul9uLJUM2 != null) {
                        b4k2c6.wZgCypW = oeH2scV0n;
                        b4k2c6.ADIKda = uiy5upc;
                        b4k2c6.AAWjF6fH = null;
                        b4k2c6.QVd7WzeM = null;
                        b4k2c6.ETXmI = Ads_z;
                        b4k2c6.yzolvGg = longValue;
                        b4k2c6.LyrUgTu = 3;
                        uiy5upc2 = uiy5upc;
                        vfGLH9F = vfGLH9F2;
                        whjgU = AssetMgmt_Yu0bm.whjgU(b4k2c6.K9OlLG, vfGLH9F, b4k2c6.qLct9R1Ik, b4k2c6.rj2oTU, uiy5upc2, mpAp3zo, ul9uLJUM2, longValue, b4k2c6);
                        b4k2c6 = b4k2c6;
                        if (whjgU == chvqd) {
                            return chvqd;
                        }
                        j = longValue;
                        if (((Boolean) whjgU).booleanValue()) {
                            b4k2c6.wZgCypW = null;
                            b4k2c6.ADIKda = null;
                            b4k2c6.AAWjF6fH = null;
                            b4k2c6.QVd7WzeM = null;
                            b4k2c6.ETXmI = Ads_z;
                            b4k2c6.yzolvGg = j;
                            b4k2c6.LyrUgTu = 4;
                            if (AssetMgmt_Yu0bm.ezDzCv6(b4k2c6.K9OlLG, vfGLH9F, b4k2c6.qLct9R1Ik, b4k2c6.rj2oTU, uiy5upc2, b4k2c6) != chvqd) {
                            }
                        }
                    }
                }
                return rHta768t;
            }
            UI_s6jImW7A.rGxYDgGQl(obj);
            f6rOkeW = obj;
        }
        Graphics_uIY5Upc uiy5upc4 = (Graphics_uIY5Upc) f6rOkeW;
        yu0bm.UgSSdblux.setValue(xs7FvV.f6rOkeW);
        ul9uLJUM = AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str2, str);
        if (ul9uLJUM != null) {
            LinkedHashSet linkedHashSet = yu0bm.yzolvGg;
            String whjgU2 = S2zNE.whjgU(str2, str);
            dihi0xo dihi0xoVar = ul9uLJUM.UgSSdblux;
            if (dihi0xoVar != null && dihi0xoVar.f6rOkeW < dihi0xoVar.whjgU) {
                linkedHashSet.add(whjgU2);
            }
            boolean contains = linkedHashSet.contains(whjgU2);
            wrznDVW wrzndvw = (wrznDVW) ((MnYsno) vfGLH9F2.ETXmI).invoke(str2);
            if (wrzndvw != null) {
                mpAp3zo = (MpAp3zo) ((JSv6Iwf) vfGLH9F2.LyrUgTu).invoke(wrzndvw);
                if (mpAp3zo == null) {
                    throw new PTAhI();
                }
                String str3 = mpAp3zo.f6rOkeW;
                b4k2c6.wZgCypW = oeH2scV0n;
                b4k2c6.ADIKda = uiy5upc4;
                b4k2c6.AAWjF6fH = ul9uLJUM;
                b4k2c6.QVd7WzeM = mpAp3zo;
                b4k2c6.ETXmI = contains;
                b4k2c6.LyrUgTu = 2;
                uiy5upc4.getClass();
                K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new g2uLu(uiy5upc4, str3, b4k2c6.rGxYDgGQl, (Skjdi) null, 4), b4k2c6);
                chvqd = chvqd2;
                if (K54fJgGL == chvqd) {
                    return chvqd;
                }
                Ads_z = contains;
                uiy5upc = uiy5upc4;
                long longValue2 = ((Number) K54fJgGL).longValue();
                yu0bm.getClass();
                if (Graphics_lc1.pCMOplmOO(ul9uLJUM, AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str2, str))) {
                }
            }
        }
        return rHta768t;
    }
}
