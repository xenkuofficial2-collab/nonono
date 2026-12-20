package defpackage;

import android.graphics.Color;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

/* loaded from: classes.dex */
public final /* synthetic */ class QdmiphM implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ QdmiphM(kbytK kbytk, fcjID4v fcjid4v, TYxuuP tYxuuP, JA4Hu jA4Hu, T6lqm57d t6lqm57d) {
        this.ADIKda = 19;
        this.QVd7WzeM = kbytk;
        this.ETXmI = fcjid4v;
        this.AAWjF6fH = tYxuuP;
        this.yzolvGg = jA4Hu;
        this.LyrUgTu = t6lqm57d;
    }

    private final Object ETXmI(Object obj) {
        float f;
        double d;
        List<uPO8W> list = (List) this.AAWjF6fH;
        List list2 = (List) this.QVd7WzeM;
        AssetMgmt_rZXh6A5 rzxh6a5 = (AssetMgmt_rZXh6A5) this.ETXmI;
        o9bWH9am o9bwh9am = (o9bWH9am) this.yzolvGg;
        HyAptSK hyAptSK = (HyAptSK) this.LyrUgTu;
        long longValue = ((Long) obj).longValue();
        ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
        for (uPO8W upo8w : list) {
            if (rzxh6a5 != null) {
                String str = o9bwh9am.f6rOkeW;
                String str2 = hyAptSK.f6rOkeW;
                str.getClass();
                str2.getClass();
                upo8w.getClass();
                f = Timeline_t78RT.rGxYDgGQl((hykPaUvU) rzxh6a5.ADIKda, str, str2, upo8w, longValue, (Timeline_DK9QFO) rzxh6a5.AAWjF6fH);
                if (upo8w.HFMOOd6dn == wecL2D87.BOOL) {
                    d = f >= 0.5f ? 1.0d : 0.0d;
                    arrayList.add(Double.valueOf(d));
                }
            } else {
                f = upo8w.ezDzCv6;
            }
            d = f;
            arrayList.add(Double.valueOf(d));
        }
        return BVWVeKmIb.UwABhz(list2, arrayList);
    }

    private final Object QVd7WzeM(Object obj) {
        o9bWH9am o9bwh9am;
        S0HUl s0HUl = (S0HUl) this.AAWjF6fH;
        nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) this.QVd7WzeM;
        Context context = (Context) this.ETXmI;
        Scriptable scriptable = (Scriptable) this.yzolvGg;
        mahuQU2fQ mahuqu2fq = (mahuQU2fQ) this.LyrUgTu;
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        Object K54fJgGL = vgE25n5N.K54fJgGL(0, objArr);
        if (K54fJgGL == null || (K54fJgGL instanceof Undefined)) {
            o9bwh9am = null;
        } else if (K54fJgGL instanceof CharSequence) {
            o9bwh9am = s0HUl.whjgU(K54fJgGL.toString());
        } else {
            if (Math.abs(Context.toNumber(K54fJgGL)) <= Double.MAX_VALUE) {
                o9bwh9am = (o9bWH9am) BVWVeKmIb.rhcemTaC(s0HUl.l844Z, ((int) r5) - 1);
            } else {
                String scriptRuntime = ScriptRuntime.toString(K54fJgGL);
                scriptRuntime.getClass();
                o9bwh9am = s0HUl.whjgU(scriptRuntime);
            }
        }
        if (o9bwh9am != null) {
            return nmrkhv7x2.pCMOplmOO(context, scriptable, mahuqu2fq, o9bwh9am);
        }
        return null;
    }

    private final Object pCMOplmOO(Object obj) {
        List list = (List) this.AAWjF6fH;
        mahuQU2fQ mahuqu2fq = (mahuQU2fQ) this.QVd7WzeM;
        Context context = (Context) this.ETXmI;
        Scriptable scriptable = (Scriptable) this.yzolvGg;
        dLG4I dlg4i = (dLG4I) this.LyrUgTu;
        Object[] objArr = (Object[]) obj;
        objArr.getClass();
        double d = mahuqu2fq.whjgU;
        int i = 0;
        double yzolvGg = nmrKhv7X2.yzolvGg(objArr, 0, d);
        double d2 = Double.MAX_VALUE;
        int i2 = 0;
        for (Object obj2 : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                oq9Xze3p.Je7HgT();
                throw null;
            }
            double abs = Math.abs((((Number) obj2).longValue() / 1000.0d) - yzolvGg);
            if (abs < d2) {
                i = i3;
                d2 = abs;
            }
            i2 = i3;
        }
        return nmrKhv7X2.wZgCypW(list, context, scriptable, dlg4i, i);
    }

    private final Object ul9uLJUM(Object obj) {
        mahuQU2fQ mahuqu2fq = (mahuQU2fQ) this.AAWjF6fH;
        DataModel_fWKegs fwkegs = (DataModel_fWKegs) this.QVd7WzeM;
        DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) this.ETXmI;
        DataModel_fWKegs fwkegs2 = (DataModel_fWKegs) this.yzolvGg;
        DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) this.LyrUgTu;
        ((Object[]) obj).getClass();
        double qLct9R1Ik = nmrKhv7X2.qLct9R1Ik(mahuqu2fq, fwkegs, tXEfk3, fwkegs2, eyVXRY);
        if (qLct9R1Ik < 1.0E-12d) {
            qLct9R1Ik = 1.0E-12d;
        }
        return Double.valueOf(((Math.cos(nmrKhv7X2.qLct9R1Ik(mahuqu2fq, fwkegs, tXEfk3, fwkegs2, eyVXRY) * 6.283185307179586d) * Math.sqrt(Math.log(qLct9R1Ik) * (-2.0d))) / 6.0d) + 0.5d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x03cc, code lost:
    
        if (r0.AAWjF6fH.get() == 0) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0396, code lost:
    
        if (r0.UgSSdblux != defpackage.qcxform.SHOW_EDGES) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x06c3, code lost:
    
        if ((r5 instanceof defpackage.FLGIkr) == false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x06e7, code lost:
    
        if (r5 == defpackage.rMiNPd.SHAPE) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x06f1, code lost:
    
        if (defpackage.EffectDef_kpF3wsvz.efpUr(r5.f6rOkeW, r1) == false) goto L266;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x09da  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x09dd  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x0c85  */
    @Override // defpackage.dLG4I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        bcOBOeMNL bcoboemnl;
        Long l;
        int i;
        PoseTrack_aFXv5A YjE2wtb2;
        Map map;
        int size;
        int i2;
        String str;
        Graphics_vIPEtc6 vipetc6;
        String str2;
        int i3;
        ArrayList arrayList;
        String ul9uLJUM;
        clnTCv2M clntcv2m;
        kGSD9xLP kgsd9xlp;
        Graphics_vIPEtc6 vipetc62;
        HyAptSK hyAptSK;
        String str3;
        boolean Ads_z;
        boolean z2;
        LinkedHashMap linkedHashMap;
        String str4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List list;
        char c;
        float f;
        int i4 = 10;
        switch (this.ADIKda) {
            case 0:
                TYxuuP tYxuuP = (TYxuuP) this.AAWjF6fH;
                UI_aDP1pn6EH adp1pn6eh = (UI_aDP1pn6EH) this.QVd7WzeM;
                VgWOo3NpF vgWOo3NpF = (VgWOo3NpF) this.ETXmI;
                XtY40Oh6S xtY40Oh6S = (XtY40Oh6S) this.yzolvGg;
                dLG4I dlg4i = (dLG4I) this.LyrUgTu;
                UI_oObl24 oobl24 = (UI_oObl24) obj;
                RNXFoiq01 rNXFoiq01 = adp1pn6eh.f6rOkeW;
                oobl24.pCMOplmOO = tYxuuP;
                oobl24.ADIKda = vgWOo3NpF;
                oobl24.ezDzCv6 = xtY40Oh6S;
                oobl24.ul9uLJUM = dlg4i;
                oobl24.l844Z = rNXFoiq01 != null ? rNXFoiq01.kYyJL6z : null;
                oobl24.UgSSdblux = rNXFoiq01 != null ? rNXFoiq01.u7AVZt5 : null;
                oobl24.HFMOOd6dn = rNXFoiq01 != null ? (KDFtU) GLRender_Nah0nt.u7AVZt5(rNXFoiq01, RyRPy.rj2oTU) : null;
                return RHta768t.f6rOkeW;
            case 1:
                int i5 = 1;
                bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) this.AAWjF6fH;
                DataModel_j7erPF j7erpf = (DataModel_j7erPF) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) this.ETXmI;
                bcOBOeMNL bcoboemnl4 = (bcOBOeMNL) this.yzolvGg;
                bcOBOeMNL bcoboemnl5 = (bcOBOeMNL) this.LyrUgTu;
                TYxuuP tYxuuP2 = (TYxuuP) obj;
                tYxuuP2.getClass();
                Zmx3Uz2p zmx3Uz2p = tYxuuP2.f6rOkeW;
                String str5 = zmx3Uz2p.AAWjF6fH;
                long j = tYxuuP2.whjgU;
                int i6 = daAp3zg.ezDzCv6;
                int i7 = (int) (j & 4294967295L);
                str5.getClass();
                StringBuilder sb = new StringBuilder("#");
                int length = str5.length();
                int Ads_i8 = 0;
                while (true) {
                    if (Ads_i8 < length) {
                        bcoboemnl = bcoboemnl5;
                        char upperCase = Character.toUpperCase(str5.charAt(Ads_i8));
                        if (('0' <= upperCase && upperCase < ':') || ('A' <= upperCase && upperCase < 'G')) {
                            if (sb.length() != 7) {
                                sb.append(upperCase);
                                if (Ads_i8 < i7) {
                                    i5 = sb.length();
                                }
                            }
                        }
                        Ads_i8++;
                        bcoboemnl5 = bcoboemnl;
                    } else {
                        bcoboemnl = bcoboemnl5;
                    }
                }
                String sb2 = sb.toString();
                boolean equals = sb2.equals(((TYxuuP) bcoboemnl2.getValue()).f6rOkeW.AAWjF6fH);
                if (!sb2.equals(zmx3Uz2p.AAWjF6fH)) {
                    tYxuuP2 = new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(i5, i5), sb2);
                }
                bcoboemnl2.setValue(tYxuuP2);
                if (!equals) {
                    String IlzY9q = FrFCZD.IlzY9q(sb2, "#");
                    if (IlzY9q.length() == 6) {
                        while (i < IlzY9q.length()) {
                            char charAt = IlzY9q.charAt(i);
                            if ('0' <= charAt) {
                                i = charAt < ':' ? i + 1 : 0;
                            }
                            if ('A' <= charAt) {
                                if (charAt < 'G') {
                                    continue;
                                }
                            }
                            if ('a' <= charAt && charAt < 'g') {
                            }
                        }
                        EffectDef_ahYTF0COw.u7AVZt5(16);
                        l = Long.valueOf(Long.parseLong(IlzY9q, 16));
                        if (l != null) {
                            long longValue = l.longValue();
                            long Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(ModelVideoImportPipeline.JYycKj(j7erpf.HFMOOd6dn() * 255.0f), 0, 255);
                            float[] fArr = new float[3];
                            k9aSAXlAz k9asaxlaz = UI_exqX7Ra.f6rOkeW;
                            Color.colorToHSV((int) (4278190080L | longValue), fArr);
                            bcoboemnl3.setValue(fArr);
                            bcoboemnl4.setValue(Boolean.TRUE);
                            ((dLG4I) bcoboemnl.getValue()).invoke(Long.valueOf(longValue | (Nz1TwXGk << 24)));
                        }
                    }
                    l = null;
                    if (l != null) {
                    }
                }
                return RHta768t.f6rOkeW;
            case 2:
                List list2 = (List) this.AAWjF6fH;
                String str6 = (String) this.QVd7WzeM;
                dLG4I dlg4i2 = (dLG4I) this.LyrUgTu;
                bcOBOeMNL bcoboemnl6 = (bcOBOeMNL) this.ETXmI;
                clnTCv2M clntcv2m2 = (clnTCv2M) this.yzolvGg;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                grf9ddm.rinpGNjq6(list2.size(), new XEMW9VXbz(new tSurZN(10), 4, list2), new FywltTJoz(list2, 1), new PoseTrack_I5TUgJER(new PoseTrack_nv9oV(list2, str6, dlg4i2, bcoboemnl6, clntcv2m2, 0), true, 802480018));
                return RHta768t.f6rOkeW;
            case 3:
                dLG4I dlg4i3 = (dLG4I) this.LyrUgTu;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.AAWjF6fH;
                String str7 = (String) this.QVd7WzeM;
                EaAef eaAef = (EaAef) this.ETXmI;
                DataModel_j7erPF j7erpf2 = (DataModel_j7erPF) this.yzolvGg;
                float floatValue = ((Float) obj).floatValue();
                j7erpf2.ADIKda(floatValue);
                dlg4i3.invoke(ecfmv.lfEweIeJ(str7, EffectDef_q6Jrxn.VqSO4Lt(floatValue, eaAef.whjgU)));
                return RHta768t.f6rOkeW;
            case 4:
                String str8 = (String) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl7 = (bcOBOeMNL) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl8 = (bcOBOeMNL) this.ETXmI;
                LeA3oG leA3oG = (LeA3oG) this.yzolvGg;
                de0C1i de0c1i = (de0C1i) this.LyrUgTu;
                eFZJSEJ efzjsej = (eFZJSEJ) obj;
                efzjsej.getClass();
                bcoboemnl7.setValue(Boolean.FALSE);
                bcoboemnl8.setValue(K0ByhRNIW.ADIKda);
                Set set = OxPs1.f6rOkeW;
                wrznDVW wrzndvw = (wrznDVW) ((Map) de0c1i.getValue()).get(str8);
                leA3oG.getClass();
                DataModel_yluye f6rOkeW = OxPs1.f6rOkeW(wrzndvw);
                float floatValue2 = ((Number) f6rOkeW.ADIKda).floatValue();
                float floatValue3 = ((Number) f6rOkeW.AAWjF6fH).floatValue();
                ArrayList arrayList4 = new ArrayList();
                pXEiAqk QVd7WzeM = PoseTrack_ZdhyOTyW9.QVd7WzeM();
                PoseTrack_aFXv5A afxv5a = QVd7WzeM instanceof PoseTrack_aFXv5A ? (PoseTrack_aFXv5A) QVd7WzeM : null;
                if (afxv5a == null || (YjE2wtb2 = afxv5a.YjE2wtb2(null, null)) == null) {
                    Analytics_xd5R7wH.UgSSdblux("Cannot create a mutable snapshot Ads_of an read-only snapshot");
                    return null;
                }
                try {
                    pXEiAqk AAWjF6fH = YjE2wtb2.AAWjF6fH();
                    try {
                        for (jB7M7RyK jb7m7ryk : efzjsej.ezDzCv6) {
                            List list3 = EffectDef_X5eGk7w.f6rOkeW;
                            String str9 = jb7m7ryk.f6rOkeW;
                            Map map2 = jb7m7ryk.whjgU;
                            ObpsH whjgU = EffectDef_X5eGk7w.whjgU(str9);
                            if (whjgU != null) {
                                List ul9uLJUM2 = leA3oG.ul9uLJUM(str8);
                                HyAptSK ezDzCv6 = leA3oG.ezDzCv6(str8, whjgU, ul9uLJUM2.size(), P70L5.QsFrG(Graphics_k91.wG8XtF(jb7m7ryk.f6rOkeW, floatValue2, floatValue3, ul9uLJUM2, map2.keySet()), map2));
                                if (ezDzCv6 != null) {
                                    arrayList4.add(ezDzCv6);
                                }
                            }
                        }
                        YjE2wtb2.LjzdkTaiR().wZgCypW();
                        YjE2wtb2.ezDzCv6();
                        int size2 = arrayList4.size();
                        int UI_i9 = 0;
                        while (UI_i9 < size2) {
                            Object obj2 = arrayList4.get(UI_i9);
                            UI_i9++;
                            bW8tfPp bw8tfpp = eg98Qv.f6rOkeW;
                            eg98Qv.f6rOkeW(((HyAptSK) obj2).whjgU);
                        }
                        return RHta768t.f6rOkeW;
                    } finally {
                        pXEiAqk.VqSO4Lt(AAWjF6fH);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        YjE2wtb2.ezDzCv6();
                        throw th2;
                    }
                }
            case 5:
                return EffectDef_r20.ABtCvv((r6tv99dhV) this.AAWjF6fH, (Map) ((de0C1i) this.yzolvGg).getValue(), ((Long) obj).longValue(), (Timeline_DK9QFO) this.QVd7WzeM, ((kAN64NTt) this.ETXmI).ezDzCv6, ((psoBTDn) ((de0C1i) this.LyrUgTu).getValue()).ul9uLJUM());
            case 6:
                String str10 = (String) this.AAWjF6fH;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) this.QVd7WzeM;
                LeA3oG leA3oG2 = (LeA3oG) this.ETXmI;
                kAN64NTt kan64ntt = (kAN64NTt) this.yzolvGg;
                clnTCv2M clntcv2m3 = (clnTCv2M) this.LyrUgTu;
                HyAptSK hyAptSK2 = (HyAptSK) obj;
                hyAptSK2.getClass();
                Graphics_vIPEtc6 vipetc63 = kan64ntt.ezDzCv6;
                String knc4Xfd = clntcv2m3.knc4Xfd();
                Map map3 = LQieKsISC.ADIKda;
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                ku1ncc8j.getClass();
                leA3oG2.getClass();
                knc4Xfd.getClass();
                List list4 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU2 = EffectDef_X5eGk7w.whjgU(hyAptSK2.whjgU);
                if (whjgU2 != null) {
                    List list5 = whjgU2.K9OlLG;
                    if (!list5.isEmpty()) {
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj3 : list5) {
                            kGSD9xLP kgsd9xlp2 = (kGSD9xLP) obj3;
                            kgsd9xlp2.getClass();
                            if (EffectDef_dw.wG8XtF(whjgU2, hyAptSK2, kgsd9xlp2.l844Z, kgsd9xlp2.UgSSdblux, 0)) {
                                arrayList5.add(obj3);
                            }
                        }
                        if (!arrayList5.isEmpty()) {
                            if (!arrayList5.isEmpty()) {
                                int size3 = arrayList5.size();
                                int i10 = 0;
                                while (i10 < size3) {
                                    Object obj4 = arrayList5.get(i10);
                                    i10++;
                                    if (((kGSD9xLP) obj4).ul9uLJUM == k2pIL3F2.VISUAL) {
                                        LinkedHashMap AAWjF6fH2 = leA3oG2.AAWjF6fH();
                                        map = new LinkedHashMap(P70L5.ABtCvv(AAWjF6fH2.size()));
                                        Iterator it = AAWjF6fH2.entrySet().iterator();
                                        while (it.hasNext()) {
                                            Map.Entry entry = (Map.Entry) it.next();
                                            Object key = entry.getKey();
                                            List list6 = (List) entry.getValue();
                                            ArrayList arrayList6 = new ArrayList();
                                            for (Object obj5 : list6) {
                                                if (((HyAptSK) obj5).ezDzCv6) {
                                                    arrayList6.add(obj5);
                                                }
                                            }
                                            ArrayList arrayList7 = new ArrayList(vughN.nRQYckxJL(arrayList6, i4));
                                            int size4 = arrayList6.size();
                                            int i11 = 0;
                                            while (i11 < size4) {
                                                HyAptSK hyAptSK3 = (HyAptSK) arrayList6.get(i11);
                                                arrayList7.add(new Xke4AdRM(hyAptSK3.whjgU, null, hyAptSK3.ul9uLJUM, hyAptSK3.l844Z));
                                                it = it;
                                                size4 = size4;
                                                i11++;
                                                arrayList6 = arrayList6;
                                            }
                                            map.put(key, arrayList7);
                                            i4 = 10;
                                        }
                                        ArrayList arrayList8 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
                                        size = arrayList5.size();
                                        i2 = 0;
                                        while (i2 < size) {
                                            Object obj6 = arrayList5.get(i2);
                                            int i12 = i2 + 1;
                                            kGSD9xLP kgsd9xlp3 = (kGSD9xLP) obj6;
                                            k2pIL3F2 k2pil3f2 = kgsd9xlp3.ul9uLJUM;
                                            boolean z3 = k2pil3f2 == k2pIL3F2.VISUAL;
                                            boolean Ads_z4 = k2pil3f2 == k2pIL3F2.AUDIO;
                                            ArrayList arrayList9 = new ArrayList();
                                            ListIterator listIterator = ku1ncc8j.listIterator();
                                            while (true) {
                                                l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                                                if (l3yuamda6.hasNext()) {
                                                    int i13 = size;
                                                    Object next = l3yuamda6.next();
                                                    int i14 = i12;
                                                    wrznDVW wrzndvw2 = (wrznDVW) next;
                                                    boolean z5 = Ads_z4;
                                                    int i15 = QttLzdF.f6rOkeW[kgsd9xlp3.ul9uLJUM.ordinal()];
                                                    boolean z6 = z3;
                                                    if (i15 != 1) {
                                                        if (i15 != 2) {
                                                            if (i15 != 3) {
                                                                if (i15 != 4) {
                                                                    if (i15 != 5) {
                                                                        Analytics_hLre3N.ADIKda();
                                                                        return null;
                                                                    }
                                                                    wrzndvw2.getClass();
                                                                    BR5hKZl9 bR5hKZl9 = wrzndvw2.ul9uLJUM;
                                                                    if (!(bR5hKZl9 instanceof hXQHzPE1)) {
                                                                        break;
                                                                    }
                                                                } else if (!EffectDef_kpF3wsvz.efpUr(wrzndvw2.f6rOkeW, str10)) {
                                                                    rMiNPd rminpd = wrzndvw2.ezDzCv6;
                                                                    if (rminpd != rMiNPd.VECTOR) {
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                            size = i13;
                                                            i12 = i14;
                                                            Ads_z4 = z5;
                                                            z3 = z6;
                                                            arrayList5 = arrayList3;
                                                            arrayList8 = arrayList2;
                                                        } else {
                                                            String str11 = wrzndvw2.f6rOkeW;
                                                            rMiNPd rminpd2 = wrzndvw2.ezDzCv6;
                                                            if (!EffectDef_kpF3wsvz.efpUr(str11, str10) || rminpd2 == rMiNPd.ADJUSTMENT) {
                                                                arrayList3 = arrayList5;
                                                                arrayList2 = arrayList8;
                                                                if (MediaCodec_L8WylxF6.v1apS(rMiNPd.AUDIO, rMiNPd.NULL, rMiNPd.CAMERA, rMiNPd.LIGHT).contains(rminpd2)) {
                                                                    size = i13;
                                                                    i12 = i14;
                                                                    Ads_z4 = z5;
                                                                    z3 = z6;
                                                                    arrayList5 = arrayList3;
                                                                    arrayList8 = arrayList2;
                                                                }
                                                                arrayList9.add(next);
                                                                size = i13;
                                                                i12 = i14;
                                                                Ads_z4 = z5;
                                                                z3 = z6;
                                                                arrayList5 = arrayList3;
                                                                arrayList8 = arrayList2;
                                                            }
                                                        }
                                                        arrayList2 = arrayList8;
                                                        arrayList3 = arrayList5;
                                                        size = i13;
                                                        i12 = i14;
                                                        Ads_z4 = z5;
                                                        z3 = z6;
                                                        arrayList5 = arrayList3;
                                                        arrayList8 = arrayList2;
                                                    }
                                                    arrayList2 = arrayList8;
                                                    arrayList3 = arrayList5;
                                                    arrayList9.add(next);
                                                    size = i13;
                                                    i12 = i14;
                                                    Ads_z4 = z5;
                                                    z3 = z6;
                                                    arrayList5 = arrayList3;
                                                    arrayList8 = arrayList2;
                                                } else {
                                                    ArrayList arrayList10 = arrayList8;
                                                    int i16 = size;
                                                    int i17 = i12;
                                                    boolean z7 = Ads_z4;
                                                    boolean z8 = z3;
                                                    ArrayList arrayList11 = arrayList5;
                                                    ArrayList arrayList12 = new ArrayList(vughN.nRQYckxJL(arrayList9, 10));
                                                    int size5 = arrayList9.size();
                                                    int i18 = 0;
                                                    while (i18 < size5) {
                                                        Object obj7 = arrayList9.get(i18);
                                                        int i19 = i18 + 1;
                                                        wrznDVW wrzndvw3 = (wrznDVW) obj7;
                                                        String str12 = wrzndvw3.f6rOkeW;
                                                        int i20 = size5;
                                                        rMiNPd rminpd3 = wrzndvw3.ezDzCv6;
                                                        if (!z8 || knc4Xfd.length() <= 0) {
                                                            i3 = i19;
                                                        } else {
                                                            i3 = i19;
                                                            if (rminpd3 == rMiNPd.ADJUSTMENT) {
                                                                arrayList = arrayList9;
                                                                ul9uLJUM = v9PYFr2V.ETXmI(pE6DD.ul9uLJUM(wrzndvw3), " · ", knc4Xfd);
                                                                if (z8) {
                                                                    clntcv2m = clntcv2m3;
                                                                    kgsd9xlp = kgsd9xlp3;
                                                                    vipetc62 = vipetc63;
                                                                    hyAptSK = hyAptSK2;
                                                                    str3 = knc4Xfd;
                                                                } else {
                                                                    String str13 = wrzndvw3.f6rOkeW;
                                                                    str13.getClass();
                                                                    int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(ku1ncc8j, 10));
                                                                    str3 = knc4Xfd;
                                                                    if (ABtCvv < 16) {
                                                                        ABtCvv = 16;
                                                                    }
                                                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(ABtCvv);
                                                                    ListIterator listIterator2 = ku1ncc8j.listIterator();
                                                                    while (true) {
                                                                        l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                                                                        if (l3yuamda62.hasNext()) {
                                                                            ListIterator listIterator3 = listIterator2;
                                                                            Object next2 = l3yuamda62.next();
                                                                            linkedHashMap2.put(((wrznDVW) next2).f6rOkeW, next2);
                                                                            listIterator2 = listIterator3;
                                                                            vipetc63 = vipetc63;
                                                                        } else {
                                                                            vipetc62 = vipetc63;
                                                                            ArrayList arrayList13 = new ArrayList();
                                                                            ListIterator listIterator4 = ku1ncc8j.listIterator();
                                                                            while (true) {
                                                                                l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator4;
                                                                                if (l3yuamda63.hasNext()) {
                                                                                    ListIterator listIterator5 = listIterator4;
                                                                                    Object next3 = l3yuamda63.next();
                                                                                    clnTCv2M clntcv2m4 = clntcv2m3;
                                                                                    if (((wrznDVW) next3).AAWjF6fH != null) {
                                                                                        arrayList13.add(next3);
                                                                                    }
                                                                                    listIterator4 = listIterator5;
                                                                                    clntcv2m3 = clntcv2m4;
                                                                                } else {
                                                                                    clntcv2m = clntcv2m3;
                                                                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                                                                    int size6 = arrayList13.size();
                                                                                    kgsd9xlp = kgsd9xlp3;
                                                                                    int DataModel_i21 = 0;
                                                                                    while (DataModel_i21 < size6) {
                                                                                        int i22 = size6;
                                                                                        Object obj8 = arrayList13.get(DataModel_i21);
                                                                                        int i23 = DataModel_i21 + 1;
                                                                                        String str14 = ((wrznDVW) obj8).AAWjF6fH;
                                                                                        Object obj9 = linkedHashMap3.get(str14);
                                                                                        if (obj9 == null) {
                                                                                            obj9 = lwH0w.rj2oTU(str14, linkedHashMap3);
                                                                                        }
                                                                                        ((List) obj9).add(obj8);
                                                                                        size6 = i22;
                                                                                        DataModel_i21 = i23;
                                                                                    }
                                                                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                                    ArrayList EdgpIq = oq9Xze3p.EdgpIq(new DataModel_yluye(str13, Boolean.TRUE));
                                                                                    while (true) {
                                                                                        if (EdgpIq.isEmpty()) {
                                                                                            hyAptSK = hyAptSK2;
                                                                                            Map singletonMap = Collections.singletonMap("mapLayer", str13);
                                                                                            singletonMap.getClass();
                                                                                            Xke4AdRM xke4AdRM = new Xke4AdRM("displacement_map", null, map3, singletonMap);
                                                                                            List list7 = (List) map.get(str10);
                                                                                            if (list7 == null) {
                                                                                                list7 = isrlw8zyg;
                                                                                            }
                                                                                            z2 = !EffectDef_sZJ9jWcP.pCMOplmOO(ku1ncc8j, P70L5.rinpGNjq6(map, new DataModel_yluye(str10, BVWVeKmIb.Iae6nVod2(list7, xke4AdRM)))).f6rOkeW.contains(str13);
                                                                                        } else {
                                                                                            DataModel_yluye yluyeVar = (DataModel_yluye) EdgpIq.remove(EdgpIq.size() - 1);
                                                                                            hyAptSK = hyAptSK2;
                                                                                            String str15 = (String) yluyeVar.ADIKda;
                                                                                            boolean z9 = ((Boolean) yluyeVar.AAWjF6fH).booleanValue() && EffectDef_sZJ9jWcP.O6GpiiET((wrznDVW) linkedHashMap2.get(str15));
                                                                                            if (!EffectDef_kpF3wsvz.efpUr(str15, str10) || z9) {
                                                                                                if (z9) {
                                                                                                    linkedHashMap = linkedHashMap2;
                                                                                                    str4 = EffectDef_sZJ9jWcP.UgSSdblux(str15);
                                                                                                } else {
                                                                                                    linkedHashMap = linkedHashMap2;
                                                                                                    str4 = str15;
                                                                                                }
                                                                                                if (linkedHashSet.add(str4)) {
                                                                                                    if (z9) {
                                                                                                        Iterator it2 = EffectDef_sZJ9jWcP.HFMOOd6dn(str15, ku1ncc8j).iterator();
                                                                                                        while (it2.hasNext()) {
                                                                                                            EdgpIq.add(new DataModel_yluye(((wrznDVW) it2.next()).f6rOkeW, Boolean.FALSE));
                                                                                                            linkedHashSet = linkedHashSet;
                                                                                                        }
                                                                                                    } else {
                                                                                                        LinkedHashSet linkedHashSet2 = linkedHashSet;
                                                                                                        List list8 = (List) map.get(str15);
                                                                                                        if (list8 == null) {
                                                                                                            list8 = isrlw8zyg;
                                                                                                        }
                                                                                                        for (Iterator it3 = EffectDef_sZJ9jWcP.v1apS(list8).iterator(); it3.hasNext(); it3 = it3) {
                                                                                                            EdgpIq.add(new DataModel_yluye((String) it3.next(), Boolean.TRUE));
                                                                                                        }
                                                                                                        List list9 = (List) linkedHashMap3.get(str15);
                                                                                                        if (list9 == null) {
                                                                                                            list9 = isrlw8zyg;
                                                                                                        }
                                                                                                        Iterator it4 = list9.iterator();
                                                                                                        while (it4.hasNext()) {
                                                                                                            EdgpIq.add(new DataModel_yluye(((wrznDVW) it4.next()).f6rOkeW, Boolean.FALSE));
                                                                                                        }
                                                                                                        hyAptSK2 = hyAptSK;
                                                                                                        linkedHashMap2 = linkedHashMap;
                                                                                                        linkedHashSet = linkedHashSet2;
                                                                                                    }
                                                                                                }
                                                                                                hyAptSK2 = hyAptSK;
                                                                                                linkedHashMap2 = linkedHashMap;
                                                                                            } else {
                                                                                                z2 = true;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (z2) {
                                                                                        Ads_z = false;
                                                                                        arrayList12.add(new Iobgjo(str12, ul9uLJUM, rminpd3, Ads_z));
                                                                                        size5 = i20;
                                                                                        i18 = i3;
                                                                                        arrayList9 = arrayList;
                                                                                        kgsd9xlp3 = kgsd9xlp;
                                                                                        hyAptSK2 = hyAptSK;
                                                                                        knc4Xfd = str3;
                                                                                        vipetc63 = vipetc62;
                                                                                        clntcv2m3 = clntcv2m;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                Ads_z = true;
                                                                arrayList12.add(new Iobgjo(str12, ul9uLJUM, rminpd3, Ads_z));
                                                                size5 = i20;
                                                                i18 = i3;
                                                                arrayList9 = arrayList;
                                                                kgsd9xlp3 = kgsd9xlp;
                                                                hyAptSK2 = hyAptSK;
                                                                knc4Xfd = str3;
                                                                vipetc63 = vipetc62;
                                                                clntcv2m3 = clntcv2m;
                                                            }
                                                        }
                                                        arrayList = arrayList9;
                                                        ul9uLJUM = pE6DD.ul9uLJUM(wrzndvw3);
                                                        if (z8) {
                                                        }
                                                        Ads_z = true;
                                                        arrayList12.add(new Iobgjo(str12, ul9uLJUM, rminpd3, Ads_z));
                                                        size5 = i20;
                                                        i18 = i3;
                                                        arrayList9 = arrayList;
                                                        kgsd9xlp3 = kgsd9xlp;
                                                        hyAptSK2 = hyAptSK;
                                                        knc4Xfd = str3;
                                                        vipetc63 = vipetc62;
                                                        clntcv2m3 = clntcv2m;
                                                    }
                                                    clnTCv2M clntcv2m5 = clntcv2m3;
                                                    Graphics_vIPEtc6 vipetc64 = vipetc63;
                                                    HyAptSK hyAptSK4 = hyAptSK2;
                                                    String str16 = knc4Xfd;
                                                    String str17 = (String) hyAptSK4.l844Z.get(kgsd9xlp3.f6rOkeW);
                                                    if (str17 != null && !arrayList12.isEmpty()) {
                                                        int size7 = arrayList12.size();
                                                        int i24 = 0;
                                                        while (i24 < size7) {
                                                            Object obj10 = arrayList12.get(i24);
                                                            i24++;
                                                            if (EffectDef_kpF3wsvz.efpUr(((Iobgjo) obj10).f6rOkeW, str17)) {
                                                                str = str17;
                                                                String str18 = kgsd9xlp3.whjgU;
                                                                str18.getClass();
                                                                String hI510bb = clntcv2m5.hI510bb(str18);
                                                                String str19 = kgsd9xlp3.ezDzCv6;
                                                                if (z7 || str != null) {
                                                                    vipetc6 = vipetc64;
                                                                } else {
                                                                    vipetc6 = vipetc64;
                                                                    wrznDVW LjzdkTaiR = vipetc6.LjzdkTaiR(str10, null);
                                                                    if (LjzdkTaiR != null) {
                                                                        str2 = pE6DD.ul9uLJUM(LjzdkTaiR);
                                                                        String str20 = z7 ? "Auto" : "None";
                                                                        String str21 = str10;
                                                                        arrayList10.add(new vvBYCvMfL(hI510bb, str19, str, str2, clntcv2m5.hI510bb(str20), arrayList12, new UI_vCrHxP(leA3oG2, str21, hyAptSK4, kgsd9xlp3, 18)));
                                                                        size = i16;
                                                                        hyAptSK2 = hyAptSK4;
                                                                        arrayList8 = arrayList10;
                                                                        clntcv2m3 = clntcv2m5;
                                                                        vipetc63 = vipetc6;
                                                                        str10 = str21;
                                                                        arrayList5 = arrayList11;
                                                                        knc4Xfd = str16;
                                                                        i2 = i17;
                                                                    }
                                                                }
                                                                str2 = null;
                                                                if (z7) {
                                                                }
                                                                String str212 = str10;
                                                                arrayList10.add(new vvBYCvMfL(hI510bb, str19, str, str2, clntcv2m5.hI510bb(str20), arrayList12, new UI_vCrHxP(leA3oG2, str212, hyAptSK4, kgsd9xlp3, 18)));
                                                                size = i16;
                                                                hyAptSK2 = hyAptSK4;
                                                                arrayList8 = arrayList10;
                                                                clntcv2m3 = clntcv2m5;
                                                                vipetc63 = vipetc6;
                                                                str10 = str212;
                                                                arrayList5 = arrayList11;
                                                                knc4Xfd = str16;
                                                                i2 = i17;
                                                            }
                                                        }
                                                    }
                                                    str = null;
                                                    String str182 = kgsd9xlp3.whjgU;
                                                    str182.getClass();
                                                    String hI510bb2 = clntcv2m5.hI510bb(str182);
                                                    String str192 = kgsd9xlp3.ezDzCv6;
                                                    if (z7) {
                                                    }
                                                    vipetc6 = vipetc64;
                                                    str2 = null;
                                                    if (z7) {
                                                    }
                                                    String str2122 = str10;
                                                    arrayList10.add(new vvBYCvMfL(hI510bb2, str192, str, str2, clntcv2m5.hI510bb(str20), arrayList12, new UI_vCrHxP(leA3oG2, str2122, hyAptSK4, kgsd9xlp3, 18)));
                                                    size = i16;
                                                    hyAptSK2 = hyAptSK4;
                                                    arrayList8 = arrayList10;
                                                    clntcv2m3 = clntcv2m5;
                                                    vipetc63 = vipetc6;
                                                    str10 = str2122;
                                                    arrayList5 = arrayList11;
                                                    knc4Xfd = str16;
                                                    i2 = i17;
                                                }
                                            }
                                        }
                                        return arrayList8;
                                    }
                                }
                            }
                            map = map3;
                            ArrayList arrayList82 = new ArrayList(vughN.nRQYckxJL(arrayList5, 10));
                            size = arrayList5.size();
                            i2 = 0;
                            while (i2 < size) {
                            }
                            return arrayList82;
                        }
                    }
                }
                return isrlw8zyg;
            case 7:
                LeA3oG leA3oG3 = (LeA3oG) this.AAWjF6fH;
                String str22 = (String) this.QVd7WzeM;
                BiWD0 biWD0 = (BiWD0) this.ETXmI;
                N1fObMQ n1fObMQ = (N1fObMQ) this.yzolvGg;
                bcOBOeMNL bcoboemnl9 = (bcOBOeMNL) this.LyrUgTu;
                HyAptSK hyAptSK5 = (HyAptSK) obj;
                hyAptSK5.getClass();
                String str23 = hyAptSK5.f6rOkeW;
                List list10 = EffectDef_X5eGk7w.f6rOkeW;
                ObpsH whjgU3 = EffectDef_X5eGk7w.whjgU(hyAptSK5.whjgU);
                if (whjgU3 != null && (list = whjgU3.ul9uLJUM) != null) {
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        String str24 = ((uPO8W) it5.next()).f6rOkeW;
                        StringBuilder VqSO4Lt = v9PYFr2V.VqSO4Lt(str23, str24, "fx:", str23, ":");
                        VqSO4Lt.append(str24);
                        String sb3 = VqSO4Lt.toString();
                        biWD0.UgSSdblux(str22, sb3, iSrlW8ZYG.ADIKda);
                        n1fObMQ.ul9uLJUM(str22, sb3);
                    }
                }
                leA3oG3.pCMOplmOO(str22, str23);
                bcoboemnl9.setValue(null);
                return RHta768t.f6rOkeW;
            case 8:
                HashSet hashSet = (HashSet) this.AAWjF6fH;
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) this.QVd7WzeM;
                Map map4 = (Map) this.ETXmI;
                Map map5 = (Map) this.yzolvGg;
                Map map6 = (Map) this.LyrUgTu;
                wrznDVW wrzndvw4 = (wrznDVW) obj;
                wrzndvw4.getClass();
                if (!hashSet.contains(wrzndvw4.f6rOkeW)) {
                    m9fuUr m9fuur = (m9fuUr) map4.get(wrzndvw4.f6rOkeW);
                    if (m9fuur == null) {
                        m9fuur = wrzndvw4.l844Z;
                    }
                    DSuqhX dSuqhX = (DSuqhX) map5.get(wrzndvw4.f6rOkeW);
                    Collection collection = (List) map6.get(wrzndvw4.f6rOkeW);
                    if (collection == null) {
                        collection = iSrlW8ZYG.ADIKda;
                    }
                    boolean containsKey = jSgGb7.ezDzCv6.rj2oTU.containsKey(wrzndvw4.f6rOkeW);
                    m9fuur.getClass();
                    if (!wrzndvw4.ETXmI && !containsKey && !UI_s6jImW7A.LyrUgTu(wrzndvw4) && collection.isEmpty()) {
                        List list11 = wrzndvw4.wZgCypW;
                        if (list11 == null || !list11.isEmpty()) {
                            Iterator it6 = list11.iterator();
                            while (it6.hasNext()) {
                                if (((l7wYZH) it6.next()).ezDzCv6()) {
                                }
                            }
                        }
                        if ((dSuqhX == null || dSuqhX.ul9uLJUM()) && m9fuur.UgSSdblux >= 0.9980469f) {
                            if ((dSuqhX != null ? dSuqhX.whjgU : 1.0f) >= 0.9980469f) {
                                BR5hKZl9 bR5hKZl92 = wrzndvw4.ul9uLJUM;
                                if (bR5hKZl92 instanceof osrqzj57) {
                                    p6aM5 f6rOkeW2 = oyfZxCmGD.f6rOkeW(bR5hKZl92);
                                    c = 6;
                                    f = 0.0f;
                                    if (f6rOkeW2 == null) {
                                        break;
                                    } else {
                                        break;
                                    }
                                } else {
                                    c = 6;
                                    f = 0.0f;
                                    if (bR5hKZl92 instanceof FLGIkr) {
                                        nyPG7 nypg7 = ((FLGIkr) bR5hKZl92).ADIKda;
                                        if (nypg7 != null) {
                                            if (nypg7.whjgU()) {
                                                break;
                                            }
                                        }
                                        if (wrzndvw4.ul9uLJUM instanceof FLGIkr) {
                                            UI_ld9AgrP2i ld9agrp2i = jSgGb7.QVd7WzeM;
                                            String str25 = wrzndvw4.f6rOkeW;
                                            boolean z10 = jSgGb7.ezDzCv6.ABtCvv;
                                            str25.getClass();
                                            GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) ld9agrp2i.AAWjF6fH;
                                            wd8jH wd8jh = (wd8jH) (z10 ? qcmlacwn.j8bBm6Bc : qcmlacwn.rDKpR1).get(str25);
                                            if (wd8jh != null) {
                                                if (wd8jh.ul9uLJUM.HFMOOd6dn) {
                                                    break;
                                                }
                                            }
                                        }
                                        k2Ltq f6rOkeW3 = wrzndvw4.f6rOkeW();
                                        if (f6rOkeW3.whjgU() > f && f6rOkeW3.f6rOkeW() > f) {
                                            float whjgU4 = f6rOkeW3.whjgU();
                                            float whjgU5 = f6rOkeW3.whjgU();
                                            float f6rOkeW4 = f6rOkeW3.f6rOkeW();
                                            float f6rOkeW5 = f6rOkeW3.f6rOkeW();
                                            float[] fArr2 = new float[8];
                                            fArr2[0] = f;
                                            fArr2[1] = f;
                                            fArr2[2] = whjgU4;
                                            fArr2[3] = f;
                                            fArr2[4] = whjgU5;
                                            fArr2[5] = f6rOkeW4;
                                            fArr2[c] = f;
                                            fArr2[7] = f6rOkeW5;
                                            tw5kSC8X.whjgU(f6rOkeW3.whjgU(), f6rOkeW3.f6rOkeW(), m9fuur, fArr2);
                                            xIoW1C xiow1c = jSgGb7.ezDzCv6.f6rOkeW;
                                            float[] fArr3 = {fArr2[0], fArr2[2], fArr2[4], fArr2[c]};
                                            float[] fArr4 = {fArr2[1], fArr2[3], fArr2[5], fArr2[7]};
                                            int i25 = xiow1c.f6rOkeW;
                                            float f2 = (-i25) / 2.0f;
                                            float f3 = (-r0) / 2.0f;
                                            float f4 = i25 / 2.0f;
                                            float f5 = xiow1c.whjgU / 2.0f;
                                            int i26 = 0;
                                            float f6 = f;
                                            while (i26 < 4) {
                                                int i27 = i26 + 1;
                                                int i28 = i27 & 3;
                                                f6 += (fArr3[i26] * fArr4[i28]) - (fArr3[i28] * fArr4[i26]);
                                                i26 = i27;
                                            }
                                            if (Math.abs(f6) >= 1.0f) {
                                                float UI_f7 = f6 <= f ? -1.0f : 1.0f;
                                                float hypot = ((float) Math.hypot(f4 - f2, f5 - f3)) * 0.5f;
                                                float[] fArr5 = {f2, f4, f4, f2};
                                                float[] fArr6 = {f3, f3, f5, f5};
                                                int i29 = 0;
                                                while (true) {
                                                    if (i29 < 4) {
                                                        int i30 = 0;
                                                        while (i30 < 4) {
                                                            int i31 = i30 + 1;
                                                            int i32 = i31 & 3;
                                                            float f8 = fArr3[i32];
                                                            float Ads_f9 = fArr3[i30];
                                                            float f10 = fArr6[i29];
                                                            float f11 = fArr4[i30];
                                                            if ((((f10 - f11) * (f8 - Ads_f9)) - ((fArr5[i29] - Ads_f9) * (fArr4[i32] - f11))) * UI_f7 >= (-hypot)) {
                                                                i30 = i31;
                                                            }
                                                        }
                                                        i29++;
                                                    } else {
                                                        UI_r6 = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(UI_r6);
            case 9:
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) this.AAWjF6fH;
                byte[] bArr = (byte[]) this.QVd7WzeM;
                PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) this.ETXmI;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.yzolvGg;
                rQxAQQ rqxaqq = (rQxAQQ) this.LyrUgTu;
                String str26 = (String) obj;
                str26.getClass();
                byte[] bArr2 = (byte[]) DepthMeshTextureRenderer.kYyJL6z(eyVXRY, bArr, guo9vfan, oeH2scV0n, rqxaqq).get(str26);
                if (bArr2 != null) {
                    return bArr2;
                }
                throw new ryLm9ErVE(ODAl9zR2E.yzolvGg, null, null, 6);
            case 10:
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) this.AAWjF6fH;
                PXmJg pXmJg = (PXmJg) this.QVd7WzeM;
                A9fVfH659 a9fVfH659 = (A9fVfH659) this.ETXmI;
                AyzSnuX ayzSnuX = (AyzSnuX) this.yzolvGg;
                DataModel_yluye yluyeVar2 = (DataModel_yluye) this.LyrUgTu;
                kwxop kwxopVar = (kwxop) obj;
                kwxopVar.getClass();
                return GLRender_q04aYW.AAWjF6fH(q04ayw, kwxopVar, pXmJg.ADIKda != null, a9fVfH659 != null, pXmJg.whjgU != null, ayzSnuX != null, false, yluyeVar2 != null, 32);
            case 11:
                rE0U8N re0u8n = (rE0U8N) this.AAWjF6fH;
                AyzSnuX ayzSnuX2 = (AyzSnuX) this.QVd7WzeM;
                ArrayList arrayList14 = (ArrayList) this.ETXmI;
                Nt31MBi nt31MBi = (Nt31MBi) this.yzolvGg;
                Map map7 = (Map) this.LyrUgTu;
                OeH2scV0n oeH2scV0n2 = (OeH2scV0n) obj;
                oeH2scV0n2.getClass();
                List list12 = rDGqU.f6rOkeW;
                GLRender_S7kOENk s7kOENk = new GLRender_S7kOENk(re0u8n, arrayList14, nt31MBi, map7, oeH2scV0n2, 11);
                re0u8n.getClass();
                if (ayzSnuX2 == null) {
                    s7kOENk.f6rOkeW();
                } else {
                    int i33 = ayzSnuX2.whjgU;
                    int i34 = re0u8n.l844Z(34016, 1)[0];
                    int i35 = 33984 + i33;
                    rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i35}, null, 4);
                    int i36 = re0u8n.l844Z(32873, 1)[0];
                    rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i34}, null, 4);
                    try {
                        s7kOENk.f6rOkeW();
                    } finally {
                        rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i35}, null, 4);
                        rE0U8N.UgSSdblux(re0u8n, "bindTexture", new int[]{3553, i36}, null, 4);
                        rE0U8N.UgSSdblux(re0u8n, "activeTexture", new int[]{i34}, null, 4);
                    }
                }
                return RHta768t.f6rOkeW;
            case 12:
                BpNwn bpNwn = (BpNwn) this.AAWjF6fH;
                DataModel_EyVXRY eyVXRY2 = (DataModel_EyVXRY) this.QVd7WzeM;
                DataModel_aPtHE apthe = (DataModel_aPtHE) this.ETXmI;
                PoseTrack_J2kBrMUc2 j2kBrMUc2 = (PoseTrack_J2kBrMUc2) this.yzolvGg;
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) this.LyrUgTu;
                float floatValue4 = ((Float) obj).floatValue();
                ywhgh K9OlLG = BpNwn.K9OlLG((aUIWPV) bpNwn.UgSSdblux);
                if (K9OlLG != null) {
                    bpNwn.VqSO4Lt(K9OlLG);
                    ywhgh f6rOkeW6 = ((ywhgh) eyVXRY2.ADIKda).f6rOkeW(K9OlLG);
                    eyVXRY2.ADIKda = f6rOkeW6;
                    apthe.ADIKda = j2kBrMUc2.HFMOOd6dn(j2kBrMUc2.l844Z(f6rOkeW6.f6rOkeW));
                    tXEfk3.ADIKda = !EffectDef_lr.AAWjF6fH(r1 - floatValue4);
                }
                return Boolean.valueOf(K9OlLG != null);
            case 13:
                umLoksz umloksz = (umLoksz) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl10 = (bcOBOeMNL) this.QVd7WzeM;
                android.content.Context context = (android.content.Context) this.ETXmI;
                INj0gv iNj0gv = (INj0gv) this.yzolvGg;
                clnTCv2M clntcv2m6 = (clnTCv2M) this.LyrUgTu;
                String str27 = (String) obj;
                str27.getClass();
                bcoboemnl10.setValue(null);
                EffectDef_kpF3wsvz.udFZ2CUi(umloksz, null, null, new UI_ruZAPGb(context, iNj0gv, str27, clntcv2m6, (Skjdi) null, 13), 3);
                return RHta768t.f6rOkeW;
            case 14:
                umLoksz umloksz2 = (umLoksz) this.AAWjF6fH;
                bcOBOeMNL bcoboemnl11 = (bcOBOeMNL) this.QVd7WzeM;
                dLG4I dlg4i4 = (dLG4I) this.LyrUgTu;
                android.content.Context context2 = (android.content.Context) this.ETXmI;
                ArrayList arrayList15 = (ArrayList) this.yzolvGg;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    bcoboemnl11.setValue(CBvOxjn6.f6rOkeW);
                    EffectDef_kpF3wsvz.udFZ2CUi(umloksz2, null, null, new PoseTrack_qenqFZ4(dlg4i4, context2, (Object) uri, (Object) arrayList15, bcoboemnl11, (Skjdi) null, 11), 3);
                }
                return RHta768t.f6rOkeW;
            case 15:
                return ul9uLJUM(obj);
            case 16:
                return pCMOplmOO(obj);
            case 17:
                return QVd7WzeM(obj);
            case 18:
                return ETXmI(obj);
            default:
                kbytK kbytk = (kbytK) this.QVd7WzeM;
                fcjID4v fcjid4v = (fcjID4v) this.ETXmI;
                TYxuuP tYxuuP3 = (TYxuuP) this.AAWjF6fH;
                JA4Hu jA4Hu = (JA4Hu) this.yzolvGg;
                T6lqm57d t6lqm57d = (T6lqm57d) this.LyrUgTu;
                T77YT68 t77yt68 = (T77YT68) obj;
                t77yt68.whjgU();
                float HFMOOd6dn = kbytk.ezDzCv6.HFMOOd6dn();
                if (HFMOOd6dn != TimelineKeyframeEngine.ezDzCv6) {
                    long j2 = tYxuuP3.whjgU;
                    int i37 = daAp3zg.ezDzCv6;
                    int rGxYDgGQl = fcjid4v.rGxYDgGQl((int) (j2 >> 32));
                    Op8KtroR ul9uLJUM3 = jA4Hu.ul9uLJUM();
                    G47j96X ezDzCv62 = ul9uLJUM3 != null ? ul9uLJUM3.f6rOkeW.ezDzCv6(rGxYDgGQl) : new G47j96X(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
                    float floor = (float) Math.floor(t77yt68.JYycKj(2.0f));
                    float f12 = floor < 1.0f ? 1.0f : floor;
                    float f13 = f12 / 2.0f;
                    float f14 = ezDzCv62.f6rOkeW + f13;
                    float intBitsToFloat = Float.intBitsToFloat((int) (t77yt68.ADIKda.l844Z() >> 32)) - f13;
                    if (f14 > intBitsToFloat) {
                        f14 = intBitsToFloat;
                    }
                    if (f14 >= f13) {
                        f13 = f14;
                    }
                    float floor2 = ((int) f12) % 2 == 1 ? ((float) Math.floor(f13)) + 0.5f : (float) Math.rint(f13);
                    t77yt68.OR3ZV9Ue(t6lqm57d, (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(ezDzCv62.whjgU) & 4294967295L), (Float.floatToRawIntBits(floor2) << 32) | (Float.floatToRawIntBits(ezDzCv62.ul9uLJUM) & 4294967295L), f12, (r17 & 64) != 0 ? 1.0f : HFMOOd6dn);
                }
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ QdmiphM(dLG4I dlg4i, Model3D_eCfmV ecfmv, String str, EaAef eaAef, DataModel_j7erPF j7erpf) {
        this.ADIKda = 3;
        this.LyrUgTu = dlg4i;
        this.AAWjF6fH = ecfmv;
        this.QVd7WzeM = str;
        this.ETXmI = eaAef;
        this.yzolvGg = j7erpf;
    }

    public /* synthetic */ QdmiphM(nmrKhv7X2 nmrkhv7x2, List list, mahuQU2fQ mahuqu2fq, Context context, Scriptable scriptable, dLG4I dlg4i) {
        this.ADIKda = 16;
        this.AAWjF6fH = list;
        this.QVd7WzeM = mahuqu2fq;
        this.ETXmI = context;
        this.yzolvGg = scriptable;
        this.LyrUgTu = dlg4i;
    }

    public /* synthetic */ QdmiphM(Object obj, Object obj2, dLG4I dlg4i, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.LyrUgTu = dlg4i;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }

    public /* synthetic */ QdmiphM(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.LyrUgTu = obj5;
    }
}
