package defpackage;

import android.os.SystemClock;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class MLInfer_sk0 {
    public long HFMOOd6dn;
    public boolean UgSSdblux;
    public int ezDzCv6;
    public final int f6rOkeW;
    public long l844Z;
    public final /* synthetic */ MLInfer_uJAF4F pCMOplmOO;
    public int ul9uLJUM;
    public Object whjgU;

    public MLInfer_sk0(MLInfer_uJAF4F ujaf4f, int i) {
        this.pCMOplmOO = ujaf4f;
        this.f6rOkeW = i;
    }

    public final void f6rOkeW() {
        MLInfer_uJAF4F ujaf4f = this.pCMOplmOO;
        MLInfer_gw1 gw1Var = (MLInfer_gw1) ujaf4f.AAWjF6fH;
        rm0 rm0Var = (rm0) ujaf4f.LyrUgTu;
        if (gw1Var.jtb1B() != 3 || !gw1Var.czBZ9f() || gw1Var.cjTGaAf() != 0) {
            if (this.UgSSdblux) {
                rm0Var.UgSSdblux(2);
            }
            this.UgSSdblux = false;
            return;
        }
        g8 VDagiOUD = gw1Var.VDagiOUD();
        Object UgSSdblux = VDagiOUD.HFMOOd6dn() ? null : VDagiOUD.UgSSdblux(gw1Var.g3Qmkc9());
        int wG8XtF = gw1Var.wG8XtF();
        int IBQujCqNK = gw1Var.IBQujCqNK();
        long OpqCGLpaz = gw1Var.OpqCGLpaz();
        if (UgSSdblux != null && wG8XtF == -1) {
            VDagiOUD.wZgCypW(UgSSdblux, (a7) ujaf4f.yzolvGg);
            OpqCGLpaz -= to0.rGxYDgGQl(0L);
            wG8XtF = -1;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean Ads_z = this.UgSSdblux;
        int i = this.f6rOkeW;
        if (Ads_z && Objects.equals(UgSSdblux, this.whjgU) && wG8XtF == this.ezDzCv6 && IBQujCqNK == this.ul9uLJUM && OpqCGLpaz == this.l844Z) {
            if (elapsedRealtime - this.HFMOOd6dn >= i) {
                ((su1) ujaf4f.ETXmI).ADIKda.ZvcCxQJ(ot1.f6rOkeW(new ul0(2, i), PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER));
                return;
            }
            return;
        }
        this.UgSSdblux = true;
        this.HFMOOd6dn = elapsedRealtime;
        this.whjgU = UgSSdblux;
        this.ezDzCv6 = wG8XtF;
        this.ul9uLJUM = IBQujCqNK;
        this.l844Z = OpqCGLpaz;
        rm0Var.UgSSdblux(2);
        rm0Var.f6rOkeW.sendEmptyMessageDelayed(2, i);
    }
}
