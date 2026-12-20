package defpackage;

import android.graphics.DashPathEffect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_szUOpf implements dLG4I {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ Graphics_szUOpf(bcOBOeMNL bcoboemnl, float f, IGCTEN igcten, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, nF7oh nf7oh, bcOBOeMNL bcoboemnl4) {
        this.ADIKda = 0;
        this.QVd7WzeM = bcoboemnl;
        this.AAWjF6fH = f;
        this.wZgCypW = igcten;
        this.ETXmI = bcoboemnl2;
        this.yzolvGg = bcoboemnl3;
        this.K9OlLG = nf7oh;
        this.LyrUgTu = bcoboemnl4;
    }

    /* JADX WARN: Removed duplicated region for block: B:206:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x074b  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        float f;
        OEaAD oEaAD;
        long j;
        long j2;
        Graphics_mwICN mwicn;
        float f2;
        float f3;
        boolean Ads_z;
        long j3;
        ArrayList arrayList;
        float f4;
        GH189hEdB gH189hEdB;
        String str;
        GXIrryl0 whjgU;
        GH189hEdB gH189hEdB2;
        Map map;
        int i = this.ADIKda;
        float f5 = TimelineKeyframeEngine.ezDzCv6;
        Object obj2 = this.ETXmI;
        int i2 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        boolean z2 = true;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.LyrUgTu;
        Object obj6 = this.yzolvGg;
        Object obj7 = this.QVd7WzeM;
        switch (i) {
            case 0:
                NwW454 nwW454 = (NwW454) obj;
                nwW454.f6rOkeW();
                Mf87a6.QVd7WzeM((bcOBOeMNL) obj7, this.AAWjF6fH, (IGCTEN) obj4, (bcOBOeMNL) obj2, (bcOBOeMNL) obj6, (nF7oh) obj3, (bcOBOeMNL) obj5, nwW454.ezDzCv6);
                return rHta768t;
            case 1:
                float f6 = 0.0f;
                String str2 = (String) obj4;
                OEaAD oEaAD2 = (OEaAD) obj3;
                GH189hEdB gH189hEdB3 = (GH189hEdB) obj;
                gH189hEdB3.getClass();
                float JYycKj = gH189hEdB3.JYycKj(1.0f);
                List pKfbhz1 = BVWVeKmIb.pKfbhz1(lQj42vqeC.whjgU((Model3D_eCfmV) obj7, (Map) obj2, (Rm7UYhg) obj6, this.AAWjF6fH, Float.intBitsToFloat((int) (gH189hEdB3.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB3.l844Z() & 4294967295L)), (G47j96X) obj5, JYycKj), new Z7Ehm3(19));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj8 : pKfbhz1) {
                    if (!EffectDef_kpF3wsvz.efpUr(((PYCEQX6) obj8).f6rOkeW.f6rOkeW, str2)) {
                        arrayList2.add(obj8);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj9 : pKfbhz1) {
                    if (EffectDef_kpF3wsvz.efpUr(((PYCEQX6) obj9).f6rOkeW.f6rOkeW, str2)) {
                        arrayList3.add(obj9);
                    }
                }
                ArrayList UwABhz = BVWVeKmIb.UwABhz(arrayList3, arrayList2);
                int size = UwABhz.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    PYCEQX6 pyceqx6 = (PYCEQX6) UwABhz.get(i3);
                    boolean efpUr = EffectDef_kpF3wsvz.efpUr(pyceqx6.f6rOkeW.f6rOkeW, str2);
                    ziZyFV zizyfv = pyceqx6.f6rOkeW;
                    GXIrryl0 gXIrryl0 = pyceqx6.ul9uLJUM;
                    float UI_f7 = pyceqx6.ezDzCv6;
                    long j4 = pyceqx6.whjgU;
                    int i5 = zizyfv.UgSSdblux;
                    Ixl3hV35m ixl3hV35m = zizyfv.l844Z;
                    long ezDzCv6 = lQj42vqeC.ezDzCv6(i5);
                    float f8 = JYycKj;
                    GH189hEdB gH189hEdB4 = gH189hEdB3;
                    long j5 = XcKdE5p6S.QVd7WzeM;
                    ArrayList arrayList4 = UwABhz;
                    long ezDzCv62 = FLGa5.ezDzCv6(j5, 0.75f);
                    WewPgth wewPgth = zizyfv.ezDzCv6;
                    int i6 = size;
                    int ordinal = wewPgth.ordinal();
                    String str3 = str2;
                    if (ordinal != 2) {
                        f = f8;
                        if (ordinal != 3) {
                            boolean z3 = wewPgth == WewPgth.AAWjF6fH;
                            GXIrryl0 gXIrryl02 = pyceqx6.l844Z;
                            if (gXIrryl02 != null) {
                                long j6 = gXIrryl02.f6rOkeW;
                                GXIrryl0 gXIrryl03 = z3 ? gXIrryl0 : new GXIrryl0(j4);
                                if (gXIrryl03 != null) {
                                    long ezDzCv63 = FLGa5.ezDzCv6(ezDzCv6, 0.75f);
                                    long j7 = gXIrryl03.f6rOkeW;
                                    float Ads_f9 = (z3 ? 1.5f : 1.0f) * f;
                                    if (z3) {
                                        j2 = j6;
                                        mwicn = new Graphics_mwICN(new DashPathEffect(new float[]{6.0f * f, f * 4.0f}, f6));
                                    } else {
                                        j2 = j6;
                                        mwicn = null;
                                    }
                                    GH189hEdB.rGxYDgGQl(gH189hEdB4, ezDzCv63, j2, j7, Ads_f9, 0, mwicn, TimelineKeyframeEngine.ezDzCv6, 464);
                                    if (gXIrryl0 == null) {
                                        lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(Ixl3hV35m.QVd7WzeM, gXIrryl0.f6rOkeW, f * 5.0f * zizyfv.HFMOOd6dn));
                                        OEaAD oEaAD3 = oEaAD2;
                                        GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD3, FLGa5.ezDzCv6(ezDzCv6, 0.85f), TimelineKeyframeEngine.ezDzCv6, null, 60);
                                        GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD3, ezDzCv62, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f * 1.5f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                                        j = ezDzCv62;
                                    } else {
                                        j = ezDzCv62;
                                    }
                                    lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(ixl3hV35m, j4, UI_f7));
                                    OEaAD oEaAD4 = oEaAD2;
                                    GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD4, FLGa5.ezDzCv6(ezDzCv6, 0.35f), TimelineKeyframeEngine.ezDzCv6, null, 60);
                                    float f10 = f * 4.0f;
                                    GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD4, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f10, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                                    float f11 = f * 2.0f;
                                    GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD4, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f11, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                                    if (efpUr) {
                                        lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(ixl3hV35m, j4, UI_f7 + f10));
                                        oEaAD = oEaAD2;
                                        GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD, XcKdE5p6S.LjzdkTaiR, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f11, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                                    }
                                }
                            }
                            if (gXIrryl0 == null) {
                            }
                            lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(ixl3hV35m, j4, UI_f7));
                            OEaAD oEaAD42 = oEaAD2;
                            GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD42, FLGa5.ezDzCv6(ezDzCv6, 0.35f), TimelineKeyframeEngine.ezDzCv6, null, 60);
                            float f102 = f * 4.0f;
                            GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD42, j, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f102, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            float f112 = f * 2.0f;
                            GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD42, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f112, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            if (efpUr) {
                            }
                        } else {
                            G47j96X g47j96X = pyceqx6.UgSSdblux;
                            if (g47j96X != null) {
                                float f12 = f * 8.0f;
                                long floatToRawIntBits = (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L);
                                long ezDzCv64 = FLGa5.ezDzCv6(XcKdE5p6S.nxY6Wnl, 0.35f);
                                GH189hEdB.u7AVZt5(gH189hEdB4, FLGa5.ezDzCv6(j5, 0.55f), g47j96X.ul9uLJUM(), g47j96X.ezDzCv6(), floatToRawIntBits, null, TimelineKeyframeEngine.ezDzCv6, 240);
                                float f13 = f * 1.0f;
                                GH189hEdB.rGxYDgGQl(gH189hEdB4, ezDzCv64, (Float.floatToRawIntBits(g47j96X.f6rOkeW) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g47j96X.whjgU() & 4294967295L))) & 4294967295L), (Float.floatToRawIntBits(g47j96X.ezDzCv6) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g47j96X.whjgU() & 4294967295L))) & 4294967295L), f13, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                GH189hEdB.rGxYDgGQl(gH189hEdB4, ezDzCv64, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g47j96X.whjgU() >> 32))) << 32) | (Float.floatToRawIntBits(g47j96X.whjgU) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g47j96X.whjgU() >> 32))) << 32) | (Float.floatToRawIntBits(g47j96X.ul9uLJUM) & 4294967295L), f13, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                GH189hEdB.u7AVZt5(gH189hEdB4, efpUr ? XcKdE5p6S.LjzdkTaiR : FLGa5.ezDzCv6(ezDzCv6, 0.8f), g47j96X.ul9uLJUM(), g47j96X.ezDzCv6(), floatToRawIntBits, new rt0wCs((efpUr ? 2.0f : 1.5f) * f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), TimelineKeyframeEngine.ezDzCv6, 224);
                                float f14 = f * 1.5f;
                                GH189hEdB.rGxYDgGQl(gH189hEdB4, FLGa5.ezDzCv6(ezDzCv6, 0.6f), g47j96X.whjgU(), pyceqx6.whjgU, f14, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(ixl3hV35m, j4, UI_f7));
                                oEaAD = oEaAD2;
                                GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD, ezDzCv62, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f14, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                            }
                        }
                        oEaAD = oEaAD2;
                    } else {
                        f = f8;
                        lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(ixl3hV35m, j4, UI_f7));
                        OEaAD oEaAD5 = oEaAD2;
                        GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD5, ezDzCv62, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f * 5.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                        GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD5, ezDzCv6, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f * 2.5f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                        if (efpUr) {
                            lQj42vqeC.pCMOplmOO(oEaAD2, lQj42vqeC.UgSSdblux(ixl3hV35m, j4, (f * 4.0f) + UI_f7));
                            oEaAD = oEaAD2;
                            GH189hEdB.vw9q9qHLp(gH189hEdB4, oEaAD, XcKdE5p6S.LjzdkTaiR, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(f * 1.5f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), 52);
                        } else {
                            oEaAD = oEaAD2;
                        }
                    }
                    i3 = i4;
                    UwABhz = arrayList4;
                    size = i6;
                    str2 = str3;
                    JYycKj = f;
                    gH189hEdB3 = gH189hEdB4;
                    oEaAD2 = oEaAD;
                    f6 = TimelineKeyframeEngine.ezDzCv6;
                }
                return rHta768t;
            case 2:
                ArrayList arrayList5 = (ArrayList) obj7;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj2;
                Rm7UYhg rm7UYhg = (Rm7UYhg) obj6;
                String str4 = (String) obj5;
                VflyhM vflyhM = (VflyhM) obj4;
                clnTCv2M clntcv2m = (clnTCv2M) obj3;
                GH189hEdB gH189hEdB5 = (GH189hEdB) obj;
                gH189hEdB5.getClass();
                float intBitsToFloat = (Float.intBitsToFloat((int) (gH189hEdB5.l844Z() >> 32)) / 2.0f) - gH189hEdB5.JYycKj(14.0f);
                GH189hEdB gH189hEdB6 = gH189hEdB5;
                GH189hEdB.rDKpR1(gH189hEdB6, new wux8DHSd(oq9Xze3p.w1oFEcp8(new FLGa5(XcKdE5p6S.rj2oTU), new FLGa5(XcKdE5p6S.wZgCypW)), gH189hEdB5.K54fJgGL(), intBitsToFloat), intBitsToFloat, 0L, Token.BREAK);
                int size2 = arrayList5.size();
                int i7 = 0;
                while (true) {
                    float f15 = this.AAWjF6fH;
                    if (i7 >= size2) {
                        float f16 = f5;
                        float f17 = intBitsToFloat;
                        boolean Ads_z4 = z2;
                        GH189hEdB.nRQYckxJL(gH189hEdB6, XcKdE5p6S.v1apS, f17, 0L, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB6.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.OR);
                        for (Iterator it = BVWVeKmIb.pKfbhz1(arrayList5, new tNbxl(ecfmv, rm7UYhg, f15)).iterator(); it.hasNext(); it = it) {
                            String str5 = (String) it.next();
                            H2ruV j8bBm6Bc = EffectDef_uz.j8bBm6Bc(ecfmv, str5, rm7UYhg, f15);
                            long pCMOplmOO = GXIrryl0.pCMOplmOO(gH189hEdB6.K54fJgGL(), GXIrryl0.ADIKda((Float.floatToRawIntBits(j8bBm6Bc.f6rOkeW) << 32) | (Float.floatToRawIntBits(j8bBm6Bc.whjgU) & 4294967295L), f17));
                            EffectDef_uz.rj2oTU(gH189hEdB6, pCMOplmOO, EffectDef_uz.rDKpR1(ecfmv, str5), j8bBm6Bc.ezDzCv6 < f16 ? Ads_z4 : false, str5.equals(str4));
                            gH189hEdB6 = gH189hEdB6;
                            EffectDef_lpDEzQ097.v1apS(gH189hEdB6, VflyhM.f6rOkeW(vflyhM, clntcv2m.lAv1d(str5), new k9aSAXlAz(XcKdE5p6S.IexGxNR, EffectDef_swMCD5Wa.kYyJL6z(10), null, null, null, null, 0L, 0, 0L, null, 16777212), 0L, 1020), 0L, GXIrryl0.pCMOplmOO(pCMOplmOO, (Float.floatToRawIntBits((-((int) (r1.ezDzCv6 >> 32))) / 2.0f) << 32) | (Float.floatToRawIntBits(r2.JYycKj(3.0f) + r2.JYycKj(8.0f)) & 4294967295L)), TimelineKeyframeEngine.ezDzCv6, null, 0, 250);
                        }
                        return rHta768t;
                    }
                    int Ads_i8 = i7 + 1;
                    String str6 = (String) arrayList5.get(i7);
                    float f18 = EffectDef_uz.j8bBm6Bc(ecfmv, str6, rm7UYhg, f15).ezDzCv6;
                    if (f18 <= f5) {
                        f2 = f5;
                        f3 = intBitsToFloat;
                        Ads_z = z2;
                    } else if (!FrFCZD.M2b6zB(str6)) {
                        Ads_z = z2;
                        if (!FrFCZD.EdgpIq(str6, ':') && !FrFCZD.M2b6zB("intensity") && !FrFCZD.EdgpIq("intensity", ':')) {
                            f2 = f5;
                            f3 = intBitsToFloat;
                            GH189hEdB.rDKpR1(gH189hEdB6, new wux8DHSd(oq9Xze3p.w1oFEcp8(new FLGa5(FLGa5.ezDzCv6(EffectDef_uz.rDKpR1(ecfmv, str6), 0.9f * (EffectDef_p54LN8d.j8bBm6Bc(ecfmv.Wfzx5PyIL("light:" + str6 + ":intensity"), f5, 1.5f) / 1.5f))), new FLGa5(FLGa5.ETXmI)), GXIrryl0.pCMOplmOO(gH189hEdB6.K54fJgGL(), GXIrryl0.ADIKda((Float.floatToRawIntBits(r10.f6rOkeW) << 32) | (Float.floatToRawIntBits(r10.whjgU) & 4294967295L), intBitsToFloat)), v9PYFr2V.efpUr(f18, 0.5f, 0.55f, intBitsToFloat)), f3, 0L, Token.BREAK);
                        }
                    }
                    gH189hEdB6 = gH189hEdB6;
                    i7 = Ads_i8;
                    intBitsToFloat = f3;
                    z2 = Ads_z;
                    f5 = f2;
                }
                Analytics_hLre3N.wZgCypW("Failed requirement.");
                return null;
            case 3:
                Rm7UYhg rm7UYhg2 = (Rm7UYhg) obj6;
                Map map2 = (Map) obj5;
                String str7 = (String) obj4;
                String str8 = (String) obj3;
                GH189hEdB gH189hEdB7 = (GH189hEdB) obj;
                gH189hEdB7.getClass();
                float JYycKj2 = gH189hEdB7.JYycKj(1.0f);
                PoseTrack_gUo9vfan guo9vfan = ((Model3D_eCfmV) obj7).ul9uLJUM;
                List list = guo9vfan.efpUr;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB7.l844Z() >> 32));
                float intBitsToFloat3 = Float.intBitsToFloat((int) (gH189hEdB7.l844Z() & 4294967295L));
                float f19 = this.AAWjF6fH;
                for (l1XHl5bQ l1xhl5bq : BVWVeKmIb.pKfbhz1(Timeline_lw0.O6GpiiET(list, (PvWW9H) obj2, guo9vfan, rm7UYhg2, f19, intBitsToFloat2, intBitsToFloat3), new nfyz2(str7, i2))) {
                    boolean efpUr2 = EffectDef_kpF3wsvz.efpUr(l1xhl5bq.f6rOkeW, str7);
                    long j8 = efpUr2 ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.rDKpR1;
                    GXIrryl0 gXIrryl04 = l1xhl5bq.l844Z;
                    if (gXIrryl04 == null) {
                        map = map2;
                        gH189hEdB2 = gH189hEdB7;
                        GH189hEdB.nRQYckxJL(gH189hEdB2, FLGa5.ezDzCv6(j8, efpUr2 ? 0.18f : 0.1f), l1xhl5bq.ezDzCv6, l1xhl5bq.whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.6f), l1xhl5bq.ezDzCv6, l1xhl5bq.whjgU, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(JYycKj2 * 4.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j8, l1xhl5bq.ezDzCv6, l1xhl5bq.whjgU, TimelineKeyframeEngine.ezDzCv6, new rt0wCs((efpUr2 ? 2.0f : 1.5f) * JYycKj2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                    } else {
                        gH189hEdB2 = gH189hEdB7;
                        map = map2;
                        long j9 = j8;
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(j8, efpUr2 ? 0.18f : 0.1f), l1xhl5bq.whjgU, gXIrryl04.f6rOkeW, l1xhl5bq.ezDzCv6 * 2.0f, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.6f), l1xhl5bq.whjgU, gXIrryl04.f6rOkeW, JYycKj2 * 2.0f, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        GH189hEdB.rGxYDgGQl(gH189hEdB2, j9, l1xhl5bq.whjgU, gXIrryl04.f6rOkeW, (efpUr2 ? 1.5f : 1.0f) * JYycKj2, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j9, l1xhl5bq.ezDzCv6, l1xhl5bq.whjgU, TimelineKeyframeEngine.ezDzCv6, new rt0wCs((efpUr2 ? 2.0f : 1.5f) * JYycKj2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                        GH189hEdB.nRQYckxJL(gH189hEdB2, j9, l1xhl5bq.ezDzCv6, gXIrryl04.f6rOkeW, TimelineKeyframeEngine.ezDzCv6, new rt0wCs((efpUr2 ? 2.0f : 1.5f) * JYycKj2, TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                    }
                    gH189hEdB7 = gH189hEdB2;
                    map2 = map;
                }
                GH189hEdB gH189hEdB8 = gH189hEdB7;
                Map Nz1TwXGk = EffectDef_b22.Nz1TwXGk(map2, guo9vfan, rm7UYhg2, f19, Float.intBitsToFloat((int) (gH189hEdB8.l844Z() >> 32)), Float.intBitsToFloat((int) (gH189hEdB8.l844Z() & 4294967295L)));
                List list2 = guo9vfan.nccOKIk2y;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj10 : list2) {
                    if (!EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj10).f6rOkeW, str8)) {
                        arrayList6.add(obj10);
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj11 : list2) {
                    if (EffectDef_kpF3wsvz.efpUr(((Z0ijdx5D) obj11).f6rOkeW, str8)) {
                        arrayList7.add(obj11);
                    }
                }
                ArrayList UwABhz2 = BVWVeKmIb.UwABhz(arrayList7, arrayList6);
                int size3 = UwABhz2.size();
                int UI_i9 = 0;
                while (UI_i9 < size3) {
                    Object obj12 = UwABhz2.get(UI_i9);
                    UI_i9++;
                    Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj12;
                    String str9 = z0ijdx5D.f6rOkeW;
                    List list3 = z0ijdx5D.ezDzCv6;
                    boolean efpUr3 = EffectDef_kpF3wsvz.efpUr(str9, str8);
                    long ezDzCv65 = efpUr3 ? XcKdE5p6S.LjzdkTaiR : FLGa5.ezDzCv6(XcKdE5p6S.nxY6Wnl, z0ijdx5D.AAWjF6fH ? 0.8f : 0.4f);
                    if (efpUr3) {
                        int i10 = i2;
                        for (Object obj13 : list3) {
                            int i11 = i10 + 1;
                            if (i10 < 0) {
                                oq9Xze3p.Je7HgT();
                                throw null;
                            }
                            int i12 = i2;
                            String str10 = (String) obj13;
                            Object obj14 = z0ijdx5D.ul9uLJUM.get(i10);
                            if (((Number) obj14).intValue() < 0) {
                                obj14 = null;
                            }
                            Integer num = (Integer) obj14;
                            if (num == null || (str = (String) list3.get(num.intValue())) == null || (whjgU = Timeline_lw0.whjgU(str, Nz1TwXGk)) == null) {
                                arrayList = UwABhz2;
                                f4 = JYycKj2;
                            } else {
                                arrayList = UwABhz2;
                                f4 = JYycKj2;
                                long j10 = whjgU.f6rOkeW;
                                GXIrryl0 whjgU2 = Timeline_lw0.whjgU(str10, Nz1TwXGk);
                                if (whjgU2 != null) {
                                    long j11 = whjgU2.f6rOkeW;
                                    gH189hEdB = gH189hEdB8;
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, FLGa5.ezDzCv6(XcKdE5p6S.QVd7WzeM, 0.6f), j10, j11, f4 * 4.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv65, j10, j11, f4 * 2.0f, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                                    UwABhz2 = arrayList;
                                    JYycKj2 = f4;
                                    i10 = i11;
                                    i2 = i12;
                                    gH189hEdB8 = gH189hEdB;
                                }
                            }
                            gH189hEdB = gH189hEdB8;
                            UwABhz2 = arrayList;
                            JYycKj2 = f4;
                            i10 = i11;
                            i2 = i12;
                            gH189hEdB8 = gH189hEdB;
                        }
                    }
                    ArrayList arrayList8 = UwABhz2;
                    float f20 = JYycKj2;
                    GH189hEdB gH189hEdB9 = gH189hEdB8;
                    int i13 = i2;
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        GXIrryl0 whjgU3 = Timeline_lw0.whjgU((String) it2.next(), Nz1TwXGk);
                        if (whjgU3 != null) {
                            long j12 = whjgU3.f6rOkeW;
                            GH189hEdB.nRQYckxJL(gH189hEdB9, XcKdE5p6S.QVd7WzeM, (efpUr3 ? 5.5f : 3.5f) * f20, j12, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            j3 = ezDzCv65;
                            GH189hEdB.nRQYckxJL(gH189hEdB9, j3, (efpUr3 ? 4.0f : 2.0f) * f20, j12, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        } else {
                            j3 = ezDzCv65;
                        }
                        ezDzCv65 = j3;
                    }
                    UwABhz2 = arrayList8;
                    JYycKj2 = f20;
                    i2 = i13;
                    gH189hEdB8 = gH189hEdB9;
                }
                return rHta768t;
            default:
                Jz18H jz18H = (Jz18H) obj6;
                G4tDHF71Z g4tDHF71Z = (G4tDHF71Z) obj4;
                long longValue = ((Long) obj).longValue();
                C7xUxTg c7xUxTg = new C7xUxTg(this.ETXmI, jz18H.ul9uLJUM(), (Dr4CJZP) obj5, longValue, jz18H.pCMOplmOO(), longValue, new ZqD48BiG1(1, g4tDHF71Z));
                EffectDef_L2rF0s4.nccOKIk2y(c7xUxTg, longValue, this.AAWjF6fH, jz18H, g4tDHF71Z, (dLG4I) obj3);
                ((DataModel_EyVXRY) obj7).ADIKda = c7xUxTg;
                return rHta768t;
        }
    }

    public /* synthetic */ Graphics_szUOpf(DataModel_EyVXRY eyVXRY, Object obj, Jz18H jz18H, Dr4CJZP dr4CJZP, G4tDHF71Z g4tDHF71Z, float f, dLG4I dlg4i) {
        this.ADIKda = 4;
        this.QVd7WzeM = eyVXRY;
        this.ETXmI = obj;
        this.yzolvGg = jz18H;
        this.LyrUgTu = dr4CJZP;
        this.wZgCypW = g4tDHF71Z;
        this.AAWjF6fH = f;
        this.K9OlLG = dlg4i;
    }

    public /* synthetic */ Graphics_szUOpf(Object obj, Object obj2, Rm7UYhg rm7UYhg, float f, Object obj3, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = rm7UYhg;
        this.AAWjF6fH = f;
        this.LyrUgTu = obj3;
        this.wZgCypW = obj4;
        this.K9OlLG = obj5;
    }
}
