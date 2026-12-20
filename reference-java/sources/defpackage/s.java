package defpackage;

import java.math.RoundingMode;

/* loaded from: classes2.dex */
public final class s implements r {
    public int HFMOOd6dn;
    public long UgSSdblux;
    public final u ezDzCv6;
    public final eDfWaj f6rOkeW;
    public final int l844Z;
    public long pCMOplmOO;
    public final i42 ul9uLJUM;
    public final Y9v3dfF5 whjgU;

    public s(eDfWaj edfwaj, Y9v3dfF5 y9v3dfF5, u uVar, String str, int i) {
        this.f6rOkeW = edfwaj;
        this.whjgU = y9v3dfF5;
        this.ezDzCv6 = uVar;
        int i2 = uVar.f6rOkeW;
        int i3 = uVar.whjgU;
        int i4 = uVar.ul9uLJUM * i2;
        int i5 = uVar.ezDzCv6;
        int i6 = i4 / 8;
        if (i5 != i6) {
            throw y.f6rOkeW(null, x81uH1X.pCMOplmOO(i6, i5, "Expected block size: ", "; got: ", new StringBuilder(String.valueOf(i6).length() + 28 + String.valueOf(i5).length())));
        }
        int i7 = i3 * i6;
        int Ads_i8 = i7 * 8;
        int max = Math.max(i6, i7 / 10);
        this.l844Z = max;
        f32 f32Var = new f32();
        f32Var.ul9uLJUM("audio/wav");
        f32Var.l844Z(str);
        f32Var.pCMOplmOO = Ads_i8;
        f32Var.ADIKda = Ads_i8;
        f32Var.wZgCypW = max;
        f32Var.lfEweIeJ = i2;
        int UI_i9 = uVar.l844Z;
        f32Var.j8bBm6Bc = UI_i9 == 0 ? -1 : UI_i9 << 2;
        f32Var.Nz1TwXGk = i3;
        f32Var.IexGxNR = i;
        this.ul9uLJUM = new i42(f32Var);
    }

    @Override // defpackage.r
    public final void HFMOOd6dn(long j) {
        this.UgSSdblux = j;
        this.HFMOOd6dn = 0;
        this.pCMOplmOO = 0L;
    }

    @Override // defpackage.r
    public final boolean f6rOkeW(wxsYeFdA7 wxsyefda7, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.HFMOOd6dn) < (i2 = this.l844Z)) {
            int HFMOOd6dn = this.whjgU.HFMOOd6dn(wxsyefda7, (int) Math.min(i2 - i, j2), true);
            if (HFMOOd6dn == -1) {
                j2 = 0;
            } else {
                this.HFMOOd6dn += HFMOOd6dn;
                j2 -= HFMOOd6dn;
            }
        }
        int i3 = this.HFMOOd6dn;
        int i4 = this.ezDzCv6.ezDzCv6;
        int i5 = i3 / i4;
        if (i5 > 0) {
            long LjzdkTaiR = this.UgSSdblux + to0.LjzdkTaiR(this.pCMOplmOO, 1000000L, r2.whjgU, RoundingMode.DOWN);
            int i6 = i5 * i4;
            int i7 = this.HFMOOd6dn - i6;
            this.whjgU.ul9uLJUM(LjzdkTaiR, 1, i6, i7, null);
            this.pCMOplmOO += i5;
            this.HFMOOd6dn = i7;
        }
        return j2 <= 0;
    }

    @Override // defpackage.r
    public final void whjgU(int i, long j) {
        this.f6rOkeW.EdgpIq(new v(this.ezDzCv6, 1, i, j));
        this.whjgU.l844Z(this.ul9uLJUM);
    }
}
