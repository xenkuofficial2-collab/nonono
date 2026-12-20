package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class zd1 extends hc1 {
    public int K9OlLG;
    public Uri LyrUgTu;
    public int VqSO4Lt;
    public boolean qLct9R1Ik;
    public byte[] wZgCypW;
    public final Billing_jm yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public zd1(byte[] bArr) {
        super(false);
        Billing_jm jmVar = new Billing_jm(15, bArr);
        this.yzolvGg = jmVar;
        PoseTrack_ATPsxy9L.IexGxNR(bArr.length > 0);
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.VqSO4Lt;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.wZgCypW;
        bArr2.getClass();
        System.arraycopy(bArr2, this.K9OlLG, bArr, i, min);
        this.K9OlLG += min;
        this.VqSO4Lt -= min;
        ezDzCv6(min);
        return min;
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        if (this.qLct9R1Ik) {
            this.qLct9R1Ik = false;
            l844Z();
        }
        this.LyrUgTu = null;
        this.wZgCypW = null;
    }

    @Override // defpackage.th1
    public final Uri UgSSdblux() {
        return this.LyrUgTu;
    }

    @Override // defpackage.th1
    public final long ul9uLJUM(ek1 ek1Var) {
        f6rOkeW(ek1Var);
        this.LyrUgTu = ek1Var.f6rOkeW;
        byte[] bArr = (byte[]) this.yzolvGg.AAWjF6fH;
        this.wZgCypW = bArr;
        long j = ek1Var.ezDzCv6;
        int length = bArr.length;
        if (j > length) {
            throw new ui1();
        }
        int i = (int) j;
        this.K9OlLG = i;
        int i2 = length - i;
        this.VqSO4Lt = i2;
        long j2 = ek1Var.ul9uLJUM;
        if (j2 != -1) {
            this.VqSO4Lt = (int) Math.min(i2, j2);
        }
        this.qLct9R1Ik = true;
        whjgU(ek1Var);
        return j2 != -1 ? j2 : this.VqSO4Lt;
    }
}
