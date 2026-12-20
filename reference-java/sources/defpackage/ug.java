package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final /* synthetic */ class ug implements h21 {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ String whjgU;

    public /* synthetic */ ug(String str, int i) {
        this.f6rOkeW = i;
        this.whjgU = str;
    }

    @Override // defpackage.h21
    public final Object apply(Object obj) {
        int i = this.f6rOkeW;
        String str = this.whjgU;
        switch (i) {
            case 0:
                String str2 = (String) obj;
                UI_rg rgVar = xg.f6rOkeW;
                if (str2 == null) {
                    return str;
                }
                if (((Boolean) zd.UgSSdblux.udFZ2CUi()).booleanValue()) {
                    String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                    String host = Uri.parse(str).getHost();
                    for (int i2 = 0; i2 < 3; i2++) {
                        if (!host.endsWith(strArr[i2])) {
                        }
                    }
                    return str;
                }
                String str3 = (String) zd.f6rOkeW.udFZ2CUi();
                String str4 = (String) zd.whjgU.udFZ2CUi();
                if (!TextUtils.isEmpty(str3)) {
                    str = str.replace(str3, str2);
                }
                if (TextUtils.isEmpty(str4)) {
                    return str;
                }
                Uri parse = Uri.parse(str);
                return TextUtils.isEmpty(parse.getQueryParameter(str4)) ? parse.buildUpon().appendQueryParameter(str4, str2).toString() : str;
            case 1:
                Throwable th = (Throwable) obj;
                UI_rg rgVar2 = xg.f6rOkeW;
                if (((Boolean) zd.ADIKda.udFZ2CUi()).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("prepareClickUrl.attestation2", th);
                }
                return str;
            case 2:
                return new h70(str, (Ads_we) obj);
            default:
                Throwable th2 = (Throwable) obj;
                vj0 vj0Var = lk0.AAWjF6fH;
                int i3 = s90.whjgU;
                s90.ul9uLJUM("Error calling adapter: ".concat(String.valueOf(str)));
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DlTIRa)).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.l844Z("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str)), th2);
                    return null;
                }
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str)), th2);
                return null;
        }
    }
}
