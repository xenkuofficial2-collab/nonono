package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_ZxLEdimD implements PointerInputEventHandler {
    public final /* synthetic */ Object UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object l844Z;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ bcOBOeMNL whjgU;

    public /* synthetic */ PoseTrack_ZxLEdimD(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, Object obj, Object obj2, Object obj3, int i) {
        this.f6rOkeW = i;
        this.whjgU = bcoboemnl;
        this.ezDzCv6 = bcoboemnl2;
        this.ul9uLJUM = obj;
        this.l844Z = obj2;
        this.UgSSdblux = obj3;
    }

    public static final long f6rOkeW(XNqlM46 xNqlM46, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, int i) {
        DataModel_yluye yluyeVar = (DataModel_yluye) ((List) bcoboemnl.getValue()).get(i);
        return ModelVideoImportPipeline.CaRhJh1(((DzgBfVgY) yluyeVar.ADIKda).ETXmI(((Number) bcoboemnl2.getValue()).longValue()), ((DzgBfVgY) yluyeVar.AAWjF6fH).ETXmI(((Number) bcoboemnl2.getValue()).longValue()), (int) (((YycEtMW9G) bcoboemnl3.getValue()).f6rOkeW >> 32), (int) (((YycEtMW9G) bcoboemnl3.getValue()).f6rOkeW & 4294967295L), ((PoseTrack_QktTpJUK) xNqlM46).f6rOkeW() * 6.0f);
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.UgSSdblux;
        Object obj2 = this.l844Z;
        Object obj3 = this.ul9uLJUM;
        switch (i) {
            case 0:
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                this.whjgU.setValue(new dHReQ((int) (((PoseTrack_QktTpJUK) xNqlM46).lfEweIeJ >> 32), (int) (qktTpJUK.lfEweIeJ & 4294967295L)));
                Object SVzd8 = qktTpJUK.SVzd8(new zxTAO(this.ezDzCv6, (dLG4I) obj3, (Graphics_d1CbL) obj2, (QgeyWli) obj, this.whjgU, null), skjdi);
                return SVzd8 == chvqd ? SVzd8 : rHta768t;
            default:
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new wKVyx(this.whjgU, xNqlM46, this.ezDzCv6, (bcOBOeMNL) obj3, (DataModel_rDGEZzxE) obj2, (bcOBOeMNL) obj, null), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
        }
    }
}
