package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* loaded from: classes2.dex */
public final class vy0 {
    public final ux0 ezDzCv6;
    public final Context f6rOkeW;
    public final boolean l844Z;
    public final String ul9uLJUM;
    public final f11 whjgU;

    public vy0(Context context, f11 f11Var, ux0 ux0Var, zv0 zv0Var) {
        this.f6rOkeW = context;
        this.whjgU = f11Var;
        this.ezDzCv6 = ux0Var;
        this.ul9uLJUM = zv0Var.EdgpIq();
        this.l844Z = zv0Var.RJNeFuOXC();
    }

    public final String f6rOkeW(long j) {
        boolean Ads_z;
        String str = "E";
        Context context = this.f6rOkeW;
        try {
            this.whjgU.f6rOkeW(55).f6rOkeW();
            m4 nccOKIk2y = n4.nccOKIk2y();
            String str2 = this.ul9uLJUM;
            nccOKIk2y.whjgU();
            ((n4) nccOKIk2y.AAWjF6fH).wG8XtF(str2);
            nccOKIk2y.whjgU();
            ((n4) nccOKIk2y.AAWjF6fH).efpUr("0.960507516");
            String packageName = context.getPackageName();
            nccOKIk2y.whjgU();
            ((n4) nccOKIk2y.AAWjF6fH).wDcZsq(packageName);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            nccOKIk2y.whjgU();
            ((n4) nccOKIk2y.AAWjF6fH).YjE2wtb2(currentTimeMillis);
            long currentTimeMillis2 = (System.currentTimeMillis() - j) / 1000;
            nccOKIk2y.whjgU();
            ((n4) nccOKIk2y.AAWjF6fH).rDKpR1(currentTimeMillis2);
            if (this.l844Z) {
                try {
                    Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                    if (signatureArr != null && signatureArr.length > 0) {
                        byte[] digest = MessageDigest.getInstance("SHA-1").digest(signatureArr[0].toByteArray());
                        StringBuilder sb = new StringBuilder();
                        for (byte Ads_b : digest) {
                            String hexString = Integer.toHexString(Ads_b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        str = Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 11);
                    }
                } catch (Exception unused) {
                }
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).lfEweIeJ(str);
            }
            try {
                long j2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).JDp16(j2);
            } catch (PackageManager.NameNotFoundException unused2) {
                nccOKIk2y.whjgU();
                ((n4) nccOKIk2y.AAWjF6fH).JDp16(-1L);
            }
            ux0 ux0Var = this.ezDzCv6;
            synchronized (ux0Var) {
                Ads_z = ux0Var.ul9uLJUM;
            }
            if (!Ads_z) {
                ux0Var.f6rOkeW();
            }
            j5 ul9uLJUM = ux0Var.ul9uLJUM(null, ((n4) nccOKIk2y.ezDzCv6()).whjgU());
            ul9uLJUM.whjgU();
            ((k5) ul9uLJUM.AAWjF6fH).YjE2wtb2(5);
            ul9uLJUM.whjgU();
            ((k5) ul9uLJUM.AAWjF6fH).wDcZsq(2);
            byte[] whjgU = ((k5) ul9uLJUM.ezDzCv6()).whjgU();
            b61 b61Var = d61.l844Z;
            if (b61Var.whjgU != null) {
                b61Var = new b61(b61Var.f6rOkeW, (Character) null);
            }
            return b61Var.HFMOOd6dn(whjgU.length, whjgU);
        } finally {
        }
    }
}
