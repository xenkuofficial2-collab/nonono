package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes.dex */
public final class E5iES5baC implements URTwCe9Pt, Serializable {
    public final qXZ6b AAWjF6fH;
    public final URTwCe9Pt ADIKda;

    public E5iES5baC(qXZ6b qxz6b, URTwCe9Pt uRTwCe9Pt) {
        uRTwCe9Pt.getClass();
        qxz6b.getClass();
        this.ADIKda = uRTwCe9Pt;
        this.AAWjF6fH = qxz6b;
    }

    @Override // defpackage.URTwCe9Pt
    public final Object AAWjF6fH(HZG6iE9 hZG6iE9, Object obj) {
        return hZG6iE9.invoke(this.ADIKda.AAWjF6fH(hZG6iE9, obj), this.AAWjF6fH);
    }

    @Override // defpackage.URTwCe9Pt
    public final qXZ6b O6GpiiET(uv2HvE uv2hve) {
        uv2hve.getClass();
        while (true) {
            qXZ6b O6GpiiET = this.AAWjF6fH.O6GpiiET(uv2hve);
            if (O6GpiiET != null) {
                return O6GpiiET;
            }
            URTwCe9Pt uRTwCe9Pt = this.ADIKda;
            if (!(uRTwCe9Pt instanceof E5iES5baC)) {
                return uRTwCe9Pt.O6GpiiET(uv2hve);
            }
            this = (E5iES5baC) uRTwCe9Pt;
        }
    }

    public final boolean equals(Object obj) {
        boolean Ads_z;
        if (this == obj) {
            return true;
        }
        if (obj instanceof E5iES5baC) {
            E5iES5baC e5iES5baC = (E5iES5baC) obj;
            int i = 2;
            E5iES5baC e5iES5baC2 = e5iES5baC;
            int i2 = 2;
            while (true) {
                URTwCe9Pt uRTwCe9Pt = e5iES5baC2.ADIKda;
                e5iES5baC2 = uRTwCe9Pt instanceof E5iES5baC ? (E5iES5baC) uRTwCe9Pt : null;
                if (e5iES5baC2 == null) {
                    break;
                }
                i2++;
            }
            E5iES5baC e5iES5baC3 = this;
            while (true) {
                URTwCe9Pt uRTwCe9Pt2 = e5iES5baC3.ADIKda;
                e5iES5baC3 = uRTwCe9Pt2 instanceof E5iES5baC ? (E5iES5baC) uRTwCe9Pt2 : null;
                if (e5iES5baC3 == null) {
                    break;
                }
                i++;
            }
            if (i2 == i) {
                while (true) {
                    qXZ6b qxz6b = this.AAWjF6fH;
                    if (!EffectDef_kpF3wsvz.efpUr(e5iES5baC.O6GpiiET(qxz6b.getKey()), qxz6b)) {
                        Ads_z = false;
                        break;
                    }
                    URTwCe9Pt uRTwCe9Pt3 = this.ADIKda;
                    if (!(uRTwCe9Pt3 instanceof E5iES5baC)) {
                        uRTwCe9Pt3.getClass();
                        qXZ6b qxz6b2 = (qXZ6b) uRTwCe9Pt3;
                        Ads_z = EffectDef_kpF3wsvz.efpUr(e5iES5baC.O6GpiiET(qxz6b2.getKey()), qxz6b2);
                        break;
                    }
                    this = (E5iES5baC) uRTwCe9Pt3;
                }
                if (Ads_z) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.AAWjF6fH.hashCode() + this.ADIKda.hashCode();
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt rGxYDgGQl(URTwCe9Pt uRTwCe9Pt) {
        uRTwCe9Pt.getClass();
        return uRTwCe9Pt == eNIMli.ADIKda ? this : (URTwCe9Pt) uRTwCe9Pt.AAWjF6fH(new EffectDef_XjXER(15), this);
    }

    public final String toString() {
        return lwH0w.K9OlLG(new StringBuilder("["), (String) AAWjF6fH(new EffectDef_bnwYWoiN(6, (byte) 0), ""), ']');
    }

    @Override // defpackage.URTwCe9Pt
    public final URTwCe9Pt yzolvGg(uv2HvE uv2hve) {
        uv2hve.getClass();
        qXZ6b qxz6b = this.AAWjF6fH;
        qXZ6b O6GpiiET = qxz6b.O6GpiiET(uv2hve);
        URTwCe9Pt uRTwCe9Pt = this.ADIKda;
        if (O6GpiiET != null) {
            return uRTwCe9Pt;
        }
        URTwCe9Pt yzolvGg = uRTwCe9Pt.yzolvGg(uv2hve);
        return yzolvGg == uRTwCe9Pt ? this : yzolvGg == eNIMli.ADIKda ? qxz6b : new E5iES5baC(qxz6b, yzolvGg);
    }
}
