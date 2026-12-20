package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_PV9qpeZ0A extends igZqu implements dLG4I {
    public final /* synthetic */ bcOBOeMNL VqSO4Lt;
    public final /* synthetic */ int qLct9R1Ik;
    public final /* synthetic */ int rGxYDgGQl;
    public final /* synthetic */ dLG4I rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_PV9qpeZ0A(bcOBOeMNL bcoboemnl, int i, dLG4I dlg4i, int i2) {
        super(1, EffectDef_VVuLd.class, "set", "ExpressionBuilderPanel$lambda$64$lambda$42$set(Landroidx/compose/runtime/MutableState;ILkotlin/jvm/functions/Function1;ILcom/angkin/keyflow/engine/expression/builder/BuilderCard;)V", 0);
        this.VqSO4Lt = bcoboemnl;
        this.qLct9R1Ik = i;
        this.rj2oTU = dlg4i;
        this.rGxYDgGQl = i2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        E4sIsMJ e4sIsMJ = (E4sIsMJ) obj;
        e4sIsMJ.getClass();
        bcOBOeMNL bcoboemnl = this.VqSO4Lt;
        ArrayList Dvw0y = BVWVeKmIb.Dvw0y((List) bcoboemnl.getValue());
        Dvw0y.set(this.qLct9R1Ik, e4sIsMJ);
        EffectDef_s4.wZgCypW(this.rj2oTU, this.rGxYDgGQl, bcoboemnl, Dvw0y);
        return RHta768t.f6rOkeW;
    }
}
