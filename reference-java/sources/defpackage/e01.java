package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public final class e01 implements wz0 {
    public final f01 HFMOOd6dn;
    public final f11 UgSSdblux;
    public final nw0 ezDzCv6;
    public final Context f6rOkeW;
    public final String l844Z;
    public final int pCMOplmOO;
    public final String ul9uLJUM;
    public final ExecutorService whjgU;

    public e01(Context context, ExecutorService executorService, zv0 zv0Var, nw0 nw0Var, f11 f11Var, f01 f01Var) {
        this.f6rOkeW = context;
        this.whjgU = executorService;
        this.ezDzCv6 = nw0Var;
        this.UgSSdblux = f11Var;
        this.HFMOOd6dn = f01Var;
        this.ul9uLJUM = zv0Var.EdgpIq();
        int DeqBrqJkz = zv0Var.DeqBrqJkz();
        if (DeqBrqJkz == 1) {
            mn1.f6rOkeW();
            throw null;
        }
        this.pCMOplmOO = EffectDef_SzY3wFc.Nz1TwXGk(DeqBrqJkz - 2);
        this.l844Z = zv0Var.vm8bbaTX().wG8XtF();
    }

    public static fx0 whjgU(int i) {
        ex0 YjE2wtb2 = fx0.YjE2wtb2();
        YjE2wtb2.UgSSdblux(i);
        return (fx0) YjE2wtb2.ezDzCv6();
    }

    @Override // defpackage.wz0
    public final h2YQEP f6rOkeW() {
        int i;
        v7 nccOKIk2y = w7.nccOKIk2y();
        byte[] rDKpR1 = EffectDef_swMCD5Wa.rDKpR1();
        nm1 nm1Var = pm1.AAWjF6fH;
        final int i2 = 0;
        nm1 efpUr = pm1.efpUr(rDKpR1, 0, rDKpR1.length);
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).efpUr(efpUr);
        long j = Build.VERSION.SDK_INT;
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).wG8XtF(j);
        String str = Build.MODEL;
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).YjE2wtb2(str);
        Context context = this.f6rOkeW;
        String packageName = context.getPackageName();
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).wDcZsq(packageName);
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).JDp16(i);
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).rDKpR1(this.ul9uLJUM);
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).lfEweIeJ(3);
        nccOKIk2y.whjgU();
        ((w7) nccOKIk2y.AAWjF6fH).j8bBm6Bc(this.pCMOplmOO);
        byte[] whjgU = ((w7) nccOKIk2y.ezDzCv6()).whjgU();
        b61 b61Var = d61.l844Z;
        if (b61Var.whjgU != null) {
            b61Var = new b61(b61Var.f6rOkeW, (Character) null);
        }
        final int i3 = 2;
        h71 vnhhF08tq = PoseTrack_fr1.vnhhF08tq(v71.rj2oTU(this.ezDzCv6.f6rOkeW(Uri.parse(this.l844Z).buildUpon().appendQueryParameter("aspq", b61Var.HFMOOd6dn(whjgU.length, whjgU)).build().toString(), false, new byte[0], null)), new h21(this) { // from class: b01
            public final /* synthetic */ e01 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.h21
            public final Object apply(Object obj) {
                fx0 whjgU2;
                int i4 = i3;
                e01 e01Var = this.whjgU;
                switch (i4) {
                    case 0:
                        e01Var.UgSSdblux.whjgU(20007);
                        return e01.whjgU(13);
                    case 1:
                        e01Var.UgSSdblux.whjgU(20008);
                        return e01.whjgU(13);
                    default:
                        mw0 mw0Var = (mw0) obj;
                        f11 f11Var = e01Var.UgSSdblux;
                        if (mw0Var.f6rOkeW != 200) {
                            f11Var.ezDzCv6(20003, new String(EffectDef_swMCD5Wa.rDKpR1(), StandardCharsets.UTF_8));
                            return e01.whjgU(7);
                        }
                        try {
                            String str2 = new String(mw0Var.whjgU);
                            if (TextUtils.isEmpty(str2)) {
                                f11Var.whjgU(20004);
                                whjgU2 = e01.whjgU(8);
                            } else {
                                x7 wG8XtF = x7.wG8XtF(EffectDef_z3JbSK.v1apS(str2, true), xm1.f6rOkeW());
                                if (wG8XtF.nccOKIk2y().wG8XtF() && wG8XtF.nccOKIk2y().nccOKIk2y()) {
                                    if (e01Var.HFMOOd6dn.f6rOkeW(wG8XtF)) {
                                        ex0 YjE2wtb2 = fx0.YjE2wtb2();
                                        gx0 rDKpR12 = hx0.rDKpR1();
                                        j8 efpUr2 = wG8XtF.nccOKIk2y().efpUr();
                                        rDKpR12.whjgU();
                                        ((hx0) rDKpR12.AAWjF6fH).Nz1TwXGk(efpUr2);
                                        List efpUr3 = wG8XtF.efpUr();
                                        rDKpR12.whjgU();
                                        ((hx0) rDKpR12.AAWjF6fH).BeCsUfuE((in1) efpUr3);
                                        hx0 hx0Var = (hx0) rDKpR12.ezDzCv6();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).wDcZsq(hx0Var);
                                        pm1 YjE2wtb22 = wG8XtF.nccOKIk2y().YjE2wtb2();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).JDp16(YjE2wtb22);
                                        YjE2wtb2.UgSSdblux(2);
                                        whjgU2 = (fx0) YjE2wtb2.ezDzCv6();
                                    } else {
                                        f11Var.whjgU(20006);
                                        whjgU2 = e01.whjgU(12);
                                    }
                                }
                                f11Var.whjgU(20004);
                                whjgU2 = e01.whjgU(8);
                            }
                            return whjgU2;
                        } catch (Throwable th) {
                            f11Var.ul9uLJUM(20005, th);
                            return e01.whjgU(6);
                        }
                }
            }
        }, this.whjgU);
        h21 h21Var = new h21(this) { // from class: b01
            public final /* synthetic */ e01 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.h21
            public final Object apply(Object obj) {
                fx0 whjgU2;
                int i4 = i2;
                e01 e01Var = this.whjgU;
                switch (i4) {
                    case 0:
                        e01Var.UgSSdblux.whjgU(20007);
                        return e01.whjgU(13);
                    case 1:
                        e01Var.UgSSdblux.whjgU(20008);
                        return e01.whjgU(13);
                    default:
                        mw0 mw0Var = (mw0) obj;
                        f11 f11Var = e01Var.UgSSdblux;
                        if (mw0Var.f6rOkeW != 200) {
                            f11Var.ezDzCv6(20003, new String(EffectDef_swMCD5Wa.rDKpR1(), StandardCharsets.UTF_8));
                            return e01.whjgU(7);
                        }
                        try {
                            String str2 = new String(mw0Var.whjgU);
                            if (TextUtils.isEmpty(str2)) {
                                f11Var.whjgU(20004);
                                whjgU2 = e01.whjgU(8);
                            } else {
                                x7 wG8XtF = x7.wG8XtF(EffectDef_z3JbSK.v1apS(str2, true), xm1.f6rOkeW());
                                if (wG8XtF.nccOKIk2y().wG8XtF() && wG8XtF.nccOKIk2y().nccOKIk2y()) {
                                    if (e01Var.HFMOOd6dn.f6rOkeW(wG8XtF)) {
                                        ex0 YjE2wtb2 = fx0.YjE2wtb2();
                                        gx0 rDKpR12 = hx0.rDKpR1();
                                        j8 efpUr2 = wG8XtF.nccOKIk2y().efpUr();
                                        rDKpR12.whjgU();
                                        ((hx0) rDKpR12.AAWjF6fH).Nz1TwXGk(efpUr2);
                                        List efpUr3 = wG8XtF.efpUr();
                                        rDKpR12.whjgU();
                                        ((hx0) rDKpR12.AAWjF6fH).BeCsUfuE((in1) efpUr3);
                                        hx0 hx0Var = (hx0) rDKpR12.ezDzCv6();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).wDcZsq(hx0Var);
                                        pm1 YjE2wtb22 = wG8XtF.nccOKIk2y().YjE2wtb2();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).JDp16(YjE2wtb22);
                                        YjE2wtb2.UgSSdblux(2);
                                        whjgU2 = (fx0) YjE2wtb2.ezDzCv6();
                                    } else {
                                        f11Var.whjgU(20006);
                                        whjgU2 = e01.whjgU(12);
                                    }
                                }
                                f11Var.whjgU(20004);
                                whjgU2 = e01.whjgU(8);
                            }
                            return whjgU2;
                        } catch (Throwable th) {
                            f11Var.ul9uLJUM(20005, th);
                            return e01.whjgU(6);
                        }
                }
            }
        };
        t71 t71Var = t71.ADIKda;
        final int i4 = 1;
        r61 jFnKp = PoseTrack_fr1.jFnKp(PoseTrack_fr1.jFnKp(vnhhF08tq, UnknownHostException.class, h21Var, t71Var), SocketException.class, new h21(this) { // from class: b01
            public final /* synthetic */ e01 whjgU;

            {
                this.whjgU = this;
            }

            @Override // defpackage.h21
            public final Object apply(Object obj) {
                fx0 whjgU2;
                int i42 = i4;
                e01 e01Var = this.whjgU;
                switch (i42) {
                    case 0:
                        e01Var.UgSSdblux.whjgU(20007);
                        return e01.whjgU(13);
                    case 1:
                        e01Var.UgSSdblux.whjgU(20008);
                        return e01.whjgU(13);
                    default:
                        mw0 mw0Var = (mw0) obj;
                        f11 f11Var = e01Var.UgSSdblux;
                        if (mw0Var.f6rOkeW != 200) {
                            f11Var.ezDzCv6(20003, new String(EffectDef_swMCD5Wa.rDKpR1(), StandardCharsets.UTF_8));
                            return e01.whjgU(7);
                        }
                        try {
                            String str2 = new String(mw0Var.whjgU);
                            if (TextUtils.isEmpty(str2)) {
                                f11Var.whjgU(20004);
                                whjgU2 = e01.whjgU(8);
                            } else {
                                x7 wG8XtF = x7.wG8XtF(EffectDef_z3JbSK.v1apS(str2, true), xm1.f6rOkeW());
                                if (wG8XtF.nccOKIk2y().wG8XtF() && wG8XtF.nccOKIk2y().nccOKIk2y()) {
                                    if (e01Var.HFMOOd6dn.f6rOkeW(wG8XtF)) {
                                        ex0 YjE2wtb2 = fx0.YjE2wtb2();
                                        gx0 rDKpR12 = hx0.rDKpR1();
                                        j8 efpUr2 = wG8XtF.nccOKIk2y().efpUr();
                                        rDKpR12.whjgU();
                                        ((hx0) rDKpR12.AAWjF6fH).Nz1TwXGk(efpUr2);
                                        List efpUr3 = wG8XtF.efpUr();
                                        rDKpR12.whjgU();
                                        ((hx0) rDKpR12.AAWjF6fH).BeCsUfuE((in1) efpUr3);
                                        hx0 hx0Var = (hx0) rDKpR12.ezDzCv6();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).wDcZsq(hx0Var);
                                        pm1 YjE2wtb22 = wG8XtF.nccOKIk2y().YjE2wtb2();
                                        YjE2wtb2.whjgU();
                                        ((fx0) YjE2wtb2.AAWjF6fH).JDp16(YjE2wtb22);
                                        YjE2wtb2.UgSSdblux(2);
                                        whjgU2 = (fx0) YjE2wtb2.ezDzCv6();
                                    } else {
                                        f11Var.whjgU(20006);
                                        whjgU2 = e01.whjgU(12);
                                    }
                                }
                                f11Var.whjgU(20004);
                                whjgU2 = e01.whjgU(8);
                            }
                            return whjgU2;
                        } catch (Throwable th) {
                            f11Var.ul9uLJUM(20005, th);
                            return e01.whjgU(6);
                        }
                }
            }
        }, t71Var);
        this.UgSSdblux.l844Z(20002, jFnKp);
        return jFnKp;
    }
}
