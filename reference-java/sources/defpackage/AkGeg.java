package defpackage;

import java.Ads_io.EOFException;

/* loaded from: classes2.dex */
public final class AkGeg {
    public int ezDzCv6;
    public int f6rOkeW;
    public int l844Z;
    public int ul9uLJUM;
    public long whjgU;
    public final int[] UgSSdblux = new int[255];
    public final xi0 HFMOOd6dn = new xi0(255);

    public final boolean f6rOkeW(wxsYeFdA7 wxsyefda7, long j) {
        boolean Ads_z;
        PoseTrack_ATPsxy9L.IexGxNR(wxsyefda7.K9OlLG() == wxsyefda7.yzolvGg());
        xi0 xi0Var = this.HFMOOd6dn;
        xi0Var.u7AVZt5(4);
        while (true) {
            if (j != -1 && wxsyefda7.K9OlLG() + 4 >= j) {
                break;
            }
            try {
                Ads_z = wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 0, 4, true);
            } catch (EOFException unused) {
                Ads_z = false;
            }
            if (!Ads_z) {
                break;
            }
            xi0Var.JDp16(0);
            if (xi0Var.vnhhF08tq() == 1332176723) {
                wxsyefda7.QVd7WzeM();
                return true;
            }
            wxsyefda7.v1apS(1);
        }
        do {
            if (j != -1 && wxsyefda7.K9OlLG() >= j) {
                break;
            }
        } while (wxsyefda7.ETXmI() != -1);
        return false;
    }

    public final boolean whjgU(wxsYeFdA7 wxsyefda7, boolean Ads_z) {
        boolean z2;
        boolean z3;
        this.f6rOkeW = 0;
        this.whjgU = 0L;
        this.ezDzCv6 = 0;
        this.ul9uLJUM = 0;
        this.l844Z = 0;
        xi0 xi0Var = this.HFMOOd6dn;
        xi0Var.u7AVZt5(27);
        try {
            z2 = wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 0, 27, Ads_z);
        } catch (EOFException e) {
            if (!Ads_z) {
                throw e;
            }
            z2 = false;
        }
        if (z2 && xi0Var.vnhhF08tq() == 1332176723) {
            if (xi0Var.BeCsUfuE() == 0) {
                this.f6rOkeW = xi0Var.BeCsUfuE();
                this.whjgU = xi0Var.l844Z();
                xi0Var.f6rOkeW();
                xi0Var.f6rOkeW();
                xi0Var.f6rOkeW();
                int BeCsUfuE = xi0Var.BeCsUfuE();
                this.ezDzCv6 = BeCsUfuE;
                this.ul9uLJUM = BeCsUfuE + 27;
                xi0Var.u7AVZt5(BeCsUfuE);
                try {
                    z3 = wxsyefda7.wG8XtF(xi0Var.f6rOkeW, 0, this.ezDzCv6, Ads_z);
                } catch (EOFException e2) {
                    if (!Ads_z) {
                        throw e2;
                    }
                    z3 = false;
                }
                if (z3) {
                    for (int i = 0; i < this.ezDzCv6; i++) {
                        int BeCsUfuE2 = xi0Var.BeCsUfuE();
                        this.UgSSdblux[i] = BeCsUfuE2;
                        this.l844Z += BeCsUfuE2;
                    }
                    return true;
                }
            } else if (!Ads_z) {
                throw y.whjgU("unsupported bit stream revision");
            }
        }
        return false;
    }
}
