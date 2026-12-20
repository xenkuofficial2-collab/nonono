package defpackage;

import java.util.ArrayList;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class ti implements Runnable {
    public final /* synthetic */ HbE13TyMD AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ oi ETXmI;
    public final /* synthetic */ long LyrUgTu;
    public final /* synthetic */ wi QVd7WzeM;
    public final /* synthetic */ ArrayList yzolvGg;

    public /* synthetic */ ti(HbE13TyMD hbE13TyMD, wi wiVar, oi oiVar, ArrayList arrayList, long j, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = wiVar;
        this.ETXmI = oiVar;
        this.yzolvGg = arrayList;
        this.LyrUgTu = j;
        this.AAWjF6fH = hbE13TyMD;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String sb;
        switch (this.ADIKda) {
            case 0:
                s90.f6rOkeW("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
                HbE13TyMD hbE13TyMD = this.AAWjF6fH;
                synchronized (hbE13TyMD.whjgU) {
                    try {
                        s90.f6rOkeW("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                        wi wiVar = this.QVd7WzeM;
                        if (((AtomicInteger) wiVar.ezDzCv6).get() != -1 && ((AtomicInteger) wiVar.ezDzCv6).get() != 1) {
                            qc qcVar = PoseTrack_tc.lpcPh4q;
                            g5 g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                wiVar.LyrUgTu("SdkJavascriptFactory.loadJavascriptEngine.Runnable", new TimeoutException("Unable to fully load JS engine."));
                            } else {
                                wiVar.ETXmI();
                            }
                            kq.UgSSdblux.execute(new si(this.ETXmI, 0));
                            String valueOf = String.valueOf(g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.l844Z));
                            int i = ((AtomicInteger) wiVar.ezDzCv6).get();
                            int i2 = hbE13TyMD.f6rOkeW;
                            ArrayList arrayList = this.yzolvGg;
                            if (arrayList.isEmpty()) {
                                sb = ". Still waiting for the engine to be loaded";
                            } else {
                                String valueOf2 = String.valueOf(arrayList.get(0));
                                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 88);
                                sb2.append(". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency Net_is ");
                                sb2.append(valueOf2);
                                sb = sb2.toString();
                            }
                            h32.YjE2wtb2.QVd7WzeM.getClass();
                            long currentTimeMillis = System.currentTimeMillis() - this.LyrUgTu;
                            StringBuilder sb3 = new StringBuilder(valueOf.length() + Token.COLON + String.valueOf(i).length() + 36 + String.valueOf(i2).length() + sb.length() + 39 + String.valueOf(currentTimeMillis).length() + 26);
                            sb3.append("Could not finish the full JS engine loading in ");
                            sb3.append(valueOf);
                            sb3.append(" ms. JS engine session reference status(fullLoadTimeout) Net_is ");
                            sb3.append(i);
                            sb3.append(". Update status(fullLoadTimeout) Net_is ");
                            sb3.append(i2);
                            sb3.append(sb);
                            sb3.append(" ms. Total latency(fullLoadTimeout) Net_is ");
                            sb3.append(currentTimeMillis);
                            sb3.append(" ms at timeout. Rejecting.");
                            s90.f6rOkeW(sb3.toString());
                            s90.f6rOkeW("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                            return;
                        }
                        s90.f6rOkeW("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise Net_is already settled");
                        return;
                    } finally {
                    }
                }
            default:
                HbE13TyMD hbE13TyMD2 = this.AAWjF6fH;
                wi wiVar2 = this.QVd7WzeM;
                oi oiVar = this.ETXmI;
                ArrayList arrayList2 = this.yzolvGg;
                long j = this.LyrUgTu;
                s90.f6rOkeW("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Trying to acquire lock");
                synchronized (hbE13TyMD2.whjgU) {
                    try {
                        s90.f6rOkeW("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock acquired");
                        if (((AtomicInteger) wiVar2.ezDzCv6).get() != -1 && ((AtomicInteger) wiVar2.ezDzCv6).get() != 1) {
                            qc qcVar2 = PoseTrack_tc.lpcPh4q;
                            g5 g5Var2 = g5.l844Z;
                            if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                                wiVar2.LyrUgTu("SdkJavascriptFactory.loadJavascriptEngine.setLoadedListener", new TimeoutException("Unable to receive /jsLoaded GMSG."));
                            } else {
                                wiVar2.ETXmI();
                            }
                            kq.UgSSdblux.execute(new si(oiVar, 1));
                            String valueOf3 = String.valueOf(g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.ul9uLJUM));
                            int i3 = ((AtomicInteger) wiVar2.ezDzCv6).get();
                            int i4 = hbE13TyMD2.f6rOkeW;
                            String valueOf4 = String.valueOf(arrayList2.get(0));
                            h32.YjE2wtb2.QVd7WzeM.getClass();
                            long currentTimeMillis2 = System.currentTimeMillis() - j;
                            StringBuilder sb4 = new StringBuilder(valueOf3.length() + 94 + String.valueOf(i3).length() + 39 + String.valueOf(i4).length() + 57 + valueOf4.length() + 42 + String.valueOf(currentTimeMillis2).length() + 15);
                            sb4.append("Could not receive /jsLoaded in ");
                            sb4.append(valueOf3);
                            sb4.append(" ms. JS engine session reference status(onEngLoadedTimeout) Net_is ");
                            sb4.append(i3);
                            sb4.append(". Update status(onEngLoadedTimeout) Net_is ");
                            sb4.append(i4);
                            sb4.append(". LoadNewJavascriptEngine(onEngLoadedTimeout) latency Net_is ");
                            sb4.append(valueOf4);
                            sb4.append(" ms. Total latency(onEngLoadedTimeout) Net_is ");
                            sb4.append(currentTimeMillis2);
                            sb4.append(" ms. Rejecting.");
                            s90.f6rOkeW(sb4.toString());
                            s90.f6rOkeW("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released");
                            return;
                        }
                        s90.f6rOkeW("loadJavascriptEngine > newEngine.setLoadedListener(postDelayed): Lock released, the promise Net_is already settled");
                        return;
                    } finally {
                    }
                }
        }
    }
}
