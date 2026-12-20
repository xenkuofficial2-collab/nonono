package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.Ads_io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class h7 extends s7 {
    public static final GLRender_qv0 QVd7WzeM = new GLRender_qv0(23);
    public final UI_SfPYoFu AAWjF6fH;
    public final Context ADIKda;
    public final l3 pCMOplmOO;

    public h7(v6 v6Var, p3 p3Var, int i, Context context, l3 l3Var, UI_SfPYoFu sfPYoFu) {
        super(v6Var, "5tUk9VxyvTk3voVA19VssXEpkgkE0rID8yw+7qBRH7R71EgY9frXFegVq0zGNcs6", "aaiDbhpe3WNQUBV6TnvkJc6bxYe8eeWPm6eGk9+g6C8=", p3Var, i, 27);
        this.ADIKda = context;
        this.pCMOplmOO = l3Var;
        this.AAWjF6fH = sfPYoFu;
    }

    public final l5 ezDzCv6() {
        String str;
        o81 o81Var;
        qc qcVar = PoseTrack_tc.jLEBeR;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        int intValue = ((Integer) scVar.f6rOkeW(qcVar)).intValue();
        l3 l3Var = this.pCMOplmOO;
        int efpUr = (intValue <= 0 || ((Integer) scVar2.f6rOkeW(qcVar)).intValue() >= l3Var.efpUr()) ? l3Var.efpUr() : ((Integer) scVar2.f6rOkeW(qcVar)).intValue();
        l5 l5Var = new l5((String) this.l844Z.invoke(null, this.ADIKda, Boolean.FALSE, ""));
        UI_SfPYoFu sfPYoFu = this.AAWjF6fH;
        if (sfPYoFu != null && (o81Var = (o81) sfPYoFu.AAWjF6fH) != null) {
            try {
                str = (String) o81Var.get(efpUr, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            }
            l5Var.l844Z = str;
            return l5Var;
        }
        str = "E";
        l5Var.l844Z = str;
        return l5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if (r2.l844Z.equals("0000000000000000000000000000000000000000000000000000000000000000") == false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x000d, B:6:0x0017, B:8:0x001b, B:13:0x002a, B:15:0x0034, B:17:0x00e2, B:18:0x00e8, B:34:0x003e, B:36:0x0042, B:37:0x00df, B:38:0x0048, B:40:0x0070, B:41:0x0076, B:43:0x007c, B:46:0x0084, B:51:0x0090, B:53:0x0094, B:56:0x009f, B:57:0x00a6, B:58:0x00a4, B:59:0x00a9, B:61:0x00af, B:63:0x00b5, B:66:0x0099, B:69:0x00bb, B:71:0x00d0, B:74:0x00d9), top: B:3:0x000d }] */
    @Override // defpackage.s7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW() {
        l5 l5Var;
        l5 l5Var2;
        boolean Ads_z;
        Context context = this.ADIKda;
        AtomicReference rj2oTU = QVd7WzeM.rj2oTU(context.getPackageName());
        synchronized (rj2oTU) {
            try {
                l5 l5Var3 = (l5) rj2oTU.get();
                if (l5Var3 != null) {
                    String str = l5Var3.l844Z;
                    if (str != null && !str.isEmpty()) {
                        Ads_z = false;
                        if (!Ads_z) {
                            if (!l5Var3.l844Z.equals("E")) {
                            }
                        }
                    }
                    Ads_z = true;
                    if (!Ads_z) {
                    }
                }
                if (this.AAWjF6fH != null) {
                    l5Var = ezDzCv6();
                } else {
                    Boolean valueOf = Boolean.valueOf(!this.pCMOplmOO.nccOKIk2y());
                    qc qcVar = PoseTrack_tc.EqMcJppq;
                    g5 g5Var = g5.l844Z;
                    Boolean bool = (Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar);
                    String whjgU = ((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.cOscr)).booleanValue() ? whjgU() : null;
                    if (bool.booleanValue()) {
                        v6 v6Var = this.f6rOkeW;
                        if (v6Var.ETXmI) {
                            if (whjgU == null || whjgU.isEmpty()) {
                                try {
                                    g6 g6Var = v6Var.AAWjF6fH;
                                    if ((g6Var != null ? (o81) g6Var.AAWjF6fH : v6Var.ADIKda) != null) {
                                        (g6Var != null ? (o81) g6Var.AAWjF6fH : v6Var.ADIKda).get();
                                    }
                                    g4 whjgU2 = v6Var.whjgU();
                                    if (whjgU2 != null && whjgU2.RB9Whqf()) {
                                        whjgU = whjgU2.Kw4VCW3();
                                    }
                                } catch (InterruptedException | ExecutionException unused) {
                                }
                                whjgU = null;
                            }
                        }
                    }
                    l5 l5Var4 = new l5((String) this.l844Z.invoke(null, context, valueOf, whjgU));
                    String str2 = l5Var4.l844Z;
                    if (!(str2 == null || str2.isEmpty())) {
                        str2.equals("E");
                    }
                    l5Var = l5Var4;
                }
                rj2oTU.set(l5Var);
                l5Var2 = (l5) rj2oTU.get();
            } finally {
            }
        }
        p3 p3Var = this.ul9uLJUM;
        synchronized (p3Var) {
            if (l5Var2 != null) {
                try {
                    String str3 = l5Var2.l844Z;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).efpUr(str3);
                    long j = l5Var2.UgSSdblux;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).lfEweIeJ(j);
                    String str4 = l5Var2.HFMOOd6dn;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).rDKpR1(str4);
                    String str5 = l5Var2.pCMOplmOO;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).vnhhF08tq(str5);
                    String str6 = l5Var2.ADIKda;
                    p3Var.whjgU();
                    ((g4) p3Var.AAWjF6fH).udFZ2CUi(str6);
                } finally {
                }
            }
        }
    }

    public final String whjgU() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            qc qcVar = PoseTrack_tc.ntIBe;
            g5 g5Var = g5.l844Z;
            byte[] VIhQS3 = Timeline_lEaEuxc.VIhQS3((String) g5Var.ezDzCv6.f6rOkeW(qcVar));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(VIhQS3)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(Timeline_lEaEuxc.VIhQS3((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.hlInMcT9v)))));
            }
            Context context = this.ADIKda;
            String packageName = context.getPackageName();
            ExecutorService executorService = this.f6rOkeW.whjgU;
            return MediaCodec_L8WylxF6.efpUr(context, packageName, arrayList);
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }
}
