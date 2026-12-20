package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class H98cZiR implements dLG4I {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object K9OlLG;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ Object QVd7WzeM;
    public final /* synthetic */ Object wZgCypW;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ H98cZiR(GLRender_JSgGb7 jSgGb7, NAQmzX nAQmzX, List list, Map map, float[] fArr, Map map2, boolean Ads_z) {
        this.QVd7WzeM = jSgGb7;
        this.ETXmI = nAQmzX;
        this.yzolvGg = list;
        this.LyrUgTu = map;
        this.K9OlLG = fArr;
        this.wZgCypW = map2;
        this.AAWjF6fH = Ads_z;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        char c;
        char c2;
        char c3;
        float[] ETXmI;
        float[] fArr;
        switch (this.ADIKda) {
            case 0:
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) this.QVd7WzeM;
                NAQmzX nAQmzX = (NAQmzX) this.ETXmI;
                List list = (List) this.yzolvGg;
                Map map = (Map) this.LyrUgTu;
                float[] fArr2 = (float[]) this.K9OlLG;
                Map map2 = (Map) this.wZgCypW;
                boolean Ads_z = this.AAWjF6fH;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                if (bR5hKZl9 instanceof WqvhZ9) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).AAWjF6fH, wrzndvw.f6rOkeW)) {
                            arrayList.add(obj2);
                        }
                    }
                    c = 1;
                    c2 = 3;
                    c3 = 2;
                    ETXmI = jSgGb7.KGq6Kc274(arrayList, map, list, fArr2, map2, Ads_z);
                } else {
                    c = 1;
                    c2 = 3;
                    c3 = 2;
                    if (bR5hKZl9 instanceof uPkbNEF) {
                        PoseTrack_gUo9vfan pKfbhz1 = jSgGb7.pKfbhz1(wrzndvw, ((uPkbNEF) bR5hKZl9).f6rOkeW);
                        m9fuUr m9fuur = (m9fuUr) map.get(wrzndvw.f6rOkeW);
                        if (m9fuur == null) {
                            m9fuur = wrzndvw.l844Z;
                        }
                        float[] ETXmI2 = EffectDef_AzTh91e.ETXmI(pKfbhz1, m9fuur, jSgGb7.ezDzCv6.f6rOkeW.f6rOkeW, jSgGb7.ezDzCv6.f6rOkeW.whjgU, jSgGb7.ezDzCv6.whjgU);
                        if (ETXmI2 != null) {
                            BC2Y2x bC2Y2x = new BC2Y2x(jSgGb7.ezDzCv6.f6rOkeW.f6rOkeW, jSgGb7.ezDzCv6.f6rOkeW.whjgU, jSgGb7.ezDzCv6.l844Z);
                            float f = ETXmI2[0];
                            float f2 = bC2Y2x.whjgU;
                            float f3 = bC2Y2x.ul9uLJUM;
                            float f4 = ETXmI2[3];
                            float f5 = bC2Y2x.ezDzCv6;
                            float f6 = bC2Y2x.l844Z;
                            ETXmI = new float[]{(f - f2) / f3, 1.0f - ((f4 - f5) / f6), (ETXmI2[2] - f2) / f3, 1.0f - ((ETXmI2[1] - f5) / f6)};
                        }
                        ETXmI = null;
                    } else {
                        k2Ltq f6rOkeW = wrzndvw.f6rOkeW();
                        if (f6rOkeW.whjgU() > TimelineKeyframeEngine.ezDzCv6 && f6rOkeW.f6rOkeW() > TimelineKeyframeEngine.ezDzCv6) {
                            ETXmI = jSgGb7.ezDzCv6.ETXmI(wrzndvw, map, fArr2);
                        }
                        ETXmI = null;
                    }
                }
                if (nAQmzX == null || (fArr = (float[]) jSgGb7.UgSSdblux.IexGxNR.get(wrzndvw.f6rOkeW)) == null) {
                    return ETXmI;
                }
                float UI_f7 = fArr[0];
                float f8 = nAQmzX.ezDzCv6;
                float Ads_f9 = nAQmzX.l844Z;
                float f10 = (UI_f7 - f8) / Ads_f9;
                float f11 = fArr[c2];
                float f12 = nAQmzX.ul9uLJUM;
                float f13 = nAQmzX.UgSSdblux;
                float f14 = (fArr[c3] - f8) / Ads_f9;
                float f15 = 1.0f - ((fArr[c] - f12) / f13);
                float[] fArr3 = new float[4];
                fArr3[0] = f10;
                fArr3[c] = 1.0f - ((f11 - f12) / f13);
                fArr3[c3] = f14;
                fArr3[c2] = f15;
                if (ETXmI == null) {
                    return fArr3;
                }
                float min = Math.min(ETXmI[0], f10);
                float min2 = Math.min(ETXmI[c], fArr3[c]);
                float max = Math.max(ETXmI[c3], fArr3[c3]);
                float max2 = Math.max(ETXmI[c2], fArr3[c2]);
                float[] fArr4 = new float[4];
                fArr4[0] = min;
                fArr4[c] = min2;
                fArr4[c3] = max;
                fArr4[c2] = max2;
                return fArr4;
            default:
                boolean z2 = this.AAWjF6fH;
                dBb5moj dbb5moj = (dBb5moj) this.QVd7WzeM;
                WorkMgr_xPpWBp xppwbp = dbb5moj.ul9uLJUM;
                String str = (String) this.ETXmI;
                String str2 = (String) this.yzolvGg;
                String str3 = (String) this.LyrUgTu;
                OeH2scV0n oeH2scV0n = (OeH2scV0n) this.wZgCypW;
                umLoksz umloksz = (umLoksz) this.K9OlLG;
                ve0l8Zy8R ve0l8zy8r = (ve0l8Zy8R) obj;
                if (z2) {
                    GLRender_yfKa3Cq9 yfka3cq9 = new GLRender_yfKa3Cq9(8, oeH2scV0n);
                    VI0YGtRVO[] vI0YGtRVOArr = PoseTrack_OftZSR.f6rOkeW;
                    ve0l8zy8r.ETXmI(cSlMYE7u.O6GpiiET, new mVN6m5(str, yfka3cq9));
                    tCoDq tcodq = (tCoDq) ((DataModel_V5wTnZ) xppwbp.HFMOOd6dn).getValue();
                    tCoDq tcodq2 = tCoDq.QVd7WzeM;
                    if (tcodq == tcodq2) {
                        ve0l8zy8r.ETXmI(cSlMYE7u.rj2oTU, new mVN6m5(str2, new GLRender_p0i3W26S(18, dbb5moj, umloksz, dbb5moj)));
                    } else if (xppwbp.UgSSdblux().f6rOkeW.containsKey(tcodq2)) {
                        ve0l8zy8r.ETXmI(cSlMYE7u.rGxYDgGQl, new mVN6m5(str3, new Billing_d7QC5z58(dbb5moj, 14, umloksz)));
                    }
                }
                return RHta768t.f6rOkeW;
        }
    }

    public /* synthetic */ H98cZiR(boolean Ads_z, dBb5moj dbb5moj, String str, String str2, String str3, OeH2scV0n oeH2scV0n, umLoksz umloksz) {
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = dbb5moj;
        this.ETXmI = str;
        this.yzolvGg = str2;
        this.LyrUgTu = str3;
        this.wZgCypW = oeH2scV0n;
        this.K9OlLG = umloksz;
    }
}
