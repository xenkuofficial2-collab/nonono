package defpackage;

import android.content.Context;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class rz1 extends kAgIny implements zrkgli9 {
    public static final AssetMgmt_rZXh6A5 rj2oTU = new AssetMgmt_rZXh6A5("AppSet.API", new CF3K2(3), new ss1(10));
    public final Context VqSO4Lt;
    public final eOtbc5OOe qLct9R1Ik;

    public rz1(Context context, eOtbc5OOe eotbc5ooe) {
        super(context, rj2oTU, dlIOvNza.f6rOkeW, etZi9w.whjgU);
        this.VqSO4Lt = context;
        this.qLct9R1Ik = eotbc5ooe;
    }

    @Override // defpackage.zrkgli9
    public final w42 ul9uLJUM() {
        if (this.qLct9R1Ik.ezDzCv6(this.VqSO4Lt, 212800000) != 0) {
            return PoseTrack_RG1xsfDXV.LyrUgTu(new TXjpR0(new Status(17, null, null, null)));
        }
        GLRender_y6W7x y6w7x = new GLRender_y6W7x();
        y6w7x.yzolvGg = new MLInfer_WIy18LJq[]{EffectDef_kpF3wsvz.v1apS};
        y6w7x.ETXmI = new MLInfer_gb1(25, this);
        y6w7x.AAWjF6fH = false;
        y6w7x.QVd7WzeM = 27601;
        return whjgU(0, new GLRender_y6W7x(y6w7x, (MLInfer_WIy18LJq[]) y6w7x.yzolvGg, y6w7x.AAWjF6fH, y6w7x.QVd7WzeM));
    }
}
