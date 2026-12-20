package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class tNbxl implements Comparator {
    public final /* synthetic */ Rm7UYhg AAWjF6fH;
    public final /* synthetic */ Model3D_eCfmV ADIKda;
    public final /* synthetic */ float QVd7WzeM;

    public tNbxl(Model3D_eCfmV ecfmv, Rm7UYhg rm7UYhg, float f) {
        this.ADIKda = ecfmv;
        this.AAWjF6fH = rm7UYhg;
        this.QVd7WzeM = f;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Model3D_eCfmV ecfmv = this.ADIKda;
        Rm7UYhg rm7UYhg = this.AAWjF6fH;
        float f = this.QVd7WzeM;
        return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(EffectDef_uz.j8bBm6Bc(ecfmv, (String) obj, rm7UYhg, f).ezDzCv6), Float.valueOf(EffectDef_uz.j8bBm6Bc(ecfmv, (String) obj2, rm7UYhg, f).ezDzCv6));
    }
}
