package defpackage;

import android.webkit.CookieManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ju implements pr1 {
    public final or1 ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final or1 whjgU;

    public /* synthetic */ ju(or1 or1Var, or1 or1Var2, int i) {
        this.f6rOkeW = i;
        this.whjgU = or1Var;
        this.ezDzCv6 = or1Var2;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        jq jqVar;
        int i = this.f6rOkeW;
        or1 or1Var = this.ezDzCv6;
        or1 or1Var2 = this.whjgU;
        switch (i) {
            case 0:
                return new iu((bu) or1Var2.ul9uLJUM(), (da0) or1Var.ul9uLJUM());
            case 1:
                return new ku((ScheduledExecutorService) or1Var.ul9uLJUM());
            case 2:
                return ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wb4yn3)).booleanValue() ? new UI_c6((UI_a6) or1Var.ul9uLJUM()) : new UI_c6((UI_a6) or1Var2.ul9uLJUM());
            case 3:
                v8 v8Var = (v8) or1Var2.ul9uLJUM();
                hj hjVar = (hj) or1Var.ul9uLJUM();
                qc qcVar = PoseTrack_tc.rz12Ox7;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    jqVar = kq.ezDzCv6;
                } else {
                    jqVar = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.J0aYs)).booleanValue() ? kq.f6rOkeW : kq.UgSSdblux;
                }
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar);
                return new kx(v8Var.ezDzCv6, hjVar, jqVar);
            case 4:
                ox oxVar = (ox) or1Var2.ul9uLJUM();
                jq jqVar2 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar2);
                Set singleton = ((JSONObject) or1Var.ul9uLJUM()) == null ? Collections.EMPTY_SET : Collections.singleton(new y30(oxVar, jqVar2));
                Graphics_ucfY3hUbt.lfEweIeJ(singleton);
                return singleton;
            case 5:
                ox oxVar2 = (ox) or1Var2.ul9uLJUM();
                jq jqVar3 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar3);
                Set singleton2 = ((JSONObject) or1Var.ul9uLJUM()) == null ? Collections.EMPTY_SET : Collections.singleton(new y30(oxVar2, jqVar3));
                Graphics_ucfY3hUbt.lfEweIeJ(singleton2);
                return singleton2;
            case 6:
                ox oxVar3 = (ox) or1Var2.ul9uLJUM();
                jq jqVar4 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar4);
                Set singleton3 = ((JSONObject) or1Var.ul9uLJUM()) == null ? Collections.EMPTY_SET : Collections.singleton(new y30(oxVar3, jqVar4));
                Graphics_ucfY3hUbt.lfEweIeJ(singleton3);
                return singleton3;
            case 7:
                ox oxVar4 = (ox) or1Var2.ul9uLJUM();
                jq jqVar5 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar5);
                Set singleton4 = ((JSONObject) or1Var.ul9uLJUM()) == null ? Collections.EMPTY_SET : Collections.singleton(new y30(oxVar4, jqVar5));
                Graphics_ucfY3hUbt.lfEweIeJ(singleton4);
                return singleton4;
            case 8:
                return new o40((g20) or1Var2.ul9uLJUM(), (v30) or1Var.ul9uLJUM());
            case 9:
                return new ka0((String) or1Var2.ul9uLJUM(), (ja0) or1Var.ul9uLJUM());
            case 10:
                return new mb0((Ads_eb0) or1Var2.ul9uLJUM(), (a90) or1Var.ul9uLJUM());
            case 11:
                yo0 yo0Var = (yo0) or1Var2.ul9uLJUM();
                h32.YjE2wtb2.UgSSdblux.getClass();
                CookieManager f6rOkeW = jz1.f6rOkeW();
                Objects.requireNonNull(yo0Var);
                PoseTrack_e6 e6Var = new PoseTrack_e6(6, f6rOkeW);
                t1 t1Var = new t1(yo0Var, (Object) wo0.WEBVIEW_COOKIE, (String) null, (h2YQEP) yo0.ul9uLJUM, Collections.EMPTY_LIST, PoseTrack_fr1.DeqBrqJkz(yo0Var.f6rOkeW.whjgU(e6Var), 1L, TimeUnit.SECONDS, yo0Var.whjgU));
                M5e2D m5e2D = new M5e2D(15);
                yo0 yo0Var2 = (yo0) t1Var.LyrUgTu;
                return new t1(yo0Var2, t1Var.ADIKda, (String) t1Var.AAWjF6fH, (h2YQEP) t1Var.QVd7WzeM, (List) t1Var.ETXmI, (h2YQEP) PoseTrack_fr1.HyZdy((h2YQEP) t1Var.yzolvGg, Exception.class, m5e2D, yo0Var2.f6rOkeW)).rGxYDgGQl();
            case 12:
                jq jqVar6 = kq.f6rOkeW;
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                dj0 dj0Var = new dj0(jqVar6, 2);
                W5H5um5N w5H5um5N = (W5H5um5N) or1Var2.ul9uLJUM();
                Graphics_ucfY3hUbt.lfEweIeJ(jqVar6);
                return new cj0(dj0Var, ((Long) sd.UgSSdblux.udFZ2CUi()).longValue(), w5H5um5N, jqVar6, (da0) or1Var.ul9uLJUM());
            case 13:
                return new ym0((W5H5um5N) or1Var2.ul9uLJUM(), (da0) or1Var.ul9uLJUM());
            case 14:
                return new Ads_cr0((er0) or1Var2.ul9uLJUM(), (xq0) or1Var.ul9uLJUM());
            case 15:
                GyiDYV3 gyiDYV3 = (GyiDYV3) or1Var2.ul9uLJUM();
                ExecutorService executorService = kq.HFMOOd6dn;
                Graphics_ucfY3hUbt.lfEweIeJ(executorService);
                return new pv0(gyiDYV3, new yc0(7, executorService), (y80) or1Var.ul9uLJUM(), new to(24));
            case 16:
                Executor executor = (Executor) or1Var2.ul9uLJUM();
                return new qw0(executor);
            default:
                return new f11((vv0) or1Var2.ul9uLJUM(), (dx0) or1Var.ul9uLJUM());
        }
    }
}
