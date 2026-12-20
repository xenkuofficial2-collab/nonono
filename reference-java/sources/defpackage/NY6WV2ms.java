package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class NY6WV2ms extends VEfAi {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ pvwaZB QVd7WzeM;
    public final /* synthetic */ Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public NY6WV2ms(PH81W6B ph81w6b, pvwaZB pvwazb, pvwaZB pvwazb2, VEfAi vEfAi) {
        super(pvwazb);
        this.AAWjF6fH = 2;
        this.QVd7WzeM = pvwazb2;
        this.yzolvGg = vEfAi;
        this.ETXmI = ph81w6b;
    }

    @Override // defpackage.VEfAi
    public final void f6rOkeW() {
        int i = 14;
        int i2 = 0;
        switch (this.AAWjF6fH) {
            case 0:
                HOSPPx hOSPPx = (HOSPPx) this.ETXmI;
                List list = (List) this.yzolvGg;
                ArrayList ETXmI = HOSPPx.ETXmI(list);
                try {
                    X7RnyGYl5 x7RnyGYl5 = hOSPPx.ul9uLJUM.yzolvGg;
                    String str = hOSPPx.f6rOkeW;
                    Bundle pCMOplmOO = HOSPPx.pCMOplmOO();
                    EQBzj eQBzj = new EQBzj(hOSPPx, this.QVd7WzeM, 0);
                    vZO0sceE6 vzo0scee6 = (vZO0sceE6) x7RnyGYl5;
                    Parcel vnhhF08tq = vzo0scee6.vnhhF08tq();
                    vnhhF08tq.writeString(str);
                    vnhhF08tq.writeTypedList(ETXmI);
                    int i3 = durI2Uf.f6rOkeW;
                    vnhhF08tq.writeInt(1);
                    pCMOplmOO.writeToParcel(vnhhF08tq, 0);
                    vnhhF08tq.writeStrongBinder(eQBzj);
                    vzo0scee6.rinpGNjq6(vnhhF08tq, 14);
                    return;
                } catch (RemoteException e) {
                    HOSPPx.HFMOOd6dn.ezDzCv6(e, "cancelDownloads(%s)", list);
                    return;
                }
            case 1:
                pvwaZB pvwazb = this.QVd7WzeM;
                HOSPPx hOSPPx2 = (HOSPPx) this.ETXmI;
                try {
                    X7RnyGYl5 x7RnyGYl52 = hOSPPx2.ul9uLJUM.yzolvGg;
                    String str2 = hOSPPx2.f6rOkeW;
                    Bundle QVd7WzeM = HOSPPx.QVd7WzeM((HashMap) this.yzolvGg);
                    b8AGmrOO b8agmroo = new b8AGmrOO(hOSPPx2, pvwazb, i2);
                    vZO0sceE6 vzo0scee62 = (vZO0sceE6) x7RnyGYl52;
                    Parcel vnhhF08tq2 = vzo0scee62.vnhhF08tq();
                    vnhhF08tq2.writeString(str2);
                    int i4 = durI2Uf.f6rOkeW;
                    vnhhF08tq2.writeInt(1);
                    QVd7WzeM.writeToParcel(vnhhF08tq2, 0);
                    vnhhF08tq2.writeStrongBinder(b8agmroo);
                    vzo0scee62.rinpGNjq6(vnhhF08tq2, 5);
                    return;
                } catch (RemoteException e2) {
                    HOSPPx.HFMOOd6dn.ezDzCv6(e2, "syncPacks", new Object[0]);
                    pvwazb.whjgU(new RuntimeException(e2));
                    return;
                }
            default:
                synchronized (((PH81W6B) this.ETXmI).UgSSdblux) {
                    try {
                        PH81W6B ph81w6b = (PH81W6B) this.ETXmI;
                        pvwaZB pvwazb2 = this.QVd7WzeM;
                        ph81w6b.l844Z.add(pvwazb2);
                        pvwazb2.f6rOkeW.whjgU(new v01(ph81w6b, i, pvwazb2));
                        if (((PH81W6B) this.ETXmI).QVd7WzeM.getAndIncrement() > 0) {
                            ((PH81W6B) this.ETXmI).whjgU.ul9uLJUM("Already connected to the service.", new Object[0]);
                        }
                        PH81W6B.whjgU((PH81W6B) this.ETXmI, (VEfAi) this.yzolvGg);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ NY6WV2ms(HOSPPx hOSPPx, pvwaZB pvwazb, Object obj, pvwaZB pvwazb2, int i) {
        super(pvwazb);
        this.AAWjF6fH = i;
        this.yzolvGg = obj;
        this.QVd7WzeM = pvwazb2;
        this.ETXmI = hOSPPx;
    }
}
