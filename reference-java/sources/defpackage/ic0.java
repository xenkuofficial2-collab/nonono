package defpackage;

import android.os.Bundle;

/* loaded from: classes2.dex */
public final /* synthetic */ class ic0 implements o71 {
    public final /* synthetic */ int ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ pn whjgU;

    public /* synthetic */ ic0(Object obj, pn pnVar, int i, int i2) {
        this.f6rOkeW = i2;
        this.ul9uLJUM = obj;
        this.whjgU = pnVar;
        this.ezDzCv6 = i;
    }

    @Override // defpackage.o71
    public final /* synthetic */ h2YQEP wZgCypW(Object obj) {
        Bundle bundle;
        Bundle bundle2;
        int i = this.f6rOkeW;
        int i2 = this.ezDzCv6;
        pn pnVar = this.whjgU;
        Object obj2 = this.ul9uLJUM;
        switch (i) {
            case 0:
                Graphics_hp hpVar = (Graphics_hp) obj2;
                if (pnVar != null && (bundle = pnVar.O6GpiiET) != null) {
                    bundle.putBoolean("ls", true);
                }
                return PoseTrack_fr1.nxY6Wnl(((Ads_ld0) ((jr1) hpVar.yzolvGg).ul9uLJUM()).kwUGX(pnVar, i2), new v3(pnVar, 1), (jq) hpVar.QVd7WzeM);
            default:
                Graphics_VfGLH9F vfGLH9F = (Graphics_VfGLH9F) obj2;
                if (pnVar != null && (bundle2 = pnVar.O6GpiiET) != null) {
                    bundle2.putBoolean("ls", true);
                }
                return PoseTrack_fr1.nxY6Wnl(((Ads_ld0) ((jr1) vfGLH9F.LyrUgTu).ul9uLJUM()).HEa3aGKs(pnVar, i2), new v3(pnVar, 2), (jq) vfGLH9F.QVd7WzeM);
        }
    }
}
