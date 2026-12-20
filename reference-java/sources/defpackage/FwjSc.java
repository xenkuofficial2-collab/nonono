package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class FwjSc {
    public final long AAWjF6fH;
    public final List ADIKda;
    public final long ETXmI;
    public final String HFMOOd6dn;
    public final boolean QVd7WzeM;
    public final String UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final String l844Z;
    public final ARK7g pCMOplmOO;
    public final int ul9uLJUM;
    public final String whjgU;
    public final String yzolvGg;

    public FwjSc(String str, String str2, String str3, int i, String str4, String str5, String str6, ARK7g aRK7g, List list, long j, boolean Ads_z, long j2, String str7) {
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = i;
        this.l844Z = str4;
        this.UgSSdblux = str5;
        this.HFMOOd6dn = str6;
        this.pCMOplmOO = aRK7g;
        this.ADIKda = list;
        this.AAWjF6fH = j;
        this.QVd7WzeM = Ads_z;
        this.ETXmI = j2;
        this.yzolvGg = str7;
    }

    public static FwjSc f6rOkeW(FwjSc fwjSc, boolean Ads_z, long j, String str, int i) {
        String str2 = fwjSc.f6rOkeW;
        String str3 = fwjSc.whjgU;
        String str4 = fwjSc.ezDzCv6;
        int i2 = fwjSc.ul9uLJUM;
        String str5 = fwjSc.l844Z;
        String str6 = fwjSc.UgSSdblux;
        String str7 = fwjSc.HFMOOd6dn;
        ARK7g aRK7g = fwjSc.pCMOplmOO;
        List list = fwjSc.ADIKda;
        long j2 = fwjSc.AAWjF6fH;
        boolean z2 = (i & 1024) != 0 ? fwjSc.QVd7WzeM : Ads_z;
        long j3 = (i & 2048) != 0 ? fwjSc.ETXmI : j;
        String str8 = (i & 4096) != 0 ? fwjSc.yzolvGg : str;
        fwjSc.getClass();
        return new FwjSc(str2, str3, str4, i2, str5, str6, str7, aRK7g, list, j2, z2, j3, str8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FwjSc)) {
            return false;
        }
        FwjSc fwjSc = (FwjSc) obj;
        return this.f6rOkeW.equals(fwjSc.f6rOkeW) && this.whjgU.equals(fwjSc.whjgU) && this.ezDzCv6.equals(fwjSc.ezDzCv6) && this.ul9uLJUM == fwjSc.ul9uLJUM && this.l844Z.equals(fwjSc.l844Z) && this.UgSSdblux.equals(fwjSc.UgSSdblux) && EffectDef_kpF3wsvz.efpUr(this.HFMOOd6dn, fwjSc.HFMOOd6dn) && this.pCMOplmOO == fwjSc.pCMOplmOO && this.ADIKda.equals(fwjSc.ADIKda) && this.AAWjF6fH == fwjSc.AAWjF6fH && this.QVd7WzeM == fwjSc.QVd7WzeM && this.ETXmI == fwjSc.ETXmI && EffectDef_kpF3wsvz.efpUr(this.yzolvGg, fwjSc.yzolvGg);
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(cJndfciT.ETXmI(lwH0w.ezDzCv6(this.ul9uLJUM, cJndfciT.ETXmI(cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU), 31, this.ezDzCv6), 31), 31, this.l844Z), 31, this.UgSSdblux);
        String str = this.HFMOOd6dn;
        int UgSSdblux = x81uH1X.UgSSdblux(this.ETXmI, cJndfciT.yzolvGg(x81uH1X.UgSSdblux(this.AAWjF6fH, x81uH1X.l844Z((this.pCMOplmOO.hashCode() + ((ETXmI + (str == null ? 0 : str.hashCode())) * 31)) * 31, this.ADIKda, 31), 31), 31, this.QVd7WzeM), 31);
        String str2 = this.yzolvGg;
        return UgSSdblux + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("PluginPackInfo(packId=", this.f6rOkeW, ", name=", this.whjgU, ", version=");
        kYyJL6z.append(this.ezDzCv6);
        kYyJL6z.append(", versionCode=");
        kYyJL6z.append(this.ul9uLJUM);
        kYyJL6z.append(", author=");
        x81uH1X.O6GpiiET(kYyJL6z, this.l844Z, ", description=", this.UgSSdblux, ", license=");
        kYyJL6z.append(this.HFMOOd6dn);
        kYyJL6z.append(", trust=");
        kYyJL6z.append(this.pCMOplmOO);
        kYyJL6z.append(", effects=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", sizeBytes=");
        kYyJL6z.append(this.AAWjF6fH);
        kYyJL6z.append(", enabled=");
        kYyJL6z.append(this.QVd7WzeM);
        kYyJL6z.append(", installedAtMs=");
        kYyJL6z.append(this.ETXmI);
        kYyJL6z.append(", iconPath=");
        kYyJL6z.append(this.yzolvGg);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }
}
