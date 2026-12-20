package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* loaded from: classes2.dex */
public final class YKige implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final pu whjgU;

    public /* synthetic */ YKige(pu puVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = puVar;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        pu puVar = this.whjgU;
        switch (i) {
            case 0:
                return new vbdRqQ9rg(puVar.f6rOkeW());
            case 1:
                return new fl(puVar.f6rOkeW());
            case 2:
                ApplicationInfo applicationInfo = puVar.f6rOkeW().getApplicationInfo();
                Graphics_ucfY3hUbt.lfEweIeJ(applicationInfo);
                return applicationInfo;
            case 3:
                Context f6rOkeW = puVar.f6rOkeW();
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HJSUd)).booleanValue()) {
                    return pj0.AAWjF6fH(f6rOkeW);
                }
                return null;
            case 4:
                return new pt0(puVar.f6rOkeW(), h32.YjE2wtb2.rGxYDgGQl.l844Z());
            case 5:
                return UI_un0.j8bBm6Bc(puVar.f6rOkeW());
            case 6:
                return new hb0(puVar.f6rOkeW());
            case 7:
                return new cc0(puVar.f6rOkeW());
            case 8:
                return new dc0(puVar.f6rOkeW());
            case 9:
                Context f6rOkeW2 = puVar.f6rOkeW();
                jq jqVar = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new be0(f6rOkeW2, jqVar);
            case 10:
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                return new ki0(jqVar2, puVar.f6rOkeW(), 2);
            case 11:
                Context f6rOkeW3 = puVar.f6rOkeW();
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                return new ki0(f6rOkeW3, jqVar3, 6);
            default:
                return new hl0(puVar.f6rOkeW());
        }
    }
}
