package defpackage;

import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class xSpp1 implements OeH2scV0n {
    public final /* synthetic */ List AAWjF6fH;
    public final /* synthetic */ GLRender_JSgGb7 ADIKda;
    public final /* synthetic */ Map ETXmI;
    public final /* synthetic */ long K9OlLG;
    public final /* synthetic */ Map LyrUgTu;
    public final /* synthetic */ List QVd7WzeM;
    public final /* synthetic */ long VqSO4Lt;
    public final /* synthetic */ float[] qLct9R1Ik;
    public final /* synthetic */ int rGxYDgGQl;
    public final /* synthetic */ long rj2oTU;
    public final /* synthetic */ Map wZgCypW;
    public final /* synthetic */ Map yzolvGg;

    public /* synthetic */ xSpp1(GLRender_JSgGb7 jSgGb7, List list, List list2, Map map, Map map2, Map map3, Map map4, long j, long j2, float[] fArr, long j3, int i) {
        this.ADIKda = jSgGb7;
        this.AAWjF6fH = list;
        this.QVd7WzeM = list2;
        this.ETXmI = map;
        this.yzolvGg = map2;
        this.LyrUgTu = map3;
        this.wZgCypW = map4;
        this.K9OlLG = j;
        this.VqSO4Lt = j2;
        this.qLct9R1Ik = fArr;
        this.rj2oTU = j3;
        this.rGxYDgGQl = i;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        GLRender_JSgGb7 jSgGb7 = this.ADIKda;
        xuhRWx0Hg xuhrwx0hg = jSgGb7.ezDzCv6;
        o4BJX o4bjx = xuhrwx0hg.efpUr;
        xuhrwx0hg.efpUr = null;
        for (wrznDVW wrzndvw : this.AAWjF6fH) {
            boolean ETXmI = EffectDef_s4NUsDJA4.ETXmI(wrzndvw);
            Map map = this.ETXmI;
            long j = this.K9OlLG;
            if (ETXmI) {
                jSgGb7.A05T2PMh(j, this.VqSO4Lt, wrzndvw, this.QVd7WzeM, map, this.yzolvGg, this.LyrUgTu, this.wZgCypW);
            } else {
                jSgGb7.w1oFEcp8(this.rGxYDgGQl, j, this.rj2oTU, wrzndvw, null, null, map, this.qLct9R1Ik);
            }
        }
        xuhrwx0hg.efpUr = o4bjx;
        return RHta768t.f6rOkeW;
    }
}
