package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class eLnf0x5Z {
    public final Boolean ezDzCv6;
    public final boolean f6rOkeW;
    public final int l844Z;
    public final String ul9uLJUM;
    public final List whjgU;

    public eLnf0x5Z(boolean Ads_z, List list, Boolean bool, String str, int i) {
        this.f6rOkeW = Ads_z;
        this.whjgU = list;
        this.ezDzCv6 = bool;
        this.ul9uLJUM = str;
        this.l844Z = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eLnf0x5Z)) {
            return false;
        }
        eLnf0x5Z elnf0x5z = (eLnf0x5Z) obj;
        return this.f6rOkeW == elnf0x5z.f6rOkeW && this.whjgU.equals(elnf0x5z.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, elnf0x5z.ezDzCv6) && this.ul9uLJUM.equals(elnf0x5z.ul9uLJUM) && this.l844Z == elnf0x5z.l844Z;
    }

    public final int hashCode() {
        int l844Z = x81uH1X.l844Z(Boolean.hashCode(this.f6rOkeW) * 31, this.whjgU, 31);
        Boolean bool = this.ezDzCv6;
        return Integer.hashCode(this.l844Z) + cJndfciT.ETXmI((l844Z + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.ul9uLJUM);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Facts(vbr=");
        sb.append(this.f6rOkeW);
        sb.append(", highLevels=");
        sb.append(this.whjgU);
        sb.append(", sizeSupported=");
        sb.append(this.ezDzCv6);
        sb.append(", codecName=");
        sb.append(this.ul9uLJUM);
        sb.append(", bitRate=");
        return lwH0w.QVd7WzeM(")", this.l844Z, sb);
    }
}
