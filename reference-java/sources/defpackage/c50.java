package defpackage;

import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes2.dex */
public final class c50 implements yg {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 1;
    public final Object l844Z;
    public final Object ul9uLJUM;
    public final Object whjgU;

    public /* synthetic */ c50(UI_d50 d50Var, rq0 rq0Var, zk zkVar, kp0 kp0Var) {
        this.whjgU = new WeakReference(d50Var);
        this.ezDzCv6 = rq0Var;
        this.ul9uLJUM = zkVar;
        this.l844Z = kp0Var;
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        int i = this.f6rOkeW;
        Object obj2 = this.ul9uLJUM;
        Object obj3 = this.ezDzCv6;
        Object obj4 = this.l844Z;
        Object obj5 = this.whjgU;
        switch (i) {
            case 0:
                UI_d50 d50Var = (UI_d50) ((WeakReference) obj5).get();
                String str = (String) map.get("u");
                if (d50Var != null && !TextUtils.isEmpty(str)) {
                    ((rq0) obj3).whjgU(str, (zk) obj2, (kp0) obj4, d50Var.jFnKp);
                    break;
                }
                break;
            case 1:
                Object obj6 = ((WeakReference) obj5).get();
                if (obj6 != null) {
                    ((yg) obj2).f6rOkeW(obj6, map);
                    break;
                } else {
                    ((b80) obj4).ezDzCv6((String) obj3, this);
                    break;
                }
            default:
                UI_zs zsVar = (UI_zs) obj;
                xg.whjgU(map, (c40) obj5);
                String str2 = (String) map.get("u");
                if (str2 != null) {
                    sw swVar = (sw) obj2;
                    h2YQEP f6rOkeW = xg.f6rOkeW(zsVar, str2);
                    Graphics_hp hpVar = new Graphics_hp(zsVar, swVar, (rq0) obj3, (be0) obj4, 19);
                    f6rOkeW.l844Z(new Ads_z71(f6rOkeW, 0, hpVar), kq.f6rOkeW);
                    break;
                } else {
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn("URL missing from click GMSG.");
                    break;
                }
        }
    }

    public /* synthetic */ c50(c40 c40Var, sw swVar, rq0 rq0Var, be0 be0Var) {
        this.whjgU = c40Var;
        this.ul9uLJUM = swVar;
        this.ezDzCv6 = rq0Var;
        this.l844Z = be0Var;
    }

    public /* synthetic */ c50(b80 b80Var, WeakReference weakReference, String str, yg ygVar) {
        this.l844Z = b80Var;
        this.whjgU = weakReference;
        this.ezDzCv6 = str;
        this.ul9uLJUM = ygVar;
    }
}
