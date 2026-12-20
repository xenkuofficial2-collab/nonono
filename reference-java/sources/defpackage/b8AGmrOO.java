package defpackage;

import android.os.Bundle;
import com.google.android.play.core.assetpacks.bs;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class b8AGmrOO extends diB1FebI9 {
    public final /* synthetic */ int ETXmI;
    public final /* synthetic */ HOSPPx yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ b8AGmrOO(HOSPPx hOSPPx, pvwaZB pvwazb, int i) {
        super(hOSPPx, pvwazb);
        this.ETXmI = i;
        this.yzolvGg = hOSPPx;
    }

    @Override // defpackage.diB1FebI9
    public void MknLd6D(Bundle bundle) {
        switch (this.ETXmI) {
            case 1:
                PH81W6B ph81w6b = this.yzolvGg.l844Z;
                pvwaZB pvwazb = this.AAWjF6fH;
                ph81w6b.ul9uLJUM(pvwazb);
                int i = bundle.getInt("error_code");
                HOSPPx.HFMOOd6dn.whjgU("onError(%d)", Integer.valueOf(i));
                pvwazb.whjgU(new KsCzd(i));
                break;
            default:
                super.MknLd6D(bundle);
                break;
        }
    }

    @Override // defpackage.diB1FebI9
    public void i7GiwZz(List list) {
        switch (this.ETXmI) {
            case 0:
                super.i7GiwZz(list);
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Bundle bundle = (Bundle) it.next();
                    HOSPPx hOSPPx = this.yzolvGg;
                    bs bsVar = (bs) DAUK5.f6rOkeW(bundle, hOSPPx.whjgU, hOSPPx.ezDzCv6).whjgU.values().iterator().next();
                    if (bsVar == null) {
                        HOSPPx.HFMOOd6dn.whjgU("onGetSessionStates: Bundle contained Ads_no pack.", new Object[0]);
                    }
                    int i = bsVar.whjgU;
                    if (i == 1 || i == 7 || i == 2 || i == 9 || i == 3) {
                        arrayList.add(bsVar.f6rOkeW);
                    }
                }
                this.AAWjF6fH.ezDzCv6(arrayList);
                break;
            default:
                super.i7GiwZz(list);
                break;
        }
    }

    @Override // defpackage.diB1FebI9
    public void ubMtR(Bundle bundle, Bundle bundle2) {
        switch (this.ETXmI) {
            case 1:
                super.ubMtR(bundle, bundle2);
                HOSPPx hOSPPx = this.yzolvGg;
                if (!hOSPPx.UgSSdblux.compareAndSet(true, false)) {
                    HOSPPx.HFMOOd6dn.l844Z("Expected keepingAlive to be true, but was false.", new Object[0]);
                }
                if (bundle.getBoolean("keep_alive")) {
                    hOSPPx.f();
                    break;
                }
                break;
            default:
                super.ubMtR(bundle, bundle2);
                break;
        }
    }
}
