package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.JsonWriter;
import java.util.Map;

/* loaded from: classes2.dex */
public final class f91 implements ht0, yt1 {
    public static final f91 ETXmI;
    public static final f91 K9OlLG;
    public static final f91 LyrUgTu;
    public static final f91 QVd7WzeM;
    public static final f91 VqSO4Lt;
    public static final f91 qLct9R1Ik;
    public static final f91 rj2oTU;
    public static final f91 wZgCypW;
    public static final f91 yzolvGg;
    public final String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    static {
        int i = 0;
        QVd7WzeM = new f91("UNKNOWN_KEYMATERIAL", i);
        ETXmI = new f91("SYMMETRIC", i);
        yzolvGg = new f91("ASYMMETRIC_PRIVATE", i);
        LyrUgTu = new f91("ASYMMETRIC_PUBLIC", i);
        wZgCypW = new f91("REMOTE", i);
        int i2 = 1;
        K9OlLG = new f91("TINK", i2);
        VqSO4Lt = new f91("NO_PREFIX", i2);
        int i3 = 2;
        qLct9R1Ik = new f91("IEEE_P1363", i3);
        rj2oTU = new f91("DER", i3);
    }

    public f91() {
        this.ADIKda = 3;
        this.AAWjF6fH = (String) EffectDef_q6Jrxn.l844Z.udFZ2CUi();
    }

    public static f91 ezDzCv6(xi0 xi0Var) {
        String str;
        xi0Var.lfEweIeJ(2);
        int BeCsUfuE = xi0Var.BeCsUfuE();
        int i = BeCsUfuE >> 1;
        int i2 = BeCsUfuE & 1;
        int BeCsUfuE2 = xi0Var.BeCsUfuE() >> 3;
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        int i3 = BeCsUfuE2 | (i2 << 5);
        String str2 = i < 10 ? ".0" : ".";
        int length = str2.length() + 4;
        int length2 = String.valueOf(i).length();
        int length3 = String.valueOf(i3).length();
        String str3 = i3 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(cJndfciT.efpUr(length + length2, length3, str3));
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
        sb.append(i3);
        return new f91(sb.toString(), 6);
    }

    @Override // defpackage.ht0
    public Object f6rOkeW() {
        HandlerThread handlerThread = new HandlerThread(this.AAWjF6fH, 10);
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    @Override // defpackage.yt1
    public /* synthetic */ void pCMOplmOO(JsonWriter jsonWriter) {
        Object obj = Net_jv1.whjgU;
        jsonWriter.name("params").beginObject();
        String str = this.AAWjF6fH;
        if (str != null) {
            jsonWriter.name("error_description").value(str);
        }
        jsonWriter.endObject();
    }

    public String toString() {
        int i = this.ADIKda;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
            case 1:
            case 2:
                return str;
            default:
                return super.toString();
        }
    }

    public String whjgU(Map map) {
        Uri.Builder buildUpon = Uri.parse(this.AAWjF6fH).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return buildUpon.build().toString();
    }

    public /* synthetic */ f91(String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }
}
