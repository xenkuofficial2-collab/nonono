package defpackage;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class UI_n60 {
    public m60 ezDzCv6 = null;
    public final r80 f6rOkeW;
    public final b80 whjgU;

    public UI_n60(r80 r80Var, b80 b80Var) {
        this.f6rOkeW = r80Var;
        this.whjgU = b80Var;
    }

    public static final int whjgU(int i, Context context, String str) {
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        pj0 pj0Var = Ads_k3.HFMOOd6dn.f6rOkeW;
        return pj0.whjgU(context, i);
    }

    public final View f6rOkeW(FrameLayout frameLayout, WindowManager windowManager) {
        UI_zs f6rOkeW = this.f6rOkeW.f6rOkeW(c12.f6rOkeW(), null, null);
        f6rOkeW.EdgpIq().setVisibility(4);
        f6rOkeW.EdgpIq().setContentDescription("policy_validator");
        f6rOkeW.f14kZkD("/sendMessageToSdk", new Ads_ng(9, this));
        f6rOkeW.f14kZkD("/hideValidatorOverlay", new UI_l60(this, windowManager, frameLayout));
        f6rOkeW.f14kZkD("/open", new UI_hh(null, null, null, null, null, null, null));
        WeakReference weakReference = new WeakReference(f6rOkeW);
        UI_l60 l60Var = new UI_l60(this, frameLayout, windowManager);
        b80 b80Var = this.whjgU;
        b80Var.whjgU("/loadNativeAdPolicyViolations", new c50(b80Var, weakReference, "/loadNativeAdPolicyViolations", l60Var));
        b80Var.whjgU("/showValidatorOverlay", new c50(b80Var, new WeakReference(f6rOkeW), "/showValidatorOverlay", UI_rg.HFMOOd6dn));
        return f6rOkeW.EdgpIq();
    }
}
