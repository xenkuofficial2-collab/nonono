package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class qi implements yg {
    public final /* synthetic */ oi ezDzCv6;
    public final /* synthetic */ long f6rOkeW;
    public final /* synthetic */ HbE13TyMD ul9uLJUM;
    public final /* synthetic */ wi whjgU;

    public qi(HbE13TyMD hbE13TyMD, long j, wi wiVar, oi oiVar) {
        this.f6rOkeW = j;
        this.whjgU = wiVar;
        this.ezDzCv6 = oiVar;
        this.ul9uLJUM = hbE13TyMD;
    }

    @Override // defpackage.yg
    public final void f6rOkeW(Object obj, Map map) {
        h32.YjE2wtb2.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis() - this.f6rOkeW;
        StringBuilder sb = new StringBuilder(String.valueOf(currentTimeMillis).length() + 42);
        sb.append("onGmsg /jsLoaded. JsLoaded latency Net_is ");
        sb.append(currentTimeMillis);
        sb.append(" ms.");
        s90.f6rOkeW(sb.toString());
        s90.f6rOkeW("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        HbE13TyMD hbE13TyMD = this.ul9uLJUM;
        synchronized (hbE13TyMD.whjgU) {
            s90.f6rOkeW("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            wi wiVar = this.whjgU;
            if (((AtomicInteger) wiVar.ezDzCv6).get() != -1 && ((AtomicInteger) wiVar.ezDzCv6).get() != 1) {
                hbE13TyMD.f6rOkeW = 0;
                oi oiVar = this.ezDzCv6;
                oiVar.UgSSdblux("/log", xg.ezDzCv6);
                oiVar.UgSSdblux("/result", xg.AAWjF6fH);
                ((pq) wiVar.whjgU).f6rOkeW(oiVar);
                hbE13TyMD.HFMOOd6dn = wiVar;
                s90.f6rOkeW("Successfully loaded JS Engine.");
                s90.f6rOkeW("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            s90.f6rOkeW("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise Net_is already settled");
        }
    }
}
