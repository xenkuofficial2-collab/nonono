package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonWriter;
import java.Ads_io.File;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import kotlinx.coroutines.sync.Mutex;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Graphics_hp implements xN5HsWy5r, m32, WfVAZebBs, rq, y71, qo0, yt1 {
    public static Graphics_hp LyrUgTu;
    public Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public Object yzolvGg;

    public Graphics_hp(Context context, String str) {
        this.ADIKda = 12;
        this.ETXmI = context;
        this.yzolvGg = str;
        this.AAWjF6fH = (String) EffectDef_q6Jrxn.l844Z.udFZ2CUi();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.QVd7WzeM = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        h32 h32Var = h32.YjE2wtb2;
        UI_d22 d22Var = h32Var.ezDzCv6;
        linkedHashMap.put("device", UI_d22.DeqBrqJkz());
        linkedHashMap.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        linkedHashMap.put("is_lite_sdk", true != UI_d22.UgSSdblux(context) ? "0" : "1");
        UI_ld9AgrP2i ld9agrp2i = h32Var.K9OlLG;
        ld9agrp2i.getClass();
        h2YQEP whjgU = kq.f6rOkeW.whjgU(new Billing_n5(ld9agrp2i, context));
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((sn) whjgU.get()).AAWjF6fH));
            linkedHashMap.put("network_fine", Integer.toString(((sn) whjgU.get()).QVd7WzeM));
        } catch (Exception e) {
            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("CsiConfiguration.CsiConfiguration", e);
        }
        qc qcVar = PoseTrack_tc.vc6Poe;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (((Boolean) scVar.f6rOkeW(qcVar)).booleanValue()) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.QVd7WzeM;
            UI_d22 d22Var2 = h32.YjE2wtb2.ezDzCv6;
            linkedHashMap2.put("is_bstar", true != UI_d22.ul9uLJUM(context) ? "0" : "1");
        }
        if (((Boolean) scVar2.f6rOkeW(PoseTrack_tc.hGdTRFb)).booleanValue() && ((Boolean) scVar2.f6rOkeW(PoseTrack_tc.p18l1)).booleanValue()) {
            h32 h32Var2 = h32.YjE2wtb2;
            if (PoseTrack_m6rBuRHqC.Nz1TwXGk(h32Var2.pCMOplmOO.HFMOOd6dn)) {
                return;
            }
            ((LinkedHashMap) this.QVd7WzeM).put("plugin", h32Var2.pCMOplmOO.HFMOOd6dn);
        }
    }

    public static synchronized Graphics_hp AAWjF6fH(Context context) {
        synchronized (Graphics_hp.class) {
            try {
                Graphics_hp hpVar = LyrUgTu;
                if (hpVar != null) {
                    return hpVar;
                }
                Context applicationContext = context.getApplicationContext();
                PoseTrack_tc.f6rOkeW(applicationContext);
                h32 h32Var = h32.YjE2wtb2;
                ms1 HFMOOd6dn = h32Var.pCMOplmOO.HFMOOd6dn();
                HFMOOd6dn.QVd7WzeM(applicationContext);
                applicationContext.getClass();
                W5H5um5N w5H5um5N = h32Var.QVd7WzeM;
                w5H5um5N.getClass();
                Analytics_lp lpVar = h32Var.u7AVZt5;
                Graphics_ucfY3hUbt.BeCsUfuE(lpVar, Analytics_lp.class);
                Graphics_hp hpVar2 = new Graphics_hp(applicationContext, w5H5um5N, HFMOOd6dn, lpVar);
                LyrUgTu = hpVar2;
                PoseTrack_cp cpVar = (PoseTrack_cp) ((or1) hpVar2.QVd7WzeM).ul9uLJUM();
                SharedPreferences sharedPreferences = cpVar.whjgU;
                sharedPreferences.registerOnSharedPreferenceChangeListener(cpVar);
                cpVar.onSharedPreferenceChanged(sharedPreferences, "gad_has_consent_for_cookies");
                qc qcVar = PoseTrack_tc.veVFw0SX;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    cpVar.onSharedPreferenceChanged(sharedPreferences, "IABTCF_TCString");
                } else {
                    cpVar.onSharedPreferenceChanged(sharedPreferences, "IABTCF_PurposeConsents");
                }
                np npVar = (np) ((or1) LyrUgTu.yzolvGg).ul9uLJUM();
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.VlVBNV4cW)).booleanValue()) {
                    HashMap nxY6Wnl = UI_d22.nxY6Wnl((String) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.ChGta));
                    Iterator it = nxY6Wnl.keySet().iterator();
                    while (it.hasNext()) {
                        npVar.f6rOkeW((String) it.next());
                    }
                    mp mpVar = new mp(npVar, nxY6Wnl);
                    synchronized (npVar) {
                        npVar.whjgU.add(mpVar);
                    }
                }
                return LyrUgTu;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void ADIKda(Throwable th) {
    }

    public l8 ETXmI(int i) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.ETXmI;
        String string = i == 1 ? sharedPreferences.getString(qLct9R1Ik(), null) : sharedPreferences.getString(LyrUgTu(), null);
        if (!TextUtils.isEmpty(string)) {
            try {
                byte[] udFZ2CUi = EffectDef_uz.udFZ2CUi(string);
                l8 JDp16 = l8.JDp16(pm1.efpUr(udFZ2CUi, 0, udFZ2CUi.length));
                String nccOKIk2y = JDp16.nccOKIk2y();
                File wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam.jar", yzolvGg());
                if (!wDcZsq.exists()) {
                    wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam", yzolvGg());
                }
                File wDcZsq2 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcbc", yzolvGg());
                if (wDcZsq.exists()) {
                    if (wDcZsq2.exists()) {
                        return JDp16;
                    }
                }
            } catch (pn1 unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
    
        if (r10 != false) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean HFMOOd6dn(d8 d8Var, QU1NFV qu1nfv) {
        boolean Ads_z;
        l8 ETXmI;
        l8 ETXmI2;
        boolean z2;
        String nccOKIk2y = d8Var.nccOKIk2y().nccOKIk2y();
        byte[] l844Z = d8Var.efpUr().l844Z();
        byte[] l844Z2 = d8Var.wG8XtF().l844Z();
        if (!TextUtils.isEmpty(nccOKIk2y) && l844Z2.length != 0) {
            File file = (File) this.QVd7WzeM;
            Graphics_ucfY3hUbt.HyZdy(file);
            file.mkdirs();
            Graphics_ucfY3hUbt.IexGxNR(file, nccOKIk2y).mkdirs();
            File wDcZsq = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcam.jar", file);
            if ((l844Z.length <= 0 || Graphics_ucfY3hUbt.j8bBm6Bc(wDcZsq, l844Z)) && Graphics_ucfY3hUbt.j8bBm6Bc(Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y, "pcbc", file), l844Z2)) {
                File wDcZsq2 = Graphics_ucfY3hUbt.wDcZsq(d8Var.nccOKIk2y().nccOKIk2y(), "pcam.jar", file);
                if (wDcZsq2.exists() && qu1nfv != null) {
                    try {
                        z2 = ct0.f6rOkeW(wDcZsq2);
                    } catch (GeneralSecurityException unused) {
                        z2 = false;
                    }
                }
                String nccOKIk2y2 = d8Var.nccOKIk2y().nccOKIk2y();
                if (!TextUtils.isEmpty(nccOKIk2y2)) {
                    File wDcZsq3 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcam.jar", file);
                    File wDcZsq4 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcbc", file);
                    File wDcZsq5 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcam.jar", yzolvGg());
                    File wDcZsq6 = Graphics_ucfY3hUbt.wDcZsq(nccOKIk2y2, "pcbc", yzolvGg());
                    if ((!wDcZsq3.exists() || wDcZsq3.renameTo(wDcZsq5)) && wDcZsq4.exists() && wDcZsq4.renameTo(wDcZsq6)) {
                        k8 lfEweIeJ = l8.lfEweIeJ();
                        String nccOKIk2y3 = d8Var.nccOKIk2y().nccOKIk2y();
                        lfEweIeJ.whjgU();
                        ((l8) lfEweIeJ.AAWjF6fH).Nz1TwXGk(nccOKIk2y3);
                        String efpUr = d8Var.nccOKIk2y().efpUr();
                        lfEweIeJ.whjgU();
                        ((l8) lfEweIeJ.AAWjF6fH).IexGxNR(efpUr);
                        long YjE2wtb2 = d8Var.nccOKIk2y().YjE2wtb2();
                        lfEweIeJ.whjgU();
                        ((l8) lfEweIeJ.AAWjF6fH).jFnKp(YjE2wtb2);
                        long wDcZsq7 = d8Var.nccOKIk2y().wDcZsq();
                        lfEweIeJ.whjgU();
                        ((l8) lfEweIeJ.AAWjF6fH).HyZdy(wDcZsq7);
                        long wG8XtF = d8Var.nccOKIk2y().wG8XtF();
                        lfEweIeJ.whjgU();
                        ((l8) lfEweIeJ.AAWjF6fH).BeCsUfuE(wG8XtF);
                        l8 l8Var = (l8) lfEweIeJ.ezDzCv6();
                        l8 ETXmI3 = ETXmI(1);
                        SharedPreferences.Editor edit = ((SharedPreferences) this.ETXmI).edit();
                        if (ETXmI3 != null && !l8Var.nccOKIk2y().equals(ETXmI3.nccOKIk2y())) {
                            edit.putString(LyrUgTu(), EffectDef_uz.AAWjF6fH(ETXmI3.whjgU()));
                        }
                        edit.putString(qLct9R1Ik(), EffectDef_uz.AAWjF6fH(l8Var.whjgU()));
                        if (edit.commit()) {
                            Ads_z = true;
                            HashSet hashSet = new HashSet();
                            ETXmI = ETXmI(1);
                            if (ETXmI != null) {
                                hashSet.add(ETXmI.nccOKIk2y());
                            }
                            ETXmI2 = ETXmI(2);
                            if (ETXmI2 != null) {
                                hashSet.add(ETXmI2.nccOKIk2y());
                            }
                            for (File file2 : yzolvGg().listFiles()) {
                                String name = file2.getName();
                                if (!hashSet.contains(name)) {
                                    Graphics_ucfY3hUbt.HyZdy(Graphics_ucfY3hUbt.IexGxNR(yzolvGg(), name));
                                }
                            }
                            return Ads_z;
                        }
                    }
                }
                Ads_z = false;
                HashSet hashSet2 = new HashSet();
                ETXmI = ETXmI(1);
                if (ETXmI != null) {
                }
                ETXmI2 = ETXmI(2);
                if (ETXmI2 != null) {
                }
                while (r4 < r1) {
                }
                return Ads_z;
            }
        }
        return false;
    }

    public r91 K9OlLG() {
        MediaCodec_q20 q20Var;
        ol1 whjgU;
        y91 y91Var = (y91) this.AAWjF6fH;
        if (y91Var == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without parameters");
            return null;
        }
        MediaCodec_q20 q20Var2 = (MediaCodec_q20) this.QVd7WzeM;
        if (q20Var2 == null || (q20Var = (MediaCodec_q20) this.ETXmI) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot build without key material");
            return null;
        }
        if (y91Var.f6rOkeW != ((ol1) q20Var2.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("AES key size mismatch");
            return null;
        }
        if (y91Var.whjgU != ((ol1) q20Var.AAWjF6fH).f6rOkeW.length) {
            Analytics_BvM6dqV.QVd7WzeM("HMAC key size mismatch");
            return null;
        }
        if (y91Var.f6rOkeW() && ((Integer) this.yzolvGg) == null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((y91) this.AAWjF6fH).f6rOkeW() && ((Integer) this.yzolvGg) != null) {
            Analytics_BvM6dqV.QVd7WzeM("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        x91 x91Var = ((y91) this.AAWjF6fH).l844Z;
        if (x91Var == x91.yzolvGg) {
            whjgU = ed1.f6rOkeW;
        } else if (x91Var == x91.ETXmI) {
            whjgU = ed1.f6rOkeW(((Integer) this.yzolvGg).intValue());
        } else {
            if (x91Var != x91.QVd7WzeM) {
                Analytics_xd5R7wH.UgSSdblux("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(x91Var)));
                return null;
            }
            whjgU = ed1.whjgU(((Integer) this.yzolvGg).intValue());
        }
        return new r91((y91) this.AAWjF6fH, (MediaCodec_q20) this.QVd7WzeM, (MediaCodec_q20) this.ETXmI, whjgU, (Integer) this.yzolvGg);
    }

    public String LyrUgTu() {
        int i = ((c8) this.yzolvGg).ADIKda;
        return H6OWkXZ5h.wZgCypW("FBAMTD", i, new StringBuilder(String.valueOf(i).length() + 6));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.WfVAZebBs
    public void QVd7WzeM(byte[] bArr, int i, int i2, Graphics_dVNAZ1rfE dvnaz1rfe) {
        xi0 xi0Var;
        xi0 xi0Var2;
        Graphics_my myVar;
        int i3;
        int i4;
        int nxY6Wnl;
        xi0 xi0Var3 = (xi0) this.AAWjF6fH;
        xi0Var3.nccOKIk2y(i + i2, bArr);
        xi0Var3.JDp16(i);
        if (((Inflater) this.yzolvGg) == null) {
            this.yzolvGg = new Inflater();
        }
        xi0 xi0Var4 = (xi0) this.QVd7WzeM;
        if (to0.ADIKda(xi0Var3, xi0Var4, (Inflater) this.yzolvGg)) {
            xi0Var3.nccOKIk2y(xi0Var4.ezDzCv6, xi0Var4.f6rOkeW);
        }
        FvHsox fvHsox = (FvHsox) this.ETXmI;
        int i5 = 0;
        fvHsox.ul9uLJUM = 0;
        xi0 xi0Var5 = fvHsox.f6rOkeW;
        fvHsox.l844Z = 0;
        fvHsox.UgSSdblux = 0;
        fvHsox.HFMOOd6dn = 0;
        fvHsox.pCMOplmOO = 0;
        fvHsox.ADIKda = 0;
        xi0Var5.u7AVZt5(0);
        fvHsox.ezDzCv6 = false;
        int[] iArr = fvHsox.whjgU;
        ArrayList arrayList = new ArrayList();
        while (xi0Var3.wG8XtF() >= 3) {
            int i6 = xi0Var3.ezDzCv6;
            int BeCsUfuE = xi0Var3.BeCsUfuE();
            int jFnKp = xi0Var3.jFnKp();
            int i7 = xi0Var3.whjgU + jFnKp;
            if (i7 > i6) {
                xi0Var3.JDp16(i6);
                xi0Var = xi0Var5;
                xi0Var2 = xi0Var3;
                myVar = null;
                i3 = i5;
            } else {
                if (BeCsUfuE != 128) {
                    switch (BeCsUfuE) {
                        case 20:
                            if (jFnKp % 5 != 2) {
                                xi0Var = xi0Var5;
                                xi0Var2 = xi0Var3;
                            } else {
                                xi0Var3.lfEweIeJ(2);
                                Arrays.fill(iArr, i5);
                                int Ads_i8 = jFnKp / 5;
                                int UI_i9 = i5;
                                while (UI_i9 < Ads_i8) {
                                    int BeCsUfuE2 = xi0Var3.BeCsUfuE();
                                    int BeCsUfuE3 = xi0Var3.BeCsUfuE();
                                    int BeCsUfuE4 = xi0Var3.BeCsUfuE();
                                    int BeCsUfuE5 = xi0Var3.BeCsUfuE();
                                    double d = BeCsUfuE3;
                                    int BeCsUfuE6 = xi0Var3.BeCsUfuE() << 24;
                                    String str = to0.f6rOkeW;
                                    xi0 xi0Var6 = xi0Var5;
                                    double d2 = BeCsUfuE4 - 128;
                                    double d3 = BeCsUfuE5 - 128;
                                    iArr[BeCsUfuE2] = (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (0.71414d * d2)), 255)) << 8) | BeCsUfuE6 | (Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16) | Math.max(0, Math.min((int) ((1.772d * d3) + d), 255));
                                    UI_i9++;
                                    xi0Var3 = xi0Var3;
                                    xi0Var5 = xi0Var6;
                                }
                                xi0Var = xi0Var5;
                                xi0Var2 = xi0Var3;
                                fvHsox.ezDzCv6 = true;
                            }
                            i3 = 0;
                            myVar = null;
                            break;
                        case 21:
                            if (jFnKp >= 4) {
                                xi0Var3.lfEweIeJ(3);
                                int i10 = jFnKp - 4;
                                if ((128 & xi0Var3.BeCsUfuE()) != 0) {
                                    if (i10 >= 7 && (nxY6Wnl = xi0Var3.nxY6Wnl()) >= 4) {
                                        fvHsox.pCMOplmOO = xi0Var3.jFnKp();
                                        fvHsox.ADIKda = xi0Var3.jFnKp();
                                        xi0Var5.u7AVZt5(nxY6Wnl - 4);
                                        i10 = jFnKp - 11;
                                    }
                                }
                                int i11 = xi0Var5.whjgU;
                                int i12 = xi0Var5.ezDzCv6;
                                if (i11 < i12 && i10 > 0) {
                                    int min = Math.min(i10, i12 - i11);
                                    xi0Var3.j8bBm6Bc(xi0Var5.f6rOkeW, i11, min);
                                    xi0Var5.JDp16(i11 + min);
                                }
                            }
                            xi0Var = xi0Var5;
                            xi0Var2 = xi0Var3;
                            myVar = null;
                            i3 = i5;
                            break;
                        case 22:
                            if (jFnKp >= 19) {
                                fvHsox.ul9uLJUM = xi0Var3.jFnKp();
                                fvHsox.l844Z = xi0Var3.jFnKp();
                                xi0Var3.lfEweIeJ(11);
                                fvHsox.UgSSdblux = xi0Var3.jFnKp();
                                fvHsox.HFMOOd6dn = xi0Var3.jFnKp();
                            }
                            xi0Var = xi0Var5;
                            xi0Var2 = xi0Var3;
                            myVar = null;
                            i3 = i5;
                            break;
                        default:
                            xi0Var = xi0Var5;
                            xi0Var2 = xi0Var3;
                            myVar = null;
                            i3 = i5;
                            break;
                    }
                } else {
                    xi0Var = xi0Var5;
                    xi0Var2 = xi0Var3;
                    if (fvHsox.ul9uLJUM == 0 || fvHsox.l844Z == 0 || fvHsox.pCMOplmOO == 0 || fvHsox.ADIKda == 0 || (i4 = xi0Var.ezDzCv6) == 0 || xi0Var.whjgU != i4 || !fvHsox.ezDzCv6) {
                        myVar = null;
                    } else {
                        xi0Var.JDp16(0);
                        int i13 = fvHsox.pCMOplmOO * fvHsox.ADIKda;
                        int[] iArr2 = new int[i13];
                        int i14 = 0;
                        while (i14 < i13) {
                            int BeCsUfuE7 = xi0Var.BeCsUfuE();
                            if (BeCsUfuE7 != 0) {
                                iArr2[i14] = iArr[BeCsUfuE7];
                                i14++;
                            } else {
                                int BeCsUfuE8 = xi0Var.BeCsUfuE();
                                if (BeCsUfuE8 != 0) {
                                    int i15 = BeCsUfuE8 & 63;
                                    if ((BeCsUfuE8 & 64) != 0) {
                                        i15 = (i15 << 8) | xi0Var.BeCsUfuE();
                                    }
                                    int i16 = (BeCsUfuE8 & Token.CATCH) == 0 ? iArr[0] : iArr[xi0Var.BeCsUfuE()];
                                    int i17 = i14 + i15;
                                    Arrays.fill(iArr2, i14, i17, i16);
                                    i14 = i17;
                                }
                            }
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, fvHsox.pCMOplmOO, fvHsox.ADIKda, Bitmap.Config.ARGB_8888);
                        float f = fvHsox.UgSSdblux;
                        float f2 = fvHsox.ul9uLJUM;
                        float f3 = f / f2;
                        float f4 = fvHsox.HFMOOd6dn;
                        float f5 = fvHsox.l844Z;
                        myVar = new Graphics_my(null, null, null, createBitmap, f4 / f5, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, fvHsox.pCMOplmOO / f2, fvHsox.ADIKda / f5, Integer.MIN_VALUE, TimelineKeyframeEngine.ezDzCv6, 0);
                    }
                    i3 = 0;
                    fvHsox.ul9uLJUM = 0;
                    fvHsox.l844Z = 0;
                    fvHsox.UgSSdblux = 0;
                    fvHsox.HFMOOd6dn = 0;
                    fvHsox.pCMOplmOO = 0;
                    fvHsox.ADIKda = 0;
                    xi0Var.u7AVZt5(0);
                    fvHsox.ezDzCv6 = false;
                }
                xi0Var2.JDp16(i7);
            }
            if (myVar != null) {
                arrayList.add(myVar);
            }
            i5 = i3;
            xi0Var3 = xi0Var2;
            xi0Var5 = xi0Var;
        }
        dvnaz1rfe.mo5wZgCypW(new jc66USgmO(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override // defpackage.o32
    /* renamed from: UgSSdblux, reason: merged with bridge method [inline-methods] */
    public PoseTrack_BwRocq ul9uLJUM() {
        return new PoseTrack_BwRocq((m90) ((l32) this.AAWjF6fH).ul9uLJUM(), ((QMPlca) this.QVd7WzeM).ul9uLJUM(), (ce280h) ((l32) this.ETXmI).ul9uLJUM(), (Ads_nv) ((l32) this.yzolvGg).ul9uLJUM());
    }

    public void VqSO4Lt(int i, h2YQEP h2yqep) {
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.iWnsRg)).booleanValue()) {
            pv pvVar = new pv(this, i, 9);
            h2yqep.l844Z(new Ads_z71(h2yqep, 0, pvVar), (jq) this.AAWjF6fH);
        }
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        kp0 kp0Var;
        int i;
        switch (this.ADIKda) {
            case 14:
                ((sw) this.yzolvGg).l844Z.f6rOkeW(new UI_b3zS3vS(this, th, (rq0) this.AAWjF6fH, (String) this.QVd7WzeM, (zk) this.ETXmI, 3, false));
                return;
            case 18:
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uq5grBj)).booleanValue()) {
                    s90.whjgU();
                }
                UI_vl0 vl0Var = (UI_vl0) this.yzolvGg;
                synchronized (vl0Var) {
                    hv hvVar = (hv) this.ETXmI;
                    Ads_q90 lfEweIeJ = PoseTrack_qaKvrPKX.lfEweIeJ(th, ((xz) hvVar.rGxYDgGQl.ul9uLJUM()).ETXmI);
                    vl0Var.LyrUgTu = lfEweIeJ;
                    ((i10) hvVar.yzolvGg.ul9uLJUM()).Dvw0y(lfEweIeJ);
                    BitmapEffectRenderer_Merged.UhKhm3qDn(lfEweIeJ.ADIKda, "BannerAdLoader.onFailure", th);
                    if (vl0Var.yzolvGg) {
                        vl0Var.l844Z();
                        m20 m20Var = vl0Var.pCMOplmOO;
                        b30 b30Var = vl0Var.AAWjF6fH;
                        synchronized (b30Var) {
                            i = b30Var.ADIKda;
                        }
                        m20Var.zPZt4ZDH(i);
                    }
                    if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var = (kp0) this.AAWjF6fH) == null) {
                        lp0 lp0Var = vl0Var.ADIKda;
                        hp0 hp0Var = (hp0) this.QVd7WzeM;
                        hp0Var.AAWjF6fH(lfEweIeJ);
                        hp0Var.l844Z(th);
                        hp0Var.whjgU(false);
                        lp0Var.whjgU(hp0Var.yzolvGg());
                    } else {
                        kp0Var.UgSSdblux(lfEweIeJ);
                        hp0 hp0Var2 = (hp0) this.QVd7WzeM;
                        hp0Var2.l844Z(th);
                        hp0Var2.whjgU(false);
                        kp0Var.f6rOkeW(hp0Var2);
                        kp0Var.pCMOplmOO();
                    }
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0061, code lost:
    
        if (r9.l844Z(r0) == UI_r6) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[Catch: all -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x0064, B:29:0x0076), top: B:24:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r8v10, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ezDzCv6(ZoQjxgQI zoQjxgQI) {
        kbPid kbpid;
        int i;
        IIKfq5vsI iIKfq5vsI;
        Throwable th;
        Mutex mutex;
        Graphics_hp hpVar;
        try {
            if (zoQjxgQI instanceof kbPid) {
                kbpid = (kbPid) zoQjxgQI;
                int i2 = kbpid.yzolvGg;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    kbpid.yzolvGg = i2 - Integer.MIN_VALUE;
                    Object obj = kbpid.QVd7WzeM;
                    i = kbpid.yzolvGg;
                    RHta768t rHta768t = RHta768t.f6rOkeW;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (i != 0) {
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        if (!(((HCQru4) this.QVd7WzeM).DeqBrqJkz() instanceof Xty5I)) {
                            return rHta768t;
                        }
                        iIKfq5vsI = (IIKfq5vsI) this.AAWjF6fH;
                        kbpid.ADIKda = this;
                        kbpid.AAWjF6fH = iIKfq5vsI;
                        kbpid.yzolvGg = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mutex = kbpid.AAWjF6fH;
                            hpVar = kbpid.ADIKda;
                            try {
                                UI_s6jImW7A.rGxYDgGQl(obj);
                                ((HCQru4) hpVar.QVd7WzeM).UhKhm3qDn(rHta768t);
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                return rHta768t;
                            } catch (Throwable th2) {
                                th = th2;
                                ((IIKfq5vsI) mutex).pCMOplmOO(null);
                                throw th;
                            }
                        }
                        ?? r8 = kbpid.AAWjF6fH;
                        Graphics_hp hpVar2 = kbpid.ADIKda;
                        UI_s6jImW7A.rGxYDgGQl(obj);
                        iIKfq5vsI = r8;
                        this = hpVar2;
                    }
                    if (((HCQru4) this.QVd7WzeM).DeqBrqJkz() instanceof Xty5I) {
                        iIKfq5vsI.pCMOplmOO(null);
                        return rHta768t;
                    }
                    kbpid.ADIKda = this;
                    kbpid.AAWjF6fH = iIKfq5vsI;
                    kbpid.yzolvGg = 2;
                    if (this.whjgU(kbpid) != chvqd) {
                        hpVar = this;
                        mutex = iIKfq5vsI;
                        ((HCQru4) hpVar.QVd7WzeM).UhKhm3qDn(rHta768t);
                        ((IIKfq5vsI) mutex).pCMOplmOO(null);
                        return rHta768t;
                    }
                    return chvqd;
                }
            }
            if (((HCQru4) this.QVd7WzeM).DeqBrqJkz() instanceof Xty5I) {
            }
        } catch (Throwable th3) {
            IIKfq5vsI iIKfq5vsI2 = iIKfq5vsI;
            th = th3;
            mutex = iIKfq5vsI2;
            ((IIKfq5vsI) mutex).pCMOplmOO(null);
            throw th;
        }
        kbpid = new kbPid(this, zoQjxgQI);
        Object obj2 = kbpid.QVd7WzeM;
        i = kbpid.yzolvGg;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        cHVQD chvqd2 = cHVQD.ADIKda;
        if (i != 0) {
        }
    }

    public void f6rOkeW(X2nRp x2nRp, boolean Ads_z) {
        qEHlM0 qehlm0 = (qEHlM0) this.yzolvGg;
        List list = x2nRp.f6rOkeW;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((NwW454) list.get(i)).whjgU()) {
                l844Z(x2nRp);
                return;
            }
        }
        HCC68jVF hCC68jVF = (HCC68jVF) this.AAWjF6fH;
        if (hCC68jVF == null) {
            Analytics_xd5R7wH.UgSSdblux("layoutCoordinates not set");
            return;
        }
        EffectDef_kpF3wsvz.bZnQgG(x2nRp, hCC68jVF.w1oFEcp8(0L), new PoseTrack_SFHymAY(this, 12, qehlm0), false);
        if (((U7tpG) this.QVd7WzeM) == U7tpG.AAWjF6fH) {
            if (Ads_z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((NwW454) list.get(i2)).f6rOkeW();
                }
            }
            JFQRMx jFQRMx = x2nRp.whjgU;
            if (jFQRMx != null) {
                jFQRMx.AAWjF6fH = !qehlm0.ezDzCv6;
            }
        }
    }

    @Override // defpackage.fEPHY8l
    public Object get() {
        return new JkQtyAtxq((Analytics_xAHeaZ) ((UGWua6aB9) this.AAWjF6fH).ADIKda, (stpJc1iok) ((J64n9) this.QVd7WzeM).get(), (URTwCe9Pt) ((J64n9) this.ETXmI).get(), (J46jf) ((J64n9) this.yzolvGg).get());
    }

    public void l844Z(X2nRp x2nRp) {
        if (((U7tpG) this.QVd7WzeM) == U7tpG.AAWjF6fH) {
            HCC68jVF hCC68jVF = (HCC68jVF) this.AAWjF6fH;
            if (hCC68jVF == null) {
                Analytics_xd5R7wH.UgSSdblux("layoutCoordinates not set");
                return;
            } else {
                EffectDef_kpF3wsvz.bZnQgG(x2nRp, hCC68jVF.w1oFEcp8(0L), new PoseTrack_mJxlXbh(19, (qEHlM0) this.yzolvGg), true);
            }
        }
        this.QVd7WzeM = U7tpG.QVd7WzeM;
    }

    @Override // defpackage.yt1
    public void pCMOplmOO(JsonWriter jsonWriter) {
        String str = (String) this.AAWjF6fH;
        String str2 = (String) this.QVd7WzeM;
        Map map = (Map) this.ETXmI;
        byte[] bArr = (byte[]) this.yzolvGg;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("uri").value(str);
        jsonWriter.name("verb").value(str2);
        jsonWriter.endObject();
        Net_jv1.ul9uLJUM(jsonWriter, map);
        if (bArr != null) {
            jsonWriter.name("body").value(Base64.encodeToString(bArr, 0));
        }
        jsonWriter.endObject();
    }

    public String qLct9R1Ik() {
        int i = ((c8) this.yzolvGg).ADIKda;
        return H6OWkXZ5h.wZgCypW("LATMTD", i, new StringBuilder(String.valueOf(i).length() + 6));
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        kp0 kp0Var;
        sw swVar;
        switch (this.ADIKda) {
            case 14:
                ((sw) this.yzolvGg).l844Z.f6rOkeW(new WorkMgr_Kbtp3P(17, (rq0) this.AAWjF6fH, (String) obj, (zk) this.ETXmI));
                return;
            case 18:
                UI_vl0 vl0Var = (UI_vl0) this.yzolvGg;
                UI_yx yxVar = (UI_yx) obj;
                synchronized (vl0Var) {
                    if (yxVar != null) {
                        try {
                            yxVar.whjgU();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (vl0Var.yzolvGg) {
                        vl0Var.ezDzCv6();
                    }
                    if (!((Boolean) vd.ezDzCv6.udFZ2CUi()).booleanValue() || (kp0Var = (kp0) this.AAWjF6fH) == null) {
                        lp0 lp0Var = vl0Var.ADIKda;
                        hp0 hp0Var = (hp0) this.QVd7WzeM;
                        hp0Var.HFMOOd6dn(yxVar.f6rOkeW.whjgU);
                        hp0Var.LyrUgTu(yxVar.UgSSdblux.ADIKda);
                        hp0Var.whjgU(true);
                        lp0Var.whjgU(hp0Var.yzolvGg());
                    } else {
                        kp0Var.l844Z(yxVar.f6rOkeW.whjgU);
                        kp0Var.HFMOOd6dn(yxVar.UgSSdblux.ADIKda);
                        hp0 hp0Var2 = (hp0) this.QVd7WzeM;
                        hp0Var2.whjgU(true);
                        kp0Var.f6rOkeW(hp0Var2);
                        kp0Var.pCMOplmOO();
                    }
                }
                return;
            default:
                String str = (String) obj;
                UI_zs zsVar = (UI_zs) this.AAWjF6fH;
                zm0 IexGxNR = zsVar.IexGxNR();
                int i = 0;
                if (IexGxNR != null && !IexGxNR.nATouEU) {
                    zk zkVar = IexGxNR.qKXwb9;
                    if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.HWwJL)).booleanValue() || (swVar = (sw) this.QVd7WzeM) == null || !sw.whjgU(str)) {
                        ((rq0) this.ETXmI).whjgU(str, zkVar, null, null);
                        return;
                    }
                    rq0 rq0Var = (rq0) this.ETXmI;
                    Random random = Ads_k3.HFMOOd6dn.l844Z;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    h2YQEP DeqBrqJkz = PoseTrack_fr1.DeqBrqJkz(swVar.ezDzCv6(str, swVar.ul9uLJUM.f6rOkeW, random), ((Integer) r1.ezDzCv6.f6rOkeW(PoseTrack_tc.ju4Uf6de)).intValue(), TimeUnit.MILLISECONDS, swVar.HFMOOd6dn);
                    DeqBrqJkz.l844Z(new Ads_z71(DeqBrqJkz, i, new Graphics_hp(swVar, rq0Var, str, zkVar)), swVar.l844Z);
                    return;
                }
                bn0 QsFrG = zsVar.QsFrG();
                if (QsFrG == null) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("BufferingGmsgHandlers.getBufferingClickGmsgHandler", new IllegalArgumentException("Common configuration cannot be null"));
                    return;
                }
                h32 h32Var = h32.YjE2wtb2;
                h32Var.QVd7WzeM.getClass();
                boolean Ads_z = false;
                long currentTimeMillis = System.currentTimeMillis();
                boolean ADIKda = h32Var.pCMOplmOO.ADIKda(zsVar.getContext());
                boolean z2 = ((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.uheUhko)).booleanValue() && IexGxNR != null && IexGxNR.w1oFEcp8;
                if (IexGxNR != null && IexGxNR.rinpGNjq6 != null) {
                    Ads_z = true;
                }
                HRz2F9a hRz2F9a = new HRz2F9a((ADIKda || z2 || Ads_z) ? 2 : 1, currentTimeMillis, QsFrG.whjgU, str);
                be0 be0Var = (be0) this.yzolvGg;
                be0Var.getClass();
                be0Var.f6rOkeW(new AssetMgmt_rZXh6A5(be0Var, hRz2F9a));
                return;
        }
    }

    @Override // defpackage.rq
    /* renamed from: wZgCypW, reason: collision with other method in class */
    public void mo303wZgCypW(Object obj) {
        xi xiVar = (xi) obj;
        s90.f6rOkeW("callJs > getEngine: Promise fulfilled");
        Object obj2 = this.QVd7WzeM;
        pq pqVar = (pq) this.ETXmI;
        UI_gj gjVar = (UI_gj) this.yzolvGg;
        vi viVar = (vi) this.AAWjF6fH;
        gjVar.getClass();
        try {
            UI_d22 d22Var = h32.YjE2wtb2.ezDzCv6;
            String uuid = UUID.randomUUID().toString();
            xg.AAWjF6fH.whjgU(uuid, new fj(gjVar, viVar, pqVar));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", uuid);
            jSONObject.put("args", ((dj) gjVar.ul9uLJUM).rGxYDgGQl(obj2));
            String str = (String) gjVar.whjgU;
            ji jiVar = (ji) xiVar;
            jiVar.getClass();
            jiVar.rGxYDgGQl(str, jSONObject.toString());
        } catch (Exception e) {
            try {
                pqVar.whjgU(e);
                int i = s90.whjgU;
                s90.l844Z();
            } finally {
                viVar.VqSO4Lt();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object whjgU(ZoQjxgQI zoQjxgQI) {
        sKYrlsoS skyrlsos;
        int i;
        r2SHe6 r2she6;
        gJtZui6 gjtzui6 = (gJtZui6) this.yzolvGg;
        if (zoQjxgQI instanceof sKYrlsoS) {
            skyrlsos = (sKYrlsoS) zoQjxgQI;
            int i2 = skyrlsos.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                skyrlsos.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = skyrlsos.AAWjF6fH;
                i = skyrlsos.ETXmI;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    List list = (List) this.ETXmI;
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (list == null || list.isEmpty()) {
                        skyrlsos.ADIKda = this;
                        skyrlsos.ETXmI = 1;
                        obj = gJtZui6.UgSSdblux(gjtzui6, false, skyrlsos);
                    } else {
                        mRDEOdekU HFMOOd6dn = gjtzui6.HFMOOd6dn();
                        DvQQ13 dvQQ13 = new DvQQ13(gjtzui6, this, null);
                        skyrlsos.ADIKda = this;
                        skyrlsos.ETXmI = 2;
                        obj = HFMOOd6dn.f6rOkeW(dvQQ13, skyrlsos);
                    }
                    return chvqd;
                }
                if (i == 1) {
                    this = skyrlsos.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    r2she6 = (r2SHe6) obj;
                } else {
                    if (i != 2) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = skyrlsos.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    r2she6 = (r2SHe6) obj;
                }
                ((gJtZui6) this.yzolvGg).pCMOplmOO.K9OlLG(r2she6);
                return RHta768t.f6rOkeW;
            }
        }
        skyrlsos = new sKYrlsoS(this, zoQjxgQI);
        Object obj2 = skyrlsos.AAWjF6fH;
        i = skyrlsos.ETXmI;
        if (i != 0) {
        }
        ((gJtZui6) this.yzolvGg).pCMOplmOO.K9OlLG(r2she6);
        return RHta768t.f6rOkeW;
    }

    public File yzolvGg() {
        File file = new File((File) this.AAWjF6fH, Integer.toString(((c8) this.yzolvGg).ADIKda));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    @Override // defpackage.qo0
    public /* synthetic */ Object wZgCypW(Object obj) {
        og0 og0Var = (og0) this.AAWjF6fH;
        return ((ue0) og0Var.l844Z).whjgU((in0) this.QVd7WzeM, (zm0) this.ETXmI, (re0) this.yzolvGg);
    }

    public /* synthetic */ Graphics_hp(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
        this.yzolvGg = obj4;
    }

    public /* synthetic */ Graphics_hp(Object obj, Object obj2, Object obj3, Object obj4, boolean Ads_z, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = obj2;
        this.QVd7WzeM = obj3;
        this.ETXmI = obj4;
        this.yzolvGg = obj;
    }

    public Graphics_hp(int i) {
        this.ADIKda = i;
        switch (i) {
            case 21:
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = null;
                this.yzolvGg = null;
                break;
            case 22:
                this.AAWjF6fH = new HashMap();
                this.QVd7WzeM = new HashMap();
                this.ETXmI = new HashMap();
                this.yzolvGg = new HashMap();
                break;
            default:
                this.AAWjF6fH = new xi0();
                this.QVd7WzeM = new xi0();
                this.ETXmI = new FvHsox();
                break;
        }
    }

    public Graphics_hp(Context context, W5H5um5N w5H5um5N, ms1 ms1Var, Analytics_lp lpVar) {
        int i = 0;
        this.ADIKda = 0;
        this.AAWjF6fH = w5H5um5N;
        qr1 f6rOkeW = qr1.f6rOkeW(context);
        qr1 f6rOkeW2 = qr1.f6rOkeW(ms1Var);
        this.QVd7WzeM = or1.f6rOkeW(new dp(f6rOkeW, f6rOkeW2, i));
        qr1 f6rOkeW3 = qr1.f6rOkeW(w5H5um5N);
        or1 f6rOkeW4 = or1.f6rOkeW(new fp(f6rOkeW3, f6rOkeW2, qr1.f6rOkeW(lpVar), i));
        this.ETXmI = f6rOkeW4;
        this.yzolvGg = or1.f6rOkeW(new UI_op(f6rOkeW, new gp(f6rOkeW3, f6rOkeW4), i));
    }

    public Graphics_hp(Context context, c8 c8Var) {
        this.ADIKda = 20;
        this.ETXmI = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.AAWjF6fH = dir;
        File dir2 = context.getDir("tmppccache", 0);
        if (dir2.exists() && !dir2.isDirectory()) {
            dir2.delete();
        }
        if (!dir2.exists()) {
            dir2.mkdirs();
        }
        this.QVd7WzeM = dir2;
        this.yzolvGg = c8Var;
    }

    public Graphics_hp(sw swVar, rq0 rq0Var, String str, zk zkVar) {
        this.ADIKda = 14;
        this.AAWjF6fH = rq0Var;
        this.QVd7WzeM = str;
        this.ETXmI = zkVar;
        Objects.requireNonNull(swVar);
        this.yzolvGg = swVar;
    }

    public Graphics_hp(i42 i42Var) {
        this.ADIKda = 24;
        this.AAWjF6fH = i42Var;
        this.QVd7WzeM = null;
        this.ETXmI = g8.f6rOkeW;
        this.yzolvGg = null;
    }

    public Graphics_hp(ud1 ud1Var) {
        this.ADIKda = 22;
        this.AAWjF6fH = new HashMap(ud1Var.f6rOkeW);
        this.QVd7WzeM = new HashMap(ud1Var.whjgU);
        this.ETXmI = new HashMap(ud1Var.ezDzCv6);
        this.yzolvGg = new HashMap(ud1Var.ul9uLJUM);
    }

    public Graphics_hp(umLoksz umloksz, PoseTrack_mJxlXbh mjxlxbh, YxwFqnhGZ yxwFqnhGZ) {
        this.ADIKda = 7;
        this.AAWjF6fH = umloksz;
        this.QVd7WzeM = yxwFqnhGZ;
        this.ETXmI = EffectDef_kpF3wsvz.whjgU(Integer.MAX_VALUE, 6, null);
        this.yzolvGg = new g6(2);
        lbPc7RGt0 lbpc7rgt0 = (lbPc7RGt0) umloksz.wZgCypW().O6GpiiET(Graphics_k91.VqSO4Lt);
        if (lbpc7rgt0 != null) {
            lbpc7rgt0.ETXmI(new PoseTrack_SFHymAY(mjxlxbh, 14, this));
        }
    }

    public Graphics_hp(qEHlM0 qehlm0) {
        this.ADIKda = 6;
        this.yzolvGg = qehlm0;
        this.QVd7WzeM = U7tpG.ADIKda;
    }

    public Graphics_hp(Typeface typeface, qUoEoaWS quoeoaws) {
        int i;
        int i2;
        int i3;
        int i4;
        this.ADIKda = 4;
        this.yzolvGg = typeface;
        this.AAWjF6fH = quoeoaws;
        this.ETXmI = new M0K7zeX(1024);
        int f6rOkeW = quoeoaws.f6rOkeW(6);
        if (f6rOkeW != 0) {
            int i5 = f6rOkeW + quoeoaws.ADIKda;
            i = ((ByteBuffer) quoeoaws.ETXmI).getInt(((ByteBuffer) quoeoaws.ETXmI).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.QVd7WzeM = new char[i * 2];
        int f6rOkeW2 = quoeoaws.f6rOkeW(6);
        if (f6rOkeW2 != 0) {
            int i6 = f6rOkeW2 + quoeoaws.ADIKda;
            i2 = ((ByteBuffer) quoeoaws.ETXmI).getInt(((ByteBuffer) quoeoaws.ETXmI).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            KiIzc kiIzc = new KiIzc(this, i7);
            OIAo3v5bP whjgU = kiIzc.whjgU();
            int f6rOkeW3 = whjgU.f6rOkeW(4);
            Character.toChars(f6rOkeW3 != 0 ? ((ByteBuffer) whjgU.ETXmI).getInt(f6rOkeW3 + whjgU.ADIKda) : 0, (char[]) this.QVd7WzeM, i7 * 2);
            OIAo3v5bP whjgU2 = kiIzc.whjgU();
            int f6rOkeW4 = whjgU2.f6rOkeW(16);
            if (f6rOkeW4 != 0) {
                int Ads_i8 = f6rOkeW4 + whjgU2.ADIKda;
                i3 = ((ByteBuffer) whjgU2.ETXmI).getInt(((ByteBuffer) whjgU2.ETXmI).getInt(Ads_i8) + Ads_i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                M0K7zeX m0K7zeX = (M0K7zeX) this.ETXmI;
                OIAo3v5bP whjgU3 = kiIzc.whjgU();
                int f6rOkeW5 = whjgU3.f6rOkeW(16);
                if (f6rOkeW5 != 0) {
                    int UI_i9 = f6rOkeW5 + whjgU3.ADIKda;
                    i4 = ((ByteBuffer) whjgU3.ETXmI).getInt(((ByteBuffer) whjgU3.ETXmI).getInt(UI_i9) + UI_i9);
                } else {
                    i4 = 0;
                }
                m0K7zeX.f6rOkeW(kiIzc, 0, i4 - 1);
            } else {
                Analytics_hLre3N.wZgCypW("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public Graphics_hp(gJtZui6 gjtzui6, List list) {
        this.ADIKda = 2;
        this.yzolvGg = gjtzui6;
        this.AAWjF6fH = new IIKfq5vsI();
        this.QVd7WzeM = EffectDef_VVuLd.f6rOkeW();
        this.ETXmI = BVWVeKmIb.ChGta(list);
    }
}
