package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes.dex */
public final class sq8ba1kvs implements oQdCu {
    public Bundle ezDzCv6;
    public final MediaCodec_y40 f6rOkeW;
    public final xTCUf4aI ul9uLJUM;
    public boolean whjgU;

    public sq8ba1kvs(MediaCodec_y40 y40Var, UI_tFO73nW tfo73nw) {
        y40Var.getClass();
        this.f6rOkeW = y40Var;
        this.ul9uLJUM = new xTCUf4aI(new wIsBA(tfo73nw, 1));
    }

    @Override // defpackage.oQdCu
    public final Bundle f6rOkeW() {
        Bundle YjE2wtb2 = ModelVideoImportPipeline.YjE2wtb2((DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[0], 0));
        Bundle bundle = this.ezDzCv6;
        if (bundle != null) {
            YjE2wtb2.putAll(bundle);
        }
        for (Map.Entry entry : ((WvPry0eCj) this.ul9uLJUM.getValue()).whjgU.entrySet()) {
            String str = (String) entry.getKey();
            Bundle f6rOkeW = ((yodcED4m3) ((uD7Bdup3) entry.getValue()).f6rOkeW.LyrUgTu).f6rOkeW();
            if (!f6rOkeW.isEmpty()) {
                str.getClass();
                YjE2wtb2.putBundle(str, f6rOkeW);
            }
        }
        this.whjgU = false;
        return YjE2wtb2;
    }

    public final void whjgU() {
        if (this.whjgU) {
            return;
        }
        Bundle pCMOplmOO = this.f6rOkeW.pCMOplmOO("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle YjE2wtb2 = ModelVideoImportPipeline.YjE2wtb2((DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[0], 0));
        Bundle bundle = this.ezDzCv6;
        if (bundle != null) {
            YjE2wtb2.putAll(bundle);
        }
        if (pCMOplmOO != null) {
            YjE2wtb2.putAll(pCMOplmOO);
        }
        this.ezDzCv6 = YjE2wtb2;
        this.whjgU = true;
    }
}
