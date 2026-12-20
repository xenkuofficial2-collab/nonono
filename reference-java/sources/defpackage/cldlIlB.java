package defpackage;

/* loaded from: classes.dex */
public final class cldlIlB implements IMuYOR86 {
    public final Zmx3Uz2p f6rOkeW;
    public final int whjgU;

    public cldlIlB(String str, int i) {
        this.f6rOkeW = new Zmx3Uz2p(str);
        this.whjgU = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cldlIlB)) {
            return false;
        }
        cldlIlB cldlilb = (cldlIlB) obj;
        return EffectDef_kpF3wsvz.efpUr(this.f6rOkeW.AAWjF6fH, cldlilb.f6rOkeW.AAWjF6fH) && this.whjgU == cldlilb.whjgU;
    }

    @Override // defpackage.IMuYOR86
    public final void f6rOkeW(MediaCodec_CMVPZf8S cMVPZf8S) {
        int i = cMVPZf8S.ETXmI;
        Zmx3Uz2p zmx3Uz2p = this.f6rOkeW;
        if (i != -1) {
            int i2 = cMVPZf8S.yzolvGg;
            String str = zmx3Uz2p.AAWjF6fH;
            String str2 = zmx3Uz2p.AAWjF6fH;
            cMVPZf8S.ETXmI(i, i2, str);
            if (str2.length() > 0) {
                cMVPZf8S.yzolvGg(i, str2.length() + i);
            }
        } else {
            int i3 = cMVPZf8S.AAWjF6fH;
            int i4 = cMVPZf8S.QVd7WzeM;
            String str3 = zmx3Uz2p.AAWjF6fH;
            String str4 = zmx3Uz2p.AAWjF6fH;
            cMVPZf8S.ETXmI(i3, i4, str3);
            if (str4.length() > 0) {
                cMVPZf8S.yzolvGg(i3, str4.length() + i3);
            }
        }
        int i5 = cMVPZf8S.AAWjF6fH;
        int i6 = cMVPZf8S.QVd7WzeM;
        int i7 = i5 == i6 ? i6 : -1;
        int Ads_i8 = this.whjgU;
        int Nz1TwXGk = EffectDef_p54LN8d.Nz1TwXGk(Ads_i8 > 0 ? (i7 + Ads_i8) - 1 : (i7 + Ads_i8) - zmx3Uz2p.AAWjF6fH.length(), 0, ((UI_gvdXcGa4) cMVPZf8S.LyrUgTu).ezDzCv6());
        cMVPZf8S.LyrUgTu(Nz1TwXGk, Nz1TwXGk);
    }

    public final int hashCode() {
        return (this.f6rOkeW.AAWjF6fH.hashCode() * 31) + this.whjgU;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f6rOkeW.AAWjF6fH);
        sb.append("', newCursorPosition=");
        return v9PYFr2V.LyrUgTu(sb, this.whjgU, ')');
    }
}
