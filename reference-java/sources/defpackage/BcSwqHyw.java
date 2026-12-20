package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class BcSwqHyw implements dLG4I {
    public final /* synthetic */ dLG4I AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Model3D_eCfmV QVd7WzeM;

    public /* synthetic */ BcSwqHyw(dLG4I dlg4i, Model3D_eCfmV ecfmv, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = dlg4i;
        this.QVd7WzeM = ecfmv;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        switch (this.ADIKda) {
            case 0:
                this.AAWjF6fH.invoke(this.QVd7WzeM.s58UT5AXy(((Boolean) obj).booleanValue()));
                break;
            case 1:
                dLG4I dlg4i = this.AAWjF6fH;
                Model3D_eCfmV ecfmv = this.QVd7WzeM;
                boolean Ads_z = ((Integer) obj).intValue() == 1;
                List list = Model3D_mH4x0fxI.f6rOkeW;
                PoseTrack_gUo9vfan guo9vfan = ecfmv.ul9uLJUM;
                guo9vfan.getClass();
                dlg4i.invoke(Model3D_eCfmV.YjE2wtb2(ecfmv, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(guo9vfan.ETXmI, null, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, Ads_z, null, null, 639), null, null, null, null, null, null, null, null, null, null, null, 134215679), null, null, null, null, null, null, null, false, 131063));
                break;
            case 2:
                dLG4I dlg4i2 = this.AAWjF6fH;
                Model3D_eCfmV ecfmv2 = this.QVd7WzeM;
                String str = ((Integer) obj).intValue() == 0 ? "camera" : "world";
                PoseTrack_gUo9vfan guo9vfan2 = ecfmv2.ul9uLJUM;
                dlg4i2.invoke(Model3D_eCfmV.YjE2wtb2(ecfmv2, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, AT7YH2do.f6rOkeW(guo9vfan2.ETXmI, str, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, false, null, null, 1022), null, null, null, null, null, null, null, null, null, null, null, 134215679), null, null, null, null, null, null, null, false, 131063));
                break;
            default:
                dLG4I dlg4i3 = this.AAWjF6fH;
                Model3D_eCfmV ecfmv3 = this.QVd7WzeM;
                boolean z2 = ((Integer) obj).intValue() == 1;
                PoseTrack_gUo9vfan guo9vfan3 = ecfmv3.ul9uLJUM;
                vIMA6 vima6 = guo9vfan3.v1apS;
                if (vima6 != null && ((!z2 || guo9vfan3.O6GpiiET == null) && vima6.AAWjF6fH != z2)) {
                    ecfmv3 = Model3D_eCfmV.YjE2wtb2(ecfmv3, 0L, PoseTrack_gUo9vfan.f6rOkeW(guo9vfan3, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, null, null, null, null, null, vIMA6.f6rOkeW(vima6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, z2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, null, null, 0L, null, 4087), null, null, null, null, null, 132120575), null, null, null, null, null, null, null, false, 131063);
                }
                dlg4i3.invoke(ecfmv3);
                break;
        }
        return RHta768t.f6rOkeW;
    }
}
