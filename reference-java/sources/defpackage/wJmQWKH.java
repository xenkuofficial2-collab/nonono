package defpackage;

import java.Ads_io.EOFException;

/* loaded from: classes2.dex */
public final class wJmQWKH {
    public boolean ezDzCv6;
    public int f6rOkeW;
    public final Object l844Z;
    public final Object ul9uLJUM;
    public int whjgU;

    public wJmQWKH(int i, int i2, boolean Ads_z, Float f, dLG4I dlg4i) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = Ads_z;
        this.ul9uLJUM = f;
        this.l844Z = dlg4i;
        if (i < 2) {
            Analytics_hLre3N.wZgCypW("a flipbook needs at least two frames");
            throw null;
        }
        if (i2 > 0) {
            return;
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        throw null;
    }

    public boolean f6rOkeW(wxsYeFdA7 wxsyefda7) {
        int i;
        AkGeg akGeg = (AkGeg) this.ul9uLJUM;
        xi0 xi0Var = (xi0) this.l844Z;
        if (this.ezDzCv6) {
            this.ezDzCv6 = false;
            xi0Var.u7AVZt5(0);
        }
        while (true) {
            if (this.ezDzCv6) {
                return true;
            }
            int i2 = this.f6rOkeW;
            if (i2 < 0) {
                if (!akGeg.f6rOkeW(wxsyefda7, -1L) || !akGeg.whjgU(wxsyefda7, true)) {
                    break;
                }
                int i3 = akGeg.ul9uLJUM;
                if ((akGeg.f6rOkeW & 1) == 1 && xi0Var.ezDzCv6 == 0) {
                    i3 += whjgU(0);
                    i = this.whjgU;
                } else {
                    i = 0;
                }
                try {
                    wxsyefda7.v1apS(i3);
                    this.f6rOkeW = i;
                    i2 = i;
                } catch (EOFException unused) {
                }
            }
            int whjgU = whjgU(i2);
            int i4 = this.f6rOkeW + this.whjgU;
            if (whjgU > 0) {
                xi0Var.efpUr(xi0Var.ezDzCv6 + whjgU);
                try {
                    wxsyefda7.O6GpiiET(xi0Var.f6rOkeW, xi0Var.ezDzCv6, whjgU);
                    xi0Var.YjE2wtb2(xi0Var.ezDzCv6 + whjgU);
                    this.ezDzCv6 = akGeg.UgSSdblux[i4 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i4 == akGeg.ezDzCv6) {
                i4 = -1;
            }
            this.f6rOkeW = i4;
        }
        return false;
    }

    public int whjgU(int i) {
        int i2;
        int i3 = 0;
        this.whjgU = 0;
        do {
            int i4 = this.whjgU;
            int i5 = i + i4;
            AkGeg akGeg = (AkGeg) this.ul9uLJUM;
            if (i5 >= akGeg.ezDzCv6) {
                break;
            }
            this.whjgU = i4 + 1;
            i2 = akGeg.UgSSdblux[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public /* synthetic */ wJmQWKH(int i, int i2, dLG4I dlg4i, int i3) {
        this(i, i2, (i3 & 4) == 0, (i3 & 8) != 0 ? null : Float.valueOf(1.6f), dlg4i);
    }

    public wJmQWKH() {
        this.ul9uLJUM = new AkGeg();
        this.l844Z = new xi0(0, new byte[65025]);
        this.f6rOkeW = -1;
    }
}
