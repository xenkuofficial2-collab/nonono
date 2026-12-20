package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class WorkMgr_QuMH90fp {
    public final NUGcc17J ezDzCv6;
    public final WorkDatabase l844Z;
    public final OfzvRP ul9uLJUM;
    public final Context whjgU;
    public final HashMap HFMOOd6dn = new HashMap();
    public final HashMap UgSSdblux = new HashMap();
    public final HashSet ADIKda = new HashSet();
    public final ArrayList AAWjF6fH = new ArrayList();
    public PowerManager.WakeLock f6rOkeW = null;
    public final Object QVd7WzeM = new Object();
    public final HashMap pCMOplmOO = new HashMap();

    static {
        DepthMeshTextureRenderer.A05T2PMh("Processor");
    }

    public WorkMgr_QuMH90fp(Context context, NUGcc17J nUGcc17J, OfzvRP ofzvRP, WorkDatabase workDatabase) {
        this.whjgU = context;
        this.ezDzCv6 = nUGcc17J;
        this.ul9uLJUM = ofzvRP;
        this.l844Z = workDatabase;
    }

    public static boolean ul9uLJUM(WorkMgr_vCFGrxQ vcfgrxq, int i) {
        if (vcfgrxq == null) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            return false;
        }
        vcfgrxq.nccOKIk2y = i;
        vcfgrxq.pCMOplmOO();
        vcfgrxq.u7AVZt5.cancel(true);
        if (vcfgrxq.yzolvGg == null || !(vcfgrxq.u7AVZt5.ADIKda instanceof xzWoyMrVq)) {
            Objects.toString(vcfgrxq.ETXmI);
            DepthMeshTextureRenderer.wDcZsq().getClass();
        } else {
            vcfgrxq.yzolvGg.stop(i);
        }
        DepthMeshTextureRenderer.wDcZsq().getClass();
        return true;
    }

    public final void HFMOOd6dn(String str, bNDn8 bndn8) {
        synchronized (this.QVd7WzeM) {
            try {
                DepthMeshTextureRenderer.wDcZsq().getClass();
                WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.HFMOOd6dn.remove(str);
                if (vcfgrxq != null) {
                    if (this.f6rOkeW == null) {
                        PowerManager.WakeLock f6rOkeW = DjrdD.f6rOkeW(this.whjgU, "ProcessorForegroundLck");
                        this.f6rOkeW = f6rOkeW;
                        f6rOkeW.acquire();
                    }
                    this.UgSSdblux.put(str, vcfgrxq);
                    this.whjgU.startForegroundService(WorkMgr_mpQR3S.ul9uLJUM(this.whjgU, Graphics_lc1.VqSO4Lt(vcfgrxq.ETXmI), bndn8));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void UgSSdblux(eXpGV3HnN expgv3hnn) {
        this.ul9uLJUM.ul9uLJUM.execute(new Graphics_gSRIzyH7(this, 21, expgv3hnn));
    }

    public final WorkMgr_vCFGrxQ ezDzCv6(String str) {
        WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.UgSSdblux.get(str);
        return vcfgrxq == null ? (WorkMgr_vCFGrxQ) this.HFMOOd6dn.get(str) : vcfgrxq;
    }

    public final void f6rOkeW(ICRoRX9Qm iCRoRX9Qm) {
        synchronized (this.QVd7WzeM) {
            this.AAWjF6fH.add(iCRoRX9Qm);
        }
    }

    public final void l844Z(ICRoRX9Qm iCRoRX9Qm) {
        synchronized (this.QVd7WzeM) {
            this.AAWjF6fH.remove(iCRoRX9Qm);
        }
    }

    public final boolean pCMOplmOO(tWQNJN twqnjn, UI_un0 un0Var) {
        boolean Ads_z;
        eXpGV3HnN expgv3hnn = twqnjn.f6rOkeW;
        String str = expgv3hnn.f6rOkeW;
        ArrayList arrayList = new ArrayList();
        WorkMgr_JfxwV jfxwV = (WorkMgr_JfxwV) this.l844Z.LyrUgTu(new WorkMgr_SNmoTzLe(2, this, arrayList, str));
        if (jfxwV == null) {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            expgv3hnn.toString();
            wDcZsq.getClass();
            UgSSdblux(expgv3hnn);
            return false;
        }
        synchronized (this.QVd7WzeM) {
            try {
                synchronized (this.QVd7WzeM) {
                    Ads_z = ezDzCv6(str) != null;
                }
                if (Ads_z) {
                    Set set = (Set) this.pCMOplmOO.get(str);
                    if (((tWQNJN) set.iterator().next()).f6rOkeW.whjgU == expgv3hnn.whjgU) {
                        set.add(twqnjn);
                        DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                        expgv3hnn.toString();
                        wDcZsq2.getClass();
                    } else {
                        UgSSdblux(expgv3hnn);
                    }
                    return false;
                }
                if (jfxwV.rGxYDgGQl != expgv3hnn.whjgU) {
                    UgSSdblux(expgv3hnn);
                    return false;
                }
                Net_bTOPMZH btopmzh = new Net_bTOPMZH(this.whjgU, this.ezDzCv6, this.ul9uLJUM, this, this.l844Z, jfxwV, arrayList);
                if (un0Var != null) {
                    btopmzh.K9OlLG = un0Var;
                }
                WorkMgr_vCFGrxQ vcfgrxq = new WorkMgr_vCFGrxQ(btopmzh);
                takxJWGp5 takxjwgp5 = vcfgrxq.kYyJL6z;
                takxjwgp5.l844Z(new eqYVbwT(4, this, takxjwgp5, vcfgrxq), this.ul9uLJUM.ul9uLJUM);
                this.HFMOOd6dn.put(str, vcfgrxq);
                HashSet hashSet = new HashSet();
                hashSet.add(twqnjn);
                this.pCMOplmOO.put(str, hashSet);
                this.ul9uLJUM.f6rOkeW.execute(vcfgrxq);
                DepthMeshTextureRenderer wDcZsq3 = DepthMeshTextureRenderer.wDcZsq();
                expgv3hnn.toString();
                wDcZsq3.getClass();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final WorkMgr_vCFGrxQ whjgU(String str) {
        WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.UgSSdblux.remove(str);
        boolean Ads_z = vcfgrxq != null;
        if (!Ads_z) {
            vcfgrxq = (WorkMgr_vCFGrxQ) this.HFMOOd6dn.remove(str);
        }
        this.pCMOplmOO.remove(str);
        if (Ads_z) {
            synchronized (this.QVd7WzeM) {
                try {
                    if (this.UgSSdblux.isEmpty()) {
                        Context context = this.whjgU;
                        int i = WorkMgr_mpQR3S.qLct9R1Ik;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.whjgU.startService(intent);
                        } catch (Throwable unused) {
                            DepthMeshTextureRenderer.wDcZsq().getClass();
                        }
                        PowerManager.WakeLock wakeLock = this.f6rOkeW;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f6rOkeW = null;
                        }
                    }
                } finally {
                }
            }
        }
        return vcfgrxq;
    }
}
