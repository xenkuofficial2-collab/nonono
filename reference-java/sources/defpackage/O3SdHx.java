package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class O3SdHx {
    public final Set UgSSdblux;
    public final Context ezDzCv6;
    public final IrrSe f6rOkeW;
    public final xTCUf4aI l844Z;
    public final String ul9uLJUM;
    public final F43jrkG whjgU;

    public O3SdHx(Context context, String str, Set set, IrrSe irrSe, F43jrkG f43jrkG) {
        context.getClass();
        set.getClass();
        Ws0Rd ws0Rd = new Ws0Rd(context, 10, str);
        this.f6rOkeW = irrSe;
        this.whjgU = f43jrkG;
        this.ezDzCv6 = context;
        this.ul9uLJUM = str;
        this.l844Z = new xTCUf4aI(ws0Rd);
        this.UgSSdblux = set == W3g3i.f6rOkeW ? null : BVWVeKmIb.f14kZkD(set);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
    
        if (r4.isEmpty() == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(Object obj, ZoQjxgQI zoQjxgQI) {
        L3BcvUo l3BcvUo;
        Object obj2;
        int i;
        if (zoQjxgQI instanceof L3BcvUo) {
            l3BcvUo = (L3BcvUo) zoQjxgQI;
            int i2 = l3BcvUo.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l3BcvUo.ETXmI = i2 - Integer.MIN_VALUE;
                obj2 = l3BcvUo.AAWjF6fH;
                i = l3BcvUo.ETXmI;
                boolean Ads_z = true;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                    l3BcvUo.ADIKda = this;
                    l3BcvUo.ETXmI = 1;
                    obj2 = this.f6rOkeW.invoke(obj, l3BcvUo);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj2 == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = l3BcvUo.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                Set set = this.UgSSdblux;
                xTCUf4aI xtcuf4ai = this.l844Z;
                if (set != null) {
                    Set set2 = set;
                    SharedPreferences sharedPreferences = (SharedPreferences) xtcuf4ai.getValue();
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            if (sharedPreferences.contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    Ads_z = false;
                    return Boolean.valueOf(Ads_z);
                }
                Map<String, ?> all = ((SharedPreferences) xtcuf4ai.getValue()).getAll();
                all.getClass();
            }
        }
        l3BcvUo = new L3BcvUo(this, zoQjxgQI);
        obj2 = l3BcvUo.AAWjF6fH;
        i = l3BcvUo.ETXmI;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
