package defpackage;

import android.os.Bundle;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class nj0 extends GHzvEz1v implements z41 {
    public final void ubMtR(String str, String str2, String str3, Bundle bundle, bwXgxUG bwxgxug) {
        Parcel rinpGNjq6 = rinpGNjq6();
        rinpGNjq6.writeString(str);
        rinpGNjq6.writeString(str2);
        rinpGNjq6.writeString(str3);
        int i = yl.f6rOkeW;
        rinpGNjq6.writeInt(1);
        bundle.writeToParcel(rinpGNjq6, 0);
        if (bwxgxug == null) {
            rinpGNjq6.writeStrongBinder(null);
        } else {
            rinpGNjq6.writeStrongBinder(bwxgxug);
        }
        oi1me3gJ(rinpGNjq6, 2);
    }
}
