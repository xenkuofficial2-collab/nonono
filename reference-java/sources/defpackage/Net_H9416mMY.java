package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import java.Ads_io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.Token;

/* loaded from: classes2.dex */
public final class Net_H9416mMY implements oPISZ {
    public static final Object yzolvGg = new Object();
    public String AAWjF6fH;
    public final gp59EoWi ADIKda;
    public final ArrayList ETXmI;
    public final Object HFMOOd6dn;
    public final HashSet QVd7WzeM;
    public final Ee9CXeMs UgSSdblux;
    public final AssetMgmt_rZXh6A5 ezDzCv6;
    public final Analytics_xAHeaZ f6rOkeW;
    public final uMhJuZ1D l844Z;
    public final ExecutorService pCMOplmOO;
    public final vsGwyF ul9uLJUM;
    public final Net_GU8NEk whjgU;

    static {
        new AtomicInteger(1);
    }

    public Net_H9416mMY(Analytics_xAHeaZ xaheaz, LBGuNyY lBGuNyY, ExecutorService executorService, gp59EoWi gp59eowi) {
        xaheaz.f6rOkeW();
        Net_GU8NEk gU8NEk = new Net_GU8NEk(xaheaz.f6rOkeW, lBGuNyY);
        AssetMgmt_rZXh6A5 rzxh6a5 = new AssetMgmt_rZXh6A5();
        rzxh6a5.AAWjF6fH = xaheaz;
        if (Graphics_gYOzq72AO.AAWjF6fH == null) {
            Graphics_gYOzq72AO.AAWjF6fH = new Graphics_gYOzq72AO(11);
        }
        Graphics_gYOzq72AO gyozq72ao = Graphics_gYOzq72AO.AAWjF6fH;
        if (vsGwyF.ezDzCv6 == null) {
            vsGwyF.ezDzCv6 = new vsGwyF(gyozq72ao);
        }
        vsGwyF vsgwyf = vsGwyF.ezDzCv6;
        uMhJuZ1D umhjuz1d = new uMhJuZ1D(new Analytics_HStHtFe4(2, xaheaz));
        Ee9CXeMs ee9CXeMs = new Ee9CXeMs();
        this.HFMOOd6dn = new Object();
        this.QVd7WzeM = new HashSet();
        this.ETXmI = new ArrayList();
        this.f6rOkeW = xaheaz;
        this.whjgU = gU8NEk;
        this.ezDzCv6 = rzxh6a5;
        this.ul9uLJUM = vsgwyf;
        this.l844Z = umhjuz1d;
        this.UgSSdblux = ee9CXeMs;
        this.pCMOplmOO = executorService;
        this.ADIKda = gp59eowi;
    }

    public final void ADIKda(Analytics_eOiE4Zo19 eoie4zo19) {
        synchronized (this.HFMOOd6dn) {
            try {
                Iterator it = this.ETXmI.iterator();
                while (it.hasNext()) {
                    if (((QTdfx3hu) it.next()).whjgU(eoie4zo19)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final Analytics_eOiE4Zo19 HFMOOd6dn(Analytics_eOiE4Zo19 eoie4zo19) {
        int responseCode;
        PhRr240 l844Z;
        String str = eoie4zo19.f6rOkeW;
        String str2 = 0;
        str2 = 0;
        str2 = 0;
        str2 = 0;
        if (str != null && str.length() == 11) {
            DAZDq dAZDq = (DAZDq) this.l844Z.get();
            dAZDq.getClass();
            String[] strArr = DAZDq.l844Z;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ippwg ippwgVar = new ippwg(H6OWkXZ5h.rj2oTU("|T|", dAZDq.whjgU, "|", strArr[i]));
                zAx5jKgdG zax5jkgdg = dAZDq.f6rOkeW;
                zax5jkgdg.getClass();
                String str3 = (String) EffectDef_kpF3wsvz.M2b6zB(eNIMli.ADIKda, new YxwFqnhGZ(zax5jkgdg, ippwgVar, str2, 26));
                if (str3 == null || str3.isEmpty()) {
                    i++;
                } else if (str3.startsWith("{")) {
                    try {
                        str2 = new JSONObject(str3).getString("token");
                    } catch (JSONException unused) {
                    }
                } else {
                    str2 = str3;
                }
            }
        }
        Analytics_xAHeaZ xaheaz = this.f6rOkeW;
        xaheaz.f6rOkeW();
        String str4 = xaheaz.ezDzCv6.f6rOkeW;
        xaheaz.f6rOkeW();
        String str5 = xaheaz.ezDzCv6.pCMOplmOO;
        xaheaz.f6rOkeW();
        String str6 = xaheaz.ezDzCv6.whjgU;
        Net_GU8NEk gU8NEk = this.whjgU;
        Graphics_dVNAZ1rfE dvnaz1rfe = gU8NEk.ezDzCv6;
        if (!dvnaz1rfe.f6rOkeW()) {
            throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
        }
        URL f6rOkeW = Net_GU8NEk.f6rOkeW("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection ezDzCv6 = gU8NEk.ezDzCv6(f6rOkeW, str4);
            try {
                try {
                    ezDzCv6.setRequestMethod("POST");
                    ezDzCv6.setDoOutput(true);
                    if (str2 != 0) {
                        ezDzCv6.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    Net_GU8NEk.HFMOOd6dn(ezDzCv6, str, str6);
                    responseCode = ezDzCv6.getResponseCode();
                    dvnaz1rfe.ezDzCv6(responseCode);
                } catch (IOException | AssertionError unused2) {
                }
                if ((responseCode >= 200 && responseCode < 300) == true) {
                    l844Z = Net_GU8NEk.l844Z(ezDzCv6);
                    ezDzCv6.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    Net_GU8NEk.whjgU(ezDzCv6, str6);
                    if (responseCode == 429) {
                        throw new ibhfVfH("Firebase servers have received too many requests from this client in a short period Ads_of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        PhRr240 phRr240 = new PhRr240(null, null, null, null, 2);
                        ezDzCv6.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        l844Z = phRr240;
                    }
                    ezDzCv6.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                int YjE2wtb2 = v9PYFr2V.YjE2wtb2(l844Z.l844Z);
                if (YjE2wtb2 != 0) {
                    if (YjE2wtb2 != 1) {
                        throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
                    }
                    oS992 f6rOkeW2 = eoie4zo19.f6rOkeW();
                    f6rOkeW2.HFMOOd6dn = "BAD CONFIG";
                    f6rOkeW2.whjgU = 5;
                    return f6rOkeW2.f6rOkeW();
                }
                String str7 = l844Z.whjgU;
                String str8 = l844Z.ezDzCv6;
                this.ul9uLJUM.f6rOkeW.getClass();
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                fQUmA fquma = l844Z.ul9uLJUM;
                String str9 = fquma.f6rOkeW;
                long j = fquma.whjgU;
                oS992 f6rOkeW3 = eoie4zo19.f6rOkeW();
                f6rOkeW3.f6rOkeW = str7;
                f6rOkeW3.whjgU = 4;
                f6rOkeW3.ezDzCv6 = str9;
                f6rOkeW3.ul9uLJUM = str8;
                f6rOkeW3.l844Z = j;
                byte Ads_b = (byte) (f6rOkeW3.pCMOplmOO | 1);
                f6rOkeW3.UgSSdblux = currentTimeMillis;
                f6rOkeW3.pCMOplmOO = (byte) (Ads_b | 2);
                return f6rOkeW3.f6rOkeW();
            } catch (Throwable th) {
                ezDzCv6.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
    
        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [Skjdi] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String UgSSdblux(Analytics_eOiE4Zo19 eoie4zo19) {
        PublicKey publicKey;
        Analytics_xAHeaZ xaheaz = this.f6rOkeW;
        xaheaz.f6rOkeW();
        String str = xaheaz.whjgU;
        boolean equals = str.equals("CHIME_ANDROID_SDK");
        Ee9CXeMs ee9CXeMs = this.UgSSdblux;
        if (!equals) {
            xaheaz.f6rOkeW();
        }
        if (eoie4zo19.whjgU == 1) {
            zAx5jKgdG zax5jkgdg = ((DAZDq) this.l844Z.get()).f6rOkeW;
            ippwg ippwgVar = DAZDq.ul9uLJUM;
            zax5jkgdg.getClass();
            ippwgVar.getClass();
            String str2 = 0;
            str2 = 0;
            str2 = 0;
            int i = 26;
            YxwFqnhGZ yxwFqnhGZ = new YxwFqnhGZ(zax5jkgdg, ippwgVar, str2, i);
            eNIMli enimli = eNIMli.ADIKda;
            String str3 = (String) EffectDef_kpF3wsvz.M2b6zB(enimli, yxwFqnhGZ);
            if (str3 != null) {
                str2 = str3;
            } else {
                ippwg ippwgVar2 = DAZDq.ezDzCv6;
                ippwgVar2.getClass();
                String str4 = (String) EffectDef_kpF3wsvz.M2b6zB(enimli, new YxwFqnhGZ(zax5jkgdg, ippwgVar2, str2, i));
                if (str4 != null) {
                    try {
                        publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str4, 8)));
                    } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                        e.toString();
                        publicKey = null;
                    }
                    if (publicKey != null) {
                        try {
                            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
                            digest[0] = (byte) (((digest[0] & 15) + Token.DOT) & 255);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            ee9CXeMs.getClass();
            return Ee9CXeMs.f6rOkeW();
        }
        ee9CXeMs.getClass();
        return Ee9CXeMs.f6rOkeW();
    }

    public final w42 ezDzCv6() {
        String str;
        l844Z();
        synchronized (this) {
            str = this.AAWjF6fH;
        }
        if (str != null) {
            return PoseTrack_RG1xsfDXV.wZgCypW(str);
        }
        pvwaZB pvwazb = new pvwaZB();
        pNZALiIt pnzaliit = new pNZALiIt(pvwazb);
        synchronized (this.HFMOOd6dn) {
            this.ETXmI.add(pnzaliit);
        }
        w42 w42Var = pvwazb.f6rOkeW;
        this.pCMOplmOO.execute(new fTdiZXit(this, 1));
        return w42Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
    
        r3 = UgSSdblux(r2);
        r4 = r7.ezDzCv6;
        r2 = r2.f6rOkeW();
        r2.f6rOkeW = r3;
        r2.whjgU = 3;
        r2 = r2.f6rOkeW();
        r4.ETXmI(r2);
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f6rOkeW() {
        Analytics_eOiE4Zo19 K9OlLG;
        int i;
        synchronized (yzolvGg) {
            try {
                Analytics_xAHeaZ xaheaz = this.f6rOkeW;
                xaheaz.f6rOkeW();
                MediaCodec_khwFzL ETXmI = MediaCodec_khwFzL.ETXmI(xaheaz.f6rOkeW);
                try {
                    K9OlLG = this.ezDzCv6.K9OlLG();
                    int i2 = K9OlLG.whjgU;
                    i = 0;
                    boolean Ads_z = true;
                    if (i2 != 2 && i2 != 1) {
                        Ads_z = false;
                    }
                    if (ETXmI != null) {
                        ETXmI.O6GpiiET();
                    }
                } catch (Throwable th) {
                    if (ETXmI != null) {
                        ETXmI.O6GpiiET();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ADIKda(K9OlLG);
        this.ADIKda.execute(new fTdiZXit(this, i));
    }

    public final void l844Z() {
        Analytics_xAHeaZ xaheaz = this.f6rOkeW;
        xaheaz.f6rOkeW();
        GLRender_Nah0nt.VqSO4Lt(xaheaz.ezDzCv6.whjgU, "Please set your Application ID. A valid Firebase App ID Net_is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xaheaz.f6rOkeW();
        GLRender_Nah0nt.VqSO4Lt(xaheaz.ezDzCv6.pCMOplmOO, "Please set your Project ID. A valid Firebase Project ID Net_is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xaheaz.f6rOkeW();
        GLRender_Nah0nt.VqSO4Lt(xaheaz.ezDzCv6.f6rOkeW, "Please set a valid API key. A Firebase API key Net_is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        xaheaz.f6rOkeW();
        String str = xaheaz.ezDzCv6.whjgU;
        Pattern pattern = vsGwyF.whjgU;
        GLRender_Nah0nt.ETXmI("Please set your Application ID. A valid Firebase App ID Net_is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        xaheaz.f6rOkeW();
        GLRender_Nah0nt.ETXmI("Please set a valid API key. A Firebase API key Net_is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", vsGwyF.whjgU.matcher(xaheaz.ezDzCv6.f6rOkeW).matches());
    }

    public final void pCMOplmOO(Exception exc) {
        synchronized (this.HFMOOd6dn) {
            try {
                Iterator it = this.ETXmI.iterator();
                while (it.hasNext()) {
                    if (((QTdfx3hu) it.next()).f6rOkeW(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final w42 ul9uLJUM() {
        l844Z();
        pvwaZB pvwazb = new pvwaZB();
        n5N97v0b n5n97v0b = new n5N97v0b(this.ul9uLJUM, pvwazb);
        synchronized (this.HFMOOd6dn) {
            this.ETXmI.add(n5n97v0b);
        }
        w42 w42Var = pvwazb.f6rOkeW;
        this.pCMOplmOO.execute(new fTdiZXit(this, 2));
        return w42Var;
    }

    public final Analytics_eOiE4Zo19 whjgU(Analytics_eOiE4Zo19 eoie4zo19) {
        String str;
        int responseCode;
        fQUmA fquma;
        fQUmA fquma2;
        Net_GU8NEk gU8NEk = this.whjgU;
        Analytics_xAHeaZ xaheaz = this.f6rOkeW;
        xaheaz.f6rOkeW();
        String str2 = xaheaz.ezDzCv6.f6rOkeW;
        String str3 = eoie4zo19.f6rOkeW;
        Analytics_xAHeaZ xaheaz2 = this.f6rOkeW;
        xaheaz2.f6rOkeW();
        String str4 = xaheaz2.ezDzCv6.pCMOplmOO;
        String str5 = eoie4zo19.ul9uLJUM;
        Graphics_dVNAZ1rfE dvnaz1rfe = gU8NEk.ezDzCv6;
        if (!dvnaz1rfe.f6rOkeW()) {
            throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
        }
        URL f6rOkeW = Net_GU8NEk.f6rOkeW("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        int i = 0;
        while (i <= 1) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection ezDzCv6 = gU8NEk.ezDzCv6(f6rOkeW, str2);
            try {
                try {
                    ezDzCv6.setRequestMethod("POST");
                    ezDzCv6.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    ezDzCv6.setDoOutput(true);
                    Net_GU8NEk.pCMOplmOO(ezDzCv6);
                    responseCode = ezDzCv6.getResponseCode();
                    dvnaz1rfe.ezDzCv6(responseCode);
                } finally {
                    ezDzCv6.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
                str = str5;
            }
            if (responseCode >= 200 && responseCode < 300) {
                fquma2 = Net_GU8NEk.UgSSdblux(ezDzCv6);
            } else {
                Net_GU8NEk.whjgU(ezDzCv6, null);
                str = str5;
                if (responseCode == 401 || responseCode == 404) {
                    if (((byte) (0 | 1)) != 1) {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                    fquma = new fQUmA(3, 0L, null);
                } else {
                    if (responseCode == 429) {
                        throw new ibhfVfH("Firebase servers have received too many requests from this client in a short period Ads_of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        fquma = new fQUmA(2, 0L, null);
                    }
                    i++;
                    str5 = str;
                }
                ezDzCv6.disconnect();
                TrafficStats.clearThreadStatsTag();
                fquma2 = fquma;
            }
            int YjE2wtb2 = v9PYFr2V.YjE2wtb2(fquma2.ezDzCv6);
            if (YjE2wtb2 == 0) {
                String str6 = fquma2.f6rOkeW;
                long j = fquma2.whjgU;
                this.ul9uLJUM.f6rOkeW.getClass();
                long currentTimeMillis = System.currentTimeMillis() / 1000;
                oS992 f6rOkeW2 = eoie4zo19.f6rOkeW();
                f6rOkeW2.ezDzCv6 = str6;
                f6rOkeW2.l844Z = j;
                byte Ads_b = (byte) (f6rOkeW2.pCMOplmOO | 1);
                f6rOkeW2.UgSSdblux = currentTimeMillis;
                f6rOkeW2.pCMOplmOO = (byte) (Ads_b | 2);
                return f6rOkeW2.f6rOkeW();
            }
            if (YjE2wtb2 == 1) {
                oS992 f6rOkeW3 = eoie4zo19.f6rOkeW();
                f6rOkeW3.HFMOOd6dn = "BAD CONFIG";
                f6rOkeW3.whjgU = 5;
                return f6rOkeW3.f6rOkeW();
            }
            if (YjE2wtb2 != 2) {
                throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
            }
            synchronized (this) {
                this.AAWjF6fH = null;
            }
            oS992 f6rOkeW4 = eoie4zo19.f6rOkeW();
            f6rOkeW4.whjgU = 2;
            return f6rOkeW4.f6rOkeW();
        }
        throw new ibhfVfH("Firebase Installations Service Net_is unavailable. Please try again later.");
    }
}
