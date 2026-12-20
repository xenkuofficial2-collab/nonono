package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public final /* synthetic */ class YE3WO implements dLG4I {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ YE3WO(Context context, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = context;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                UI_exqX7Ra.whjgU(context, str, false);
                return rHta768t;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                UI_exqX7Ra.whjgU(context, str2, false);
                return rHta768t;
            case 2:
                ((HSWWpyqj) obj).getClass();
                return new z2iehf(context, 0);
            case 3:
                ((HSWWpyqj) obj).getClass();
                return new z2iehf(context, 1);
            case 4:
                BHyKwVlF6 bHyKwVlF6 = (BHyKwVlF6) obj;
                if (bHyKwVlF6 == null) {
                    ((SharedPreferences) EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").AAWjF6fH).edit().remove("language").apply();
                } else {
                    EffectDef_merbN6e.udFZ2CUi(context, "keyflow_settings").wZgCypW("language", bHyKwVlF6.ADIKda);
                }
                return rHta768t;
            case 5:
                oaLkD oalkd = (oaLkD) obj;
                oalkd.getClass();
                return VPJTV.ezDzCv6(context, oalkd);
            case 6:
                oaLkD oalkd2 = (oaLkD) obj;
                oalkd2.getClass();
                return VPJTV.ezDzCv6(context, oalkd2);
            default:
                ((HSWWpyqj) obj).getClass();
                while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
                    context = ((ContextWrapper) context).getBaseContext();
                }
                Activity activity = context instanceof Activity ? (Activity) context : null;
                if (activity != null) {
                    activity.setRequestedOrientation(13);
                }
                return new tG95z(27, activity);
        }
    }
}
