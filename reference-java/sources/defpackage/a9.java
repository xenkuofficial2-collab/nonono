package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class a9 implements pr1 {
    public final /* synthetic */ int f6rOkeW;

    public a9(l30 l30Var) {
        this.f6rOkeW = 21;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return new z8();
            case 1:
                bu buVar = new bu();
                buVar.f6rOkeW = null;
                return buVar;
            case 2:
                return h32.YjE2wtb2.pCMOplmOO;
            case 3:
                ExecutorService executorService = kq.HFMOOd6dn;
                Graphics_ucfY3hUbt.lfEweIeJ(executorService);
                return new yc0(7, executorService);
            case 4:
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setPackage("com.android.vending");
                intent.setData(Uri.parse("https://play.google.com/d"));
                return intent;
            case 5:
                String str = Ads_k3.HFMOOd6dn.UgSSdblux;
                Graphics_ucfY3hUbt.lfEweIeJ(str);
                return str;
            case 6:
                return new ArrayDeque();
            case 7:
                return new Graphics_gYOzq72AO(25);
            case 8:
                return new Graphics_gYOzq72AO(29);
            case 9:
                return new UI_ap(0);
            case 10:
                return h32.YjE2wtb2.u7AVZt5;
            case 11:
                return new iw();
            case 12:
                return ka.APP_OPEN;
            case 13:
                return "app_open_ad";
            case 14:
                return ka.BANNER;
            case 15:
                return "banner";
            case 16:
                return new f00();
            case 17:
                return new Ads_p00();
            case 18:
                return new u20();
            case 19:
                b30 b30Var = new b30();
                qc qcVar = PoseTrack_tc.xTazqb;
                g5 g5Var = g5.l844Z;
                b30Var.ADIKda = ((Integer) g5Var.ezDzCv6.f6rOkeW(qcVar)).intValue();
                b30Var.AAWjF6fH = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.zXAtVx4u)).intValue();
                return b30Var;
            case 20:
                Set set = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set);
                return set;
            case 21:
                Set set2 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set2);
                return set2;
            case 22:
                Set set3 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set3);
                return set3;
            case 23:
                Set set4 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set4);
                return set4;
            case 24:
                Set set5 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set5);
                return set5;
            case 25:
                Set set6 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set6);
                return set6;
            case 26:
                Set set7 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set7);
                return set7;
            case 27:
                Set set8 = Collections.EMPTY_SET;
                Graphics_ucfY3hUbt.lfEweIeJ(set8);
                return set8;
            case 28:
                return new t30();
            default:
                return ka.INTERSTITIAL;
        }
    }

    public /* synthetic */ a9(int i) {
        this.f6rOkeW = i;
    }
}
