package defpackage;

import android.app.Activity;
import android.os.Bundle;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class sfAJsv extends UI_wm1 {
    public final /* synthetic */ Activity AAWjF6fH;
    public final /* synthetic */ String ETXmI;
    public final /* synthetic */ String QVd7WzeM;
    public final /* synthetic */ HashMap yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public sfAJsv(UI_FuAjQFs3g fuAjQFs3g, Ads_rg0 rg0Var, Activity activity, String str, String str2, HashMap hashMap) {
        super(rg0Var);
        this.AAWjF6fH = activity;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        this.yzolvGg = hashMap;
    }

    @Override // defpackage.UI_wm1, defpackage.XixKA
    public final void BeCsUfuE(Bundle bundle) {
        Activity activity = this.AAWjF6fH;
        activity.runOnUiThread(new UI_Ym8an(activity, this.QVd7WzeM, this.ETXmI, this.yzolvGg, 4));
        super.BeCsUfuE(bundle);
    }
}
