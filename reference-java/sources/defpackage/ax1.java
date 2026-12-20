package defpackage;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class ax1 implements c52 {
    public Object AAWjF6fH;
    public i42 ADIKda;

    public /* synthetic */ ax1(Context context, i42 i42Var) {
        this.AAWjF6fH = context;
        this.ADIKda = i42Var;
    }

    @Override // defpackage.c52
    public int wZgCypW(Object obj) {
        MediaCodec_u42 u42Var = (MediaCodec_u42) obj;
        HashMap hashMap = MediaCodec_d52.f6rOkeW;
        Context context = (Context) this.AAWjF6fH;
        i42 i42Var = this.ADIKda;
        String str = u42Var.whjgU;
        return ((str.equals(i42Var.wZgCypW) || str.equals(MediaCodec_d52.ul9uLJUM(i42Var))) && u42Var.UgSSdblux(context, i42Var, false) && u42Var.HFMOOd6dn(i42Var)) ? 1 : 0;
    }

    public ax1(String str, i42 i42Var) {
        this.ADIKda = i42Var;
        this.AAWjF6fH = str;
    }
}
