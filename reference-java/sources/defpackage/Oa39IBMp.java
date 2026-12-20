package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class Oa39IBMp extends VEfAi {
    public final /* synthetic */ int AAWjF6fH = 0;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Oa39IBMp(HOSPPx hOSPPx, pvwaZB pvwazb, pvwaZB pvwazb2) {
        super(pvwazb);
        this.QVd7WzeM = pvwazb2;
        this.ETXmI = hOSPPx;
    }

    @Override // defpackage.VEfAi
    public final void f6rOkeW() {
        X7RnyGYl5 vzo0scee6;
        int i = this.AAWjF6fH;
        Object obj = this.QVd7WzeM;
        Object obj2 = this.ETXmI;
        int i2 = 0;
        switch (i) {
            case 0:
                HOSPPx hOSPPx = (HOSPPx) obj2;
                try {
                    X7RnyGYl5 x7RnyGYl5 = hOSPPx.l844Z.yzolvGg;
                    String str = hOSPPx.f6rOkeW;
                    Bundle pCMOplmOO = HOSPPx.pCMOplmOO();
                    b8AGmrOO b8agmroo = new b8AGmrOO(hOSPPx, (pvwaZB) obj, 1);
                    vZO0sceE6 vzo0scee62 = (vZO0sceE6) x7RnyGYl5;
                    Parcel vnhhF08tq = vzo0scee62.vnhhF08tq();
                    vnhhF08tq.writeString(str);
                    int i3 = durI2Uf.f6rOkeW;
                    vnhhF08tq.writeInt(1);
                    pCMOplmOO.writeToParcel(vnhhF08tq, 0);
                    vnhhF08tq.writeStrongBinder(b8agmroo);
                    vzo0scee62.rinpGNjq6(vnhhF08tq, 10);
                    break;
                } catch (RemoteException e) {
                    HOSPPx.HFMOOd6dn.ezDzCv6(e, "keepAlive", new Object[0]);
                    return;
                }
            default:
                PH81W6B ph81w6b = (PH81W6B) ((ic2VA) obj2).whjgU;
                IBinder iBinder = (IBinder) obj;
                int i4 = tQcWgEBF.AAWjF6fH;
                if (iBinder == null) {
                    vzo0scee6 = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
                    vzo0scee6 = queryLocalInterface instanceof X7RnyGYl5 ? (X7RnyGYl5) queryLocalInterface : new vZO0sceE6(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetModuleService");
                }
                ph81w6b.yzolvGg = vzo0scee6;
                fa1 fa1Var = ph81w6b.whjgU;
                fa1Var.ul9uLJUM("linkToDeath", new Object[0]);
                try {
                    ((vZO0sceE6) ph81w6b.yzolvGg).ADIKda.linkToDeath(ph81w6b.AAWjF6fH, 0);
                } catch (RemoteException e2) {
                    fa1Var.ezDzCv6(e2, "linkToDeath failed", new Object[0]);
                }
                ph81w6b.HFMOOd6dn = false;
                ArrayList arrayList = ph81w6b.ul9uLJUM;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj3 = arrayList.get(i2);
                    i2++;
                    ((Runnable) obj3).run();
                }
                ph81w6b.ul9uLJUM.clear();
                break;
        }
    }

    public Oa39IBMp(ic2VA ic2va, IBinder iBinder) {
        this.QVd7WzeM = iBinder;
        this.ETXmI = ic2va;
    }
}
