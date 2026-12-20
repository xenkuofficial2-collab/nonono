package defpackage;

import android.os.SystemClock;
import java.util.Map;

/* loaded from: classes2.dex */
public final class i90 implements zo0 {
    public final Object AAWjF6fH;
    public final /* synthetic */ int ADIKda = 0;
    public final Object QVd7WzeM;

    public i90(ja jaVar, Map map) {
        this.AAWjF6fH = map;
        this.QVd7WzeM = jaVar;
    }

    private final void f6rOkeW(String str) {
    }

    private final void whjgU(String str) {
    }

    @Override // defpackage.zo0
    public final void BeCsUfuE(String str) {
        int i = this.ADIKda;
    }

    @Override // defpackage.zo0
    public final void rGxYDgGQl(String str, wo0 wo0Var) {
        switch (this.ADIKda) {
            case 0:
                Map map = (Map) this.AAWjF6fH;
                if (map.containsKey(wo0Var)) {
                    ((ja) this.QVd7WzeM).whjgU(((h90) map.get(wo0Var)).whjgU);
                    return;
                }
                return;
            default:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue() && wo0.RENDERER == wo0Var) {
                    td0 td0Var = (td0) this.AAWjF6fH;
                    if (td0Var.whjgU() != 0) {
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - td0Var.whjgU();
                        synchronized (td0Var) {
                            synchronized (td0Var.AAWjF6fH) {
                                td0Var.l844Z = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.zo0
    public final void rj2oTU(wo0 wo0Var, String str, Throwable th) {
        switch (this.ADIKda) {
            case 0:
                Map map = (Map) this.AAWjF6fH;
                if (map.containsKey(wo0Var)) {
                    ((ja) this.QVd7WzeM).whjgU(((h90) map.get(wo0Var)).ezDzCv6);
                    return;
                }
                return;
            default:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue() && wo0.RENDERER == wo0Var) {
                    td0 td0Var = (td0) this.AAWjF6fH;
                    if (td0Var.whjgU() != 0) {
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime() - td0Var.whjgU();
                        synchronized (td0Var) {
                            synchronized (td0Var.AAWjF6fH) {
                                td0Var.l844Z = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // defpackage.zo0
    public final void wZgCypW(String str, wo0 wo0Var) {
        switch (this.ADIKda) {
            case 0:
                Map map = (Map) this.AAWjF6fH;
                if (map.containsKey(wo0Var)) {
                    ((ja) this.QVd7WzeM).whjgU(((h90) map.get(wo0Var)).f6rOkeW);
                    return;
                }
                return;
            default:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nCCX3NG)).booleanValue()) {
                    if (wo0.RENDERER == wo0Var) {
                        td0 td0Var = (td0) this.AAWjF6fH;
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        synchronized (td0Var) {
                            synchronized (td0Var.ADIKda) {
                                td0Var.ul9uLJUM = elapsedRealtime;
                            }
                        }
                        return;
                    }
                    if (wo0.PRELOADED_LOADER == wo0Var || wo0.SERVER_TRANSACTION == wo0Var) {
                        td0 td0Var2 = (td0) this.AAWjF6fH;
                        h32.YjE2wtb2.QVd7WzeM.getClass();
                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                        synchronized (td0Var2) {
                            synchronized (td0Var2.UgSSdblux) {
                                td0Var2.f6rOkeW = elapsedRealtime2;
                            }
                        }
                        ud0 ud0Var = (ud0) this.QVd7WzeM;
                        ((WorkMgr_UtE8I3HR0) ud0Var.ezDzCv6).qLct9R1Ik(new MLInfer_zvu5c(ud0Var, td0Var2.f6rOkeW()));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public i90(td0 td0Var, ud0 ud0Var) {
        this.AAWjF6fH = td0Var;
        this.QVd7WzeM = ud0Var;
    }
}
