package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class nm1 extends mm1 {
    public final byte[] QVd7WzeM;

    public nm1(byte[] bArr) {
        bArr.getClass();
        this.QVd7WzeM = bArr;
    }

    @Override // defpackage.pm1
    public final byte ETXmI(int i) {
        return this.QVd7WzeM[i];
    }

    @Override // defpackage.mm1
    public final boolean JDp16(pm1 pm1Var, int i, int i2) {
        int yzolvGg = pm1Var.yzolvGg();
        byte[] bArr = this.QVd7WzeM;
        if (i2 > yzolvGg) {
            int length = String.valueOf(i2).length();
            int length2 = bArr.length;
            StringBuilder sb = new StringBuilder(length + 18 + String.valueOf(length2).length());
            sb.append("Length too large: ");
            sb.append(i2);
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i + i2;
        if (i3 <= pm1Var.yzolvGg()) {
            if (pm1Var instanceof nm1) {
                return pm1.pCMOplmOO(0, i, i2, bArr, ((nm1) pm1Var).QVd7WzeM);
            }
            if (!(pm1Var instanceof lm1)) {
                return pm1Var.wZgCypW(i, i3).equals(wZgCypW(0, i2));
            }
            lm1 lm1Var = (lm1) pm1Var;
            return pm1.pCMOplmOO(0, lm1Var.ETXmI + i, i2, bArr, lm1Var.QVd7WzeM);
        }
        int yzolvGg2 = pm1Var.yzolvGg();
        int length3 = String.valueOf(i).length();
        StringBuilder sb2 = new StringBuilder(length3 + 24 + String.valueOf(i2).length() + 2 + String.valueOf(yzolvGg2).length());
        cJndfciT.O6GpiiET(i, i2, "Ran off end Ads_of other: ", ", ", sb2);
        Analytics_hLre3N.wZgCypW(H6OWkXZ5h.wZgCypW(", ", yzolvGg2, sb2));
        return false;
    }

    @Override // defpackage.pm1
    public final void K9OlLG(int i, int i2, int i3, byte[] bArr) {
        System.arraycopy(this.QVd7WzeM, i, bArr, i2, i3);
    }

    @Override // defpackage.pm1
    public final tm1 LjzdkTaiR() {
        byte[] bArr = this.QVd7WzeM;
        return tm1.UgSSdblux(bArr, 0, bArr.length);
    }

    @Override // defpackage.pm1
    public final pm1 LyrUgTu(int i, int i2) {
        byte[] bArr = this.QVd7WzeM;
        int UgSSdblux = pm1.UgSSdblux(i, i2, bArr.length);
        return UgSSdblux == 0 ? pm1.AAWjF6fH : new lm1(bArr, i, UgSSdblux);
    }

    @Override // defpackage.pm1
    public final ByteBuffer VqSO4Lt() {
        return ByteBuffer.wrap(this.QVd7WzeM).asReadOnlyBuffer();
    }

    @Override // defpackage.pm1
    public final void qLct9R1Ik(UI_wm1 wm1Var) {
        byte[] bArr = this.QVd7WzeM;
        wm1Var.OJjKHmD(bArr, 0, bArr.length);
    }

    @Override // defpackage.pm1
    public final boolean rGxYDgGQl(pm1 pm1Var) {
        boolean Ads_z = pm1Var instanceof nm1;
        byte[] bArr = this.QVd7WzeM;
        return Ads_z ? Arrays.equals(bArr, ((nm1) pm1Var).QVd7WzeM) : pm1Var instanceof lm1 ? JDp16(pm1Var, 0, bArr.length) : pm1Var.rGxYDgGQl(this);
    }

    @Override // defpackage.pm1
    public final String rj2oTU() {
        return new String(this.QVd7WzeM, StandardCharsets.ISO_8859_1);
    }

    @Override // defpackage.pm1
    public final int v1apS(int i, int i2, int i3) {
        return mn1.whjgU(i, i2, i3, this.QVd7WzeM);
    }

    @Override // defpackage.pm1
    public final pm1 wZgCypW(int i, int i2) {
        byte[] bArr = this.QVd7WzeM;
        int UgSSdblux = pm1.UgSSdblux(i, i2, bArr.length);
        return UgSSdblux == 0 ? pm1.AAWjF6fH : new lm1(bArr, i, UgSSdblux);
    }

    @Override // defpackage.pm1
    public final int yzolvGg() {
        return this.QVd7WzeM.length;
    }
}
