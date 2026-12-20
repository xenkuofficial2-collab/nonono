package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.security.GeneralSecurityException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class zz0 implements wz0 {
    public final dt0 HFMOOd6dn;
    public final mz0 UgSSdblux;
    public final g01 ezDzCv6;
    public final Context f6rOkeW;
    public final ExecutorService l844Z;
    public final f11 ul9uLJUM;
    public final jr1 whjgU;

    public zz0(Context context, jr1 jr1Var, g01 g01Var, f11 f11Var, ExecutorService executorService, mz0 mz0Var, dt0 dt0Var) {
        this.f6rOkeW = context;
        this.whjgU = jr1Var;
        this.ezDzCv6 = g01Var;
        this.ul9uLJUM = f11Var;
        this.l844Z = executorService;
        this.UgSSdblux = mz0Var;
        this.HFMOOd6dn = dt0Var;
    }

    public static fx0 whjgU(int i) {
        ex0 YjE2wtb2 = fx0.YjE2wtb2();
        YjE2wtb2.UgSSdblux(i);
        return (fx0) YjE2wtb2.ezDzCv6();
    }

    @Override // defpackage.wz0
    public final h2YQEP f6rOkeW() {
        jr1 jr1Var = this.whjgU;
        Objects.requireNonNull(jr1Var);
        Ads_xk0 xk0Var = new Ads_xk0(8, jr1Var);
        ExecutorService executorService = this.l844Z;
        v71 rj2oTU = v71.rj2oTU(PoseTrack_fr1.IexGxNR(xk0Var, executorService));
        final int i = 1;
        h21 h21Var = new h21(this) { // from class: yz0
            public final /* synthetic */ zz0 whjgU;

            {
                this.whjgU = this;
            }

            /* JADX WARN: Finally extract failed */
            @Override // defpackage.h21
            public final Object apply(Object obj) {
                int i2 = i;
                boolean Ads_z = false;
                zz0 zz0Var = this.whjgU;
                switch (i2) {
                    case 0:
                        hx0 hx0Var = (hx0) obj;
                        jr1 jr1Var2 = zz0Var.whjgU;
                        String nccOKIk2y = hx0Var.nccOKIk2y().nccOKIk2y();
                        String efpUr = hx0Var.nccOKIk2y().efpUr();
                        f11 f11Var = zz0Var.ul9uLJUM;
                        pfhQSRUnJ f6rOkeW = f11Var.f6rOkeW(15203);
                        try {
                            f6rOkeW.f6rOkeW();
                            hu0 rj2oTU2 = EffectDef_bapWYK.rj2oTU(zz0Var.f6rOkeW, (c8) jr1Var2.ul9uLJUM(), nccOKIk2y, efpUr, zz0Var.HFMOOd6dn);
                            int i3 = rj2oTU2.QVd7WzeM;
                            f6rOkeW.ezDzCv6();
                            int i4 = 2;
                            if (i3 == 2) {
                                f11Var.whjgU(15208);
                                return zz0.whjgU(4);
                            }
                            byte[] bArr = rj2oTU2.AAWjF6fH;
                            if (bArr == null || bArr.length == 0) {
                                f11Var.whjgU(5010);
                                return zz0.whjgU(8);
                            }
                            try {
                                d8 wDcZsq = d8.wDcZsq(bArr, xm1.f6rOkeW());
                                if (wDcZsq.nccOKIk2y().nccOKIk2y().isEmpty() || wDcZsq.nccOKIk2y().efpUr().isEmpty() || wDcZsq.wG8XtF().l844Z().length == 0) {
                                    f11Var.whjgU(15207);
                                } else {
                                    if (hx0Var.equals(hx0.lfEweIeJ()) || !TextUtils.equals(hx0Var.nccOKIk2y().nccOKIk2y(), wDcZsq.nccOKIk2y().nccOKIk2y()) || !TextUtils.equals(hx0Var.nccOKIk2y().efpUr(), wDcZsq.nccOKIk2y().efpUr())) {
                                        if (i3 == 4) {
                                            mz0 mz0Var = zz0Var.UgSSdblux;
                                            byte[] l844Z = wDcZsq.efpUr().l844Z();
                                            File file = mz0Var.f6rOkeW;
                                            try {
                                                BitmapEffectRenderer_Merged.VIhQS3(file);
                                                BitmapEffectRenderer_Merged.EdgpIq(file, l844Z);
                                                mz0Var.whjgU.getClass();
                                                Ads_z = ct0.f6rOkeW(file);
                                            } catch (IOException | GeneralSecurityException e) {
                                                mz0Var.ezDzCv6.ul9uLJUM(2027, e);
                                            }
                                            try {
                                                file.delete();
                                            } catch (SecurityException unused) {
                                            }
                                            if (!Ads_z) {
                                                f11Var.whjgU(15206);
                                                return zz0.whjgU(12);
                                            }
                                            i3 = 4;
                                        }
                                        ex0 YjE2wtb2 = fx0.YjE2wtb2();
                                        if (i3 == 2) {
                                            i4 = 4;
                                        } else if (i3 != 3) {
                                            i4 = i3 != 4 ? i3 != 6 ? 1 : 5 : 3;
                                        }
                                        YjE2wtb2.UgSSdblux(i4);
                                        gx0 rDKpR1 = hx0.rDKpR1();
                                        l8 nccOKIk2y2 = wDcZsq.nccOKIk2y();
                                        rDKpR1.whjgU();
                                        ((hx0) rDKpR1.AAWjF6fH).j8bBm6Bc(nccOKIk2y2);
                                        c8 c8Var = (c8) jr1Var2.ul9uLJUM();
                                        rDKpR1.whjgU();
                                        ((hx0) rDKpR1.AAWjF6fH).IexGxNR(c8Var);
                                        hx0 hx0Var2 = (hx0) rDKpR1.ezDzCv6();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).wDcZsq(hx0Var2);
                                        pm1 efpUr2 = wDcZsq.efpUr();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).rDKpR1(efpUr2);
                                        pm1 wG8XtF = wDcZsq.wG8XtF();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).JDp16(wG8XtF);
                                        return (fx0) YjE2wtb2.ezDzCv6();
                                    }
                                    f11Var.whjgU(15209);
                                }
                                return zz0.whjgU(11);
                            } catch (NullPointerException unused2) {
                                f11Var.whjgU(15210);
                                return zz0.whjgU(10);
                            } catch (pn1 e2) {
                                f11Var.ul9uLJUM(15205, e2);
                                return zz0.whjgU(9);
                            }
                        } catch (Throwable th) {
                            try {
                                f6rOkeW.whjgU(th);
                                throw th;
                            } catch (Throwable th2) {
                                f6rOkeW.ezDzCv6();
                                throw th2;
                            }
                        }
                    default:
                        c8 c8Var2 = (c8) obj;
                        if (vt0.f6rOkeW(c8Var2)) {
                            return new Integer(0);
                        }
                        zz0Var.ul9uLJUM.ezDzCv6(15204, c8Var2.name());
                        throw new xz0();
                }
            }
        };
        t71 t71Var = t71.ADIKda;
        final int i2 = 0;
        r61 jFnKp = PoseTrack_fr1.jFnKp(PoseTrack_fr1.vnhhF08tq(PoseTrack_fr1.nxY6Wnl(PoseTrack_fr1.vnhhF08tq(rj2oTU, h21Var, t71Var), new th(16, this), t71Var), new h21(this) { // from class: yz0
            public final /* synthetic */ zz0 whjgU;

            {
                this.whjgU = this;
            }

            /* JADX WARN: Finally extract failed */
            @Override // defpackage.h21
            public final Object apply(Object obj) {
                int i22 = i2;
                boolean Ads_z = false;
                zz0 zz0Var = this.whjgU;
                switch (i22) {
                    case 0:
                        hx0 hx0Var = (hx0) obj;
                        jr1 jr1Var2 = zz0Var.whjgU;
                        String nccOKIk2y = hx0Var.nccOKIk2y().nccOKIk2y();
                        String efpUr = hx0Var.nccOKIk2y().efpUr();
                        f11 f11Var = zz0Var.ul9uLJUM;
                        pfhQSRUnJ f6rOkeW = f11Var.f6rOkeW(15203);
                        try {
                            f6rOkeW.f6rOkeW();
                            hu0 rj2oTU2 = EffectDef_bapWYK.rj2oTU(zz0Var.f6rOkeW, (c8) jr1Var2.ul9uLJUM(), nccOKIk2y, efpUr, zz0Var.HFMOOd6dn);
                            int i3 = rj2oTU2.QVd7WzeM;
                            f6rOkeW.ezDzCv6();
                            int i4 = 2;
                            if (i3 == 2) {
                                f11Var.whjgU(15208);
                                return zz0.whjgU(4);
                            }
                            byte[] bArr = rj2oTU2.AAWjF6fH;
                            if (bArr == null || bArr.length == 0) {
                                f11Var.whjgU(5010);
                                return zz0.whjgU(8);
                            }
                            try {
                                d8 wDcZsq = d8.wDcZsq(bArr, xm1.f6rOkeW());
                                if (wDcZsq.nccOKIk2y().nccOKIk2y().isEmpty() || wDcZsq.nccOKIk2y().efpUr().isEmpty() || wDcZsq.wG8XtF().l844Z().length == 0) {
                                    f11Var.whjgU(15207);
                                } else {
                                    if (hx0Var.equals(hx0.lfEweIeJ()) || !TextUtils.equals(hx0Var.nccOKIk2y().nccOKIk2y(), wDcZsq.nccOKIk2y().nccOKIk2y()) || !TextUtils.equals(hx0Var.nccOKIk2y().efpUr(), wDcZsq.nccOKIk2y().efpUr())) {
                                        if (i3 == 4) {
                                            mz0 mz0Var = zz0Var.UgSSdblux;
                                            byte[] l844Z = wDcZsq.efpUr().l844Z();
                                            File file = mz0Var.f6rOkeW;
                                            try {
                                                BitmapEffectRenderer_Merged.VIhQS3(file);
                                                BitmapEffectRenderer_Merged.EdgpIq(file, l844Z);
                                                mz0Var.whjgU.getClass();
                                                Ads_z = ct0.f6rOkeW(file);
                                            } catch (IOException | GeneralSecurityException e) {
                                                mz0Var.ezDzCv6.ul9uLJUM(2027, e);
                                            }
                                            try {
                                                file.delete();
                                            } catch (SecurityException unused) {
                                            }
                                            if (!Ads_z) {
                                                f11Var.whjgU(15206);
                                                return zz0.whjgU(12);
                                            }
                                            i3 = 4;
                                        }
                                        ex0 YjE2wtb2 = fx0.YjE2wtb2();
                                        if (i3 == 2) {
                                            i4 = 4;
                                        } else if (i3 != 3) {
                                            i4 = i3 != 4 ? i3 != 6 ? 1 : 5 : 3;
                                        }
                                        YjE2wtb2.UgSSdblux(i4);
                                        gx0 rDKpR1 = hx0.rDKpR1();
                                        l8 nccOKIk2y2 = wDcZsq.nccOKIk2y();
                                        rDKpR1.whjgU();
                                        ((hx0) rDKpR1.AAWjF6fH).j8bBm6Bc(nccOKIk2y2);
                                        c8 c8Var = (c8) jr1Var2.ul9uLJUM();
                                        rDKpR1.whjgU();
                                        ((hx0) rDKpR1.AAWjF6fH).IexGxNR(c8Var);
                                        hx0 hx0Var2 = (hx0) rDKpR1.ezDzCv6();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).wDcZsq(hx0Var2);
                                        pm1 efpUr2 = wDcZsq.efpUr();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).rDKpR1(efpUr2);
                                        pm1 wG8XtF = wDcZsq.wG8XtF();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).JDp16(wG8XtF);
                                        return (fx0) YjE2wtb2.ezDzCv6();
                                    }
                                    f11Var.whjgU(15209);
                                }
                                return zz0.whjgU(11);
                            } catch (NullPointerException unused2) {
                                f11Var.whjgU(15210);
                                return zz0.whjgU(10);
                            } catch (pn1 e2) {
                                f11Var.ul9uLJUM(15205, e2);
                                return zz0.whjgU(9);
                            }
                        } catch (Throwable th) {
                            try {
                                f6rOkeW.whjgU(th);
                                throw th;
                            } catch (Throwable th2) {
                                f6rOkeW.ezDzCv6();
                                throw th2;
                            }
                        }
                    default:
                        c8 c8Var2 = (c8) obj;
                        if (vt0.f6rOkeW(c8Var2)) {
                            return new Integer(0);
                        }
                        zz0Var.ul9uLJUM.ezDzCv6(15204, c8Var2.name());
                        throw new xz0();
                }
            }
        }, executorService), xz0.class, dz0.ADIKda, t71Var);
        this.ul9uLJUM.l844Z(15202, jFnKp);
        return jFnKp;
    }
}
