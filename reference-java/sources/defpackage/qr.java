package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import java.Ads_io.InputStream;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class qr implements th1 {
    public final Net_dn1 AAWjF6fH;
    public final Context ADIKda;
    public final int ETXmI;
    public Uri K9OlLG;
    public InputStream LyrUgTu;
    public final String QVd7WzeM;
    public volatile da VqSO4Lt;
    public ek1 rGxYDgGQl;
    public boolean wZgCypW;
    public final boolean yzolvGg;
    public boolean qLct9R1Ik = false;
    public boolean rj2oTU = false;

    public qr(Context context, Net_dn1 dn1Var, String str, int i) {
        this.ADIKda = context;
        this.AAWjF6fH = dn1Var;
        this.QVd7WzeM = str;
        this.ETXmI = i;
        new AtomicLong(-1L);
        this.yzolvGg = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue();
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        if (this.wZgCypW) {
            InputStream inputStream = this.LyrUgTu;
            return inputStream != null ? inputStream.read(bArr, i, i2) : this.AAWjF6fH.ADIKda(bArr, i, i2);
        }
        Analytics_hLre3N.ETXmI("Attempt to read closed CacheDataSource.");
        return 0;
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        if (!this.wZgCypW) {
            Analytics_hLre3N.ETXmI("Attempt to close an already closed CacheDataSource.");
            return;
        }
        this.wZgCypW = false;
        this.K9OlLG = null;
        InputStream inputStream = this.LyrUgTu;
        if (inputStream == null) {
            this.AAWjF6fH.mo307ETXmI();
        } else {
            EffectDef_vg0.v1apS(inputStream);
            this.LyrUgTu = null;
        }
    }

    @Override // defpackage.th1
    public final void LyrUgTu(es1 es1Var) {
    }

    @Override // defpackage.th1
    public final Uri UgSSdblux() {
        return this.K9OlLG;
    }

    public final boolean f6rOkeW() {
        if (!this.yzolvGg) {
            return false;
        }
        qc qcVar = PoseTrack_tc.ShIIXdx;
        g5 g5Var = g5.l844Z;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() || this.qLct9R1Ik) {
            return ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.M5jUNF)).booleanValue() && !this.rj2oTU;
        }
        return true;
    }

    @Override // defpackage.th1
    public final long ul9uLJUM(ek1 ek1Var) {
        Long l;
        if (this.wZgCypW) {
            Analytics_hLre3N.ETXmI("Attempt to open an already open CacheDataSource.");
            return 0L;
        }
        this.wZgCypW = true;
        Uri uri = ek1Var.f6rOkeW;
        this.K9OlLG = uri;
        this.rGxYDgGQl = ek1Var;
        this.VqSO4Lt = da.f6rOkeW(uri);
        qc qcVar = PoseTrack_tc.q5U0l;
        g5 g5Var = g5.l844Z;
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        da daVar = this.VqSO4Lt;
        z9 z9Var = null;
        if (!booleanValue) {
            if (daVar != null) {
                this.VqSO4Lt.K9OlLG = ek1Var.ezDzCv6;
                this.VqSO4Lt.VqSO4Lt = this.QVd7WzeM;
                this.VqSO4Lt.qLct9R1Ik = this.ETXmI;
                z9Var = h32.YjE2wtb2.AAWjF6fH.K9OlLG(this.VqSO4Lt);
            }
            if (z9Var != null && z9Var.f6rOkeW()) {
                this.qLct9R1Ik = z9Var.ul9uLJUM();
                this.rj2oTU = z9Var.ezDzCv6();
                if (!f6rOkeW()) {
                    this.LyrUgTu = z9Var.whjgU();
                    return -1L;
                }
            }
        } else if (daVar != null) {
            this.VqSO4Lt.K9OlLG = ek1Var.ezDzCv6;
            this.VqSO4Lt.VqSO4Lt = this.QVd7WzeM;
            this.VqSO4Lt.qLct9R1Ik = this.ETXmI;
            if (this.VqSO4Lt.wZgCypW) {
                l = (Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ni3GddxR9);
            } else {
                l = (Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.DPdYBU);
            }
            long longValue = l.longValue();
            h32.YjE2wtb2.QVd7WzeM.getClass();
            SystemClock.elapsedRealtime();
            fa wG8XtF = Graphics_gYOzq72AO.wG8XtF(this.ADIKda, this.VqSO4Lt);
            try {
                try {
                    ha haVar = (ha) wG8XtF.ADIKda.get(longValue, TimeUnit.MILLISECONDS);
                    haVar.getClass();
                    this.qLct9R1Ik = haVar.ezDzCv6;
                    this.rj2oTU = haVar.l844Z;
                    if (!f6rOkeW()) {
                        this.LyrUgTu = haVar.f6rOkeW;
                    }
                } catch (InterruptedException unused) {
                    wG8XtF.cancel(false);
                    Thread.currentThread().interrupt();
                } catch (ExecutionException | TimeoutException unused2) {
                    wG8XtF.cancel(false);
                }
            } catch (Throwable unused3) {
            }
            h32.YjE2wtb2.QVd7WzeM.getClass();
            SystemClock.elapsedRealtime();
            throw null;
        }
        if (this.VqSO4Lt != null) {
            Map map = ek1Var.whjgU;
            long j = ek1Var.ezDzCv6;
            long j2 = ek1Var.ul9uLJUM;
            int i = ek1Var.l844Z;
            Uri parse = Uri.parse(this.VqSO4Lt.ADIKda);
            PoseTrack_ATPsxy9L.tGbU5au(parse, "The uri must be set.");
            this.rGxYDgGQl = new ek1(parse, map, j, j2, i);
        }
        return this.AAWjF6fH.ul9uLJUM(this.rGxYDgGQl);
    }
}
