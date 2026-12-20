package defpackage;

import com.google.android.gms.common.api.Status;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class KsCzd extends TXjpR0 {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public KsCzd(int i) {
        super(new Status(i, String.format(r1, "Asset Pack Download Error(%d): %s", r2, !r3.containsKey(r4) ? "" : cJndfciT.VqSO4Lt((String) r3.get(r4), " (https://developer.android.com/reference/com/google/android/play/core/assetpacks/model/AssetPackErrorCode.html#", (String) im4WXcD.whjgU.get(r4), ")")), null, null));
        Locale locale = Locale.getDefault();
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = im4WXcD.f6rOkeW;
        Integer valueOf2 = Integer.valueOf(i);
        if (i != 0) {
            return;
        }
        Analytics_hLre3N.wZgCypW("errorCode should not be 0.");
        throw null;
    }
}
