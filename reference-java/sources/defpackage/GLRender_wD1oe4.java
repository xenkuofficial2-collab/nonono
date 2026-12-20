package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import android.opengl.GLES20;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_wD1oe4 implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ GLRender_wD1oe4(nmrKhv7X2 nmrkhv7x2, List list, Context context, Scriptable scriptable, dLG4I dlg4i) {
        this.ADIKda = 17;
        this.AAWjF6fH = list;
        this.QVd7WzeM = context;
        this.ETXmI = scriptable;
        this.yzolvGg = dlg4i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v133, types: [xDn4fNikm] */
    /* JADX WARN: Type inference failed for: r39v1, types: [java.lang.Throwable] */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        char c;
        float f;
        T77YT68 t77yt68;
        float f2;
        Object qTFpCLH;
        List list;
        GH189hEdB gH189hEdB;
        long j;
        OEaAD f6rOkeW;
        int yzolvGg;
        int i = this.ADIKda;
        int i2 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.yzolvGg;
        Object obj3 = this.ETXmI;
        Object obj4 = this.AAWjF6fH;
        Object obj5 = this.QVd7WzeM;
        switch (i) {
            case 0:
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) obj5;
                List list2 = (List) obj4;
                Map map = (Map) obj3;
                Map map2 = (Map) obj2;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj6 : list2) {
                    if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj6).AAWjF6fH, wrzndvw.f6rOkeW)) {
                        arrayList.add(obj6);
                    }
                }
                float[] y5Wb1RRUB = jSgGb7.y5Wb1RRUB(new lfRFENUDn(arrayList), map, list2, map2, pE6DD.UgSSdblux(wrzndvw));
                return new DataModel_yluye(Float.valueOf(pE6DD.AAWjF6fH(wrzndvw, y5Wb1RRUB, TimelineKeyframeEngine.ezDzCv6)), Float.valueOf(pE6DD.QVd7WzeM(wrzndvw, y5Wb1RRUB, TimelineKeyframeEngine.ezDzCv6)));
            case 1:
                List list3 = (List) obj4;
                DataModel_xFIPftT xfipftt = (DataModel_xFIPftT) obj5;
                List list4 = (List) obj3;
                FkhE9OMk fkhE9OMk = (FkhE9OMk) obj2;
                PoseTrack_AOioOsi aOioOsi = (PoseTrack_AOioOsi) obj;
                WsgP9 wsgP9 = aOioOsi.l844Z;
                int whjgU = wsgP9 != null ? wsgP9.whjgU() : 0;
                int i3 = 0;
                for (int i4 = 0; i4 < whjgU; i4++) {
                    m2OfPOg7 m2ofpog7 = fkhE9OMk.VqSO4Lt;
                    WsgP9 wsgP92 = aOioOsi.l844Z;
                    i3 += (int) (m2ofpog7 == m2OfPOg7.ADIKda ? (wsgP92 != null ? wsgP92.ezDzCv6(i4) : 0L) & 4294967295L : (wsgP92 != null ? wsgP92.ezDzCv6(i4) : 0L) >> 32);
                }
                if (list3 != null) {
                    list3.add(Integer.valueOf(i3));
                }
                if (xfipftt.ADIKda != list4.size()) {
                    xfipftt.ADIKda++;
                }
                return rHta768t;
            case 2:
                PoseTrack_mLnolHr mlnolhr = (PoseTrack_mLnolHr) obj5;
                dFMsijD dfmsijd = new dFMsijD();
                dfmsijd.AAWjF6fH = (Gq6OQX) obj4;
                dfmsijd.QVd7WzeM = (PoseTrack_dlRYbzBTh) obj3;
                dfmsijd.ETXmI = (qUliFDI) obj2;
                dfmsijd.ADIKda = true;
                mlnolhr.ezDzCv6 = dfmsijd;
                return new tG95z(21, mlnolhr);
            case 3:
                byte[] bArr = (byte[]) obj5;
                PoseTrack_pMMw90wy pmmw90wy = (PoseTrack_pMMw90wy) obj4;
                rQxAQQ rqxaqq = (rQxAQQ) obj3;
                Yuw8yeiD yuw8yeiD = (Yuw8yeiD) obj2;
                File file = (File) obj;
                file.getClass();
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    Model3D_VosXimm vosXimm = Model3D_VosXimm.f6rOkeW;
                    Object obj7 = PoseTrack_jBxdh5dqn.f6rOkeW;
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    Model3D_VosXimm.QVd7WzeM(bArr, pmmw90wy, PoseTrack_jBxdh5dqn.f6rOkeW(rqxaqq), new SLua6ZE(1, fileOutputStream, FileOutputStream.class, "write", "write([B)V", 0, 0, 24), yuw8yeiD);
                    fileOutputStream.close();
                    return rHta768t;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream;
                    Throwable th3 = th;
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        EffectDef_ts0.DeqBrqJkz(fileOutputStream, th3);
                        throw th4;
                    }
                }
            case 4:
                byte[] bArr2 = (byte[]) obj5;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) obj4;
                rQxAQQ rqxaqq2 = (rQxAQQ) obj3;
                File file2 = (File) obj;
                file2.getClass();
                Model3D_VosXimm vosXimm2 = Model3D_VosXimm.f6rOkeW;
                PoseTrack_p9iBoa4Xc p9iboa4xc = ((PoseTrack_gUo9vfan) obj2).LyrUgTu;
                oeH2scV0n.getClass();
                rqxaqq2.getClass();
                PoseTrack_pMMw90wy whjgU2 = Model3D_VosXimm.whjgU(vosXimm2, bArr2, oeH2scV0n, rqxaqq2, p9iboa4xc, null, false, false, null, false, null, null, 4080);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    Object obj8 = PoseTrack_jBxdh5dqn.f6rOkeW;
                    Model3D_VosXimm.QVd7WzeM(bArr2, whjgU2, PoseTrack_jBxdh5dqn.f6rOkeW(rqxaqq2), new SLua6ZE(1, fileOutputStream2, FileOutputStream.class, "write", "write([B)V", 0, 0, 25), oeH2scV0n);
                    fileOutputStream2.close();
                    return rHta768t;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        EffectDef_ts0.DeqBrqJkz(fileOutputStream2, th5);
                        throw th6;
                    }
                }
            case 5:
                GLRender_q04aYW q04ayw = (GLRender_q04aYW) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                Throwable th7 = (Throwable) obj;
                th7.getClass();
                ((DataModel_EyVXRY) obj5).ADIKda = null;
                q04ayw.NypfFTf.l844Z(th7);
                int size = arrayList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj9 = arrayList2.get(i5);
                    i5++;
                    int intValue = ((Number) obj9).intValue();
                    gUgBW1mY gugbw1my = sSFW472l.f6rOkeW;
                    PoseTrack_gUo9vfan guo9vfan = ((TeyuR) arrayList3.get(intValue)).whjgU.f6rOkeW;
                    String str = q04ayw.yzolvGg;
                    String str2 = q04ayw.NypfFTf.yzolvGg;
                    if (str2 == null) {
                        str2 = "";
                    }
                    sSFW472l.f6rOkeW(guo9vfan, str, new zeXYztq(IYQy8QpL.ETXmI, str2));
                }
                return rHta768t;
            case 6:
                DataModel_aPtHE apthe = (DataModel_aPtHE) obj5;
                BpNwn bpNwn = (BpNwn) obj4;
                UI_bo0vakW6 bo0vakw6 = (UI_bo0vakW6) obj3;
                QdmiphM qdmiphM = (QdmiphM) obj2;
                C7xUxTg c7xUxTg = (C7xUxTg) obj;
                float floatValue = ((Number) c7xUxTg.l844Z.getValue()).floatValue() - apthe.ADIKda;
                if (!EffectDef_lr.AAWjF6fH(floatValue)) {
                    if (!EffectDef_lr.AAWjF6fH(floatValue - bpNwn.ul9uLJUM(bo0vakw6, floatValue))) {
                        c7xUxTg.f6rOkeW();
                        return rHta768t;
                    }
                    apthe.ADIKda += floatValue;
                }
                if (((Boolean) qdmiphM.invoke(Float.valueOf(apthe.ADIKda))).booleanValue()) {
                    c7xUxTg.f6rOkeW();
                }
                return rHta768t;
            case 7:
                List list5 = (List) obj4;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj2;
                T77YT68 t77yt682 = (T77YT68) obj;
                t77yt682.getClass();
                IPZeZUvD1 iPZeZUvD1 = t77yt682.ADIKda;
                t77yt682.whjgU();
                if (((Boolean) ((bcOBOeMNL) obj5).getValue()).booleanValue()) {
                    long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (((GXIrryl0) bcoboemnl.getValue()).f6rOkeW & 4294967295L)) + (Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (((GXIrryl0) bcoboemnl.getValue()).f6rOkeW >> 32)) + (Float.intBitsToFloat((int) (iPZeZUvD1.l844Z() >> 32)) / 2.0f)) << 32);
                    float JYycKj = t77yt682.JYycKj(38.0f);
                    float JYycKj2 = t77yt682.JYycKj(100.0f);
                    int HFMOOd6dn = rdgezzxe.HFMOOd6dn();
                    int size2 = list5.size();
                    if (size2 != 0) {
                        if (size2 <= 0) {
                            c = ' ';
                            f = TimelineKeyframeEngine.ezDzCv6;
                        } else {
                            c = ' ';
                            f = (176.0f - ((size2 - 1) * 4.0f)) / size2;
                        }
                        rt0wCs rt0wcs = new rt0wCs(t77yt682.JYycKj(1.0f), TimelineKeyframeEngine.ezDzCv6, 0, 0, null, 30);
                        float f3 = f / 2.0f;
                        float sin = 0.86f * ((JYycKj + JYycKj2) / 2.0f) * 2.0f * ((float) Math.sin((f3 * 3.1415927f) / 180.0f));
                        int i6 = 0;
                        for (Object obj10 : list5) {
                            int i7 = i6 + 1;
                            if (i6 < 0) {
                                ?? r39 = r11;
                                oq9Xze3p.Je7HgT();
                                throw r39;
                            }
                            QM13DLl5f qM13DLl5f = (QM13DLl5f) obj10;
                            String str3 = r11;
                            float f4 = i6;
                            if (size2 <= 0) {
                                t77yt68 = t77yt682;
                                f2 = TimelineKeyframeEngine.ezDzCv6;
                            } else {
                                t77yt68 = t77yt682;
                                f2 = (176.0f - ((size2 - 1) * 4.0f)) / size2;
                            }
                            float f5 = ((f2 + 4.0f) * f4) + 2.0f + 180.0f;
                            OEaAD f6rOkeW2 = Z4fwu.f6rOkeW();
                            float f6 = sin;
                            f6rOkeW2.l844Z(PoseTrack_RG1xsfDXV.whjgU(floatToRawIntBits, JYycKj2), f5, f, true);
                            float UI_f7 = JYycKj;
                            f6rOkeW2.l844Z(PoseTrack_RG1xsfDXV.whjgU(floatToRawIntBits, JYycKj), f5 + f, -f, false);
                            f6rOkeW2.UgSSdblux();
                            boolean Ads_z = i6 == HFMOOd6dn;
                            GH189hEdB.vw9q9qHLp(t77yt68, f6rOkeW2, Ads_z ? XcKdE5p6S.LjzdkTaiR : XcKdE5p6S.K9OlLG, TimelineKeyframeEngine.ezDzCv6, null, 60);
                            if (!Ads_z) {
                                GH189hEdB.vw9q9qHLp(t77yt68, f6rOkeW2, XcKdE5p6S.qLct9R1Ik, TimelineKeyframeEngine.ezDzCv6, rt0wcs, 52);
                            }
                            double d = ((f5 + f3) * 3.1415927f) / 180.0f;
                            long j2 = floatToRawIntBits;
                            long floatToRawIntBits2 = (Float.floatToRawIntBits((((float) Math.cos(d)) * r32) + Float.intBitsToFloat((int) (floatToRawIntBits >> c))) << c) | (Float.floatToRawIntBits((((float) Math.sin(d)) * r32) + Float.intBitsToFloat((int) (j2 & 4294967295L))) & 4294967295L);
                            float f8 = (int) (qM13DLl5f.ezDzCv6 >> c);
                            float Ads_f9 = f8 > f6 ? f6 / f8 : 1.0f;
                            UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
                            long kYyJL6z = un0Var.kYyJL6z();
                            un0Var.rGxYDgGQl().HFMOOd6dn();
                            boolean z2 = Ads_z;
                            try {
                                ((UI_UCRH6ME) un0Var.AAWjF6fH).u7AVZt5(Ads_f9, Ads_f9, floatToRawIntBits2);
                                EffectDef_lpDEzQ097.v1apS(t77yt68, qM13DLl5f, z2 ? XcKdE5p6S.nccOKIk2y : XcKdE5p6S.jFnKp, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L)) - (((int) (r3 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits2 >> c)) - (f8 / 2.0f)) << c), TimelineKeyframeEngine.ezDzCv6, null, 0, 248);
                                v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
                                sin = f6;
                                t77yt682 = t77yt68;
                                i6 = i7;
                                r11 = str3;
                                JYycKj = UI_f7;
                                floatToRawIntBits = j2;
                            } catch (Throwable th8) {
                                v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
                                throw th8;
                            }
                        }
                        return rHta768t;
                    }
                }
                return rHta768t;
            case 8:
                hzRRQgXEW hzrrqgxew = (hzRRQgXEW) obj;
                hzrrqgxew.getClass();
                ((bcOBOeMNL) obj4).setValue(null);
                EffectDef_kpF3wsvz.udFZ2CUi((umLoksz) obj5, null, null, new eC9x0(hzrrqgxew, (RbHtkTk) obj3, (clnTCv2M) obj2, null, 5), 3);
                return rHta768t;
            case 9:
                List list6 = (List) obj4;
                gRf9DDm grf9ddm = (gRf9DDm) obj;
                grf9ddm.getClass();
                grf9ddm.rinpGNjq6(list6.size(), new XEMW9VXbz(new eLrpWci2(4), 12, list6), new FywltTJoz(list6, 9), new PoseTrack_I5TUgJER(new PoseTrack_l2rR7(list6, (String) obj5, (R33OqMyX) obj3, (wrznDVW) obj2, 2), true, 802480018));
                return rHta768t;
            case 10:
                YgQpSj ygQpSj = (YgQpSj) obj;
                return !ygQpSj.f6rOkeW.u7AVZt5(((Ary37) obj5).f6rOkeW).equals((H2ruV) obj4) ? ygQpSj : ygQpSj.UgSSdblux(ygQpSj.f6rOkeW.rDKpR1(((Ary37) obj3).f6rOkeW, (H2ruV) obj2));
            case 11:
                JSONObject jSONObject = (JSONObject) obj4;
                HashSet hashSet = (HashSet) obj3;
                File file3 = (File) obj2;
                String str4 = (String) obj;
                str4.getClass();
                File file4 = (File) ((LinkedHashMap) obj5).get(str4);
                if (file4 != null) {
                    hashSet.add(str4);
                    String absolutePath = file4.getAbsolutePath();
                    if (absolutePath != null) {
                        return absolutePath;
                    }
                }
                String optString = jSONObject != null ? jSONObject.optString(str4) : null;
                String str5 = optString != null ? optString : "";
                if (str5.length() != 0 && ((Boolean) AssetMgmt_lT3o2S3jQ.f6rOkeW(file3).invoke(str5)).booleanValue()) {
                    try {
                        qTFpCLH = new File(str5).getCanonicalFile().getName();
                    } catch (Throwable th9) {
                        qTFpCLH = new DataModel_QTFpCLH(th9);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = null;
                    }
                    String str6 = (String) qTFpCLH;
                    if (str6 != null && ((list = AssetMgmt_lT3o2S3jQ.whjgU) == null || !list.isEmpty())) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str7 = (String) it.next();
                                str7.getClass();
                                if (str6.startsWith(str7)) {
                                    r11 = str5;
                                }
                            }
                        }
                    }
                }
                return r11;
            case 12:
                int intValue2 = ((Integer) obj).intValue();
                xIoW1C xiow1c = xIoW1C.ul9uLJUM;
                ((dLG4I) obj5).invoke(EffectDef_ZbzY8.K9OlLG(((xIoW1C) obj2).ezDzCv6, (String) ((List) obj4).get(intValue2), (String) obj3));
                return rHta768t;
            case 13:
                Graphics_d1CbL d1cbl = (Graphics_d1CbL) obj5;
                Graphics_d1CbL d1cbl2 = (Graphics_d1CbL) obj4;
                Z4gFk z4gFk = (Z4gFk) obj3;
                GH189hEdB gH189hEdB2 = (GH189hEdB) obj;
                gH189hEdB2.getClass();
                float yzolvGg2 = EffectDef_GrA1D9F.yzolvGg(((Number) ((de0C1i) obj2).getValue()).floatValue());
                long JYycKj3 = (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() >> 32))) << 32) | (ModelVideoImportPipeline.JYycKj(Float.intBitsToFloat((int) (gH189hEdB2.l844Z() & 4294967295L))) & 4294967295L);
                EffectDef_mkhcLAB.lfEweIeJ(gH189hEdB2, gH189hEdB2.JYycKj(7.0f));
                if (d1cbl == null || yzolvGg2 <= TimelineKeyframeEngine.ezDzCv6) {
                    gH189hEdB = gH189hEdB2;
                    j = JYycKj3;
                } else {
                    j = JYycKj3;
                    GH189hEdB.rinpGNjq6(gH189hEdB2, d1cbl, 0L, 0L, 0L, j, TimelineKeyframeEngine.ezDzCv6, null, 0, 1006);
                    gH189hEdB = gH189hEdB2;
                }
                if (yzolvGg2 <= TimelineKeyframeEngine.ezDzCv6) {
                    GH189hEdB.rinpGNjq6(gH189hEdB, d1cbl2, 0L, 0L, 0L, j, TimelineKeyframeEngine.ezDzCv6, null, 0, 1006);
                } else if (yzolvGg2 < 1.0f) {
                    int ordinal = z4gFk.ordinal();
                    if (ordinal == 0) {
                        float intBitsToFloat = Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 0.18f;
                        float intBitsToFloat2 = (((intBitsToFloat * 2.0f) + Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32))) * yzolvGg2) + (-intBitsToFloat);
                        f6rOkeW = Z4fwu.f6rOkeW();
                        f6rOkeW.AAWjF6fH(intBitsToFloat2 + intBitsToFloat, TimelineKeyframeEngine.ezDzCv6);
                        f6rOkeW.ADIKda(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 3.0f, TimelineKeyframeEngine.ezDzCv6);
                        f6rOkeW.ADIKda(Float.intBitsToFloat((int) (gH189hEdB.l844Z() >> 32)) * 3.0f, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                        f6rOkeW.ADIKda(intBitsToFloat2 - intBitsToFloat, Float.intBitsToFloat((int) (gH189hEdB.l844Z() & 4294967295L)));
                        f6rOkeW.UgSSdblux();
                    } else {
                        if (ordinal != 1) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        long l844Z = gH189hEdB.l844Z();
                        float max = Math.max(Float.intBitsToFloat((int) ((l844Z >> 32) & 2147483647L)), Float.intBitsToFloat((int) (l844Z & 2147483647L)));
                        long K54fJgGL = gH189hEdB.K54fJgGL();
                        f6rOkeW = Z4fwu.f6rOkeW();
                        int Ads_i8 = (int) (K54fJgGL >> 32);
                        int UI_i9 = (int) (K54fJgGL & 4294967295L);
                        f6rOkeW.AAWjF6fH(Float.intBitsToFloat(Ads_i8), Float.intBitsToFloat(UI_i9));
                        float intBitsToFloat3 = Float.intBitsToFloat(Ads_i8) - max;
                        float intBitsToFloat4 = Float.intBitsToFloat(UI_i9) - max;
                        float intBitsToFloat5 = Float.intBitsToFloat(Ads_i8) + max;
                        float intBitsToFloat6 = Float.intBitsToFloat(UI_i9) + max;
                        float f10 = (yzolvGg2 * 360.0f) - 90.0f;
                        float f11 = (1.0f - yzolvGg2) * 360.0f;
                        if (f6rOkeW.whjgU == null) {
                            f6rOkeW.whjgU = new RectF();
                        }
                        RectF rectF = f6rOkeW.whjgU;
                        rectF.getClass();
                        rectF.set(intBitsToFloat3, intBitsToFloat4, intBitsToFloat5, intBitsToFloat6);
                        Path path = f6rOkeW.f6rOkeW;
                        RectF rectF2 = f6rOkeW.whjgU;
                        rectF2.getClass();
                        path.arcTo(rectF2, f10, f11, false);
                        f6rOkeW.UgSSdblux();
                    }
                    UI_un0 krCyMP = gH189hEdB.krCyMP();
                    long kYyJL6z2 = krCyMP.kYyJL6z();
                    krCyMP.rGxYDgGQl().HFMOOd6dn();
                    try {
                        ((UI_UCRH6ME) krCyMP.AAWjF6fH).l844Z(f6rOkeW, 1);
                        GH189hEdB.rinpGNjq6(gH189hEdB, d1cbl2, 0L, 0L, 0L, j, TimelineKeyframeEngine.ezDzCv6, null, 0, 1006);
                    } finally {
                        v9PYFr2V.kYyJL6z(krCyMP, kYyJL6z2);
                    }
                }
                return rHta768t;
            case 14:
                mahuQU2fQ mahuqu2fq = (mahuQU2fQ) obj5;
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                long j3 = mahuqu2fq.UgSSdblux + ((DataModel_fWKegs) obj4).ADIKda;
                double rj2oTU = nmrKhv7X2.rj2oTU((DataModel_EyVXRY) obj2, mahuqu2fq);
                ((nmrKhv7X2) obj3).getClass();
                return Double.valueOf(EffectDef_t4.O6GpiiET(nmrKhv7X2.yzolvGg(objArr, 0, rj2oTU), j3));
            case 15:
                mahuQU2fQ mahuqu2fq2 = (mahuQU2fQ) obj4;
                DataModel_EyVXRY eyVXRY = (DataModel_EyVXRY) obj3;
                PtqBrJ ptqBrJ = (PtqBrJ) obj2;
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                double d2 = mahuqu2fq2.pCMOplmOO;
                ((nmrKhv7X2) obj5).getClass();
                double yzolvGg3 = nmrKhv7X2.yzolvGg(objArr2, 0, d2);
                double d3 = mahuqu2fq2.whjgU;
                if (yzolvGg3 > 0.0d) {
                    d3 = Math.floor(d3 * yzolvGg3) / yzolvGg3;
                }
                Double valueOf = Double.valueOf(d3);
                eyVXRY.ADIKda = valueOf;
                ScriptableObject.putProperty(ptqBrJ, "time", valueOf);
                return Undefined.instance;
            case 16:
                nmrKhv7X2 nmrkhv7x2 = (nmrKhv7X2) obj5;
                ArrayList arrayList4 = (ArrayList) obj4;
                Context context = (Context) obj3;
                Scriptable scriptable = (Scriptable) obj2;
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object K54fJgGL2 = vgE25n5N.K54fJgGL(0, objArr3);
                if (K54fJgGL2 instanceof CharSequence) {
                    String obj11 = K54fJgGL2.toString();
                    int size3 = arrayList4.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 < size3) {
                            Object obj12 = arrayList4.get(i10);
                            i10++;
                            if (!T2AXuk0.HyZdy((String) ((DataModel_yluye) obj12).ADIKda, obj11, true)) {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                        }
                    }
                    yzolvGg = i2 + 1;
                } else {
                    nmrkhv7x2.getClass();
                    yzolvGg = (int) nmrKhv7X2.yzolvGg(objArr3, 0, 1.0d);
                }
                return nmrKhv7X2.QVd7WzeM(arrayList4, context, scriptable, yzolvGg);
            case 17:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                return nmrKhv7X2.wZgCypW((List) obj4, (Context) obj5, (Scriptable) obj3, (dLG4I) obj2, (int) nmrKhv7X2.yzolvGg(objArr4, 0, 1.0d));
            case 18:
                GLRender_bc9lbTAx bc9lbtax = (GLRender_bc9lbTAx) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                Boolean bool = (Boolean) ((GDlMcAC) obj5).whjgU(Integer.valueOf(((DataModel_xFIPftT) obj4).ADIKda), Integer.valueOf(((YPJkN) obj3).ezDzCv6), num);
                boolean booleanValue = bool.booleanValue();
                GLRender_iAknp iaknp = bc9lbtax.l844Z;
                GLRender_iAknp.ul9uLJUM(iaknp, bc9lbtax.pCMOplmOO);
                iaknp.getClass();
                GLES20.glDisable(3042);
                if (!booleanValue) {
                    bc9lbtax.wZgCypW = "depth Ads_of field could not run on this GPU";
                }
                return bool;
            default:
                ?? r0 = (xDn4fNikm) obj5;
                DiUbf diUbf = (DiUbf) obj4;
                dLG4I dlg4i = (dLG4I) obj3;
                I3SCFW i3scfw = (I3SCFW) obj2;
                xYSOy xysoy = (xYSOy) obj;
                xysoy.getClass();
                if (r0 != 0) {
                    if (xysoy == xYSOy.ADIKda) {
                        diUbf.l844Z.setValue(null);
                    }
                    dlg4i.invoke(I3SCFW.f6rOkeW(i3scfw, EffectDef_wUzRf.VIhQS3(i3scfw.f6rOkeW, r0, xysoy), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, null, null, null, null, 1022));
                    diUbf.UgSSdblux.setValue(xysoy == xYSOy.QVd7WzeM ? r0 : null);
                }
                return rHta768t;
        }
    }

    public /* synthetic */ GLRender_wD1oe4(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }

    public /* synthetic */ GLRender_wD1oe4(ArrayList arrayList, DataModel_xFIPftT xfipftt, List list, int i, FkhE9OMk fkhE9OMk) {
        this.ADIKda = 1;
        this.AAWjF6fH = arrayList;
        this.QVd7WzeM = xfipftt;
        this.ETXmI = list;
        this.yzolvGg = fkhE9OMk;
    }

    public /* synthetic */ GLRender_wD1oe4(LinkedHashMap linkedHashMap, JSONObject jSONObject, HashSet hashSet, AssetMgmt_lT3o2S3jQ lt3o2s3jq, File file) {
        this.ADIKda = 11;
        this.QVd7WzeM = linkedHashMap;
        this.AAWjF6fH = jSONObject;
        this.ETXmI = hashSet;
        this.yzolvGg = file;
    }

    public /* synthetic */ GLRender_wD1oe4(List list, Object obj, Object obj2, Object obj3, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = list;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
        this.yzolvGg = obj3;
    }
}
