package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class px9QktK implements dLG4I {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ float ETXmI;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ px9QktK(DataModel_aPtHE apthe, float f, DataModel_aPtHE apthe2, float f2) {
        this.ADIKda = 2;
        this.yzolvGg = apthe;
        this.QVd7WzeM = f;
        this.AAWjF6fH = apthe2;
        this.ETXmI = f2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object obj2;
        DataModel_yluye wG8XtF;
        DataModel_yluye yluyeVar;
        switch (this.ADIKda) {
            case 0:
                OutvTNiR outvTNiR = (OutvTNiR) this.yzolvGg;
                String str = (String) this.AAWjF6fH;
                float f = this.QVd7WzeM;
                float f2 = this.ETXmI;
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
                ecfmv.getClass();
                String str2 = outvTNiR.f6rOkeW.f6rOkeW;
                str2.getClass();
                str.getClass();
                Iterator it = ecfmv.ul9uLJUM.kYyJL6z.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj2).f6rOkeW, str2)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj2;
                if (yF7Lw == null || (wG8XtF = Model3D_eCfmV.wG8XtF(f, f2)) == null) {
                    return ecfmv;
                }
                float floatValue = ((Number) wG8XtF.ADIKda).floatValue();
                float floatValue2 = ((Number) wG8XtF.AAWjF6fH).floatValue();
                String DVehOvVpO = FrFCZD.DVehOvVpO(80, FrFCZD.KGq6Kc274(str).toString());
                if (FrFCZD.M2b6zB(DVehOvVpO)) {
                    DVehOvVpO = yF7Lw.whjgU;
                }
                PoseTrack_YF7Lw f6rOkeW = PoseTrack_YF7Lw.f6rOkeW(yF7Lw, null, DVehOvVpO, floatValue, floatValue2, EffectDef_p54LN8d.j8bBm6Bc(yF7Lw.l844Z, floatValue, floatValue2), null, 33);
                if (f6rOkeW.equals(yF7Lw)) {
                    return ecfmv;
                }
                String rj2oTU = EffectDef_vg0.rj2oTU(str2);
                Model3D_eCfmV mGCpGuKJ = ecfmv.mGCpGuKJ(f6rOkeW);
                List<AXn6vn2N> DVehOvVpO2 = mGCpGuKJ.DVehOvVpO(rj2oTU);
                if (!DVehOvVpO2.isEmpty()) {
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(DVehOvVpO2, 10));
                    for (AXn6vn2N aXn6vn2N : DVehOvVpO2) {
                        arrayList.add(AXn6vn2N.f6rOkeW(aXn6vn2N, null, 0L, EffectDef_p54LN8d.j8bBm6Bc(aXn6vn2N.QVd7WzeM, floatValue, floatValue2), null, null, null, 0, null, null, null, null, 2043));
                    }
                    mGCpGuKJ = mGCpGuKJ.krCyMP(rj2oTU, arrayList);
                }
                Model3D_eCfmV ecfmv2 = mGCpGuKJ;
                Map map = ecfmv2.l844Z;
                List list = Model3D_mH4x0fxI.f6rOkeW;
                return Model3D_eCfmV.YjE2wtb2(ecfmv2, 0L, null, H6OWkXZ5h.u7AVZt5(rj2oTU, Float.valueOf(Model3D_mH4x0fxI.pCMOplmOO(ecfmv2.wDcZsq(), ecfmv.whjgU, ecfmv2.tGbU5au(rj2oTU), ecfmv.ezDzCv6, ecfmv.K9OlLG)), map), null, null, null, null, null, null, false, 131055);
            case 1:
                String str3 = (String) this.AAWjF6fH;
                float f3 = this.QVd7WzeM;
                float f4 = this.ETXmI;
                DataModel_TXEfk3 tXEfk3 = (DataModel_TXEfk3) this.yzolvGg;
                Model3D_eCfmV ecfmv3 = (Model3D_eCfmV) obj;
                ecfmv3.getClass();
                str3.getClass();
                DataModel_yluye wG8XtF2 = Model3D_eCfmV.wG8XtF(f3, f4);
                if (wG8XtF2 == null) {
                    yluyeVar = new DataModel_yluye(ecfmv3, "");
                } else {
                    float floatValue3 = ((Number) wG8XtF2.ADIKda).floatValue();
                    float floatValue4 = ((Number) wG8XtF2.AAWjF6fH).floatValue();
                    if (ecfmv3.ul9uLJUM.kYyJL6z.size() >= 64) {
                        yluyeVar = new DataModel_yluye(ecfmv3, "");
                    } else {
                        String nxY6Wnl = ecfmv3.nxY6Wnl();
                        yluyeVar = new DataModel_yluye(ecfmv3.WAs82OgJ(new PoseTrack_YF7Lw(nxY6Wnl, ecfmv3.KGq6Kc274(str3, nxY6Wnl), floatValue3, floatValue4, TimelineKeyframeEngine.ezDzCv6, iSrlW8ZYG.ADIKda)), nxY6Wnl);
                    }
                }
                Model3D_eCfmV ecfmv4 = (Model3D_eCfmV) yluyeVar.ADIKda;
                tXEfk3.ADIKda = ((String) yluyeVar.AAWjF6fH).length() == 0;
                return ecfmv4;
            case 2:
                DataModel_aPtHE apthe = (DataModel_aPtHE) this.yzolvGg;
                float f5 = this.QVd7WzeM;
                DataModel_aPtHE apthe2 = (DataModel_aPtHE) this.AAWjF6fH;
                float f6 = this.ETXmI;
                osrqzj57 osrqzj57Var = (osrqzj57) obj;
                osrqzj57Var.getClass();
                apthe.ADIKda = f5 - osrqzj57Var.whjgU;
                apthe2.ADIKda = f6 - osrqzj57Var.ezDzCv6;
                return osrqzj57.f6rOkeW(osrqzj57Var, 0L, f5, f6, null, 9);
            default:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.yzolvGg;
                MnRVUi mnRVUi = (MnRVUi) this.AAWjF6fH;
                float UI_f7 = this.QVd7WzeM;
                float f8 = this.ETXmI;
                ((RIs4oPKOG) obj).getClass();
                return new Lk9JHt1hY(ModelVideoImportPipeline.JYycKj((TimelineKeyframeEngine.wZgCypW(((Number) bcoboemnl.getValue()).longValue(), f8) - TimelineKeyframeEngine.wZgCypW(mnRVUi.ul9uLJUM, f8)) - r4.JYycKj(UI_f7)) << 32);
        }
    }

    public /* synthetic */ px9QktK(Object obj, Object obj2, float f, float f2, int i) {
        this.ADIKda = i;
        this.yzolvGg = obj;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = f;
        this.ETXmI = f2;
    }

    public /* synthetic */ px9QktK(String str, float f, float f2, DataModel_TXEfk3 tXEfk3) {
        this.ADIKda = 1;
        this.AAWjF6fH = str;
        this.QVd7WzeM = f;
        this.ETXmI = f2;
        this.yzolvGg = tXEfk3;
    }
}
