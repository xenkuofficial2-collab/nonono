package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class qRkRQ implements h21 {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ qRkRQ(Object obj, int i, Object obj2) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
    }

    @Override // defpackage.h21
    public final Object apply(Object obj) {
        int i = this.f6rOkeW;
        Object obj2 = this.ezDzCv6;
        Object obj3 = this.whjgU;
        switch (i) {
            case 0:
                Ads_gRs0vE grs0ve = (Ads_gRs0vE) obj3;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                for (Uri uri : (List) obj2) {
                    if (!Ads_gRs0vE.kcz1d(uri, grs0ve.j8bBm6Bc, grs0ve.Nz1TwXGk) || TextUtils.isEmpty(str)) {
                        arrayList.add(uri);
                    } else {
                        arrayList.add(Ads_gRs0vE.mtpd5pOCx(uri, "nas", str));
                    }
                }
                return arrayList;
            case 1:
                xi xiVar = (xi) obj;
                xiVar.l844Z((String) obj3, (yg) obj2);
                return xiVar;
            default:
                Graphics_g70 g70Var = (Graphics_g70) obj3;
                JSONObject jSONObject = (JSONObject) obj2;
                List list = (List) obj;
                g70Var.getClass();
                if (list == null || list.isEmpty()) {
                    return null;
                }
                String optString = jSONObject.optString("text");
                Integer ezDzCv6 = Graphics_g70.ezDzCv6("bg_color", jSONObject);
                Integer ezDzCv62 = Graphics_g70.ezDzCv6("text_color", jSONObject);
                int optInt = jSONObject.optInt("text_size", -1);
                jSONObject.optBoolean("allow_pub_rendering");
                int optInt2 = jSONObject.optInt("animation_ms", 1000);
                return new Ads_ue(optString, list, ezDzCv6, ezDzCv62, optInt > 0 ? Integer.valueOf(optInt) : null, jSONObject.optInt("presentation_ms", 4000) + optInt2, g70Var.pCMOplmOO.yzolvGg);
        }
    }
}
