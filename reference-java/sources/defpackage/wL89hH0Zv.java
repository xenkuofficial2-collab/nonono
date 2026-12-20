package defpackage;

/* loaded from: classes.dex */
public final class wL89hH0Zv extends WPeoRG implements dKlOwe, zDXvvp {
    public wL89hH0Zv LjzdkTaiR;
    public wL89hH0Zv kYyJL6z;
    public long u7AVZt5;

    public final void GzHHoVv(g6 g6Var) {
        dKlOwe dklowe;
        wL89hH0Zv wl89hh0zv;
        wL89hH0Zv wl89hh0zv2 = this.LjzdkTaiR;
        if (wl89hh0zv2 == null || !Timeline_lEaEuxc.wZgCypW(wl89hh0zv2, ModelVideoImportPipeline.NypfFTf(g6Var))) {
            if (this.ADIKda.v1apS) {
                DataModel_EyVXRY eyVXRY = new DataModel_EyVXRY();
                EffectDef_sTjtLM2WD.j8bBm6Bc(this, new Graphics_a7iScCOR0(2, eyVXRY, this, g6Var));
                dklowe = (dKlOwe) eyVXRY.ADIKda;
            } else {
                dklowe = null;
            }
            wl89hh0zv = (wL89hH0Zv) dklowe;
        } else {
            wl89hh0zv = wl89hh0zv2;
        }
        if (wl89hh0zv != null && wl89hh0zv2 == null) {
            wl89hh0zv.tDwmhV29();
            wl89hh0zv.GzHHoVv(g6Var);
            wL89hH0Zv wl89hh0zv3 = this.kYyJL6z;
            if (wl89hh0zv3 != null) {
                wl89hh0zv3.MknLd6D();
            }
        } else if (wl89hh0zv == null && wl89hh0zv2 != null) {
            wL89hH0Zv wl89hh0zv4 = this.kYyJL6z;
            if (wl89hh0zv4 != null) {
                wl89hh0zv4.tDwmhV29();
                wl89hh0zv4.GzHHoVv(g6Var);
            }
            wl89hh0zv2.MknLd6D();
        } else if (!EffectDef_kpF3wsvz.efpUr(wl89hh0zv, wl89hh0zv2)) {
            if (wl89hh0zv != null) {
                wl89hh0zv.tDwmhV29();
                wl89hh0zv.GzHHoVv(g6Var);
            }
            if (wl89hh0zv2 != null) {
                wl89hh0zv2.MknLd6D();
            }
        } else if (wl89hh0zv != null) {
            wl89hh0zv.GzHHoVv(g6Var);
        } else {
            wL89hH0Zv wl89hh0zv5 = this.kYyJL6z;
            if (wl89hh0zv5 != null) {
                wl89hh0zv5.GzHHoVv(g6Var);
            }
        }
        this.LjzdkTaiR = wl89hh0zv;
    }

    @Override // defpackage.WPeoRG
    public final void Iae6nVod2() {
        this.kYyJL6z = null;
        this.LjzdkTaiR = null;
    }

    public final void MknLd6D() {
        wL89hH0Zv wl89hh0zv = this.kYyJL6z;
        if (wl89hh0zv != null) {
            wl89hh0zv.MknLd6D();
        }
        wL89hH0Zv wl89hh0zv2 = this.LjzdkTaiR;
        if (wl89hh0zv2 != null) {
            wl89hh0zv2.MknLd6D();
        }
        this.LjzdkTaiR = null;
    }

    public final boolean SVzd8() {
        wL89hH0Zv wl89hh0zv = this.LjzdkTaiR;
        if (wl89hh0zv != null) {
            return wl89hh0zv.SVzd8();
        }
        wL89hH0Zv wl89hh0zv2 = this.kYyJL6z;
        if (wl89hh0zv2 != null) {
            return wl89hh0zv2.SVzd8();
        }
        return false;
    }

    @Override // defpackage.dKlOwe
    public final Object VqSO4Lt() {
        return Timeline_t78RT.ETXmI;
    }

    public final void VyNX2() {
        wL89hH0Zv wl89hh0zv = this.kYyJL6z;
        if (wl89hh0zv != null) {
            wl89hh0zv.VyNX2();
            return;
        }
        wL89hH0Zv wl89hh0zv2 = this.LjzdkTaiR;
        if (wl89hh0zv2 != null) {
            wl89hh0zv2.VyNX2();
        }
    }

    @Override // defpackage.zDXvvp
    public final void rj2oTU(long j) {
        this.u7AVZt5 = j;
    }

    public final void tDwmhV29() {
        wL89hH0Zv wl89hh0zv = this.kYyJL6z;
        if (wl89hh0zv != null) {
            wl89hh0zv.tDwmhV29();
            return;
        }
        wL89hH0Zv wl89hh0zv2 = this.LjzdkTaiR;
        if (wl89hh0zv2 != null) {
            wl89hh0zv2.tDwmhV29();
        }
    }
}
