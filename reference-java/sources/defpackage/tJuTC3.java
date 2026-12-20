package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes2.dex */
public final class tJuTC3 extends VEfAi {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ HOSPPx ETXmI;
    public final /* synthetic */ pvwaZB QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public tJuTC3(HOSPPx hOSPPx, pvwaZB pvwazb, int i, pvwaZB pvwazb2) {
        super(pvwazb);
        this.AAWjF6fH = i;
        this.QVd7WzeM = pvwazb2;
        this.ETXmI = hOSPPx;
    }

    @Override // defpackage.VEfAi
    public final void f6rOkeW() {
        HOSPPx hOSPPx = this.ETXmI;
        try {
            X7RnyGYl5 x7RnyGYl5 = hOSPPx.ul9uLJUM.yzolvGg;
            String str = hOSPPx.f6rOkeW;
            int i = this.AAWjF6fH;
            Bundle bundle = new Bundle();
            bundle.putInt("session_id", i);
            Bundle pCMOplmOO = HOSPPx.pCMOplmOO();
            EQBzj eQBzj = new EQBzj(hOSPPx, this.QVd7WzeM, 3);
            vZO0sceE6 vzo0scee6 = (vZO0sceE6) x7RnyGYl5;
            Parcel vnhhF08tq = vzo0scee6.vnhhF08tq();
            vnhhF08tq.writeString(str);
            int i2 = durI2Uf.f6rOkeW;
            vnhhF08tq.writeInt(1);
            bundle.writeToParcel(vnhhF08tq, 0);
            vnhhF08tq.writeInt(1);
            pCMOplmOO.writeToParcel(vnhhF08tq, 0);
            vnhhF08tq.writeStrongBinder(eQBzj);
            vzo0scee6.rinpGNjq6(vnhhF08tq, 9);
        } catch (RemoteException e) {
            HOSPPx.HFMOOd6dn.ezDzCv6(e, "notifySessionFailed", new Object[0]);
        }
    }
}
