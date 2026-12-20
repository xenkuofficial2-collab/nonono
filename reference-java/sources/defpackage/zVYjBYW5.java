package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class zVYjBYW5 extends igZqu implements HZG6iE9 {
    public final /* synthetic */ aM3NVof VqSO4Lt;
    public final /* synthetic */ float qLct9R1Ik;
    public final /* synthetic */ GLRender_OJUnVTXYQ rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zVYjBYW5(aM3NVof am3nvof, float f, GLRender_OJUnVTXYQ oJUnVTXYQ) {
        super(2, EffectDef_VVuLd.class, "planeBasis", "SceneEditLayer_S34taXM$planeBasis(Lcom/angkin/keyflow/ui/screens/editor/scene/SceneEditCanvas;FLcom/angkin/keyflow/ui/screens/editor/scene/SceneEditScene;Lcom/angkin/keyflow/ui/screens/editor/scene/SceneGizmoNow;Lcom/angkin/keyflow/ui/screens/editor/scene/SceneEditProjector;)Lkotlin/Triple;", 0);
        this.VqSO4Lt = am3nvof;
        this.qLct9R1Ik = f;
        this.rj2oTU = oJUnVTXYQ;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        dkcVCxAD dkcvcxad = (dkcVCxAD) obj;
        b8EGQqp b8egqqp = (b8EGQqp) obj2;
        dkcvcxad.getClass();
        p8Co9j p8co9j = dkcvcxad.whjgU.ezDzCv6;
        b8egqqp.getClass();
        ixiNe ixine = (ixiNe) this.rj2oTU.LyrUgTu;
        f7o8vsdkC f7o8vsdkc = this.VqSO4Lt.whjgU;
        if (f7o8vsdkc != null) {
            float ezDzCv6 = p8co9j.ul9uLJUM(f7o8vsdkc.ezDzCv6()).ezDzCv6();
            double radians = Math.toRadians(f7o8vsdkc.ul9uLJUM);
            return new DataModel_ghIqyIBc(new p8Co9j((float) Math.cos(radians), TimelineKeyframeEngine.ezDzCv6, (float) (-Math.sin(radians))), f7o8vsdkc.l844Z(), Float.valueOf(f7o8vsdkC.UgSSdblux(ezDzCv6, this.qLct9R1Ik, b8egqqp.whjgU)));
        }
        float[] OOSfM96gc = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, 1.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6);
        p8Co9j p8co9j2 = new p8Co9j(OOSfM96gc[0], OOSfM96gc[1], OOSfM96gc[2]);
        float[] OOSfM96gc2 = Graphics_yhKfRoIU.OOSfM96gc(ixine.ul9uLJUM, ixine.l844Z, ixine.UgSSdblux, TimelineKeyframeEngine.ezDzCv6, -1.0f, TimelineKeyframeEngine.ezDzCv6);
        p8Co9j p8co9j3 = new p8Co9j(OOSfM96gc2[0], OOSfM96gc2[1], OOSfM96gc2[2]);
        GXIrryl0 whjgU = b8egqqp.whjgU(p8co9j);
        if (whjgU == null) {
            return null;
        }
        long j = whjgU.f6rOkeW;
        GXIrryl0 whjgU2 = b8egqqp.whjgU(p8co9j.UgSSdblux(p8co9j2.HFMOOd6dn(100.0f)));
        if (whjgU2 == null) {
            return null;
        }
        float l844Z = GXIrryl0.l844Z(GXIrryl0.HFMOOd6dn(whjgU2.f6rOkeW, j));
        if (l844Z < 0.001f) {
            return null;
        }
        return new DataModel_ghIqyIBc(p8co9j2, p8co9j3, Float.valueOf(100.0f / l844Z));
    }
}
