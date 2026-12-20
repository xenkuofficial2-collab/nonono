package defpackage;

import android.os.SystemClock;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class MLInfer_ck0 {
    public final /* synthetic */ MLInfer_uJAF4F ADIKda;
    public boolean HFMOOd6dn;
    public long UgSSdblux;
    public int ezDzCv6;
    public final int f6rOkeW;
    public long l844Z;
    public long pCMOplmOO;
    public int ul9uLJUM;
    public Object whjgU;

    public MLInfer_ck0(MLInfer_uJAF4F ujaf4f, int i) {
        this.ADIKda = ujaf4f;
        this.f6rOkeW = i;
    }

    public final void f6rOkeW() {
        int i;
        MLInfer_uJAF4F ujaf4f = this.ADIKda;
        MLInfer_gw1 gw1Var = (MLInfer_gw1) ujaf4f.AAWjF6fH;
        rm0 rm0Var = (rm0) ujaf4f.LyrUgTu;
        if (gw1Var.jtb1B() != 2 || !gw1Var.czBZ9f() || gw1Var.cjTGaAf() != 0) {
            if (this.HFMOOd6dn) {
                rm0Var.UgSSdblux(1);
            }
            this.HFMOOd6dn = false;
            return;
        }
        g8 VDagiOUD = gw1Var.VDagiOUD();
        Object UgSSdblux = VDagiOUD.HFMOOd6dn() ? null : VDagiOUD.UgSSdblux(gw1Var.g3Qmkc9());
        int wG8XtF = gw1Var.wG8XtF();
        int IBQujCqNK = gw1Var.IBQujCqNK();
        long WNWt17i = gw1Var.WNWt17i();
        long max = Math.max(0L, gw1Var.hI1BdXh() - Math.max(0L, WNWt17i - gw1Var.OpqCGLpaz()));
        if (UgSSdblux != null && wG8XtF == -1) {
            VDagiOUD.wZgCypW(UgSSdblux, (a7) ujaf4f.yzolvGg);
            WNWt17i -= to0.rGxYDgGQl(0L);
            wG8XtF = -1;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean Ads_z = this.HFMOOd6dn;
        int i2 = this.f6rOkeW;
        if (Ads_z && Objects.equals(UgSSdblux, this.whjgU) && wG8XtF == this.ezDzCv6 && IBQujCqNK == this.ul9uLJUM) {
            i = wG8XtF;
            if (WNWt17i == this.l844Z && max == this.UgSSdblux) {
                if (elapsedRealtime - this.pCMOplmOO >= i2) {
                    ((su1) ujaf4f.ETXmI).ADIKda.ZvcCxQJ(ot1.f6rOkeW(new ul0(1, i2), PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER));
                    return;
                }
                return;
            }
        } else {
            i = wG8XtF;
        }
        this.HFMOOd6dn = true;
        this.pCMOplmOO = elapsedRealtime;
        this.whjgU = UgSSdblux;
        this.ezDzCv6 = i;
        this.ul9uLJUM = IBQujCqNK;
        this.l844Z = WNWt17i;
        this.UgSSdblux = max;
        rm0Var.UgSSdblux(1);
        rm0Var.f6rOkeW.sendEmptyMessageDelayed(1, i2);
    }
}
