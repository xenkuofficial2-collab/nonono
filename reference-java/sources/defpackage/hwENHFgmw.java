package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class hwENHFgmw {
    public final DataModel_V5wTnZ f6rOkeW = EffectDef_lpDEzQ097.Nz1TwXGk(null);

    public final void ezDzCv6(Model3D_eCfmV ecfmv, String str, dLG4I dlg4i) {
        Object obj;
        ecfmv.getClass();
        str.getClass();
        dlg4i.getClass();
        if (whjgU() != null) {
            return;
        }
        Iterator it = ecfmv.ul9uLJUM.kYyJL6z.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (EffectDef_kpF3wsvz.efpUr(((PoseTrack_YF7Lw) obj).f6rOkeW, str)) {
                    break;
                }
            }
        }
        PoseTrack_YF7Lw yF7Lw = (PoseTrack_YF7Lw) obj;
        if (yF7Lw == null) {
            return;
        }
        float f = yF7Lw.ezDzCv6;
        float f2 = yF7Lw.ul9uLJUM;
        float f3 = f2 == TimelineKeyframeEngine.ezDzCv6 ? f : f2;
        float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(ModelVideoImportPipeline.JYycKj(ecfmv.CaRhJh1(str)), f, f2);
        Float valueOf = j8bBm6Bc != TimelineKeyframeEngine.ezDzCv6 ? Float.valueOf(j8bBm6Bc) : null;
        if (valueOf != null) {
            f3 = valueOf.floatValue();
        }
        DataModel_yluye v1apS = ecfmv.v1apS(str, f3);
        Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) v1apS.ADIKda;
        this.f6rOkeW.setValue((a6JIQ8tgD) v1apS.AAWjF6fH);
        dlg4i.invoke(ecfmv2);
    }

    public final boolean f6rOkeW() {
        return whjgU() != null;
    }

    public final a6JIQ8tgD whjgU() {
        return (a6JIQ8tgD) this.f6rOkeW.getValue();
    }
}
