package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;

/* loaded from: classes2.dex */
public final class gu1 {
    public static final /* synthetic */ int efpUr = 0;
    public final kz AAWjF6fH;
    public final int ADIKda;
    public final boolean ETXmI;
    public final MediaCodec_ir6TacJiO HFMOOd6dn;
    public final long K9OlLG;
    public final String LjzdkTaiR;
    public final py1 LyrUgTu;
    public final boolean O6GpiiET;
    public final int QVd7WzeM;
    public t21 UgSSdblux;
    public final int VqSO4Lt;
    public final Billing_jm ezDzCv6;
    public final Context f6rOkeW;
    public final boolean kYyJL6z;
    public t21 l844Z;
    public final et1 nccOKIk2y;
    public final Looper pCMOplmOO;
    public final int qLct9R1Ik;
    public final int rGxYDgGQl;
    public final int rj2oTU;
    public final boolean u7AVZt5;
    public final yc0 ul9uLJUM;
    public boolean v1apS;
    public final long wZgCypW;
    public final Timeline_t78RT whjgU;
    public final qy1 yzolvGg;

    static {
        String str = to0.f6rOkeW;
        String tGbU5au = EffectDef_p54LN8d.tGbU5au(Build.DEVICE);
        if (tGbU5au.contains("emulator") || tGbU5au.contains("emu64a") || tGbU5au.contains("emu64x") || tGbU5au.contains("generic")) {
            return;
        }
        tGbU5au.contains("vsoc");
    }

    public gu1(UI_ld9AgrP2i ld9agrp2i, Context context) {
        Billing_jm jmVar = new Billing_jm(17, ld9agrp2i);
        yc0 yc0Var = new yc0(13, context);
        lc lcVar = new lc(context, 1);
        Ads_wa1 wa1Var = Ads_wa1.wDcZsq;
        MediaCodec_ir6TacJiO ir6tacjio = new MediaCodec_ir6TacJiO(context, false);
        context.getClass();
        this.f6rOkeW = context;
        this.ezDzCv6 = jmVar;
        this.ul9uLJUM = yc0Var;
        this.l844Z = lcVar;
        this.UgSSdblux = wa1Var;
        this.HFMOOd6dn = ir6tacjio;
        String str = to0.f6rOkeW;
        Looper myLooper = Looper.myLooper();
        this.pCMOplmOO = myLooper == null ? Looper.getMainLooper() : myLooper;
        this.AAWjF6fH = kz.whjgU;
        this.QVd7WzeM = 1;
        this.ETXmI = true;
        this.yzolvGg = qy1.ezDzCv6;
        this.LyrUgTu = py1.whjgU;
        this.nccOKIk2y = new et1(to0.O6GpiiET(20L), to0.O6GpiiET(500L));
        this.whjgU = Timeline_t78RT.nccOKIk2y;
        this.wZgCypW = 500L;
        this.K9OlLG = 2000L;
        this.VqSO4Lt = 600000;
        this.qLct9R1Ik = Integer.MAX_VALUE;
        this.rj2oTU = Integer.MAX_VALUE;
        this.rGxYDgGQl = 600000;
        this.O6GpiiET = true;
        this.LjzdkTaiR = "";
        this.ADIKda = -1000;
        if (Build.VERSION.SDK_INT >= 35) {
            int i = nt1.f6rOkeW;
        }
        this.kYyJL6z = true;
        this.u7AVZt5 = true;
    }
}
