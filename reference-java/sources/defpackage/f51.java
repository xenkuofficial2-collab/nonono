package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class f51 {
    public final boolean AAWjF6fH;
    public final boolean ADIKda;
    public final byte ETXmI;
    public final int HFMOOd6dn;
    public final boolean QVd7WzeM;
    public final int UgSSdblux;
    public final boolean ezDzCv6;
    public final boolean f6rOkeW;
    public final boolean l844Z;
    public final boolean pCMOplmOO;
    public final boolean ul9uLJUM;
    public final boolean whjgU;
    public final byte yzolvGg;

    /* JADX WARN: Removed duplicated region for block: B:65:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f51(f41 f41Var) {
        byte Ads_b;
        int i = f41Var.f6rOkeW;
        ByteBuffer byteBuffer = f41Var.whjgU;
        boolean Ads_z = false;
        PoseTrack_ATPsxy9L.IexGxNR(i == 1);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        tg0 tg0Var = new tg0(remaining, bArr);
        this.HFMOOd6dn = tg0Var.pCMOplmOO(3);
        tg0Var.l844Z();
        boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
        this.f6rOkeW = HFMOOd6dn;
        if (HFMOOd6dn) {
            tg0Var.pCMOplmOO(5);
            this.whjgU = false;
            this.pCMOplmOO = false;
        } else {
            if (tg0Var.HFMOOd6dn()) {
                tg0Var.UgSSdblux(64);
                if (tg0Var.HFMOOd6dn()) {
                    int i2 = 0;
                    while (!tg0Var.HFMOOd6dn()) {
                        i2++;
                    }
                    if (i2 < 32) {
                        tg0Var.UgSSdblux(i2);
                    }
                }
                boolean HFMOOd6dn2 = tg0Var.HFMOOd6dn();
                this.whjgU = HFMOOd6dn2;
                if (HFMOOd6dn2) {
                    tg0Var.UgSSdblux(47);
                }
            } else {
                this.whjgU = false;
            }
            this.pCMOplmOO = tg0Var.HFMOOd6dn();
            int pCMOplmOO = tg0Var.pCMOplmOO(5);
            for (int i3 = 0; i3 <= pCMOplmOO; i3++) {
                tg0Var.UgSSdblux(12);
                if (i3 == 0) {
                    if (tg0Var.pCMOplmOO(5) > 7) {
                        tg0Var.HFMOOd6dn();
                    }
                } else if (tg0Var.pCMOplmOO(5) > 7) {
                    tg0Var.l844Z();
                }
                if (this.whjgU) {
                    tg0Var.l844Z();
                }
                if (this.pCMOplmOO && tg0Var.HFMOOd6dn()) {
                    if (i3 == 0) {
                        tg0Var.pCMOplmOO(4);
                    } else {
                        tg0Var.UgSSdblux(4);
                    }
                }
            }
        }
        int pCMOplmOO2 = tg0Var.pCMOplmOO(4);
        int pCMOplmOO3 = tg0Var.pCMOplmOO(4);
        tg0Var.UgSSdblux(pCMOplmOO2 + 1);
        tg0Var.UgSSdblux(pCMOplmOO3 + 1);
        if (this.f6rOkeW) {
            this.ezDzCv6 = false;
        } else {
            boolean HFMOOd6dn3 = tg0Var.HFMOOd6dn();
            this.ezDzCv6 = HFMOOd6dn3;
            if (HFMOOd6dn3) {
                tg0Var.UgSSdblux(4);
                tg0Var.UgSSdblux(3);
            }
        }
        tg0Var.UgSSdblux(3);
        if (this.f6rOkeW) {
            this.l844Z = true;
            this.ul9uLJUM = true;
            this.UgSSdblux = 0;
        } else {
            tg0Var.UgSSdblux(4);
            boolean HFMOOd6dn4 = tg0Var.HFMOOd6dn();
            if (HFMOOd6dn4) {
                tg0Var.UgSSdblux(2);
            }
            if (tg0Var.HFMOOd6dn()) {
                this.ul9uLJUM = true;
            } else {
                boolean HFMOOd6dn5 = tg0Var.HFMOOd6dn();
                this.ul9uLJUM = HFMOOd6dn5;
                if (!HFMOOd6dn5) {
                    this.l844Z = true;
                    if (HFMOOd6dn4) {
                        this.UgSSdblux = 0;
                    } else {
                        this.UgSSdblux = tg0Var.pCMOplmOO(3) + 1;
                    }
                }
            }
            if (tg0Var.HFMOOd6dn()) {
                this.l844Z = true;
            } else {
                this.l844Z = tg0Var.HFMOOd6dn();
            }
            if (HFMOOd6dn4) {
            }
        }
        tg0Var.UgSSdblux(3);
        boolean HFMOOd6dn6 = tg0Var.HFMOOd6dn();
        if (this.HFMOOd6dn == 2 && HFMOOd6dn6) {
            this.ADIKda = tg0Var.HFMOOd6dn();
        } else {
            this.ADIKda = false;
        }
        if (this.HFMOOd6dn != 1) {
            this.AAWjF6fH = tg0Var.HFMOOd6dn();
        } else {
            this.AAWjF6fH = false;
        }
        if (tg0Var.HFMOOd6dn()) {
            this.ETXmI = (byte) tg0Var.pCMOplmOO(8);
            this.yzolvGg = (byte) tg0Var.pCMOplmOO(8);
            Ads_b = (byte) tg0Var.pCMOplmOO(8);
        } else {
            this.ETXmI = (byte) 0;
            this.yzolvGg = (byte) 0;
            Ads_b = 0;
        }
        if (this.AAWjF6fH) {
            tg0Var.l844Z();
            this.QVd7WzeM = false;
        } else if (this.ETXmI == 1 && this.yzolvGg == 13 && Ads_b == 0) {
            this.QVd7WzeM = false;
        } else {
            tg0Var.l844Z();
            int i4 = this.HFMOOd6dn;
            if (i4 == 0) {
                this.QVd7WzeM = true;
                Ads_z = true;
            } else if (i4 == 1) {
                this.QVd7WzeM = false;
            } else if (this.ADIKda) {
                boolean HFMOOd6dn7 = tg0Var.HFMOOd6dn();
                this.QVd7WzeM = HFMOOd6dn7;
                if (HFMOOd6dn7) {
                    Ads_z = tg0Var.HFMOOd6dn();
                }
            } else {
                this.QVd7WzeM = true;
            }
            if (this.QVd7WzeM && Ads_z) {
                tg0Var.pCMOplmOO(2);
            }
        }
        tg0Var.l844Z();
    }
}
