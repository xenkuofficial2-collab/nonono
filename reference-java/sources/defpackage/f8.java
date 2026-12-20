package defpackage;

import java.util.Locale;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class f8 extends Cvjyfc8Hy {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW = 0;
    public final /* synthetic */ String whjgU;

    public f8(id idVar, String str) {
        this.whjgU = str;
        Objects.requireNonNull(idVar);
        this.ezDzCv6 = idVar;
    }

    @Override // defpackage.Cvjyfc8Hy
    public final void f6rOkeW(String str) {
        int i = this.f6rOkeW;
        String str2 = this.whjgU;
        Object obj = this.ezDzCv6;
        switch (i) {
            case 0:
                EAVuhBs eAVuhBs = (EAVuhBs) obj;
                int i2 = s90.whjgU;
                s90.HFMOOd6dn("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
                String concat = ((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue() ? ",\"as\":".concat(eAVuhBs.QVd7WzeM.whjgU().toString()) : "";
                Locale locale = Locale.getDefault();
                WorkMgr_w0 w0Var = fe.l844Z;
                String format = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"error\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, str, Long.valueOf(((Boolean) w0Var.udFZ2CUi()).booleanValue() ? ((Long) fe.pCMOplmOO.udFZ2CUi()).longValue() : 0L), concat);
                if (((Boolean) w0Var.udFZ2CUi()).booleanValue()) {
                    try {
                        eAVuhBs.pCMOplmOO.execute(new Graphics_d10(this, 17, format));
                    } catch (RuntimeException e) {
                        h32.YjE2wtb2.pCMOplmOO.l844Z("TaggingLibraryJsInterface.getQueryInfo.onFailure", e);
                    }
                } else {
                    eAVuhBs.whjgU.evaluateJavascript(format, null);
                }
                if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue() && ((Boolean) fe.ul9uLJUM.udFZ2CUi()).booleanValue()) {
                    Graphics_u90 u90Var = eAVuhBs.ETXmI;
                    u90Var.getClass();
                    u90Var.whjgU.execute(new fm(u90Var, 0));
                    break;
                }
                break;
            default:
                int i3 = s90.whjgU;
                s90.HFMOOd6dn("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(str)));
                try {
                    id idVar = (id) obj;
                    idVar.HFMOOd6dn.AAWjF6fH(idVar.whjgU(str2, str).toString());
                    break;
                } catch (JSONException unused) {
                    s90.l844Z();
                }
        }
    }

    @Override // defpackage.Cvjyfc8Hy
    public final void whjgU(WorkMgr_ODfsaj oDfsaj) {
        String format;
        int i = this.f6rOkeW;
        String str = this.whjgU;
        Object obj = this.ezDzCv6;
        switch (i) {
            case 0:
                EAVuhBs eAVuhBs = (EAVuhBs) obj;
                String str2 = ((fa1) oDfsaj.AAWjF6fH).AAWjF6fH;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paw_id", str);
                    if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue()) {
                        jSONObject.put("as", eAVuhBs.QVd7WzeM.whjgU());
                    }
                    jSONObject.put("sdk_ttl_ms", ((Boolean) fe.l844Z.udFZ2CUi()).booleanValue() ? ((Long) fe.pCMOplmOO.udFZ2CUi()).longValue() : 0L);
                    jSONObject.put("signal", str2);
                    format = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
                } catch (JSONException unused) {
                    format = String.format(Locale.getDefault(), "window.postMessage({\"paw_id\":\"%1$s\",\"signal\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str, ((fa1) oDfsaj.AAWjF6fH).AAWjF6fH, Long.valueOf(((Boolean) fe.l844Z.udFZ2CUi()).booleanValue() ? ((Long) fe.pCMOplmOO.udFZ2CUi()).longValue() : 0L), ((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue() ? ",\"as\":".concat(eAVuhBs.QVd7WzeM.whjgU().toString()) : "");
                }
                if (((Boolean) fe.l844Z.udFZ2CUi()).booleanValue()) {
                    try {
                        eAVuhBs.pCMOplmOO.execute(new Ads_z71(this, 19, format));
                    } catch (RuntimeException e) {
                        h32.YjE2wtb2.pCMOplmOO.l844Z("TaggingLibraryJsInterface.getQueryInfo.onSuccess", e);
                    }
                } else {
                    eAVuhBs.whjgU.evaluateJavascript(format, null);
                }
                if (((Boolean) fe.ezDzCv6.udFZ2CUi()).booleanValue() && ((Boolean) fe.ul9uLJUM.udFZ2CUi()).booleanValue()) {
                    Graphics_u90 u90Var = eAVuhBs.ETXmI;
                    u90Var.getClass();
                    u90Var.whjgU.execute(new fm(u90Var, 0));
                    break;
                }
                break;
            default:
                try {
                    id idVar = (id) obj;
                    idVar.HFMOOd6dn.AAWjF6fH(idVar.ezDzCv6(str, ((fa1) oDfsaj.AAWjF6fH).AAWjF6fH).toString());
                    break;
                } catch (JSONException unused2) {
                    int i2 = s90.whjgU;
                    s90.l844Z();
                }
        }
    }

    public f8(EAVuhBs eAVuhBs, String str) {
        this.whjgU = str;
        this.ezDzCv6 = eAVuhBs;
    }
}
