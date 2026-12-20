package defpackage;

import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import android.webkit.WebView;
import androidx.work.Worker;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.zzbyy;
import com.google.android.play.core.assetpacks.bs;
import java.Ads_io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class Ads_z71 implements Runnable {
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final Object QVd7WzeM;

    public Ads_z71(MLInfer_cn cnVar, Context context, pq pqVar) {
        this.ADIKda = 26;
        this.AAWjF6fH = context;
        this.QVd7WzeM = pqVar;
    }

    private final void ezDzCv6() {
        Ads_gRs0vE grs0ve = (Ads_gRs0vE) this.AAWjF6fH;
        b80 b80Var = ((b80[]) this.QVd7WzeM)[0];
        if (b80Var != null) {
            wn0 wn0Var = grs0ve.LyrUgTu;
            c81 YjE2wtb2 = PoseTrack_fr1.YjE2wtb2(b80Var);
            synchronized (wn0Var) {
                wn0Var.f6rOkeW.addFirst(YjE2wtb2);
            }
        }
    }

    private final void f6rOkeW() {
        gqQv0 gqqv0 = (gqQv0) this.AAWjF6fH;
        bs bsVar = (bs) this.QVd7WzeM;
        synchronized (gqqv0) {
            Iterator it = new HashSet(gqqv0.ul9uLJUM).iterator();
            while (it.hasNext()) {
                ((iuuWtA) it.next()).onStateUpdate(bsVar);
            }
        }
    }

    private final void l844Z() {
        IInterface iInterface;
        ic2VA ic2va = (ic2VA) this.AAWjF6fH;
        bn bnVar = (bn) ic2va.whjgU;
        bnVar.rj2oTU = (IInterface) ((f5) bnVar.wZgCypW).whjgU((IBinder) this.QVd7WzeM);
        Iterator it = ((CopyOnWriteArrayList) bnVar.yzolvGg).iterator();
        while (it.hasNext()) {
            ((tdjJqA9) it.next()).getClass();
        }
        Log.isLoggable("ServiceConnMgrImpl", 4);
        int i = 0;
        try {
            iInterface = (IInterface) bnVar.rj2oTU;
        } catch (RemoteException unused) {
        }
        if (iInterface == null) {
            throw null;
        }
        iInterface.asBinder().linkToDeath((YWP8n3) bnVar.VqSO4Lt, 0);
        bn bnVar2 = (bn) ic2va.whjgU;
        bnVar2.ADIKda = false;
        synchronized (((ArrayList) bnVar2.ETXmI)) {
            try {
                ArrayList arrayList = (ArrayList) bnVar2.ETXmI;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                ((ArrayList) bnVar2.ETXmI).clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void ul9uLJUM() {
        MediaCodec_khwFzL khwfzl = (MediaCodec_khwFzL) this.AAWjF6fH;
        bt1 bt1Var = (bt1) this.QVd7WzeM;
        synchronized (bt1Var) {
        }
        String str = to0.f6rOkeW;
        MLInfer_a02 a02Var = ((su1) khwfzl.QVd7WzeM).ADIKda.u7AVZt5;
        ty1 v1apS = a02Var.v1apS((w52) a02Var.ul9uLJUM.yzolvGg);
        a02Var.rj2oTU(v1apS, 1020, new l10(v1apS, bt1Var));
    }

    private final void whjgU() {
        yNOWUvCA ynowuvca = (yNOWUvCA) this.AAWjF6fH;
        bs bsVar = (bs) this.QVd7WzeM;
        synchronized (ynowuvca) {
            Iterator it = new HashSet(ynowuvca.f6rOkeW).iterator();
            while (it.hasNext()) {
                ((iuuWtA) it.next()).onStateUpdate(bsVar);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        ((java.lang.Runnable) r10.AAWjF6fH).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        r10.AAWjF6fH = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        defpackage.gp59EoWi.LyrUgTu.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.AAWjF6fH), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void UgSSdblux() {
        boolean Ads_z = false;
        boolean z2 = false;
        while (true) {
            try {
                synchronized (((gp59EoWi) this.QVd7WzeM).AAWjF6fH) {
                    if (!Ads_z) {
                        gp59EoWi gp59eowi = (gp59EoWi) this.QVd7WzeM;
                        if (gp59eowi.QVd7WzeM != 4) {
                            gp59eowi.ETXmI++;
                            gp59eowi.QVd7WzeM = 4;
                            Ads_z = true;
                        }
                    }
                    Runnable runnable = (Runnable) ((gp59EoWi) this.QVd7WzeM).AAWjF6fH.poll();
                    this.AAWjF6fH = runnable;
                    if (runnable == null) {
                        ((gp59EoWi) this.QVd7WzeM).QVd7WzeM = 1;
                    }
                }
                if (!z2) {
                    return;
                }
            } finally {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable whjgU;
        iP4RzVyB ip4rzvyb;
        UI_nn0 nn0Var;
        UI_zs zsVar;
        int i = 24;
        WorkMgr_JfxwV jfxwV = null;
        switch (this.ADIKda) {
            case 0:
                y71 y71Var = (y71) this.QVd7WzeM;
                h2YQEP h2yqep = (h2YQEP) this.AAWjF6fH;
                if ((h2yqep instanceof f71) && (whjgU = ((f71) h2yqep).whjgU()) != null) {
                    y71Var.efpUr(whjgU);
                    return;
                }
                try {
                    y71Var.mo311rGxYDgGQl(PoseTrack_fr1.UhKhm3qDn(h2yqep));
                    return;
                } catch (ExecutionException e) {
                    y71Var.efpUr(e.getCause());
                    return;
                } catch (Throwable th) {
                    y71Var.efpUr(th);
                    return;
                }
            case 1:
                ((n3M2wu) this.QVd7WzeM).AAWjF6fH.ul9uLJUM((Bundle) this.AAWjF6fH);
                return;
            case 2:
                ((PoseTrack_fPHcPXCO) this.AAWjF6fH).JDp16((qjhlQy0) this.QVd7WzeM);
                return;
            case 3:
                ((ndJKljr9) this.AAWjF6fH).f6rOkeW(this.QVd7WzeM);
                return;
            case 4:
                try {
                    UgSSdblux();
                    return;
                } catch (Error e2) {
                    synchronized (((gp59EoWi) this.QVd7WzeM).AAWjF6fH) {
                        ((gp59EoWi) this.QVd7WzeM).QVd7WzeM = 1;
                        throw e2;
                    }
                }
            case 5:
                WorkMgr_QuMH90fp quMH90fp = ((WorkMgr_mpQR3S) this.QVd7WzeM).ADIKda.UgSSdblux;
                String str = (String) this.AAWjF6fH;
                synchronized (quMH90fp.QVd7WzeM) {
                    try {
                        WorkMgr_vCFGrxQ ezDzCv6 = quMH90fp.ezDzCv6(str);
                        if (ezDzCv6 != null) {
                            jfxwV = ezDzCv6.ETXmI;
                        }
                    } finally {
                    }
                }
                if (jfxwV == null || !jfxwV.whjgU()) {
                    return;
                }
                synchronized (((WorkMgr_mpQR3S) this.QVd7WzeM).QVd7WzeM) {
                    ((WorkMgr_mpQR3S) this.QVd7WzeM).LyrUgTu.put(Graphics_lc1.VqSO4Lt(jfxwV), jfxwV);
                    WorkMgr_mpQR3S mpqr3s = (WorkMgr_mpQR3S) this.QVd7WzeM;
                    ((WorkMgr_mpQR3S) this.QVd7WzeM).wZgCypW.put(Graphics_lc1.VqSO4Lt(jfxwV), AKjqNSzP.f6rOkeW(mpqr3s.K9OlLG, jfxwV, ((OfzvRP) mpqr3s.AAWjF6fH).whjgU, mpqr3s));
                }
                return;
            case 6:
                takxJWGp5 takxjwgp5 = (takxJWGp5) this.AAWjF6fH;
                try {
                    takxjwgp5.AAWjF6fH(((Worker) this.QVd7WzeM).getForegroundInfo());
                    return;
                } catch (Throwable th2) {
                    takxjwgp5.QVd7WzeM(th2);
                    return;
                }
            case 7:
                f6rOkeW();
                return;
            case 8:
                whjgU();
                return;
            case 9:
                iI3NQF0NA ii3nqf0na = (iI3NQF0NA) this.AAWjF6fH;
                p8QWNCTW p8qwnctw = (p8QWNCTW) this.QVd7WzeM;
                ii3nqf0na.f6rOkeW.f6rOkeW(p8qwnctw.QVd7WzeM, p8qwnctw.ETXmI, (String) p8qwnctw.AAWjF6fH);
                return;
            case 10:
                NmSZyOoG nmSZyOoG = (NmSZyOoG) this.AAWjF6fH;
                CoGiQC coGiQC = (CoGiQC) this.QVd7WzeM;
                l79ozV l79ozv = (l79ozV) coGiQC.AAWjF6fH;
                sm6AP4URp sm6ap4urp = (sm6AP4URp) ((lhwsVXj) coGiQC.LyrUgTu).qLct9R1Ik.get((tL4bkQ) coGiQC.QVd7WzeM);
                if (sm6ap4urp == null) {
                    return;
                }
                if (nmSZyOoG.AAWjF6fH != 0) {
                    sm6ap4urp.ETXmI(nmSZyOoG, null);
                    return;
                }
                coGiQC.ADIKda = true;
                if (l79ozv.QVd7WzeM()) {
                    if (!coGiQC.ADIKda || (ip4rzvyb = (iP4RzVyB) coGiQC.ETXmI) == null) {
                        return;
                    }
                    l79ozv.ETXmI(ip4rzvyb, (Set) coGiQC.yzolvGg);
                    return;
                }
                try {
                    l79ozv.ETXmI(null, l79ozv.whjgU());
                    return;
                } catch (SecurityException unused) {
                    l79ozv.ezDzCv6("Failed to get service from broker.");
                    sm6ap4urp.ETXmI(new NmSZyOoG(10, null, null), null);
                    return;
                }
            case 11:
                dzCorlQ5 dzcorlq5 = (dzCorlQ5) this.AAWjF6fH;
                try {
                    dzcorlq5.whjgU.SVzd8(as1.VqSO4Lt(dzcorlq5.f6rOkeW, (nc0) this.QVd7WzeM));
                    return;
                } catch (RemoteException unused2) {
                    s90.l844Z();
                    return;
                }
            case 12:
                Billing_rcvRrKq rcvrrkq = (Billing_rcvRrKq) this.AAWjF6fH;
                QnsCEK qnsCEK = (QnsCEK) this.QVd7WzeM;
                BemFWjc bemFWjc = Billing_l20.QVd7WzeM;
                rcvrrkq.rj2oTU(24, 9, bemFWjc);
                rk rkVar = km.AAWjF6fH;
                qnsCEK.f6rOkeW(bemFWjc, mr.yzolvGg);
                return;
            case 13:
                ezDzCv6();
                return;
            case 14:
                ul9uLJUM();
                return;
            case 15:
                Billing_rcvRrKq rcvrrkq2 = (Billing_rcvRrKq) this.AAWjF6fH;
                BemFWjc bemFWjc2 = (BemFWjc) this.QVd7WzeM;
                BillingSubscriptionManager zrEd35 = (BillingSubscriptionManager) rcvrrkq2.UgSSdblux.ul9uLJUM;
                NcFkgVSma ncFkgVSma = rcvrrkq2.UgSSdblux;
                if (zrEd35 != null) {
                    ((BillingSubscriptionManager) ncFkgVSma.ul9uLJUM).getClass();
                    BillingSubscriptionManager.ul9uLJUM(bemFWjc2, null);
                    return;
                } else {
                    int i2 = Billing_xl.f6rOkeW;
                    Log.isLoggable("BillingClient", 5);
                    return;
                }
            case 16:
                x xVar = (x) this.AAWjF6fH;
                jq jqVar = (jq) this.QVd7WzeM;
                h32 h32Var = h32.YjE2wtb2;
                m2 m2Var = h32Var.wZgCypW;
                Context context = xVar.f6rOkeW;
                if (m2Var.whjgU(context, xVar.ul9uLJUM, xVar.l844Z)) {
                    jqVar.execute(new yUAlgnD(xVar, 4));
                    return;
                } else {
                    h32Var.wZgCypW.ezDzCv6(context, xVar.ul9uLJUM, xVar.l844Z);
                    return;
                }
            case 17:
                try {
                    ((g0) this.QVd7WzeM).AAWjF6fH.put((q0) this.AAWjF6fH);
                    return;
                } catch (InterruptedException unused3) {
                    Thread.currentThread().interrupt();
                    return;
                }
            case 18:
                Future future = (Future) this.AAWjF6fH;
                if (future.isDone() || future.isCancelled()) {
                    return;
                }
                Runnable runnable = (Runnable) this.QVd7WzeM;
                future.cancel(true);
                int i3 = Billing_xl.f6rOkeW;
                Log.isLoggable("BillingClient", 5);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                ((EAVuhBs) ((f8) this.AAWjF6fH).ezDzCv6).whjgU.evaluateJavascript((String) this.QVd7WzeM, null);
                return;
            case 20:
                sg sgVar = (sg) this.AAWjF6fH;
                p7 p7Var = (p7) this.QVd7WzeM;
                AtomicReference atomicReference = sgVar.ul9uLJUM;
                Objects.requireNonNull(atomicReference);
                p7Var.whjgU(new UI_uv0(26, atomicReference), new Graphics_eUIIUBuip(i));
                return;
            case 21:
                EAVuhBs eAVuhBs = (EAVuhBs) this.AAWjF6fH;
                String str2 = (String) this.QVd7WzeM;
                WebView webView = eAVuhBs.whjgU;
                Context context2 = eAVuhBs.f6rOkeW;
                Uri parse = Uri.parse(str2);
                try {
                    parse = (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.zNSx0E)).booleanValue() || (nn0Var = eAVuhBs.ul9uLJUM) == null) ? eAVuhBs.ezDzCv6.whjgU(parse, context2, webView, null) : nn0Var.f6rOkeW(parse, context2, webView, null);
                } catch (d6 e3) {
                    int i4 = s90.whjgU;
                    s90.AAWjF6fH(3);
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("TaggingLibraryJsInterface.recordClick", e3);
                }
                eAVuhBs.ADIKda.whjgU(parse.toString(), null, null, null);
                return;
            case 22:
                if (((fa) this.AAWjF6fH).isCancelled()) {
                    ((Future) this.QVd7WzeM).cancel(true);
                    return;
                }
                return;
            case 23:
                l844Z();
                return;
            case 24:
                Ads_wa1 wa1Var = h32.YjE2wtb2.whjgU;
                Ads_wa1.pCMOplmOO(((zzbyy) this.QVd7WzeM).f6rOkeW, (AdOverlayInfoParcel) this.AAWjF6fH, true, null);
                return;
            case 25:
                ((Net_w32) this.AAWjF6fH).f6rOkeW((String) this.QVd7WzeM, null);
                return;
            case 26:
                pq pqVar = (pq) this.QVd7WzeM;
                try {
                    pqVar.f6rOkeW(Ads_Pa5mfgl5.f6rOkeW((Context) this.AAWjF6fH));
                    return;
                } catch (IklB8t | IOException | IllegalStateException e4) {
                    pqVar.whjgU(e4);
                    s90.l844Z();
                    return;
                }
            case 27:
                Context context3 = (Context) this.AAWjF6fH;
                p60 p60Var = (p60) this.QVd7WzeM;
                EffectDef_lr.f6rOkeW = (AudioManager) context3.getSystemService("audio");
                p60Var.f6rOkeW();
                return;
            case 28:
                UI_pr prVar = (UI_pr) this.AAWjF6fH;
                String str3 = (String) this.QVd7WzeM;
                Graphics_cr crVar = prVar.wZgCypW;
                if (crVar != null) {
                    crVar.ezDzCv6("error", "what", "ExoPlayerAdapter error", "extra", str3);
                    return;
                }
                return;
            default:
                UI_kt ktVar = new UI_kt(0, (UI_lt) this.AAWjF6fH);
                UI_ke0 ke0Var = (UI_ke0) this.QVd7WzeM;
                synchronized (ke0Var) {
                    UI_ur0 ur0Var = ke0Var.UgSSdblux;
                    if (ur0Var != null && (zsVar = ke0Var.ul9uLJUM) != null) {
                        h32.YjE2wtb2.kYyJL6z.getClass();
                        UI_ap.VqSO4Lt(new UI_qs(ur0Var, 16, ktVar));
                        ke0Var.UgSSdblux = null;
                        zsVar.tbvUv(null);
                    }
                }
                return;
        }
    }

    public String toString() {
        int i = this.ADIKda;
        Object obj = this.QVd7WzeM;
        switch (i) {
            case 0:
                UI_SfPYoFu sfPYoFu = new UI_SfPYoFu(Ads_z71.class.getSimpleName(), 20);
                v01 v01Var = new v01(27, false);
                ((v01) sfPYoFu.ETXmI).QVd7WzeM = v01Var;
                sfPYoFu.ETXmI = v01Var;
                v01Var.AAWjF6fH = (y71) obj;
                return sfPYoFu.toString();
            case 4:
                Runnable runnable = (Runnable) this.AAWjF6fH;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i2 = ((gp59EoWi) obj).QVd7WzeM;
                sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ Ads_z71(Object obj, Object obj2, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = obj2;
    }

    public /* synthetic */ Ads_z71(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    public Ads_z71(gp59EoWi gp59eowi) {
        this.ADIKda = 4;
        this.QVd7WzeM = gp59eowi;
    }
}
