package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class nBiOh implements dLG4I {
    public final /* synthetic */ DataModel_yluye AAWjF6fH;
    public final /* synthetic */ List ADIKda;
    public final /* synthetic */ DataModel_yluye ETXmI;
    public final /* synthetic */ k2Ltq K9OlLG;
    public final /* synthetic */ ObpsH LyrUgTu;
    public final /* synthetic */ XsWV7 O6GpiiET;
    public final /* synthetic */ GLRender_lntaN QVd7WzeM;
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ float[] qLct9R1Ik;
    public final /* synthetic */ int rGxYDgGQl;
    public final /* synthetic */ int rj2oTU;
    public final /* synthetic */ Xke4AdRM wZgCypW;
    public final /* synthetic */ FvZMtrYmJ yzolvGg;

    public /* synthetic */ nBiOh(List list, DataModel_yluye yluyeVar, GLRender_lntaN lntan, DataModel_yluye yluyeVar2, FvZMtrYmJ fvZMtrYmJ, ObpsH obpsH, Xke4AdRM xke4AdRM, k2Ltq k2ltq, int i, float[] fArr, int i2, int i3, XsWV7 xsWV7) {
        this.ADIKda = list;
        this.AAWjF6fH = yluyeVar;
        this.QVd7WzeM = lntan;
        this.ETXmI = yluyeVar2;
        this.yzolvGg = fvZMtrYmJ;
        this.LyrUgTu = obpsH;
        this.wZgCypW = xke4AdRM;
        this.K9OlLG = k2ltq;
        this.VqSO4Lt = i;
        this.qLct9R1Ik = fArr;
        this.rj2oTU = i2;
        this.rGxYDgGQl = i3;
        this.O6GpiiET = xsWV7;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        ixiNe ixine;
        sh4FyS1D sh4fys1d = (sh4FyS1D) this.ADIKda.get(((Integer) obj).intValue());
        DataModel_yluye yluyeVar = this.AAWjF6fH;
        GLRender_lntaN lntan = this.QVd7WzeM;
        if (yluyeVar != null) {
            ixiNe ixine2 = ixiNe.ADIKda;
            ixine = EffectDef_merbN6e.jFnKp((ixiNe) yluyeVar.ADIKda, (ixiNe) yluyeVar.AAWjF6fH, sh4fys1d.whjgU);
        } else {
            ixine = lntan.ezDzCv6.whjgU;
        }
        ixiNe ixine3 = ixine;
        DataModel_yluye yluyeVar2 = this.ETXmI;
        FvZMtrYmJ fvZMtrYmJ = this.yzolvGg;
        m9fuUr f6rOkeW = yluyeVar2 != null ? m9fuUr.f6rOkeW(PoseTrack_fr1.wZgCypW((m9fuUr) yluyeVar2.ADIKda, (m9fuUr) yluyeVar2.AAWjF6fH, sh4fys1d.whjgU), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, fvZMtrYmJ.ETXmI.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 2015) : fvZMtrYmJ.ETXmI;
        float f = sh4fys1d.f6rOkeW;
        ObpsH obpsH = this.LyrUgTu;
        return Boolean.valueOf(GLRender_lntaN.wZgCypW(lntan, this.O6GpiiET, obpsH, GLRender_lntaN.K9OlLG(lntan, obpsH, this.wZgCypW, fvZMtrYmJ, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, this.rj2oTU, this.rGxYDgGQl, f, ixine3, f6rOkeW, true)));
    }
}
