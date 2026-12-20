package defpackage;

/* loaded from: classes.dex */
public final class WTz79Z {
    public final H2ruV ezDzCv6;
    public final String f6rOkeW;
    public final H2ruV l844Z;
    public final float ul9uLJUM;
    public final String whjgU;

    public WTz79Z(String str, String str2, H2ruV h2ruV, float f, H2ruV h2ruV2) {
        str.getClass();
        str2.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = h2ruV;
        this.ul9uLJUM = f;
        this.l844Z = h2ruV2;
        int length = str.length();
        if (1 <= length && length < 17) {
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (('a' > charAt || charAt >= '{') && ('0' > charAt || charAt >= ':')) {
                        break;
                    } else {
                        i++;
                    }
                } else if (str2.length() > 0) {
                    for (int i2 = 0; i2 < str2.length(); i2++) {
                        if (Character.isDigit(str2.charAt(i2))) {
                        }
                    }
                    if (Math.abs(h2ruV.f6rOkeW) > Float.MAX_VALUE || Math.abs(h2ruV.whjgU) > Float.MAX_VALUE || Math.abs(h2ruV.ezDzCv6) > Float.MAX_VALUE) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        throw null;
                    }
                    if (h2ruV2 != null && (Math.abs(h2ruV2.f6rOkeW) > Float.MAX_VALUE || Math.abs(h2ruV2.whjgU) > Float.MAX_VALUE || Math.abs(h2ruV2.ezDzCv6) > Float.MAX_VALUE)) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        throw null;
                    }
                    if (Math.abs(f) > Float.MAX_VALUE || f <= TimelineKeyframeEngine.ezDzCv6 || f > 20000.0f) {
                        Analytics_hLre3N.wZgCypW("Failed requirement.");
                        throw null;
                    }
                    return;
                }
            }
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public static WTz79Z f6rOkeW(WTz79Z wTz79Z, String str, H2ruV h2ruV, float f, H2ruV h2ruV2, int i) {
        String str2 = str;
        String str3 = wTz79Z.f6rOkeW;
        if ((i & 2) != 0) {
            str2 = wTz79Z.whjgU;
        }
        if ((i & 4) != 0) {
            h2ruV = wTz79Z.ezDzCv6;
        }
        if ((i & 16) != 0) {
            h2ruV2 = wTz79Z.l844Z;
        }
        str3.getClass();
        str2.getClass();
        H2ruV h2ruV3 = h2ruV;
        return new WTz79Z(str3, str2, h2ruV3, f, h2ruV2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WTz79Z)) {
            return false;
        }
        WTz79Z wTz79Z = (WTz79Z) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, wTz79Z.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, wTz79Z.whjgU) && this.ezDzCv6.equals(wTz79Z.ezDzCv6) && Float.compare(this.ul9uLJUM, wTz79Z.ul9uLJUM) == 0 && EffectDef_kpF3wsvz.efpUr(this.l844Z, wTz79Z.l844Z);
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.ul9uLJUM, lwH0w.l844Z(this.ezDzCv6, cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31), 31);
        H2ruV h2ruV = this.l844Z;
        return whjgU + (h2ruV == null ? 0 : h2ruV.hashCode());
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("ModelSpringCollider(id=", this.f6rOkeW, ", bone=", this.whjgU, ", offset=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", radius=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", tail=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
