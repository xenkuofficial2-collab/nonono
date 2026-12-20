package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class au0 implements b0RV0Gzu {
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final int ul9uLJUM;
    public final byte[] whjgU;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r8 != 78) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
    
        if (UI_r6.length != 8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        r8 = 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        defpackage.PoseTrack_ATPsxy9L.IexGxNR(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        r8 = 78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
    
        if (r5.equals("auxiliary.tracks.length") != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r5.equals("auxiliary.tracks.offset") != false) goto L16;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public au0(String str, byte[] bArr, int i, int i2) {
        byte Ads_b;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals("com.android.capture.fps")) {
                    if (i2 == 23) {
                        if (bArr.length == 4) {
                            i2 = 23;
                            PoseTrack_ATPsxy9L.IexGxNR(r1);
                            break;
                        } else {
                            i2 = 23;
                        }
                    }
                    r1 = false;
                    PoseTrack_ATPsxy9L.IexGxNR(r1);
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i2 == 75) {
                        if (bArr.length == 1 && ((Ads_b = bArr[0]) == 0 || Ads_b == 1)) {
                            i2 = 75;
                            PoseTrack_ATPsxy9L.IexGxNR(r1);
                            break;
                        } else {
                            i2 = 75;
                        }
                    }
                    r1 = false;
                    PoseTrack_ATPsxy9L.IexGxNR(r1);
                }
                break;
            case 1011693540:
                break;
            case 1098277265:
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    PoseTrack_ATPsxy9L.IexGxNR(i2 == 0);
                    break;
                }
                break;
        }
        this.f6rOkeW = str;
        this.whjgU = bArr;
        this.ezDzCv6 = i;
        this.ul9uLJUM = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && au0.class == obj.getClass()) {
            au0 au0Var = (au0) obj;
            if (this.f6rOkeW.equals(au0Var.f6rOkeW) && Arrays.equals(this.whjgU, au0Var.whjgU) && this.ezDzCv6 == au0Var.ezDzCv6 && this.ul9uLJUM == au0Var.ul9uLJUM) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.whjgU) + ((this.f6rOkeW.hashCode() + 527) * 31)) * 31) + this.ezDzCv6) * 31) + this.ul9uLJUM;
    }

    public final String toString() {
        String sb;
        String str = this.f6rOkeW;
        byte[] bArr = this.whjgU;
        int i = this.ul9uLJUM;
        if (i == 0) {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList whjgU = whjgU();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("track types = ");
                EffectDef_lpDEzQ097.QsFrG(sb2, whjgU.iterator(), ",");
                sb = sb2.toString();
            }
            String str2 = to0.f6rOkeW;
            sb = d61.UgSSdblux.UgSSdblux().HFMOOd6dn(bArr.length, bArr);
        } else if (i == 1) {
            String str3 = to0.f6rOkeW;
            sb = new String(bArr, StandardCharsets.UTF_8);
        } else if (i == 23) {
            sb = String.valueOf(Float.intBitsToFloat(EffectDef_QiFiuoIc.K9OlLG(bArr)));
        } else if (i == 67) {
            sb = String.valueOf(EffectDef_QiFiuoIc.K9OlLG(bArr));
        } else if (i != 75) {
            if (i == 78) {
                sb = String.valueOf(new xi0(bArr).AAWjF6fH());
            }
            String str22 = to0.f6rOkeW;
            sb = d61.UgSSdblux.UgSSdblux().HFMOOd6dn(bArr.length, bArr);
        } else {
            sb = String.valueOf(Byte.toUnsignedInt(bArr[0]));
        }
        return x81uH1X.wZgCypW(new StringBuilder(String.valueOf(str).length() + 18 + String.valueOf(sb).length()), "mdta: key=", str, ", value=", sb);
    }

    public final ArrayList whjgU() {
        PoseTrack_ATPsxy9L.rinpGNjq6("Metadata Net_is not an auxiliary tracks map", this.f6rOkeW.equals("auxiliary.tracks.map"));
        byte[] bArr = this.whjgU;
        byte Ads_b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Ads_b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2] & 255));
        }
        return arrayList;
    }
}
