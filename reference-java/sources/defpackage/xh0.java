package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import java.util.Set;

/* loaded from: classes2.dex */
public final class xh0 implements rk0 {
    public final Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final Object l844Z;
    public final Object ul9uLJUM;
    public final Object whjgU;

    public xh0(Context context, jq jqVar, mn0 mn0Var, vQk05GH vqk05gh) {
        this.f6rOkeW = 6;
        this.ezDzCv6 = context;
        this.ul9uLJUM = jqVar;
        this.whjgU = mn0Var;
        this.l844Z = vqk05gh;
    }

    public static final SZfC1kKe ezDzCv6(SZfC1kKe sZfC1kKe, float f) {
        return f == TimelineKeyframeEngine.ezDzCv6 ? SZfC1kKe.l844Z : SZfC1kKe.whjgU((int) Math.ceil(sZfC1kKe.f6rOkeW / f), (int) Math.ceil(sZfC1kKe.whjgU / f), (int) Math.ceil(sZfC1kKe.ezDzCv6 / f), (int) Math.ceil(sZfC1kKe.ul9uLJUM / f));
    }

    public static final int whjgU(float f, int i) {
        if (f == TimelineKeyframeEngine.ezDzCv6) {
            return 0;
        }
        return (int) Math.ceil(i / f);
    }

    @Override // defpackage.rk0
    public final h2YQEP f6rOkeW() {
        ii0 ii0Var;
        int i = this.f6rOkeW;
        Object obj = this.ul9uLJUM;
        switch (i) {
            case 0:
                PoseTrack_tc.f6rOkeW((Context) this.ezDzCv6);
                return ((jq) obj).whjgU(new PoseTrack_e6(9, this));
            case 1:
                return PoseTrack_fr1.vnhhF08tq(((cj0) obj).f6rOkeW(), new N8jPnP9z(4, this), kq.pCMOplmOO);
            case 2:
                ji0 ji0Var = (ji0) this.l844Z;
                qc qcVar = PoseTrack_tc.oMuHQPV4C;
                g5 g5Var = g5.l844Z;
                Ads_sc scVar = g5Var.ezDzCv6;
                Ads_sc scVar2 = g5Var.ezDzCv6;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() && (ii0Var = ji0Var.whjgU) != null) {
                    return PoseTrack_fr1.YjE2wtb2(ii0Var);
                }
                if (PoseTrack_m6rBuRHqC.Nz1TwXGk((String) scVar2.f6rOkeW(PoseTrack_tc.Zy8sLeM)) || (!((Boolean) scVar2.f6rOkeW(qcVar)).booleanValue() && (ji0Var.f6rOkeW.get() || !((Ads_eb0) this.whjgU).whjgU))) {
                    return PoseTrack_fr1.YjE2wtb2(new ii0(0, new Bundle()));
                }
                ji0Var.f6rOkeW.set(true);
                return ((jq) obj).whjgU(new PoseTrack_e6(11, this));
            case 3:
                return ((jq) obj).whjgU(new PoseTrack_e6(17, this));
            case 4:
                return ((jq) obj).whjgU(new PoseTrack_e6(21, this));
            case 5:
                return ((jq) obj).whjgU(new PoseTrack_e6(23, this));
            case 6:
                return ((jq) obj).whjgU(new PoseTrack_e6(25, this));
            case 7:
                return ((jq) obj).whjgU(new PoseTrack_e6(27, this));
            default:
                return ((jq) obj).whjgU(new Ads_xk0(0, this));
        }
    }

    @Override // defpackage.rk0
    public final int ul9uLJUM() {
        switch (this.f6rOkeW) {
            case 0:
                return 3;
            case 1:
                return 7;
            case 2:
                return 1;
            case 3:
                return 17;
            case 4:
                return 22;
            case 5:
                return 26;
            case 6:
                return 53;
            case 7:
                return 35;
            default:
                return 38;
        }
    }

    public /* synthetic */ xh0(Object obj, mn0 mn0Var, Object obj2, Object obj3, int i) {
        this.f6rOkeW = i;
        this.ul9uLJUM = obj;
        this.whjgU = mn0Var;
        this.ezDzCv6 = obj2;
        this.l844Z = obj3;
    }

    public xh0(jq jqVar, ViewGroup viewGroup, Context context, Set set) {
        this.f6rOkeW = 4;
        this.ul9uLJUM = jqVar;
        this.whjgU = set;
        this.l844Z = viewGroup;
        this.ezDzCv6 = context;
    }

    public /* synthetic */ xh0(jq jqVar, Object obj, Object obj2, Object obj3, int i) {
        this.f6rOkeW = i;
        this.ul9uLJUM = jqVar;
        this.ezDzCv6 = obj;
        this.whjgU = obj2;
        this.l844Z = obj3;
    }
}
