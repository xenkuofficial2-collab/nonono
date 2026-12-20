package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class O2U4fKawy extends kYvkGUN {
    public final rZopcBX LyrUgTu;

    public O2U4fKawy(int i, String str, String str2, kYvkGUN kyvkgun, rZopcBX rzopcbx) {
        super(i, str, str2, kyvkgun);
        this.LyrUgTu = rzopcbx;
    }

    @Override // defpackage.kYvkGUN
    public final JSONObject AAWjF6fH() {
        JSONObject AAWjF6fH = super.AAWjF6fH();
        rZopcBX rzopcbx = this.LyrUgTu;
        if (rzopcbx == null) {
            AAWjF6fH.put("Response Info", "null");
            return AAWjF6fH;
        }
        AAWjF6fH.put("Response Info", rzopcbx.f6rOkeW());
        return AAWjF6fH;
    }

    @Override // defpackage.kYvkGUN
    public final String toString() {
        try {
            return AAWjF6fH().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
