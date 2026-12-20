package defpackage;

import android.os.Build;
import java.util.Map;
import kotlinx.coroutines.sync.Mutex;

/* loaded from: classes2.dex */
public final class Analytics_UYw0d implements fH2cjp3o {
    public static final int HFMOOd6dn;
    public static final DataModel_eQlr9C pCMOplmOO;
    public final IIKfq5vsI UgSSdblux;
    public final hCgRkHszV ezDzCv6;
    public final XtwijCz6z f6rOkeW;
    public final TvLxgeYn l844Z;
    public final Analytics_Os0hQh ul9uLJUM;
    public final oPISZ whjgU;

    static {
        int i = c7YK6F.ETXmI;
        HFMOOd6dn = (int) c7YK6F.l844Z(GLRender_Nah0nt.udFZ2CUi(24, r4kX6uByy.HOURS), r4kX6uByy.SECONDS);
        pCMOplmOO = new DataModel_eQlr9C("com/google/firebase/sessions//");
    }

    public Analytics_UYw0d(XtwijCz6z xtwijCz6z, oPISZ opisz, hCgRkHszV hcgrkhszv, Analytics_Os0hQh os0hQh, TvLxgeYn tvLxgeYn) {
        xtwijCz6z.getClass();
        opisz.getClass();
        hcgrkhszv.getClass();
        os0hQh.getClass();
        tvLxgeYn.getClass();
        this.f6rOkeW = xtwijCz6z;
        this.whjgU = opisz;
        this.ezDzCv6 = hcgrkhszv;
        this.ul9uLJUM = os0hQh;
        this.l844Z = tvLxgeYn;
        this.UgSSdblux = new IIKfq5vsI();
    }

    @Override // defpackage.fH2cjp3o
    public final c7YK6F ezDzCv6() {
        Integer num = this.l844Z.f6rOkeW().ezDzCv6;
        if (num == null) {
            return null;
        }
        int i = c7YK6F.ETXmI;
        return new c7YK6F(GLRender_Nah0nt.udFZ2CUi(num.intValue(), r4kX6uByy.SECONDS));
    }

    @Override // defpackage.fH2cjp3o
    public final Boolean f6rOkeW() {
        return this.l844Z.f6rOkeW().f6rOkeW;
    }

    @Override // defpackage.fH2cjp3o
    public final Double ul9uLJUM() {
        return this.l844Z.f6rOkeW().whjgU;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0071, code lost:
    
        if (r1.l844Z(r3) == r11) goto L51;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a6 A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:25:0x0048, B:26:0x0096, B:30:0x00a6), top: B:24:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081 A[Catch: all -> 0x0134, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0134, blocks: (B:41:0x0075, B:45:0x0081), top: B:40:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Type inference failed for: r4v11, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // defpackage.fH2cjp3o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object whjgU(Skjdi skjdi) {
        NqKsu56ZG nqKsu56ZG;
        int i;
        TvLxgeYn tvLxgeYn;
        IIKfq5vsI iIKfq5vsI;
        Mutex mutex;
        Mutex mutex2;
        String str;
        try {
            if (skjdi instanceof NqKsu56ZG) {
                nqKsu56ZG = (NqKsu56ZG) skjdi;
                int i2 = nqKsu56ZG.ETXmI;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    nqKsu56ZG.ETXmI = i2 - Integer.MIN_VALUE;
                    Object obj = nqKsu56ZG.AAWjF6fH;
                    i = nqKsu56ZG.ETXmI;
                    tvLxgeYn = this.l844Z;
                    int i3 = 2;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    Skjdi skjdi2 = null;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = this.UgSSdblux;
                        if (!iIKfq5vsI.ul9uLJUM() && !tvLxgeYn.whjgU()) {
                            return rHta768t;
                        }
                        nqKsu56ZG.ADIKda = iIKfq5vsI;
                        nqKsu56ZG.ETXmI = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                mutex = nqKsu56ZG.ADIKda;
                                try {
                                    UI_s6jImW7A.rGxYDgGQl(obj);
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return rHta768t;
                                } catch (Throwable th) {
                                    th = th;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    throw th;
                                }
                            }
                            mutex2 = nqKsu56ZG.ADIKda;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                str = ((Olqqe) obj).f6rOkeW;
                                if (!str.equals("")) {
                                    ((IIKfq5vsI) mutex2).pCMOplmOO(null);
                                    return rHta768t;
                                }
                                DataModel_yluye yluyeVar = new DataModel_yluye("X-Crashlytics-Installation-ID", str);
                                String str2 = Build.MANUFACTURER + Build.MODEL;
                                DataModel_eQlr9C eqlr9c = pCMOplmOO;
                                DataModel_yluye yluyeVar2 = new DataModel_yluye("X-Crashlytics-Device-Model", eqlr9c.UgSSdblux(str2, ""));
                                String str3 = Build.VERSION.INCREMENTAL;
                                str3.getClass();
                                DataModel_yluye yluyeVar3 = new DataModel_yluye("X-Crashlytics-OS-Build-Version", eqlr9c.UgSSdblux(str3, ""));
                                String str4 = Build.VERSION.RELEASE;
                                str4.getClass();
                                DataModel_yluye yluyeVar4 = new DataModel_yluye("X-Crashlytics-OS-Display-Version", eqlr9c.UgSSdblux(str4, ""));
                                this.ezDzCv6.getClass();
                                Map VIhQS3 = P70L5.VIhQS3(yluyeVar, yluyeVar2, yluyeVar3, yluyeVar4, new DataModel_yluye("X-Crashlytics-API-Client-Version", "3.0.7"));
                                Analytics_Os0hQh os0hQh = this.ul9uLJUM;
                                Graphics_cGuGna cgugna = new Graphics_cGuGna(this, skjdi2, 10);
                                QNWcsaL3 qNWcsaL3 = new QNWcsaL3(i3, skjdi2, i3);
                                nqKsu56ZG.ADIKda = mutex2;
                                nqKsu56ZG.ETXmI = 3;
                                Object K54fJgGL = EffectDef_kpF3wsvz.K54fJgGL(os0hQh.whjgU, new S0zrp61M(os0hQh, VIhQS3, cgugna, qNWcsaL3, null, 19), nqKsu56ZG);
                                if (K54fJgGL != chvqd) {
                                    K54fJgGL = rHta768t;
                                }
                                if (K54fJgGL != chvqd) {
                                    mutex = mutex2;
                                    ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                    return rHta768t;
                                }
                                return chvqd;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex = mutex2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        ?? r4 = nqKsu56ZG.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r4;
                    }
                    if (tvLxgeYn.whjgU()) {
                        iIKfq5vsI.pCMOplmOO(null);
                        return rHta768t;
                    }
                    Model3D_ts1 ts1Var = Olqqe.ezDzCv6;
                    oPISZ opisz = this.whjgU;
                    nqKsu56ZG.ADIKda = iIKfq5vsI;
                    nqKsu56ZG.ETXmI = 2;
                    Object ETXmI = ts1Var.ETXmI(opisz, nqKsu56ZG);
                    if (ETXmI != chvqd) {
                        mutex2 = iIKfq5vsI;
                        obj = ETXmI;
                        str = ((Olqqe) obj).f6rOkeW;
                        if (!str.equals("")) {
                        }
                    }
                    return chvqd;
                }
            }
            if (tvLxgeYn.whjgU()) {
            }
        } catch (Throwable th3) {
            th = th3;
            mutex = iIKfq5vsI;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        nqKsu56ZG = new NqKsu56ZG(this, (ZoQjxgQI) skjdi);
        Object obj2 = nqKsu56ZG.AAWjF6fH;
        i = nqKsu56ZG.ETXmI;
        tvLxgeYn = this.l844Z;
        int i32 = 2;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        Skjdi skjdi22 = null;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }
}
