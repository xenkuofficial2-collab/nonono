package defpackage;

/* loaded from: classes.dex */
public final class sO2FI {
    public Graphics_V1iwRXBMq AAWjF6fH;
    public RIs4oPKOG ADIKda;
    public int HFMOOd6dn;
    public kSKZv7 LyrUgTu;
    public boolean QVd7WzeM;
    public int UgSSdblux;
    public Cx6aSDZpW ezDzCv6;
    public String f6rOkeW;
    public boolean l844Z;
    public long rj2oTU;
    public int ul9uLJUM;
    public bf7HG wZgCypW;
    public k9aSAXlAz whjgU;
    public VOg2az yzolvGg;
    public long pCMOplmOO = SuNK6a7.f6rOkeW;
    public long ETXmI = 0;
    public long K9OlLG = WbezOwy.pCMOplmOO(0, 0, 0, 0);
    public int VqSO4Lt = -1;
    public int qLct9R1Ik = -1;

    public sO2FI(String str, k9aSAXlAz k9asaxlaz, Cx6aSDZpW cx6aSDZpW, int i, boolean Ads_z, int i2, int i3) {
        this.f6rOkeW = str;
        this.whjgU = k9asaxlaz;
        this.ezDzCv6 = cx6aSDZpW;
        this.ul9uLJUM = i;
        this.l844Z = Ads_z;
        this.UgSSdblux = i2;
        this.HFMOOd6dn = i3;
    }

    public static long UgSSdblux(sO2FI so2fi, long j, bf7HG bf7hg) {
        k9aSAXlAz k9asaxlaz = so2fi.whjgU;
        VOg2az vOg2az = so2fi.yzolvGg;
        RIs4oPKOG rIs4oPKOG = so2fi.ADIKda;
        rIs4oPKOG.getClass();
        VOg2az A05T2PMh = EffectDef_s4.A05T2PMh(vOg2az, bf7hg, k9asaxlaz, rIs4oPKOG, so2fi.ezDzCv6);
        so2fi.yzolvGg = A05T2PMh;
        return A05T2PMh.f6rOkeW(so2fi.HFMOOd6dn, j);
    }

    public final void ezDzCv6() {
        this.AAWjF6fH = null;
        this.LyrUgTu = null;
        this.wZgCypW = null;
        this.VqSO4Lt = -1;
        this.qLct9R1Ik = -1;
        this.K9OlLG = WbezOwy.pCMOplmOO(0, 0, 0, 0);
        this.ETXmI = 0L;
        this.QVd7WzeM = false;
    }

    public final int f6rOkeW(int i, bf7HG bf7hg) {
        int i2 = this.VqSO4Lt;
        int i3 = this.qLct9R1Ik;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long f6rOkeW = WbezOwy.f6rOkeW(0, i, 0, Integer.MAX_VALUE);
        if (this.HFMOOd6dn > 1) {
            f6rOkeW = UgSSdblux(this, f6rOkeW, bf7hg);
        }
        kSKZv7 l844Z = l844Z(bf7hg);
        long YjE2wtb2 = GLRender_Nah0nt.YjE2wtb2(f6rOkeW, this.l844Z, this.ul9uLJUM, l844Z.HFMOOd6dn());
        boolean Ads_z = this.l844Z;
        int i4 = this.ul9uLJUM;
        int i5 = this.UgSSdblux;
        int pCMOplmOO = EffectDef_s4NUsDJA4.pCMOplmOO(new Graphics_V1iwRXBMq((tfQrfllm9) l844Z, ((Ads_z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, YjE2wtb2).whjgU());
        int ADIKda = uj7tU9.ADIKda(f6rOkeW);
        if (pCMOplmOO < ADIKda) {
            pCMOplmOO = ADIKda;
        }
        this.VqSO4Lt = i;
        this.qLct9R1Ik = pCMOplmOO;
        return pCMOplmOO;
    }

    public final kSKZv7 l844Z(bf7HG bf7hg) {
        kSKZv7 kskzv7 = this.LyrUgTu;
        if (kskzv7 == null || bf7hg != this.wZgCypW || kskzv7.ezDzCv6()) {
            this.wZgCypW = bf7hg;
            String str = this.f6rOkeW;
            k9aSAXlAz K9OlLG = PoseTrack_RG1xsfDXV.K9OlLG(this.whjgU, bf7hg);
            RIs4oPKOG rIs4oPKOG = this.ADIKda;
            rIs4oPKOG.getClass();
            Cx6aSDZpW cx6aSDZpW = this.ezDzCv6;
            iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
            kskzv7 = new tfQrfllm9(str, K9OlLG, isrlw8zyg, isrlw8zyg, cx6aSDZpW, rIs4oPKOG);
        }
        this.LyrUgTu = kskzv7;
        return kskzv7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.AAWjF6fH != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) SuNK6a7.whjgU(this.pCMOplmOO));
        sb.append(", history=");
        return x81uH1X.ADIKda(this.rj2oTU, ", constraints=$)", sb);
    }

    public final void ul9uLJUM(RIs4oPKOG rIs4oPKOG) {
        long j;
        RIs4oPKOG rIs4oPKOG2 = this.ADIKda;
        if (rIs4oPKOG != null) {
            int i = SuNK6a7.whjgU;
            j = SuNK6a7.f6rOkeW(rIs4oPKOG.f6rOkeW(), rIs4oPKOG.QsFrG());
        } else {
            j = SuNK6a7.f6rOkeW;
        }
        if (rIs4oPKOG2 == null) {
            this.ADIKda = rIs4oPKOG;
            this.pCMOplmOO = j;
        } else if (rIs4oPKOG == null || this.pCMOplmOO != j) {
            this.ADIKda = rIs4oPKOG;
            this.pCMOplmOO = j;
            this.rj2oTU = (this.rj2oTU << 2) | 1;
            ezDzCv6();
        }
    }

    public final boolean whjgU(long j, bf7HG bf7hg) {
        kSKZv7 kskzv7;
        this.rj2oTU = (this.rj2oTU << 2) | 3;
        boolean Ads_z = true;
        long UgSSdblux = this.HFMOOd6dn > 1 ? UgSSdblux(this, j, bf7hg) : j;
        Graphics_V1iwRXBMq v1iwRXBMq = this.AAWjF6fH;
        boolean z2 = false;
        if (v1iwRXBMq != null && (kskzv7 = this.LyrUgTu) != null && !kskzv7.ezDzCv6() && bf7hg == this.wZgCypW && (uj7tU9.whjgU(UgSSdblux, this.K9OlLG) || (uj7tU9.pCMOplmOO(UgSSdblux) == uj7tU9.pCMOplmOO(this.K9OlLG) && uj7tU9.AAWjF6fH(UgSSdblux) == uj7tU9.AAWjF6fH(this.K9OlLG) && uj7tU9.HFMOOd6dn(UgSSdblux) >= v1iwRXBMq.whjgU() && !v1iwRXBMq.ul9uLJUM.ul9uLJUM))) {
            if (!uj7tU9.whjgU(UgSSdblux, this.K9OlLG)) {
                Graphics_V1iwRXBMq v1iwRXBMq2 = this.AAWjF6fH;
                v1iwRXBMq2.getClass();
                this.ETXmI = WbezOwy.ul9uLJUM(UgSSdblux, (EffectDef_s4NUsDJA4.pCMOplmOO(Math.min(v1iwRXBMq2.f6rOkeW.VqSO4Lt.ezDzCv6(), v1iwRXBMq2.ul9uLJUM())) << 32) | (EffectDef_s4NUsDJA4.pCMOplmOO(v1iwRXBMq2.whjgU()) & 4294967295L));
                if (this.ul9uLJUM == 3 || (((int) (r12 >> 32)) >= v1iwRXBMq2.ul9uLJUM() && ((int) (4294967295L & r12)) >= v1iwRXBMq2.whjgU())) {
                    Ads_z = false;
                }
                this.QVd7WzeM = Ads_z;
                this.K9OlLG = UgSSdblux;
            }
            return false;
        }
        kSKZv7 l844Z = l844Z(bf7hg);
        long YjE2wtb2 = GLRender_Nah0nt.YjE2wtb2(UgSSdblux, this.l844Z, this.ul9uLJUM, l844Z.HFMOOd6dn());
        boolean z3 = this.l844Z;
        int i = this.ul9uLJUM;
        int i2 = this.UgSSdblux;
        Graphics_V1iwRXBMq v1iwRXBMq3 = new Graphics_V1iwRXBMq((tfQrfllm9) l844Z, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, YjE2wtb2);
        this.K9OlLG = UgSSdblux;
        this.ETXmI = WbezOwy.ul9uLJUM(UgSSdblux, (EffectDef_s4NUsDJA4.pCMOplmOO(v1iwRXBMq3.whjgU()) & 4294967295L) | (EffectDef_s4NUsDJA4.pCMOplmOO(v1iwRXBMq3.ul9uLJUM()) << 32));
        if (this.ul9uLJUM != 3 && (((int) (r1 >> 32)) < v1iwRXBMq3.ul9uLJUM() || ((int) (r1 & 4294967295L)) < v1iwRXBMq3.whjgU())) {
            z2 = true;
        }
        this.QVd7WzeM = z2;
        this.AAWjF6fH = v1iwRXBMq3;
        return true;
    }
}
