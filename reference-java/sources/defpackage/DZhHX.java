package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final /* synthetic */ class DZhHX implements dLG4I {
    public final /* synthetic */ GLRender_q04aYW AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ ArrayList QVd7WzeM;

    public /* synthetic */ DZhHX(GLRender_q04aYW q04ayw, ArrayList arrayList, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = q04ayw;
        this.QVd7WzeM = arrayList;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        ArrayList arrayList = this.QVd7WzeM;
        GLRender_q04aYW q04ayw = this.AAWjF6fH;
        OeH2scV0n oeH2scV0n = (OeH2scV0n) obj;
        switch (i) {
            case 0:
                oeH2scV0n.getClass();
                Graphics_k91.RJNeFuOXC(q04ayw.HyZdy, BVWVeKmIb.tDwmhV29(arrayList, 5), 1, new GLRender_yfKa3Cq9(9, oeH2scV0n));
                break;
            default:
                oeH2scV0n.getClass();
                Graphics_k91.RJNeFuOXC(q04ayw.HyZdy, BVWVeKmIb.tDwmhV29(arrayList, 5), 1, new GLRender_yfKa3Cq9(10, oeH2scV0n));
                break;
        }
        return rHta768t;
    }
}
