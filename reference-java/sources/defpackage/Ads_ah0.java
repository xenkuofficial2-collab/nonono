package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class Ads_ah0 extends n8 implements xk {
    public static final /* synthetic */ int yzolvGg = 0;
    public final JSONObject AAWjF6fH;
    public final pq ADIKda;
    public boolean ETXmI;
    public final long QVd7WzeM;

    public Ads_ah0(String str, vk vkVar, pq pqVar, long j) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
        JSONObject jSONObject = new JSONObject();
        this.AAWjF6fH = jSONObject;
        this.ETXmI = false;
        this.ADIKda = pqVar;
        this.QVd7WzeM = j;
        try {
            jSONObject.put("adapter_version", vkVar.ezDzCv6().toString());
            jSONObject.put("sdk_version", vkVar.l844Z().toString());
            jSONObject.put("name", str);
        } catch (RemoteException | NullPointerException | JSONException unused) {
        }
    }

    @Override // defpackage.n8
    public final boolean Ia2SOCR(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            String readString = parcel.readString();
            o8.UgSSdblux(parcel);
            synchronized (this) {
                if (!this.ETXmI) {
                    if (readString == null) {
                        synchronized (this) {
                            kwUGX(2, "Adapter returned null signals");
                        }
                    } else {
                        try {
                            JSONObject jSONObject = this.AAWjF6fH;
                            jSONObject.put("signals", readString);
                            qc qcVar = PoseTrack_tc.rHZZw;
                            g5 g5Var = g5.l844Z;
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                h32.YjE2wtb2.QVd7WzeM.getClass();
                                jSONObject.put("latency", SystemClock.elapsedRealtime() - this.QVd7WzeM);
                            }
                            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.cj4w5rcop)).booleanValue()) {
                                jSONObject.put("signal_error_code", 0);
                            }
                        } catch (JSONException unused) {
                        }
                        this.ADIKda.f6rOkeW(this.AAWjF6fH);
                        this.ETXmI = true;
                    }
                }
            }
        } else if (i == 2) {
            String readString2 = parcel.readString();
            o8.UgSSdblux(parcel);
            synchronized (this) {
                kwUGX(2, readString2);
            }
        } else {
            if (i != 3) {
                return false;
            }
            Ads_q90 q90Var = (Ads_q90) o8.whjgU(parcel, Ads_q90.CREATOR);
            o8.UgSSdblux(parcel);
            synchronized (this) {
                kwUGX(2, q90Var.AAWjF6fH);
            }
        }
        parcel2.writeNoException();
        return true;
    }

    public final synchronized void kwUGX(int i, String str) {
        try {
            if (this.ETXmI) {
                return;
            }
            try {
                JSONObject jSONObject = this.AAWjF6fH;
                jSONObject.put("signal_error", str);
                qc qcVar = PoseTrack_tc.rHZZw;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    jSONObject.put("latency", SystemClock.elapsedRealtime() - this.QVd7WzeM);
                }
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.cj4w5rcop)).booleanValue()) {
                    jSONObject.put("signal_error_code", i);
                }
            } catch (JSONException unused) {
            }
            this.ADIKda.f6rOkeW(this.AAWjF6fH);
            this.ETXmI = true;
        } catch (Throwable th) {
            throw th;
        }
    }
}
