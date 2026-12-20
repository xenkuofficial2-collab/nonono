package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.PatternSyntaxException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class fc0 {
    public final Executor ezDzCv6;
    public final Context f6rOkeW;
    public final AtomicReference ul9uLJUM = new AtomicReference("");
    public final vQk05GH whjgU;

    public fc0(Context context, vQk05GH vqk05gh, jq jqVar) {
        this.f6rOkeW = context;
        this.whjgU = vqk05gh;
        this.ezDzCv6 = jqVar;
    }

    public static final String ezDzCv6(String str) {
        String str2 = new String(Base64.decode((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.DKrJny), 10), StandardCharsets.UTF_8);
        String str3 = new String(Base64.decode(str, 0));
        oj0 oj0Var = UI_d22.ETXmI;
        char[] charArray = str3.toCharArray();
        for (int i = 0; i < charArray.length; i++) {
            charArray[i] = (char) (charArray[i] ^ str2.charAt(i % str2.length()));
        }
        return new String(charArray);
    }

    public final String f6rOkeW() {
        qc qcVar = PoseTrack_tc.mabtIzrE;
        g5 g5Var = g5.l844Z;
        Ads_sc scVar = g5Var.ezDzCv6;
        Ads_sc scVar2 = g5Var.ezDzCv6;
        if (!((Boolean) scVar.f6rOkeW(qcVar)).booleanValue() || ((String) scVar2.f6rOkeW(PoseTrack_tc.GNxzq85x)).isEmpty() || ((String) scVar2.f6rOkeW(PoseTrack_tc.fxCD7W)).isEmpty() || ((String) scVar2.f6rOkeW(PoseTrack_tc.DKrJny)).isEmpty()) {
            return null;
        }
        String str = (String) this.ul9uLJUM.get();
        if (!str.isEmpty()) {
            return str;
        }
        this.ezDzCv6.execute(new UI_n50(5, this));
        return null;
    }

    public final String whjgU() {
        String str;
        vQk05GH vqk05gh = this.whjgU;
        String str2 = null;
        if (vqk05gh.ETXmI) {
            str = Graphics_xt.class.getName();
        } else {
            try {
                str = (String) new JSONObject(ezDzCv6((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.GNxzq85x))).get(Integer.toString(vqk05gh.QVd7WzeM));
            } catch (ClassCastException | IllegalArgumentException | NullPointerException | JSONException e) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.r8XD9sx)).booleanValue()) {
                    h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SdkIE", e);
                }
                str = null;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return "2";
        }
        try {
            str2 = ezDzCv6((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.fxCD7W));
        } catch (IllegalArgumentException e2) {
            if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.r8XD9sx)).booleanValue()) {
                h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("SdkIE", e2);
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return "3";
        }
        try {
            for (Method method : this.f6rOkeW.getClassLoader().loadClass(str).getDeclaredMethods()) {
                if (method.getName().matches(str2)) {
                    return "1";
                }
            }
            return "0";
        } catch (ClassNotFoundException unused) {
            return "4";
        } catch (NoClassDefFoundError unused2) {
            return "6";
        } catch (SecurityException unused3) {
            return "7";
        } catch (PatternSyntaxException unused4) {
            return "5";
        }
    }
}
