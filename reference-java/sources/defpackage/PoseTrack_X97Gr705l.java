package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Map;

/* loaded from: classes.dex */
public final class PoseTrack_X97Gr705l implements PointerInputEventHandler {
    public final /* synthetic */ Object HFMOOd6dn;
    public final /* synthetic */ Object UgSSdblux;
    public final /* synthetic */ bcOBOeMNL ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object l844Z;
    public final /* synthetic */ bcOBOeMNL ul9uLJUM;
    public final /* synthetic */ float whjgU;

    public PoseTrack_X97Gr705l(bcOBOeMNL bcoboemnl, float f, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4, bcOBOeMNL bcoboemnl5) {
        this.f6rOkeW = 0;
        this.ezDzCv6 = bcoboemnl;
        this.whjgU = f;
        this.ul9uLJUM = bcoboemnl2;
        this.l844Z = bcoboemnl3;
        this.UgSSdblux = bcoboemnl4;
        this.HFMOOd6dn = bcoboemnl5;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        Object obj = this.HFMOOd6dn;
        Object obj2 = this.UgSSdblux;
        Object obj3 = this.l844Z;
        switch (i) {
            case 0:
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                float f6rOkeW = (((int) (((PoseTrack_QktTpJUK) xNqlM46).lfEweIeJ >> 32)) / 2.0f) - (qktTpJUK.f6rOkeW() * 14.0f);
                long j = qktTpJUK.lfEweIeJ;
                Object j8bBm6Bc = EffectDef_a21.j8bBm6Bc(xNqlM46, new kW45Td1(this.ezDzCv6, this.whjgU, (Float.floatToRawIntBits(((int) (j >> 32)) / 2.0f) << 32) | (Float.floatToRawIntBits(((int) (j & 4294967295L)) / 2.0f) & 4294967295L), f6rOkeW, this.ul9uLJUM, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, (bcOBOeMNL) obj, null), skjdi);
                return j8bBm6Bc == chvqd ? j8bBm6Bc : rHta768t;
            case 1:
                Object j8bBm6Bc2 = EffectDef_a21.j8bBm6Bc(xNqlM46, new aWrdMSIP4((tVNqZI) obj3, (PoseTrack_gUo9vfan) obj2, this.whjgU, (umLoksz) obj, this.ezDzCv6, this.ul9uLJUM, null), skjdi);
                return j8bBm6Bc2 == chvqd ? j8bBm6Bc2 : rHta768t;
            default:
                Object j8bBm6Bc3 = EffectDef_a21.j8bBm6Bc(xNqlM46, new JI0F4OB1G((wipCQj) obj3, (PoseTrack_gUo9vfan) obj2, this.whjgU, (Map) obj, this.ezDzCv6, this.ul9uLJUM, null), skjdi);
                return j8bBm6Bc3 == chvqd ? j8bBm6Bc3 : rHta768t;
        }
    }

    public /* synthetic */ PoseTrack_X97Gr705l(Object obj, PoseTrack_gUo9vfan guo9vfan, float f, Object obj2, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, int i) {
        this.f6rOkeW = i;
        this.l844Z = obj;
        this.UgSSdblux = guo9vfan;
        this.whjgU = f;
        this.HFMOOd6dn = obj2;
        this.ezDzCv6 = bcoboemnl;
        this.ul9uLJUM = bcoboemnl2;
    }
}
