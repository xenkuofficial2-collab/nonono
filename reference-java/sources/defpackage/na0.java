package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.util.JsonWriter;
import java.Ads_io.IOException;
import java.Ads_io.StringWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class na0 implements epYvk, p20, HgJy4y4c, h10, q10, r10, y10, j10, zo0 {
    public final la0 AAWjF6fH;
    public final List ADIKda;
    public long QVd7WzeM;

    public na0(la0 la0Var, Ads_cv cvVar) {
        this.AAWjF6fH = la0Var;
        this.ADIKda = Collections.singletonList(cvVar);
    }

    @Override // defpackage.zo0
    public final void BeCsUfuE(String str) {
        HyZdy(xo0.class, "onTaskCreated", str);
    }

    @Override // defpackage.p20
    public final void DVehOvVpO(in0 in0Var) {
    }

    @Override // defpackage.h10
    public final void DeqBrqJkz() {
        HyZdy(h10.class, "onAdClosed", new Object[0]);
    }

    @Override // defpackage.j10
    public final void Dvw0y(Ads_q90 q90Var) {
        HyZdy(j10.class, "onAdFailedToLoad", Integer.valueOf(q90Var.ADIKda), q90Var.AAWjF6fH, q90Var.QVd7WzeM);
    }

    public final void HyZdy(Class cls, String str, Object... objArr) {
        String simpleName = cls.getSimpleName();
        List list = this.ADIKda;
        String concat = "Event-".concat(simpleName);
        la0 la0Var = this.AAWjF6fH;
        la0Var.getClass();
        if (((Boolean) ce.f6rOkeW.udFZ2CUi()).booleanValue()) {
            la0Var.f6rOkeW.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            StringWriter stringWriter = new StringWriter();
            JsonWriter jsonWriter = new JsonWriter(stringWriter);
            try {
                jsonWriter.beginObject();
                jsonWriter.name("timestamp").value(currentTimeMillis);
                jsonWriter.name("source").value(concat);
                jsonWriter.name("event").value(str);
                jsonWriter.name("components").beginArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jsonWriter.value(it.next().toString());
                }
                jsonWriter.endArray();
                jsonWriter.name("params").beginArray();
                int length = objArr.length;
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    jsonWriter.value(obj != null ? obj.toString() : null);
                }
                jsonWriter.endArray();
                jsonWriter.endObject();
                jsonWriter.flush();
                jsonWriter.close();
            } catch (IOException unused) {
                int i2 = s90.whjgU;
                s90.l844Z();
            }
            String valueOf = String.valueOf(stringWriter.toString());
            int i3 = s90.whjgU;
            s90.UgSSdblux("AD-DBG ".concat(valueOf));
        }
    }

    @Override // defpackage.r10
    public final void JDp16(Context context) {
        HyZdy(r10.class, "onPause", context);
    }

    @Override // defpackage.r10
    public final void UgSSdblux(Context context) {
        HyZdy(r10.class, "onDestroy", context);
    }

    @Override // defpackage.h10
    public final void efpUr() {
        HyZdy(h10.class, "onAdLeftApplication", new Object[0]);
    }

    @Override // defpackage.h10
    public final void ezDzCv6() {
        HyZdy(h10.class, "onRewardedVideoCompleted", new Object[0]);
    }

    @Override // defpackage.p20
    public final void fOimT(pn pnVar) {
        h32.YjE2wtb2.QVd7WzeM.getClass();
        this.QVd7WzeM = SystemClock.elapsedRealtime();
        HyZdy(p20.class, "onAdRequest", new Object[0]);
    }

    @Override // defpackage.y10
    public final void l844Z() {
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.QVd7WzeM;
        StringBuilder sb = new StringBuilder(String.valueOf(elapsedRealtime).length() + 21);
        sb.append("Ad Request Latency : ");
        sb.append(elapsedRealtime);
        s90.f6rOkeW(sb.toString());
        HyZdy(y10.class, "onAdLoaded", new Object[0]);
    }

    @Override // defpackage.h10
    public final void lfEweIeJ(Ads_vn vnVar, String str, String str2) {
        HyZdy(h10.class, "onRewarded", vnVar, str, str2);
    }

    @Override // defpackage.q10
    public final void mGCpGuKJ() {
        HyZdy(q10.class, "onAdImpression", new Object[0]);
    }

    @Override // defpackage.HgJy4y4c
    public final void qKXwb9() {
        HyZdy(HgJy4y4c.class, "onAdClicked", new Object[0]);
    }

    @Override // defpackage.h10
    public final void rDKpR1() {
        HyZdy(h10.class, "onAdOpened", new Object[0]);
    }

    @Override // defpackage.zo0
    public final void rGxYDgGQl(String str, wo0 wo0Var) {
        HyZdy(xo0.class, "onTaskSucceeded", str);
    }

    @Override // defpackage.zo0
    public final void rj2oTU(wo0 wo0Var, String str, Throwable th) {
        HyZdy(xo0.class, "onTaskFailed", str, th.getClass().getSimpleName());
    }

    @Override // defpackage.r10
    public final void ul9uLJUM(Context context) {
        HyZdy(r10.class, "onResume", context);
    }

    @Override // defpackage.epYvk
    public final void wDcZsq(String str, String str2) {
        HyZdy(epYvk.class, "onAppEvent", str, str2);
    }

    @Override // defpackage.zo0
    public final void wZgCypW(String str, wo0 wo0Var) {
        HyZdy(xo0.class, "onTaskStarted", str);
    }

    @Override // defpackage.h10
    public final void whjgU() {
        HyZdy(h10.class, "onRewardedVideoStarted", new Object[0]);
    }
}
