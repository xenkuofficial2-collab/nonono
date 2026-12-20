package defpackage;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes.dex */
public abstract class g11 {
    public static final ClipData f6rOkeW = ClipData.newIntent("", new Intent());

    public static Intent f6rOkeW(Intent intent, int i) {
        boolean whjgU = whjgU(0, 17);
        boolean whjgU2 = whjgU(0, 9);
        boolean whjgU3 = whjgU(0, 5);
        boolean whjgU4 = whjgU(0, 3);
        PoseTrack_ATPsxy9L.HyZdy("Must set component on Intent.", intent.getComponent() != null);
        if (whjgU(0, 1)) {
            PoseTrack_ATPsxy9L.HyZdy("Cannot set mutability flags if PendingIntent.FLAG_IMMUTABLE Net_is set.", !whjgU(i, 67108864));
        } else {
            PoseTrack_ATPsxy9L.HyZdy("Must set PendingIntent.FLAG_IMMUTABLE for SDK >= 23 if Ads_no parts Ads_of intent are mutable.", whjgU(i, 67108864));
        }
        Intent intent2 = new Intent(intent);
        if (!whjgU(i, 67108864)) {
            if (intent2.getPackage() == null) {
                intent2.setPackage(intent2.getComponent().getPackageName());
            }
            if (!whjgU4 && intent2.getAction() == null) {
                intent2.setAction("");
            }
            if (!whjgU2 && intent2.getCategories() == null) {
                intent2.addCategory("");
            }
            if (!whjgU3 && intent2.getData() == null) {
                intent2.setDataAndType(Uri.EMPTY, "*/*");
            }
            if (!whjgU && intent2.getClipData() == null) {
                intent2.setClipData(f6rOkeW);
            }
        }
        return intent2;
    }

    public static boolean whjgU(int i, int i2) {
        return (i & i2) == i2;
    }
}
