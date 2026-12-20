package defpackage;

/* loaded from: classes.dex */
public final class MnRVUi {
    public final long AAWjF6fH;
    public final String ADIKda;
    public final String ETXmI;
    public final long HFMOOd6dn;
    public final boolean K9OlLG;
    public final String LyrUgTu;
    public final long QVd7WzeM;
    public final String UgSSdblux;
    public final boolean VqSO4Lt;
    public final long ezDzCv6;
    public final String f6rOkeW;
    public final long l844Z;
    public final long pCMOplmOO;
    public final long ul9uLJUM;
    public final wGMl1V wZgCypW;
    public final String whjgU;
    public final rMiNPd yzolvGg;

    public MnRVUi(String str, String str2, long j, long j2, long j3, String str3, long j4, long j5, String str4, long j6, long j7, String str5, rMiNPd rminpd, String str6, wGMl1V wgml1v, boolean Ads_z, boolean z2) {
        str.getClass();
        str2.getClass();
        rminpd.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = j;
        this.ul9uLJUM = j2;
        this.l844Z = j3;
        this.UgSSdblux = str3;
        this.HFMOOd6dn = j4;
        this.pCMOplmOO = j5;
        this.ADIKda = str4;
        this.AAWjF6fH = j6;
        this.QVd7WzeM = j7;
        this.ETXmI = str5;
        this.yzolvGg = rminpd;
        this.LyrUgTu = str6;
        this.wZgCypW = wgml1v;
        this.K9OlLG = Ads_z;
        this.VqSO4Lt = z2;
    }

    public final String AAWjF6fH() {
        return this.ADIKda;
    }

    public final long ADIKda() {
        return this.l844Z;
    }

    public final boolean HFMOOd6dn() {
        return this.VqSO4Lt;
    }

    public final long QVd7WzeM() {
        return this.AAWjF6fH;
    }

    public final long UgSSdblux() {
        return this.ul9uLJUM;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MnRVUi)) {
            return false;
        }
        MnRVUi mnRVUi = (MnRVUi) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, mnRVUi.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(this.whjgU, mnRVUi.whjgU) && FLGa5.ul9uLJUM(this.ezDzCv6, mnRVUi.ezDzCv6) && this.ul9uLJUM == mnRVUi.ul9uLJUM && this.l844Z == mnRVUi.l844Z && EffectDef_kpF3wsvz.efpUr(this.UgSSdblux, mnRVUi.UgSSdblux) && this.HFMOOd6dn == mnRVUi.HFMOOd6dn && this.pCMOplmOO == mnRVUi.pCMOplmOO && EffectDef_kpF3wsvz.efpUr(this.ADIKda, mnRVUi.ADIKda) && this.AAWjF6fH == mnRVUi.AAWjF6fH && this.QVd7WzeM == mnRVUi.QVd7WzeM && EffectDef_kpF3wsvz.efpUr(this.ETXmI, mnRVUi.ETXmI) && this.yzolvGg == mnRVUi.yzolvGg && EffectDef_kpF3wsvz.efpUr(this.LyrUgTu, mnRVUi.LyrUgTu) && EffectDef_kpF3wsvz.efpUr(this.wZgCypW, mnRVUi.wZgCypW) && this.K9OlLG == mnRVUi.K9OlLG && this.VqSO4Lt == mnRVUi.VqSO4Lt;
    }

    public final long ezDzCv6() {
        return this.HFMOOd6dn;
    }

    public final String f6rOkeW() {
        return this.UgSSdblux;
    }

    public final int hashCode() {
        int ETXmI = cJndfciT.ETXmI(this.f6rOkeW.hashCode() * 31, 31, this.whjgU);
        int i = FLGa5.LyrUgTu;
        int UgSSdblux = x81uH1X.UgSSdblux(this.l844Z, x81uH1X.UgSSdblux(this.ul9uLJUM, x81uH1X.UgSSdblux(this.ezDzCv6, ETXmI, 31), 31), 31);
        String str = this.UgSSdblux;
        int UgSSdblux2 = x81uH1X.UgSSdblux(this.pCMOplmOO, x81uH1X.UgSSdblux(this.HFMOOd6dn, (UgSSdblux + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.ADIKda;
        int UgSSdblux3 = x81uH1X.UgSSdblux(this.QVd7WzeM, x81uH1X.UgSSdblux(this.AAWjF6fH, (UgSSdblux2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        String str3 = this.ETXmI;
        int hashCode = (this.yzolvGg.hashCode() + ((UgSSdblux3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.LyrUgTu;
        int hashCode2 = (hashCode + (str4 == null ? 0 : str4.hashCode())) * 31;
        wGMl1V wgml1v = this.wZgCypW;
        return Boolean.hashCode(this.VqSO4Lt) + cJndfciT.yzolvGg((hashCode2 + (wgml1v != null ? wgml1v.hashCode() : 0)) * 31, 31, this.K9OlLG);
    }

    public final String l844Z() {
        return this.f6rOkeW;
    }

    public final String pCMOplmOO() {
        return this.whjgU;
    }

    public final String toString() {
        String AAWjF6fH = FLGa5.AAWjF6fH(this.ezDzCv6);
        StringBuilder kYyJL6z = H6OWkXZ5h.kYyJL6z("TimelineTrack(id=", this.f6rOkeW, ", name=", this.whjgU, ", color=");
        kYyJL6z.append(AAWjF6fH);
        kYyJL6z.append(", inPointMs=");
        kYyJL6z.append(this.ul9uLJUM);
        x81uH1X.rGxYDgGQl(kYyJL6z, ", outPointMs=", this.l844Z, ", audioPath=");
        kYyJL6z.append(this.UgSSdblux);
        kYyJL6z.append(", audioStartOffsetMs=");
        kYyJL6z.append(this.HFMOOd6dn);
        x81uH1X.rGxYDgGQl(kYyJL6z, ", audioSourceDurationMs=", this.pCMOplmOO, ", videoPath=");
        kYyJL6z.append(this.ADIKda);
        kYyJL6z.append(", videoStartOffsetMs=");
        kYyJL6z.append(this.AAWjF6fH);
        x81uH1X.rGxYDgGQl(kYyJL6z, ", videoSourceDurationMs=", this.QVd7WzeM, ", imagePath=");
        kYyJL6z.append(this.ETXmI);
        kYyJL6z.append(", type=");
        kYyJL6z.append(this.yzolvGg);
        kYyJL6z.append(", groupId=");
        kYyJL6z.append(this.LyrUgTu);
        kYyJL6z.append(", gate=");
        kYyJL6z.append(this.wZgCypW);
        kYyJL6z.append(", isScene=");
        kYyJL6z.append(this.K9OlLG);
        kYyJL6z.append(", labelled=");
        kYyJL6z.append(this.VqSO4Lt);
        kYyJL6z.append(")");
        return kYyJL6z.toString();
    }

    public final wGMl1V ul9uLJUM() {
        return this.wZgCypW;
    }

    public final long whjgU() {
        return this.pCMOplmOO;
    }
}
