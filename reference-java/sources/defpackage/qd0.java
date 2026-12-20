package defpackage;

import android.text.TextUtils;
import android.util.Base64;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class qd0 implements qo0 {
    public static final Pattern yzolvGg = Pattern.compile("([^;]+=[^;]+)(;\\s|$)", 2);
    public final hp0 AAWjF6fH;
    public final String ADIKda;
    public final ku ETXmI;
    public final kp0 QVd7WzeM;

    public qd0(String str, kp0 kp0Var, hp0 hp0Var, ku kuVar) {
        this.ADIKda = str;
        this.QVd7WzeM = kp0Var;
        this.AAWjF6fH = hp0Var;
        this.ETXmI = kuVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    @Override // defpackage.qo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object wZgCypW(Object obj) {
        gc0 gc0Var;
        String str;
        JSONObject jSONObject;
        JSONObject optJSONObject;
        String str2;
        String str3;
        od0 od0Var = (od0) obj;
        int optInt = od0Var.f6rOkeW.optInt("http_timeout_millis", 60000);
        qn qnVar = od0Var.whjgU;
        int i = qnVar.HFMOOd6dn;
        String str4 = qnVar.yzolvGg;
        String str5 = qnVar.ezDzCv6;
        hp0 hp0Var = this.AAWjF6fH;
        kp0 kp0Var = this.QVd7WzeM;
        int i2 = 1;
        String str6 = "";
        if (i != -2) {
            if (i == 1) {
                List list = qnVar.f6rOkeW;
                if (list != null) {
                    str6 = TextUtils.join(", ", list);
                    int i3 = s90.whjgU;
                    s90.ul9uLJUM(str6);
                }
                gc0Var = new gc0(2, "Error building request URL: ".concat(String.valueOf(str6)));
            } else {
                gc0Var = new gc0(1);
            }
            hp0Var.l844Z(gc0Var);
            hp0Var.whjgU(false);
            kp0Var.f6rOkeW(hp0Var);
            throw gc0Var;
        }
        HashMap hashMap = new HashMap();
        if (qnVar.l844Z) {
            String str7 = this.ADIKda;
            if (!TextUtils.isEmpty(str7)) {
                if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oths3)).booleanValue()) {
                    if (TextUtils.isEmpty(str7)) {
                        str2 = "";
                    } else {
                        Matcher matcher = yzolvGg.matcher(str7);
                        str2 = "";
                        while (matcher.find()) {
                            String group = matcher.group(i2);
                            if (group != null) {
                                Locale locale = Locale.ROOT;
                                str3 = str4;
                                if (group.toLowerCase(locale).startsWith("id=") || group.toLowerCase(locale).startsWith("ide=")) {
                                    if (!TextUtils.isEmpty(str2)) {
                                        str2 = str2.concat("; ");
                                    }
                                    str2 = str2.concat(group);
                                }
                            } else {
                                str3 = str4;
                            }
                            str4 = str3;
                            i2 = 1;
                        }
                    }
                    str = str4;
                    if (!TextUtils.isEmpty(str2)) {
                        hashMap.put("Cookie", str2);
                    }
                } else {
                    str = str4;
                    hashMap.put("Cookie", str7);
                }
                if (qnVar.ul9uLJUM && (jSONObject = od0Var.f6rOkeW) != null) {
                    optJSONObject = jSONObject.optJSONObject("pii");
                    if (optJSONObject == null) {
                        if (!TextUtils.isEmpty(optJSONObject.optString("doritos", ""))) {
                            hashMap.put("x-afma-drt-cookie", optJSONObject.optString("doritos", ""));
                        }
                        if (!TextUtils.isEmpty(optJSONObject.optString("doritos_v2", ""))) {
                            hashMap.put("x-afma-drt-v2-cookie", optJSONObject.optString("doritos_v2", ""));
                        }
                    } else {
                        s90.f6rOkeW("DSID signal does not exist.");
                    }
                }
                byte[] bArr = null;
                if (((Boolean) od.f6rOkeW.udFZ2CUi()).booleanValue()) {
                    ku kuVar = this.ETXmI;
                    kuVar.f6rOkeW();
                    yq1 yq1Var = kuVar.ezDzCv6;
                    String encodeToString = yq1Var != null ? Base64.encodeToString(yq1Var.whjgU(), 10) : null;
                    if (!TextUtils.isEmpty(encodeToString)) {
                        hashMap.put((String) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.h8reh2LOS), encodeToString);
                    }
                }
                byte[] bArr2 = new byte[0];
                if (!TextUtils.isEmpty(str5)) {
                    byte[] bytes = str5.getBytes(StandardCharsets.UTF_8);
                    if (qnVar.ETXmI) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                gZIPOutputStream.write(bytes);
                                gZIPOutputStream.finish();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                gZIPOutputStream.close();
                                bArr = byteArray;
                            } finally {
                            }
                        } catch (IOException e) {
                            s90.whjgU();
                            h32.YjE2wtb2.pCMOplmOO.ul9uLJUM("PrepareRequestFunction.apply", e);
                        }
                        if (bArr != null) {
                            hashMap.put("Content-Encoding", "gzip");
                            bArr2 = bArr;
                        }
                    }
                    bArr2 = bytes;
                }
                String str8 = TextUtils.isEmpty(str) ? str : "";
                hp0Var.whjgU(true);
                kp0Var.f6rOkeW(hp0Var);
                return new md0(qnVar.UgSSdblux, optInt, hashMap, bArr2, str8);
            }
        }
        str = str4;
        if (qnVar.ul9uLJUM) {
            optJSONObject = jSONObject.optJSONObject("pii");
            if (optJSONObject == null) {
            }
        }
        byte[] bArr3 = null;
        if (((Boolean) od.f6rOkeW.udFZ2CUi()).booleanValue()) {
        }
        byte[] bArr22 = new byte[0];
        if (!TextUtils.isEmpty(str5)) {
        }
        if (TextUtils.isEmpty(str)) {
        }
        hp0Var.whjgU(true);
        kp0Var.f6rOkeW(hp0Var);
        return new md0(qnVar.UgSSdblux, optInt, hashMap, bArr22, str8);
    }
}
