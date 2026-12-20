package defpackage;

import org.mozilla.javascript.Parser;

/* loaded from: classes2.dex */
public final class js implements cx1 {
    public boolean HFMOOd6dn;
    public int UgSSdblux;
    public final ZsGXTw2sM f6rOkeW = new ZsGXTw2sM(5);
    public long whjgU = 15000000;
    public long ezDzCv6 = 30000000;
    public long ul9uLJUM = 2500000;
    public long l844Z = 5000000;

    @Override // defpackage.cx1
    public final void ADIKda(s02 s02Var) {
        this.UgSSdblux = 0;
        this.HFMOOd6dn = false;
    }

    @Override // defpackage.cx1
    public final void HFMOOd6dn(bx1 bx1Var, LyWrbTPVj[] lyWrbTPVjArr) {
        int i;
        this.UgSSdblux = 0;
        for (LyWrbTPVj lyWrbTPVj : lyWrbTPVjArr) {
            if (lyWrbTPVj != null) {
                int i2 = this.UgSSdblux;
                int i3 = lyWrbTPVj.f6rOkeW().ezDzCv6;
                if (i3 == 0) {
                    i = 144310272;
                } else if (i3 == 1) {
                    i = 13107200;
                } else if (i3 != 2) {
                    i = 131072;
                    if (i3 != 3 && i3 != 5 && i3 != 6) {
                        Analytics_hLre3N.whjgU();
                        return;
                    }
                } else {
                    i = 131072000;
                }
                this.UgSSdblux = i2 + i;
            }
        }
        this.f6rOkeW.ZcicS(this.UgSSdblux);
    }

    @Override // defpackage.cx1
    public final void UgSSdblux(s02 s02Var) {
        this.UgSSdblux = 0;
        this.HFMOOd6dn = false;
        ZsGXTw2sM zsGXTw2sM = this.f6rOkeW;
        synchronized (zsGXTw2sM) {
            zsGXTw2sM.ZcicS(0);
        }
    }

    @Override // defpackage.cx1
    public final long ezDzCv6() {
        return 0L;
    }

    @Override // defpackage.cx1
    public final void f6rOkeW(s02 s02Var) {
        this.UgSSdblux = 0;
        this.HFMOOd6dn = false;
        ZsGXTw2sM zsGXTw2sM = this.f6rOkeW;
        synchronized (zsGXTw2sM) {
            zsGXTw2sM.ZcicS(0);
        }
    }

    @Override // defpackage.cx1
    public final boolean l844Z(bx1 bx1Var) {
        long j = bx1Var.UgSSdblux ? this.l844Z : this.ul9uLJUM;
        return j <= 0 || bx1Var.ul9uLJUM >= j;
    }

    @Override // defpackage.cx1
    public final mbcmDHmU ul9uLJUM(s02 s02Var) {
        return this.f6rOkeW;
    }

    @Override // defpackage.cx1
    public final boolean whjgU(bx1 bx1Var) {
        int i;
        long j = bx1Var.ul9uLJUM;
        boolean Ads_z = true;
        char c = j > this.ezDzCv6 ? (char) 0 : j < this.whjgU ? (char) 2 : (char) 1;
        ZsGXTw2sM zsGXTw2sM = this.f6rOkeW;
        synchronized (zsGXTw2sM) {
            i = zsGXTw2sM.QVd7WzeM * Parser.ARGC_LIMIT;
        }
        int i2 = this.UgSSdblux;
        if (c != 2 && (c != 1 || !this.HFMOOd6dn || i >= i2)) {
            Ads_z = false;
        }
        this.HFMOOd6dn = Ads_z;
        return Ads_z;
    }
}
