package defpackage;

import android.os.Bundle;
import java.util.Map;

/* loaded from: classes.dex */
public final class GGOyJa implements DPe15PS, bjqj4mf {
    public final v01 AAWjF6fH;
    public final /* synthetic */ y3WcCjnEh ADIKda;
    public final MediaCodec_y40 ETXmI;
    public final jS1gP9Y QVd7WzeM;

    public GGOyJa(y3WcCjnEh y3wccjneh) {
        this.ADIKda = y3wccjneh;
        v01 v01Var = new v01(new UI_FuAjQFs3g(this, new GLRender_N2FX9(24, this)));
        this.AAWjF6fH = v01Var;
        this.QVd7WzeM = new jS1gP9Y(this, false);
        this.ETXmI = (MediaCodec_y40) v01Var.QVd7WzeM;
        Object l844Z = y3wccjneh.l844Z("androidx.savedstate.SavedStateRegistry");
        v01Var.UgSSdblux(l844Z instanceof Bundle ? (Bundle) l844Z : null);
        y3wccjneh.f6rOkeW(new GLRender_N2FX9(23, this), "androidx.savedstate.SavedStateRegistry");
    }

    @Override // defpackage.fQrfCTWK
    public final jS1gP9Y HFMOOd6dn() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.bjqj4mf
    public final MediaCodec_y40 UgSSdblux() {
        return this.ETXmI;
    }

    @Override // defpackage.DPe15PS
    public final boolean ezDzCv6(Object obj) {
        return this.ADIKda.ezDzCv6(obj);
    }

    @Override // defpackage.DPe15PS
    public final lo4IEC f6rOkeW(OeH2scV0n oeH2scV0n, String str) {
        return this.ADIKda.f6rOkeW(oeH2scV0n, str);
    }

    @Override // defpackage.DPe15PS
    public final Object l844Z(String str) {
        return this.ADIKda.l844Z(str);
    }

    @Override // defpackage.DPe15PS
    public final Map ul9uLJUM() {
        return this.ADIKda.ul9uLJUM();
    }
}
