package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes2.dex */
public final class TbfQgAqzL implements oQdCu {
    public final LinkedHashSet f6rOkeW = new LinkedHashSet();

    public TbfQgAqzL(MediaCodec_y40 y40Var) {
        y40Var.VqSO4Lt("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.oQdCu
    public final Bundle f6rOkeW() {
        Bundle YjE2wtb2 = ModelVideoImportPipeline.YjE2wtb2((DataModel_yluye[]) Arrays.copyOf(new DataModel_yluye[0], 0));
        List ChGta = BVWVeKmIb.ChGta(this.f6rOkeW);
        YjE2wtb2.putStringArrayList("classes_to_restore", ChGta instanceof ArrayList ? (ArrayList) ChGta : new ArrayList<>(ChGta));
        return YjE2wtb2;
    }
}
