package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class fi0 implements rk0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object ul9uLJUM;
    public final Object whjgU;

    public fi0(eq eqVar, ScheduledExecutorService scheduledExecutorService, jq jqVar) {
        this.f6rOkeW = 4;
        this.whjgU = eqVar;
        this.ul9uLJUM = scheduledExecutorService;
        this.ezDzCv6 = jqVar;
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        String str;
        String str2;
        String str3;
        String str4;
        InstallSourceInfo installSourceInfo;
        String initiatingPackageName;
        int i = this.f6rOkeW;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        String str5 = null;
        Object obj = this.whjgU;
        Object obj2 = this.ul9uLJUM;
        Object obj3 = this.ezDzCv6;
        switch (i) {
            case 0:
                Executor executor = (Executor) obj3;
                h2YQEP nxY6Wnl = PoseTrack_fr1.nxY6Wnl((h2YQEP) obj, M5e2D.AAWjF6fH, executor);
                if (((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.mepfe)).intValue() > 0) {
                    nxY6Wnl = PoseTrack_fr1.DeqBrqJkz(nxY6Wnl, ((Integer) r2.ezDzCv6.f6rOkeW(r0)).intValue(), timeUnit, (ScheduledExecutorService) obj2);
                }
                return PoseTrack_fr1.HyZdy(nxY6Wnl, Throwable.class, M5e2D.ADIKda, executor);
            case 1:
                return ((jq) obj).whjgU(new PoseTrack_e6(13, this));
            case 2:
                Context context = (Context) obj2;
                String str6 = ((ApplicationInfo) obj).packageName;
                PackageInfo packageInfo = (PackageInfo) obj3;
                Integer valueOf = packageInfo == null ? null : Integer.valueOf(packageInfo.versionCode);
                String str7 = packageInfo == null ? null : packageInfo.versionName;
                try {
                    oj0 oj0Var = UI_d22.ETXmI;
                    Context context2 = F2hTx.f6rOkeW(context).ADIKda;
                    str = String.valueOf(context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str6, 0)));
                } catch (PackageManager.NameNotFoundException unused) {
                    str = null;
                }
                if (Build.VERSION.SDK_INT >= 30) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zDGiPpt7)).booleanValue()) {
                        try {
                            installSourceInfo = context.getPackageManager().getInstallSourceInfo(str6);
                        } catch (PackageManager.NameNotFoundException e) {
                            e = e;
                            str4 = null;
                        }
                        if (installSourceInfo != null) {
                            str4 = installSourceInfo.getInstallingPackageName();
                            try {
                                if (TextUtils.isEmpty(str4)) {
                                    s90.f6rOkeW("No installing package name found");
                                    str4 = null;
                                }
                                try {
                                    initiatingPackageName = installSourceInfo.getInitiatingPackageName();
                                    try {
                                    } catch (PackageManager.NameNotFoundException e2) {
                                        e = e2;
                                        str5 = initiatingPackageName;
                                        h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PackageInfoSignalSource.getInstallSourceInfo", e);
                                        str2 = str4;
                                        str3 = str5;
                                        return PoseTrack_fr1.YjE2wtb2(new fk0(str6, valueOf, str7, str, str2, str3));
                                    }
                                } catch (PackageManager.NameNotFoundException e3) {
                                    e = e3;
                                }
                            } catch (PackageManager.NameNotFoundException e4) {
                                e = e4;
                            }
                            if (!TextUtils.isEmpty(initiatingPackageName)) {
                                str3 = initiatingPackageName;
                                str2 = str4;
                                return PoseTrack_fr1.YjE2wtb2(new fk0(str6, valueOf, str7, str, str2, str3));
                            }
                            s90.f6rOkeW("No initiating package name found");
                            str2 = str4;
                            str3 = str5;
                            return PoseTrack_fr1.YjE2wtb2(new fk0(str6, valueOf, str7, str, str2, str3));
                        }
                    }
                }
                str2 = null;
                str3 = null;
                return PoseTrack_fr1.YjE2wtb2(new fk0(str6, valueOf, str7, str, str2, str3));
            case 3:
                return ((jq) obj3).whjgU(new PoseTrack_e6(26, this));
            default:
                qc qcVar = PoseTrack_tc.HEa3aGKs;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.xzdBJO2)).booleanValue()) {
                        jq jqVar = (jq) obj3;
                        h2YQEP nxY6Wnl2 = PoseTrack_fr1.nxY6Wnl(EffectDef_L2rF0s4.IexGxNR(PoseTrack_RG1xsfDXV.wZgCypW(null)), M5e2D.yzolvGg, jqVar);
                        if (((Boolean) qd.f6rOkeW.udFZ2CUi()).booleanValue()) {
                            nxY6Wnl2 = PoseTrack_fr1.DeqBrqJkz(nxY6Wnl2, ((Long) qd.whjgU.udFZ2CUi()).longValue(), timeUnit, (ScheduledExecutorService) obj2);
                        }
                        return PoseTrack_fr1.jFnKp(nxY6Wnl2, Exception.class, new N8jPnP9z(6, this), jqVar);
                    }
                }
                return PoseTrack_fr1.YjE2wtb2(new qi0(str5, -1, 2));
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 6;
            case 1:
                return 9;
            case 2:
                return 29;
            case 3:
                return 34;
            default:
                return 43;
        }
    }

    public /* synthetic */ fi0(int i, Object obj, Object obj2, Object obj3) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
        this.ul9uLJUM = obj3;
    }
}
