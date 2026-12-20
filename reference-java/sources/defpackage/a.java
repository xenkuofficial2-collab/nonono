package defpackage;

import android.app.Activity;
import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class a extends UI_wm1 {
    public final /* synthetic */ Activity AAWjF6fH;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ UI_FuAjQFs3g LyrUgTu;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ HashMap yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public a(UI_FuAjQFs3g fuAjQFs3g, Ads_rg0 rg0Var, Activity activity, String str, String str2, HashMap hashMap) {
        super(rg0Var);
        this.AAWjF6fH = activity;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        this.yzolvGg = hashMap;
        this.LyrUgTu = fuAjQFs3g;
    }

    @Override // defpackage.UI_wm1, defpackage.XixKA
    public final void A05T2PMh(Bundle bundle) {
        this.AAWjF6fH.runOnUiThread(new jdlrL69(this, 1));
        super.A05T2PMh(bundle);
    }

    @Override // defpackage.UI_wm1, defpackage.XixKA
    public final void BeCsUfuE(Bundle bundle) {
        Activity activity = this.AAWjF6fH;
        activity.runOnUiThread(new UI_b3zS3vS(this, activity, this.QVd7WzeM, this.ETXmI, this.yzolvGg, 1, false));
        super.BeCsUfuE(bundle);
    }

    @Override // defpackage.UI_wm1, defpackage.XixKA
    public final void DeqBrqJkz(Bundle bundle) {
        this.AAWjF6fH.runOnUiThread(new jdlrL69(this, 0));
        super.DeqBrqJkz(bundle);
    }
}
