package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final class AaO1kxJQn extends ml5g8EE implements HZG6iE9 {
    public Graphics_uIY5Upc AAWjF6fH;
    public EXaioM ADIKda;
    public boolean ETXmI;
    public /* synthetic */ Object K9OlLG;
    public long LyrUgTu;
    public final /* synthetic */ long O6GpiiET;
    public MpAp3zo QVd7WzeM;
    public final /* synthetic */ AssetMgmt_Yu0bm VqSO4Lt;
    public final /* synthetic */ Graphics_VfGLH9F qLct9R1Ik;
    public final /* synthetic */ String rGxYDgGQl;
    public final /* synthetic */ String rj2oTU;
    public int wZgCypW;
    public long yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public AaO1kxJQn(AssetMgmt_Yu0bm yu0bm, Graphics_VfGLH9F vfGLH9F, String str, String str2, long j, Skjdi skjdi) {
        super(2, skjdi);
        this.VqSO4Lt = yu0bm;
        this.qLct9R1Ik = vfGLH9F;
        this.rj2oTU = str;
        this.rGxYDgGQl = str2;
        this.O6GpiiET = j;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        AaO1kxJQn aaO1kxJQn = new AaO1kxJQn(this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, this.O6GpiiET, skjdi);
        aaO1kxJQn.K9OlLG = obj;
        return aaO1kxJQn;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((AaO1kxJQn) create((OeH2scV0n) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bc  */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cHVQD chvqd;
        Object f6rOkeW;
        cHVQD chvqd2;
        EXaioM eXaioM;
        boolean Ads_z;
        MpAp3zo mpAp3zo;
        Object K54fJgGL;
        Graphics_uIY5Upc uiy5upc;
        long longValue;
        boolean pCMOplmOO;
        MpAp3zo mpAp3zo2;
        Object obj2;
        long j;
        Graphics_VfGLH9F vfGLH9F;
        long j2;
        String str;
        Object whjgU;
        Graphics_uIY5Upc uiy5upc2;
        boolean z2;
        AaO1kxJQn aaO1kxJQn = this;
        OeH2scV0n oeH2scV0n = (OeH2scV0n) aaO1kxJQn.K9OlLG;
        int i = aaO1kxJQn.wZgCypW;
        String str2 = aaO1kxJQn.rGxYDgGQl;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str3 = aaO1kxJQn.rj2oTU;
        AssetMgmt_Yu0bm yu0bm = aaO1kxJQn.VqSO4Lt;
        Graphics_VfGLH9F vfGLH9F2 = aaO1kxJQn.qLct9R1Ik;
        cHVQD chvqd3 = cHVQD.ADIKda;
        if (i == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            yu0bm.getClass();
            EXaioM ul9uLJUM = AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str3, str2);
            if (ul9uLJUM != null && !ul9uLJUM.f6rOkeW.isEmpty()) {
                LinkedHashSet linkedHashSet = yu0bm.yzolvGg;
                String whjgU2 = S2zNE.whjgU(str3, str2);
                dihi0xo dihi0xoVar = ul9uLJUM.UgSSdblux;
                if (dihi0xoVar != null) {
                    chvqd = chvqd3;
                    if (dihi0xoVar.f6rOkeW < dihi0xoVar.whjgU) {
                        linkedHashSet.add(whjgU2);
                    }
                } else {
                    chvqd = chvqd3;
                }
                boolean contains = linkedHashSet.contains(whjgU2);
                aaO1kxJQn.K9OlLG = oeH2scV0n;
                aaO1kxJQn.ADIKda = ul9uLJUM;
                aaO1kxJQn.ETXmI = contains;
                aaO1kxJQn.wZgCypW = 1;
                f6rOkeW = AssetMgmt_Yu0bm.f6rOkeW(yu0bm, vfGLH9F2, aaO1kxJQn);
                chvqd2 = chvqd;
                if (f6rOkeW != chvqd2) {
                    eXaioM = ul9uLJUM;
                    Ads_z = contains;
                }
                return chvqd2;
            }
            return rHta768t;
        }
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
                long j3 = aaO1kxJQn.LyrUgTu;
                long j4 = aaO1kxJQn.yzolvGg;
                z2 = aaO1kxJQn.ETXmI;
                Graphics_uIY5Upc uiy5upc3 = aaO1kxJQn.AAWjF6fH;
                UI_s6jImW7A.rGxYDgGQl(obj);
                chvqd2 = chvqd3;
                longValue = j4;
                str = str3;
                uiy5upc2 = uiy5upc3;
                whjgU = obj;
                vfGLH9F = vfGLH9F2;
                j2 = j3;
                if (((Boolean) whjgU).booleanValue() && z2 && ((Boolean) oeH2scV0n.f6rOkeW()).booleanValue()) {
                    aaO1kxJQn.K9OlLG = null;
                    aaO1kxJQn.ADIKda = null;
                    aaO1kxJQn.AAWjF6fH = null;
                    aaO1kxJQn.QVd7WzeM = null;
                    aaO1kxJQn.ETXmI = z2;
                    aaO1kxJQn.yzolvGg = longValue;
                    aaO1kxJQn.LyrUgTu = j2;
                    aaO1kxJQn.wZgCypW = 4;
                    if (AssetMgmt_Yu0bm.ezDzCv6(aaO1kxJQn.VqSO4Lt, vfGLH9F, str, aaO1kxJQn.rGxYDgGQl, uiy5upc2, aaO1kxJQn) != chvqd2) {
                        return chvqd2;
                    }
                }
                return rHta768t;
            }
            Ads_z = aaO1kxJQn.ETXmI;
            MpAp3zo mpAp3zo3 = aaO1kxJQn.QVd7WzeM;
            uiy5upc = aaO1kxJQn.AAWjF6fH;
            eXaioM = aaO1kxJQn.ADIKda;
            UI_s6jImW7A.rGxYDgGQl(obj);
            mpAp3zo = mpAp3zo3;
            chvqd2 = chvqd3;
            K54fJgGL = obj;
            boolean z3 = Ads_z;
            longValue = ((Number) K54fJgGL).longValue();
            yu0bm.getClass();
            pCMOplmOO = Graphics_lc1.pCMOplmOO(eXaioM, AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str3, str2));
            List list = eXaioM.f6rOkeW;
            if (pCMOplmOO) {
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        mpAp3zo2 = mpAp3zo;
                        obj2 = null;
                        break;
                    }
                    obj2 = listIterator.previous();
                    ListIterator listIterator2 = listIterator;
                    mpAp3zo2 = mpAp3zo;
                    if (((uheUD) obj2).f6rOkeW == longValue) {
                        break;
                    }
                    listIterator = listIterator2;
                    mpAp3zo = mpAp3zo2;
                }
                uheUD uheud = (uheUD) obj2;
                if (uheud == null) {
                    uheud = (uheUD) BVWVeKmIb.Kw4VCW3(list);
                }
                ((PoseTrack_YaAnWTbN) vfGLH9F2.yzolvGg).whjgU(str3, str2, new nhC0oikW(uheud, 3));
                EXaioM ul9uLJUM2 = AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str3, str2);
                if (ul9uLJUM2 != null) {
                    if (ul9uLJUM2.f6rOkeW.isEmpty()) {
                        ul9uLJUM2 = null;
                    }
                    if (ul9uLJUM2 != null) {
                        Long ezDzCv6 = ul9uLJUM2.ezDzCv6();
                        if (ezDzCv6 != null) {
                            long longValue2 = ezDzCv6.longValue();
                            Long ezDzCv62 = eXaioM.ezDzCv6();
                            if (ezDzCv62 != null && longValue2 == ezDzCv62.longValue()) {
                                ezDzCv6 = null;
                            }
                            if (ezDzCv6 != null) {
                                j = ezDzCv6.longValue();
                                aaO1kxJQn.K9OlLG = oeH2scV0n;
                                aaO1kxJQn.ADIKda = null;
                                aaO1kxJQn.AAWjF6fH = uiy5upc;
                                aaO1kxJQn.QVd7WzeM = null;
                                aaO1kxJQn.ETXmI = z3;
                                aaO1kxJQn.yzolvGg = longValue;
                                aaO1kxJQn.LyrUgTu = j;
                                aaO1kxJQn.wZgCypW = 3;
                                long j5 = j;
                                vfGLH9F = vfGLH9F2;
                                j2 = j5;
                                str = str3;
                                Graphics_uIY5Upc uiy5upc4 = uiy5upc;
                                whjgU = AssetMgmt_Yu0bm.whjgU(aaO1kxJQn.VqSO4Lt, vfGLH9F, str, aaO1kxJQn.rGxYDgGQl, uiy5upc4, mpAp3zo2, ul9uLJUM2, j2, aaO1kxJQn);
                                aaO1kxJQn = aaO1kxJQn;
                                if (whjgU != chvqd2) {
                                    uiy5upc2 = uiy5upc4;
                                    z2 = z3;
                                    if (((Boolean) whjgU).booleanValue()) {
                                        aaO1kxJQn.K9OlLG = null;
                                        aaO1kxJQn.ADIKda = null;
                                        aaO1kxJQn.AAWjF6fH = null;
                                        aaO1kxJQn.QVd7WzeM = null;
                                        aaO1kxJQn.ETXmI = z2;
                                        aaO1kxJQn.yzolvGg = longValue;
                                        aaO1kxJQn.LyrUgTu = j2;
                                        aaO1kxJQn.wZgCypW = 4;
                                        if (AssetMgmt_Yu0bm.ezDzCv6(aaO1kxJQn.VqSO4Lt, vfGLH9F, str, aaO1kxJQn.rGxYDgGQl, uiy5upc2, aaO1kxJQn) != chvqd2) {
                                        }
                                    }
                                }
                                return chvqd2;
                            }
                        }
                        j = uheud.f6rOkeW;
                        aaO1kxJQn.K9OlLG = oeH2scV0n;
                        aaO1kxJQn.ADIKda = null;
                        aaO1kxJQn.AAWjF6fH = uiy5upc;
                        aaO1kxJQn.QVd7WzeM = null;
                        aaO1kxJQn.ETXmI = z3;
                        aaO1kxJQn.yzolvGg = longValue;
                        aaO1kxJQn.LyrUgTu = j;
                        aaO1kxJQn.wZgCypW = 3;
                        long j52 = j;
                        vfGLH9F = vfGLH9F2;
                        j2 = j52;
                        str = str3;
                        Graphics_uIY5Upc uiy5upc42 = uiy5upc;
                        whjgU = AssetMgmt_Yu0bm.whjgU(aaO1kxJQn.VqSO4Lt, vfGLH9F, str, aaO1kxJQn.rGxYDgGQl, uiy5upc42, mpAp3zo2, ul9uLJUM2, j2, aaO1kxJQn);
                        aaO1kxJQn = aaO1kxJQn;
                        if (whjgU != chvqd2) {
                        }
                        return chvqd2;
                    }
                }
            }
            return rHta768t;
        }
        Ads_z = aaO1kxJQn.ETXmI;
        EXaioM eXaioM2 = aaO1kxJQn.ADIKda;
        UI_s6jImW7A.rGxYDgGQl(obj);
        f6rOkeW = obj;
        eXaioM = eXaioM2;
        chvqd2 = chvqd3;
        Graphics_uIY5Upc uiy5upc5 = (Graphics_uIY5Upc) f6rOkeW;
        wrznDVW wrzndvw = (wrznDVW) ((MnYsno) vfGLH9F2.ETXmI).invoke(str3);
        if (wrzndvw != null) {
            mpAp3zo = (MpAp3zo) ((JSv6Iwf) vfGLH9F2.LyrUgTu).invoke(wrzndvw);
            if (mpAp3zo == null) {
                throw new PTAhI();
            }
            yu0bm.UgSSdblux.setValue(xs7FvV.f6rOkeW);
            String str4 = mpAp3zo.f6rOkeW;
            aaO1kxJQn.K9OlLG = oeH2scV0n;
            aaO1kxJQn.ADIKda = eXaioM;
            aaO1kxJQn.AAWjF6fH = uiy5upc5;
            aaO1kxJQn.QVd7WzeM = mpAp3zo;
            aaO1kxJQn.ETXmI = Ads_z;
            aaO1kxJQn.wZgCypW = 2;
            uiy5upc5.getClass();
            K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(c3510L.f6rOkeW, new g2uLu(uiy5upc5, str4, aaO1kxJQn.O6GpiiET, (Skjdi) null, 4), aaO1kxJQn);
            if (K54fJgGL != chvqd2) {
                uiy5upc = uiy5upc5;
                boolean MediaCodec_z32 = Ads_z;
                longValue = ((Number) K54fJgGL).longValue();
                yu0bm.getClass();
                pCMOplmOO = Graphics_lc1.pCMOplmOO(eXaioM, AssetMgmt_Yu0bm.ul9uLJUM(vfGLH9F2, str3, str2));
                List list2 = eXaioM.f6rOkeW;
                if (pCMOplmOO) {
                }
            }
            return chvqd2;
        }
        return rHta768t;
    }
}
