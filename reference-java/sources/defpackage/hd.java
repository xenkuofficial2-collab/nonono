package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class hd extends IE4Vw {
    public final id ezDzCv6;
    public final ja0 l844Z;
    public final IE4Vw ul9uLJUM;
    public final AtomicBoolean f6rOkeW = new AtomicBoolean(false);
    public final List whjgU = Arrays.asList(((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.Q8vCfWq2)).split(","));

    public hd(id idVar, IE4Vw iE4Vw, ja0 ja0Var) {
        this.ul9uLJUM = iE4Vw;
        this.ezDzCv6 = idVar;
        this.l844Z = ja0Var;
    }

    @Override // defpackage.IE4Vw
    public final void HFMOOd6dn(int i, Uri uri, boolean Ads_z, Bundle bundle) {
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            iE4Vw.HFMOOd6dn(i, uri, Ads_z, bundle);
        }
    }

    @Override // defpackage.IE4Vw
    public final void UgSSdblux(String str, Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("gpa", -1) == 0) {
                this.f6rOkeW.set(true);
                EffectDef_swMCD5Wa.HyZdy(this.l844Z, "pact_action", new Pair("pe", "pact_con"));
                this.ezDzCv6.f6rOkeW(jSONObject.getString("paw_id"));
            }
        } catch (JSONException unused) {
            s90.whjgU();
        }
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            iE4Vw.UgSSdblux(str, bundle);
        }
    }

    @Override // defpackage.IE4Vw
    public final void ezDzCv6(int i, int i2, Bundle bundle) {
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            iE4Vw.ezDzCv6(i, i2, bundle);
        }
    }

    @Override // defpackage.IE4Vw
    public final void f6rOkeW(String str, Bundle bundle) {
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            iE4Vw.f6rOkeW(str, bundle);
        }
    }

    @Override // defpackage.IE4Vw
    public final void l844Z(int i, Bundle bundle) {
        this.f6rOkeW.set(false);
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            iE4Vw.l844Z(i, bundle);
        }
        h32 h32Var = h32.YjE2wtb2;
        h32Var.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        id idVar = this.ezDzCv6;
        idVar.AAWjF6fH = currentTimeMillis;
        List list = this.whjgU;
        if (list == null || !list.contains(String.valueOf(i))) {
            return;
        }
        h32Var.QVd7WzeM.getClass();
        idVar.ADIKda = SystemClock.elapsedRealtime() + ((Integer) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.c2PS2zw)).intValue();
        if (idVar.l844Z == null) {
            idVar.l844Z = new Net_uc(3, idVar);
        }
        idVar.ul9uLJUM();
        EffectDef_swMCD5Wa.HyZdy(this.l844Z, "pact_action", new Pair("pe", "pact_reqpmc"));
    }

    @Override // defpackage.IE4Vw
    public final void ul9uLJUM(Bundle bundle) {
        this.f6rOkeW.set(false);
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            iE4Vw.ul9uLJUM(bundle);
        }
    }

    @Override // defpackage.IE4Vw
    public final Bundle whjgU(String str, Bundle bundle) {
        IE4Vw iE4Vw = this.ul9uLJUM;
        if (iE4Vw != null) {
            return iE4Vw.whjgU(str, bundle);
        }
        return null;
    }
}
