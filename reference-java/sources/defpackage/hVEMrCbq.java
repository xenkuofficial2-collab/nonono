package defpackage;

import android.content.Context;
import android.os.Build;

/* loaded from: classes.dex */
public final class hVEMrCbq {
    public final Ads_qe5Ju f6rOkeW;

    public hVEMrCbq(Ads_qe5Ju qe5ju) {
        this.f6rOkeW = qe5ju;
    }

    public static final hVEMrCbq f6rOkeW(Context context) {
        Ads_cTnnq4Sr ctnnq4sr;
        int i = Build.VERSION.SDK_INT;
        ATTRWEt aTTRWEt = ATTRWEt.f6rOkeW;
        if ((i >= 30 ? aTTRWEt.f6rOkeW() : 0) >= 5) {
            Object systemService = context.getSystemService((Class<Object>) Axs8n.IlzY9q());
            systemService.getClass();
            ctnnq4sr = new Ads_cTnnq4Sr(Axs8n.VqSO4Lt(systemService), 1);
        } else {
            if ((i >= 30 ? aTTRWEt.f6rOkeW() : 0) == 4) {
                Object systemService2 = context.getSystemService((Class<Object>) Axs8n.IlzY9q());
                systemService2.getClass();
                ctnnq4sr = new Ads_cTnnq4Sr(Axs8n.VqSO4Lt(systemService2), 0);
            } else {
                ctnnq4sr = null;
            }
        }
        if (ctnnq4sr != null) {
            return new hVEMrCbq(ctnnq4sr);
        }
        return null;
    }

    public h2YQEP whjgU(Ads_BbVaFAT7z bbVaFAT7z) {
        bbVaFAT7z.getClass();
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        return AudioDecodeAAC_Merged.wZgCypW(EffectDef_kpF3wsvz.wG8XtF(EffectDef_VVuLd.whjgU(K7AczM5.f6rOkeW), null, new Graphics_cGuGna(this, bbVaFAT7z, (Skjdi) null, 21), 3));
    }
}
