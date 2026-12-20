package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class TgDdMPolj {
    public final DataModel_V5wTnZ ADIKda;
    public Model3D_eCfmV HFMOOd6dn;
    public List UgSSdblux;
    public Model3D_eCfmV ezDzCv6;
    public final DataModel_V5wTnZ pCMOplmOO;
    public final ArrayList f6rOkeW = new ArrayList();
    public final ArrayList whjgU = new ArrayList();
    public long ul9uLJUM = Long.MIN_VALUE;
    public final long l844Z = UlqbpXgZ.f6rOkeW();

    public TgDdMPolj(Model3D_eCfmV ecfmv) {
        this.ezDzCv6 = ecfmv;
        Boolean bool = Boolean.FALSE;
        this.pCMOplmOO = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
        this.ADIKda = EffectDef_lpDEzQ097.Nz1TwXGk(bool);
    }

    public final void f6rOkeW() {
        this.pCMOplmOO.setValue(Boolean.valueOf(!this.f6rOkeW.isEmpty()));
        this.ADIKda.setValue(Boolean.valueOf(!this.whjgU.isEmpty()));
    }

    public final Model3D_eCfmV whjgU(ArrayList arrayList, ArrayList arrayList2, Model3D_eCfmV ecfmv) {
        arrayList.getClass();
        Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) (arrayList.isEmpty() ? null : arrayList.remove(arrayList.size() - 1));
        if (ecfmv2 == null) {
            return null;
        }
        arrayList2.add(ecfmv);
        Model3D_eCfmV s58UT5AXy = ecfmv2.Jtx7w0m(ecfmv.ezDzCv6).s58UT5AXy(ecfmv.LyrUgTu);
        this.ezDzCv6 = s58UT5AXy;
        this.ul9uLJUM = Long.MIN_VALUE;
        f6rOkeW();
        return s58UT5AXy;
    }
}
