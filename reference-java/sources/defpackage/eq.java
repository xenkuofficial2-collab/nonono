package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class eq {
    public Boolean AAWjF6fH;
    public da0 ADIKda;
    public final AtomicInteger ETXmI;
    public String HFMOOd6dn;
    public final AtomicBoolean K9OlLG;
    public final Object LyrUgTu;
    public final AtomicInteger QVd7WzeM;
    public vQk05GH UgSSdblux;
    public final AtomicBoolean VqSO4Lt;
    public final gq ezDzCv6;
    public final Object f6rOkeW = new Object();
    public Context l844Z;
    public MLInfer_uJAF4F pCMOplmOO;
    public boolean ul9uLJUM;
    public h2YQEP wZgCypW;
    public final ms1 whjgU;
    public final dq yzolvGg;

    public eq() {
        ms1 ms1Var = new ms1();
        this.whjgU = ms1Var;
        this.ezDzCv6 = new gq(Ads_k3.HFMOOd6dn.UgSSdblux, ms1Var);
        this.ul9uLJUM = false;
        this.pCMOplmOO = null;
        this.ADIKda = null;
        this.AAWjF6fH = null;
        this.QVd7WzeM = new AtomicInteger(0);
        this.ETXmI = new AtomicInteger(0);
        this.yzolvGg = new dq();
        this.LyrUgTu = new Object();
        this.K9OlLG = new AtomicBoolean();
        this.VqSO4Lt = new AtomicBoolean(false);
    }

    public final boolean ADIKda(Context context) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wjegx6Q)).booleanValue()) {
            return this.K9OlLG.get();
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final ms1 HFMOOd6dn() {
        ms1 ms1Var;
        synchronized (this.f6rOkeW) {
            ms1Var = this.whjgU;
        }
        return ms1Var;
    }

    public final void UgSSdblux(String str, Throwable th) {
        Context context = this.l844Z;
        vQk05GH vqk05gh = this.UgSSdblux;
        synchronized (bn.rGxYDgGQl) {
            try {
                if (bn.v1apS == null) {
                    qc qcVar = PoseTrack_tc.hATUL;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.A4AtsLm)).booleanValue()) {
                            bn.v1apS = new bn(context, vqk05gh);
                        }
                    }
                    byte Ads_b = 0;
                    bn.v1apS = new MLInfer_cn(Ads_b, Ads_b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        bn.v1apS.AAWjF6fH(str, th);
    }

    public final Resources ezDzCv6() {
        if (this.UgSSdblux.ETXmI) {
            return this.l844Z.getResources();
        }
        try {
            boolean booleanValue = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.eoApm)).booleanValue();
            Context context = this.l844Z;
            if (booleanValue) {
                return PoseTrack_uoUWWh.v1apS(context).f6rOkeW.getResources();
            }
            PoseTrack_uoUWWh.v1apS(context).f6rOkeW.getResources();
            return null;
        } catch (e12 unused) {
            int i = s90.whjgU;
            s90.AAWjF6fH(5);
            return null;
        }
    }

    public final MLInfer_uJAF4F f6rOkeW() {
        MLInfer_uJAF4F ujaf4f;
        synchronized (this.f6rOkeW) {
            ujaf4f = this.pCMOplmOO;
        }
        return ujaf4f;
    }

    public final void l844Z(String str, Throwable th) {
        bn.pCMOplmOO(this.l844Z, this.UgSSdblux).QVd7WzeM(th, str, ((Double) ne.UgSSdblux.udFZ2CUi()).floatValue());
    }

    public final h2YQEP pCMOplmOO() {
        if (this.l844Z != null) {
            if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.hO8gI)).booleanValue()) {
                synchronized (this.LyrUgTu) {
                    try {
                        h2YQEP h2yqep = this.wZgCypW;
                        if (h2yqep != null) {
                            return h2yqep;
                        }
                        h2YQEP whjgU = kq.f6rOkeW.whjgU(new PoseTrack_e6(3, this));
                        this.wZgCypW = whjgU;
                        return whjgU;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return PoseTrack_fr1.YjE2wtb2(new ArrayList());
    }

    public final void ul9uLJUM(String str, Throwable th) {
        bn.pCMOplmOO(this.l844Z, this.UgSSdblux).AAWjF6fH(str, th);
    }

    public final void whjgU(Context context, vQk05GH vqk05gh, da0 da0Var) {
        MLInfer_uJAF4F ujaf4f;
        synchronized (this.f6rOkeW) {
            try {
                if (!this.ul9uLJUM) {
                    this.l844Z = context.getApplicationContext();
                    this.UgSSdblux = vqk05gh;
                    h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(this.ezDzCv6);
                    this.whjgU.QVd7WzeM(this.l844Z);
                    bn.pCMOplmOO(this.l844Z, this.UgSSdblux);
                    this.ADIKda = da0Var;
                    qc qcVar = PoseTrack_tc.cuyukJgsw;
                    g5 g5Var = g5.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                        ujaf4f = new MLInfer_uJAF4F();
                    } else {
                        s90.f6rOkeW("CsiReporterFactory: CSI Net_is not enabled. No CSI reporter created.");
                        ujaf4f = null;
                    }
                    this.pCMOplmOO = ujaf4f;
                    if (ujaf4f != null) {
                        EffectDef_L2rF0s4.jFnKp(new Graphics_dm(this).UJwlhs(), "AppState.registerCsiReporter", kq.pCMOplmOO);
                    }
                    Context context2 = this.l844Z;
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.wjegx6Q)).booleanValue()) {
                        try {
                            ((ConnectivityManager) context2.getSystemService("connectivity")).registerDefaultNetworkCallback(new mMq1mR(this));
                        } catch (RuntimeException unused) {
                            int i = s90.whjgU;
                            s90.AAWjF6fH(5);
                            this.K9OlLG.set(true);
                        }
                    }
                    this.ul9uLJUM = true;
                    pCMOplmOO();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.MITR2QJIt)).booleanValue()) {
            return;
        }
        h32.YjE2wtb2.ezDzCv6.wDcZsq(context, vqk05gh.ADIKda);
    }
}
