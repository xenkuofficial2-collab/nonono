package defpackage;

import android.net.Uri;
import java.Ads_io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class fs extends cs implements es1 {
    public static final AtomicInteger LjzdkTaiR = new AtomicInteger(0);
    public String ETXmI;
    public final Bds4du K9OlLG;
    public boolean LyrUgTu;
    public final int O6GpiiET;
    public ByteBuffer VqSO4Lt;
    public boolean qLct9R1Ik;
    public final String rGxYDgGQl;
    public final Object rj2oTU;
    public boolean v1apS;
    public final MLInfer_zvu5c wZgCypW;
    public final hr yzolvGg;

    public fs(UI_zs zsVar, hr hrVar) {
        super(zsVar);
        this.yzolvGg = hrVar;
        this.wZgCypW = new MLInfer_zvu5c(7);
        this.K9OlLG = new Bds4du();
        this.rj2oTU = new Object();
        String K9OlLG = zsVar.K9OlLG();
        this.rGxYDgGQl = (String) (K9OlLG == null ? b21.ADIKda : new o21(K9OlLG)).f6rOkeW();
        this.O6GpiiET = zsVar.VqSO4Lt();
        LjzdkTaiR.incrementAndGet();
    }

    @Override // defpackage.es1
    public final void AAWjF6fH(hc1 hc1Var, ek1 ek1Var, boolean Ads_z) {
        if (hc1Var instanceof Net_dn1) {
            ((ArrayList) this.wZgCypW.AAWjF6fH).add((Net_dn1) hc1Var);
        }
    }

    @Override // defpackage.es1
    public final void ETXmI(ek1 ek1Var, boolean Ads_z) {
    }

    @Override // defpackage.cs
    public final void HFMOOd6dn() {
        LjzdkTaiR.decrementAndGet();
    }

    @Override // defpackage.cs
    public final void VqSO4Lt() {
        this.LyrUgTu = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v9, types: [qr] */
    /* JADX WARN: Type inference failed for: r28v0, types: [cs, es1, fs] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8, types: [boolean] */
    @Override // defpackage.cs
    public final boolean pCMOplmOO(String str) {
        String str2;
        ?? UI_r6;
        Net_dn1 dn1Var;
        this.ETXmI = str;
        String str3 = "error";
        String concat = "cache:".concat(String.valueOf(pj0.ul9uLJUM(str, "MD5")));
        try {
            AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5(29);
            String str4 = this.AAWjF6fH;
            hr hrVar = this.yzolvGg;
            Net_dn1 dn1Var2 = new Net_dn1(str4, hrVar.ul9uLJUM, hrVar.l844Z, true, rzxh6a5);
            dn1Var2.LyrUgTu(this);
            if (hrVar.ADIKda) {
                dn1Var2 = new qr(this.ADIKda, dn1Var2, this.rGxYDgGQl, this.O6GpiiET);
            }
            dn1Var2.ul9uLJUM(new ek1(Uri.parse(str), 0L, -1L));
            UI_zs zsVar = (UI_zs) this.QVd7WzeM.get();
            if (zsVar != null) {
                zsVar.kpJ6UDC(concat, this);
            }
            h32.YjE2wtb2.QVd7WzeM.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            qc qcVar = PoseTrack_tc.OR3ZV9Ue;
            g5 g5Var = g5.l844Z;
            long longValue = ((Long) g5Var.ezDzCv6.f6rOkeW(qcVar)).longValue();
            long longValue2 = ((Long) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.nATouEU)).longValue();
            this.VqSO4Lt = ByteBuffer.allocate(hrVar.ezDzCv6);
            int i = 8192;
            byte[] bArr = new byte[8192];
            long j = currentTimeMillis;
            while (true) {
                int ADIKda = dn1Var2.ADIKda(bArr, 0, Math.min(this.VqSO4Lt.remaining(), i));
                if (ADIKda == -1) {
                    this.v1apS = true;
                    pj0.whjgU.post(new bs((cs) this, str, concat, (int) this.K9OlLG.f6rOkeW(this.VqSO4Lt)));
                    return true;
                }
                synchronized (this.rj2oTU) {
                    str2 = str3;
                    try {
                        if (this.LyrUgTu) {
                            dn1Var = dn1Var2;
                        } else {
                            dn1Var = dn1Var2;
                            this.VqSO4Lt.put(bArr, 0, ADIKda);
                        }
                    } finally {
                    }
                }
                if (this.VqSO4Lt.remaining() <= 0) {
                    rGxYDgGQl();
                    return true;
                }
                try {
                    UI_r6 = this.LyrUgTu;
                } catch (Exception e) {
                    e = e;
                    UI_r6 = str2;
                    String canonicalName = e.getClass().getCanonicalName();
                    String message = e.getMessage();
                    String LyrUgTu = lwH0w.LyrUgTu(canonicalName, ":", message, new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length()));
                    String wZgCypW = x81uH1X.wZgCypW(new StringBuilder(LyrUgTu.length() + String.valueOf(str).length() + 34), "Failed to preload url ", str, " Exception: ", LyrUgTu);
                    int i2 = s90.whjgU;
                    s90.HFMOOd6dn(wZgCypW);
                    qLct9R1Ik(str, concat, UI_r6, LyrUgTu);
                    return false;
                }
                try {
                    if (UI_r6 != 0) {
                        int limit = this.VqSO4Lt.limit();
                        StringBuilder sb = new StringBuilder(String.valueOf(limit).length() + 24);
                        sb.append("Precache abort at ");
                        sb.append(limit);
                        sb.append(" bytes");
                        throw new IOException(sb.toString());
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (currentTimeMillis2 - j >= longValue) {
                        rGxYDgGQl();
                        j = currentTimeMillis2;
                    }
                    if (currentTimeMillis2 - currentTimeMillis > 1000 * longValue2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(longValue2).length() + 29);
                        sb2.append("Timeout exceeded. Limit: ");
                        sb2.append(longValue2);
                        sb2.append(" sec");
                        throw new IOException(sb2.toString());
                    }
                    str3 = str2;
                    dn1Var2 = dn1Var;
                    i = 8192;
                } catch (Exception e2) {
                    e = e2;
                    String canonicalName2 = e.getClass().getCanonicalName();
                    String message2 = e.getMessage();
                    String LyrUgTu2 = lwH0w.LyrUgTu(canonicalName2, ":", message2, new StringBuilder(String.valueOf(canonicalName2).length() + 1 + String.valueOf(message2).length()));
                    String wZgCypW2 = x81uH1X.wZgCypW(new StringBuilder(LyrUgTu2.length() + String.valueOf(str).length() + 34), "Failed to preload url ", str, " Exception: ", LyrUgTu2);
                    int i22 = s90.whjgU;
                    s90.HFMOOd6dn(wZgCypW2);
                    qLct9R1Ik(str, concat, UI_r6, LyrUgTu2);
                    return false;
                }
            }
        } catch (Exception e3) {
            e = e3;
            str2 = str3;
        }
    }

    public final void rGxYDgGQl() {
        MLInfer_zvu5c zvu5cVar = this.wZgCypW;
        Iterator it = ((ArrayList) zvu5cVar.AAWjF6fH).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((Net_dn1) it.next()).pCMOplmOO().entrySet()) {
                try {
                    if ("content-length".equalsIgnoreCase((String) entry.getKey())) {
                        zvu5cVar.ADIKda = Math.max(zvu5cVar.ADIKda, Long.parseLong((String) ((List) entry.getValue()).get(0)));
                    }
                } catch (RuntimeException unused) {
                }
            }
            it.remove();
        }
        int i = (int) zvu5cVar.ADIKda;
        int f6rOkeW = (int) this.K9OlLG.f6rOkeW(this.VqSO4Lt);
        int position = this.VqSO4Lt.position();
        int round = Math.round((position / i) * f6rOkeW);
        int i2 = rs.YjE2wtb2.get();
        int i3 = rs.wDcZsq.get();
        String str = this.ETXmI;
        pj0.whjgU.post(new as(this, str, "cache:".concat(String.valueOf(pj0.ul9uLJUM(str, "MD5"))), position, i, round, f6rOkeW, round > 0, i2, i3));
    }

    @Override // defpackage.es1
    public final void ul9uLJUM(ek1 ek1Var, boolean Ads_z, int i) {
    }
}
