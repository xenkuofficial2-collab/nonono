package defpackage;

import android.os.Bundle;
import com.google.android.play.core.assetpacks.bs;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class DAUK5 {
    public final long f6rOkeW;
    public final HashMap whjgU;

    public DAUK5(long j, HashMap hashMap) {
        this.f6rOkeW = j;
        this.whjgU = hashMap;
    }

    public static DAUK5 f6rOkeW(Bundle bundle, SKWcI1I sKWcI1I, NmlOR8 nmlOR8) {
        PoseTrack_SidGeT8 sidGeT8 = new PoseTrack_SidGeT8(17);
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        HashMap hashMap = new HashMap();
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            String str = stringArrayList.get(i);
            hashMap.put(str, bs.f6rOkeW(bundle, str, sKWcI1I, nmlOR8, sidGeT8));
        }
        return new DAUK5(bundle.getLong("total_bytes_to_download"), hashMap);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DAUK5)) {
            return false;
        }
        DAUK5 dauk5 = (DAUK5) obj;
        return this.f6rOkeW == dauk5.f6rOkeW && this.whjgU.equals(dauk5.whjgU);
    }

    public final int hashCode() {
        long j = this.f6rOkeW;
        return this.whjgU.hashCode() ^ ((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AssetPackStates{totalBytes=" + this.f6rOkeW + ", packStates=" + this.whjgU.toString() + "}";
    }
}
