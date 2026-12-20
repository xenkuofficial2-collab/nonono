package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class UI_XvJm1Q0P implements umLoksz {
    public final cpHdmv AAWjF6fH;
    public final View ADIKda;
    public final AtomicReference ETXmI = new AtomicReference(null);
    public final umLoksz QVd7WzeM;

    public UI_XvJm1Q0P(View view, cpHdmv cphdmv, umLoksz umloksz) {
        this.ADIKda = view;
        this.AAWjF6fH = cphdmv;
        this.QVd7WzeM = umloksz;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW(UI_oObl24 oobl24, ZoQjxgQI zoQjxgQI) {
        cWyx62 cwyx62;
        int i;
        if (zoQjxgQI instanceof cWyx62) {
            cwyx62 = (cWyx62) zoQjxgQI;
            int i2 = cwyx62.QVd7WzeM;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cwyx62.QVd7WzeM = i2 - Integer.MIN_VALUE;
                Object obj = cwyx62.ADIKda;
                i = cwyx62.QVd7WzeM;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    PoseTrack_SFHymAY sFHymAY = new PoseTrack_SFHymAY(oobl24, 2, this);
                    Skjdi skjdi = null;
                    YxwFqnhGZ yxwFqnhGZ = new YxwFqnhGZ(this, skjdi, 4);
                    cwyx62.QVd7WzeM = 1;
                    if (EffectDef_VVuLd.AAWjF6fH(new S0zrp61M(sFHymAY, this.ETXmI, yxwFqnhGZ, skjdi, 20), cwyx62) == cHVQD.ADIKda) {
                        return;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Analytics_xd5R7wH.AAWjF6fH();
            }
        }
        cwyx62 = new cWyx62(this, zoQjxgQI);
        Object obj2 = cwyx62.ADIKda;
        i = cwyx62.QVd7WzeM;
        if (i != 0) {
        }
        Analytics_xd5R7wH.AAWjF6fH();
    }

    @Override // defpackage.umLoksz
    public final URTwCe9Pt wZgCypW() {
        return this.QVd7WzeM.wZgCypW();
    }
}
