package defpackage;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class bt0 extends zs0 {
    public final /* synthetic */ int UgSSdblux;
    public final HashSet ezDzCv6;
    public final long l844Z;
    public final JSONObject ul9uLJUM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public bt0(MediaCodec_khwFzL khwfzl, HashSet hashSet, JSONObject jSONObject, long j, int i) {
        super(khwfzl);
        this.UgSSdblux = i;
        this.ezDzCv6 = new HashSet(hashSet);
        this.ul9uLJUM = jSONObject;
        this.l844Z = j;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        int i = this.UgSSdblux;
        JSONObject jSONObject = this.ul9uLJUM;
        switch (i) {
            case 0:
                break;
            default:
                MediaCodec_khwFzL khwfzl = this.whjgU;
                if (!vs0.ul9uLJUM(jSONObject, (JSONObject) khwfzl.AAWjF6fH)) {
                    khwfzl.AAWjF6fH = jSONObject;
                    break;
                }
                break;
        }
        return jSONObject.toString();
    }

    @Override // defpackage.zs0
    /* renamed from: f6rOkeW */
    public final void onPostExecute(String str) {
        es0 es0Var;
        switch (this.UgSSdblux) {
            case 0:
                whjgU(str);
                super.onPostExecute(str);
                break;
            default:
                if (!TextUtils.isEmpty(str) && (es0Var = es0.ezDzCv6) != null) {
                    for (MLInfer_pr0 pr0Var : Collections.unmodifiableCollection(es0Var.f6rOkeW)) {
                        if (this.ezDzCv6.contains(pr0Var.HFMOOd6dn)) {
                            os0 os0Var = pr0Var.ul9uLJUM;
                            if (this.l844Z >= os0Var.ezDzCv6) {
                                os0Var.ul9uLJUM = 2;
                                Graphics_yhKfRoIU.YjE2wtb2.VyNX2(os0Var.ezDzCv6(), "setNativeViewHierarchy", str, os0Var.f6rOkeW);
                            }
                        }
                    }
                }
                super.onPostExecute(str);
                break;
        }
    }

    @Override // defpackage.zs0, android.os.AsyncTask
    public final /* synthetic */ void onPostExecute(Object obj) {
        switch (this.UgSSdblux) {
            case 0:
                String str = (String) obj;
                whjgU(str);
                super.onPostExecute(str);
                break;
            default:
                onPostExecute((String) obj);
                break;
        }
    }

    public void whjgU(String str) {
        es0 es0Var = es0.ezDzCv6;
        if (es0Var != null) {
            for (MLInfer_pr0 pr0Var : Collections.unmodifiableCollection(es0Var.f6rOkeW)) {
                if (this.ezDzCv6.contains(pr0Var.HFMOOd6dn)) {
                    os0 os0Var = pr0Var.ul9uLJUM;
                    if (this.l844Z >= os0Var.ezDzCv6 && os0Var.ul9uLJUM != 3) {
                        os0Var.ul9uLJUM = 3;
                        Graphics_yhKfRoIU.YjE2wtb2.VyNX2(os0Var.ezDzCv6(), "setNativeViewHierarchy", str, os0Var.f6rOkeW);
                    }
                }
            }
        }
    }
}
