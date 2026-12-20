package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class rn0 extends gn0 {
    public final byte[] QVd7WzeM;

    public rn0(byte[] bArr) {
        this.QVd7WzeM = bArr;
    }

    @Override // defpackage.gn0
    public final gn0 ETXmI(int i, int i2) {
        byte[] bArr = this.QVd7WzeM;
        int K9OlLG = gn0.K9OlLG(0, i2, bArr.length);
        return K9OlLG == 0 ? gn0.AAWjF6fH : new bm0(bArr, 0, K9OlLG);
    }

    @Override // defpackage.gn0
    public final void LyrUgTu(UI_gvdXcGa4 gvdxcga4) {
        byte[] bArr = this.QVd7WzeM;
        gvdxcga4.qLct9R1Ik(bArr, 0, bArr.length);
    }

    @Override // defpackage.gn0
    public final int UgSSdblux(int i, int i2) {
        return x11.f6rOkeW(i, 0, i2, this.QVd7WzeM);
    }

    @Override // defpackage.gn0
    public final byte l844Z(int i) {
        return this.QVd7WzeM[i];
    }

    @Override // defpackage.gn0
    public final int pCMOplmOO() {
        return this.QVd7WzeM.length;
    }

    @Override // defpackage.gn0
    public final boolean wZgCypW(gn0 gn0Var) {
        boolean Ads_z = gn0Var instanceof rn0;
        byte[] bArr = this.QVd7WzeM;
        if (Ads_z) {
            return Arrays.equals(bArr, ((rn0) gn0Var).QVd7WzeM);
        }
        boolean z2 = gn0Var instanceof bm0;
        if (!z2) {
            return gn0Var.wZgCypW(this);
        }
        bm0 bm0Var = (bm0) gn0Var;
        int i = bm0Var.yzolvGg;
        int length = bArr.length;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i) {
            Analytics_hLre3N.wZgCypW(lwH0w.AAWjF6fH("Ran off end Ads_of other: 0, ", length, ", ", i));
            return false;
        }
        if (Ads_z) {
            return gn0.qLct9R1Ik(0, 0, length, bArr, ((rn0) gn0Var).QVd7WzeM);
        }
        if (!z2) {
            return gn0Var.ETXmI(0, length).equals(ETXmI(0, length));
        }
        return gn0.qLct9R1Ik(0, bm0Var.ETXmI, length, bArr, bm0Var.QVd7WzeM);
    }

    @Override // defpackage.gn0
    public final void yzolvGg(int i, byte[] bArr) {
        System.arraycopy(this.QVd7WzeM, 0, bArr, 0, i);
    }
}
