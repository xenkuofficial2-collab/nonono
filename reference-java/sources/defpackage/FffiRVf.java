package defpackage;

import android.util.Log;
import java.Ads_io.IOException;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class FffiRVf {
    public boolean AAWjF6fH;
    public boolean ADIKda;
    public final URTwCe9Pt HFMOOd6dn;
    public String QVd7WzeM;
    public final bxnM0L6 UgSSdblux;
    public final NamvrZPeG ezDzCv6;
    public final stpJc1iok f6rOkeW;
    public final GyiDYV3 l844Z;
    public ZRybOs pCMOplmOO;
    public final XtwijCz6z ul9uLJUM;
    public final pTk0s0 whjgU;

    public FffiRVf(stpJc1iok stpjc1iok, pTk0s0 ptk0s0, NamvrZPeG namvrZPeG, XtwijCz6z xtwijCz6z, GyiDYV3 gyiDYV3, bxnM0L6 bxnm0l6, URTwCe9Pt uRTwCe9Pt) {
        stpjc1iok.getClass();
        ptk0s0.getClass();
        namvrZPeG.getClass();
        xtwijCz6z.getClass();
        gyiDYV3.getClass();
        bxnm0l6.getClass();
        uRTwCe9Pt.getClass();
        this.f6rOkeW = stpjc1iok;
        this.whjgU = ptk0s0;
        this.ezDzCv6 = namvrZPeG;
        this.ul9uLJUM = xtwijCz6z;
        this.l844Z = gyiDYV3;
        this.UgSSdblux = bxnm0l6;
        this.HFMOOd6dn = uRTwCe9Pt;
        this.QVd7WzeM = "";
        EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(uRTwCe9Pt), null, null, new fhDxA(this, null, 0), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f6rOkeW(FffiRVf fffiRVf, String str, BLhEzjRR bLhEzjRR, Skjdi skjdi) {
        kTfas ktfas;
        int i;
        if (skjdi instanceof kTfas) {
            ktfas = (kTfas) skjdi;
            int i2 = ktfas.yzolvGg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ktfas.yzolvGg = i2 - Integer.MIN_VALUE;
                Object obj = ktfas.QVd7WzeM;
                cHVQD chvqd = cHVQD.ADIKda;
                i = ktfas.yzolvGg;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (EffectDef_kpF3wsvz.efpUr(fffiRVf.QVd7WzeM, str)) {
                        return RHta768t.f6rOkeW;
                    }
                    fffiRVf.QVd7WzeM = str;
                    XpT5l xpT5l = XpT5l.f6rOkeW;
                    ktfas.ADIKda = str;
                    ktfas.AAWjF6fH = bLhEzjRR;
                    ktfas.yzolvGg = 1;
                    obj = xpT5l.whjgU(ktfas);
                    if (obj == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bLhEzjRR = ktfas.AAWjF6fH;
                    str = ktfas.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                for (fcNDybMR fcndybmr : ((Map) obj).values()) {
                    DcQ63 dcQ63 = new DcQ63(str);
                    fcndybmr.getClass();
                    Objects.toString(dcQ63);
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    GLRender_lv1 lv1Var = fcndybmr.whjgU;
                    synchronized (lv1Var) {
                        if (!Objects.equals((String) lv1Var.ETXmI, str)) {
                            Ads_VXsn68o vXsn68o = (Ads_VXsn68o) lv1Var.AAWjF6fH;
                            String str2 = (String) lv1Var.QVd7WzeM;
                            if (str2 != null) {
                                try {
                                    vXsn68o.ezDzCv6(str2, "aqs.".concat(str)).createNewFile();
                                } catch (IOException unused) {
                                }
                            }
                            lv1Var.ETXmI = str;
                        }
                    }
                    int ordinal = bLhEzjRR.ordinal();
                    if (ordinal == 0) {
                        pM7cIXOB.ADIKda.toString();
                    } else {
                        if (ordinal != 1) {
                            Analytics_hLre3N.ADIKda();
                            return null;
                        }
                        pM7cIXOB.ADIKda.toString();
                    }
                }
                return RHta768t.f6rOkeW;
            }
        }
        ktfas = new kTfas(fffiRVf, skjdi);
        Object obj2 = ktfas.QVd7WzeM;
        cHVQD chvqd2 = cHVQD.ADIKda;
        i = ktfas.yzolvGg;
        if (i != 0) {
        }
        while (r5.hasNext()) {
        }
        return RHta768t.f6rOkeW;
    }

    public final void ezDzCv6() {
        this.ADIKda = true;
        ZRybOs zRybOs = this.pCMOplmOO;
        if (zRybOs == null) {
            this.AAWjF6fH = true;
            return;
        }
        Skjdi skjdi = null;
        if (zRybOs == null) {
            EffectDef_kpF3wsvz.IlzY9q("localSessionData");
            throw null;
        }
        this.UgSSdblux.f6rOkeW();
        if (l844Z(zRybOs) || ul9uLJUM(zRybOs)) {
            EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(this.HFMOOd6dn), null, null, new Graphics_cGuGna(this, zRybOs, skjdi, 14), 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (defpackage.c7YK6F.ul9uLJUM(UI_r6) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (defpackage.c7YK6F.ul9uLJUM(UI_r6) == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l844Z(ZRybOs zRybOs) {
        long udFZ2CUi;
        C31iUC8 c31iUC8 = zRybOs.whjgU;
        NmB4VKq nmB4VKq = zRybOs.f6rOkeW;
        if (c31iUC8 == null) {
            String str = nmB4VKq.f6rOkeW;
            return false;
        }
        this.ul9uLJUM.getClass();
        C31iUC8 f6rOkeW = XtwijCz6z.f6rOkeW();
        int i = c7YK6F.ETXmI;
        long NypfFTf = GLRender_Nah0nt.NypfFTf(f6rOkeW.f6rOkeW - c31iUC8.f6rOkeW, r4kX6uByy.MILLISECONDS);
        stpJc1iok stpjc1iok = this.f6rOkeW;
        c7YK6F ezDzCv6 = stpjc1iok.f6rOkeW.ezDzCv6();
        if (ezDzCv6 != null) {
            udFZ2CUi = ezDzCv6.ADIKda;
            if (udFZ2CUi > 0) {
            }
        }
        c7YK6F ezDzCv62 = stpjc1iok.whjgU.ezDzCv6();
        if (ezDzCv62 != null) {
            udFZ2CUi = ezDzCv62.ADIKda;
            if (udFZ2CUi > 0) {
            }
        }
        udFZ2CUi = GLRender_Nah0nt.udFZ2CUi(30, r4kX6uByy.MINUTES);
        boolean Ads_z = c7YK6F.ezDzCv6(NypfFTf, udFZ2CUi) > 0;
        if (Ads_z) {
            String str2 = nmB4VKq.f6rOkeW;
        }
        return Ads_z;
    }

    public final boolean ul9uLJUM(ZRybOs zRybOs) {
        Map map = zRybOs.ezDzCv6;
        boolean Ads_z = true;
        bxnM0L6 bxnm0l6 = this.UgSSdblux;
        if (map == null) {
            bxnm0l6.f6rOkeW();
            return true;
        }
        bxnm0l6.getClass();
        b0tV8Cvv b0tv8cvv = (b0tV8Cvv) map.get(bxnm0l6.f6rOkeW());
        if (b0tv8cvv != null && b0tv8cvv.f6rOkeW == bxnm0l6.ezDzCv6 && EffectDef_kpF3wsvz.efpUr(b0tv8cvv.whjgU, (String) bxnm0l6.ul9uLJUM.getValue())) {
            Ads_z = false;
        }
        if (Ads_z) {
            bxnm0l6.f6rOkeW();
        }
        return Ads_z;
    }

    public final void whjgU() {
        this.ADIKda = false;
        if (this.pCMOplmOO == null) {
            return;
        }
        this.UgSSdblux.f6rOkeW();
        EffectDef_kpF3wsvz.udFZ2CUi(EffectDef_VVuLd.whjgU(this.HFMOOd6dn), null, null, new fhDxA(this, null, 1), 3);
    }
}
