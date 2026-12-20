package defpackage;

import java.Ads_io.EOFException;
import java.Ads_io.InterruptedIOException;
import java.util.Arrays;
import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class CRHHlzuh implements wxsYeFdA7 {
    public final qs1 AAWjF6fH;
    public long ETXmI;
    public int LyrUgTu;
    public final long QVd7WzeM;
    public int wZgCypW;
    public byte[] yzolvGg = new byte[Parser.ARGC_LIMIT];
    public final byte[] ADIKda = new byte[4096];

    static {
        rLT2732.f6rOkeW("media3.extractor");
    }

    public CRHHlzuh(qs1 qs1Var, long j, long j2) {
        this.AAWjF6fH = qs1Var;
        this.ETXmI = j;
        this.QVd7WzeM = j2;
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        CRHHlzuh cRHHlzuh;
        int i3 = this.wZgCypW;
        int i4 = 0;
        if (i3 != 0) {
            int min = Math.min(i3, i2);
            System.arraycopy(this.yzolvGg, 0, bArr, i, min);
            ezDzCv6(min);
            i4 = min;
        }
        if (i4 == 0) {
            cRHHlzuh = this;
            i4 = cRHHlzuh.l844Z(bArr, i, i2, 0, true);
        } else {
            cRHHlzuh = this;
        }
        if (i4 != -1) {
            cRHHlzuh.ETXmI += i4;
        }
        return i4;
    }

    @Override // defpackage.wxsYeFdA7
    public final int ETXmI() {
        CRHHlzuh cRHHlzuh;
        int min = Math.min(this.wZgCypW, 1);
        ezDzCv6(min);
        if (min == 0) {
            cRHHlzuh = this;
            min = cRHHlzuh.l844Z(this.ADIKda, 0, Math.min(1, 4096), 0, true);
        } else {
            cRHHlzuh = this;
        }
        if (min != -1) {
            cRHHlzuh.ETXmI += min;
        }
        return min;
    }

    @Override // defpackage.wxsYeFdA7
    public final long K9OlLG() {
        return this.ETXmI;
    }

    @Override // defpackage.wxsYeFdA7
    public final boolean LjzdkTaiR(int i, boolean Ads_z) {
        int min = Math.min(this.wZgCypW, i);
        ezDzCv6(min);
        int i2 = min;
        while (i2 < i && i2 != -1) {
            i2 = l844Z(this.ADIKda, -i2, Math.min(i, i2 + 4096), i2, Ads_z);
        }
        if (i2 != -1) {
            this.ETXmI += i2;
        }
        return i2 != -1;
    }

    @Override // defpackage.wxsYeFdA7
    public final void O6GpiiET(byte[] bArr, int i, int i2) {
        u7AVZt5(bArr, i, i2, false);
    }

    @Override // defpackage.wxsYeFdA7
    public final void QVd7WzeM() {
        this.LyrUgTu = 0;
    }

    public final void ezDzCv6(int i) {
        int i2 = this.wZgCypW - i;
        this.wZgCypW = i2;
        this.LyrUgTu = 0;
        byte[] bArr = this.yzolvGg;
        byte[] bArr2 = i2 < bArr.length + (-524288) ? new byte[Parser.ARGC_LIMIT + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.yzolvGg = bArr2;
    }

    public final boolean f6rOkeW(int i, boolean Ads_z) {
        whjgU(i);
        int i2 = this.wZgCypW - this.LyrUgTu;
        while (i2 < i) {
            CRHHlzuh cRHHlzuh = this;
            int i3 = i;
            boolean z2 = Ads_z;
            i2 = cRHHlzuh.l844Z(this.yzolvGg, this.LyrUgTu, i3, i2, z2);
            if (i2 == -1) {
                return false;
            }
            cRHHlzuh.wZgCypW = cRHHlzuh.LyrUgTu + i2;
            this = cRHHlzuh;
            i = i3;
            Ads_z = z2;
        }
        this.LyrUgTu += i;
        return true;
    }

    @Override // defpackage.wxsYeFdA7
    public final void kYyJL6z(byte[] bArr, int i, int i2) {
        wG8XtF(bArr, i, i2, false);
    }

    public final int l844Z(byte[] bArr, int i, int i2, int i3, boolean Ads_z) {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int ADIKda = this.AAWjF6fH.ADIKda(bArr, i + i3, i2 - i3);
        if (ADIKda != -1) {
            return i3 + ADIKda;
        }
        if (i3 == 0 && Ads_z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.wxsYeFdA7
    public final int nccOKIk2y(byte[] bArr, int i, int i2) {
        CRHHlzuh cRHHlzuh;
        int min;
        whjgU(i2);
        int i3 = this.wZgCypW;
        int i4 = this.LyrUgTu;
        int i5 = i3 - i4;
        if (i5 == 0) {
            cRHHlzuh = this;
            min = cRHHlzuh.l844Z(this.yzolvGg, i4, i2, 0, true);
            if (min == -1) {
                return -1;
            }
            cRHHlzuh.wZgCypW += min;
        } else {
            cRHHlzuh = this;
            min = Math.min(i2, i5);
        }
        System.arraycopy(cRHHlzuh.yzolvGg, cRHHlzuh.LyrUgTu, bArr, i, min);
        cRHHlzuh.LyrUgTu += min;
        return min;
    }

    @Override // defpackage.wxsYeFdA7
    public final long qLct9R1Ik() {
        return this.QVd7WzeM;
    }

    @Override // defpackage.wxsYeFdA7
    public final void rj2oTU(int i) {
        f6rOkeW(i, false);
    }

    @Override // defpackage.wxsYeFdA7
    public final boolean u7AVZt5(byte[] bArr, int i, int i2, boolean Ads_z) {
        int min;
        int i3 = this.wZgCypW;
        if (i3 == 0) {
            min = 0;
        } else {
            min = Math.min(i3, i2);
            System.arraycopy(this.yzolvGg, 0, bArr, i, min);
            ezDzCv6(min);
        }
        int i4 = min;
        while (i4 < i2 && i4 != -1) {
            i4 = l844Z(bArr, i, i2, i4, Ads_z);
        }
        if (i4 != -1) {
            this.ETXmI += i4;
        }
        return i4 != -1;
    }

    @Override // defpackage.wxsYeFdA7
    public final void v1apS(int i) {
        LjzdkTaiR(i, false);
    }

    @Override // defpackage.wxsYeFdA7
    public final boolean wG8XtF(byte[] bArr, int i, int i2, boolean Ads_z) {
        if (!f6rOkeW(i2, Ads_z)) {
            return false;
        }
        System.arraycopy(this.yzolvGg, this.LyrUgTu - i2, bArr, i, i2);
        return true;
    }

    public final void whjgU(int i) {
        int i2 = this.LyrUgTu + i;
        int length = this.yzolvGg.length;
        if (i2 > length) {
            String str = to0.f6rOkeW;
            this.yzolvGg = Arrays.copyOf(this.yzolvGg, Math.max(Parser.ARGC_LIMIT + i2, Math.min(length + length, i2 + 524288)));
        }
    }

    @Override // defpackage.wxsYeFdA7
    public final long yzolvGg() {
        return this.ETXmI + this.LyrUgTu;
    }
}
