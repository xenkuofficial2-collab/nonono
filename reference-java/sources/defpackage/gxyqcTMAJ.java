package defpackage;

/* loaded from: classes.dex */
public final class gxyqcTMAJ {
    public final float ezDzCv6;
    public final m9fuUr f6rOkeW;
    public final float l844Z;
    public final b828m ul9uLJUM;
    public final float whjgU;

    public gxyqcTMAJ(m9fuUr m9fuur, float f, float f2, b828m b828mVar, float f3) {
        this.f6rOkeW = m9fuur;
        this.whjgU = f;
        this.ezDzCv6 = f2;
        this.ul9uLJUM = b828mVar;
        this.l844Z = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gxyqcTMAJ)) {
            return false;
        }
        gxyqcTMAJ gxyqctmaj = (gxyqcTMAJ) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW, gxyqctmaj.f6rOkeW) && Float.compare(this.whjgU, gxyqctmaj.whjgU) == 0 && Float.compare(this.ezDzCv6, gxyqctmaj.ezDzCv6) == 0 && EffectDef_kpF3wsvz.efpUr(this.ul9uLJUM, gxyqctmaj.ul9uLJUM) && Float.compare(this.l844Z, gxyqctmaj.l844Z) == 0;
    }

    public final m9fuUr ezDzCv6(m9fuUr m9fuur, float f, float f2, b828m b828mVar) {
        m9fuur.getClass();
        return PoseTrack_ATPsxy9L.wZgCypW(this.f6rOkeW, this.whjgU, this.ezDzCv6, m9fuur, f, f2, this.ul9uLJUM, b828mVar, this.l844Z);
    }

    public final DataModel_yluye f6rOkeW(float f, float f2) {
        m9fuUr m9fuur = this.f6rOkeW;
        float f3 = m9fuur.ADIKda;
        b828m b828mVar = this.ul9uLJUM;
        return PoseTrack_ATPsxy9L.j8bBm6Bc(m9fuur, this.whjgU, this.ezDzCv6, f, f2, b828mVar, f3 + (b828mVar != null ? b828mVar.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6));
    }

    public final int hashCode() {
        int whjgU = lwH0w.whjgU(this.ezDzCv6, lwH0w.whjgU(this.whjgU, this.f6rOkeW.hashCode() * 31, 31), 31);
        b828m b828mVar = this.ul9uLJUM;
        return Float.hashCode(this.l844Z) + ((whjgU + (b828mVar == null ? 0 : b828mVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParentFrame(world=");
        sb.append(this.f6rOkeW);
        sb.append(", width=");
        sb.append(this.whjgU);
        sb.append(", height=");
        sb.append(this.ezDzCv6);
        sb.append(", pivot=");
        sb.append(this.ul9uLJUM);
        sb.append(", scaleZ=");
        return H6OWkXZ5h.v1apS(sb, this.l844Z, ")");
    }

    public final m9fuUr whjgU(m9fuUr m9fuur, float f, float f2, b828m b828mVar) {
        float[] VqSO4Lt;
        m9fuUr m9fuur2 = this.f6rOkeW;
        m9fuur2.getClass();
        float f3 = m9fuur.l844Z;
        float f4 = m9fuur.QVd7WzeM;
        float f5 = m9fuur.AAWjF6fH;
        float efpUr = PoseTrack_ATPsxy9L.efpUr(m9fuur.HFMOOd6dn, f, b828mVar != null ? Float.valueOf(b828mVar.f6rOkeW) : null);
        float efpUr2 = PoseTrack_ATPsxy9L.efpUr(m9fuur.pCMOplmOO, f2, b828mVar != null ? Float.valueOf(b828mVar.whjgU) : null);
        float f6 = b828mVar != null ? b828mVar.ezDzCv6 : TimelineKeyframeEngine.ezDzCv6;
        float UI_f7 = m9fuur.f6rOkeW + efpUr;
        float f8 = m9fuur2.f6rOkeW;
        float Ads_f9 = m9fuur2.HFMOOd6dn;
        b828m b828mVar2 = this.ul9uLJUM;
        float[] fArr = {UI_f7 - (PoseTrack_ATPsxy9L.efpUr(Ads_f9, this.whjgU, b828mVar2 != null ? Float.valueOf(b828mVar2.f6rOkeW) : null) + f8), (m9fuur.whjgU + efpUr2) - (PoseTrack_ATPsxy9L.efpUr(m9fuur2.pCMOplmOO, this.ezDzCv6, b828mVar2 != null ? Float.valueOf(b828mVar2.whjgU) : null) + m9fuur2.whjgU), (m9fuur2.ADIKda + (b828mVar2 != null ? b828mVar2.ezDzCv6 : 0.0f)) - (m9fuur.ADIKda + f6)};
        PoseTrack_ATPsxy9L.lfEweIeJ(fArr, m9fuur2);
        float f10 = m9fuur2.AAWjF6fH;
        float f11 = m9fuur2.l844Z;
        float f12 = m9fuur2.QVd7WzeM;
        if (f10 == TimelineKeyframeEngine.ezDzCv6 && f12 == TimelineKeyframeEngine.ezDzCv6) {
            VqSO4Lt = new float[]{f5 - f10, f4 - f12, f3 - f11};
        } else {
            double[] rj2oTU = PoseTrack_ATPsxy9L.rj2oTU(f10, f12, f11);
            VqSO4Lt = PoseTrack_ATPsxy9L.VqSO4Lt(PoseTrack_ATPsxy9L.nccOKIk2y(new double[]{rj2oTU[0], rj2oTU[3], rj2oTU[6], rj2oTU[1], rj2oTU[4], rj2oTU[7], rj2oTU[2], rj2oTU[5], rj2oTU[8]}, PoseTrack_ATPsxy9L.rj2oTU(f5, f4, f3)));
        }
        float f13 = m9fuur2.ezDzCv6;
        if (f13 == TimelineKeyframeEngine.ezDzCv6) {
            f13 = 1.0E-4f;
        }
        float f14 = m9fuur2.ul9uLJUM;
        if (f14 == TimelineKeyframeEngine.ezDzCv6) {
            f14 = 1.0E-4f;
        }
        float f15 = this.l844Z;
        return m9fuUr.f6rOkeW(m9fuur, (fArr[0] / f13) - efpUr, (fArr[1] / f14) - efpUr2, m9fuur.ezDzCv6 / f13, m9fuur.ul9uLJUM / f14, VqSO4Lt[2], TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ((-fArr[2]) / (f15 != TimelineKeyframeEngine.ezDzCv6 ? f15 : 1.0E-4f)) - f6, VqSO4Lt[0], VqSO4Lt[1], 224);
    }
}
