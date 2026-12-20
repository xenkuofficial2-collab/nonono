package defpackage;

import android.net.NetworkCapabilities;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class UI_r6 implements lu0 {
    public final UI_L6QQSU2yD HFMOOd6dn;
    public final e7 UgSSdblux;
    public final UI_y6 ezDzCv6;
    public final ot0 f6rOkeW;
    public final g6 l844Z;
    public final Ads_rg0 pCMOplmOO;
    public final q6 ul9uLJUM;
    public final PoseTrack_BwRocq whjgU;

    public UI_r6(ot0 ot0Var, PoseTrack_BwRocq bwRocq, UI_y6 y6Var, q6 q6Var, g6 g6Var, e7 e7Var, UI_L6QQSU2yD l6QQSU2yD, Ads_rg0 rg0Var) {
        this.f6rOkeW = ot0Var;
        this.whjgU = bwRocq;
        this.ezDzCv6 = y6Var;
        this.ul9uLJUM = q6Var;
        this.l844Z = g6Var;
        this.UgSSdblux = e7Var;
        this.HFMOOd6dn = l6QQSU2yD;
        this.pCMOplmOO = rg0Var;
    }

    @Override // defpackage.lu0
    public final HashMap ETXmI() {
        HashMap f6rOkeW = f6rOkeW();
        UI_y6 y6Var = this.ezDzCv6;
        if (y6Var.rGxYDgGQl <= -2) {
            WeakReference weakReference = y6Var.K9OlLG;
            if ((weakReference != null ? (View) weakReference.get() : null) == null) {
                y6Var.rGxYDgGQl = -3L;
            }
        }
        f6rOkeW.put("lts", Long.valueOf(y6Var.rGxYDgGQl));
        return f6rOkeW;
    }

    @Override // defpackage.lu0
    public final HashMap UgSSdblux() {
        HashMap f6rOkeW = f6rOkeW();
        Ads_rg0 rg0Var = this.pCMOplmOO;
        List list = (List) rg0Var.AAWjF6fH;
        rg0Var.AAWjF6fH = Collections.EMPTY_LIST;
        f6rOkeW.put("vst", list);
        return f6rOkeW;
    }

    public final HashMap f6rOkeW() {
        long j;
        HashMap hashMap = new HashMap();
        ot0 ot0Var = this.f6rOkeW;
        w42 w42Var = (w42) this.whjgU.ETXmI;
        g4 g4Var = qt0.f6rOkeW;
        if (w42Var.AAWjF6fH()) {
            g4Var = (g4) w42Var.pCMOplmOO();
        }
        hashMap.put("v", ot0Var.f6rOkeW);
        hashMap.put("gms", Boolean.valueOf(ot0Var.ezDzCv6));
        hashMap.put("UI_gv", Long.valueOf(g4Var.DVehOvVpO()));
        hashMap.put("int", g4Var.Kw4VCW3());
        hashMap.put("attts", Long.valueOf(g4Var.ZcicS().efpUr()));
        hashMap.put("att", g4Var.ZcicS().JDp16());
        hashMap.put("attkid", g4Var.ZcicS().YjE2wtb2());
        hashMap.put("Ads_up", Boolean.valueOf(this.ul9uLJUM.f6rOkeW));
        hashMap.put("t", new Throwable());
        UI_L6QQSU2yD l6QQSU2yD = this.HFMOOd6dn;
        hashMap.put("tcq", Long.valueOf(l6QQSU2yD.f6rOkeW));
        hashMap.put("tpq", Long.valueOf(l6QQSU2yD.whjgU));
        hashMap.put("tcv", Long.valueOf(l6QQSU2yD.ezDzCv6));
        hashMap.put("tpv", Long.valueOf(l6QQSU2yD.ul9uLJUM));
        hashMap.put("tchv", Long.valueOf(l6QQSU2yD.l844Z));
        hashMap.put("tphv", Long.valueOf(l6QQSU2yD.UgSSdblux));
        hashMap.put("tcc", Long.valueOf(l6QQSU2yD.HFMOOd6dn));
        hashMap.put("tpc", Long.valueOf(l6QQSU2yD.pCMOplmOO));
        g6 g6Var = this.l844Z;
        if (g6Var != null) {
            synchronized (g6.class) {
                try {
                    NetworkCapabilities networkCapabilities = (NetworkCapabilities) g6Var.AAWjF6fH;
                    if (networkCapabilities != null) {
                        if (networkCapabilities.hasTransport(4)) {
                            j = 2;
                        } else if (((NetworkCapabilities) g6Var.AAWjF6fH).hasTransport(1)) {
                            j = 1;
                        } else if (((NetworkCapabilities) g6Var.AAWjF6fH).hasTransport(0)) {
                            j = 0;
                        }
                    }
                    j = -1;
                } finally {
                }
            }
            hashMap.put("nt", Long.valueOf(j));
        }
        e7 e7Var = this.UgSSdblux;
        hashMap.put("UI_vs", Long.valueOf(e7Var.ul9uLJUM ? e7Var.whjgU - e7Var.f6rOkeW : -1L));
        long j2 = e7Var.ezDzCv6;
        e7Var.ezDzCv6 = -1L;
        hashMap.put("vf", Long.valueOf(j2));
        return hashMap;
    }

    @Override // defpackage.lu0
    public final HashMap ul9uLJUM() {
        return f6rOkeW();
    }

    @Override // defpackage.lu0
    public final HashMap whjgU() {
        HashMap hashMap = new HashMap();
        hashMap.put("t", new Throwable());
        return hashMap;
    }
}
