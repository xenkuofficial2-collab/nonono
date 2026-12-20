package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class trZQqfuuO implements HZG6iE9 {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object LyrUgTu;
    public final /* synthetic */ float QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    public /* synthetic */ trZQqfuuO(wrznDVW wrzndvw, GLRender_JSgGb7 jSgGb7, float f, float f2, float[] fArr) {
        this.ETXmI = wrzndvw;
        this.yzolvGg = jSgGb7;
        this.AAWjF6fH = f;
        this.QVd7WzeM = f2;
        this.LyrUgTu = fArr;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        switch (this.ADIKda) {
            case 0:
                wrznDVW wrzndvw = (wrznDVW) this.ETXmI;
                GLRender_JSgGb7 jSgGb7 = (GLRender_JSgGb7) this.yzolvGg;
                float f = this.AAWjF6fH;
                float f2 = this.QVd7WzeM;
                float[] fArr = (float[]) this.LyrUgTu;
                m9fuUr m9fuur = (m9fuUr) obj;
                ixiNe ixine = (ixiNe) obj2;
                m9fuur.getClass();
                ixine.getClass();
                if (!wrzndvw.ETXmI) {
                    return Graphics_yhKfRoIU.bZnQgG(fArr, m9fuur, f, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f2);
                }
                return Graphics_yhKfRoIU.krCyMP(jSgGb7.ezDzCv6.LjzdkTaiR(jSgGb7.ezDzCv6.f6rOkeW, ixine), m9fuur, f, f2, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, f2);
            default:
                hykPaUvU hykpauvu = (hykPaUvU) this.ETXmI;
                String str = (String) this.yzolvGg;
                List list = (List) this.LyrUgTu;
                float f3 = this.AAWjF6fH;
                float f4 = this.QVd7WzeM;
                int intValue = ((Integer) obj).intValue();
                long longValue = ((Long) obj2).longValue();
                List UgSSdblux = hykpauvu.UgSSdblux(str, (String) list.get(intValue));
                if (intValue != 0) {
                    f3 = f4;
                }
                return Float.valueOf(EffectDef_p54LN8d.j8bBm6Bc(DepthMeshTextureRenderer.lfEweIeJ(UgSSdblux, longValue, f3), -1.0E7f, 1.0E7f));
        }
    }

    public /* synthetic */ trZQqfuuO(hykPaUvU hykpauvu, String str, List list, float f, float f2) {
        this.ETXmI = hykpauvu;
        this.yzolvGg = str;
        this.LyrUgTu = list;
        this.AAWjF6fH = f;
        this.QVd7WzeM = f2;
    }
}
