package defpackage;

import android.net.Uri;
import java.Ads_io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class gs extends cs implements dr {
    public rs ETXmI;
    public ur K9OlLG;
    public boolean LyrUgTu;
    public long VqSO4Lt;
    public long qLct9R1Ik;
    public boolean wZgCypW;
    public String yzolvGg;

    public static String O6GpiiET(Exception exc, String str) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        x81uH1X.O6GpiiET(sb, str, "/", canonicalName, ":");
        sb.append(message);
        return sb.toString();
    }

    public static final String rGxYDgGQl(String str) {
        return "cache:".concat(String.valueOf(pj0.ul9uLJUM(str, "MD5")));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [cs, gs] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [long] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // defpackage.cs
    public final boolean ADIKda(String str, String[] strArr) {
        ?? r4;
        boolean Ads_z;
        ?? r2;
        String str2;
        String str3;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i;
        int i2;
        PtZjJ ptZjJ;
        long j7;
        gs gsVar = this;
        String str4 = str;
        gsVar.yzolvGg = str4;
        String rGxYDgGQl = rGxYDgGQl(str4);
        String str5 = " ms";
        String str6 = "Timeout reached. Limit: ";
        boolean z2 = false;
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i3 = 0; i3 < strArr.length; i3++) {
                uriArr[i3] = Uri.parse(strArr[i3]);
            }
            rs rsVar = gsVar.ETXmI;
            rsVar.getClass();
            rsVar.O6GpiiET(uriArr, ByteBuffer.allocate(0), false);
            UI_zs zsVar = (UI_zs) gsVar.QVd7WzeM.get();
            if (zsVar != null) {
                zsVar.kpJ6UDC(rGxYDgGQl, gsVar);
            }
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            qc qcVar = PoseTrack_tc.OR3ZV9Ue;
            g5 g5Var = g5.l844Z;
            long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(qcVar)).longValue();
            long longValue2 = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nATouEU)).longValue() * 1000;
            long intValue = ((Integer) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.efpUr)).intValue();
            boolean booleanValue = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.WNWt17i)).booleanValue();
            long j8 = -1;
            while (true) {
                synchronized (this) {
                    try {
                        if (System.currentTimeMillis() - currentTimeMillis > longValue2) {
                            String str7 = str6;
                            long j9 = longValue2;
                            StringBuilder sb = new StringBuilder(String.valueOf(j9).length() + 27);
                            sb.append(str7);
                            sb.append(j9);
                            sb.append(str5);
                            throw new IOException(sb.toString());
                        }
                        if (gsVar.LyrUgTu) {
                            throw new IOException("Abort requested before buffering finished. ");
                        }
                        if (gsVar.wZgCypW) {
                            return true;
                        }
                        ry1 ry1Var = gsVar.ETXmI.wZgCypW;
                        if (!(ry1Var != null ? true : z2)) {
                            throw new IOException("ExoPlayer was released during preloading.");
                        }
                        long A18VK = ry1Var.A18VK();
                        if (A18VK > 0) {
                            long ISKYepzJ = gsVar.ETXmI.wZgCypW.ISKYepzJ();
                            if (ISKYepzJ != j8) {
                                boolean z3 = ISKYepzJ > 0 ? true : z2;
                                if (booleanValue) {
                                    try {
                                        rs rsVar2 = gsVar.ETXmI;
                                        j6 = (rsVar2.efpUr == null || !rsVar2.efpUr.kYyJL6z) ? rsVar2.rj2oTU : 0L;
                                    } catch (Throwable th) {
                                        th = th;
                                        r4 = rGxYDgGQl;
                                        Ads_z = false;
                                        rGxYDgGQl = str4;
                                        r2 = gsVar;
                                        throw th;
                                    }
                                } else {
                                    j6 = -1;
                                }
                                long K9OlLG = booleanValue ? gsVar.ETXmI.K9OlLG() : -1L;
                                long VqSO4Lt = booleanValue ? gsVar.ETXmI.VqSO4Lt() : -1L;
                                try {
                                    i = rs.YjE2wtb2.get();
                                    i2 = rs.wDcZsq.get();
                                    ptZjJ = pj0.whjgU;
                                    str2 = str5;
                                    str3 = str6;
                                    j4 = longValue;
                                    j2 = intValue;
                                    j = longValue2;
                                    j7 = K9OlLG;
                                    Ads_z = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    Ads_z = false;
                                    r2 = this;
                                    r4 = rGxYDgGQl;
                                    rGxYDgGQl = str;
                                    throw th;
                                }
                                try {
                                    xr xrVar = new xr(gsVar, str4, rGxYDgGQl, ISKYepzJ, A18VK, j6, j7, VqSO4Lt, z3, i, i2);
                                    j5 = ISKYepzJ;
                                    r4 = A18VK;
                                    ptZjJ.post(xrVar);
                                    j8 = j5;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r2 = this;
                                    r4 = rGxYDgGQl;
                                    rGxYDgGQl = str;
                                    throw th;
                                }
                            } else {
                                str2 = str5;
                                str3 = str6;
                                Ads_z = z2;
                                j4 = longValue;
                                r4 = A18VK;
                                j5 = ISKYepzJ;
                                j = longValue2;
                                j2 = intValue;
                            }
                            r2 = (j5 > r4 ? 1 : (j5 == r4 ? 0 : -1));
                            if (r2 >= 0) {
                                gsVar = this;
                                str4 = str;
                                try {
                                    pj0.whjgU.post(new bs(gsVar, str4, rGxYDgGQl, (long) r4));
                                    return true;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r4 = rGxYDgGQl;
                                    rGxYDgGQl = str4;
                                    r2 = gsVar;
                                    throw th;
                                }
                            }
                            try {
                                gs gsVar2 = this;
                                r4 = rGxYDgGQl;
                                rGxYDgGQl = str;
                                if (gsVar2.ETXmI.rj2oTU >= j2 && j5 > 0) {
                                    return true;
                                }
                                j3 = j4;
                                r2 = gsVar2;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } else {
                            str2 = str5;
                            str3 = str6;
                            Ads_z = z2;
                            j = longValue2;
                            j2 = intValue;
                            r4 = rGxYDgGQl;
                            rGxYDgGQl = str4;
                            r2 = gsVar;
                            j3 = longValue;
                        }
                        try {
                            r2.wait(j3);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r4 = rGxYDgGQl;
                        Ads_z = z2;
                    }
                }
                try {
                    throw th;
                } catch (Exception e) {
                    e = e;
                    String message = e.getMessage();
                    String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(rGxYDgGQl).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", rGxYDgGQl, " Exception: ", message);
                    int i4 = s90.whjgU;
                    s90.HFMOOd6dn(wZgCypW);
                    h32.YjE2wtb2.pCMOplmOO.l844Z("VideoStreamExoPlayerCache.preload", e);
                    r2.HFMOOd6dn();
                    r2.qLct9R1Ik(rGxYDgGQl, r4, "error", O6GpiiET(e, "error"));
                    return Ads_z;
                }
                longValue = j3;
                gsVar = r2;
                str4 = rGxYDgGQl;
                rGxYDgGQl = r4;
                longValue2 = j;
                intValue = j2;
                z2 = Ads_z;
                str5 = str2;
                str6 = str3;
            }
        } catch (Exception e2) {
            e = e2;
            r4 = rGxYDgGQl;
            Ads_z = z2;
            rGxYDgGQl = str4;
            r2 = gsVar;
        }
    }

    @Override // defpackage.cs
    public final void HFMOOd6dn() {
        rs rsVar = this.ETXmI;
        if (rsVar != null) {
            rsVar.qLct9R1Ik = null;
            ry1 ry1Var = rsVar.wZgCypW;
            if (ry1Var != null) {
                ry1Var.QVd7WzeM.whjgU();
                ry1Var.AAWjF6fH.E9Jdjt(rsVar);
                ry1 ry1Var2 = rsVar.wZgCypW;
                ry1Var2.QVd7WzeM.whjgU();
                ry1Var2.AAWjF6fH.ISKYepzJ();
                rsVar.wZgCypW = null;
                rs.wDcZsq.decrementAndGet();
            }
        }
    }

    @Override // defpackage.cs
    public final void K9OlLG(int i) {
        js jsVar = this.ETXmI.AAWjF6fH;
        synchronized (jsVar) {
            jsVar.l844Z = i * 1000;
        }
    }

    @Override // defpackage.cs
    public final void LyrUgTu(int i) {
        js jsVar = this.ETXmI.AAWjF6fH;
        synchronized (jsVar) {
            jsVar.whjgU = i * 1000;
        }
    }

    @Override // defpackage.dr
    public final void NypfFTf(int i) {
    }

    @Override // defpackage.cs
    public final boolean QVd7WzeM(String str, String[] strArr, ur urVar) {
        this.yzolvGg = str;
        this.K9OlLG = urVar;
        String rGxYDgGQl = rGxYDgGQl(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            rs rsVar = this.ETXmI;
            rsVar.getClass();
            rsVar.O6GpiiET(uriArr, ByteBuffer.allocate(0), false);
            UI_zs zsVar = (UI_zs) this.QVd7WzeM.get();
            if (zsVar != null) {
                zsVar.kpJ6UDC(rGxYDgGQl, this);
            }
            h32.YjE2wtb2.QVd7WzeM.getClass();
            this.VqSO4Lt = System.currentTimeMillis();
            this.qLct9R1Ik = -1L;
            UI_d22.ETXmI.postDelayed(new Net_uc(13, this), 0L);
            return true;
        } catch (Exception e) {
            String message = e.getMessage();
            String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length()), "Failed to preload url ", str, " Exception: ", message);
            int i2 = s90.whjgU;
            s90.HFMOOd6dn(wZgCypW);
            h32.YjE2wtb2.pCMOplmOO.l844Z("VideoStreamExoPlayerCache.preload", e);
            HFMOOd6dn();
            qLct9R1Ik(str, rGxYDgGQl, "error", O6GpiiET(e, "error"));
            return false;
        }
    }

    @Override // defpackage.dr
    public final void UgSSdblux(Exception exc, String str) {
        int i = s90.whjgU;
        s90.AAWjF6fH(5);
        h32.YjE2wtb2.pCMOplmOO.l844Z("VideoStreamExoPlayerCache.onError", exc);
    }

    @Override // defpackage.cs
    public final void VqSO4Lt() {
        synchronized (this) {
            this.LyrUgTu = true;
            notify();
            HFMOOd6dn();
        }
        String str = this.yzolvGg;
        if (str != null) {
            qLct9R1Ik(this.yzolvGg, rGxYDgGQl(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // defpackage.dr
    public final void ezDzCv6(IOException iOException) {
        int i = s90.whjgU;
        s90.AAWjF6fH(5);
        h32.YjE2wtb2.pCMOplmOO.l844Z("VideoStreamExoPlayerCache.onException", iOException);
    }

    @Override // defpackage.dr
    public final void f6rOkeW() {
        int i = s90.whjgU;
        s90.HFMOOd6dn("Precache onRenderedFirstFrame");
    }

    @Override // defpackage.dr
    public final void l844Z(int i, int i2) {
    }

    @Override // defpackage.cs
    public final boolean pCMOplmOO(String str) {
        return ADIKda(str, new String[]{str});
    }

    @Override // defpackage.cs
    public final void wZgCypW(int i) {
        js jsVar = this.ETXmI.AAWjF6fH;
        synchronized (jsVar) {
            jsVar.ul9uLJUM = i * 1000;
        }
    }

    @Override // defpackage.dr
    public final void whjgU(long j, boolean Ads_z) {
        UI_zs zsVar = (UI_zs) this.QVd7WzeM.get();
        if (zsVar != null) {
            kq.UgSSdblux.execute(new or(zsVar, Ads_z, j, 1));
        }
    }

    @Override // defpackage.cs
    public final void yzolvGg(int i) {
        js jsVar = this.ETXmI.AAWjF6fH;
        synchronized (jsVar) {
            jsVar.ezDzCv6 = i * 1000;
        }
    }
}
