package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class VoE4eAkiX implements OeH2scV0n {
    public final /* synthetic */ GLRender_qcMlACWN AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Map ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ float[] LyrUgTu;
    public final /* synthetic */ GLRender_Ua1erJ78 QVd7WzeM;
    public final /* synthetic */ List VqSO4Lt;
    public final /* synthetic */ Map qLct9R1Ik;
    public final /* synthetic */ Map rGxYDgGQl;
    public final /* synthetic */ Map rj2oTU;
    public final /* synthetic */ long wZgCypW;
    public final /* synthetic */ wrznDVW yzolvGg;

    public /* synthetic */ VoE4eAkiX(GLRender_qcMlACWN qcmlacwn, GLRender_Ua1erJ78 ua1erJ78, Map map, wrznDVW wrzndvw, float[] fArr, long j, long j2, List list, Map map2, Map map3, Map map4) {
        this.AAWjF6fH = qcmlacwn;
        this.QVd7WzeM = ua1erJ78;
        this.ETXmI = map;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = fArr;
        this.wZgCypW = j;
        this.K9OlLG = j2;
        this.VqSO4Lt = list;
        this.qLct9R1Ik = map2;
        this.rj2oTU = map3;
        this.rGxYDgGQl = map4;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                GLRender_qcMlACWN qcmlacwn = this.AAWjF6fH;
                GLRender_Ua1erJ78 ua1erJ78 = this.QVd7WzeM;
                ua1erJ78.f6rOkeW(new VoE4eAkiX(qcmlacwn, ua1erJ78, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl), true);
                break;
            default:
                GLRender_Ua1erJ78 ua1erJ782 = this.QVd7WzeM;
                int i2 = ua1erJ782.AAWjF6fH;
                GLRender_qcMlACWN qcmlacwn2 = this.AAWjF6fH;
                xuhRWx0Hg xuhrwx0hg = qcmlacwn2.ezDzCv6;
                xuhrwx0hg.UgSSdblux = i2;
                xuhrwx0hg.HFMOOd6dn = ua1erJ782.QVd7WzeM;
                xuhrwx0hg.u7AVZt5 = ua1erJ782.yzolvGg;
                wrznDVW wrzndvw = this.yzolvGg;
                String str = wrzndvw.f6rOkeW;
                Map map = this.ETXmI;
                DSuqhX dSuqhX = (DSuqhX) map.get(str);
                if (dSuqhX == null) {
                    dSuqhX = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
                }
                Map rinpGNjq6 = P70L5.rinpGNjq6(map, new DataModel_yluye(str, DSuqhX.f6rOkeW(dSuqhX, 2)));
                GLRender_lntaN lntan = qcmlacwn2.qLct9R1Ik;
                float[] fArr = this.LyrUgTu;
                long j = this.wZgCypW;
                long j2 = this.K9OlLG;
                List list = this.VqSO4Lt;
                Map map2 = this.qLct9R1Ik;
                Map map3 = this.rj2oTU;
                Map map4 = this.rGxYDgGQl;
                lntan.BeCsUfuE(fArr, j, j2, list, map2, map3, rinpGNjq6, map4);
                GLRender_qcMlACWN.K9OlLG(qcmlacwn2, wrzndvw, fArr, j, j2, list, map2, map3, rinpGNjq6, map4);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ VoE4eAkiX(GLRender_Ua1erJ78 ua1erJ78, GLRender_qcMlACWN qcmlacwn, Map map, wrznDVW wrzndvw, float[] fArr, long j, long j2, List list, Map map2, Map map3, Map map4) {
        this.QVd7WzeM = ua1erJ78;
        this.AAWjF6fH = qcmlacwn;
        this.ETXmI = map;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = fArr;
        this.wZgCypW = j;
        this.K9OlLG = j2;
        this.VqSO4Lt = list;
        this.qLct9R1Ik = map2;
        this.rj2oTU = map3;
        this.rGxYDgGQl = map4;
    }
}
