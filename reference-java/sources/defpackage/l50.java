package defpackage;

/* loaded from: classes2.dex */
public final class l50 implements x8 {
    public final /* synthetic */ UI_o50 AAWjF6fH;
    public final /* synthetic */ String ADIKda;

    public l50(UI_o50 o50Var, String str) {
        this.ADIKda = str;
        this.AAWjF6fH = o50Var;
    }

    @Override // defpackage.x8
    public final void xBmcM(w8 w8Var) {
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.aAVitH)).booleanValue()) {
            if (w8Var.AAWjF6fH) {
                UI_o50 o50Var = this.AAWjF6fH;
                if (o50Var.LjzdkTaiR != null) {
                    o50Var.j8bBm6Bc.put(this.ADIKda, Boolean.TRUE);
                    UI_r60 r60Var = o50Var.LjzdkTaiR;
                    if (r60Var == null) {
                        return;
                    }
                    o50Var.rGxYDgGQl(r60Var.VyNX2(), r60Var.HFMOOd6dn(), r60Var.AAWjF6fH(), true);
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (w8Var.AAWjF6fH) {
                    UI_o50 o50Var2 = this.AAWjF6fH;
                    if (o50Var2.LjzdkTaiR != null) {
                        o50Var2.j8bBm6Bc.put(this.ADIKda, Boolean.TRUE);
                        UI_r60 r60Var2 = o50Var2.LjzdkTaiR;
                        if (r60Var2 == null) {
                        } else {
                            o50Var2.rGxYDgGQl(r60Var2.VyNX2(), o50Var2.LjzdkTaiR.HFMOOd6dn(), o50Var2.LjzdkTaiR.AAWjF6fH(), true);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
