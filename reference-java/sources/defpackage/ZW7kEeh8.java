package defpackage;

import android.content.Context;
import java.Ads_io.File;
import java.util.ListIterator;

/* loaded from: classes2.dex */
public final /* synthetic */ class ZW7kEeh8 implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda = 1;
    public final /* synthetic */ DataModel_ku1nCC8J QVd7WzeM;

    public /* synthetic */ ZW7kEeh8(DataModel_ku1nCC8J ku1ncc8j, Context context) {
        this.QVd7WzeM = ku1ncc8j;
        this.AAWjF6fH = context;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = 0;
        DataModel_ku1nCC8J ku1ncc8j = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                x1tKun x1tkun = (x1tKun) obj;
                String str = (String) obj2;
                x1tkun.getClass();
                str.getClass();
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        i2 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda6.next()).l844Z, x1tkun.l844Z)) {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    x1tKun f6rOkeW = x1tKun.f6rOkeW((x1tKun) ku1ncc8j.get(i2), str, 0, null, null, null, 0L, System.currentTimeMillis(), 446);
                    ku1ncc8j.set(i2, f6rOkeW);
                    EffectDef_VVuLd.l844Z(context, f6rOkeW);
                    break;
                }
                break;
            default:
                x1tKun x1tkun2 = (x1tKun) obj;
                x1tKun x1tkun3 = (x1tKun) obj2;
                x1tkun2.getClass();
                x1tkun3.getClass();
                String str2 = x1tkun2.l844Z;
                String str3 = x1tkun3.l844Z;
                context.getClass();
                str2.getClass();
                str3.getClass();
                Timeline_CIEeezFy v1apS = EffectDef_kg2B870dM.v1apS(context, str2, null);
                if (v1apS != null) {
                    EffectDef_kg2B870dM.lfEweIeJ(context, str3, v1apS);
                }
                File f6rOkeW2 = mPlfdLu.f6rOkeW(context, str2);
                if (f6rOkeW2.exists()) {
                    try {
                        GQ54eJClC.fOimT(f6rOkeW2, mPlfdLu.f6rOkeW(context, str3));
                    } catch (Throwable unused) {
                    }
                }
                ListIterator listIterator2 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (!l3yuamda62.hasNext()) {
                        i2 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((x1tKun) l3yuamda62.next()).l844Z, str2)) {
                        i2++;
                    }
                }
                ku1ncc8j.add(i2 == -1 ? ku1ncc8j.size() : i2 + 1, x1tkun3);
                EffectDef_VVuLd.l844Z(context, x1tkun3);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ ZW7kEeh8(Context context, DataModel_ku1nCC8J ku1ncc8j) {
        this.AAWjF6fH = context;
        this.QVd7WzeM = ku1ncc8j;
    }
}
