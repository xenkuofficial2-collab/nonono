package defpackage;

/* loaded from: classes.dex */
public final class zLHhCh0Gf extends WPeoRG implements aj1jH7bH9, zDXvvp {
    public PgWMtC LjzdkTaiR;
    public boolean kYyJL6z;

    public static final G47j96X SVzd8(zLHhCh0Gf zlhhch0gf, S5IhT s5IhT, Ws0Rd ws0Rd) {
        G47j96X g47j96X;
        if (zlhhch0gf.v1apS && zlhhch0gf.kYyJL6z) {
            S5IhT oi1me3gJ = EffectDef_ts0.oi1me3gJ(zlhhch0gf);
            if (!s5IhT.VlVBNV4cW().v1apS) {
                s5IhT = null;
            }
            if (s5IhT != null && (g47j96X = (G47j96X) ws0Rd.f6rOkeW()) != null) {
                return g47j96X.ADIKda(oi1me3gJ.NypfFTf(s5IhT, false).ul9uLJUM());
            }
        }
        return null;
    }

    @Override // defpackage.aj1jH7bH9
    public final Object BeCsUfuE(S5IhT s5IhT, Ws0Rd ws0Rd, ZoQjxgQI zoQjxgQI) {
        Object AAWjF6fH = EffectDef_VVuLd.AAWjF6fH(new UylqocfV(this, s5IhT, ws0Rd, new GLRender_Liogb(1, this, s5IhT, ws0Rd), null, 0), zoQjxgQI);
        return AAWjF6fH == cHVQD.ADIKda ? AAWjF6fH : RHta768t.f6rOkeW;
    }

    @Override // defpackage.zDXvvp
    public final void K9OlLG(HCC68jVF hCC68jVF) {
        this.kYyJL6z = true;
    }

    @Override // defpackage.WPeoRG
    public final boolean jaf6vzc1U() {
        return false;
    }
}
