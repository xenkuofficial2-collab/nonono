package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class oqSJ1UyFc implements OeH2scV0n {
    public final /* synthetic */ GLRender_qcMlACWN AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final /* synthetic */ Map ETXmI;
    public final /* synthetic */ float[] K9OlLG;
    public final /* synthetic */ MmdAG0h6 LyrUgTu;
    public final /* synthetic */ GLRender_Ua1erJ78 QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ long qLct9R1Ik;
    public final /* synthetic */ Map rj2oTU;
    public final /* synthetic */ List wZgCypW;
    public final /* synthetic */ wrznDVW yzolvGg;

    public /* synthetic */ oqSJ1UyFc(GLRender_qcMlACWN qcmlacwn, GLRender_Ua1erJ78 ua1erJ78, Map map, wrznDVW wrzndvw, MmdAG0h6 mmdAG0h6, List list, float[] fArr, long j, long j2, Map map2) {
        this.AAWjF6fH = qcmlacwn;
        this.QVd7WzeM = ua1erJ78;
        this.ETXmI = map;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = mmdAG0h6;
        this.wZgCypW = list;
        this.K9OlLG = fArr;
        this.VqSO4Lt = j;
        this.qLct9R1Ik = j2;
        this.rj2oTU = map2;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Map map;
        RHta768t rHta768t;
        xuhRWx0Hg xuhrwx0hg;
        int i = this.ADIKda;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                GLRender_qcMlACWN qcmlacwn = this.AAWjF6fH;
                GLRender_Ua1erJ78 ua1erJ78 = this.QVd7WzeM;
                ua1erJ78.f6rOkeW(new oqSJ1UyFc(qcmlacwn, ua1erJ78, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU), true);
                return rHta768t2;
            default:
                MmdAG0h6 mmdAG0h6 = this.LyrUgTu;
                List list = this.wZgCypW;
                float[] fArr = this.K9OlLG;
                long j = this.VqSO4Lt;
                long j2 = this.qLct9R1Ik;
                Map map2 = this.rj2oTU;
                GLRender_Ua1erJ78 ua1erJ782 = this.QVd7WzeM;
                int i2 = ua1erJ782.AAWjF6fH;
                GLRender_qcMlACWN qcmlacwn2 = this.AAWjF6fH;
                xuhRWx0Hg xuhrwx0hg2 = qcmlacwn2.ezDzCv6;
                xuhrwx0hg2.UgSSdblux = i2;
                xuhrwx0hg2.HFMOOd6dn = ua1erJ782.QVd7WzeM;
                xuhrwx0hg2.u7AVZt5 = ua1erJ782.yzolvGg;
                wrznDVW wrzndvw = this.yzolvGg;
                String str = wrzndvw.f6rOkeW;
                Map map3 = this.ETXmI;
                DSuqhX dSuqhX = (DSuqhX) map3.get(str);
                if (dSuqhX == null) {
                    map = map3;
                    rHta768t = rHta768t2;
                    dSuqhX = new DSuqhX(1.0f, TimelineKeyframeEngine.ezDzCv6, 0, 0);
                } else {
                    map = map3;
                    rHta768t = rHta768t2;
                }
                DSuqhX f6rOkeW = DSuqhX.f6rOkeW(dSuqhX, 2);
                xuhrwx0hg2.jaf6vzc1U++;
                try {
                    Map rinpGNjq6 = P70L5.rinpGNjq6(mmdAG0h6.ezDzCv6, new DataModel_yluye(str, list));
                    xuhrwx0hg = xuhrwx0hg2;
                    Map map4 = map;
                    try {
                        qcmlacwn2.qLct9R1Ik.BeCsUfuE(fArr, j, j2, mmdAG0h6.f6rOkeW, mmdAG0h6.whjgU, map2, map4, rinpGNjq6);
                        GLRender_qcMlACWN.K9OlLG(qcmlacwn2, wrzndvw, fArr, j, j2, mmdAG0h6.f6rOkeW, mmdAG0h6.whjgU, map2, P70L5.rinpGNjq6(map4, new DataModel_yluye(str, f6rOkeW)), rinpGNjq6);
                        xuhrwx0hg.jaf6vzc1U--;
                        return rHta768t;
                    } catch (Throwable th) {
                        th = th;
                        xuhrwx0hg.jaf6vzc1U--;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    xuhrwx0hg = xuhrwx0hg2;
                }
        }
    }

    public /* synthetic */ oqSJ1UyFc(GLRender_Ua1erJ78 ua1erJ78, GLRender_qcMlACWN qcmlacwn, Map map, wrznDVW wrzndvw, MmdAG0h6 mmdAG0h6, List list, float[] fArr, long j, long j2, Map map2) {
        this.QVd7WzeM = ua1erJ78;
        this.AAWjF6fH = qcmlacwn;
        this.ETXmI = map;
        this.yzolvGg = wrzndvw;
        this.LyrUgTu = mmdAG0h6;
        this.wZgCypW = list;
        this.K9OlLG = fArr;
        this.VqSO4Lt = j;
        this.qLct9R1Ik = j2;
        this.rj2oTU = map2;
    }
}
