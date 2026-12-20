package defpackage;

import java.Ads_io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes2.dex */
public final class n9 extends q0 {
    public final /* synthetic */ byte[] LjzdkTaiR;
    public final Object O6GpiiET;
    public final /* synthetic */ Map kYyJL6z;
    public final /* synthetic */ Net_jv1 u7AVZt5;
    public final ba v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public n9(ld ldVar, int i, String str, ba baVar, Analytics_xm xmVar, byte[] bArr, Map map, Net_jv1 jv1Var) {
        super(i, str, xmVar);
        this.LjzdkTaiR = bArr;
        this.kYyJL6z = map;
        this.u7AVZt5 = jv1Var;
        this.O6GpiiET = new Object();
        this.v1apS = baVar;
    }

    @Override // defpackage.q0
    public final void ADIKda(Object obj) {
        ba baVar;
        String str = (String) obj;
        Net_jv1 jv1Var = this.u7AVZt5;
        if (Net_jv1.ezDzCv6() && str != null) {
            jv1Var.l844Z("onNetworkResponseBody", new yc0(11, str.getBytes()));
        }
        synchronized (this.O6GpiiET) {
            baVar = this.v1apS;
        }
        baVar.f6rOkeW(str);
    }

    @Override // defpackage.q0
    public final byte[] UgSSdblux() {
        byte[] bArr = this.LjzdkTaiR;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    @Override // defpackage.q0
    public final Map l844Z() {
        Map map = this.kYyJL6z;
        return map == null ? Collections.EMPTY_MAP : map;
    }

    @Override // defpackage.q0
    public final dFMsijD pCMOplmOO(m0 m0Var) {
        String str;
        String str2;
        byte[] bArr = m0Var.whjgU;
        try {
            Map map = m0Var.ezDzCv6;
            String str3 = "ISO-8859-1";
            if (map != null && (str2 = (String) map.get("Content-Type")) != null) {
                String[] split = str2.split(";", 0);
                int i = 1;
                while (true) {
                    if (i >= split.length) {
                        break;
                    }
                    String[] split2 = split[i].trim().split("=", 0);
                    if (split2.length == 2 && split2[0].equals("charset")) {
                        str3 = split2[1];
                        break;
                    }
                    i++;
                }
            }
            str = new String(bArr, str3);
        } catch (UnsupportedEncodingException unused) {
            str = new String(bArr);
        }
        return new dFMsijD(str, PoseTrack_RG1xsfDXV.efpUr(m0Var));
    }
}
