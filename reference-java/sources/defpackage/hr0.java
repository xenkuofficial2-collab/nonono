package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class hr0 implements Runnable {
    public final /* synthetic */ Ads_yq0 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public hr0(Ads_yq0 yq0Var) {
        this.ADIKda = 0;
        Objects.requireNonNull(yq0Var);
        this.AAWjF6fH = yq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Ads_yq0 yq0Var = this.AAWjF6fH;
        switch (i) {
            case 0:
                yq0Var.v1apS();
                break;
            case 1:
                el elVar = yq0Var.pCMOplmOO;
                if (elVar != null) {
                    try {
                        oo0 oo0Var = (oo0) yq0Var.l844Z.get();
                        Parcel ZcicS = elVar.ZcicS();
                        o8.ezDzCv6(ZcicS, oo0Var);
                        elVar.WAs82OgJ(ZcicS, 2);
                    } catch (RemoteException unused) {
                        int i2 = s90.whjgU;
                        s90.HFMOOd6dn("Failed to call onAdsExhausted");
                    }
                }
                on onVar = yq0Var.ADIKda;
                if (onVar != null) {
                    try {
                        String str = yq0Var.ETXmI;
                        Parcel ZcicS2 = onVar.ZcicS();
                        ZcicS2.writeString(str);
                        onVar.WAs82OgJ(ZcicS2, 2);
                        break;
                    } catch (RemoteException unused2) {
                        int i3 = s90.whjgU;
                        s90.HFMOOd6dn("Failed to call onAdsExhausted");
                        return;
                    }
                }
                break;
            case 2:
                if (yq0Var.VqSO4Lt != null) {
                    yq0Var.qLct9R1Ik.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    int rj2oTU = yq0Var.rj2oTU();
                    String HFMOOd6dn = yq0Var.HFMOOd6dn();
                    yq0Var.VqSO4Lt.qLct9R1Ik("pae", "paeo_ts", currentTimeMillis, rj2oTU, 0, null, yq0Var.rj2oTU, HFMOOd6dn);
                    break;
                }
                break;
            case 3:
                yq0Var.l844Z();
                break;
            case 4:
                yq0Var.l844Z();
                break;
            default:
                yq0Var.LjzdkTaiR();
                break;
        }
    }

    public /* synthetic */ hr0(Ads_yq0 yq0Var, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = yq0Var;
    }
}
