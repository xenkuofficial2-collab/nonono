package defpackage;

/* loaded from: classes.dex */
public final class a3E89WuSW implements IMuYOR86 {
    public final int f6rOkeW;
    public final int whjgU;

    public a3E89WuSW(int i, int i2) {
        this.f6rOkeW = i;
        this.whjgU = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3E89WuSW)) {
            return false;
        }
        a3E89WuSW a3e89wusw = (a3E89WuSW) obj;
        return this.f6rOkeW == a3e89wusw.f6rOkeW && this.whjgU == a3e89wusw.whjgU;
    }

    @Override // defpackage.IMuYOR86
    public final void f6rOkeW(MediaCodec_CMVPZf8S cMVPZf8S) {
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(this.f6rOkeW, 0, ((UI_gvdXcGa4) cMVPZf8S.LyrUgTu).ezDzCv6());
        int Nz1TwXGk2 = EffectDef_p54LN8d.Nz1TwXGk(this.whjgU, 0, ((UI_gvdXcGa4) cMVPZf8S.LyrUgTu).ezDzCv6());
        if (Nz1TwXGk < Nz1TwXGk2) {
            cMVPZf8S.LyrUgTu(Nz1TwXGk, Nz1TwXGk2);
        } else {
            cMVPZf8S.LyrUgTu(Nz1TwXGk2, Nz1TwXGk);
        }
    }

    public final int hashCode() {
        return (this.f6rOkeW * 31) + this.whjgU;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetSelectionCommand(start=");
        sb.append(this.f6rOkeW);
        sb.append(", end=");
        return v9PYFr2V.LyrUgTu(sb, this.whjgU, ')');
    }
}
