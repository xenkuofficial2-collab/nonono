package defpackage;

/* loaded from: classes.dex */
public final class e9Gfm extends bMLWfak7N {
    public pI9VjHN AAWjF6fH;
    public float ADIKda;
    public final Graphics_pwKfuf HFMOOd6dn;
    public int QVd7WzeM;
    public final DataModel_rDGEZzxE pCMOplmOO;
    public final DataModel_V5wTnZ l844Z = EffectDef_lpDEzQ097.Nz1TwXGk(new gGXc3OEx(0));
    public final DataModel_V5wTnZ UgSSdblux = EffectDef_lpDEzQ097.Nz1TwXGk(Boolean.FALSE);

    public e9Gfm(ejyIx ejyix) {
        Graphics_pwKfuf pwkfuf = new Graphics_pwKfuf(ejyix);
        pwkfuf.UgSSdblux = new UI_XLz1l(20, this);
        this.HFMOOd6dn = pwkfuf;
        this.pCMOplmOO = new DataModel_rDGEZzxE(0);
        this.ADIKda = 1.0f;
        this.QVd7WzeM = -1;
    }

    @Override // defpackage.bMLWfak7N
    public final void f6rOkeW(float f) {
        this.ADIKda = f;
    }

    @Override // defpackage.bMLWfak7N
    public final void l844Z(T77YT68 t77yt68) {
        IPZeZUvD1 iPZeZUvD1 = t77yt68.ADIKda;
        pI9VjHN pi9vjhn = this.AAWjF6fH;
        Graphics_pwKfuf pwkfuf = this.HFMOOd6dn;
        if (pi9vjhn == null) {
            pi9vjhn = (pI9VjHN) pwkfuf.HFMOOd6dn.getValue();
        }
        if (((Boolean) this.UgSSdblux.getValue()).booleanValue() && t77yt68.getLayoutDirection() == bf7HG.AAWjF6fH) {
            long K54fJgGL = iPZeZUvD1.K54fJgGL();
            UI_un0 un0Var = iPZeZUvD1.AAWjF6fH;
            long kYyJL6z = un0Var.kYyJL6z();
            un0Var.rGxYDgGQl().HFMOOd6dn();
            try {
                ((UI_UCRH6ME) un0Var.AAWjF6fH).u7AVZt5(-1.0f, 1.0f, K54fJgGL);
                pwkfuf.l844Z(t77yt68, this.ADIKda, pi9vjhn);
            } finally {
                v9PYFr2V.kYyJL6z(un0Var, kYyJL6z);
            }
        } else {
            pwkfuf.l844Z(t77yt68, this.ADIKda, pi9vjhn);
        }
        this.QVd7WzeM = this.pCMOplmOO.HFMOOd6dn();
    }

    @Override // defpackage.bMLWfak7N
    public final long ul9uLJUM() {
        return ((gGXc3OEx) this.l844Z.getValue()).f6rOkeW;
    }

    @Override // defpackage.bMLWfak7N
    public final void whjgU(pI9VjHN pi9vjhn) {
        this.AAWjF6fH = pi9vjhn;
    }
}
