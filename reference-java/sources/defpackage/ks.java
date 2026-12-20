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
public final class ks extends hc1 {
    public final String K9OlLG;
    public boolean LjzdkTaiR;
    public final th1 LyrUgTu;
    public Uri O6GpiiET;
    public final int VqSO4Lt;
    public final AtomicLong YjE2wtb2;
    public long efpUr;
    public boolean kYyJL6z;
    public boolean nccOKIk2y;
    public final boolean qLct9R1Ik;
    public boolean rGxYDgGQl;
    public InputStream rj2oTU;
    public boolean u7AVZt5;
    public volatile da v1apS;
    public h2YQEP wG8XtF;
    public final gUgBW1mY wZgCypW;
    public final Context yzolvGg;

    public ks(Context context, th1 th1Var, String str, int i, es1 es1Var, gUgBW1mY gugbw1my) {
        super(false);
        this.yzolvGg = context;
        this.LyrUgTu = th1Var;
        this.wZgCypW = gugbw1my;
        this.K9OlLG = str;
        this.VqSO4Lt = i;
        this.LjzdkTaiR = false;
        this.kYyJL6z = false;
        this.u7AVZt5 = false;
        this.nccOKIk2y = false;
        this.efpUr = 0L;
        this.YjE2wtb2 = new AtomicLong(-1L);
        this.wG8XtF = null;
        this.qLct9R1Ik = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue();
        LyrUgTu(es1Var);
    }

    @Override // defpackage.qs1
    public final int ADIKda(byte[] bArr, int i, int i2) {
        if (!this.rGxYDgGQl) {
            Analytics_hLre3N.ETXmI("Attempt to read closed GcacheDataSource.");
            return 0;
        }
        InputStream inputStream = this.rj2oTU;
        int read = inputStream != null ? inputStream.read(bArr, i, i2) : this.LyrUgTu.ADIKda(bArr, i, i2);
        if (this.qLct9R1Ik && this.rj2oTU == null) {
            return read;
        }
        ezDzCv6(read);
        return read;
    }

    @Override // defpackage.th1
    /* renamed from: ETXmI */
    public final void mo307ETXmI() {
        if (!this.rGxYDgGQl) {
            Analytics_hLre3N.ETXmI("Attempt to close an already closed GcacheDataSource.");
            return;
        }
        this.rGxYDgGQl = false;
        this.O6GpiiET = null;
        boolean Ads_z = (this.qLct9R1Ik && this.rj2oTU == null) ? false : true;
        InputStream inputStream = this.rj2oTU;
        if (inputStream != null) {
            EffectDef_vg0.v1apS(inputStream);
            this.rj2oTU = null;
        } else {
            this.LyrUgTu.mo307ETXmI();
        }
        if (Ads_z) {
            l844Z();
        }
    }

    public final boolean HFMOOd6dn() {
        if (!this.qLct9R1Ik) {
            return false;
        }
        qc qcVar = PoseTrack_tc.ShIIXdx;
        g5 g5Var = g5.l844Z;
        if (!((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue() || this.u7AVZt5) {
            return ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.M5jUNF)).booleanValue() && !this.nccOKIk2y;
        }
        return true;
    }

    @Override // defpackage.th1
    public final Uri UgSSdblux() {
        return this.O6GpiiET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0244  */
    /* JADX WARN: Type inference failed for: r2v20, types: [h32] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v35, types: [java.lang.String] */
    @Override // defpackage.th1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long ul9uLJUM(ek1 ek1Var) {
        z9 z9Var;
        boolean Ads_z;
        long j;
        boolean z2;
        boolean z3;
        long elapsedRealtime;
        StringBuilder sb;
        String str;
        ha haVar;
        ek1 ek1Var2 = ek1Var;
        if (this.rGxYDgGQl) {
            Analytics_hLre3N.ETXmI("Attempt to open an already open GcacheDataSource.");
            return 0L;
        }
        boolean Ads_z4 = true;
        this.rGxYDgGQl = true;
        Uri uri = ek1Var2.f6rOkeW;
        this.O6GpiiET = uri;
        boolean z5 = this.qLct9R1Ik;
        if (!z5) {
            whjgU(ek1Var);
        }
        this.v1apS = da.f6rOkeW(uri);
        qc qcVar = PoseTrack_tc.q5U0l;
        g5 g5Var = g5.l844Z;
        boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue();
        da daVar = this.v1apS;
        if (!booleanValue) {
            if (daVar != null) {
                this.v1apS.K9OlLG = ek1Var2.ezDzCv6;
                da daVar2 = this.v1apS;
                String str2 = this.K9OlLG;
                daVar2.VqSO4Lt = str2 != null ? str2 : "";
                this.v1apS.qLct9R1Ik = this.VqSO4Lt;
                z9Var = h32.YjE2wtb2.AAWjF6fH.K9OlLG(this.v1apS);
            } else {
                z9Var = null;
            }
            if (z9Var != null && z9Var.f6rOkeW()) {
                synchronized (z9Var) {
                    Ads_z = z9Var.AAWjF6fH;
                }
                this.LjzdkTaiR = Ads_z;
                this.u7AVZt5 = z9Var.ul9uLJUM();
                this.nccOKIk2y = z9Var.ezDzCv6();
                synchronized (z9Var) {
                    j = z9Var.ETXmI;
                }
                this.efpUr = j;
                this.kYyJL6z = true;
                if (!HFMOOd6dn()) {
                    this.rj2oTU = z9Var.whjgU();
                    if (this.qLct9R1Ik) {
                        whjgU(ek1Var);
                    }
                    return -1L;
                }
            }
        } else if (daVar != null) {
            this.v1apS.K9OlLG = ek1Var2.ezDzCv6;
            da daVar3 = this.v1apS;
            String str3 = this.K9OlLG;
            daVar3.VqSO4Lt = str3 != null ? str3 : "";
            this.v1apS.qLct9R1Ik = this.VqSO4Lt;
            long longValue = (this.v1apS.wZgCypW ? (Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ni3GddxR9) : (Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.DPdYBU)).longValue();
            ?? r2 = h32.YjE2wtb2;
            r2.QVd7WzeM.getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            fa wG8XtF = Graphics_gYOzq72AO.wG8XtF(this.yzolvGg, this.v1apS);
            try {
                try {
                    haVar = (ha) wG8XtF.ADIKda.get(longValue, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    th = th;
                    Ads_z4 = r2;
                }
                try {
                    this.LjzdkTaiR = haVar.whjgU;
                    this.u7AVZt5 = haVar.ezDzCv6;
                    this.nccOKIk2y = haVar.l844Z;
                    this.efpUr = haVar.ul9uLJUM;
                } catch (InterruptedException unused) {
                    z3 = true;
                    wG8XtF.cancel(true);
                    Thread.currentThread().interrupt();
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    elapsedRealtime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    dr drVar = ((rs) this.wZgCypW.AAWjF6fH).qLct9R1Ik;
                    if (drVar != null) {
                        drVar.whjgU(elapsedRealtime, z3);
                    }
                    this.kYyJL6z = z3;
                    sb = new StringBuilder(String.valueOf(elapsedRealtime).length() + 24);
                    sb.append("Cache connection took ");
                    sb.append(elapsedRealtime);
                    sb.append("ms");
                    r2 = sb.toString();
                    str = r2;
                    s90.f6rOkeW(str);
                    this.kYyJL6z = false;
                    if (this.v1apS != null) {
                    }
                    return this.LyrUgTu.ul9uLJUM(ek1Var2);
                } catch (ExecutionException | TimeoutException unused2) {
                    z2 = true;
                    wG8XtF.cancel(true);
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    elapsedRealtime = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    dr drVar2 = ((rs) this.wZgCypW.AAWjF6fH).qLct9R1Ik;
                    if (drVar2 != null) {
                        drVar2.whjgU(elapsedRealtime, z2);
                    }
                    this.kYyJL6z = z2;
                    sb = new StringBuilder(String.valueOf(elapsedRealtime).length() + 24);
                    sb.append("Cache connection took ");
                    sb.append(elapsedRealtime);
                    sb.append("ms");
                    r2 = sb.toString();
                    str = r2;
                    s90.f6rOkeW(str);
                    this.kYyJL6z = false;
                    if (this.v1apS != null) {
                    }
                    return this.LyrUgTu.ul9uLJUM(ek1Var2);
                } catch (Throwable th2) {
                    th = th2;
                    h32.YjE2wtb2.QVd7WzeM.getClass();
                    long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                    dr drVar3 = ((rs) this.wZgCypW.AAWjF6fH).qLct9R1Ik;
                    if (drVar3 != null) {
                        drVar3.whjgU(elapsedRealtime3, Ads_z4);
                    }
                    this.kYyJL6z = Ads_z4;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(elapsedRealtime3).length() + 24);
                    sb2.append("Cache connection took ");
                    sb2.append(elapsedRealtime3);
                    sb2.append("ms");
                    s90.f6rOkeW(sb2.toString());
                    throw th;
                }
            } catch (InterruptedException unused3) {
                z3 = false;
            } catch (ExecutionException | TimeoutException unused4) {
                z2 = false;
            } catch (Throwable th3) {
                th = th3;
                Ads_z4 = false;
            }
            if (!HFMOOd6dn()) {
                this.rj2oTU = haVar.f6rOkeW;
                if (z5) {
                    whjgU(ek1Var);
                }
                r2.QVd7WzeM.getClass();
                long elapsedRealtime4 = SystemClock.elapsedRealtime() - elapsedRealtime2;
                dr drVar4 = ((rs) this.wZgCypW.AAWjF6fH).qLct9R1Ik;
                if (drVar4 != null) {
                    drVar4.whjgU(elapsedRealtime4, true);
                }
                this.kYyJL6z = true;
                StringBuilder sb3 = new StringBuilder(String.valueOf(elapsedRealtime4).length() + 24);
                sb3.append("Cache connection took ");
                sb3.append(elapsedRealtime4);
                sb3.append("ms");
                s90.f6rOkeW(sb3.toString());
                return -1L;
            }
            r2.QVd7WzeM.getClass();
            long elapsedRealtime5 = SystemClock.elapsedRealtime() - elapsedRealtime2;
            dr drVar5 = ((rs) this.wZgCypW.AAWjF6fH).qLct9R1Ik;
            if (drVar5 != null) {
                drVar5.whjgU(elapsedRealtime5, true);
            }
            this.kYyJL6z = true;
            StringBuilder sb4 = new StringBuilder(String.valueOf(elapsedRealtime5).length() + 24);
            sb4.append("Cache connection took ");
            sb4.append(elapsedRealtime5);
            sb4.append("ms");
            str = sb4.toString();
            s90.f6rOkeW(str);
        }
        this.kYyJL6z = false;
        if (this.v1apS != null) {
            Map map = ek1Var2.whjgU;
            long j2 = ek1Var2.ezDzCv6;
            long j3 = ek1Var2.ul9uLJUM;
            int i = ek1Var2.l844Z;
            Uri parse = Uri.parse(this.v1apS.ADIKda);
            PoseTrack_ATPsxy9L.tGbU5au(parse, "The uri must be set.");
            ek1Var2 = new ek1(parse, map, j2, j3, i);
        }
        return this.LyrUgTu.ul9uLJUM(ek1Var2);
    }
}
