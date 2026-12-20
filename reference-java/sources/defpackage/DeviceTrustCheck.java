package defpackage;

import android.content.Context;
import com.angkin.keyflow.nativeverify.NativeIdentity;
import java.Ads_io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class DeviceTrustCheck extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Context QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ DeviceTrustCheck(Context context, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = context;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                DeviceTrustCheck lFDtkYYx = new DeviceTrustCheck(this.QVd7WzeM, skjdi, 0);
                lFDtkYYx.AAWjF6fH = obj;
                return lFDtkYYx;
            case 1:
                DeviceTrustCheck lFDtkYYx2 = new DeviceTrustCheck(this.QVd7WzeM, skjdi, 1);
                lFDtkYYx2.AAWjF6fH = obj;
                return lFDtkYYx2;
            case 2:
                DeviceTrustCheck lFDtkYYx3 = new DeviceTrustCheck(this.QVd7WzeM, skjdi, 2);
                lFDtkYYx3.AAWjF6fH = obj;
                return lFDtkYYx3;
            default:
                DeviceTrustCheck lFDtkYYx4 = new DeviceTrustCheck(this.QVd7WzeM, skjdi, 3);
                lFDtkYYx4.AAWjF6fH = obj;
                return lFDtkYYx4;
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                ((DeviceTrustCheck) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
            case 1:
                return ((DeviceTrustCheck) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            case 2:
                return ((DeviceTrustCheck) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            default:
                ((DeviceTrustCheck) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r11 == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v23, types: [YMaSk] */
    /* JADX WARN: Type inference failed for: r5v0, types: [DataModel_QTFpCLH] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? qTFpCLH;
        Object qTFpCLH2;
        DataModel_QTFpCLH qTFpCLH3;
        switch (this.ADIKda) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                String str = n6SIWY.f6rOkeW;
                int i = 1;
                try {
                    Analytics_xAHeaZ whjgU = Analytics_xAHeaZ.whjgU();
                    whjgU.f6rOkeW();
                    Analytics_Y2LQdvT y2LQdvT = whjgU.ezDzCv6;
                    y2LQdvT.getClass();
                    if (n6SIWY.whjgU(y2LQdvT.pCMOplmOO, y2LQdvT.whjgU)) {
                        Analytics_xAHeaZ whjgU2 = Analytics_xAHeaZ.whjgU();
                        whjgU2.f6rOkeW();
                        Net_oej9VB3 f6rOkeW = ((Analytics_viSpF) whjgU2.ul9uLJUM.f6rOkeW(Analytics_viSpF.class)).f6rOkeW();
                        f6rOkeW.getClass();
                        WMevd wMevd = new WMevd(0);
                        if (3600 < 0) {
                            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. 3600 Net_is an invalid argument");
                        }
                        wMevd.whjgU = 3600L;
                        WMevd wMevd2 = new WMevd();
                        wMevd2.f6rOkeW = wMevd.f6rOkeW;
                        wMevd2.whjgU = wMevd.whjgU;
                        PoseTrack_RG1xsfDXV.QVd7WzeM(new NTD8U(f6rOkeW, 1, wMevd2), f6rOkeW.whjgU);
                        Map singletonMap = Collections.singletonMap(n6SIWY.f6rOkeW, Boolean.TRUE);
                        singletonMap.getClass();
                        f6rOkeW.UgSSdblux(singletonMap);
                        f6rOkeW.f6rOkeW().whjgU(new g0gSAS22c(f6rOkeW, 2));
                        f6rOkeW.whjgU().whjgU(new g0gSAS22c(f6rOkeW, 3));
                        q2XPLm q2xplm = new q2XPLm(f6rOkeW);
                        UI_un0 un0Var = f6rOkeW.AAWjF6fH;
                        synchronized (un0Var) {
                            ((LinkedHashSet) un0Var.AAWjF6fH).add(q2xplm);
                            un0Var.pCMOplmOO();
                        }
                        HashSet hashSet = jsGAsd.f6rOkeW;
                        jsGAsd.whjgU(null, null, 3, "listening");
                    } else {
                        HashSet hashSet2 = jsGAsd.f6rOkeW;
                        jsGAsd.whjgU("on/foreign", null, 6, null);
                    }
                } catch (Throwable unused) {
                }
                Set set = kTEmRQrkC.f6rOkeW;
                Context context = this.QVd7WzeM;
                context.getClass();
                boolean l844Z = kTEmRQrkC.l844Z("pm", kTEmRQrkC.whjgU(kTEmRQrkC.ezDzCv6(context)));
                if (!l844Z) {
                    bW8tfPp bw8tfpp = nz7Qygf.f6rOkeW;
                    nz7Qygf.l844Z();
                }
                Context context2 = this.QVd7WzeM;
                context2.getClass();
                try {
                    String efpUr = Graphics_k91.efpUr(kTEmRQrkC.f6rOkeW(kTEmRQrkC.ezDzCv6(context2)));
                    HashSet hashSet3 = jsGAsd.f6rOkeW;
                    try {
                        p2R7XI.f6rOkeW().ezDzCv6("vault_ok", !l844Z ? "na" : efpUr == null ? "Ads_ok" : "fail");
                    } catch (Throwable unused2) {
                    }
                    if (l844Z && efpUr != null && jsGAsd.l844Z.compareAndSet(false, true)) {
                        p2R7XI.f6rOkeW().whjgU(new GWv0u(efpUr, 4));
                    }
                } catch (Throwable unused3) {
                }
                NativeIdentity nativeIdentity = NativeIdentity.f6rOkeW;
                Context context3 = this.QVd7WzeM;
                context3.getClass();
                String ezDzCv6 = nativeIdentity.ezDzCv6(context3);
                String str2 = !NativeIdentity.whjgU ? "unavailable" : ezDzCv6 == null ? "unknown" : kTEmRQrkC.f6rOkeW.contains(ezDzCv6) ? "trusted" : "foreign";
                Context context4 = this.QVd7WzeM;
                context4.getClass();
                String whjgU3 = nativeIdentity.whjgU(context4);
                Context context5 = this.QVd7WzeM;
                try {
                    Set set2 = kTEmRQrkC.f6rOkeW;
                    context5.getClass();
                    List<byte[]> f6rOkeW2 = kTEmRQrkC.f6rOkeW(kTEmRQrkC.ezDzCv6(context5));
                    qTFpCLH = new ArrayList(vughN.nRQYckxJL(f6rOkeW2, 10));
                    for (byte[] bArr : f6rOkeW2) {
                        byte[] bArr2 = VPJTV.f6rOkeW;
                        bArr.getClass();
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.update(VPJTV.f6rOkeW);
                        messageDigest.update(bArr);
                        byte[] digest = messageDigest.digest();
                        digest.getClass();
                        qTFpCLH.add(vgE25n5N.qKXwb9(digest, "", new eLrpWci2(27), 30));
                    }
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                iSrlW8ZYG isrlw8zyg = iSrlW8ZYG.ADIKda;
                boolean Ads_z = qTFpCLH instanceof DataModel_QTFpCLH;
                iSrlW8ZYG isrlw8zyg2 = qTFpCLH;
                if (Ads_z) {
                    isrlw8zyg2 = isrlw8zyg;
                }
                String str3 = whjgU3 == null ? "na" : isrlw8zyg2.contains(whjgU3) ? "match" : "mismatch";
                HashSet hashSet4 = jsGAsd.f6rOkeW;
                boolean f6rOkeW3 = NativeIdentity.f6rOkeW.f6rOkeW();
                try {
                    p2R7XI f6rOkeW4 = p2R7XI.f6rOkeW();
                    f6rOkeW4.ezDzCv6("native_id", str2);
                    WorkMgr_xPpWBp xppwbp = f6rOkeW4.f6rOkeW;
                    ((oTeQW) ((UI_un0) xppwbp.LyrUgTu).AAWjF6fH).f6rOkeW(new eqYVbwT(i, xppwbp, "native_id_load", Boolean.toString(f6rOkeW3)));
                    f6rOkeW4.ezDzCv6("native_kek", str3);
                } catch (Throwable unused4) {
                }
                bW8tfPp bw8tfpp2 = pQcyLM.f6rOkeW;
                String packageName = this.QVd7WzeM.getPackageName();
                packageName.getClass();
                if (!l844Z || str2.equals("foreign") || !packageName.equals("com.angkin.keyflow")) {
                    bW8tfPp bw8tfpp3 = pQcyLM.f6rOkeW;
                    Boolean bool = Boolean.TRUE;
                    bw8tfpp3.getClass();
                    bw8tfpp3.AAWjF6fH(null, bool);
                }
                return RHta768t.f6rOkeW;
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Context context6 = this.QVd7WzeM;
                try {
                    Graphics_yhKfRoIU yhkfroiu = Graphics_yhKfRoIU.VqSO4Lt;
                    context6.getClass();
                    qTFpCLH2 = BVWVeKmIb.pKfbhz1(PXGrCl.NypfFTf(PXGrCl.nxY6Wnl(Graphics_yhKfRoIU.Iae6nVod2(yhkfroiu.fOimT(context6)).AAWjF6fH())), new pLeqNID(15, new hmdnWs(29)));
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                return qTFpCLH2 instanceof DataModel_QTFpCLH ? iSrlW8ZYG.ADIKda : qTFpCLH2;
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                Context context7 = this.QVd7WzeM;
                try {
                    List list = BBKhA.f6rOkeW;
                    context7.getClass();
                    ?? r10 = (YMaSk) EffectDef_AzTh91e.w1oFEcp8(new File(context7.getFilesDir(), "layer_clipboard.json"), new Graphics_Owk69U7t(19));
                    if (r10 != 0) {
                        boolean isEmpty = r10.whjgU.isEmpty();
                        qTFpCLH3 = r10;
                        break;
                    }
                    qTFpCLH3 = null;
                } catch (Throwable th3) {
                    qTFpCLH3 = new DataModel_QTFpCLH(th3);
                }
                if (qTFpCLH3 instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH3;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    t1WXl4G.whjgU.ul9uLJUM(this.QVd7WzeM);
                } catch (Throwable unused5) {
                }
                return RHta768t.f6rOkeW;
        }
    }
}
