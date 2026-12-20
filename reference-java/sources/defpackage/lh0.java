package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final /* synthetic */ class lh0 implements j10 {
    public final /* synthetic */ gi AAWjF6fH;
    public final /* synthetic */ hh0 ADIKda;

    public /* synthetic */ lh0(hh0 hh0Var, gi giVar) {
        this.ADIKda = hh0Var;
        this.AAWjF6fH = giVar;
    }

    @Override // defpackage.j10
    public final void Dvw0y(Ads_q90 q90Var) {
        this.ADIKda.Dvw0y(q90Var);
        gi giVar = this.AAWjF6fH;
        if (giVar != null) {
            try {
                Parcel ZcicS = giVar.ZcicS();
                o8.ezDzCv6(ZcicS, q90Var);
                giVar.WAs82OgJ(ZcicS, 3);
            } catch (RemoteException e) {
                s90.ADIKda(e, "#007 Could not call remote method.");
            }
        }
        if (giVar != null) {
            try {
                int i = q90Var.ADIKda;
                Parcel ZcicS2 = giVar.ZcicS();
                ZcicS2.writeInt(i);
                giVar.WAs82OgJ(ZcicS2, 2);
            } catch (RemoteException e2) {
                s90.ADIKda(e2, "#007 Could not call remote method.");
            }
        }
    }
}
