package defpackage;

import android.os.SystemClock;
import com.google.mediapipe.proto.PacketGeneratorProto;

/* loaded from: classes2.dex */
public final class MLInfer_jl0 {
    public boolean ezDzCv6;
    public final int f6rOkeW;
    public final /* synthetic */ MLInfer_uJAF4F l844Z;
    public long ul9uLJUM;
    public int whjgU;

    public MLInfer_jl0(MLInfer_uJAF4F ujaf4f, int i) {
        this.l844Z = ujaf4f;
        this.f6rOkeW = i;
    }

    public final void f6rOkeW() {
        MLInfer_uJAF4F ujaf4f = this.l844Z;
        MLInfer_gw1 gw1Var = (MLInfer_gw1) ujaf4f.AAWjF6fH;
        rm0 rm0Var = (rm0) ujaf4f.LyrUgTu;
        int cjTGaAf = gw1Var.cjTGaAf();
        MLInfer_gw1 gw1Var2 = (MLInfer_gw1) ujaf4f.AAWjF6fH;
        if (!gw1Var2.czBZ9f() || gw1Var2.jtb1B() == 1 || gw1Var2.jtb1B() == 4 || cjTGaAf == 0 || cjTGaAf == 1) {
            if (this.ezDzCv6) {
                rm0Var.UgSSdblux(4);
            }
            this.ezDzCv6 = false;
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean Ads_z = this.ezDzCv6;
        int i = this.f6rOkeW;
        if (Ads_z && this.whjgU == cjTGaAf) {
            if (elapsedRealtime - this.ul9uLJUM >= i) {
                ((su1) ujaf4f.ETXmI).ADIKda.ZvcCxQJ(ot1.f6rOkeW(new ul0(4, i), PacketGeneratorProto.PacketGeneratorConfig.EXTERNAL_OUTPUT_FIELD_NUMBER));
                return;
            }
            return;
        }
        this.ezDzCv6 = true;
        this.ul9uLJUM = elapsedRealtime;
        this.whjgU = cjTGaAf;
        rm0Var.UgSSdblux(4);
        rm0Var.f6rOkeW.sendEmptyMessageDelayed(4, i);
    }
}
