package defpackage;

import android.app.AppOpsManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import android.webkit.WebView;
import java.net.HttpURLConnection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class Net_rs0 implements Runnable {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public Net_rs0(PoseTrack_ys0 ys0Var) {
        this.ADIKda = 1;
        Objects.requireNonNull(ys0Var);
        this.AAWjF6fH = ys0Var;
    }

    private final void f6rOkeW() {
        gy1 gy1Var = (gy1) this.AAWjF6fH;
        try {
            synchronized (gy1Var) {
            }
            try {
                gy1Var.f6rOkeW.ezDzCv6(gy1Var.ezDzCv6, gy1Var.ul9uLJUM);
            } finally {
                gy1Var.whjgU(true);
            }
        } catch (ot1 e) {
            EffectDef_ZbzY8.VIhQS3("Unexpected error delivering message on external thread.", e);
            MLInfer_w0AmcI.wZgCypW(e);
        }
    }

    private final /* synthetic */ void whjgU() {
        MediaCodec_o42 o42Var = (MediaCodec_o42) this.AAWjF6fH;
        Object obj = o42Var.f6rOkeW;
        synchronized (obj) {
            try {
                if (o42Var.yzolvGg) {
                    return;
                }
                long j = o42Var.ETXmI - 1;
                o42Var.ETXmI = j;
                if (j > 0) {
                    return;
                }
                if (j >= 0) {
                    o42Var.f6rOkeW();
                    return;
                }
                IllegalStateException illegalStateException = new IllegalStateException();
                synchronized (obj) {
                    o42Var.LyrUgTu = illegalStateException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0248, code lost:
    
        r12 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x027b, code lost:
    
        throw r12;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        h2YQEP h2yqep;
        Object obj;
        int i = 6;
        int i2 = 4;
        switch (this.ADIKda) {
            case 0:
                ((WebView) this.AAWjF6fH).destroy();
                return;
            case 1:
                MediaCodec_khwFzL khwfzl = ((PoseTrack_ys0) this.AAWjF6fH).l844Z;
                khwfzl.getClass();
                at0 at0Var = new at0(khwfzl);
                Net_M1A8Hm7 m1A8Hm7 = (Net_M1A8Hm7) khwfzl.QVd7WzeM;
                at0Var.f6rOkeW = m1A8Hm7;
                ArrayDeque arrayDeque = (ArrayDeque) m1A8Hm7.QVd7WzeM;
                arrayDeque.add(at0Var);
                if (((zs0) m1A8Hm7.ETXmI) == null) {
                    zs0 zs0Var = (zs0) arrayDeque.poll();
                    m1A8Hm7.ETXmI = zs0Var;
                    if (zs0Var != null) {
                        zs0Var.executeOnExecutor((ThreadPoolExecutor) m1A8Hm7.AAWjF6fH, new Object[0]);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((pvwaZB) this.AAWjF6fH).f6rOkeW(new mu0(new pu0()));
                return;
            case 3:
                y41 y41Var = (y41) this.AAWjF6fH;
                synchronized (y41Var.QVd7WzeM) {
                    try {
                        fj0NI fj0ni = (fj0NI) y41Var.ETXmI;
                        if (fj0ni != null) {
                            fj0ni.rj2oTU();
                        }
                    } finally {
                    }
                }
                return;
            case 4:
                ((HttpURLConnection) this.AAWjF6fH).disconnect();
                return;
            case 5:
                UI_yy0 yy0Var = (UI_yy0) this.AAWjF6fH;
                hz0 hz0Var = (hz0) yy0Var.f6rOkeW.ul9uLJUM();
                long j = yy0Var.l844Z;
                if (j > 0) {
                    hz0Var.l844Z.f6rOkeW(new Net_rs0(i, hz0Var), j);
                    return;
                } else {
                    hz0Var.f6rOkeW();
                    return;
                }
            case 6:
                ((hz0) this.AAWjF6fH).f6rOkeW();
                return;
            case 7:
                UI_a11 a11Var = (UI_a11) this.AAWjF6fH;
                mMq1mR mmq1mr = new mMq1mR(5, a11Var);
                try {
                    Object systemService = a11Var.f6rOkeW.getSystemService("connectivity");
                    if (systemService == null) {
                        throw null;
                    }
                    ((ConnectivityManager) systemService).registerDefaultNetworkCallback(mmq1mr);
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 8:
                UI_e11 e11Var = (UI_e11) this.AAWjF6fH;
                z6 z6Var = new z6(1, e11Var);
                try {
                    Object systemService2 = e11Var.f6rOkeW.getSystemService("appops");
                    if (systemService2 == null) {
                        throw null;
                    }
                    ((AppOpsManager) systemService2).startWatchingActive(UI_e11.HFMOOd6dn, e11Var.whjgU, z6Var);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            case 9:
                Ads_zlwsdO zlwsdo = (Ads_zlwsdO) ((ic2VA) this.AAWjF6fH).whjgU;
                ((x91) zlwsdo.ETXmI).f6rOkeW("unlinkToDeath", new Object[0]);
                IInterface iInterface = (l11) zlwsdo.qLct9R1Ik;
                iInterface.getClass();
                ((GHzvEz1v) iInterface).AAWjF6fH.unlinkToDeath((YWP8n3) zlwsdo.K9OlLG, 0);
                zlwsdo.qLct9R1Ik = null;
                zlwsdo.ADIKda = false;
                return;
            case 10:
                Ads_zlwsdO zlwsdo2 = (Ads_zlwsdO) this.AAWjF6fH;
                if (((l11) zlwsdo2.qLct9R1Ik) != null) {
                    ((x91) zlwsdo2.ETXmI).f6rOkeW("Unbind from service.", new Object[0]);
                    Context context = (Context) zlwsdo2.QVd7WzeM;
                    ic2VA ic2va = (ic2VA) zlwsdo2.VqSO4Lt;
                    ic2va.getClass();
                    context.unbindService(ic2va);
                    zlwsdo2.ADIKda = false;
                    zlwsdo2.qLct9R1Ik = null;
                    zlwsdo2.VqSO4Lt = null;
                    ArrayList arrayList = (ArrayList) zlwsdo2.LyrUgTu;
                    synchronized (arrayList) {
                        arrayList.clear();
                    }
                    return;
                }
                return;
            case 11:
                ms1 ms1Var = (ms1) this.AAWjF6fH;
                if (ms1Var.whjgU) {
                    if (!(ms1Var.ETXmI() && ms1Var.yzolvGg()) && ((Boolean) td.whjgU.udFZ2CUi()).booleanValue()) {
                        synchronized (ms1Var.f6rOkeW) {
                            try {
                                if (Looper.getMainLooper() == null) {
                                    return;
                                }
                                if (ms1Var.l844Z == null) {
                                    ms1Var.l844Z = new UI_i9();
                                }
                                UI_i9 i9Var = ms1Var.l844Z;
                                synchronized (i9Var.QVd7WzeM) {
                                    if (i9Var.ADIKda) {
                                        int i3 = s90.whjgU;
                                        s90.ezDzCv6("Content hash thread already started, quitting...");
                                    } else {
                                        i9Var.ADIKda = true;
                                        i9Var.start();
                                    }
                                }
                                int i4 = s90.whjgU;
                                s90.UgSSdblux("start fetching content...");
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                }
                return;
            case 12:
                m81 m81Var = (m81) this.AAWjF6fH;
                if (m81Var == null || (h2yqep = m81Var.K9OlLG) == null) {
                    return;
                }
                this.AAWjF6fH = null;
                if (h2yqep.isDone()) {
                    m81Var.LyrUgTu(h2yqep);
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = m81Var.VqSO4Lt;
                    m81Var.VqSO4Lt = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long abs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (abs > 10) {
                                StringBuilder sb = new StringBuilder(String.valueOf(abs).length() + 55);
                                sb.append("Timed out (timeout delayed by ");
                                sb.append(abs);
                                sb.append(" ms after scheduled time)");
                                str = sb.toString();
                            }
                        } catch (Throwable th) {
                            m81Var.ul9uLJUM(new i40(str, 1));
                            throw th;
                        }
                    }
                    String obj2 = h2yqep.toString();
                    StringBuilder sb2 = new StringBuilder(str.length() + 2 + obj2.length());
                    sb2.append(str);
                    sb2.append(": ");
                    sb2.append(obj2);
                    m81Var.ul9uLJUM(new i40(sb2.toString(), 1));
                    return;
                } finally {
                    h2yqep.cancel(true);
                }
            case 13:
                Context context2 = (Context) ((GLRender_lv1) this.AAWjF6fH).AAWjF6fH;
                long j2 = GLRender_lv1.jFnKp(context2).getLong("app_set_id_last_used_time", -1L);
                long j3 = j2 != -1 ? j2 + 33696000000L : -1L;
                if (j3 == -1 || System.currentTimeMillis() <= j3) {
                    return;
                }
                if (!GLRender_lv1.jFnKp(context2).edit().remove("app_set_id").commit()) {
                    String valueOf = String.valueOf(context2.getPackageName());
                    if (valueOf.length() != 0) {
                        "Failed to clear app set ID generated for App ".concat(valueOf);
                    }
                }
                if (context2.getSharedPreferences("app_set_id_storage", 0).edit().remove("app_set_id_last_used_time").commit()) {
                    return;
                }
                String valueOf2 = String.valueOf(context2.getPackageName());
                if (valueOf2.length() != 0) {
                    "Failed to clear app set ID last used time for App ".concat(valueOf2);
                    return;
                }
                return;
            case 14:
                MLInfer_gw1 gw1Var = (MLInfer_gw1) this.AAWjF6fH;
                String str2 = to0.f6rOkeW;
                int generateAudioSessionId = EffectDef_lr.vm8bbaTX(gw1Var.yzolvGg).generateAudioSessionId();
                if (generateAudioSessionId == -1) {
                    generateAudioSessionId = 0;
                }
                Graphics_YAHK1u yAHK1u = gw1Var.j8bBm6Bc;
                rm0 rm0Var = (rm0) yAHK1u.ezDzCv6;
                Looper myLooper = Looper.myLooper();
                if (myLooper == rm0Var.f6rOkeW.getLooper()) {
                    obj = yAHK1u.l844Z;
                } else {
                    PoseTrack_ATPsxy9L.QsFrG(myLooper == ((rm0) yAHK1u.whjgU).f6rOkeW.getLooper());
                    obj = yAHK1u.UgSSdblux;
                }
                if (((Integer) obj).intValue() != generateAudioSessionId) {
                    Integer valueOf3 = Integer.valueOf(generateAudioSessionId);
                    yAHK1u.UgSSdblux = valueOf3;
                    UI_qs qsVar = new UI_qs(yAHK1u, i, valueOf3);
                    rm0 rm0Var2 = (rm0) yAHK1u.ezDzCv6;
                    if (rm0Var2.f6rOkeW.getLooper().getThread().isAlive()) {
                        rm0Var2.HFMOOd6dn(qsVar);
                    }
                    rm0 rm0Var3 = gw1Var.rGxYDgGQl.wZgCypW;
                    Handler handler = rm0Var3.f6rOkeW;
                    nm0 ADIKda = rm0.ADIKda();
                    ADIKda.f6rOkeW = handler.obtainMessage(40, generateAudioSessionId, 0);
                    rm0Var3.ul9uLJUM(ADIKda);
                    return;
                }
                return;
            case 15:
                MLInfer_a02 a02Var = ((MediaCodec_yw1) this.AAWjF6fH).wDcZsq;
                a02Var.rj2oTU(a02Var.rGxYDgGQl(), 1034, new Ads_wa1(29));
                return;
            case 16:
                f6rOkeW();
                return;
            case 17:
                MLInfer_a02 a02Var2 = (MLInfer_a02) this.AAWjF6fH;
                a02Var2.rj2oTU(a02Var2.rGxYDgGQl(), 1028, new kz1(i2));
                a02Var2.UgSSdblux.l844Z();
                return;
            case 18:
                ((bn) this.AAWjF6fH).rj2oTU();
                return;
            case 19:
                ((jnxg7gG) this.AAWjF6fH).l844Z();
                return;
            case 20:
                x32 x32Var = (x32) this.AAWjF6fH;
                if (x32Var.VIhQS3 >= 300000) {
                    ((MediaCodec_z32) x32Var.ETXmI.AAWjF6fH).kpJ6UDC = true;
                    x32Var.VIhQS3 = 0L;
                    return;
                }
                return;
            case 21:
                whjgU();
                return;
            default:
                Iterator it = ((tdjJqA9) this.AAWjF6fH).ezDzCv6.values().iterator();
                while (it.hasNext()) {
                    ((j3) it.next()).f6rOkeW(4);
                    it.remove();
                }
                return;
        }
    }

    public /* synthetic */ Net_rs0(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    public /* synthetic */ Net_rs0(MediaCodec_yw1 yw1Var, int i) {
        this.ADIKda = 15;
        this.AAWjF6fH = yw1Var;
    }

    public Net_rs0(ss0 ss0Var) {
        this.ADIKda = 0;
        this.AAWjF6fH = ss0Var.l844Z;
    }

    public /* synthetic */ Net_rs0() {
        this.ADIKda = 12;
    }
}
