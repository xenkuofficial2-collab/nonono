package defpackage;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ls implements th1 {
    public final long AAWjF6fH;
    public final zd1 ADIKda;
    public long ETXmI;
    public final th1 QVd7WzeM;
    public Uri yzolvGg;

    public ls(zd1 zd1Var, int i, th1 th1Var) {
        this.ADIKda = zd1Var;
        this.AAWjF6fH = i;
        this.QVd7WzeM = th1Var;
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        int i3;
        long j = this.ETXmI;
        long j2 = this.AAWjF6fH;
        if (j < j2) {
            int ADIKda = this.ADIKda.ADIKda(bArr, i, (int) Math.min(i2, j2 - j));
            long j3 = this.ETXmI + ADIKda;
            this.ETXmI = j3;
            i3 = ADIKda;
            j = j3;
        } else {
            i3 = 0;
        }
        if (j < j2) {
            return i3;
        }
        int ADIKda2 = this.QVd7WzeM.ADIKda(bArr, i + i3, i2 - i3);
        int i4 = i3 + ADIKda2;
        this.ETXmI += ADIKda2;
        return i4;
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        this.ADIKda.mo307ETXmI();
        this.QVd7WzeM.mo307ETXmI();
    }

    @Override // defpackage.th1
    public final void LyrUgTu(es1 es1Var) {
    }

    @Override // defpackage.th1
    public final Uri UgSSdblux() {
        return this.yzolvGg;
    }

    @Override // defpackage.th1
    public final Map pCMOplmOO() {
        return r51.ETXmI;
    }

    @Override // defpackage.th1
    public final long ul9uLJUM(ek1 ek1Var) {
        ek1 ek1Var2;
        ek1 ek1Var3;
        ek1 ek1Var4;
        Uri uri = ek1Var.f6rOkeW;
        long j = ek1Var.ul9uLJUM;
        this.yzolvGg = uri;
        long j2 = ek1Var.ezDzCv6;
        long j3 = this.AAWjF6fH;
        if (j2 >= j3) {
            ek1Var2 = null;
        } else {
            long j4 = j3 - j2;
            if (j != -1) {
                j4 = Math.min(j, j4);
            }
            ek1Var2 = new ek1(uri, j2, j4);
        }
        if (j == -1 || j2 + j > j3) {
            ek1Var3 = ek1Var2;
            ek1Var4 = new ek1(uri, Math.max(j3, j2), j != -1 ? Math.min(j, (j2 + j) - j3) : -1L);
        } else {
            ek1Var3 = ek1Var2;
            ek1Var4 = null;
        }
        long ul9uLJUM = ek1Var3 != null ? this.ADIKda.ul9uLJUM(ek1Var3) : 0L;
        long ul9uLJUM2 = ek1Var4 != null ? this.QVd7WzeM.ul9uLJUM(ek1Var4) : 0L;
        this.ETXmI = j2;
        if (ul9uLJUM == -1 || ul9uLJUM2 == -1) {
            return -1L;
        }
        return ul9uLJUM + ul9uLJUM2;
    }
}
