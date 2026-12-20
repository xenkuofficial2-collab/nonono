package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class UrnQF9PpA implements DzgBfVgY {
    public final dLG4I AAWjF6fH;
    public final String ADIKda;
    public final String HFMOOd6dn;
    public final DataModel_yluye UgSSdblux;
    public final String ezDzCv6;
    public final String f6rOkeW;
    public final OeH2scV0n l844Z;
    public final boolean pCMOplmOO;
    public final yLL1s ul9uLJUM;
    public final String whjgU;

    public UrnQF9PpA(String str, String str2, String str3, yLL1s yll1s, OeH2scV0n oeH2scV0n) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        oeH2scV0n.getClass();
        this.f6rOkeW = str;
        this.whjgU = str2;
        this.ezDzCv6 = str3;
        this.ul9uLJUM = yll1s;
        this.l844Z = oeH2scV0n;
        DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str);
        this.UgSSdblux = vm8bbaTX;
        this.HFMOOd6dn = EffectDef_vg0.A05T2PMh(str);
        DataModel_yluye pCMOplmOO = QZ1oqTZB.pCMOplmOO(str);
        String str4 = pCMOplmOO != null ? (String) pCMOplmOO.AAWjF6fH : null;
        boolean Ads_z = vm8bbaTX != null || (str4 != null && str4.startsWith("rot."));
        this.pCMOplmOO = Ads_z;
        this.ADIKda = str;
        this.AAWjF6fH = Ads_z ? new eLrpWci2(1) : EffectDef_kpF3wsvz.efpUr(str4, "weight") ? new eLrpWci2(2) : new eLrpWci2(3);
    }

    @Override // defpackage.DzgBfVgY
    public final ZD4P9q AAWjF6fH() {
        if (this.pCMOplmOO) {
            return ZD4P9q.l844Z;
        }
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ADIKda() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    @Override // defpackage.DzgBfVgY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int ETXmI(long j) {
        float f;
        ry1BxVJE6 ry1bxvje6 = (ry1BxVJE6) this.l844Z.f6rOkeW();
        float f2 = TimelineKeyframeEngine.ezDzCv6;
        DataModel_yluye yluyeVar = this.UgSSdblux;
        if (yluyeVar != null) {
            PoseTrack_wD4niY6G VIhQS3 = Timeline_t78RT.VIhQS3(ModelVideoImportPipeline.WfEYtijf(ry1bxvje6.f6rOkeW, ry1bxvje6.ezDzCv6, ry1bxvje6.ul9uLJUM), ry1bxvje6.f6rOkeW.f6rOkeW, ry1bxvje6.whjgU, (String) yluyeVar.ADIKda, j, ry1bxvje6.l844Z);
            Float f3 = null;
            H2ruV h2ruV = VIhQS3 != null ? VIhQS3.whjgU : null;
            char charValue = ((Character) yluyeVar.AAWjF6fH).charValue();
            if (charValue == 'x') {
                if (h2ruV != null) {
                    f = h2ruV.f6rOkeW;
                    f3 = Float.valueOf(f);
                }
                if (f3 != null) {
                }
            } else if (charValue != 'y') {
                if (h2ruV != null) {
                    f = h2ruV.ezDzCv6;
                    f3 = Float.valueOf(f);
                }
                if (f3 != null) {
                    f2 = f3.floatValue();
                }
            } else {
                if (h2ruV != null) {
                    f = h2ruV.whjgU;
                    f3 = Float.valueOf(f);
                }
                if (f3 != null) {
                }
            }
        } else {
            Model3D_eCfmV ecfmv = Timeline_t78RT.pCMOplmOO(ModelVideoImportPipeline.WfEYtijf(ry1bxvje6.f6rOkeW, ry1bxvje6.ezDzCv6, ry1bxvje6.ul9uLJUM), ry1bxvje6.f6rOkeW.f6rOkeW, ry1bxvje6.whjgU, j, false, ry1bxvje6.l844Z).f6rOkeW;
            String str = this.HFMOOd6dn;
            if (str != null) {
                f2 = ecfmv.CaRhJh1(str);
            } else {
                Float f4 = (Float) ecfmv.l844Z.get(this.f6rOkeW);
                if (f4 != null) {
                    f2 = f4.floatValue();
                }
            }
        }
        int JYycKj = ModelVideoImportPipeline.JYycKj(f2);
        yLL1s yll1s = this.ul9uLJUM;
        return EffectDef_p54LN8d.Nz1TwXGk(JYycKj, yll1s.ADIKda, yll1s.AAWjF6fH);
    }

    @Override // defpackage.DzgBfVgY
    public final String HFMOOd6dn() {
        return null;
    }

    @Override // defpackage.DzgBfVgY
    public final void K9OlLG(long j, long j2) {
        ((ry1BxVJE6) this.l844Z.f6rOkeW()).f6rOkeW(new Graphics_EP5YqZ(DepthMeshTextureRenderer.jFnKp(j, j2, O6GpiiET()), 21, this));
    }

    @Override // defpackage.DzgBfVgY
    public final boolean LyrUgTu() {
        return true;
    }

    public final List O6GpiiET() {
        ry1BxVJE6 ry1bxvje6 = (ry1BxVJE6) this.l844Z.f6rOkeW();
        return ry1bxvje6.ezDzCv6.ADIKda(ry1bxvje6.f6rOkeW.f6rOkeW, this.f6rOkeW);
    }

    @Override // defpackage.DzgBfVgY
    public final void QVd7WzeM() {
        ((ry1BxVJE6) this.l844Z.f6rOkeW()).ADIKda.invoke(this.f6rOkeW, this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final boolean UgSSdblux() {
        return true;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean VqSO4Lt(long j, long j2) {
        return DepthMeshTextureRenderer.jFnKp(j, j2, O6GpiiET()) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.DzgBfVgY
    public final void f6rOkeW(int i, long j) {
        ((ry1BxVJE6) this.l844Z.f6rOkeW()).f6rOkeW(new SQn3bu(this, i, 3));
    }

    @Override // defpackage.DzgBfVgY
    public final dLG4I getDisplayText() {
        return this.AAWjF6fH;
    }

    @Override // defpackage.DzgBfVgY
    public final Object getKey() {
        return this.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final String getLabel() {
        return this.whjgU;
    }

    @Override // defpackage.DzgBfVgY
    public final List getOptions() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean l844Z() {
        ry1BxVJE6 ry1bxvje6 = (ry1BxVJE6) this.l844Z.f6rOkeW();
        return ry1bxvje6.ul9uLJUM.whjgU(ry1bxvje6.f6rOkeW.f6rOkeW, this.f6rOkeW) != null;
    }

    @Override // defpackage.DzgBfVgY
    public final boolean pCMOplmOO() {
        return !O6GpiiET().isEmpty();
    }

    @Override // defpackage.DzgBfVgY
    public final boolean qLct9R1Ik() {
        return this.pCMOplmOO;
    }

    @Override // defpackage.DzgBfVgY
    public final yLL1s rGxYDgGQl() {
        return this.ul9uLJUM;
    }

    @Override // defpackage.DzgBfVgY
    public final void rj2oTU() {
    }

    @Override // defpackage.DzgBfVgY
    public final void ul9uLJUM() {
        ((ry1BxVJE6) this.l844Z.f6rOkeW()).AAWjF6fH.invoke(this.f6rOkeW, this.ezDzCv6);
    }

    @Override // defpackage.DzgBfVgY
    public final List wZgCypW() {
        return iSrlW8ZYG.ADIKda;
    }

    @Override // defpackage.DzgBfVgY
    public final int whjgU() {
        return 0;
    }

    @Override // defpackage.DzgBfVgY
    public final xvIt4wS4 yzolvGg() {
        return xvIt4wS4.ADIKda;
    }
}
