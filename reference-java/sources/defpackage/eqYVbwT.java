package defpackage;

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes.dex */
public final /* synthetic */ class eqYVbwT implements Runnable {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ eqYVbwT(int i, Object obj, Object obj2, Object obj3) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean Ads_z = true;
        switch (this.ADIKda) {
            case 0:
                UI_gBDjz6Grt gbdjz6grt = (UI_gBDjz6Grt) this.AAWjF6fH;
                UI_INEnK iNEnK = (UI_INEnK) this.QVd7WzeM;
                dCNUUu dcnuuu = (dCNUUu) this.ETXmI;
                ActionMode startActionMode = gbdjz6grt.f6rOkeW.startActionMode(new UI_XM2aQ(iNEnK), 1);
                EffectDef_kpF3wsvz.efpUr(gbdjz6grt.pCMOplmOO, startActionMode);
                if (startActionMode == null) {
                    dcnuuu.close();
                    return;
                }
                return;
            case 1:
                WorkMgr_xPpWBp xppwbp = (WorkMgr_xPpWBp) this.AAWjF6fH;
                String str = (String) this.QVd7WzeM;
                String str2 = (String) this.ETXmI;
                Analytics_TUrrQLH tUrrQLH = (Analytics_TUrrQLH) xppwbp.UgSSdblux;
                tUrrQLH.getClass();
                try {
                    ((dFMsijD) tUrrQLH.ul9uLJUM.ETXmI).pCMOplmOO(str, str2);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = tUrrQLH.f6rOkeW;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    return;
                }
            case 2:
                nM0A15 nm0a15 = (nM0A15) this.AAWjF6fH;
                EffectDef_a21 a21Var = (EffectDef_a21) this.QVd7WzeM;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.ETXmI;
                try {
                    TQP7T1A O6GpiiET = EffectDef_r20.O6GpiiET(nm0a15.ADIKda);
                    if (O6GpiiET == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    xMZZR xmzzr = (xMZZR) O6GpiiET.f6rOkeW;
                    synchronized (xmzzr.ETXmI) {
                        xmzzr.LyrUgTu = threadPoolExecutor;
                    }
                    O6GpiiET.f6rOkeW.whjgU(new s1jDpzm(a21Var, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    a21Var.rinpGNjq6(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 3:
                GxOwWoJU gxOwWoJU = (GxOwWoJU) this.AAWjF6fH;
                GLRender_qcMlACWN qcmlacwn = (GLRender_qcMlACWN) this.QVd7WzeM;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) this.ETXmI;
                if (gxOwWoJU.whjgU == qcmlacwn) {
                    bcoboemnl.setValue(Boolean.TRUE);
                    return;
                }
                return;
            default:
                WorkMgr_QuMH90fp quMH90fp = (WorkMgr_QuMH90fp) this.AAWjF6fH;
                h2YQEP h2yqep = (h2YQEP) this.QVd7WzeM;
                WorkMgr_vCFGrxQ vcfgrxq = (WorkMgr_vCFGrxQ) this.ETXmI;
                try {
                    Ads_z = ((Boolean) h2yqep.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                }
                synchronized (quMH90fp.QVd7WzeM) {
                    try {
                        eXpGV3HnN VqSO4Lt = Graphics_lc1.VqSO4Lt(vcfgrxq.ETXmI);
                        String str3 = VqSO4Lt.f6rOkeW;
                        if (quMH90fp.ezDzCv6(str3) == vcfgrxq) {
                            quMH90fp.whjgU(str3);
                        }
                        DepthMeshTextureRenderer.wDcZsq().getClass();
                        ArrayList arrayList = quMH90fp.AAWjF6fH;
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((ICRoRX9Qm) obj).whjgU(VqSO4Lt, Ads_z);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
        }
    }
}
