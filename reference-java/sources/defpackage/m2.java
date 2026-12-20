package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.FileInputStream;
import java.Ads_io.FileOutputStream;
import java.Ads_io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class m2 {
    public sb0 HFMOOd6dn;
    public final Object f6rOkeW = new Object();
    public String whjgU = "";
    public String ezDzCv6 = "";
    public boolean ul9uLJUM = false;
    public boolean l844Z = false;
    public String UgSSdblux = "";

    public static final String AAWjF6fH(Context context, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", h32.YjE2wtb2.ezDzCv6.wDcZsq(context, str2));
        ba f6rOkeW = new ld(context).f6rOkeW(0, str, hashMap, null);
        try {
            return (String) f6rOkeW.ADIKda.get(((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.E042B2bOx)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            String valueOf = String.valueOf(str);
            int i = s90.whjgU;
            "Interrupted while retrieving a response from: ".concat(valueOf);
            s90.l844Z();
            f6rOkeW.cancel(true);
            return null;
        } catch (TimeoutException unused2) {
            String valueOf2 = String.valueOf(str);
            int i2 = s90.whjgU;
            "Timeout while retrieving a response from: ".concat(valueOf2);
            s90.l844Z();
            f6rOkeW.cancel(true);
            return null;
        } catch (Exception unused3) {
            String valueOf3 = String.valueOf(str);
            int i3 = s90.whjgU;
            "Error retrieving a response from: ".concat(valueOf3);
            s90.l844Z();
            return null;
        }
    }

    public final void ADIKda(Context context, String str, boolean Ads_z, boolean z2) {
        if (context instanceof Activity) {
            UI_d22.ETXmI.post(new p1(this, context, str, Ads_z, z2));
        } else {
            int i = s90.whjgU;
            s90.UgSSdblux("Can not create dialog without Activity Context");
        }
    }

    public final boolean HFMOOd6dn() {
        boolean Ads_z;
        synchronized (this.f6rOkeW) {
            Ads_z = this.l844Z;
        }
        return Ads_z;
    }

    public final Uri QVd7WzeM(Context context, String str, String str2, String str3) {
        String str4;
        String str5;
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        synchronized (this.f6rOkeW) {
            if (TextUtils.isEmpty(this.whjgU)) {
                UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
                try {
                    FileInputStream openFileInput = context.openFileInput("debug_signals_id.txt");
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    EffectDef_vg0.kYyJL6z(true, openFileInput, byteArrayOutputStream);
                    str5 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                } catch (IOException unused) {
                    int i = s90.whjgU;
                    s90.ezDzCv6("Error reading from internal storage.");
                    str5 = "";
                }
                this.whjgU = str5;
                if (TextUtils.isEmpty(str5)) {
                    UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
                    String uuid = UUID.randomUUID().toString();
                    this.whjgU = uuid;
                    try {
                        FileOutputStream openFileOutput = context.openFileOutput("debug_signals_id.txt", 0);
                        openFileOutput.write(uuid.getBytes(StandardCharsets.UTF_8));
                        openFileOutput.close();
                    } catch (Exception unused2) {
                        int i2 = s90.whjgU;
                        s90.l844Z();
                    }
                }
            }
            str4 = this.whjgU;
        }
        buildUpon.appendQueryParameter("linkedDeviceId", str4);
        buildUpon.appendQueryParameter("adSlotPath", str2);
        buildUpon.appendQueryParameter("afmaVersion", str3);
        return buildUpon.build();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        if (r4 != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void UgSSdblux(boolean Ads_z) {
        synchronized (this.f6rOkeW) {
            try {
                this.l844Z = Ads_z;
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().l844Z(Ads_z);
                    sb0 sb0Var = this.HFMOOd6dn;
                    if (sb0Var != null) {
                        if (!sb0Var.O6GpiiET) {
                            if (Ads_z) {
                                sb0Var.AAWjF6fH();
                                if (!sb0Var.rj2oTU) {
                                    sb0Var.QVd7WzeM();
                                }
                            }
                            if (!sb0Var.UgSSdblux()) {
                                sb0Var.ETXmI();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ezDzCv6(Context context, String str, String str2) {
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        UI_d22.rGxYDgGQl(context, QVd7WzeM(context, (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HADI4L1NK), str, str2));
    }

    public final void f6rOkeW(Context context) {
        sb0 sb0Var;
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue() || (sb0Var = this.HFMOOd6dn) == null) {
            return;
        }
        sb0Var.l844Z(new p0(this, context), rb0.ETXmI);
    }

    public final void l844Z(Context context, String str, String str2, String str3) {
        Uri.Builder buildUpon = QVd7WzeM(context, (String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VEUll6t1), str3, str).buildUpon();
        buildUpon.appendQueryParameter("debugData", str2);
        UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
        new zh(context, str, buildUpon.build().toString(), null).UJwlhs();
    }

    public final boolean pCMOplmOO() {
        boolean Ads_z;
        synchronized (this.f6rOkeW) {
            Ads_z = this.ul9uLJUM;
        }
        return Ads_z;
    }

    public final boolean ul9uLJUM(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) || !pCMOplmOO()) {
            return false;
        }
        int i = s90.whjgU;
        s90.ezDzCv6("Sending troubleshooting signals to the server.");
        l844Z(context, str, str2, str3);
        return true;
    }

    public final boolean whjgU(Context context, String str, String str2) {
        qc qcVar = PoseTrack_tc.RWopa;
        g5 g5Var = g5.l844Z;
        String AAWjF6fH = AAWjF6fH(context, QVd7WzeM(context, (String) g5Var.ezDzCv6.f6rOkeW(qcVar), str, str2).toString(), str2);
        if (TextUtils.isEmpty(AAWjF6fH)) {
            int i = s90.whjgU;
            s90.ezDzCv6("Not linked for debug signals.");
            return false;
        }
        try {
            boolean equals = "1".equals(new JSONObject(AAWjF6fH.trim()).optString("debug_mode"));
            UgSSdblux(equals);
            if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.oeUUG)).booleanValue()) {
                ms1 HFMOOd6dn = h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn();
                if (true != equals) {
                    str = "";
                }
                HFMOOd6dn.UgSSdblux(str);
            }
            return equals;
        } catch (JSONException unused) {
            int i2 = s90.whjgU;
            s90.AAWjF6fH(5);
            return false;
        }
    }
}
