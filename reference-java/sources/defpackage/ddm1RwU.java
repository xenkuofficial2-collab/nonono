package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class ddm1RwU implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ ddm1RwU(wrznDVW wrzndvw, xIoW1C xiow1c, clnTCv2M clntcv2m, DataModel_ku1nCC8J ku1ncc8j, String str, QWR0q2V qWR0q2V, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 2;
        this.QVd7WzeM = wrzndvw;
        this.yzolvGg = xiow1c;
        this.AAWjF6fH = clntcv2m;
        this.LyrUgTu = ku1ncc8j;
        this.ETXmI = str;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01df  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        List LjzdkTaiR;
        Object obj2;
        float f;
        boolean Ads_z;
        m9fuUr m9fuur;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.K9OlLG;
        Object obj4 = this.wZgCypW;
        Object obj5 = this.ETXmI;
        Object obj6 = this.AAWjF6fH;
        Object obj7 = this.QVd7WzeM;
        Object obj8 = this.LyrUgTu;
        Object obj9 = this.yzolvGg;
        switch (i) {
            case 0:
                ArrayList arrayList = (ArrayList) obj7;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                grf9ddm.rinpGNjq6(arrayList.size(), new XEMW9VXbz(new tSurZN(6), 2, arrayList), new Ka1yS(0, arrayList), new PoseTrack_I5TUgJER(new PoseTrack_eKTekpbo(arrayList, (String) obj5, (dLG4I) obj9, (Model3D_eCfmV) obj8, (clnTCv2M) obj6, (Set) obj4, (R7ZJN) obj3), true, 802480018));
                return rHta768t;
            case 1:
                umLoksz umloksz = (umLoksz) obj7;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj9;
                Context context = (Context) obj8;
                clnTCv2M clntcv2m = (clnTCv2M) obj6;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) obj3;
                Uri uri = (Uri) obj;
                DataModel_yluye yluyeVar = (DataModel_yluye) bcoboemnl.getValue();
                bcoboemnl.setValue(null);
                if (uri != null && yluyeVar != null) {
                    bcoboemnl2.setValue(Boolean.TRUE);
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new Uh7pZ(context, uri, yluyeVar, clntcv2m, bcoboemnl3, bcoboemnl4, bcoboemnl2, (Skjdi) null), 3);
                }
                return rHta768t;
            case 2:
                wrznDVW wrzndvw = (wrznDVW) obj7;
                xIoW1C xiow1c = (xIoW1C) obj9;
                clnTCv2M clntcv2m2 = (clnTCv2M) obj6;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj8;
                String str = (String) obj5;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) obj3;
                vKXpG3 vkxpg3 = (vKXpG3) obj;
                vkxpg3.getClass();
                List list = wrzndvw.wZgCypW;
                k2Ltq k2ltq = wrzndvw.ul9uLJUM instanceof uPkbNEF ? new k2Ltq(xiow1c.f6rOkeW, xiow1c.whjgU) : wrzndvw.f6rOkeW();
                int ordinal = vkxpg3.ordinal();
                if (ordinal == 0) {
                    float whjgU = k2ltq.whjgU();
                    float f6rOkeW = k2ltq.f6rOkeW();
                    float f2 = (whjgU * 0.3f) / 2.0f;
                    float f3 = (0.3f * f6rOkeW) / 2.0f;
                    float f4 = whjgU - f2;
                    float f5 = f6rOkeW - f3;
                    float f6 = TimelineKeyframeEngine.ezDzCv6;
                    int i2 = Token.BREAK;
                    float UI_f7 = TimelineKeyframeEngine.ezDzCv6;
                    float f8 = TimelineKeyframeEngine.ezDzCv6;
                    float Ads_f9 = TimelineKeyframeEngine.ezDzCv6;
                    LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new TIe1hOChq(oq9Xze3p.w1oFEcp8(new VlqFMIt(f2, f3, UI_f7, f8, Ads_f9, f6, i2), new VlqFMIt(f4, f3, Ads_f9, f6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.BREAK), new VlqFMIt(f4, f5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.BREAK), new VlqFMIt(f2, f5, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Ads_f9, f6, Token.BREAK)), true));
                } else if (ordinal == 1) {
                    float whjgU2 = k2ltq.whjgU();
                    float f6rOkeW2 = k2ltq.f6rOkeW();
                    float f10 = whjgU2 / 2.0f;
                    float f11 = f6rOkeW2 / 2.0f;
                    float f12 = (whjgU2 * 0.7f) / 2.0f;
                    float f13 = (f6rOkeW2 * 0.7f) / 2.0f;
                    float f14 = f12 * 0.5522848f;
                    float f15 = 0.5522848f * f13;
                    float f16 = -f14;
                    float f17 = -f15;
                    int i3 = 64;
                    LjzdkTaiR = Timeline_xc1.LjzdkTaiR(new TIe1hOChq(oq9Xze3p.w1oFEcp8(new VlqFMIt(f10, f11 - f13, f16, TimelineKeyframeEngine.ezDzCv6, f14, TimelineKeyframeEngine.ezDzCv6, 64), new VlqFMIt(f10 + f12, f11, TimelineKeyframeEngine.ezDzCv6, f17, TimelineKeyframeEngine.ezDzCv6, f15, i3), new VlqFMIt(f10, f11 + f13, f14, TimelineKeyframeEngine.ezDzCv6, f16, TimelineKeyframeEngine.ezDzCv6, 64), new VlqFMIt(f10 - f12, f11, TimelineKeyframeEngine.ezDzCv6, f15, TimelineKeyframeEngine.ezDzCv6, f17, i3)), true));
                } else {
                    if (ordinal != 2) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    LjzdkTaiR = iSrlW8ZYG.ADIKda;
                }
                l7wYZH l7wyzh = new l7wYZH(EffectDef_rFNUJbAal.wDcZsq(list, new SLua6ZE(1, clntcv2m2, clnTCv2M.class, "maskName", "maskName(I)Ljava/lang/String;", 0, 0, 5)), LjzdkTaiR, null, 249);
                Timeline_G5BExk.jaf6vzc1U(ku1ncc8j, str, BVWVeKmIb.Iae6nVod2(list, l7wyzh));
                bcoboemnl5.setValue(new DiUbf(str, vkxpg3 == vKXpG3.QVd7WzeM ? QWR0q2V.ADIKda : QWR0q2V.AAWjF6fH, l7wyzh.f6rOkeW));
                bcoboemnl6.setValue(null);
                return rHta768t;
            case 3:
                l7wYZH l7wyzh2 = (l7wYZH) obj7;
                wrznDVW wrzndvw2 = (wrznDVW) obj9;
                QWR0q2V qWR0q2V = (QWR0q2V) obj6;
                String str2 = (String) obj5;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) obj3;
                int intValue = ((Integer) obj).intValue();
                ((DataModel_rDGEZzxE) obj8).ADIKda(intValue);
                if (intValue == 3 && (l7wyzh2 == null || !l7wyzh2.ul9uLJUM())) {
                    Iterator it = wrzndvw2.wZgCypW.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            if (((l7wYZH) obj2).ul9uLJUM()) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    l7wYZH l7wyzh3 = (l7wYZH) obj2;
                    if (l7wyzh3 != null) {
                        bcoboemnl7.setValue(new DiUbf(str2, qWR0q2V, l7wyzh3.f6rOkeW));
                        bcoboemnl8.setValue(null);
                    }
                }
                return rHta768t;
            case 4:
                String str3 = ((MnRVUi) obj7).f6rOkeW;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) obj5;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) obj8;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) obj6;
                bcOBOeMNL bcoboemnl12 = (bcOBOeMNL) obj4;
                bcOBOeMNL bcoboemnl13 = (bcOBOeMNL) obj3;
                float f18 = TimelineKeyframeEngine.f6rOkeW;
                if (((Boolean) ((bcOBOeMNL) obj9).getValue()).booleanValue()) {
                    ((dLG4I) bcoboemnl10.getValue()).invoke(str3);
                } else if (EffectDef_kpF3wsvz.efpUr((String) bcoboemnl11.getValue(), str3)) {
                    ((dLG4I) bcoboemnl12.getValue()).invoke(bcoboemnl9.getValue());
                } else {
                    ((dLG4I) bcoboemnl13.getValue()).invoke(str3);
                }
                return rHta768t;
            case 5:
                Context context2 = (Context) obj5;
                x1tKun x1tkun = (x1tKun) obj;
                x1tkun.getClass();
                ((DataModel_ku1nCC8J) obj7).add(0, x1tkun);
                EffectDef_VVuLd.l844Z(context2, x1tkun);
                Timeline_lw0.l844Z((umLoksz) obj9, (bcOBOeMNL) obj8, context2, (bcOBOeMNL) obj6, (bcOBOeMNL) obj4, (bcOBOeMNL) obj3, x1tkun.l844Z, x1tkun.f6rOkeW);
                return rHta768t;
            case 6:
                long longValue = ((Long) obj).longValue();
                return PoseTrack_fr1.whjgU(Graphics_yhKfRoIU.qKXwb9((hykPaUvU) obj7, (String) obj5, (ib3rYY) obj9, (Timeline_DK9QFO) obj8, (wrznDVW) obj6, (QoGMi) obj4, (mRYsLmT) obj3, longValue), longValue);
            default:
                b8EGQqp b8egqqp = (b8EGQqp) obj9;
                List list2 = (List) obj8;
                ArrayList arrayList2 = (ArrayList) obj7;
                GLRender_OJUnVTXYQ oJUnVTXYQ = (GLRender_OJUnVTXYQ) obj6;
                String str4 = (String) obj5;
                dkcVCxAD dkcvcxad = (dkcVCxAD) obj4;
                bcOBOeMNL bcoboemnl14 = (bcOBOeMNL) obj3;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                if (b8egqqp != null) {
                    long ezDzCv6 = FLGa5.ezDzCv6(XcKdE5p6S.rGxYDgGQl, 0.4f);
                    float f19 = 1.0f;
                    float JYycKj = gH189hEdB.JYycKj(1.0f);
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        DataModel_yluye yluyeVar2 = (DataModel_yluye) it2.next();
                        p8Co9j p8co9j = (p8Co9j) yluyeVar2.ADIKda;
                        p8Co9j p8co9j2 = (p8Co9j) yluyeVar2.AAWjF6fH;
                        GXIrryl0 whjgU3 = b8egqqp.whjgU(p8co9j);
                        if (whjgU3 != null) {
                            float f20 = f19;
                            Iterator it3 = it2;
                            long j = whjgU3.f6rOkeW;
                            GXIrryl0 whjgU4 = b8egqqp.whjgU(p8co9j2);
                            if (whjgU4 != null) {
                                GH189hEdB.rGxYDgGQl(gH189hEdB, ezDzCv6, j, whjgU4.f6rOkeW, JYycKj, 0, null, TimelineKeyframeEngine.ezDzCv6, 496);
                            }
                            f19 = f20;
                            it2 = it3;
                        }
                    }
                    float f21 = f19;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj10 = arrayList2.get(i4);
                        i4++;
                        wrznDVW wrzndvw3 = (wrznDVW) obj10;
                        BR5hKZl9 bR5hKZl9 = wrzndvw3.ul9uLJUM;
                        String str5 = wrzndvw3.f6rOkeW;
                        if (!(bR5hKZl9 instanceof uPkbNEF) && (m9fuur = (m9fuUr) ((Map) oJUnVTXYQ.QVd7WzeM).get(str5)) != null) {
                            k2Ltq f6rOkeW3 = wrzndvw3.f6rOkeW();
                            GXIrryl0 ul9uLJUM = b8egqqp.f6rOkeW.ul9uLJUM((f6rOkeW3.whjgU() * m9fuur.HFMOOd6dn) + m9fuur.f6rOkeW, (f6rOkeW3.f6rOkeW() * m9fuur.pCMOplmOO) + m9fuur.whjgU, -m9fuur.ADIKda);
                            GXIrryl0 gXIrryl0 = ul9uLJUM != null ? new GXIrryl0(GXIrryl0.pCMOplmOO(b8egqqp.ezDzCv6, GXIrryl0.ADIKda(ul9uLJUM.f6rOkeW, b8egqqp.whjgU))) : null;
                            if (gXIrryl0 != null) {
                                long j2 = gXIrryl0.f6rOkeW;
                                long j3 = EffectDef_kpF3wsvz.efpUr(str5, str4) ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.nxY6Wnl;
                                GH189hEdB.nRQYckxJL(gH189hEdB, j3, gH189hEdB.JYycKj(8.0f), j2, TimelineKeyframeEngine.ezDzCv6, new rt0wCs(gH189hEdB.JYycKj(2.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30), Token.ASSIGN_MOD);
                                GH189hEdB.nRQYckxJL(gH189hEdB, j3, gH189hEdB.JYycKj(2.5f), j2, TimelineKeyframeEngine.ezDzCv6, null, 120);
                            }
                        }
                    }
                    if (dkcvcxad != null) {
                        KWun3 kWun3 = dkcvcxad.whjgU;
                        kRu1iXQLz kru1ixqlz = (kRu1iXQLz) bcoboemnl14.getValue();
                        float JYycKj2 = gH189hEdB.JYycKj(3.0f);
                        float JYycKj3 = gH189hEdB.JYycKj(14.0f);
                        boolean z2 = kru1ixqlz != null;
                        int ordinal2 = kWun3.f6rOkeW.ordinal();
                        if (ordinal2 == 0) {
                            float f22 = JYycKj2;
                            boolean z3 = z2;
                            for (YLMpteBV yLMpteBV : kWun3.UgSSdblux) {
                                boolean Ads_z4 = yLMpteBV.ul9uLJUM;
                                R2Q1MD r2q1md = yLMpteBV.f6rOkeW;
                                if (Ads_z4) {
                                    boolean z5 = (kru1ixqlz != null ? kru1ixqlz.f6rOkeW : null) == UmOaSJq.ADIKda && kru1ixqlz.whjgU == r2q1md;
                                    if (!z3 || z5) {
                                        long j4 = yLMpteBV.whjgU;
                                        long j5 = yLMpteBV.ezDzCv6;
                                        long yzolvGg = z5 ? XcKdE5p6S.wDcZsq : PoseTrack_m6rBuRHqC.yzolvGg(r2q1md);
                                        long HFMOOd6dn = GXIrryl0.HFMOOd6dn(j5, j4);
                                        float l844Z = GXIrryl0.l844Z(HFMOOd6dn);
                                        if (l844Z < f21) {
                                            f = f22;
                                        } else {
                                            long ezDzCv62 = GXIrryl0.ezDzCv6(HFMOOd6dn, l844Z);
                                            long floatToRawIntBits = (Float.floatToRawIntBits(-Float.intBitsToFloat((int) (ezDzCv62 & 4294967295L))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (ezDzCv62 >> 32))) & 4294967295L);
                                            float min = Math.min(JYycKj3, 0.6f * l844Z);
                                            long HFMOOd6dn2 = GXIrryl0.HFMOOd6dn(j5, GXIrryl0.ADIKda(ezDzCv62, min));
                                            f = f22;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB, yzolvGg, j4, HFMOOd6dn2, f, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                                            OEaAD f6rOkeW4 = Z4fwu.f6rOkeW();
                                            f6rOkeW4.AAWjF6fH(Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)));
                                            int i5 = (int) (HFMOOd6dn2 >> 32);
                                            int i6 = (int) (floatToRawIntBits >> 32);
                                            int i7 = (int) (HFMOOd6dn2 & 4294967295L);
                                            int Ads_i8 = (int) (floatToRawIntBits & 4294967295L);
                                            f6rOkeW4.ADIKda((Float.intBitsToFloat(i6) * min * 0.5f) + Float.intBitsToFloat(i5), (Float.intBitsToFloat(Ads_i8) * min * 0.5f) + Float.intBitsToFloat(i7));
                                            f6rOkeW4.ADIKda(Float.intBitsToFloat(i5) - ((Float.intBitsToFloat(i6) * min) * 0.5f), Float.intBitsToFloat(i7) - ((Float.intBitsToFloat(Ads_i8) * min) * 0.5f));
                                            f6rOkeW4.UgSSdblux();
                                            GH189hEdB.vw9q9qHLp(gH189hEdB, f6rOkeW4, yzolvGg, TimelineKeyframeEngine.ezDzCv6, null, 60);
                                        }
                                        f22 = f;
                                    }
                                }
                            }
                        } else {
                            if (ordinal2 != 1) {
                                Analytics_hLre3N.ADIKda();
                                return null;
                            }
                            Iterator it4 = kWun3.HFMOOd6dn.iterator();
                            while (it4.hasNext()) {
                                F0PKhkg f0PKhkg = (F0PKhkg) it4.next();
                                boolean z6 = (kru1ixqlz != null ? kru1ixqlz.f6rOkeW : null) == UmOaSJq.AAWjF6fH && kru1ixqlz.whjgU == f0PKhkg.f6rOkeW;
                                if (!z2 || z6) {
                                    long yzolvGg2 = z6 ? XcKdE5p6S.wDcZsq : PoseTrack_m6rBuRHqC.yzolvGg(f0PKhkg.f6rOkeW);
                                    List list3 = f0PKhkg.whjgU;
                                    List list4 = f0PKhkg.ezDzCv6;
                                    int size2 = list3.size();
                                    if (size2 >= 2) {
                                        long ezDzCv63 = FLGa5.ezDzCv6(yzolvGg2, FLGa5.l844Z(yzolvGg2) * 0.35f);
                                        float JYycKj4 = gH189hEdB.JYycKj(1.5f);
                                        int UI_i9 = 0;
                                        while (UI_i9 < size2) {
                                            int i10 = UI_i9 + 1;
                                            float f23 = JYycKj2;
                                            int i11 = i10 % size2;
                                            Iterator it5 = it4;
                                            if (((Boolean) ((UI_i9 < 0 || UI_i9 >= list4.size()) ? Boolean.TRUE : list4.get(UI_i9))).booleanValue()) {
                                                if (((Boolean) ((i11 < 0 || i11 >= list4.size()) ? Boolean.TRUE : list4.get(i11))).booleanValue()) {
                                                    Ads_z = true;
                                                    boolean z7 = z2;
                                                    GH189hEdB.rGxYDgGQl(gH189hEdB, !Ads_z ? yzolvGg2 : ezDzCv63, ((GXIrryl0) list3.get(UI_i9)).f6rOkeW, ((GXIrryl0) list3.get(i11)).f6rOkeW, !Ads_z ? f23 : JYycKj4, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                                                    it4 = it5;
                                                    JYycKj2 = f23;
                                                    UI_i9 = i10;
                                                    z2 = z7;
                                                }
                                            }
                                            Ads_z = false;
                                            boolean z72 = z2;
                                            GH189hEdB.rGxYDgGQl(gH189hEdB, !Ads_z ? yzolvGg2 : ezDzCv63, ((GXIrryl0) list3.get(UI_i9)).f6rOkeW, ((GXIrryl0) list3.get(i11)).f6rOkeW, !Ads_z ? f23 : JYycKj4, 1, null, TimelineKeyframeEngine.ezDzCv6, 480);
                                            it4 = it5;
                                            JYycKj2 = f23;
                                            UI_i9 = i10;
                                            z2 = z72;
                                        }
                                    }
                                }
                            }
                        }
                        long j6 = (kru1ixqlz != null ? kru1ixqlz.f6rOkeW : null) == UmOaSJq.QVd7WzeM ? XcKdE5p6S.wDcZsq : XcKdE5p6S.IexGxNR;
                        GH189hEdB.nRQYckxJL(gH189hEdB, XcKdE5p6S.QVd7WzeM, gH189hEdB.JYycKj(5.5f), kWun3.whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                        GH189hEdB.nRQYckxJL(gH189hEdB, j6, gH189hEdB.JYycKj(4.0f), kWun3.whjgU, TimelineKeyframeEngine.ezDzCv6, null, 120);
                    }
                }
                return rHta768t;
        }
    }

    public /* synthetic */ ddm1RwU(l7wYZH l7wyzh, wrznDVW wrzndvw, DataModel_rDGEZzxE rdgezzxe, QWR0q2V qWR0q2V, String str, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = 3;
        this.QVd7WzeM = l7wyzh;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = rdgezzxe;
        this.AAWjF6fH = qWR0q2V;
        this.ETXmI = str;
        this.wZgCypW = bcoboemnl;
        this.K9OlLG = bcoboemnl2;
    }

    public /* synthetic */ ddm1RwU(b8EGQqp b8egqqp, List list, ArrayList arrayList, GLRender_OJUnVTXYQ oJUnVTXYQ, String str, dkcVCxAD dkcvcxad, bcOBOeMNL bcoboemnl) {
        this.ADIKda = 7;
        this.yzolvGg = b8egqqp;
        this.LyrUgTu = list;
        this.QVd7WzeM = arrayList;
        this.AAWjF6fH = oJUnVTXYQ;
        this.ETXmI = str;
        this.wZgCypW = dkcvcxad;
        this.K9OlLG = bcoboemnl;
    }

    public /* synthetic */ ddm1RwU(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
        this.LyrUgTu = obj4;
        this.AAWjF6fH = obj5;
        this.wZgCypW = obj6;
        this.K9OlLG = obj7;
    }
}
