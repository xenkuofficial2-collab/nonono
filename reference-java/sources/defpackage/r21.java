package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class r21 implements Iterator {
    public String ADIKda;
    public final c21 ETXmI;
    public final CharSequence QVd7WzeM;
    public final boolean yzolvGg;
    public int AAWjF6fH = 2;
    public int LyrUgTu = 0;
    public int wZgCypW = Integer.MAX_VALUE;

    public r21(JFQRMx jFQRMx, CharSequence charSequence) {
        this.ETXmI = (c21) jFQRMx.QVd7WzeM;
        this.yzolvGg = jFQRMx.AAWjF6fH;
        this.QVd7WzeM = charSequence;
    }

    public abstract int f6rOkeW(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int f6rOkeW;
        CharSequence charSequence;
        int whjgU;
        c21 c21Var;
        PoseTrack_ATPsxy9L.QsFrG(this.AAWjF6fH != 4);
        int i = this.AAWjF6fH;
        int i2 = i - 1;
        String str = null;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            return true;
        }
        if (i2 != 2) {
            this.AAWjF6fH = 4;
            int i3 = this.LyrUgTu;
            while (true) {
                int i4 = this.LyrUgTu;
                if (i4 == -1) {
                    this.AAWjF6fH = 3;
                    break;
                }
                f6rOkeW = f6rOkeW(i4);
                charSequence = this.QVd7WzeM;
                if (f6rOkeW == -1) {
                    f6rOkeW = charSequence.length();
                    this.LyrUgTu = -1;
                    whjgU = -1;
                } else {
                    whjgU = whjgU(f6rOkeW);
                    this.LyrUgTu = whjgU;
                }
                if (whjgU == i3) {
                    int i5 = whjgU + 1;
                    this.LyrUgTu = i5;
                    if (i5 > charSequence.length()) {
                        this.LyrUgTu = -1;
                    }
                } else {
                    while (true) {
                        c21Var = this.ETXmI;
                        if (i3 >= f6rOkeW || !c21Var.f6rOkeW(charSequence.charAt(i3))) {
                            break;
                        }
                        i3++;
                    }
                    while (f6rOkeW > i3) {
                        int i6 = f6rOkeW - 1;
                        if (!c21Var.f6rOkeW(charSequence.charAt(i6))) {
                            break;
                        }
                        f6rOkeW = i6;
                    }
                    if (!this.yzolvGg || i3 != f6rOkeW) {
                        break;
                    }
                    i3 = this.LyrUgTu;
                }
            }
            int i7 = this.wZgCypW;
            if (i7 == 1) {
                f6rOkeW = charSequence.length();
                this.LyrUgTu = -1;
                while (f6rOkeW > i3) {
                    int Ads_i8 = f6rOkeW - 1;
                    if (!c21Var.f6rOkeW(charSequence.charAt(Ads_i8))) {
                        break;
                    }
                    f6rOkeW = Ads_i8;
                }
            } else {
                this.wZgCypW = i7 - 1;
            }
            str = charSequence.subSequence(i3, f6rOkeW).toString();
            this.ADIKda = str;
            if (this.AAWjF6fH != 3) {
                this.AAWjF6fH = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            Analytics_hLre3N.yzolvGg();
            return null;
        }
        this.AAWjF6fH = 2;
        String str = this.ADIKda;
        this.ADIKda = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public abstract int whjgU(int i);
}
