package defpackage;

import android.os.SystemClock;
import com.google.mediapipe.proto.PacketGeneratorProto;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class MLInfer_dl0 {
    public final /* synthetic */ MLInfer_uJAF4F HFMOOd6dn;
    public long UgSSdblux;
    public int ezDzCv6;
    public final int f6rOkeW;
    public boolean l844Z;
    public int ul9uLJUM;
    public Object whjgU;

    public MLInfer_dl0(MLInfer_uJAF4F ujaf4f, int i) {
        this.HFMOOd6dn = ujaf4f;
        this.f6rOkeW = i;
    }

    public final void f6rOkeW() {
        long WEXH8;
        MLInfer_uJAF4F ujaf4f = this.HFMOOd6dn;
        MLInfer_gw1 gw1Var = (MLInfer_gw1) ujaf4f.AAWjF6fH;
        a7 a7Var = (a7) ujaf4f.yzolvGg;
        rm0 rm0Var = (rm0) ujaf4f.LyrUgTu;
        g8 VDagiOUD = gw1Var.VDagiOUD();
        Object UgSSdblux = VDagiOUD.HFMOOd6dn() ? null : VDagiOUD.UgSSdblux(gw1Var.g3Qmkc9());
        int wG8XtF = gw1Var.wG8XtF();
        int IBQujCqNK = gw1Var.IBQujCqNK();
        long OpqCGLpaz = gw1Var.OpqCGLpaz();
        if (UgSSdblux == null || wG8XtF != -1) {
            WEXH8 = wG8XtF != -1 ? gw1Var.WEXH8() : -9223372036854775807L;
        } else {
            VDagiOUD.wZgCypW(UgSSdblux, a7Var);
            OpqCGLpaz -= to0.rGxYDgGQl(0L);
            WEXH8 = to0.rGxYDgGQl(a7Var.ul9uLJUM);
            wG8XtF = -1;
        }
        boolean Ads_z = gw1Var.jtb1B() == 3 && gw1Var.czBZ9f() && gw1Var.cjTGaAf() == 0;
        if (!Ads_z || WEXH8 == -9223372036854775807L || OpqCGLpaz < WEXH8) {
            rm0Var.UgSSdblux(3);
            if (Ads_z && WEXH8 != -9223372036854775807L) {
                gw1Var.QEqajtNvz();
                rm0Var.f6rOkeW.sendEmptyMessageDelayed(3, (int) Math.ceil((WEXH8 - OpqCGLpaz) / gw1Var.oi1me3gJ.wZgCypW.f6rOkeW));
            }
            this.l844Z = false;
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = this.l844Z;
        int i = this.f6rOkeW;
        if (z2 && Objects.equals(UgSSdblux, this.whjgU) && wG8XtF == this.ezDzCv6 && IBQujCqNK == this.ul9uLJUM) {
            if (elapsedRealtime - this.UgSSdblux >= i) {
                ((su1) ujaf4f.ETXmI).ADIKda.ZvcCxQJ(ot1.f6rOkeW(new ul0(3, i), PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER));
                return;
            }
            return;
        }
        this.l844Z = true;
        this.UgSSdblux = elapsedRealtime;
        this.whjgU = UgSSdblux;
        this.ezDzCv6 = wG8XtF;
        this.ul9uLJUM = IBQujCqNK;
        rm0Var.UgSSdblux(3);
        rm0Var.f6rOkeW.sendEmptyMessageDelayed(3, i);
    }
}
