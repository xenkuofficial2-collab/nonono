package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class gg0 implements ue0 {
    public final Executor ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final rv ul9uLJUM;
    public final Context whjgU;

    public /* synthetic */ gg0(Context context, Executor executor, rv rvVar, int i) {
        this.f6rOkeW = i;
        this.whjgU = context;
        this.ezDzCv6 = executor;
        this.ul9uLJUM = rvVar;
    }

    public static final void ezDzCv6(in0 in0Var, zm0 zm0Var, re0 re0Var) {
        try {
            vn0 vn0Var = (vn0) re0Var.whjgU;
            sw1 sw1Var = ((mn0) in0Var.f6rOkeW.AAWjF6fH).ul9uLJUM;
            try {
                vn0Var.f6rOkeW.eV98xC0(zm0Var.v1apS.toString(), sw1Var);
            } catch (Throwable th) {
                throw new on0(th);
            }
        } catch (Exception unused) {
            String str = re0Var.f6rOkeW;
            int i = s90.whjgU;
            "Fail to load ad from adapter ".concat(String.valueOf(str));
            s90.AAWjF6fH(5);
        }
    }

    @Override // defpackage.ue0
    public final void f6rOkeW(in0 in0Var, zm0 zm0Var, re0 re0Var) {
        on0 on0Var;
        switch (this.f6rOkeW) {
            case 0:
                JSONObject jSONObject = zm0Var.v1apS;
                w10 w10Var = re0Var.ezDzCv6;
                Context context = this.whjgU;
                try {
                    mn0 mn0Var = (mn0) in0Var.f6rOkeW.AAWjF6fH;
                    yvIgG yvigg = mn0Var.K9OlLG;
                    sw1 sw1Var = mn0Var.ul9uLJUM;
                    int i = yvigg.AAWjF6fH;
                    Object obj = re0Var.whjgU;
                    if (i == 3) {
                        vn0 vn0Var = (vn0) obj;
                        try {
                            vn0Var.f6rOkeW.l8D8scy7d(new Pb4JcqXq(context), sw1Var, jSONObject.toString(), (uj) w10Var);
                            return;
                        } finally {
                        }
                    }
                    vn0 vn0Var2 = (vn0) obj;
                    try {
                        vn0Var2.f6rOkeW.uvZhFkX(new Pb4JcqXq(context), sw1Var, jSONObject.toString(), (uj) w10Var);
                        return;
                    } finally {
                    }
                } catch (Exception unused) {
                    String str = re0Var.f6rOkeW;
                    int i2 = s90.whjgU;
                    "Fail to load ad from adapter ".concat(String.valueOf(str));
                    s90.AAWjF6fH(5);
                    return;
                }
                String str2 = re0Var.f6rOkeW;
                int i22 = s90.whjgU;
                "Fail to load ad from adapter ".concat(String.valueOf(str2));
                s90.AAWjF6fH(5);
                return;
            default:
                vn0 vn0Var3 = (vn0) re0Var.whjgU;
                if (vn0Var3.f6rOkeW()) {
                    ezDzCv6(in0Var, zm0Var, re0Var);
                    return;
                }
                PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq(this, in0Var, zm0Var, re0Var, false);
                w10 w10Var2 = re0Var.ezDzCv6;
                kf0 kf0Var = (kf0) w10Var2;
                synchronized (kf0Var) {
                    kf0Var.QVd7WzeM = bwRocq;
                }
                Context context2 = this.whjgU;
                mn0 mn0Var2 = (mn0) in0Var.f6rOkeW.AAWjF6fH;
                co coVar = (co) w10Var2;
                String jSONObject2 = zm0Var.v1apS.toString();
                try {
                    vn0Var3.f6rOkeW.TgaWQ(new Pb4JcqXq(context2), mn0Var2.ul9uLJUM, coVar, jSONObject2);
                    return;
                } finally {
                }
        }
    }

    @Override // defpackage.ue0
    public final Object whjgU(in0 in0Var, zm0 zm0Var, re0 re0Var) {
        UI_zs zsVar = null;
        int i = 23;
        int i2 = 0;
        switch (this.f6rOkeW) {
            case 0:
                Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(in0Var, zm0Var, re0Var.f6rOkeW);
                i80 i80Var = new i80(new WorkMgr_kKz4q(i, this, re0Var, zm0Var), zsVar, i2);
                rv rvVar = this.ul9uLJUM;
                qv qvVar = new qv(rvVar.ezDzCv6, rvVar.ul9uLJUM, m1A8Hm7, i80Var);
                ((u10) qvVar.LyrUgTu.ul9uLJUM()).ojng3(new rw(0, (vn0) re0Var.whjgU), this.ezDzCv6);
                ((jf0) re0Var.ezDzCv6).RWmEqU2p((ig0) qvVar.Nz1TwXGk.ul9uLJUM());
                return qvVar.BeCsUfuE();
            default:
                Net_M1A8Hm7 m1A8Hm72 = new Net_M1A8Hm7(in0Var, zm0Var, re0Var.f6rOkeW);
                i80 i80Var2 = new i80(new MediaCodec_khwFzL(23, this, re0Var, zm0Var), zsVar, i2);
                rv rvVar2 = this.ul9uLJUM;
                qv qvVar2 = new qv(rvVar2.ezDzCv6, rvVar2.ul9uLJUM, m1A8Hm72, i80Var2);
                ((u10) qvVar2.LyrUgTu.ul9uLJUM()).ojng3(new rw(0, (vn0) re0Var.whjgU), this.ezDzCv6);
                v10 v10Var = (v10) qvVar2.O6GpiiET.ul9uLJUM();
                f10 f10Var = (f10) qvVar2.v1apS.ul9uLJUM();
                g20 g20Var = (g20) qvVar2.efpUr.ul9uLJUM();
                f40 f40Var = (f40) qvVar2.lfEweIeJ.ul9uLJUM();
                kf0 kf0Var = (kf0) re0Var.ezDzCv6;
                kg0 kg0Var = new kg0(this, g20Var, f10Var, v10Var, f40Var);
                synchronized (kf0Var) {
                    kf0Var.ADIKda = kg0Var;
                }
                return qvVar2.BeCsUfuE();
        }
    }
}
