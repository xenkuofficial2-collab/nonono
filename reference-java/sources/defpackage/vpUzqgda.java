package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class vpUzqgda {
    public int ADIKda;
    public i42 ETXmI;
    public int HFMOOd6dn;
    public boolean LyrUgTu;
    public int UgSSdblux;
    public final Y9v3dfF5 f6rOkeW;
    public xaGQjB l844Z;
    public int pCMOplmOO;
    public V23Y3T ul9uLJUM;
    public i42 yzolvGg;
    public final MhGUy9wy whjgU = new MhGUy9wy();
    public final xi0 ezDzCv6 = new xi0();
    public final xi0 AAWjF6fH = new xi0(1);
    public final xi0 QVd7WzeM = new xi0();

    public vpUzqgda(Y9v3dfF5 y9v3dfF5, V23Y3T v23y3t, xaGQjB xagqjb, i42 i42Var) {
        this.f6rOkeW = y9v3dfF5;
        this.ul9uLJUM = v23y3t;
        this.l844Z = xagqjb;
        this.yzolvGg = i42Var;
        if (EffectDef_AzTh91e.M2b6zB(i42Var.wZgCypW)) {
            this.ETXmI = i42Var;
        }
        this.ul9uLJUM = v23y3t;
        this.l844Z = xagqjb;
        if (this.ETXmI == null) {
            y9v3dfF5.l844Z(this.yzolvGg);
        }
        f6rOkeW();
    }

    public final boolean ezDzCv6() {
        this.UgSSdblux++;
        if (!this.LyrUgTu) {
            return false;
        }
        int i = this.HFMOOd6dn + 1;
        this.HFMOOd6dn = i;
        int[] iArr = this.whjgU.HFMOOd6dn;
        int i2 = this.pCMOplmOO;
        if (i != iArr[i2]) {
            return true;
        }
        this.pCMOplmOO = i2 + 1;
        this.HFMOOd6dn = 0;
        return false;
    }

    public final void f6rOkeW() {
        MhGUy9wy mhGUy9wy = this.whjgU;
        mhGUy9wy.ul9uLJUM = 0;
        mhGUy9wy.K9OlLG = 0L;
        mhGUy9wy.VqSO4Lt = false;
        mhGUy9wy.QVd7WzeM = false;
        mhGUy9wy.wZgCypW = false;
        mhGUy9wy.yzolvGg = null;
        this.UgSSdblux = 0;
        this.pCMOplmOO = 0;
        this.HFMOOd6dn = 0;
        this.ADIKda = 0;
        this.LyrUgTu = false;
    }

    public final TqOssQTz l844Z() {
        if (this.LyrUgTu) {
            MhGUy9wy mhGUy9wy = this.whjgU;
            xaGQjB xagqjb = mhGUy9wy.f6rOkeW;
            String str = to0.f6rOkeW;
            int i = xagqjb.f6rOkeW;
            TqOssQTz tqOssQTz = mhGUy9wy.yzolvGg;
            if (tqOssQTz == null) {
                TqOssQTz[] tqOssQTzArr = this.ul9uLJUM.f6rOkeW.LyrUgTu;
                tqOssQTz = tqOssQTzArr == null ? null : tqOssQTzArr[i];
            }
            if (tqOssQTz != null && tqOssQTz.f6rOkeW) {
                return tqOssQTz;
            }
        }
        return null;
    }

    public final int ul9uLJUM(int i, int i2) {
        xi0 xi0Var;
        TqOssQTz l844Z = l844Z();
        if (l844Z == null) {
            return 0;
        }
        int i3 = l844Z.ul9uLJUM;
        MhGUy9wy mhGUy9wy = this.whjgU;
        if (i3 != 0) {
            xi0Var = mhGUy9wy.LyrUgTu;
        } else {
            byte[] bArr = l844Z.l844Z;
            String str = to0.f6rOkeW;
            i3 = bArr.length;
            xi0 xi0Var2 = this.QVd7WzeM;
            xi0Var2.nccOKIk2y(i3, bArr);
            xi0Var = xi0Var2;
        }
        boolean Ads_z = mhGUy9wy.QVd7WzeM && mhGUy9wy.ETXmI[this.UgSSdblux];
        boolean z2 = Ads_z || i2 != 0;
        int i4 = true != z2 ? 0 : Token.CATCH;
        xi0 xi0Var3 = this.AAWjF6fH;
        xi0Var3.f6rOkeW[0] = (byte) (i4 | i3);
        xi0Var3.JDp16(0);
        Y9v3dfF5 y9v3dfF5 = this.f6rOkeW;
        y9v3dfF5.UgSSdblux(xi0Var3, 1, 1);
        y9v3dfF5.UgSSdblux(xi0Var, i3, 1);
        if (!z2) {
            return i3 + 1;
        }
        xi0 xi0Var4 = this.ezDzCv6;
        if (!Ads_z) {
            xi0Var4.u7AVZt5(8);
            byte[] bArr2 = xi0Var4.f6rOkeW;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) i2;
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            y9v3dfF5.UgSSdblux(xi0Var4, 8, 1);
            return i3 + 9;
        }
        int i5 = i3 + 1;
        xi0 xi0Var5 = mhGUy9wy.LyrUgTu;
        int jFnKp = xi0Var5.jFnKp();
        xi0Var5.lfEweIeJ(-2);
        int i6 = (jFnKp * 6) + 2;
        if (i2 != 0) {
            xi0Var4.u7AVZt5(i6);
            byte[] bArr3 = xi0Var4.f6rOkeW;
            xi0Var5.j8bBm6Bc(bArr3, 0, i6);
            int i7 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i7 >> 8) & 255);
            bArr3[3] = (byte) (i7 & 255);
        } else {
            xi0Var4 = xi0Var5;
        }
        y9v3dfF5.UgSSdblux(xi0Var4, i6, 1);
        return i5 + i6;
    }

    public final int whjgU() {
        int i = !this.LyrUgTu ? this.ul9uLJUM.HFMOOd6dn[this.UgSSdblux] : this.whjgU.AAWjF6fH[this.UgSSdblux] ? 1 : 0;
        return l844Z() != null ? 1073741824 | i : i;
    }
}
