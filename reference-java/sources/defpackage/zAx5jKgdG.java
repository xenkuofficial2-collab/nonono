package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class zAx5jKgdG {
    public static final /* synthetic */ VI0YGtRVO[] ul9uLJUM;
    public final fZpHYu ezDzCv6;
    public final String f6rOkeW;
    public final ThreadLocal whjgU;

    static {
        DmQkvoK dmQkvoK = new DmQkvoK(DataModel_DbhuhH.ADIKda, zAx5jKgdG.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        DHsPDwe.f6rOkeW.getClass();
        ul9uLJUM = new VI0YGtRVO[]{dmQkvoK};
    }

    public zAx5jKgdG(Context context, String str) {
        fZpHYu fzphyu;
        context.getClass();
        this.f6rOkeW = str;
        this.whjgU = new ThreadLocal();
        UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(12, new zwEsaTUr(5, this));
        int i = 9;
        knpFlr2 knpflr2 = new knpFlr2(i, this);
        NYQxJsd nYQxJsd = c3510L.f6rOkeW;
        Mw1GEbyG mw1GEbyG = Mw1GEbyG.QVd7WzeM;
        bEFdO whjgU = Graphics_ucfY3hUbt.whjgU();
        mw1GEbyG.getClass();
        AW1fgN whjgU2 = EffectDef_VVuLd.whjgU(EffectDef_P7QN3tBz.IexGxNR(mw1GEbyG, whjgU));
        JUo6Fsb jUo6Fsb = new JUo6Fsb(str, ld9agrp2i, knpflr2, whjgU2);
        ul9uLJUM[0].getClass();
        fZpHYu fzphyu2 = (fZpHYu) jUo6Fsb.ul9uLJUM;
        if (fzphyu2 == null) {
            synchronized (jUo6Fsb.ezDzCv6) {
                try {
                    if (((fZpHYu) jUo6Fsb.ul9uLJUM) == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        List list = (List) knpflr2.invoke(applicationContext);
                        Ws0Rd ws0Rd = new Ws0Rd(applicationContext, i, jUo6Fsb);
                        int i2 = 15;
                        jUo6Fsb.ul9uLJUM = new fZpHYu(new fZpHYu(new gJtZui6(new UixmBi(Timeline_t78RT.qLct9R1Ik, PoseTrack_b2K87u.jFnKp, new UI_XLz1l(i2, ws0Rd)), Timeline_xc1.LjzdkTaiR(new YxwFqnhGZ(list, null, i2)), ld9agrp2i, whjgU2)));
                    }
                    fzphyu = (fZpHYu) jUo6Fsb.ul9uLJUM;
                    fzphyu.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            fzphyu2 = fzphyu;
        }
        this.ezDzCv6 = fzphyu2;
    }
}
