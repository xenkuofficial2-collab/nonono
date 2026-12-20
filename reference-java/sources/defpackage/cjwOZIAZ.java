package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class cjwOZIAZ extends igZqu implements OeH2scV0n {
    public final /* synthetic */ aM3NVof VqSO4Lt;
    public final /* synthetic */ GLRender_OJUnVTXYQ qLct9R1Ik;
    public final /* synthetic */ ArrayList rGxYDgGQl;
    public final /* synthetic */ float rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public cjwOZIAZ(aM3NVof am3nvof, GLRender_OJUnVTXYQ oJUnVTXYQ, float f, ArrayList arrayList) {
        super(0, EffectDef_VVuLd.class, "freeView", "SceneEditLayer_S34taXM$freeView(Lcom/angkin/keyflow/ui/screens/editor/scene/SceneEditCanvas;Lcom/angkin/keyflow/ui/screens/editor/scene/SceneEditScene;FLjava/util/List;)Lcom/angkin/keyflow/ui/screens/editor/scene/SceneEditView;", 0);
        this.VqSO4Lt = am3nvof;
        this.qLct9R1Ik = oJUnVTXYQ;
        this.rj2oTU = f;
        this.rGxYDgGQl = arrayList;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        f7o8vsdkC f7o8vsdkc = this.VqSO4Lt.whjgU;
        if (f7o8vsdkc != null) {
            return f7o8vsdkc;
        }
        GLRender_OJUnVTXYQ oJUnVTXYQ = this.qLct9R1Ik;
        ixiNe ixine = (ixiNe) oJUnVTXYQ.LyrUgTu;
        ArrayList arrayList = this.rGxYDgGQl;
        float f = this.rj2oTU;
        return PoseTrack_uoUWWh.AAWjF6fH(f, PoseTrack_m6rBuRHqC.HFMOOd6dn(arrayList, f, oJUnVTXYQ), ixine);
    }
}
