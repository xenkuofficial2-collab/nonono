package defpackage;

import android.util.JsonReader;
import java.Ads_io.InputStream;
import java.Ads_io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final /* synthetic */ class v3 implements o71 {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ pn whjgU;

    public /* synthetic */ v3(pn pnVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = pnVar;
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        pn pnVar = this.whjgU;
        switch (i) {
            case 0:
                cd0 cd0Var = (cd0) obj;
                k6 k6Var = new k6(new JsonReader(new InputStreamReader(cd0Var.f6rOkeW)), cd0Var.whjgU);
                try {
                    k6Var.whjgU = Ads_k3.HFMOOd6dn.f6rOkeW.yzolvGg(pnVar.ADIKda).toString();
                } catch (JSONException unused) {
                    k6Var.whjgU = "{}";
                }
                return PoseTrack_fr1.YjE2wtb2(k6Var);
            case 1:
                return PoseTrack_fr1.YjE2wtb2(new cd0((InputStream) obj, pnVar));
            case 2:
                return PoseTrack_fr1.YjE2wtb2(new cd0((InputStream) obj, pnVar));
            default:
                pnVar.qLct9R1Ik = new String(g61.f6rOkeW((InputStream) obj), StandardCharsets.UTF_8);
                return PoseTrack_fr1.YjE2wtb2(pnVar);
        }
    }
}
