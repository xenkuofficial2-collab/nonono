package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* loaded from: classes.dex */
public final class CF3K2 extends EffectDef_a21 {
    public final /* synthetic */ int QVd7WzeM;

    @Override // defpackage.EffectDef_a21
    public l79ozV IexGxNR(Context context, Looper looper, t1 t1Var, Object obj, sm6AP4URp sm6ap4urp, sm6AP4URp sm6ap4urp2) {
        switch (this.QVd7WzeM) {
            case 2:
                return new RVXz5Uy(context, looper, t1Var, (sYXXFgbX) obj, sm6ap4urp, sm6ap4urp2);
            case 3:
                return new mz(context, looper, 300, t1Var, sm6ap4urp, sm6ap4urp2);
            default:
                return super.IexGxNR(context, looper, t1Var, obj, sm6ap4urp, sm6ap4urp2);
        }
    }

    @Override // defpackage.EffectDef_a21
    public l79ozV Nz1TwXGk(Context context, Looper looper, t1 t1Var, Object obj, wYr1dHXGM wyr1dhxgm, nnNc7duRq nnnc7durq) {
        switch (this.QVd7WzeM) {
            case 0:
                t1Var.getClass();
                Integer num = (Integer) t1Var.LyrUgTu;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new un8Tc(context, looper, t1Var, bundle, wyr1dhxgm, nnnc7durq);
            case 1:
                throw cJndfciT.K9OlLG(obj);
            default:
                return super.Nz1TwXGk(context, looper, t1Var, obj, wyr1dhxgm, nnnc7durq);
        }
    }
}
