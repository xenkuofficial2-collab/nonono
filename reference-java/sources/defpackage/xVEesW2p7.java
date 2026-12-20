package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class xVEesW2p7 {
    public final OeH2scV0n ezDzCv6;
    public final String f6rOkeW;
    public final DzgBfVgY l844Z;
    public final List ul9uLJUM;
    public final long whjgU;

    public xVEesW2p7(String str, long j, OeH2scV0n oeH2scV0n, List list, DzgBfVgY dzgBfVgY) {
        str.getClass();
        oeH2scV0n.getClass();
        this.f6rOkeW = str;
        this.whjgU = j;
        this.ezDzCv6 = oeH2scV0n;
        this.ul9uLJUM = list;
        this.l844Z = dzgBfVgY;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xVEesW2p7)) {
            return false;
        }
        xVEesW2p7 xveesw2p7 = (xVEesW2p7) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, xveesw2p7.f6rOkeW) && FLGa5.ul9uLJUM(this.whjgU, xveesw2p7.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, xveesw2p7.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, xveesw2p7.ul9uLJUM) && EffectDef_kpF3wsvz.efpUr(this.l844Z, xveesw2p7.l844Z);
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() * 31;
        int i = FLGa5.LyrUgTu;
        int l844Z = x81uH1X.l844Z((this.ezDzCv6.hashCode() + x81uH1X.UgSSdblux(this.whjgU, hashCode, 31)) * 31, this.ul9uLJUM, 31);
        DzgBfVgY dzgBfVgY = this.l844Z;
        return l844Z + (dzgBfVgY == null ? 0 : dzgBfVgY.hashCode());
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("EffectColorRowData(label=", this.f6rOkeW, ", color=", FLGa5.AAWjF6fH(this.whjgU), ", onClick=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", channelProps=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", enabledProp=");
        kYyJL6z.append(this.l844Z);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
