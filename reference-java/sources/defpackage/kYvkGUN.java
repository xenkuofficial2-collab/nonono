package defpackage;

import android.os.HandlerThread;
import android.os.Looper;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.concurrent.TimeoutException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public class kYvkGUN implements qe1, a70 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public Object ETXmI;
    public Object QVd7WzeM;
    public Object yzolvGg;

    public kYvkGUN(String str) {
        int f6rOkeW;
        this.ADIKda = 2;
        str.getClass();
        this.QVd7WzeM = new int[str.length()];
        this.ETXmI = new int[str.length()];
        this.yzolvGg = new int[str.length()];
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2 = f6rOkeW) {
            f6rOkeW = f6rOkeW(i2, str);
            if (!EffectDef_ahYTF0COw.nxY6Wnl(str.charAt(i2))) {
                boolean Ads_z = false;
                while (f6rOkeW < str.length()) {
                    char charAt = str.charAt(f6rOkeW);
                    boolean z2 = EffectDef_ahYTF0COw.JDp16(charAt) == uDavj664.AAWjF6fH || EffectDef_ahYTF0COw.JDp16(charAt) == uDavj664.ETXmI || EffectDef_ahYTF0COw.JDp16(charAt) == uDavj664.QVd7WzeM;
                    char charAt2 = str.charAt(i2);
                    boolean z3 = 3585 <= charAt2 && charAt2 < 3631 && (charAt == 3635 || (charAt == 3634 && Ads_z));
                    if (!z2 && !z3) {
                        break;
                    }
                    if (charAt == 3661) {
                        Ads_z = true;
                    }
                    f6rOkeW = f6rOkeW(f6rOkeW, str);
                }
            }
            for (int i3 = i2; i3 < f6rOkeW; i3++) {
                ((int[]) this.QVd7WzeM)[i3] = i2;
                ((int[]) this.ETXmI)[i3] = f6rOkeW;
                ((int[]) this.yzolvGg)[i3] = i;
            }
            i++;
        }
        this.AAWjF6fH = i;
    }

    public static final void VqSO4Lt(long j) {
        long[] jArr = {141540322, 456640674, 1141397064, 993500330, 1614820873, 3337980909L, 410218731, 1716462158, 477127367};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        if (j % (((((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7) + jArr[6]) ^ (jArr[7] % 477127367)) != 0) {
            throw new e2();
        }
    }

    public static final int f6rOkeW(int i, String str) {
        int i2 = i + 1;
        return (i2 < str.length() && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i2))) ? i + 2 : i2;
    }

    public JSONObject AAWjF6fH() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.AAWjF6fH);
        jSONObject.put("Message", (String) this.QVd7WzeM);
        jSONObject.put("Domain", (String) this.ETXmI);
        kYvkGUN kyvkgun = (kYvkGUN) this.yzolvGg;
        if (kyvkgun == null) {
            jSONObject.put("Cause", "null");
            return jSONObject;
        }
        jSONObject.put("Cause", kyvkgun.AAWjF6fH());
        return jSONObject;
    }

    public long ADIKda() {
        long[] jArr = {491705403, 818579170, 1201981453, 810223590, 1243973916, 3701563257L, 554701476, 1889947178, 1780695788};
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        return this.AAWjF6fH * (((((((~j) & j2) | j3) + ((j & j4) | j5)) - jArr[5]) + jArr[6]) ^ (jArr[7] % 1780695788));
    }

    public long ETXmI() {
        try {
            v1 v1Var = (v1) this.ETXmI;
            b2 b2Var = (b2) this.QVd7WzeM;
            this.AAWjF6fH = this.AAWjF6fH + 1;
            return v1Var.QVd7WzeM(b2Var, r2);
        } catch (IndexOutOfBoundsException e) {
            throw new f2(e);
        }
    }

    public void HFMOOd6dn(long j) {
        long[] jArr = {2139842053, 728564241, 750932242, 1403848321, 1892818418, 4558981222L, 1919655804, 1856374729, 899334107};
        long j2 = jArr[0];
        long j3 = jArr[1];
        long j4 = jArr[2];
        long j5 = jArr[3];
        long j6 = jArr[4];
        long j7 = jArr[5];
        long j8 = jArr[6];
        long j9 = jArr[7];
        VqSO4Lt(j);
        long j10 = j / (((((((~j2) & j3) | j4) + ((j2 & j5) | j6)) - j7) + j8) ^ (j9 % 899334107));
        if (j10 < 0 || j10 > ((b2) this.QVd7WzeM).f6rOkeW.length) {
            throw new f2();
        }
        this.AAWjF6fH = (int) j10;
    }

    public b2 K9OlLG(long j) {
        int[] iArr = {1667674495, 1502201381, 1197125461, 478240810, 622476187, -1652496091, 840440151, 1203013321, 774318984};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int Ads_i8 = iArr[7];
        int QVd7WzeM = cJndfciT.QVd7WzeM((i2 & (~i)) | i3, (i & i4) | i5, i6, i7);
        VqSO4Lt(ADIKda() + j);
        int UI_i9 = this.AAWjF6fH;
        long j2 = UI_i9;
        b2 b2Var = (b2) this.QVd7WzeM;
        long j3 = (j >> ((Ads_i8 % 774318984) ^ QVd7WzeM)) + j2;
        if (j3 > b2Var.f6rOkeW.length || j3 < j2) {
            throw new f2();
        }
        try {
            int i10 = (int) j3;
            b2 yzolvGg = ((v1) this.ETXmI).yzolvGg(b2Var, UI_i9, i10);
            this.AAWjF6fH = i10;
            return yzolvGg;
        } catch (IndexOutOfBoundsException e) {
            throw new AssertionError(a2.f6rOkeW("CEiv6BFfPnitUE+D"), e);
        }
    }

    public long LyrUgTu() {
        int i = 0;
        long j = 0;
        while (i < 64) {
            try {
                v1 v1Var = (v1) this.ETXmI;
                b2 b2Var = (b2) this.QVd7WzeM;
                int i2 = this.AAWjF6fH;
                this.AAWjF6fH = i2 + 1;
                byte QVd7WzeM = v1Var.QVd7WzeM(b2Var, i2);
                j |= (QVd7WzeM & Byte.MAX_VALUE) << i;
                if (i == 63) {
                    if (QVd7WzeM > 1) {
                        throw new d2();
                    }
                    i = 63;
                }
                if ((QVd7WzeM & 128) == 0) {
                    return (-(j & 1)) ^ (j >>> 1);
                }
                i += 7;
            } catch (IndexOutOfBoundsException e) {
                throw new f2(e);
            }
        }
        throw new d2();
    }

    public void QVd7WzeM() {
        HandlerThread handlerThread;
        synchronized (this.QVd7WzeM) {
            try {
                PoseTrack_ATPsxy9L.QsFrG(this.AAWjF6fH > 0);
                int i = this.AAWjF6fH - 1;
                this.AAWjF6fH = i;
                if (i == 0 && (handlerThread = (HandlerThread) this.yzolvGg) != null) {
                    handlerThread.quit();
                    this.yzolvGg = null;
                    this.ETXmI = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Ads_q90 UgSSdblux() {
        Ads_q90 q90Var;
        kYvkGUN kyvkgun = (kYvkGUN) this.yzolvGg;
        if (kyvkgun == null) {
            q90Var = null;
        } else {
            q90Var = new Ads_q90(kyvkgun.AAWjF6fH, (String) kyvkgun.QVd7WzeM, (String) kyvkgun.ETXmI, null, null);
        }
        return new Ads_q90(this.AAWjF6fH, (String) this.QVd7WzeM, (String) this.ETXmI, q90Var, null);
    }

    public int ezDzCv6(int i) {
        float[] fArr = (float[]) this.QVd7WzeM;
        int floatToIntBits = Float.floatToIntBits(fArr[i + 2]) + ((Float.floatToIntBits(fArr[i + 1]) + (Float.floatToIntBits(fArr[i]) * 31)) * 31);
        int i2 = (floatToIntBits ^ (floatToIntBits >>> 16)) * (-2048144789);
        int i3 = (i2 ^ (i2 >>> 13)) * (-1028477387);
        return i3 ^ (i3 >>> 16);
    }

    public Looper l844Z() {
        Looper looper;
        Object obj = this.yzolvGg;
        synchronized (obj) {
            try {
                int i = this.AAWjF6fH;
                HandlerThread handlerThread = (HandlerThread) this.QVd7WzeM;
                if (i != 0) {
                    GLRender_Nah0nt.rGxYDgGQl(handlerThread, "Invalid state: handlerThread should already been initialized.");
                } else if (handlerThread == null) {
                    s90.f6rOkeW("Starting the looper thread.");
                    HandlerThread handlerThread2 = new HandlerThread("LooperProvider");
                    this.QVd7WzeM = handlerThread2;
                    handlerThread2.start();
                    this.ETXmI = new PtZjJ(((HandlerThread) this.QVd7WzeM).getLooper(), 3);
                    s90.f6rOkeW("Looper thread started.");
                } else {
                    s90.f6rOkeW("Resuming the looper thread");
                    obj.notifyAll();
                }
                this.AAWjF6fH++;
                looper = ((HandlerThread) this.QVd7WzeM).getLooper();
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public void pCMOplmOO(Throwable th) {
        boolean Ads_z = th instanceof TimeoutException;
        wz wzVar = (wz) this.yzolvGg;
        if (Ads_z) {
            wzVar.BeCsUfuE(Token.ASSIGN_MUL, 28, Billing_l20.rj2oTU);
            Billing_xl.pCMOplmOO("BillingClientTesting");
        } else {
            wzVar.BeCsUfuE(95, 28, Billing_l20.rj2oTU);
            Billing_xl.pCMOplmOO("BillingClientTesting");
        }
        ((Runnable) this.ETXmI).run();
    }

    public String toString() {
        switch (this.ADIKda) {
            case 0:
                try {
                    return AAWjF6fH().toString(2);
                } catch (JSONException unused) {
                    return "Error forming toString output.";
                }
            default:
                return super.toString();
        }
    }

    public boolean ul9uLJUM(int i) {
        return ((int[]) this.QVd7WzeM)[i] == i;
    }

    @Override // defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        ((d62) obj).AAWjF6fH(0, (w52) ((c62) this.QVd7WzeM).f6rOkeW, (p52) this.ETXmI, (mhYgwG) this.yzolvGg, this.AAWjF6fH);
    }

    @Override // defpackage.qe1
    public byte[] whjgU(int i, byte[] bArr) {
        if (i > this.AAWjF6fH) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        C1s14E c1s14E = (C1s14E) this.ETXmI;
        ((Mac) c1s14E.get()).update(bArr);
        return Arrays.copyOf(((Mac) c1s14E.get()).doFinal(), i);
    }

    public int yzolvGg() {
        try {
            v1 v1Var = (v1) this.ETXmI;
            b2 b2Var = (b2) this.QVd7WzeM;
            int i = this.AAWjF6fH;
            this.AAWjF6fH = i + 1;
            int QVd7WzeM = v1Var.QVd7WzeM(b2Var, i) & 255;
            v1 v1Var2 = (v1) this.ETXmI;
            b2 b2Var2 = (b2) this.QVd7WzeM;
            int i2 = this.AAWjF6fH;
            this.AAWjF6fH = i2 + 1;
            int QVd7WzeM2 = QVd7WzeM | ((v1Var2.QVd7WzeM(b2Var2, i2) & 255) << 8);
            v1 v1Var3 = (v1) this.ETXmI;
            b2 b2Var3 = (b2) this.QVd7WzeM;
            int i3 = this.AAWjF6fH;
            this.AAWjF6fH = i3 + 1;
            int QVd7WzeM3 = QVd7WzeM2 | ((v1Var3.QVd7WzeM(b2Var3, i3) & 255) << 16);
            v1 v1Var4 = (v1) this.ETXmI;
            b2 b2Var4 = (b2) this.QVd7WzeM;
            int i4 = this.AAWjF6fH;
            this.AAWjF6fH = i4 + 1;
            return (v1Var4.QVd7WzeM(b2Var4, i4) << 24) | QVd7WzeM3;
        } catch (IndexOutOfBoundsException e) {
            throw new f2(e);
        }
    }

    public kYvkGUN(int i, String str, String str2, kYvkGUN kyvkgun) {
        this.ADIKda = 0;
        this.AAWjF6fH = i;
        this.QVd7WzeM = str;
        this.ETXmI = str2;
        this.yzolvGg = kyvkgun;
    }

    public kYvkGUN(b2 b2Var, int i, v1 v1Var) {
        this.ADIKda = 3;
        this.QVd7WzeM = b2Var;
        this.AAWjF6fH = i;
        this.ETXmI = v1Var;
    }

    public kYvkGUN(tg1 tg1Var, SyYIMECNS syYIMECNS) {
        this.ADIKda = 10;
        l10 l10Var = new l10(24, syYIMECNS);
        Graphics_eUIIUBuip euiiubuip = new Graphics_eUIIUBuip(19);
        this.QVd7WzeM = tg1Var;
        this.ETXmI = l10Var;
        this.yzolvGg = euiiubuip;
        this.AAWjF6fH = 1048576;
    }

    public /* synthetic */ kYvkGUN(c62 c62Var, p52 p52Var, mhYgwG mhygwg, int i) {
        this.ADIKda = 9;
        this.QVd7WzeM = c62Var;
        this.ETXmI = p52Var;
        this.yzolvGg = mhygwg;
        this.AAWjF6fH = i;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value Ads_of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" Net_is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public kYvkGUN(String str, SecretKeySpec secretKeySpec) {
        int i;
        this.ADIKda = 6;
        C1s14E c1s14E = new C1s14E(1, this);
        this.ETXmI = c1s14E;
        if (PoseTrack_m6rBuRHqC.j8bBm6Bc(2)) {
            this.QVd7WzeM = str;
            this.yzolvGg = secretKeySpec;
            if (secretKeySpec.getEncoded().length >= 16) {
                switch (str.hashCode()) {
                    case -1823053428:
                        if (str.equals("HMACSHA1")) {
                            i = 20;
                            this.AAWjF6fH = i;
                            c1s14E.get();
                            return;
                        }
                        break;
                    case 392315023:
                        if (str.equals("HMACSHA224")) {
                            i = 28;
                            this.AAWjF6fH = i;
                            c1s14E.get();
                            return;
                        }
                        break;
                    case 392315118:
                        if (str.equals("HMACSHA256")) {
                            i = 32;
                            this.AAWjF6fH = i;
                            c1s14E.get();
                            return;
                        }
                        break;
                    case 392316170:
                        if (str.equals("HMACSHA384")) {
                            i = 48;
                            this.AAWjF6fH = i;
                            c1s14E.get();
                            return;
                        }
                        break;
                    case 392317873:
                        if (str.equals("HMACSHA512")) {
                            i = 64;
                            this.AAWjF6fH = i;
                            c1s14E.get();
                            return;
                        }
                        break;
                }
                throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(str));
            }
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        Analytics_BvM6dqV.QVd7WzeM("Can not use HMAC in FIPS-mode, as BoringCrypto module Net_is not available.");
        throw null;
    }

    public kYvkGUN(UI_zs zsVar) {
        this.ADIKda = 7;
        this.QVd7WzeM = zsVar.getLayoutParams();
        ViewParent parent = zsVar.getParent();
        this.yzolvGg = zsVar.tGbU5au();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            this.ETXmI = viewGroup;
            this.AAWjF6fH = viewGroup.indexOfChild(zsVar.EdgpIq());
            viewGroup.removeView(zsVar.EdgpIq());
            zsVar.eqTAAq9U7(true);
            return;
        }
        throw new b51("Could not get the parent Ads_of the WebView for an overlay.");
    }

    public kYvkGUN(wz wzVar, int i, ndJKljr9 ndjkljr9, Runnable runnable) {
        this.ADIKda = 5;
        this.AAWjF6fH = i;
        this.QVd7WzeM = ndjkljr9;
        this.ETXmI = runnable;
        this.yzolvGg = wzVar;
    }

    public kYvkGUN(int i) {
        this.ADIKda = i;
        switch (i) {
            case 8:
                this.QVd7WzeM = new Object();
                this.ETXmI = null;
                this.yzolvGg = null;
                this.AAWjF6fH = 0;
                break;
            default:
                this.QVd7WzeM = null;
                this.ETXmI = null;
                this.AAWjF6fH = 0;
                this.yzolvGg = new Object();
                break;
        }
    }

    public kYvkGUN(int i, float[] fArr) {
        this.ADIKda = 1;
        fArr.getClass();
        this.QVd7WzeM = fArr;
        int i2 = 16;
        while (i2 < i * 2) {
            i2 *= 2;
        }
        this.ETXmI = new int[i2];
        this.yzolvGg = new int[Math.max(16, i)];
    }
}
