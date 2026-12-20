package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Handler;
import java.Ads_io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_LOUczobE implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ Graphics_LOUczobE(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:303:0x053a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x05da  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        DataModel_yluye yluyeVar;
        Object mKDpR;
        Object invoke;
        Object obj2;
        Typeface UgSSdblux;
        dJL20v djl20v;
        Object obj3;
        int i = 5;
        int i2 = 12;
        int i3 = 0;
        int i4 = 1;
        switch (this.ADIKda) {
            case 0:
                fQrfCTWK fqrfctwk = (fQrfCTWK) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.QVd7WzeM;
                ((HSWWpyqj) obj).getClass();
                iF46Nr66 if46nr66 = new iF46Nr66(0, bcoboemnl);
                fqrfctwk.HFMOOd6dn().f6rOkeW(if46nr66);
                return new UI_fnUWUq(fqrfctwk, 4, if46nr66);
            case 1:
                ((DzgBfVgY) this.AAWjF6fH).f6rOkeW(Math.round(((Float) obj).floatValue() * 100.0f), ((NVU1I76T) this.QVd7WzeM).HFMOOd6dn());
                return RHta768t.f6rOkeW;
            case 2:
                JjoYl jjoYl = (JjoYl) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.QVd7WzeM;
                String str = (String) obj;
                str.getClass();
                bcoboemnl2.setValue(Boolean.FALSE);
                jjoYl.f6rOkeW.tbvUv(str, null);
                return RHta768t.f6rOkeW;
            case 3:
                LeA3oG leA3oG = (LeA3oG) this.AAWjF6fH;
                String str2 = (String) this.QVd7WzeM;
                HyAptSK hyAptSK = (HyAptSK) obj;
                hyAptSK.getClass();
                String str3 = hyAptSK.f6rOkeW;
                boolean Ads_z = !hyAptSK.ezDzCv6;
                leA3oG.getClass();
                str3.getClass();
                leA3oG.ETXmI(str2, str3, new tWZdrgNAJ(i2, Ads_z));
                return RHta768t.f6rOkeW;
            case 4:
                WcEWMG wcEWMG = (WcEWMG) this.AAWjF6fH;
                GkvO8DQb gkvO8DQb = (GkvO8DQb) this.QVd7WzeM;
                HSWWpyqj hSWWpyqj = (HSWWpyqj) obj;
                hSWWpyqj.getClass();
                return new UI_fnUWUq(hSWWpyqj, wcEWMG, gkvO8DQb);
            case 5:
                HZG6iE9 hZG6iE9 = (HZG6iE9) this.AAWjF6fH;
                wrznDVW wrzndvw = (wrznDVW) this.QVd7WzeM;
                Long l = (Long) obj;
                l.getClass();
                return Long.valueOf(((Number) hZG6iE9.invoke(wrzndvw, l)).longValue());
            case 6:
                Graphics_d1CbL d1cbl = (Graphics_d1CbL) this.AAWjF6fH;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.QVd7WzeM;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                gH189hEdB.getClass();
                float f = 2.0f;
                float JYycKj = gH189hEdB.JYycKj(2.0f);
                float JYycKj2 = gH189hEdB.JYycKj(4.0f);
                float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) * 1.25f;
                float f2 = 1.0f * intBitsToFloat;
                float f3 = JYycKj * 2.0f;
                float f4 = intBitsToFloat - f3;
                float intBitsToFloat2 = Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)) - f3;
                if (f4 > TimelineKeyframeEngine.ezDzCv6 && intBitsToFloat2 > TimelineKeyframeEngine.ezDzCv6) {
                    Bitmap bitmap = d1cbl.f6rOkeW;
                    if (bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
                        float min = Math.min(f4 / bitmap.getWidth(), intBitsToFloat2 / bitmap.getHeight());
                        int JYycKj3 = ModelVideoImportPipeline.JYycKj(bitmap.getWidth() * min);
                        if (JYycKj3 < 1) {
                            JYycKj3 = 1;
                        }
                        int JYycKj4 = ModelVideoImportPipeline.JYycKj(bitmap.getHeight() * min);
                        if (JYycKj4 < 1) {
                            JYycKj4 = 1;
                        }
                        int JYycKj5 = ModelVideoImportPipeline.JYycKj(((intBitsToFloat2 - JYycKj4) / 2.0f) + JYycKj);
                        float JYycKj6 = gH189hEdB.JYycKj(2.0f);
                        long floatToRawIntBits = (Float.floatToRawIntBits(JYycKj6) << 32) | (Float.floatToRawIntBits(JYycKj6) & 4294967295L);
                        float min2 = Math.min(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)), ((Number) ((XDGk235gC) oeH2scV0n.f6rOkeW()).pCMOplmOO()).floatValue());
                        int floor = (int) Math.floor(((((Number) r0.UgSSdblux()).floatValue() - JYycKj2) - intBitsToFloat) / f2);
                        if (floor < 0) {
                            floor = 0;
                        }
                        while (true) {
                            float f5 = (floor * f2) + JYycKj2;
                            if (f5 < min2 && (floor <= 0 || f5 + intBitsToFloat <= Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)))) {
                                int i5 = JYycKj5;
                                int i6 = JYycKj3;
                                RHta768t rHta768t2 = rHta768t;
                                int i7 = JYycKj4;
                                GH189hEdB.u7AVZt5(gH189hEdB, XcKdE5p6S.w1oFEcp8, (Float.floatToRawIntBits(JYycKj) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), floatToRawIntBits, null, TimelineKeyframeEngine.ezDzCv6, 240);
                                GH189hEdB.rinpGNjq6(gH189hEdB, d1cbl, 0L, 0L, (ModelVideoImportPipeline.JYycKj(((f4 - i6) / r34) + (f5 + JYycKj)) << 32) | (i5 & 4294967295L), (i6 << 32) | (i7 & 4294967295L), TimelineKeyframeEngine.ezDzCv6, null, 0, 998);
                                JYycKj3 = i6;
                                JYycKj4 = i7;
                                JYycKj5 = i5;
                                floor++;
                                rHta768t = rHta768t2;
                                floatToRawIntBits = floatToRawIntBits;
                                f = f;
                                f2 = f2;
                            }
                        }
                    }
                }
                return rHta768t;
            case 7:
                MnRVUi mnRVUi = (MnRVUi) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.QVd7WzeM;
                String str4 = mnRVUi.f6rOkeW;
                float f6 = TimelineKeyframeEngine.f6rOkeW;
                Set set = (Set) bcoboemnl3.getValue();
                bcoboemnl3.setValue(set.contains(str4) ? MediaCodec_L8WylxF6.UgSSdblux(set, str4) : MediaCodec_L8WylxF6.QVd7WzeM(set, str4));
                return RHta768t.f6rOkeW;
            case 8:
                Context context = (Context) this.AAWjF6fH;
                dLG4I dlg4i = (dLG4I) this.QVd7WzeM;
                yJVlCeuoc yjvlceuoc = (yJVlCeuoc) obj;
                yjvlceuoc.getClass();
                String str5 = yjvlceuoc.f6rOkeW;
                context.getClass();
                str5.getClass();
                List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(str5);
                String string = ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_recent_effects").AAWjF6fH).getString("ids", null);
                if (string == null) {
                    string = "";
                }
                List K54fJgGL = FrFCZD.K54fJgGL(string, new String[]{","});
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : K54fJgGL) {
                    if (!FrFCZD.M2b6zB((String) obj4)) {
                        arrayList.add(obj4);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int Ads_i8 = 0;
                while (Ads_i8 < size) {
                    Object obj5 = arrayList.get(Ads_i8);
                    Ads_i8++;
                    if (!EffectDef_kpF3wsvz.efpUr((String) obj5, str5)) {
                        arrayList2.add(obj5);
                    }
                }
                EffectDef_merbN6e.udFZ2CUi(context, "keyflow_recent_effects").wZgCypW("ids", BVWVeKmIb.RB9Whqf(BVWVeKmIb.tDwmhV29(BVWVeKmIb.UwABhz(arrayList2, LjzdkTaiR), 12), ",", null, null, null, 62));
                dlg4i.invoke(str5);
                return RHta768t.f6rOkeW;
            case 9:
                GDlMcAC gDlMcAC = (GDlMcAC) this.AAWjF6fH;
                HyAptSK hyAptSK2 = (HyAptSK) this.QVd7WzeM;
                String str6 = (String) obj;
                str6.getClass();
                gDlMcAC.whjgU(hyAptSK2, "dataTable", str6);
                return RHta768t.f6rOkeW;
            case 10:
                GLRender_lntaN lntan = (GLRender_lntaN) this.AAWjF6fH;
                float[] fArr = (float[]) this.QVd7WzeM;
                List list = (List) obj;
                list.getClass();
                return lntan.v1apS(list, fArr);
            case 11:
                ((dLG4I) this.AAWjF6fH).invoke(oV6mVb.f6rOkeW((oV6mVb) this.QVd7WzeM, null, ((Float) obj).floatValue(), 1));
                return RHta768t.f6rOkeW;
            case 12:
                fFCP1 ffcp1 = (fFCP1) this.AAWjF6fH;
                dLG4I dlg4i2 = (dLG4I) this.QVd7WzeM;
                float floatValue = ((Float) obj).floatValue();
                fFCP1.f6rOkeW(ffcp1);
                dlg4i2.invoke(Float.valueOf(ModelVideoImportPipeline.JYycKj(floatValue / 0.5f) * 0.5f));
                return RHta768t.f6rOkeW;
            case 13:
                z55NQeg z55nqeg = (z55NQeg) this.AAWjF6fH;
                dLG4I dlg4i3 = (dLG4I) this.QVd7WzeM;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                if (z55nqeg != null) {
                    dlg4i3.invoke(new z55NQeg(z55nqeg.f6rOkeW, booleanValue));
                }
                return RHta768t.f6rOkeW;
            case 14:
                ((fz3a4) this.AAWjF6fH).whjgU((iUNvx) this.QVd7WzeM);
                return RHta768t.f6rOkeW;
            case 15:
                YrPbMf yrPbMf = (YrPbMf) this.AAWjF6fH;
                nyClwh3E nyclwh3e = (nyClwh3E) this.QVd7WzeM;
                dLG4I dlg4i4 = (dLG4I) obj;
                aLvxukb alvxukb = yrPbMf.ul9uLJUM;
                MediaCodec_ir6TacJiO ir6tacjio = yrPbMf.f6rOkeW;
                knpFlr2 knpflr2 = yrPbMf.UgSSdblux;
                alvxukb.getClass();
                lCFmWy0v lcfmwy0v = nyclwh3e.f6rOkeW;
                if (lcfmwy0v instanceof hDsTuFP) {
                    List list2 = ((hDsTuFP) lcfmwy0v).LyrUgTu;
                    ZSYDwg6 zSYDwg6 = nyclwh3e.whjgU;
                    int UI_i9 = nyclwh3e.ezDzCv6;
                    ArrayList arrayList3 = new ArrayList(list2.size());
                    int size2 = list2.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        Object obj6 = list2.get(i10);
                        if (EffectDef_kpF3wsvz.efpUr(((VbBTmg) obj6).whjgU, zSYDwg6) && UI_i9 == 0) {
                            arrayList3.add(obj6);
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        ArrayList arrayList4 = new ArrayList(list2.size());
                        int size3 = list2.size();
                        for (int i11 = 0; i11 < size3; i11++) {
                            Object obj7 = list2.get(i11);
                            ((VbBTmg) obj7).getClass();
                            if (UI_i9 == 0) {
                                arrayList4.add(obj7);
                            }
                        }
                        if (!arrayList4.isEmpty()) {
                            list2 = arrayList4;
                        }
                        int compareTo = zSYDwg6.compareTo(ZSYDwg6.AAWjF6fH);
                        int i12 = zSYDwg6.ADIKda;
                        if (compareTo < 0) {
                            int size4 = list2.size();
                            int i13 = 0;
                            ZSYDwg6 zSYDwg62 = null;
                            ZSYDwg6 zSYDwg63 = null;
                            while (true) {
                                if (i13 < size4) {
                                    ZSYDwg6 zSYDwg64 = ((VbBTmg) list2.get(i13)).whjgU;
                                    int i14 = zSYDwg64.ADIKda;
                                    if (EffectDef_kpF3wsvz.rDKpR1(i14, i12) < 0) {
                                        if (zSYDwg62 == null || EffectDef_kpF3wsvz.rDKpR1(i14, zSYDwg62.ADIKda) > 0) {
                                            zSYDwg62 = zSYDwg64;
                                        }
                                    } else if (EffectDef_kpF3wsvz.rDKpR1(i14, i12) <= 0) {
                                        zSYDwg62 = zSYDwg64;
                                        zSYDwg63 = zSYDwg62;
                                    } else if (zSYDwg63 == null || EffectDef_kpF3wsvz.rDKpR1(i14, zSYDwg63.ADIKda) < 0) {
                                        zSYDwg63 = zSYDwg64;
                                    }
                                    i13++;
                                }
                            }
                            if (zSYDwg62 == null) {
                                zSYDwg62 = zSYDwg63;
                            }
                            arrayList3 = new ArrayList(list2.size());
                            int size5 = list2.size();
                            for (int i15 = 0; i15 < size5; i15++) {
                                Object obj8 = list2.get(i15);
                                if (EffectDef_kpF3wsvz.efpUr(((VbBTmg) obj8).whjgU, zSYDwg62)) {
                                    arrayList3.add(obj8);
                                }
                            }
                        } else {
                            ZSYDwg6 zSYDwg65 = ZSYDwg6.QVd7WzeM;
                            if (zSYDwg6.compareTo(zSYDwg65) > 0) {
                                int size6 = list2.size();
                                int i16 = 0;
                                ZSYDwg6 zSYDwg66 = null;
                                ZSYDwg6 zSYDwg67 = null;
                                while (true) {
                                    if (i16 < size6) {
                                        ZSYDwg6 zSYDwg68 = ((VbBTmg) list2.get(i16)).whjgU;
                                        int i17 = zSYDwg68.ADIKda;
                                        if (EffectDef_kpF3wsvz.rDKpR1(i17, i12) < 0) {
                                            if (zSYDwg66 == null || EffectDef_kpF3wsvz.rDKpR1(i17, zSYDwg66.ADIKda) > 0) {
                                                zSYDwg66 = zSYDwg68;
                                            }
                                        } else if (EffectDef_kpF3wsvz.rDKpR1(i17, i12) <= 0) {
                                            zSYDwg66 = zSYDwg68;
                                            zSYDwg67 = zSYDwg66;
                                        } else if (zSYDwg67 == null || EffectDef_kpF3wsvz.rDKpR1(i17, zSYDwg67.ADIKda) < 0) {
                                            zSYDwg67 = zSYDwg68;
                                        }
                                        i16++;
                                    }
                                }
                                if (zSYDwg67 != null) {
                                    zSYDwg66 = zSYDwg67;
                                }
                                arrayList3 = new ArrayList(list2.size());
                                int size7 = list2.size();
                                for (int i18 = 0; i18 < size7; i18++) {
                                    Object obj9 = list2.get(i18);
                                    if (EffectDef_kpF3wsvz.efpUr(((VbBTmg) obj9).whjgU, zSYDwg66)) {
                                        arrayList3.add(obj9);
                                    }
                                }
                            } else {
                                int size8 = list2.size();
                                int i19 = 0;
                                ZSYDwg6 zSYDwg69 = null;
                                ZSYDwg6 zSYDwg610 = null;
                                while (true) {
                                    if (i19 < size8) {
                                        ZSYDwg6 zSYDwg611 = ((VbBTmg) list2.get(i19)).whjgU;
                                        if (EffectDef_kpF3wsvz.rDKpR1(zSYDwg611.ADIKda, zSYDwg65.ADIKda) <= 0) {
                                            int i20 = zSYDwg611.ADIKda;
                                            if (EffectDef_kpF3wsvz.rDKpR1(i20, i12) < 0) {
                                                if (zSYDwg69 == null || EffectDef_kpF3wsvz.rDKpR1(i20, zSYDwg69.ADIKda) > 0) {
                                                    zSYDwg69 = zSYDwg611;
                                                }
                                            } else if (EffectDef_kpF3wsvz.rDKpR1(i20, i12) <= 0) {
                                                zSYDwg69 = zSYDwg611;
                                                zSYDwg610 = zSYDwg69;
                                            } else if (zSYDwg610 == null || EffectDef_kpF3wsvz.rDKpR1(i20, zSYDwg610.ADIKda) < 0) {
                                                zSYDwg610 = zSYDwg611;
                                            }
                                        }
                                        i19++;
                                    }
                                }
                                if (zSYDwg610 != null) {
                                    zSYDwg69 = zSYDwg610;
                                }
                                arrayList3 = new ArrayList(list2.size());
                                int size9 = list2.size();
                                for (int DataModel_i21 = 0; DataModel_i21 < size9; DataModel_i21++) {
                                    Object obj10 = list2.get(DataModel_i21);
                                    if (EffectDef_kpF3wsvz.efpUr(((VbBTmg) obj10).whjgU, zSYDwg69)) {
                                        arrayList3.add(obj10);
                                    }
                                }
                                if (arrayList3.isEmpty()) {
                                    ZSYDwg6 zSYDwg612 = ZSYDwg6.QVd7WzeM;
                                    int size10 = list2.size();
                                    ZSYDwg6 zSYDwg613 = null;
                                    ZSYDwg6 zSYDwg614 = null;
                                    int i22 = 0;
                                    while (true) {
                                        if (i22 < size10) {
                                            ZSYDwg6 zSYDwg615 = ((VbBTmg) list2.get(i22)).whjgU;
                                            if (zSYDwg612 == null || EffectDef_kpF3wsvz.rDKpR1(zSYDwg615.ADIKda, zSYDwg612.ADIKda) >= 0) {
                                                int i23 = zSYDwg615.ADIKda;
                                                if (EffectDef_kpF3wsvz.rDKpR1(i23, i12) < 0) {
                                                    if (zSYDwg613 == null || EffectDef_kpF3wsvz.rDKpR1(i23, zSYDwg613.ADIKda) > 0) {
                                                        zSYDwg613 = zSYDwg615;
                                                    }
                                                } else if (EffectDef_kpF3wsvz.rDKpR1(i23, i12) <= 0) {
                                                    zSYDwg613 = zSYDwg615;
                                                    zSYDwg614 = zSYDwg613;
                                                } else if (zSYDwg614 == null || EffectDef_kpF3wsvz.rDKpR1(i23, zSYDwg614.ADIKda) < 0) {
                                                    zSYDwg614 = zSYDwg615;
                                                }
                                            }
                                            i22++;
                                        }
                                    }
                                    if (zSYDwg614 != null) {
                                        zSYDwg613 = zSYDwg614;
                                    }
                                    arrayList3 = new ArrayList(list2.size());
                                    int size11 = list2.size();
                                    for (int i24 = 0; i24 < size11; i24++) {
                                        Object obj11 = list2.get(i24);
                                        if (EffectDef_kpF3wsvz.efpUr(((VbBTmg) obj11).whjgU, zSYDwg613)) {
                                            arrayList3.add(obj11);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    UI_un0 un0Var = alvxukb.f6rOkeW;
                    if (arrayList3.size() > 0) {
                        VbBTmg vbBTmg = (VbBTmg) arrayList3.get(0);
                        vbBTmg.getClass();
                        synchronized (((Graphics_eUIIUBuip) un0Var.ETXmI)) {
                            try {
                                ir6tacjio.getClass();
                                xzZvXN xzzvxn = new xzZvXN(vbBTmg);
                                bvENWX bvenwx = (bvENWX) ((aTQs3) un0Var.AAWjF6fH).f6rOkeW(xzzvxn);
                                if (bvenwx == null) {
                                    bvenwx = (bvENWX) ((J0ipPBO) un0Var.QVd7WzeM).HFMOOd6dn(xzzvxn);
                                }
                                if (bvenwx != null) {
                                    obj2 = bvenwx.f6rOkeW;
                                } else {
                                    try {
                                    } catch (Exception unused) {
                                        invoke = knpflr2.invoke(nyclwh3e);
                                    }
                                    if (vbBTmg instanceof VbBTmg) {
                                        Context context2 = ir6tacjio.ADIKda;
                                        VbBTmg vbBTmg2 = vbBTmg instanceof VbBTmg ? vbBTmg : null;
                                        if (vbBTmg2 != null) {
                                            if (!vbBTmg2.ezDzCv6 && vbBTmg2.ul9uLJUM == null) {
                                                vbBTmg2.ul9uLJUM = vbBTmg2.f6rOkeW(context2);
                                            }
                                            vbBTmg2.ezDzCv6 = true;
                                            invoke = vbBTmg2.ul9uLJUM;
                                            un0Var.getClass();
                                            ir6tacjio.getClass();
                                            xzZvXN xzzvxn2 = new xzZvXN(vbBTmg);
                                            synchronized (((Graphics_eUIIUBuip) un0Var.ETXmI)) {
                                                try {
                                                    if (invoke == null) {
                                                        ((J0ipPBO) un0Var.QVd7WzeM).yzolvGg(xzzvxn2, new bvENWX(null));
                                                    } else {
                                                        ((aTQs3) un0Var.AAWjF6fH).whjgU(xzzvxn2, new bvENWX(invoke));
                                                    }
                                                } catch (Throwable th) {
                                                    throw th;
                                                }
                                            }
                                            obj2 = invoke;
                                        }
                                    }
                                    invoke = null;
                                    un0Var.getClass();
                                    ir6tacjio.getClass();
                                    xzZvXN xzzvxn22 = new xzZvXN(vbBTmg);
                                    synchronized (((Graphics_eUIIUBuip) un0Var.ETXmI)) {
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        if (obj2 == null) {
                            obj2 = knpflr2.invoke(nyclwh3e);
                        }
                        yluyeVar = new DataModel_yluye(null, EffectDef_vg0.OR3ZV9Ue(nyclwh3e.ul9uLJUM, obj2, vbBTmg, nyclwh3e.whjgU, nyclwh3e.ezDzCv6));
                    } else {
                        yluyeVar = new DataModel_yluye(null, knpflr2.invoke(nyclwh3e));
                    }
                    List list3 = (List) yluyeVar.ADIKda;
                    Object obj12 = yluyeVar.AAWjF6fH;
                    if (list3 == null) {
                        mKDpR = new dJL20v(obj12, true);
                    } else {
                        JGojcDECM jGojcDECM = new JGojcDECM(list3, obj12, nyclwh3e, alvxukb.f6rOkeW, dlg4i4, ir6tacjio);
                        EffectDef_kpF3wsvz.udFZ2CUi(alvxukb.whjgU, null, Pi26iq7t.ETXmI, new WorkMgr_EZX81a(jGojcDECM, (Skjdi) null, 5), 1);
                        mKDpR = new MKDpR(jGojcDECM);
                    }
                } else {
                    mKDpR = null;
                }
                if (mKDpR != null) {
                    return mKDpR;
                }
                TLzcRwqY tLzcRwqY = (TLzcRwqY) yrPbMf.l844Z.AAWjF6fH;
                lCFmWy0v lcfmwy0v2 = nyclwh3e.f6rOkeW;
                int i25 = nyclwh3e.ezDzCv6;
                ZSYDwg6 zSYDwg616 = nyclwh3e.whjgU;
                if (lcfmwy0v2 == null || (lcfmwy0v2 instanceof SkAPXC0R)) {
                    UgSSdblux = tLzcRwqY.UgSSdblux(zSYDwg616, i25);
                } else {
                    if (!(lcfmwy0v2 instanceof r5AKkNX)) {
                        djl20v = null;
                        if (djl20v == null) {
                            return djl20v;
                        }
                        Analytics_xd5R7wH.UgSSdblux("Could not load font");
                        return null;
                    }
                    UgSSdblux = tLzcRwqY.wZgCypW((r5AKkNX) lcfmwy0v2, zSYDwg616, i25);
                }
                djl20v = new dJL20v(UgSSdblux, true);
                if (djl20v == null) {
                }
                break;
            case 16:
                o9GOu o9gou = (o9GOu) this.AAWjF6fH;
                return Graphics_yhKfRoIU.RB9Whqf(o9gou.f6rOkeW, ((Long) obj).longValue(), ((GLRender_aj514aF) this.QVd7WzeM).ul9uLJUM, o9gou.whjgU, o9gou.K9OlLG);
            case 17:
                Handler handler = (Handler) this.AAWjF6fH;
                List list4 = (List) this.QVd7WzeM;
                List list5 = (List) obj;
                list5.getClass();
                handler.post(new Graphics_gSRIzyH7(list4, i2, list5));
                return RHta768t.f6rOkeW;
            case 18:
                Context context3 = (Context) this.AAWjF6fH;
                GxOwWoJU gxOwWoJU = (GxOwWoJU) this.QVd7WzeM;
                ((HSWWpyqj) obj).getClass();
                XeCXH5 xeCXH5 = new XeCXH5(i4, gxOwWoJU);
                context3.registerComponentCallbacks(xeCXH5);
                return new UI_fnUWUq(context3, i, xeCXH5);
            case 19:
                V7NJtcpjE v7NJtcpjE = (V7NJtcpjE) this.AAWjF6fH;
                Context context4 = (Context) this.QVd7WzeM;
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                v7NJtcpjE.UgSSdblux(booleanValue2);
                context4.getClass();
                EffectDef_merbN6e.udFZ2CUi(context4, "keyflow_settings").wZgCypW("canvas_pinch_zoom", booleanValue2 ? "1" : "0");
                return RHta768t.f6rOkeW;
            case 20:
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) this.AAWjF6fH;
                DataModel_rDGEZzxE rdgezzxe2 = (DataModel_rDGEZzxE) this.QVd7WzeM;
                ((VDwZR3) obj).getClass();
                rdgezzxe.ADIKda(0);
                rdgezzxe2.ADIKda(0);
                return RHta768t.f6rOkeW;
            case 21:
                dLG4I dlg4i5 = (dLG4I) this.AAWjF6fH;
                PZx69Wt pZx69Wt = (PZx69Wt) this.QVd7WzeM;
                dlg4i5.invoke(Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(ModelVideoImportPipeline.JYycKj(((Float) obj).floatValue() * 10.0f) / 10.0f, Float.valueOf(pZx69Wt.ADIKda).floatValue(), Float.valueOf(pZx69Wt.AAWjF6fH).floatValue())));
                return RHta768t.f6rOkeW;
            case 22:
                ((qjhlQy0) this.AAWjF6fH).QVd7WzeM.removeCallbacks((Ads_z71) this.QVd7WzeM);
                return RHta768t.f6rOkeW;
            case 23:
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) this.AAWjF6fH;
                DataModel_xFIPftT xfipftt2 = (DataModel_xFIPftT) this.QVd7WzeM;
                R9L5E r9l5e = (R9L5E) obj;
                if (xfipftt.ADIKda == -1) {
                    xfipftt.ADIKda = r9l5e.whjgU().ADIKda;
                }
                xfipftt2.ADIKda = r9l5e.whjgU().AAWjF6fH + 1;
                return "";
            case 24:
                d7igh d7ighVar = (d7igh) this.AAWjF6fH;
                String str7 = (String) this.QVd7WzeM;
                String str8 = (String) obj;
                str8.getClass();
                return Integer.valueOf(d7ighVar.ADIKda(str7, str8) ? 1 : 0);
            case 25:
                m8KOINc m8koinc = (m8KOINc) this.AAWjF6fH;
                pgHyA2 pghya2 = (pgHyA2) this.QVd7WzeM;
                m8koinc.f6rOkeW.ezDzCv6(pghya2);
                m8koinc.whjgU.setValue(Boolean.TRUE);
                return new UI_fnUWUq(m8koinc, 6, pghya2);
            case 26:
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.AAWjF6fH;
                Context context5 = (Context) this.QVd7WzeM;
                x1tKun x1tkun = (x1tKun) obj;
                x1tkun.getClass();
                kD6XDyk.M2b6zB(ku1ncc8j, new UjCghfYW(x1tkun, i3));
                String str9 = x1tkun.l844Z;
                context5.getClass();
                str9.getClass();
                List Nz1TwXGk = EffectDef_VVuLd.Nz1TwXGk(context5);
                Iterator it = Nz1TwXGk.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((x1tKun) next).l844Z, str9)) {
                            obj3 = next;
                        }
                    } else {
                        obj3 = null;
                    }
                }
                x1tKun x1tkun2 = (x1tKun) obj3;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj13 : Nz1TwXGk) {
                    if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) obj13).l844Z, str9)) {
                        arrayList5.add(obj13);
                    }
                }
                EffectDef_VVuLd.NypfFTf(context5, arrayList5);
                File filesDir = context5.getFilesDir();
                filesDir.getClass();
                DataModel_eQlr9C eqlr9c = Timeline_NnFHqt.f6rOkeW;
                EffectDef_AzTh91e.qLct9R1Ik(new File(filesDir, H6OWkXZ5h.VqSO4Lt("proj_", str9, "_state.json")));
                try {
                    mPlfdLu.f6rOkeW(context5, str9).delete();
                } catch (Throwable unused2) {
                }
                if (x1tkun2 != null) {
                    File filesDir2 = context5.getFilesDir();
                    filesDir2.getClass();
                    String str10 = x1tkun2.f6rOkeW;
                    str10.getClass();
                    DataModel_eQlr9C eqlr9c2 = Timeline_NnFHqt.f6rOkeW;
                    Pattern compile = Pattern.compile("[^a-zA-Z0-9_\\- ]");
                    compile.getClass();
                    String replaceAll = compile.matcher(str10).replaceAll("_");
                    replaceAll.getClass();
                    EffectDef_AzTh91e.qLct9R1Ik(new File(filesDir2, replaceAll.concat("_state.json")));
                }
                return RHta768t.f6rOkeW;
            case 27:
                gmZTl04 gmztl04 = (gmZTl04) this.AAWjF6fH;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) this.QVd7WzeM;
                BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) obj;
                gmztl04.ezDzCv6.setValue(bHyKwVlF6);
                gmztl04.whjgU.invoke(bHyKwVlF6);
                oeH2scV0n2.f6rOkeW();
                return RHta768t.f6rOkeW;
            case 28:
                Analytics_xm xmVar = (Analytics_xm) this.AAWjF6fH;
                Map map = (Map) this.QVd7WzeM;
                wrznDVW wrzndvw2 = (wrznDVW) obj;
                wrzndvw2.getClass();
                Map map2 = (Map) xmVar.QVd7WzeM;
                String str11 = wrzndvw2.f6rOkeW;
                m9fuUr m9fuur = (m9fuUr) map2.get(str11);
                if (m9fuur == null) {
                    m9fuur = wrzndvw2.l844Z;
                }
                float UI_f7 = m9fuur.UgSSdblux;
                DSuqhX dSuqhX = (DSuqhX) map.get(str11);
                return Float.valueOf(UI_f7 * (dSuqhX != null ? dSuqhX.whjgU : 1.0f));
            default:
                HashMap hashMap = (HashMap) this.AAWjF6fH;
                GLRender_wD1oe4 wd1oe4 = (GLRender_wD1oe4) this.QVd7WzeM;
                wrznDVW wrzndvw3 = (wrznDVW) obj;
                wrzndvw3.getClass();
                String str12 = wrzndvw3.f6rOkeW;
                Object obj14 = hashMap.get(str12);
                Object obj15 = obj14;
                if (obj14 == null) {
                    DataModel_yluye yluyeVar2 = (DataModel_yluye) wd1oe4.invoke(wrzndvw3);
                    hashMap.put(str12, yluyeVar2);
                    obj15 = yluyeVar2;
                }
                return (DataModel_yluye) obj15;
        }
    }
}
