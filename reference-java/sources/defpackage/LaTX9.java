package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;

/* loaded from: classes.dex */
public final class LaTX9 implements Kd08E8H2, Pfw1zVquz, ICRoRX9Qm {
    public final Context ADIKda;
    public boolean ETXmI;
    public final Analytics_xm K9OlLG;
    public final cFE5auiGH O6GpiiET;
    public final oxiWmg QVd7WzeM;
    public final NUGcc17J VqSO4Lt;
    public final R37qge rGxYDgGQl;
    public Boolean rj2oTU;
    public final PoseTrack_BwRocq v1apS;
    public final WorkMgr_QuMH90fp wZgCypW;
    public final HashMap AAWjF6fH = new HashMap();
    public final Object yzolvGg = new Object();
    public final WorkMgr_UtE8I3HR0 LyrUgTu = new WorkMgr_UtE8I3HR0(12);
    public final HashMap qLct9R1Ik = new HashMap();

    static {
        DepthMeshTextureRenderer.A05T2PMh("GreedyScheduler");
    }

    public LaTX9(Context context, NUGcc17J nUGcc17J, vjrotf vjrotfVar, WorkMgr_QuMH90fp quMH90fp, Analytics_xm xmVar, cFE5auiGH cfe5auigh) {
        this.ADIKda = context;
        GLRender_qv0 qv0Var = nUGcc17J.UgSSdblux;
        this.QVd7WzeM = new oxiWmg(this, qv0Var, nUGcc17J.ezDzCv6);
        qv0Var.getClass();
        PoseTrack_BwRocq bwRocq = new PoseTrack_BwRocq();
        bwRocq.ADIKda = qv0Var;
        bwRocq.AAWjF6fH = xmVar;
        bwRocq.QVd7WzeM = new Object();
        bwRocq.ETXmI = new LinkedHashMap();
        this.v1apS = bwRocq;
        this.O6GpiiET = cfe5auigh;
        this.rGxYDgGQl = new R37qge(vjrotfVar);
        this.VqSO4Lt = nUGcc17J;
        this.wZgCypW = quMH90fp;
        this.K9OlLG = xmVar;
    }

    @Override // defpackage.Kd08E8H2
    public final boolean ezDzCv6() {
        return false;
    }

    @Override // defpackage.Pfw1zVquz
    public final void f6rOkeW(WorkMgr_JfxwV jfxwV, BRJ3OYtB bRJ3OYtB) {
        eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(jfxwV);
        boolean Ads_z = bRJ3OYtB instanceof qGw80CP;
        Analytics_xm xmVar = this.K9OlLG;
        PoseTrack_BwRocq bwRocq = this.v1apS;
        WorkMgr_UtE8I3HR0 utE8I3HR0 = this.LyrUgTu;
        if (Ads_z) {
            if (utE8I3HR0.UgSSdblux(VqSO4Lt)) {
                return;
            }
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            VqSO4Lt.toString();
            wDcZsq.getClass();
            tWQNJN LyrUgTu = utE8I3HR0.LyrUgTu(VqSO4Lt);
            bwRocq.QVd7WzeM(LyrUgTu);
            xmVar.getClass();
            xmVar.pCMOplmOO(LyrUgTu, null);
            return;
        }
        DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
        VqSO4Lt.toString();
        wDcZsq2.getClass();
        tWQNJN ETXmI = utE8I3HR0.ETXmI(VqSO4Lt);
        if (ETXmI != null) {
            bwRocq.l844Z(ETXmI);
            int i = ((f4633) bRJ3OYtB).f6rOkeW;
            xmVar.getClass();
            xmVar.QVd7WzeM(ETXmI, i);
        }
    }

    @Override // defpackage.Kd08E8H2
    public final void l844Z(WorkMgr_JfxwV... jfxwVArr) {
        long max;
        if (this.rj2oTU == null) {
            this.rj2oTU = Boolean.valueOf(OwsIfYJ4.f6rOkeW(this.ADIKda, this.VqSO4Lt));
        }
        if (!this.rj2oTU.booleanValue()) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            return;
        }
        if (!this.ETXmI) {
            this.wZgCypW.f6rOkeW(this);
            this.ETXmI = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (WorkMgr_JfxwV jfxwV : jfxwVArr) {
            if (!this.LyrUgTu.UgSSdblux(Graphics_lc1.VqSO4Lt(jfxwV))) {
                synchronized (this.yzolvGg) {
                    try {
                        eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(jfxwV);
                        xW5VGF xw5vgf = (xW5VGF) this.qLct9R1Ik.get(VqSO4Lt);
                        if (xw5vgf == null) {
                            int i = jfxwV.QVd7WzeM;
                            this.VqSO4Lt.ezDzCv6.getClass();
                            xw5vgf = new xW5VGF(i, System.currentTimeMillis());
                            this.qLct9R1Ik.put(VqSO4Lt, xw5vgf);
                        }
                        max = (Math.max((jfxwV.QVd7WzeM - xw5vgf.f6rOkeW) - 5, 0) * 30000) + xw5vgf.whjgU;
                    } finally {
                    }
                }
                long max2 = Math.max(jfxwV.f6rOkeW(), max);
                this.VqSO4Lt.ezDzCv6.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                if (jfxwV.whjgU == 1) {
                    if (currentTimeMillis < max2) {
                        oxiWmg oxiwmg = this.QVd7WzeM;
                        if (oxiwmg != null) {
                            GLRender_qv0 qv0Var = oxiwmg.whjgU;
                            HashMap hashMap = oxiwmg.ul9uLJUM;
                            Runnable runnable = (Runnable) hashMap.remove(jfxwV.f6rOkeW);
                            if (runnable != null) {
                                ((Handler) qv0Var.ADIKda).removeCallbacks(runnable);
                            }
                            Graphics_d10 d10Var = new Graphics_d10(oxiwmg, jfxwV, false, 2);
                            hashMap.put(jfxwV.f6rOkeW, d10Var);
                            oxiwmg.ezDzCv6.getClass();
                            ((Handler) qv0Var.ADIKda).postDelayed(d10Var, max2 - System.currentTimeMillis());
                        }
                    } else if (jfxwV.whjgU()) {
                        Eq0h9UWZu eq0h9UWZu = jfxwV.AAWjF6fH;
                        if (eq0h9UWZu.ezDzCv6) {
                            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
                            jfxwV.toString();
                            wDcZsq.getClass();
                        } else if (eq0h9UWZu.pCMOplmOO.isEmpty()) {
                            hashSet.add(jfxwV);
                            hashSet2.add(jfxwV.f6rOkeW);
                        } else {
                            DepthMeshTextureRenderer wDcZsq2 = DepthMeshTextureRenderer.wDcZsq();
                            jfxwV.toString();
                            wDcZsq2.getClass();
                        }
                    } else if (!this.LyrUgTu.UgSSdblux(Graphics_lc1.VqSO4Lt(jfxwV))) {
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                        WorkMgr_UtE8I3HR0 utE8I3HR0 = this.LyrUgTu;
                        utE8I3HR0.getClass();
                        tWQNJN LyrUgTu = utE8I3HR0.LyrUgTu(Graphics_lc1.VqSO4Lt(jfxwV));
                        this.v1apS.QVd7WzeM(LyrUgTu);
                        Analytics_xm xmVar = this.K9OlLG;
                        xmVar.getClass();
                        xmVar.pCMOplmOO(LyrUgTu, null);
                    }
                }
            }
        }
        synchronized (this.yzolvGg) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    DepthMeshTextureRenderer.wDcZsq().getClass();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        WorkMgr_JfxwV jfxwV2 = (WorkMgr_JfxwV) it.next();
                        eXpGV3HnN VqSO4Lt2 = Graphics_lc1.VqSO4Lt(jfxwV2);
                        if (!this.AAWjF6fH.containsKey(VqSO4Lt2)) {
                            this.AAWjF6fH.put(VqSO4Lt2, AKjqNSzP.f6rOkeW(this.rGxYDgGQl, jfxwV2, ((OfzvRP) this.O6GpiiET).whjgU, this));
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // defpackage.Kd08E8H2
    public final void ul9uLJUM(String str) {
        Runnable runnable;
        if (this.rj2oTU == null) {
            this.rj2oTU = Boolean.valueOf(OwsIfYJ4.f6rOkeW(this.ADIKda, this.VqSO4Lt));
        }
        if (!this.rj2oTU.booleanValue()) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
            return;
        }
        if (!this.ETXmI) {
            this.wZgCypW.f6rOkeW(this);
            this.ETXmI = true;
        }
        DepthMeshTextureRenderer.wDcZsq().getClass();
        oxiWmg oxiwmg = this.QVd7WzeM;
        if (oxiwmg != null && (runnable = (Runnable) oxiwmg.ul9uLJUM.remove(str)) != null) {
            ((Handler) oxiwmg.whjgU.ADIKda).removeCallbacks(runnable);
        }
        for (tWQNJN twqnjn : this.LyrUgTu.yzolvGg(str)) {
            this.v1apS.l844Z(twqnjn);
            Analytics_xm xmVar = this.K9OlLG;
            xmVar.getClass();
            xmVar.QVd7WzeM(twqnjn, -512);
        }
    }

    @Override // defpackage.ICRoRX9Qm
    public final void whjgU(eXpGV3HnN expgv3hnn, boolean Ads_z) {
        lbPc7RGt0 lbpc7rgt0;
        tWQNJN ETXmI = this.LyrUgTu.ETXmI(expgv3hnn);
        if (ETXmI != null) {
            this.v1apS.l844Z(ETXmI);
        }
        synchronized (this.yzolvGg) {
            lbpc7rgt0 = (lbPc7RGt0) this.AAWjF6fH.remove(expgv3hnn);
        }
        if (lbpc7rgt0 != null) {
            DepthMeshTextureRenderer wDcZsq = DepthMeshTextureRenderer.wDcZsq();
            Objects.toString(expgv3hnn);
            wDcZsq.getClass();
            lbpc7rgt0.f6rOkeW(null);
        }
        if (Ads_z) {
            return;
        }
        synchronized (this.yzolvGg) {
            this.qLct9R1Ik.remove(expgv3hnn);
        }
    }
}
