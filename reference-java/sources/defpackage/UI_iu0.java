package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class UI_iu0 implements qo0, a70 {
    public static final Object LyrUgTu = new Object();
    public Object AAWjF6fH;
    public boolean ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public Object yzolvGg;

    public UI_iu0(Context context, c8 c8Var, wt0 wt0Var, boolean Ads_z) {
        this.ADIKda = false;
        this.AAWjF6fH = context;
        this.ETXmI = Integer.toString(c8Var.ADIKda);
        this.QVd7WzeM = context.getSharedPreferences("pcvmspf", 0);
        this.yzolvGg = wt0Var;
        this.ADIKda = Ads_z;
    }

    public static UI_iu0 UgSSdblux(rr0 rr0Var, tr0 tr0Var, vr0 vr0Var, vr0 vr0Var2, boolean Ads_z) {
        if (vr0Var == vr0.NONE) {
            Analytics_hLre3N.wZgCypW("Impression owner Net_is none");
            return null;
        }
        rr0 rr0Var2 = rr0.DEFINED_BY_JAVASCRIPT;
        vr0 vr0Var3 = vr0.NATIVE;
        if (rr0Var == rr0Var2 && vr0Var == vr0Var3) {
            Analytics_hLre3N.wZgCypW("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner Net_is JavaScript");
            return null;
        }
        if (tr0Var == tr0.DEFINED_BY_JAVASCRIPT && vr0Var == vr0Var3) {
            Analytics_hLre3N.wZgCypW("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner Net_is JavaScript");
            return null;
        }
        UI_iu0 iu0Var = new UI_iu0();
        iu0Var.ETXmI = rr0Var;
        iu0Var.yzolvGg = tr0Var;
        iu0Var.AAWjF6fH = vr0Var;
        iu0Var.QVd7WzeM = vr0Var2;
        iu0Var.ADIKda = Ads_z;
        return iu0Var;
    }

    public static String VqSO4Lt(d8 d8Var) {
        k8 lfEweIeJ = l8.lfEweIeJ();
        String nccOKIk2y = d8Var.nccOKIk2y().nccOKIk2y();
        lfEweIeJ.whjgU();
        ((l8) lfEweIeJ.AAWjF6fH).Nz1TwXGk(nccOKIk2y);
        String efpUr = d8Var.nccOKIk2y().efpUr();
        lfEweIeJ.whjgU();
        ((l8) lfEweIeJ.AAWjF6fH).IexGxNR(efpUr);
        long YjE2wtb2 = d8Var.nccOKIk2y().YjE2wtb2();
        lfEweIeJ.whjgU();
        ((l8) lfEweIeJ.AAWjF6fH).jFnKp(YjE2wtb2);
        long wDcZsq = d8Var.nccOKIk2y().wDcZsq();
        lfEweIeJ.whjgU();
        ((l8) lfEweIeJ.AAWjF6fH).HyZdy(wDcZsq);
        long wG8XtF = d8Var.nccOKIk2y().wG8XtF();
        lfEweIeJ.whjgU();
        ((l8) lfEweIeJ.AAWjF6fH).BeCsUfuE(wG8XtF);
        return EffectDef_uz.AAWjF6fH(((l8) lfEweIeJ.ezDzCv6()).whjgU());
    }

    public static String qLct9R1Ik(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        j5 nccOKIk2y = k5.nccOKIk2y();
        nccOKIk2y.whjgU();
        ((k5) nccOKIk2y.AAWjF6fH).wDcZsq(5);
        nm1 efpUr = pm1.efpUr(bArr, 0, bArr.length);
        nccOKIk2y.whjgU();
        ((k5) nccOKIk2y.AAWjF6fH).efpUr(efpUr);
        return Base64.encodeToString(((k5) nccOKIk2y.ezDzCv6()).whjgU(), 11);
    }

    public synchronized String AAWjF6fH(Context context, String str, View view, Activity activity) {
        byte[] rGxYDgGQl;
        try {
            HashMap ETXmI = ((lu0) this.ETXmI).ETXmI();
            ETXmI.put("f", "c");
            ETXmI.put("ctx", context);
            ETXmI.put("cs", str);
            ETXmI.put("aid", null);
            ETXmI.put("view", view);
            ETXmI.put("act", activity);
            rGxYDgGQl = rGxYDgGQl(ETXmI);
            if (this.ADIKda) {
                ETXmI.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return qLct9R1Ik(rGxYDgGQl);
    }

    public boolean ADIKda(d8 d8Var) {
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (LyrUgTu) {
            try {
                if (!Graphics_ucfY3hUbt.j8bBm6Bc(new File(ETXmI(d8Var.nccOKIk2y().nccOKIk2y()), "pcbc"), d8Var.wG8XtF().l844Z())) {
                    rj2oTU(4020, currentTimeMillis);
                    return false;
                }
                String VqSO4Lt = VqSO4Lt(d8Var);
                SharedPreferences.Editor edit = ((SharedPreferences) this.QVd7WzeM).edit();
                edit.putString("LATMTD".concat(String.valueOf((String) this.ETXmI)), VqSO4Lt);
                boolean commit = edit.commit();
                if (commit) {
                    rj2oTU(5015, currentTimeMillis);
                } else {
                    rj2oTU(4021, currentTimeMillis);
                }
                return commit;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public File ETXmI(String str) {
        return new File(new File(((Context) this.AAWjF6fH).getDir("pccache", 0), (String) this.ETXmI), str);
    }

    public boolean HFMOOd6dn(d8 d8Var, QU1NFV qu1nfv) {
        boolean Ads_z;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (LyrUgTu) {
            try {
                l8 O6GpiiET = O6GpiiET(1);
                String nccOKIk2y = d8Var.nccOKIk2y().nccOKIk2y();
                if (O6GpiiET != null && O6GpiiET.nccOKIk2y().equals(nccOKIk2y)) {
                    rj2oTU(4014, currentTimeMillis);
                    return false;
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                File ETXmI = ETXmI(nccOKIk2y);
                if (ETXmI.exists()) {
                    String str = true != ETXmI.isDirectory() ? "0" : "1";
                    String str2 = true != ETXmI.isFile() ? "0" : "1";
                    StringBuilder sb = new StringBuilder(7);
                    sb.append("d:");
                    sb.append(str);
                    sb.append(",f:");
                    sb.append(str2);
                    ((wt0) this.yzolvGg).ezDzCv6(4023, currentTimeMillis2, sb.toString());
                    rj2oTU(4015, currentTimeMillis2);
                } else if (!ETXmI.mkdirs()) {
                    ((wt0) this.yzolvGg).ezDzCv6(4024, currentTimeMillis2, "cw:".concat(true != ETXmI.canWrite() ? "0" : "1"));
                    rj2oTU(4015, currentTimeMillis2);
                    return false;
                }
                File ETXmI2 = ETXmI(nccOKIk2y);
                File file = new File(ETXmI2, "pcam.jar");
                File file2 = new File(ETXmI2, "pcbc");
                if (!Graphics_ucfY3hUbt.j8bBm6Bc(file, d8Var.efpUr().l844Z())) {
                    rj2oTU(4016, currentTimeMillis);
                    return false;
                }
                if (!Graphics_ucfY3hUbt.j8bBm6Bc(file2, d8Var.wG8XtF().l844Z())) {
                    rj2oTU(4017, currentTimeMillis);
                    return false;
                }
                if (qu1nfv != null) {
                    try {
                        Ads_z = ct0.f6rOkeW(file);
                    } catch (GeneralSecurityException unused) {
                        Ads_z = false;
                    }
                    if (!Ads_z) {
                        rj2oTU(4018, currentTimeMillis);
                        Graphics_ucfY3hUbt.HyZdy(ETXmI2);
                        return false;
                    }
                }
                String VqSO4Lt = VqSO4Lt(d8Var);
                long currentTimeMillis3 = System.currentTimeMillis();
                SharedPreferences sharedPreferences = (SharedPreferences) this.QVd7WzeM;
                String string = sharedPreferences.getString("LATMTD".concat(String.valueOf((String) this.ETXmI)), null);
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString("LATMTD".concat(String.valueOf((String) this.ETXmI)), VqSO4Lt);
                if (string != null) {
                    edit.putString("FBAMTD".concat(String.valueOf((String) this.ETXmI)), string);
                }
                if (!edit.commit()) {
                    rj2oTU(4019, currentTimeMillis3);
                    return false;
                }
                HashSet hashSet = new HashSet();
                l8 O6GpiiET2 = O6GpiiET(1);
                if (O6GpiiET2 != null) {
                    hashSet.add(O6GpiiET2.nccOKIk2y());
                }
                l8 O6GpiiET3 = O6GpiiET(2);
                if (O6GpiiET3 != null) {
                    hashSet.add(O6GpiiET3.nccOKIk2y());
                }
                for (File file3 : new File(((Context) this.AAWjF6fH).getDir("pccache", 0), (String) this.ETXmI).listFiles()) {
                    if (!hashSet.contains(file3.getName())) {
                        Graphics_ucfY3hUbt.HyZdy(file3);
                    }
                }
                rj2oTU(5014, currentTimeMillis);
                return true;
            } finally {
            }
        }
    }

    public synchronized int K9OlLG() {
        Object obj;
        try {
            obj = this.AAWjF6fH;
        } catch (Exception e) {
            throw new ju0(2006, e);
        }
        return ((Integer) obj.getClass().getDeclaredMethod("lcs", null).invoke(obj, null)).intValue();
    }

    public synchronized void LyrUgTu() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Object obj = this.AAWjF6fH;
            obj.getClass().getDeclaredMethod("close", null).invoke(obj, null);
            ((dt0) this.yzolvGg).whjgU(3001, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new ju0(2003, e);
        }
    }

    public l8 O6GpiiET(int i) {
        xm1 f6rOkeW;
        SharedPreferences sharedPreferences = (SharedPreferences) this.QVd7WzeM;
        String str = (String) this.ETXmI;
        String string = i == 1 ? sharedPreferences.getString("LATMTD".concat(String.valueOf(str)), null) : sharedPreferences.getString("FBAMTD".concat(String.valueOf(str)), null);
        if (string != null) {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                byte[] udFZ2CUi = EffectDef_uz.udFZ2CUi(string);
                nm1 efpUr = pm1.efpUr(udFZ2CUi, 0, udFZ2CUi.length);
                if (this.ADIKda) {
                    xm1 xm1Var = xm1.f6rOkeW;
                    int i2 = jm1.f6rOkeW;
                    f6rOkeW = xm1.whjgU;
                } else {
                    f6rOkeW = xm1.f6rOkeW();
                }
                return l8.rDKpR1(efpUr, f6rOkeW);
            } catch (NullPointerException unused) {
                this.rj2oTU(2029, currentTimeMillis);
            } catch (RuntimeException unused2) {
                this.rj2oTU(2032, currentTimeMillis);
            } catch (pn1 unused3) {
            }
        }
        return null;
    }

    public synchronized void QVd7WzeM(MotionEvent motionEvent) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            HashMap whjgU = ((lu0) this.ETXmI).whjgU();
            whjgU.put("aid", null);
            whjgU.put("evt", motionEvent);
            Object obj = this.AAWjF6fH;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, whjgU);
            ((dt0) this.yzolvGg).whjgU(3003, System.currentTimeMillis() - currentTimeMillis);
        } catch (Exception e) {
            throw new ju0(2005, e);
        }
    }

    public ViewParent ezDzCv6(int i) {
        if (i == 0) {
            return (ViewParent) this.AAWjF6fH;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.QVd7WzeM;
    }

    public boolean f6rOkeW(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent ezDzCv6;
        int i4;
        int i5;
        NestedScrollView nestedScrollView = (NestedScrollView) this.ETXmI;
        if (!this.ADIKda || (ezDzCv6 = ezDzCv6(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (((int[]) this.yzolvGg) == null) {
                this.yzolvGg = new int[2];
            }
            iArr = (int[]) this.yzolvGg;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (ezDzCv6 instanceof UI_BSqCq) {
            ((UI_BSqCq) ezDzCv6).l844Z(i, i2, i3, iArr);
        } else if (i3 == 0) {
            try {
                ezDzCv6.onNestedPreScroll(nestedScrollView, i, i2, iArr);
            } catch (AbstractMethodError unused) {
                Objects.toString(ezDzCv6);
            }
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public synchronized String l844Z(Context context) {
        byte[] rGxYDgGQl;
        try {
            HashMap ul9uLJUM = ((lu0) this.ETXmI).ul9uLJUM();
            ul9uLJUM.put("f", "q");
            ul9uLJUM.put("ctx", context);
            ul9uLJUM.put("aid", null);
            rGxYDgGQl = rGxYDgGQl(ul9uLJUM);
            if (this.ADIKda) {
                ul9uLJUM.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return qLct9R1Ik(rGxYDgGQl);
    }

    public synchronized String pCMOplmOO(Context context, View view, Activity activity) {
        byte[] rGxYDgGQl;
        try {
            HashMap UgSSdblux = ((lu0) this.ETXmI).UgSSdblux();
            UgSSdblux.put("f", "v");
            UgSSdblux.put("ctx", context);
            UgSSdblux.put("aid", null);
            UgSSdblux.put("view", view);
            UgSSdblux.put("act", activity);
            rGxYDgGQl = rGxYDgGQl(UgSSdblux);
            if (this.ADIKda) {
                UgSSdblux.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
        return qLct9R1Ik(rGxYDgGQl);
    }

    public synchronized byte[] rGxYDgGQl(Map map) {
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.AAWjF6fH;
        } catch (Exception e) {
            ((dt0) this.yzolvGg).ezDzCv6(2007, System.currentTimeMillis() - currentTimeMillis, e);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map);
    }

    public void rj2oTU(int i, long j) {
        ((wt0) this.yzolvGg).HFMOOd6dn(i, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int ul9uLJUM(WorkMgr_kKz4q kkz4q, Graphics_x1Yof7A x1yof7a, boolean Ads_z) {
        Object[] objArr;
        int i;
        int i2;
        xfhvHLAM xfhvhlam = (xfhvHLAM) this.QVd7WzeM;
        G0TDE g0tde = (G0TDE) this.yzolvGg;
        if (this.ADIKda) {
            return 0;
        }
        try {
            this.ADIKda = true;
            JFQRMx LyrUgTu2 = ((WorkMgr_ODfsaj) this.ETXmI).LyrUgTu(kkz4q, x1yof7a);
            Zrgxi zrgxi = (Zrgxi) LyrUgTu2.QVd7WzeM;
            int UgSSdblux = zrgxi.UgSSdblux();
            for (int i3 = 0; i3 < UgSSdblux; i3++) {
                NwW454 nwW454 = (NwW454) zrgxi.HFMOOd6dn(i3);
                if (!nwW454.ul9uLJUM && !nwW454.pCMOplmOO) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int UgSSdblux2 = zrgxi.UgSSdblux();
            for (int i4 = 0; i4 < UgSSdblux2; i4++) {
                NwW454 nwW4542 = (NwW454) zrgxi.HFMOOd6dn(i4);
                if (objArr != false || EffectDef_AzTh91e.yzolvGg(nwW4542)) {
                    ((MKA2OqNGg) this.AAWjF6fH).efpUr(nwW4542.ezDzCv6, (G0TDE) this.yzolvGg, nwW4542.ADIKda, true);
                    if (!g0tde.ADIKda.HFMOOd6dn()) {
                        xfhvhlam.f6rOkeW(nwW4542.f6rOkeW, g0tde, EffectDef_AzTh91e.yzolvGg(nwW4542));
                        g0tde.clear();
                    }
                }
            }
            boolean whjgU = xfhvhlam.whjgU(LyrUgTu2, Ads_z);
            if (!LyrUgTu2.AAWjF6fH) {
                int UgSSdblux3 = zrgxi.UgSSdblux();
                for (int i5 = 0; i5 < UgSSdblux3; i5++) {
                    NwW454 nwW4543 = (NwW454) zrgxi.HFMOOd6dn(i5);
                    if (!GXIrryl0.ul9uLJUM(EffectDef_AzTh91e.udFZ2CUi(nwW4543, true), 0L) && nwW4543.whjgU()) {
                        i = 1;
                        break;
                    }
                }
            }
            i = 0;
            int UgSSdblux4 = zrgxi.UgSSdblux();
            int i6 = 0;
            while (true) {
                if (i6 >= UgSSdblux4) {
                    i2 = 0;
                    break;
                }
                if (((NwW454) zrgxi.HFMOOd6dn(i6)).whjgU()) {
                    i2 = 1;
                    break;
                }
                i6++;
            }
            int i7 = (whjgU ? 1 : 0) | (i << 1) | (i2 << 2);
            this.ADIKda = false;
            return i7;
        } catch (Throwable th) {
            this.ADIKda = false;
            throw th;
        }
    }

    @Override // defpackage.qo0
    public Object wZgCypW(Object obj) {
        long j;
        long j2;
        int i;
        vd0 vd0Var = (vd0) ((GLRender_NOXDWhz) this.AAWjF6fH).AAWjF6fH;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        if (((ms1) vd0Var.whjgU).rGxYDgGQl()) {
            return null;
        }
        ta taVar = (ta) this.yzolvGg;
        oa oaVar = (oa) this.ETXmI;
        ArrayList arrayList = (ArrayList) this.QVd7WzeM;
        boolean Ads_z = this.ADIKda;
        qa vnhhF08tq = ra.vnhhF08tq();
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).wDcZsq(arrayList);
        Context context = vd0Var.ul9uLJUM;
        int i2 = Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0 ? 2 : 1;
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).lfEweIeJ(i2);
        TelephonyManager telephonyManager = vd0Var.UgSSdblux;
        h32 h32Var = h32.YjE2wtb2;
        h32Var.UgSSdblux.getClass();
        int i3 = (UI_d22.ezDzCv6(context) && telephonyManager.isDataEnabled()) ? 2 : 1;
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).j8bBm6Bc(i3);
        td0 td0Var = vd0Var.HFMOOd6dn;
        synchronized (td0Var.pCMOplmOO) {
            j = td0Var.ezDzCv6;
        }
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).wG8XtF(j);
        synchronized (td0Var) {
            synchronized (td0Var.AAWjF6fH) {
                j2 = td0Var.l844Z;
            }
        }
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).YjE2wtb2(j2);
        synchronized (td0Var.HFMOOd6dn) {
            i = td0Var.whjgU;
        }
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).Nz1TwXGk(i);
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).BeCsUfuE(taVar);
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).JDp16(oaVar);
        int i4 = vd0Var.pCMOplmOO;
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).IexGxNR(i4);
        int i5 = Ads_z ? 2 : 1;
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).efpUr(i5);
        long f6rOkeW = td0Var.f6rOkeW();
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).jFnKp(f6rOkeW);
        h32Var.QVd7WzeM.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).nccOKIk2y(currentTimeMillis);
        int i6 = Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0 ? 2 : 1;
        vnhhF08tq.whjgU();
        ((ra) vnhhF08tq.AAWjF6fH).rDKpR1(i6);
        byte[] whjgU = ((ra) vnhhF08tq.ezDzCv6()).whjgU();
        sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'completed_requests'");
        if (!Ads_z) {
            sQLiteDatabase.execSQL("UPDATE offline_signal_statistics SET value = value+1 WHERE statistic_name = 'failed_requests'");
        }
        EffectDef_SzY3wFc.vnhhF08tq(sQLiteDatabase, vd0Var.HFMOOd6dn.f6rOkeW(), whjgU);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean whjgU(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent ezDzCv6;
        int i6;
        int i7;
        int[] iArr3;
        NestedScrollView nestedScrollView;
        NestedScrollView nestedScrollView2 = (NestedScrollView) this.ETXmI;
        if (this.ADIKda && (ezDzCv6 = ezDzCv6(i5)) != null) {
            if (i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
                if (iArr != null) {
                    nestedScrollView2.getLocationInWindow(iArr);
                    i6 = iArr[0];
                    i7 = iArr[1];
                } else {
                    i6 = 0;
                    i7 = 0;
                }
                if (iArr2 == null) {
                    if (((int[]) this.yzolvGg) == null) {
                        this.yzolvGg = new int[2];
                    }
                    int[] iArr4 = (int[]) this.yzolvGg;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (ezDzCv6 instanceof UI_BSqCq) {
                    ((UI_BSqCq) ezDzCv6).ul9uLJUM(i, i2, i3, i4, i5, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i3;
                    iArr3[1] = iArr3[1] + i4;
                    if (ezDzCv6 instanceof UI_BSqCq) {
                        ((UI_BSqCq) ezDzCv6).whjgU(i, i2, i3, i4, i5);
                    } else if (i5 == 0) {
                        nestedScrollView = nestedScrollView2;
                        try {
                            ezDzCv6.onNestedScroll(nestedScrollView, i, i2, i3, i4);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(ezDzCv6);
                        }
                        if (iArr != null) {
                            nestedScrollView.getLocationInWindow(iArr);
                            iArr[0] = iArr[0] - i6;
                            iArr[1] = iArr[1] - i7;
                        }
                        return true;
                    }
                }
                nestedScrollView = nestedScrollView2;
                if (iArr != null) {
                }
                return true;
            }
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
        }
        return false;
    }

    public synchronized boolean yzolvGg() {
        Object obj;
        try {
            obj = this.AAWjF6fH;
        } catch (Exception e) {
            throw new ju0(2001, e);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }

    public /* synthetic */ UI_iu0(Object obj, Object obj2, Object obj3, Object obj4, boolean Ads_z) {
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
        this.ADIKda = Ads_z;
    }

    @Override // defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        ((d62) obj).yzolvGg(0, (w52) ((c62) this.AAWjF6fH).f6rOkeW, (p52) this.QVd7WzeM, (mhYgwG) this.ETXmI, (IOException) this.yzolvGg, this.ADIKda);
    }
}
