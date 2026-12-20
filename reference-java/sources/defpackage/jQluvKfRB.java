package defpackage;

/* loaded from: classes.dex */
public final class jQluvKfRB implements GLtNW {
    public boolean AAWjF6fH;
    public final DataModel_rDGEZzxE ADIKda;
    public final DataModel_rDGEZzxE ETXmI;
    public final float[] HFMOOd6dn;
    public final DataModel_j7erPF K9OlLG;
    public final DataModel_V5wTnZ LyrUgTu;
    public final DataModel_rDGEZzxE QVd7WzeM;
    public final boolean UgSSdblux = true;
    public final DataModel_j7erPF VqSO4Lt;
    public final XDGk235gC ezDzCv6;
    public final int f6rOkeW;
    public dLG4I l844Z;
    public final DataModel_rDGEZzxE pCMOplmOO;
    public final DXIEHE qLct9R1Ik;
    public final LhQ5LrUVs rj2oTU;
    public final DataModel_j7erPF ul9uLJUM;
    public final G6YF8r wZgCypW;
    public OeH2scV0n whjgU;
    public final m2OfPOg7 yzolvGg;

    public jQluvKfRB(float f, int i, OeH2scV0n oeH2scV0n, XDGk235gC xDGk235gC) {
        float[] fArr;
        this.f6rOkeW = i;
        this.whjgU = oeH2scV0n;
        this.ezDzCv6 = xDGk235gC;
        this.ul9uLJUM = new DataModel_j7erPF(f);
        int i2 = 0;
        if (i == 0) {
            fArr = new float[0];
        } else {
            int i3 = i + 2;
            float[] fArr2 = new float[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                fArr2[i4] = i4 / (i + 1);
            }
            fArr = fArr2;
        }
        this.HFMOOd6dn = fArr;
        this.pCMOplmOO = new DataModel_rDGEZzxE(0);
        this.ADIKda = new DataModel_rDGEZzxE(0);
        this.QVd7WzeM = new DataModel_rDGEZzxE(0);
        this.ETXmI = new DataModel_rDGEZzxE(0);
        this.yzolvGg = m2OfPOg7.AAWjF6fH;
        this.LyrUgTu = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);
        this.wZgCypW = new G6YF8r(i2, this);
        XDGk235gC xDGk235gC2 = this.ezDzCv6;
        float floatValue = ((Number) xDGk235gC2.UgSSdblux()).floatValue();
        float floatValue2 = ((Number) xDGk235gC2.pCMOplmOO()).floatValue() - floatValue;
        this.K9OlLG = new DataModel_j7erPF(AudioDecodeAAC_Merged.Nz1TwXGk(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, EffectDef_p54LN8d.j8bBm6Bc(floatValue2 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : (f - floatValue) / floatValue2, TimelineKeyframeEngine.ezDzCv6, 1.0f)));
        this.VqSO4Lt = new DataModel_j7erPF(TimelineKeyframeEngine.ezDzCv6);
        this.qLct9R1Ik = new DXIEHE(2, this);
        this.rj2oTU = new LhQ5LrUVs();
    }

    public final float ezDzCv6() {
        XDGk235gC xDGk235gC = this.ezDzCv6;
        float floatValue = ((Number) xDGk235gC.UgSSdblux()).floatValue();
        float floatValue2 = ((Number) xDGk235gC.pCMOplmOO()).floatValue() - floatValue;
        return EffectDef_p54LN8d.j8bBm6Bc(floatValue2 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : (EffectDef_p54LN8d.j8bBm6Bc(this.ul9uLJUM.HFMOOd6dn(), ((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue()) - floatValue) / floatValue2, TimelineKeyframeEngine.ezDzCv6, 1.0f);
    }

    @Override // defpackage.GLtNW
    public final Object f6rOkeW(WorkMgr_AkL4EL2G4 akL4EL2G4, cHE35Yq3 che35yq3) {
        Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new Graphics_cGuGna(this, akL4EL2G4, (Skjdi) null, 16), che35yq3);
        return AAWjF6fH == cHVQD.ADIKda ? AAWjF6fH : RHta768t.f6rOkeW;
    }

    public final void ul9uLJUM(float f) {
        if (this.UgSSdblux) {
            XDGk235gC xDGk235gC = this.ezDzCv6;
            f = PoseTrack_jBGSIfX.l844Z(EffectDef_p54LN8d.j8bBm6Bc(f, ((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue()), ((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue(), this.HFMOOd6dn);
        }
        this.ul9uLJUM.ADIKda(f);
    }

    public final void whjgU(float f) {
        float max;
        float min;
        if (this.yzolvGg == m2OfPOg7.ADIKda) {
            float HFMOOd6dn = this.ADIKda.HFMOOd6dn();
            DataModel_rDGEZzxE rdgezzxe = this.ETXmI;
            max = Math.max(HFMOOd6dn - (rdgezzxe.HFMOOd6dn() / 2.0f), TimelineKeyframeEngine.ezDzCv6);
            min = Math.min(rdgezzxe.HFMOOd6dn() / 2.0f, max);
        } else {
            float HFMOOd6dn2 = this.pCMOplmOO.HFMOOd6dn();
            DataModel_rDGEZzxE rdgezzxe2 = this.QVd7WzeM;
            max = Math.max(HFMOOd6dn2 - (rdgezzxe2.HFMOOd6dn() / 2.0f), TimelineKeyframeEngine.ezDzCv6);
            min = Math.min(rdgezzxe2.HFMOOd6dn() / 2.0f, max);
        }
        DataModel_j7erPF j7erpf = this.K9OlLG;
        float HFMOOd6dn3 = j7erpf.HFMOOd6dn() + f;
        DataModel_j7erPF j7erpf2 = this.VqSO4Lt;
        j7erpf.ADIKda(j7erpf2.HFMOOd6dn() + HFMOOd6dn3);
        j7erpf2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
        float l844Z = PoseTrack_jBGSIfX.l844Z(j7erpf.HFMOOd6dn(), min, max, this.HFMOOd6dn);
        XDGk235gC xDGk235gC = this.ezDzCv6;
        float f2 = max - min;
        float Nz1TwXGk = AudioDecodeAAC_Merged.Nz1TwXGk(((Number) xDGk235gC.UgSSdblux()).floatValue(), ((Number) xDGk235gC.pCMOplmOO()).floatValue(), EffectDef_p54LN8d.j8bBm6Bc(f2 == TimelineKeyframeEngine.ezDzCv6 ? 0.0f : (l844Z - min) / f2, TimelineKeyframeEngine.ezDzCv6, 1.0f));
        if (Nz1TwXGk == this.ul9uLJUM.HFMOOd6dn()) {
            return;
        }
        dLG4I dlg4i = this.l844Z;
        if (dlg4i != null) {
            dlg4i.invoke(Float.valueOf(Nz1TwXGk));
        } else {
            ul9uLJUM(Nz1TwXGk);
        }
    }
}
