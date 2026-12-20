package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tzaMwI {
    public final String ezDzCv6;
    public final ArrayList f6rOkeW;
    public final String ul9uLJUM;
    public final ArrayList whjgU;

    public tzaMwI(ArrayList arrayList, ArrayList arrayList2, String str, String str2) {
        this.f6rOkeW = arrayList;
        this.whjgU = arrayList2;
        this.ezDzCv6 = str;
        this.ul9uLJUM = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tzaMwI)) {
            return false;
        }
        tzaMwI tzamwi = (tzaMwI) obj;
        return this.f6rOkeW.equals(tzamwi.f6rOkeW) && this.whjgU.equals(tzamwi.whjgU) && EffectDef_kpF3wsvz.efpUr(this.ezDzCv6, tzamwi.ezDzCv6) && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, tzamwi.ul9uLJUM);
    }

    public final int hashCode() {
        int hashCode = (this.whjgU.hashCode() + (this.f6rOkeW.hashCode() * 31)) * 31;
        String str = this.ezDzCv6;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.ul9uLJUM;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Face(corners=");
        sb.append(this.f6rOkeW);
        sb.append(", triangles=");
        sb.append(this.whjgU);
        sb.append(", smoothing=");
        return x81uH1X.wZgCypW(sb, this.ezDzCv6, ", material=", this.ul9uLJUM, ")");
    }
}
