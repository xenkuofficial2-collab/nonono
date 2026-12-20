package defpackage;

import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileNotFoundException;
import java.Ads_io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class WorkMgr_qeJE77ACV implements Callable {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ WorkMgr_qeJE77ACV(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ea, code lost:
    
        if (r7.AAWjF6fH.ezDzCv6() != false) goto L38;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        FileInputStream fileInputStream;
        int i = this.f6rOkeW;
        FileInputStream fileInputStream2 = null;
        ilvUW61U ilvuw61u = null;
        boolean Ads_z = false;
        Ads_z = false;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                uWiRe uwire = (uWiRe) obj;
                synchronized (uwire) {
                    try {
                        fileInputStream = uwire.f6rOkeW.openFileInput(uwire.whjgU);
                        try {
                            int available = fileInputStream.available();
                            byte[] bArr = new byte[available];
                            fileInputStream.read(bArr, 0, available);
                            ilvuw61u = ilvUW61U.f6rOkeW(new JSONObject(new String(bArr, "UTF-8")));
                            fileInputStream.close();
                        } catch (FileNotFoundException | JSONException unused) {
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            return ilvuw61u;
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            throw th;
                        }
                    } catch (FileNotFoundException | JSONException unused2) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ilvuw61u;
            case 1:
                Analytics_TUrrQLH tUrrQLH = (Analytics_TUrrQLH) ((WorkMgr_xPpWBp) obj).UgSSdblux;
                tUrrQLH.getClass();
                UI_un0.ETXmI();
                WorkMgr_kKz4q kkz4q = tUrrQLH.ezDzCv6;
                Ads_VXsn68o vXsn68o = (Ads_VXsn68o) kkz4q.QVd7WzeM;
                String str = (String) kkz4q.AAWjF6fH;
                vXsn68o.getClass();
                if (!new File((File) vXsn68o.QVd7WzeM, str).exists()) {
                    if (tUrrQLH.l844Z() != null) {
                        break;
                    }
                    return Boolean.valueOf(Ads_z);
                }
                Log.isLoggable("FirebaseCrashlytics", 2);
                Ads_VXsn68o vXsn68o2 = (Ads_VXsn68o) kkz4q.QVd7WzeM;
                vXsn68o2.getClass();
                new File((File) vXsn68o2.QVd7WzeM, str).delete();
                Ads_z = true;
                return Boolean.valueOf(Ads_z);
            case 2:
                return ((Net_oej9VB3) obj).ezDzCv6();
            case 3:
                WorkDatabase workDatabase = (WorkDatabase) ((GLRender_qv0) obj).ADIKda;
                Long ADIKda = workDatabase.ETXmI().ADIKda("next_alarm_manager_id");
                int longValue = ADIKda != null ? (int) ADIKda.longValue() : 0;
                workDatabase.ETXmI().AAWjF6fH(new f77t8IELi("next_alarm_manager_id", Long.valueOf(longValue != Integer.MAX_VALUE ? longValue + 1 : 0)));
                return Integer.valueOf(longValue);
            case 4:
                return new Kl9wKhWkv((JsReplyProxyBoundaryInterface) obj);
            case 5:
                return ((Analytics_viSpF) obj).f6rOkeW();
            default:
                MLInfer_uJAF4F ujaf4f = (MLInfer_uJAF4F) ((Analytics_xm) obj).QVd7WzeM;
                z81 z81Var = (z81) ujaf4f.wZgCypW;
                zMijNvmXN zmijnvmxn = (zMijNvmXN) ujaf4f.QVd7WzeM;
                z81Var.getClass();
                UI_un0.yzolvGg();
                try {
                    HashMap whjgU = z81.whjgU(zmijnvmxn);
                    GLRender_lv1 lv1Var = new GLRender_lv1(z81Var.whjgU, whjgU);
                    lv1Var.v1apS("User-Agent", "Crashlytics Android SDK/20.1.0");
                    lv1Var.v1apS("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    z81.f6rOkeW(lv1Var, zmijnvmxn);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    whjgU.toString();
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    K6fzuJ VqSO4Lt = lv1Var.VqSO4Lt();
                    int i2 = VqSO4Lt.f6rOkeW;
                    Log.isLoggable("FirebaseCrashlytics", 2);
                    if (i2 == 200 || i2 == 201 || i2 == 202 || i2 == 203) {
                        return new JSONObject(VqSO4Lt.whjgU);
                    }
                    return null;
                } catch (IOException | Exception unused3) {
                    return null;
                }
        }
    }
}
