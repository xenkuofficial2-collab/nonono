package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ox implements x8, r10, d12, q10 {
    public final lx AAWjF6fH;
    public final kx ADIKda;
    public final ij ETXmI;
    public final W5H5um5N LyrUgTu;
    public final Executor yzolvGg;
    public final HashSet QVd7WzeM = new HashSet();
    public final AtomicBoolean wZgCypW = new AtomicBoolean(false);
    public final nx K9OlLG = new nx();
    public boolean VqSO4Lt = false;
    public WeakReference qLct9R1Ik = new WeakReference(this);

    public ox(hj hjVar, lx lxVar, Executor executor, kx kxVar, W5H5um5N w5H5um5N) {
        this.ADIKda = kxVar;
        hjVar.f6rOkeW();
        this.ETXmI = new ij(0, hjVar.whjgU);
        this.AAWjF6fH = lxVar;
        this.yzolvGg = executor;
        this.LyrUgTu = w5H5um5N;
    }

    @Override // defpackage.d12
    public final void HFMOOd6dn() {
    }

    @Override // defpackage.r10
    public final synchronized void JDp16(Context context) {
        this.K9OlLG.whjgU = true;
        QVd7WzeM();
    }

    @Override // defpackage.d12
    public final void LJVHr() {
    }

    public final synchronized void QVd7WzeM() {
        try {
            if (this.qLct9R1Ik.get() == null) {
                synchronized (this) {
                    whjgU();
                    this.VqSO4Lt = true;
                }
                return;
            }
            if (this.VqSO4Lt || !this.wZgCypW.get()) {
                return;
            }
            try {
                nx nxVar = this.K9OlLG;
                this.LyrUgTu.getClass();
                nxVar.ezDzCv6 = SystemClock.elapsedRealtime();
                JSONObject rGxYDgGQl = this.AAWjF6fH.rGxYDgGQl(nxVar);
                Iterator it = this.QVd7WzeM.iterator();
                while (true) {
                    int i = 3;
                    if (!it.hasNext()) {
                        ij ijVar = this.ETXmI;
                        ijVar.getClass();
                        c5 c5Var = new c5(ijVar, 2, rGxYDgGQl);
                        h2YQEP h2yqep = ijVar.whjgU;
                        jq jqVar = kq.pCMOplmOO;
                        g71 nxY6Wnl = PoseTrack_fr1.nxY6Wnl(h2yqep, c5Var, jqVar);
                        nxY6Wnl.l844Z(new Ads_z71(nxY6Wnl, 0, new fa1("ActiveViewListener.callActiveViewJs", 3)), jqVar);
                        return;
                    }
                    this.yzolvGg.execute(new UI_ut(rGxYDgGQl, i, (UI_zs) it.next()));
                }
            } catch (Exception unused) {
                s90.whjgU();
                return;
            }
        } catch (Throwable th) {
            throw th;
        }
        throw th;
    }

    @Override // defpackage.r10
    public final synchronized void UgSSdblux(Context context) {
        this.K9OlLG.ul9uLJUM = "u";
        QVd7WzeM();
        whjgU();
        this.VqSO4Lt = true;
    }

    @Override // defpackage.d12
    public final void WAs82OgJ() {
    }

    @Override // defpackage.d12
    public final void ZcicS() {
    }

    @Override // defpackage.d12
    public final void i7GiwZz() {
    }

    @Override // defpackage.q10
    public final synchronized void mGCpGuKJ() {
        int i = 1;
        if (this.wZgCypW.compareAndSet(false, true)) {
            kx kxVar = this.ADIKda;
            hj hjVar = kxVar.whjgU;
            jx jxVar = kxVar.l844Z;
            hjVar.f6rOkeW();
            h2YQEP h2yqep = hjVar.whjgU;
            c5 c5Var = new c5("/updateActiveView", i, jxVar);
            jq jqVar = kq.pCMOplmOO;
            hjVar.whjgU = PoseTrack_fr1.nxY6Wnl(h2yqep, c5Var, jqVar);
            jx jxVar2 = kxVar.UgSSdblux;
            hjVar.f6rOkeW();
            hjVar.whjgU = PoseTrack_fr1.nxY6Wnl(hjVar.whjgU, new c5("/untrackActiveViewUnit", i, jxVar2), jqVar);
            kxVar.ul9uLJUM = this;
            QVd7WzeM();
        }
    }

    @Override // defpackage.d12
    public final void nEZWLFa(int i) {
    }

    @Override // defpackage.d12
    public final void njk9p() {
    }

    @Override // defpackage.d12
    public final synchronized void ofb4fG() {
        this.K9OlLG.whjgU = false;
        QVd7WzeM();
    }

    @Override // defpackage.d12
    public final void oi1me3gJ() {
    }

    @Override // defpackage.d12
    public final synchronized void owLafKR() {
        this.K9OlLG.whjgU = true;
        QVd7WzeM();
    }

    @Override // defpackage.d12
    public final void ubMtR() {
    }

    @Override // defpackage.r10
    public final synchronized void ul9uLJUM(Context context) {
        this.K9OlLG.whjgU = false;
        QVd7WzeM();
    }

    public final void whjgU() {
        Iterator it = this.QVd7WzeM.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String str = "/untrackActiveViewUnit";
            String str2 = "/updateActiveView";
            kx kxVar = this.ADIKda;
            if (!hasNext) {
                hj hjVar = kxVar.whjgU;
                jx jxVar = kxVar.l844Z;
                h2YQEP h2yqep = hjVar.whjgU;
                int i = 1;
                qRkRQ qrkrq = new qRkRQ(str2, i, jxVar);
                jq jqVar = kq.pCMOplmOO;
                h71 vnhhF08tq = PoseTrack_fr1.vnhhF08tq(h2yqep, qrkrq, jqVar);
                hjVar.whjgU = vnhhF08tq;
                hjVar.whjgU = PoseTrack_fr1.vnhhF08tq(vnhhF08tq, new qRkRQ(str, i, kxVar.UgSSdblux), jqVar);
                return;
            }
            UI_zs zsVar = (UI_zs) it.next();
            zsVar.Nz1TwXGk("/updateActiveView", kxVar.l844Z);
            zsVar.Nz1TwXGk("/untrackActiveViewUnit", kxVar.UgSSdblux);
        }
    }

    @Override // defpackage.x8
    public final synchronized void xBmcM(w8 w8Var) {
        nx nxVar = this.K9OlLG;
        nxVar.f6rOkeW = w8Var.AAWjF6fH;
        nxVar.l844Z = w8Var;
        QVd7WzeM();
    }
}
