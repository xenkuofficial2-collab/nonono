package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_Ze5dqIg extends igZqu implements OeH2scV0n {
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public final /* synthetic */ ljNPIuUHy O6GpiiET;
    public final /* synthetic */ Ary37 VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL kYyJL6z;
    public final /* synthetic */ boolean qLct9R1Ik;
    public final /* synthetic */ clnTCv2M rGxYDgGQl;
    public final /* synthetic */ AQxJ86p36 rj2oTU;
    public final /* synthetic */ bcOBOeMNL v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_Ze5dqIg(Ary37 ary37, boolean Ads_z, AQxJ86p36 aQxJ86p36, clnTCv2M clntcv2m, ljNPIuUHy ljnpiuuhy, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3) {
        super(0, EffectDef_VVuLd.class, "addFromBone", "Edit3DPhysicsPane$addFromBone(Lcom/angkin/keyflow/model3d/ModelBone;ZLcom/angkin/keyflow/model3d/ModelRig;Lcom/angkin/keyflow/i18n/Strings;Lcom/angkin/keyflow/ui/screens/editor/edit3d/Edit3DPhysicsUi;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;)V", 0);
        this.VqSO4Lt = ary37;
        this.qLct9R1Ik = Ads_z;
        this.rj2oTU = aQxJ86p36;
        this.rGxYDgGQl = clntcv2m;
        this.O6GpiiET = ljnpiuuhy;
        this.v1apS = bcoboemnl;
        this.LjzdkTaiR = bcoboemnl2;
        this.kYyJL6z = bcoboemnl3;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Ary37 ary37 = this.VqSO4Lt;
        if (ary37 != null) {
            String str = ary37.f6rOkeW;
            if (!this.qLct9R1Ik) {
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.v1apS.getValue();
                List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(str);
                String DVehOvVpO = FrFCZD.DVehOvVpO(72, PoseTrack_vkKG5k.UgSSdblux(ary37));
                if (!FrFCZD.M2b6zB(DVehOvVpO)) {
                    str = DVehOvVpO;
                }
                DataModel_yluye l844Z = ecfmv.l844Z(LjzdkTaiR, this.rj2oTU, str);
                Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) l844Z.ADIKda;
                String str2 = (String) l844Z.AAWjF6fH;
                int length = str2.length();
                bcOBOeMNL bcoboemnl = this.LjzdkTaiR;
                if (length == 0) {
                    bcoboemnl.setValue(this.rGxYDgGQl.cco5qw4bl());
                } else {
                    bcoboemnl.setValue(null);
                    ((dLG4I) this.kYyJL6z.getValue()).invoke(ecfmv2);
                    this.O6GpiiET.l844Z.setValue(str2);
                }
            }
        }
        return RHta768t.f6rOkeW;
    }
}
