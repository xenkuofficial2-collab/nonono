package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class h2j4Ma implements vcdmTr {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ h2j4Ma(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, ziZyFV zizyfv, bcOBOeMNL bcoboemnl3) {
        this.ADIKda = 0;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = bcoboemnl2;
        this.yzolvGg = zizyfv;
        this.ETXmI = bcoboemnl3;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5;
        lxsqNz lxsqnz;
        Object obj6;
        int i;
        int i2;
        int i3;
        int nextInt;
        OfhZnUJa ofhZnUJa;
        String str;
        PoseTrack_I5TUgJER i5TUgJER;
        boolean ADIKda;
        Object NypfFTf;
        int i4;
        int i5 = this.ADIKda;
        ss1 ss1Var = FIgRr.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj7 = this.yzolvGg;
        Object obj8 = this.ETXmI;
        Object obj9 = this.QVd7WzeM;
        Object obj10 = this.AAWjF6fH;
        switch (i5) {
            case 0:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj9;
                ziZyFV zizyfv = (ziZyFV) obj7;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj8;
                String str2 = (String) obj;
                Ixl3hV35m ixl3hV35m = (Ixl3hV35m) obj2;
                int intValue = ((Integer) obj3).intValue();
                float floatValue = ((Float) obj4).floatValue();
                str2.getClass();
                ixl3hV35m.getClass();
                ((bcOBOeMNL) obj10).setValue(null);
                Iterator it = ((Model3D_eCfmV) bcoboemnl.getValue()).ul9uLJUM.u7AVZt5.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((ziZyFV) next).f6rOkeW, zizyfv.f6rOkeW)) {
                            obj5 = next;
                        }
                    } else {
                        obj5 = null;
                    }
                }
                ziZyFV zizyfv2 = (ziZyFV) obj5;
                if (zizyfv2 != null) {
                    ((dLG4I) bcoboemnl2.getValue()).invoke(((Model3D_eCfmV) bcoboemnl.getValue()).OOSfM96gc(ziZyFV.f6rOkeW(zizyfv2, null, str2, null, ixl3hV35m, intValue, floatValue, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, null, false, 262029)));
                }
                return rHta768t;
            case 1:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj10;
                VflyhM vflyhM = (VflyhM) obj9;
                t5tKsKVF0 t5tkskvf0 = (t5tKsKVF0) obj8;
                BiWD0 biWD0 = (BiWD0) obj7;
                String str3 = (String) obj;
                c65denh c65denhVar = (c65denh) obj2;
                float floatValue2 = ((Float) obj3).floatValue();
                float floatValue3 = ((Float) obj4).floatValue();
                str3.getClass();
                c65denhVar.getClass();
                ListIterator listIterator = ku1ncc8j.listIterator();
                int i6 = 0;
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        i6 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, str3)) {
                        i6++;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i6);
                BR5hKZl9 bR5hKZl9 = wrzndvw != null ? wrzndvw.ul9uLJUM : null;
                yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                if (ynf4kkn != null && (lxsqnz = ynf4kkn.O6GpiiET) != null) {
                    c65denh c65denhVar2 = c65denh.yzolvGg;
                    c65denh c65denhVar3 = c65denh.VqSO4Lt;
                    yNf4kkN f6rOkeW = (c65denhVar == c65denhVar2 || c65denhVar == c65denhVar3) ? yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, EffectDef_p54LN8d.j8bBm6Bc(floatValue2, 20.0f, 8000.0f), TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, null, 2097023) : yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, lxsqNz.f6rOkeW(lxsqnz, EffectDef_p54LN8d.j8bBm6Bc(floatValue3, TimelineKeyframeEngine.ezDzCv6, 8000.0f), null, 2), 1048575);
                    if (!f6rOkeW.equals(ynf4kkn)) {
                        wrznDVW wrzndvw2 = (wrznDVW) Timeline_G5BExk.tPiw8((wrznDVW) ku1ncc8j.get(i6), f6rOkeW, vflyhM, 0.5f).f6rOkeW;
                        BR5hKZl9 bR5hKZl92 = wrzndvw2.ul9uLJUM;
                        bR5hKZl92.getClass();
                        yNf4kkN ynf4kkn2 = (yNf4kkN) bR5hKZl92;
                        ku1ncc8j.set(i6, wrzndvw2);
                        float f = c65denhVar == c65denhVar3 ? ynf4kkn.pCMOplmOO - ynf4kkn2.pCMOplmOO : 0.0f;
                        float f2 = c65denhVar == c65denh.QVd7WzeM ? ynf4kkn.ADIKda - ynf4kkn2.ADIKda : 0.0f;
                        if (f != TimelineKeyframeEngine.ezDzCv6 || f2 != TimelineKeyframeEngine.ezDzCv6) {
                            Timeline_G5BExk.Cv9s9ayQ(t5tkskvf0, biWD0, str3, f, f2, TimelineKeyframeEngine.ezDzCv6);
                        }
                    }
                }
                return rHta768t;
            case 2:
                AdiWBdA adiWBdA = (AdiWBdA) obj9;
                clnTCv2M clntcv2m = (clnTCv2M) obj7;
                String str4 = (String) obj;
                float floatValue4 = ((Float) obj2).floatValue();
                float floatValue5 = ((Float) obj3).floatValue();
                float floatValue6 = ((Float) obj4).floatValue();
                str4.getClass();
                ((OeH2scV0n) obj10).f6rOkeW();
                String str5 = ((wrznDVW) obj8).f6rOkeW;
                str5.getClass();
                WcEWMG wcEWMG = adiWBdA.f6rOkeW;
                ListIterator listIterator2 = wcEWMG.f6rOkeW.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        Object next2 = l3yuamda62.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) next2).f6rOkeW, str5)) {
                            obj6 = next2;
                        }
                    } else {
                        obj6 = null;
                    }
                }
                wrznDVW wrzndvw3 = (wrznDVW) obj6;
                if (wrzndvw3 != null && adiWBdA.f6rOkeW(wrzndvw3, 1, clntcv2m)) {
                    fGWhN AAWjF6fH = AdiWBdA.AAWjF6fH(new fGWhN(PoseTrack_HQZUzW.O6GpiiET(PoseTrack_HQZUzW.nccOKIk2y(wcEWMG.f6rOkeW)), str4, floatValue4, floatValue5, floatValue6, null, 224), AdiWBdA.pCMOplmOO(wrzndvw3, clntcv2m));
                    Object ADIKda2 = wcEWMG.ADIKda();
                    wcEWMG.AAWjF6fH(str5, new Knl0vSi(AAWjF6fH, 0));
                    wcEWMG.whjgU(ADIKda2);
                    GkvO8DQb gkvO8DQb = adiWBdA.whjgU;
                    String str6 = AAWjF6fH.f6rOkeW;
                    str6.getClass();
                    gkvO8DQb.l844Z("param:" + str6 + ":value");
                }
                return rHta768t;
            case 3:
                List list = (List) obj10;
                OfhZnUJa ofhZnUJa2 = (OfhZnUJa) obj9;
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj8;
                HZG6iE9 hZG6iE9 = (HZG6iE9) obj7;
                int intValue2 = ((Integer) obj).intValue();
                xxxBs8 xxxbs8 = (xxxBs8) obj2;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                xxxbs8.getClass();
                if ((intValue3 & 6) == 0) {
                    i = intValue3 | (a9wpCYS.l844Z(intValue2) ? 4 : 2);
                } else {
                    i = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 32 : 16;
                }
                if (!a9wpCYS.EdgpIq(i & 1, (i & Token.DOTDOT) != 146)) {
                    a9wpCYS.VIhQS3();
                    return rHta768t;
                }
                DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) list.get(intValue2);
                w2wd8d w2wd8dVar = (w2wd8d) ghiqyibc.ADIKda;
                PKZt48 pKZt48 = (PKZt48) ghiqyibc.AAWjF6fH;
                String str7 = (String) ghiqyibc.QVd7WzeM;
                ArrayList ezDzCv6 = ofhZnUJa2.ezDzCv6();
                if (ezDzCv6.isEmpty()) {
                    i2 = 0;
                } else {
                    int size = ezDzCv6.size();
                    i2 = 0;
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj11 = ezDzCv6.get(i7);
                        i7++;
                        DataModel_yluye ADIKda3 = MediaCodec_L8WylxF6.ADIKda((String) obj11);
                        if ((ADIKda3 != null ? (w2wd8d) ADIKda3.ADIKda : null) == w2wd8dVar && (i2 = i2 + 1) < 0) {
                            oq9Xze3p.VIhQS3();
                            throw null;
                        }
                    }
                }
                xsf5ve8ae.getClass();
                w2wd8dVar.getClass();
                int Ads_i8 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
                if (Ads_i8 == 1) {
                    i3 = 3;
                } else {
                    if (Ads_i8 != 2 && Ads_i8 != 3) {
                        Analytics_hLre3N.ADIKda();
                        return null;
                    }
                    i3 = 2;
                }
                Iterable yll1s = new yLL1s(1, i3, 1);
                if (!(yll1s instanceof Collection) || !((Collection) yll1s).isEmpty()) {
                    Iterator it2 = yll1s.iterator();
                    do {
                        vga4y9f vga4y9fVar = (vga4y9f) it2;
                        if (vga4y9fVar.QVd7WzeM) {
                            nextInt = vga4y9fVar.nextInt();
                            ofhZnUJa = xsf5ve8ae.HFMOOd6dn;
                            int UI_i9 = CN6KhK5.f6rOkeW[w2wd8dVar.ordinal()];
                            if (UI_i9 == 1) {
                                str = "R";
                            } else if (UI_i9 == 2) {
                                str = "W";
                            } else {
                                if (UI_i9 != 3) {
                                    Analytics_hLre3N.ADIKda();
                                    return null;
                                }
                                str = "E";
                            }
                        }
                    } while (ofhZnUJa.whjgU(lwH0w.pCMOplmOO(nextInt, str)) != null);
                    boolean Ads_z = !r9;
                    if (i2 > 0 || !r9) {
                        a9wpCYS.rinpGNjq6(1133799767);
                        a9wpCYS.VqSO4Lt(false);
                        i5TUgJER = null;
                    } else {
                        a9wpCYS.rinpGNjq6(36570114);
                        PoseTrack_I5TUgJER ABtCvv = EffectDef_ahYTF0COw.ABtCvv(1844845887, new zXHEwl(i2, w2wd8dVar), a9wpCYS);
                        a9wpCYS.VqSO4Lt(false);
                        i5TUgJER = ABtCvv;
                    }
                    ADIKda = a9wpCYS.ADIKda(xsf5ve8ae) | a9wpCYS.l844Z(w2wd8dVar.ordinal()) | a9wpCYS.HFMOOd6dn(hZG6iE9);
                    NypfFTf = a9wpCYS.NypfFTf();
                    if (!ADIKda || NypfFTf == ss1Var) {
                        NypfFTf = new GLRender_XMYt1(21, xsf5ve8ae, w2wd8dVar, hZG6iE9);
                        a9wpCYS.IlzY9q(NypfFTf);
                    }
                    EffectDef_SzY3wFc.whjgU(pKZt48, str7, Ads_z, xxxbs8, i5TUgJER, (OeH2scV0n) NypfFTf, a9wpCYS, (i << 6) & 7168, 0);
                    return rHta768t;
                }
                r9 = false;
                boolean z2 = !r9;
                if (i2 > 0) {
                }
                a9wpCYS.rinpGNjq6(1133799767);
                a9wpCYS.VqSO4Lt(false);
                i5TUgJER = null;
                ADIKda = a9wpCYS.ADIKda(xsf5ve8ae) | a9wpCYS.l844Z(w2wd8dVar.ordinal()) | a9wpCYS.HFMOOd6dn(hZG6iE9);
                NypfFTf = a9wpCYS.NypfFTf();
                if (!ADIKda) {
                }
                NypfFTf = new GLRender_XMYt1(21, xsf5ve8ae, w2wd8dVar, hZG6iE9);
                a9wpCYS.IlzY9q(NypfFTf);
                EffectDef_SzY3wFc.whjgU(pKZt48, str7, z2, xxxbs8, i5TUgJER, (OeH2scV0n) NypfFTf, a9wpCYS, (i << 6) & 7168, 0);
                return rHta768t;
            default:
                ArrayList arrayList = (ArrayList) obj10;
                bVWC7MU bvwc7mu = (bVWC7MU) obj9;
                dLG4I dlg4i = (dLG4I) obj8;
                de0C1i de0c1i = (de0C1i) obj7;
                int intValue4 = ((Integer) obj).intValue();
                xxxBs8 xxxbs82 = (xxxBs8) obj2;
                PoseTrack_A9wpCYS a9wpCYS2 = (PoseTrack_A9wpCYS) obj3;
                int intValue5 = ((Integer) obj4).intValue();
                xxxbs82.getClass();
                if ((intValue5 & 6) == 0) {
                    i4 = intValue5 | (a9wpCYS2.l844Z(intValue4) ? 4 : 2);
                } else {
                    i4 = intValue5;
                }
                if ((intValue5 & 48) == 0) {
                    i4 |= a9wpCYS2.HFMOOd6dn(xxxbs82) ? 32 : 16;
                }
                if (a9wpCYS2.EdgpIq(i4 & 1, (i4 & Token.DOTDOT) != 146)) {
                    xGFpu xgfpu = (xGFpu) arrayList.get(intValue4);
                    long floatValue7 = (long) (((Number) de0c1i.getValue()).floatValue() * 2600.0f);
                    boolean HFMOOd6dn = a9wpCYS2.HFMOOd6dn(dlg4i) | a9wpCYS2.ADIKda(arrayList) | ((i4 & 14) == 4);
                    Object NypfFTf2 = a9wpCYS2.NypfFTf();
                    if (HFMOOd6dn || NypfFTf2 == ss1Var) {
                        NypfFTf2 = new tnOsXP9a(dlg4i, arrayList, intValue4, 3);
                        a9wpCYS2.IlzY9q(NypfFTf2);
                    }
                    EffectDef_SzY3wFc.ETXmI(xgfpu, floatValue7, bvwc7mu, xxxbs82, (OeH2scV0n) NypfFTf2, a9wpCYS2, (i4 << 6) & 7168);
                } else {
                    a9wpCYS2.VIhQS3();
                }
                return rHta768t;
        }
    }

    public /* synthetic */ h2j4Ma(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }
}
