package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class pR1mssnZ implements aPoUV194k, h30 {
    public static final pR1mssnZ ETXmI;
    public static final pR1mssnZ QVd7WzeM;
    public boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    static {
        int i = 0;
        QVd7WzeM = new pR1mssnZ(i, true);
        ETXmI = new pR1mssnZ(i, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (r9.pCMOplmOO(8) == 0) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pR1mssnZ(f51 f51Var, f41 f41Var) {
        this.ADIKda = 5;
        int i = f41Var.f6rOkeW;
        ByteBuffer byteBuffer = f41Var.whjgU;
        boolean Ads_z = false;
        PoseTrack_ATPsxy9L.IexGxNR(i == 6 || i == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        tg0 tg0Var = new tg0(min, bArr);
        if (f51Var.f6rOkeW) {
            throw new q31();
        }
        if (!tg0Var.HFMOOd6dn()) {
            int pCMOplmOO = tg0Var.pCMOplmOO(2);
            boolean HFMOOd6dn = tg0Var.HFMOOd6dn();
            if (f51Var.whjgU) {
                throw new q31();
            }
            if (HFMOOd6dn) {
                boolean HFMOOd6dn2 = (pCMOplmOO == 3 || pCMOplmOO == 0) ? true : tg0Var.HFMOOd6dn();
                tg0Var.l844Z();
                if (!f51Var.ul9uLJUM) {
                    throw new q31();
                }
                if (tg0Var.HFMOOd6dn()) {
                    if (!f51Var.l844Z) {
                        throw new q31();
                    }
                    tg0Var.l844Z();
                }
                if (f51Var.ezDzCv6) {
                    throw new q31();
                }
                if (pCMOplmOO != 3) {
                    tg0Var.l844Z();
                }
                tg0Var.UgSSdblux(f51Var.UgSSdblux);
                if (pCMOplmOO != 2 && pCMOplmOO != 0 && !HFMOOd6dn2) {
                    tg0Var.UgSSdblux(3);
                }
                if (pCMOplmOO != 3) {
                    if (pCMOplmOO != 0) {
                    }
                }
            }
            Ads_z = true;
        }
        this.AAWjF6fH = Ads_z;
    }

    public String toString() {
        switch (this.ADIKda) {
            case 0:
                boolean Ads_z = !this.AAWjF6fH;
                StringBuilder sb = new StringBuilder(String.valueOf(Ads_z).length() + 33);
                sb.append("IncorrectFragmentation{expected=");
                sb.append(Ads_z);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        e30 e30Var = (e30) obj;
        switch (this.ADIKda) {
            case 1:
                e30Var.HyZdy(this.AAWjF6fH);
                break;
            default:
                e30Var.vnhhF08tq(this.AAWjF6fH);
                break;
        }
    }

    public /* synthetic */ pR1mssnZ(int i, boolean Ads_z) {
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
    }

    public /* synthetic */ pR1mssnZ(int i) {
        this.ADIKda = i;
    }
}
