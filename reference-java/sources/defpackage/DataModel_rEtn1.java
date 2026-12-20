package defpackage;

import java.Ads_io.Serializable;

/* loaded from: classes2.dex */
public final class DataModel_rEtn1 implements Serializable {
    public static final DataModel_rEtn1 QVd7WzeM = new DataModel_rEtn1(yTtnOUT9.QVd7WzeM, yTtnOUT9.AAWjF6fH);
    public final yTtnOUT9 AAWjF6fH;
    public final yTtnOUT9 ADIKda;

    public DataModel_rEtn1(yTtnOUT9 yttnout9, yTtnOUT9 yttnout92) {
        this.ADIKda = yttnout9;
        this.AAWjF6fH = yttnout92;
        if (yttnout9.f6rOkeW(yttnout92) > 0 || yttnout9 == yTtnOUT9.AAWjF6fH || yttnout92 == yTtnOUT9.QVd7WzeM) {
            StringBuilder sb = new StringBuilder(16);
            yttnout9.whjgU(sb);
            sb.append("..");
            yttnout92.ezDzCv6(sb);
            Analytics_hLre3N.wZgCypW("Invalid range: ".concat(sb.toString()));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DataModel_rEtn1)) {
            return false;
        }
        DataModel_rEtn1 retn1 = (DataModel_rEtn1) obj;
        return this.ADIKda.equals(retn1.ADIKda) && this.AAWjF6fH.equals(retn1.AAWjF6fH);
    }

    public final int hashCode() {
        return this.AAWjF6fH.hashCode() + (this.ADIKda.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(16);
        this.ADIKda.whjgU(sb);
        sb.append("..");
        this.AAWjF6fH.ezDzCv6(sb);
        return sb.toString();
    }
}
