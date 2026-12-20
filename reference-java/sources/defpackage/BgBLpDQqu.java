package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class BgBLpDQqu extends VEfAi {
    public final /* synthetic */ ArrayList AAWjF6fH;
    public final /* synthetic */ pvwaZB ETXmI;
    public final /* synthetic */ HashMap QVd7WzeM;
    public final /* synthetic */ HOSPPx yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public BgBLpDQqu(HOSPPx hOSPPx, pvwaZB pvwazb, ArrayList arrayList, HashMap hashMap, pvwaZB pvwazb2) {
        super(pvwazb);
        this.AAWjF6fH = arrayList;
        this.QVd7WzeM = hashMap;
        this.ETXmI = pvwazb2;
        this.yzolvGg = hOSPPx;
    }

    @Override // defpackage.VEfAi
    public final void f6rOkeW() {
        pvwaZB pvwazb = this.ETXmI;
        HOSPPx hOSPPx = this.yzolvGg;
        ArrayList arrayList = this.AAWjF6fH;
        ArrayList ETXmI = HOSPPx.ETXmI(arrayList);
        try {
            X7RnyGYl5 x7RnyGYl5 = hOSPPx.ul9uLJUM.yzolvGg;
            String str = hOSPPx.f6rOkeW;
            Bundle QVd7WzeM = HOSPPx.QVd7WzeM(this.QVd7WzeM);
            ZSbDn7oq zSbDn7oq = new ZSbDn7oq(hOSPPx, pvwazb, hOSPPx.whjgU, hOSPPx.ezDzCv6);
            vZO0sceE6 vzo0scee6 = (vZO0sceE6) x7RnyGYl5;
            Parcel vnhhF08tq = vzo0scee6.vnhhF08tq();
            vnhhF08tq.writeString(str);
            vnhhF08tq.writeTypedList(ETXmI);
            int i = durI2Uf.f6rOkeW;
            vnhhF08tq.writeInt(1);
            QVd7WzeM.writeToParcel(vnhhF08tq, 0);
            vnhhF08tq.writeStrongBinder(zSbDn7oq);
            vzo0scee6.rinpGNjq6(vnhhF08tq, 2);
        } catch (RemoteException e) {
            HOSPPx.HFMOOd6dn.ezDzCv6(e, "startDownload(%s)", arrayList);
            pvwazb.whjgU(new RuntimeException(e));
        }
    }
}
