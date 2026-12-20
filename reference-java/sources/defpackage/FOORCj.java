package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class FOORCj implements y71 {
    public Context ADIKda;

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        if (((Boolean) ud.pCMOplmOO.udFZ2CUi()).booleanValue() && (th instanceof y3)) {
            PoseTrack_hIZMnwM.lfEweIeJ(this.ADIKda);
        }
    }

    public k1OH0Z f6rOkeW() {
        Context context = this.ADIKda;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        k1OH0Z k1oh0z = new k1OH0Z();
        k1oh0z.ADIKda = zqfLU.f6rOkeW(EffectDef_gFtJR2g0.whjgU);
        int i = 10;
        WorkMgr_ODfsaj oDfsaj = new WorkMgr_ODfsaj(i, context);
        k1oh0z.AAWjF6fH = oDfsaj;
        k1oh0z.QVd7WzeM = zqfLU.f6rOkeW(new v01(oDfsaj, 6, new UI_uv0(5, oDfsaj)));
        WorkMgr_ODfsaj oDfsaj2 = k1oh0z.AAWjF6fH;
        k1oh0z.ETXmI = new Ads_rg0(13, oDfsaj2);
        int i2 = 8;
        fEPHY8l f6rOkeW = zqfLU.f6rOkeW(new Analytics_xm(k1oh0z.ETXmI, i, zqfLU.f6rOkeW(new UI_UCRH6ME(i2, oDfsaj2))));
        k1oh0z.yzolvGg = f6rOkeW;
        QU1NFV qu1nfv = new QU1NFV(i2);
        WorkMgr_ODfsaj oDfsaj3 = k1oh0z.AAWjF6fH;
        GLRender_lv1 lv1Var = new GLRender_lv1(22, oDfsaj3, f6rOkeW, qu1nfv);
        fEPHY8l fephy8l = k1oh0z.ADIKda;
        fEPHY8l fephy8l2 = k1oh0z.QVd7WzeM;
        k1oh0z.LyrUgTu = zqfLU.f6rOkeW(new UI_un0(24, new Graphics_VfGLH9F(fephy8l, fephy8l2, lv1Var, f6rOkeW, f6rOkeW, 1), new Graphics_vIPEtc6(oDfsaj3, fephy8l2, f6rOkeW, lv1Var, fephy8l, f6rOkeW, f6rOkeW), new UI_ktUO5n5xH(fephy8l, f6rOkeW, lv1Var, f6rOkeW, 10)));
        return k1oh0z;
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public /* bridge */ /* synthetic */ void mo311rGxYDgGQl(Object obj) {
        if (((Boolean) ud.AAWjF6fH.udFZ2CUi()).booleanValue()) {
            PoseTrack_hIZMnwM.lfEweIeJ(this.ADIKda);
        }
    }
}
