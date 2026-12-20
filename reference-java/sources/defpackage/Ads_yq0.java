package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.ClientApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

/* loaded from: classes2.dex */
public final class Ads_yq0 {
    public final Queue AAWjF6fH;
    public final on ADIKda;
    public final String ETXmI;
    public final AtomicBoolean HFMOOd6dn;
    public final AtomicBoolean K9OlLG;
    public final ScheduledExecutorService LyrUgTu;
    public final zq0 QVd7WzeM;
    public final vq0 UgSSdblux;
    public UI_c30 VqSO4Lt;
    public final int ezDzCv6;
    public final ClientApi f6rOkeW;
    public final AtomicReference l844Z;
    public final el pCMOplmOO;
    public final W5H5um5N qLct9R1Ik;
    public final /* synthetic */ int rGxYDgGQl;
    public final fr0 rj2oTU;
    public final UI_un0 ul9uLJUM;
    public final so0 wZgCypW;
    public final Context whjgU;
    public final AtomicBoolean yzolvGg;

    public Ads_yq0(String str, ClientApi clientApi, Context context, int i, UI_un0 un0Var, oo0 oo0Var, ScheduledExecutorService scheduledExecutorService, so0 so0Var, zq0 zq0Var, W5H5um5N w5H5um5N, vq0 vq0Var) {
        this.ETXmI = str;
        this.f6rOkeW = clientApi;
        this.whjgU = context;
        this.ezDzCv6 = i;
        this.ul9uLJUM = un0Var;
        AtomicReference atomicReference = new AtomicReference(oo0Var);
        this.l844Z = atomicReference;
        this.AAWjF6fH = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WfEYtijf)).booleanValue() ? new lr0() : new PriorityQueue(Math.max(1, oo0Var.ETXmI), fLotV250.u7AVZt5);
        this.HFMOOd6dn = new AtomicBoolean(true);
        this.yzolvGg = new AtomicBoolean(false);
        this.LyrUgTu = scheduledExecutorService;
        this.wZgCypW = so0Var;
        this.QVd7WzeM = zq0Var;
        this.K9OlLG = new AtomicBoolean(true);
        this.qLct9R1Ik = w5H5um5N;
        Net_M1A8Hm7 m1A8Hm7 = new Net_M1A8Hm7(oo0Var.ADIKda, 18, PIWWIs.f6rOkeW(((oo0) atomicReference.get()).AAWjF6fH));
        m1A8Hm7.ETXmI = str;
        this.rj2oTU = new fr0(m1A8Hm7);
        this.UgSSdblux = vq0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x001b, code lost:
    
        r2 = defpackage.s90.whjgU;
        defpackage.s90.AAWjF6fH(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0028, code lost:
    
        r2 = defpackage.s90.whjgU;
        defpackage.s90.AAWjF6fH(3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
    
        r2 = defpackage.s90.whjgU;
        defpackage.s90.AAWjF6fH(3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final l80 AAWjF6fH(Object obj) {
        switch (this.rGxYDgGQl) {
        }
        return null;
    }

    public final long ADIKda() {
        switch (this.rGxYDgGQl) {
            case 0:
                return ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.VIhQS3)).longValue();
            case 1:
                return ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.ABtCvv)).longValue();
            default:
                return ((Long) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.A05T2PMh)).longValue();
        }
    }

    public final boolean ETXmI() {
        boolean isEmpty;
        qc qcVar = PoseTrack_tc.nxY6Wnl;
        g5 g5Var = g5.l844Z;
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
            this.QVd7WzeM.f6rOkeW();
        }
        if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.j8bBm6Bc)).booleanValue() && this.UgSSdblux == null) {
            v1apS();
        } else {
            l844Z();
        }
        Queue queue = this.AAWjF6fH;
        synchronized (queue) {
            isEmpty = queue.isEmpty();
        }
        return !isEmpty;
    }

    public final String HFMOOd6dn() {
        return true != "none".equals(this.ETXmI) ? "2" : "1";
    }

    public final void K9OlLG(int i) {
        GLRender_Nah0nt.yzolvGg(i >= 5);
        zq0 zq0Var = this.QVd7WzeM;
        synchronized (zq0Var) {
            GLRender_Nah0nt.yzolvGg(i > 0);
            zq0Var.ul9uLJUM = i;
        }
    }

    public final void LjzdkTaiR() {
        y61 pCMOplmOO;
        Activity yzolvGg = h32.YjE2wtb2.HFMOOd6dn.yzolvGg();
        if (yzolvGg == null) {
            String valueOf = String.valueOf(((oo0) this.l844Z.get()).ADIKda);
            int i = s90.whjgU;
            s90.HFMOOd6dn("Empty activity context at preloading: ".concat(valueOf));
            pCMOplmOO = pCMOplmOO(this.whjgU);
        } else {
            pCMOplmOO = pCMOplmOO(yzolvGg);
        }
        pCMOplmOO.l844Z(new Ads_z71(pCMOplmOO, 0, new l10(11, this)), this.LyrUgTu);
    }

    public final void LyrUgTu() {
        this.HFMOOd6dn.set(true);
        this.K9OlLG.set(true);
        vq0 vq0Var = this.UgSSdblux;
        if (vq0Var != null) {
            vq0Var.ul9uLJUM(this, 0);
        } else {
            this.LyrUgTu.submit(new hr0(this));
        }
    }

    public final boolean O6GpiiET() {
        long currentTimeMillis;
        long j;
        if (!this.HFMOOd6dn.get() || this.yzolvGg.get() || rGxYDgGQl() >= rj2oTU()) {
            return false;
        }
        zq0 zq0Var = this.QVd7WzeM;
        synchronized (zq0Var) {
            zq0Var.UgSSdblux.getClass();
            currentTimeMillis = System.currentTimeMillis();
            j = zq0Var.l844Z;
        }
        return currentTimeMillis >= j && !zq0Var.ul9uLJUM();
    }

    public final void QVd7WzeM() {
        AtomicBoolean atomicBoolean = this.yzolvGg;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!this.HFMOOd6dn.get() || rGxYDgGQl() >= ((oo0) this.l844Z.get()).ETXmI) {
                atomicBoolean.set(false);
            } else {
                this.LyrUgTu.submit(new hr0(this, 5));
            }
        }
    }

    public final void UgSSdblux() {
        if (this.K9OlLG.get()) {
            UI_d22.ETXmI.post(new hr0(this, 1));
        }
        this.LyrUgTu.execute(new hr0(this, 2));
    }

    public final PIWWIs VqSO4Lt() {
        return PIWWIs.f6rOkeW(((oo0) this.l844Z.get()).AAWjF6fH);
    }

    public final void ezDzCv6(Ads_q90 q90Var) {
        if (this.K9OlLG.get()) {
            UI_d22.ETXmI.post(new UI_ut(this, q90Var));
        }
        this.yzolvGg.set(false);
        int i = q90Var.ADIKda;
        if (i != 1 && i != 8 && i != 10 && i != 11) {
            ul9uLJUM(true);
            return;
        }
        AtomicReference atomicReference = this.l844Z;
        int i2 = ((oo0) atomicReference.get()).AAWjF6fH;
        String str = ((oo0) atomicReference.get()).ADIKda;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + String.valueOf(i2).length() + 26 + 61);
        sb.append("Preloading ");
        sb.append(i2);
        sb.append(", for adUnitId:");
        sb.append(str);
        sb.append(", Ad load failed. Stop preloading due to non-retriable error:");
        String sb2 = sb.toString();
        int i3 = s90.whjgU;
        s90.UgSSdblux(sb2);
        this.HFMOOd6dn.set(false);
        vq0 vq0Var = this.UgSSdblux;
        if (vq0Var != null) {
            vq0Var.f6rOkeW(this);
        }
        String str2 = ((oo0) atomicReference.get()).ADIKda;
        PIWWIs VqSO4Lt = VqSO4Lt();
        UI_c30 c30Var = this.VqSO4Lt;
        this.qLct9R1Ik.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        int rj2oTU = rj2oTU();
        int rGxYDgGQl = rGxYDgGQl();
        String HFMOOd6dn = HFMOOd6dn();
        Analytics_xm f6rOkeW = ((da0) c30Var.AAWjF6fH).f6rOkeW();
        f6rOkeW.kYyJL6z("action", "pftla");
        f6rOkeW.kYyJL6z("pftlat_ts", Long.toString(currentTimeMillis));
        f6rOkeW.kYyJL6z("pftlaec", Integer.toString(q90Var.ADIKda));
        f6rOkeW.kYyJL6z("ad_format", VqSO4Lt == null ? "unknown" : VqSO4Lt.name().toLowerCase(Locale.ENGLISH));
        f6rOkeW.kYyJL6z("max_ads", Integer.toString(rj2oTU));
        f6rOkeW.kYyJL6z("cache_size", Integer.toString(rGxYDgGQl));
        f6rOkeW.kYyJL6z("ad_unit_id", str2);
        f6rOkeW.kYyJL6z("pid", this.ETXmI);
        f6rOkeW.kYyJL6z("pv", HFMOOd6dn);
        f6rOkeW.nccOKIk2y();
    }

    public final void f6rOkeW(final int i) {
        int size;
        vq0 vq0Var;
        boolean Ads_z = true;
        int i2 = 0;
        GLRender_Nah0nt.yzolvGg(i > 0);
        oo0 oo0Var = (oo0) this.l844Z.getAndUpdate(new UnaryOperator() { // from class: jr0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                oo0 oo0Var2 = (oo0) obj;
                int i3 = i;
                if (i3 <= 0) {
                    i3 = oo0Var2.ETXmI;
                }
                sw1 sw1Var = oo0Var2.QVd7WzeM;
                int i4 = oo0Var2.AAWjF6fH;
                return new oo0(oo0Var2.ADIKda, i4, sw1Var, i3, oo0Var2.yzolvGg);
            }
        });
        PIWWIs f6rOkeW = PIWWIs.f6rOkeW(oo0Var.AAWjF6fH);
        int i3 = oo0Var.ETXmI;
        Queue queue = this.AAWjF6fH;
        synchronized (queue) {
            try {
                size = queue.size();
                if (queue.size() > i) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.wG8XtF)).booleanValue()) {
                        ArrayList arrayList = new ArrayList();
                        while (i2 < i) {
                            gr0 gr0Var = (gr0) queue.poll();
                            if (gr0Var != null) {
                                arrayList.add(gr0Var);
                            }
                            i2++;
                        }
                        queue.clear();
                        queue.addAll(arrayList);
                        i2 = arrayList.size();
                    }
                }
                Ads_z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Ads_z && size > i2 && (vq0Var = this.UgSSdblux) != null) {
            int i4 = size - i2;
            if (i2 == 0) {
                i4--;
            }
            vq0Var.ul9uLJUM(this, i4);
        }
        UI_c30 c30Var = this.VqSO4Lt;
        if (c30Var == null || f6rOkeW == null) {
            return;
        }
        this.qLct9R1Ik.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        String str = ((oo0) this.l844Z.get()).ADIKda;
        Analytics_xm f6rOkeW2 = ((da0) c30Var.AAWjF6fH).f6rOkeW();
        f6rOkeW2.kYyJL6z("action", "cache_resize");
        f6rOkeW2.kYyJL6z("cs_ts", Long.toString(currentTimeMillis));
        f6rOkeW2.kYyJL6z("orig_ma", Integer.toString(i3));
        f6rOkeW2.kYyJL6z("max_ads", Integer.toString(i));
        f6rOkeW2.kYyJL6z("ad_format", f6rOkeW.name().toLowerCase(Locale.ENGLISH));
        f6rOkeW2.kYyJL6z("ad_unit_id", str);
        f6rOkeW2.kYyJL6z("pid", null);
        f6rOkeW2.kYyJL6z("pv", "1");
        f6rOkeW2.nccOKIk2y();
    }

    public final void l844Z() {
        boolean Ads_z;
        int i;
        int i2;
        Queue queue = this.AAWjF6fH;
        synchronized (queue) {
            try {
                Iterator it = queue.iterator();
                Ads_z = false;
                i = 0;
                while (true) {
                    boolean z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    gr0 gr0Var = (gr0) it.next();
                    long j = gr0Var.whjgU;
                    long j2 = gr0Var.ul9uLJUM;
                    gr0Var.ezDzCv6.getClass();
                    if (System.currentTimeMillis() < j + j2) {
                        z2 = false;
                    }
                    if (z2) {
                        it.remove();
                        i++;
                    }
                }
                if (i > 0 && queue.isEmpty()) {
                    Ads_z = true;
                }
                i2 = (i <= 0 || !queue.isEmpty()) ? i : i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        vq0 vq0Var = this.UgSSdblux;
        if (vq0Var != null && i > 0) {
            vq0Var.ul9uLJUM(this, i2);
        }
        if (Ads_z) {
            UgSSdblux();
        }
    }

    public final y61 pCMOplmOO(Context context) {
        int i = this.rGxYDgGQl;
        boolean Ads_z = false;
        int i2 = 26;
        UI_un0 un0Var = this.ul9uLJUM;
        AtomicReference atomicReference = this.l844Z;
        switch (i) {
            case 0:
                pj pjVar = (pj) ((AtomicReference) un0Var.ETXmI).get();
                if (pjVar == null) {
                    break;
                } else {
                    tl0 tl0Var = (tl0) this.f6rOkeW.qKXwb9(new Pb4JcqXq(context), c12.whjgU(), ((oo0) atomicReference.get()).ADIKda, pjVar, this.ezDzCv6);
                    if (tl0Var == null) {
                        break;
                    } else {
                        l81 l81Var = new l81();
                        try {
                            whjgU(((oo0) atomicReference.get()).QVd7WzeM);
                            vq0 vq0Var = this.UgSSdblux;
                            if (vq0Var != null) {
                                qc qcVar = PoseTrack_tc.Je7HgT;
                                g5 g5Var = g5.l844Z;
                                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                                    tl0Var.LyrUgTu.K9OlLG.set(new ar0(vq0Var, this.LyrUgTu, ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.CaRhJh1)).longValue(), this));
                                }
                            }
                            oo0 oo0Var = (oo0) atomicReference.get();
                            Analytics_xm xmVar = new Analytics_xm(this, l81Var, Ads_z, i2);
                            String str = oo0Var.ADIKda;
                            Ads_p9 p9Var = new Ads_p9();
                            p9Var.QVd7WzeM = xmVar;
                            p9Var.AAWjF6fH = str;
                            tl0Var.pKfbhz1(p9Var);
                            tl0Var.NrZbcH(((oo0) atomicReference.get()).QVd7WzeM);
                            break;
                        } catch (RemoteException unused) {
                            s90.AAWjF6fH(5);
                            return PoseTrack_fr1.j8bBm6Bc(new wq0());
                        }
                    }
                }
            case 1:
                pj pjVar2 = (pj) ((AtomicReference) un0Var.ETXmI).get();
                if (pjVar2 == null) {
                    break;
                } else {
                    kh0 kh0Var = (kh0) this.f6rOkeW.hlInMcT9v(new Pb4JcqXq(context), new c12(), ((oo0) atomicReference.get()).ADIKda, pjVar2, this.ezDzCv6);
                    if (kh0Var == null) {
                        break;
                    } else {
                        l81 l81Var2 = new l81();
                        try {
                            whjgU(((oo0) atomicReference.get()).QVd7WzeM);
                            vq0 vq0Var2 = this.UgSSdblux;
                            if (vq0Var2 != null) {
                                qc qcVar2 = PoseTrack_tc.Je7HgT;
                                g5 g5Var2 = g5.l844Z;
                                if (((Boolean) g5Var2.ezDzCv6.f6rOkeW(qcVar2)).booleanValue()) {
                                    kh0Var.LyrUgTu.VqSO4Lt.set(new ar0(vq0Var2, this.LyrUgTu, ((Long) g5Var2.ezDzCv6.f6rOkeW(PoseTrack_tc.vm8bbaTX)).longValue(), this));
                                }
                            }
                            sw1 sw1Var = ((oo0) atomicReference.get()).QVd7WzeM;
                            Analytics_xm xmVar2 = new Analytics_xm(this, l81Var2, Ads_z, i2);
                            String str2 = ((oo0) atomicReference.get()).ADIKda;
                            br0 br0Var = new br0();
                            br0Var.ADIKda = kh0Var;
                            br0Var.AAWjF6fH = xmVar2;
                            br0Var.QVd7WzeM = str2;
                            kh0Var.vw9q9qHLp(sw1Var, br0Var);
                            break;
                        } catch (RemoteException unused2) {
                            s90.AAWjF6fH(5);
                            return PoseTrack_fr1.j8bBm6Bc(new wq0());
                        }
                    }
                }
            default:
                pj pjVar3 = (pj) ((AtomicReference) un0Var.ETXmI).get();
                if (pjVar3 == null) {
                    break;
                } else {
                    wm0 wm0Var = (wm0) this.f6rOkeW.OpqCGLpaz(new Pb4JcqXq(context), ((oo0) atomicReference.get()).ADIKda, pjVar3, this.ezDzCv6);
                    if (wm0Var == null) {
                        break;
                    } else {
                        l81 l81Var3 = new l81();
                        try {
                            whjgU(((oo0) atomicReference.get()).QVd7WzeM);
                            vq0 vq0Var3 = this.UgSSdblux;
                            if (vq0Var3 != null) {
                                qc qcVar3 = PoseTrack_tc.Je7HgT;
                                g5 g5Var3 = g5.l844Z;
                                if (((Boolean) g5Var3.ezDzCv6.f6rOkeW(qcVar3)).booleanValue()) {
                                    wm0Var.QVd7WzeM.VqSO4Lt.set(new ar0(vq0Var3, this.LyrUgTu, ((Long) g5Var3.ezDzCv6.f6rOkeW(PoseTrack_tc.QsFrG)).longValue(), this));
                                }
                            }
                            sw1 sw1Var2 = ((oo0) atomicReference.get()).QVd7WzeM;
                            Analytics_xm xmVar3 = new Analytics_xm(this, l81Var3, Ads_z, i2);
                            String str3 = ((oo0) atomicReference.get()).ADIKda;
                            nr0 nr0Var = new nr0();
                            nr0Var.ADIKda = wm0Var;
                            nr0Var.AAWjF6fH = xmVar3;
                            nr0Var.QVd7WzeM = str3;
                            wm0Var.OJjKHmD(sw1Var2, nr0Var);
                            break;
                        } catch (RemoteException unused3) {
                            s90.HFMOOd6dn("Failed to load rewarded ad.");
                            return PoseTrack_fr1.j8bBm6Bc(new wq0());
                        }
                    }
                }
        }
        return PoseTrack_fr1.j8bBm6Bc(new wq0());
    }

    public final String qLct9R1Ik() {
        return ((oo0) this.l844Z.get()).ADIKda;
    }

    public final int rGxYDgGQl() {
        int size;
        Queue queue = this.AAWjF6fH;
        synchronized (queue) {
            size = queue.size();
        }
        return size;
    }

    public final int rj2oTU() {
        return ((oo0) this.l844Z.get()).ETXmI;
    }

    public final void ul9uLJUM(boolean Ads_z) {
        zq0 zq0Var = this.QVd7WzeM;
        vq0 vq0Var = this.UgSSdblux;
        if (vq0Var != null) {
            if (Ads_z) {
                zq0Var.ezDzCv6();
            }
            vq0Var.f6rOkeW(this);
        } else {
            if (zq0Var.ul9uLJUM()) {
                return;
            }
            if (Ads_z) {
                zq0Var.ezDzCv6();
            }
            this.LyrUgTu.schedule(new hr0(this), zq0Var.whjgU(), TimeUnit.MILLISECONDS);
        }
    }

    public final void v1apS() {
        l844Z();
        AtomicBoolean atomicBoolean = this.yzolvGg;
        if (atomicBoolean.compareAndSet(false, true)) {
            if (!this.HFMOOd6dn.get() || rGxYDgGQl() >= ((oo0) this.l844Z.get()).ETXmI) {
                atomicBoolean.set(false);
            } else {
                LjzdkTaiR();
            }
        }
    }

    public final String wZgCypW() {
        gr0 gr0Var;
        Queue queue = this.AAWjF6fH;
        synchronized (queue) {
            gr0Var = (gr0) queue.peek();
        }
        Object obj = gr0Var == null ? null : gr0Var.f6rOkeW;
        l80 AAWjF6fH = obj == null ? null : AAWjF6fH(obj);
        if (AAWjF6fH instanceof Ads_c10) {
            return ((Ads_c10) AAWjF6fH).ETXmI;
        }
        return null;
    }

    public final void whjgU(sw1 sw1Var) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.lfEweIeJ)).booleanValue()) {
            Bundle bundle = sw1Var.BeCsUfuE;
            bundle.putInt("plcs", rGxYDgGQl());
            bundle.putInt("plbs", rj2oTU());
            bundle.putString("plid", this.ETXmI);
        }
    }

    public final Object yzolvGg() {
        final gr0 gr0Var;
        final boolean Ads_z;
        final gr0 gr0Var2;
        vq0 vq0Var;
        final int rGxYDgGQl = rGxYDgGQl();
        Queue queue = this.AAWjF6fH;
        synchronized (queue) {
            try {
                gr0Var = (gr0) queue.poll();
                boolean z2 = false;
                if (gr0Var != null && queue.isEmpty()) {
                    z2 = true;
                }
                Ads_z = z2;
                gr0Var2 = (gr0Var == null || queue.isEmpty()) ? null : (gr0) queue.peek();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.nRQYckxJL)).booleanValue() && (vq0Var = this.UgSSdblux) != null) {
            vq0Var.whjgU(this);
        }
        this.qLct9R1Ik.getClass();
        final long currentTimeMillis = System.currentTimeMillis();
        final int rj2oTU = rj2oTU();
        final int rGxYDgGQl2 = rGxYDgGQl();
        this.LyrUgTu.submit(new Runnable() { // from class: ir0
            @Override // java.lang.Runnable
            public final void run() {
                gr0 gr0Var3;
                Ads_yq0 yq0Var = Ads_yq0.this;
                zq0 zq0Var = yq0Var.QVd7WzeM;
                qc qcVar = PoseTrack_tc.udFZ2CUi;
                g5 g5Var = g5.l844Z;
                Ads_sc scVar = g5Var.ezDzCv6;
                if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
                    if (!((Boolean) scVar.f6rOkeW(PoseTrack_tc.vnhhF08tq)).booleanValue()) {
                        zq0Var.f6rOkeW();
                    } else if (rGxYDgGQl == 1) {
                        zq0Var.f6rOkeW();
                    }
                }
                gr0 gr0Var4 = gr0Var;
                if (gr0Var4 != null && (gr0Var3 = gr0Var2) != null) {
                    PIWWIs f6rOkeW = PIWWIs.f6rOkeW(((oo0) yq0Var.l844Z.get()).AAWjF6fH);
                    l80 AAWjF6fH = yq0Var.AAWjF6fH(gr0Var4.f6rOkeW);
                    String str = !(AAWjF6fH instanceof Ads_c10) ? null : ((Ads_c10) AAWjF6fH).ETXmI;
                    if (f6rOkeW != null && str != null && gr0Var3.whjgU < gr0Var4.whjgU) {
                        yq0Var.VqSO4Lt.qLct9R1Ik("poll_ad", "psvroc_ts", currentTimeMillis, rj2oTU, rGxYDgGQl2, str, yq0Var.rj2oTU, yq0Var.HFMOOd6dn());
                    }
                }
                vq0 vq0Var2 = yq0Var.UgSSdblux;
                if (vq0Var2 == null) {
                    long ADIKda = yq0Var.ADIKda();
                    if (ADIKda < 0) {
                        ADIKda = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.EdgpIq)).longValue();
                    }
                    if (ADIKda > 0) {
                        yq0Var.LyrUgTu.schedule(new hr0(yq0Var), ADIKda, TimeUnit.MILLISECONDS);
                    } else {
                        yq0Var.v1apS();
                    }
                } else if (!((Boolean) scVar.f6rOkeW(PoseTrack_tc.nRQYckxJL)).booleanValue()) {
                    vq0Var2.whjgU(yq0Var);
                }
                if (Ads_z) {
                    yq0Var.UgSSdblux();
                }
            }
        });
        if (gr0Var == null) {
            return null;
        }
        return gr0Var.f6rOkeW;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_yq0(String str, ClientApi clientApi, Context context, int i, UI_un0 un0Var, oo0 oo0Var, on onVar, ScheduledExecutorService scheduledExecutorService, so0 so0Var, zq0 zq0Var, W5H5um5N w5H5um5N, vq0 vq0Var, int i2) {
        this(str, clientApi, context, i, un0Var, oo0Var, scheduledExecutorService, so0Var, zq0Var, w5H5um5N, vq0Var);
        this.rGxYDgGQl = i2;
        this.ADIKda = onVar;
    }

    /* JADX WARN: 'this' call moved to the top Ads_of the method (can break code semantics) */
    public Ads_yq0(ClientApi clientApi, Context context, int i, UI_un0 un0Var, oo0 oo0Var, el elVar, ScheduledExecutorService scheduledExecutorService, so0 so0Var, zq0 zq0Var, W5H5um5N w5H5um5N, int i2) {
        this("none", clientApi, context, i, un0Var, oo0Var, scheduledExecutorService, so0Var, zq0Var, w5H5um5N, (vq0) null);
        this.rGxYDgGQl = i2;
        this.pCMOplmOO = elVar;
    }
}
