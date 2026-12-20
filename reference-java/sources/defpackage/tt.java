package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final /* synthetic */ class tt implements Runnable {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ vt ADIKda;
    public final /* synthetic */ boolean ETXmI;
    public final /* synthetic */ int QVd7WzeM;
    public final /* synthetic */ boolean yzolvGg;

    public /* synthetic */ tt(vt vtVar, int i, int i2, boolean Ads_z, boolean z2) {
        this.ADIKda = vtVar;
        this.AAWjF6fH = i;
        this.QVd7WzeM = i2;
        this.ETXmI = Ads_z;
        this.yzolvGg = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ?? r9;
        ?? r2;
        Ads_ha0 ha0Var;
        Ads_ha0 ha0Var2;
        Ads_ha0 ha0Var3;
        vt vtVar = this.ADIKda;
        int i2 = this.AAWjF6fH;
        int i3 = this.QVd7WzeM;
        boolean Ads_z = this.ETXmI;
        boolean z2 = this.yzolvGg;
        synchronized (vtVar.AAWjF6fH) {
            try {
                boolean z3 = vtVar.wZgCypW;
                if (z3 || i3 != 1) {
                    i = i3;
                    r9 = false;
                } else {
                    i3 = 1;
                    i = 1;
                    r9 = true;
                }
                ?? r1 = i2 != i3;
                if (r1 == true && i == 1) {
                    r2 = true;
                    i = 1;
                } else {
                    r2 = false;
                }
                ?? r11 = r1 == true && i == 2;
                ?? r12 = r1 == true && i == 3;
                vtVar.wZgCypW = z3 || r9 == true;
                if (r9 != false) {
                    try {
                        Ads_ha0 ha0Var4 = vtVar.LyrUgTu;
                        if (ha0Var4 != null) {
                            ha0Var4.whjgU();
                        }
                    } catch (RemoteException e) {
                        s90.ADIKda(e, "#007 Could not call remote method.");
                    }
                }
                if (r2 != false && (ha0Var3 = vtVar.LyrUgTu) != null) {
                    ha0Var3.WAs82OgJ(ha0Var3.ZcicS(), 2);
                }
                if (r11 != false && (ha0Var2 = vtVar.LyrUgTu) != null) {
                    ha0Var2.l844Z();
                }
                if (r12 != false) {
                    Ads_ha0 ha0Var5 = vtVar.LyrUgTu;
                    if (ha0Var5 != null) {
                        ha0Var5.HFMOOd6dn();
                    }
                    vtVar.ADIKda.O6GpiiET();
                }
                if (Ads_z != z2 && (ha0Var = vtVar.LyrUgTu) != null) {
                    Parcel ZcicS = ha0Var.ZcicS();
                    ClassLoader classLoader = o8.f6rOkeW;
                    ZcicS.writeInt(z2 ? 1 : 0);
                    ha0Var.WAs82OgJ(ZcicS, 5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
