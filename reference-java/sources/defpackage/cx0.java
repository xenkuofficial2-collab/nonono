package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.Ads_io.IOException;
import java.Ads_io.PrintWriter;
import java.Ads_io.StringWriter;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes2.dex */
public final /* synthetic */ class cx0 implements Runnable {
    public final /* synthetic */ dx0 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ cx0(int i, dx0 dx0Var) {
        this.ADIKda = i;
        this.AAWjF6fH = dx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z2 z2Var;
        h41 O6GpiiET;
        int i;
        String str;
        StringWriter stringWriter;
        int i2 = 2;
        switch (this.ADIKda) {
            case 0:
                dx0 dx0Var = this.AAWjF6fH;
                if (!dx0Var.l844Z || dx0Var.ETXmI.getAndSet(true)) {
                    return;
                }
                Context context = dx0Var.f6rOkeW;
                String str2 = dx0Var.AAWjF6fH;
                int i3 = dx0Var.rGxYDgGQl;
                double d = dx0Var.ADIKda;
                long j = dx0Var.QVd7WzeM;
                Locale locale = Locale.getDefault();
                if (i3 == 1) {
                    mn1.f6rOkeW();
                    throw null;
                }
                int Nz1TwXGk = EffectDef_SzY3wFc.Nz1TwXGk(i3 - 2);
                z2 nccOKIk2y = a3.nccOKIk2y();
                long j2 = Build.VERSION.SDK_INT;
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).YjE2wtb2(j2);
                String str3 = Build.MODEL;
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).wDcZsq(str3);
                String language = locale.getLanguage();
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).JDp16(language);
                String country = locale.getCountry();
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).rDKpR1(country);
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).Nz1TwXGk(str2);
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).nxY6Wnl(Nz1TwXGk);
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).vnhhF08tq(3);
                String packageName = context.getPackageName();
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).lfEweIeJ(packageName);
                nccOKIk2y.whjgU();
                ((a3) nccOKIk2y.AAWjF6fH).jFnKp(j);
                if (d > 0.0d) {
                    long round = Math.round(1.0d / d);
                    nccOKIk2y.whjgU();
                    ((a3) nccOKIk2y.AAWjF6fH).BeCsUfuE(round);
                }
                PackageManager packageManager = context.getPackageManager();
                try {
                    long j3 = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                    nccOKIk2y.whjgU();
                    ((a3) nccOKIk2y.AAWjF6fH).j8bBm6Bc(j3);
                } catch (Exception unused) {
                }
                try {
                    if (packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                        i2 = 5;
                    } else if (packageManager.hasSystemFeature("android.hardware.type.watch")) {
                        i2 = 4;
                    } else if (packageManager.hasSystemFeature("android.hardware.type.pc")) {
                        i2 = 7;
                    } else {
                        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
                        if (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) {
                            i2 = 6;
                        }
                    }
                    nccOKIk2y.whjgU();
                    ((a3) nccOKIk2y.AAWjF6fH).DeqBrqJkz(i2);
                } catch (RuntimeException unused2) {
                }
                a3 a3Var = (a3) nccOKIk2y.ezDzCv6();
                synchronized (dx0Var.yzolvGg) {
                    dx0Var.K9OlLG.ul9uLJUM(a3Var);
                }
                return;
            default:
                dx0 dx0Var2 = this.AAWjF6fH;
                synchronized (dx0Var2.yzolvGg) {
                    z2 z2Var2 = dx0Var2.K9OlLG;
                    bn1 bn1Var = (bn1) z2Var2.ADIKda.v1apS(5, null);
                    boolean pCMOplmOO = z2Var2.AAWjF6fH.pCMOplmOO();
                    en1 en1Var = z2Var2.AAWjF6fH;
                    if (pCMOplmOO) {
                        en1Var.getClass();
                        bo1.whjgU.f6rOkeW(en1Var.getClass()).ezDzCv6(en1Var);
                        en1Var.ADIKda();
                        en1Var = z2Var2.AAWjF6fH;
                    }
                    bn1Var.AAWjF6fH = en1Var;
                    z2Var = (z2) bn1Var;
                }
                synchronized (dx0Var2.LyrUgTu) {
                    ArrayList arrayList = dx0Var2.VqSO4Lt;
                    O6GpiiET = h41.O6GpiiET(arrayList);
                    arrayList.clear();
                    dx0Var2.qLct9R1Ik = false;
                }
                int size = O6GpiiET.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    bx0 bx0Var = (bx0) O6GpiiET.get(i5);
                    if (i4 >= dx0Var2.HFMOOd6dn) {
                        dx0Var2.ezDzCv6((a3) z2Var.ezDzCv6());
                        z2Var.whjgU();
                        ((a3) z2Var.AAWjF6fH).wG8XtF();
                        i = 0;
                    } else {
                        i = i4;
                    }
                    m3 nccOKIk2y2 = n3.nccOKIk2y();
                    long j4 = bx0Var.f6rOkeW;
                    nccOKIk2y2.whjgU();
                    ((n3) nccOKIk2y2.AAWjF6fH).efpUr(j4);
                    long j5 = bx0Var.whjgU;
                    nccOKIk2y2.whjgU();
                    ((n3) nccOKIk2y2.AAWjF6fH).wG8XtF(j5);
                    long j6 = bx0Var.l844Z;
                    nccOKIk2y2.whjgU();
                    ((n3) nccOKIk2y2.AAWjF6fH).JDp16(j6);
                    String str4 = bx0Var.ul9uLJUM;
                    if (str4 != null) {
                        nccOKIk2y2.whjgU();
                        ((n3) nccOKIk2y2.AAWjF6fH).rDKpR1(str4);
                    }
                    Throwable th = bx0Var.ezDzCv6;
                    int i6 = th == null ? 2 : 3;
                    nccOKIk2y2.whjgU();
                    ((n3) nccOKIk2y2.AAWjF6fH).lfEweIeJ(i6);
                    if (th != null) {
                        String name = th.getClass().getName();
                        nccOKIk2y2.whjgU();
                        ((n3) nccOKIk2y2.AAWjF6fH).YjE2wtb2(name);
                        try {
                            stringWriter = new StringWriter();
                        } catch (IOException unused3) {
                            str = "";
                        }
                        try {
                            PrintWriter printWriter = new PrintWriter(stringWriter);
                            try {
                                th.printStackTrace(printWriter);
                                str = stringWriter.toString();
                                printWriter.close();
                                stringWriter.close();
                                nccOKIk2y2.whjgU();
                                ((n3) nccOKIk2y2.AAWjF6fH).wDcZsq(str);
                            } finally {
                                break;
                            }
                        } finally {
                        }
                    }
                    n3 n3Var = (n3) nccOKIk2y2.ezDzCv6();
                    z2Var.whjgU();
                    ((a3) z2Var.AAWjF6fH).efpUr(n3Var);
                    i5++;
                    i4 = i + 1;
                }
                if (i4 > 0) {
                    dx0Var2.ezDzCv6((a3) z2Var.ezDzCv6());
                    z2Var.whjgU();
                    ((a3) z2Var.AAWjF6fH).wG8XtF();
                    return;
                }
                return;
        }
    }
}
