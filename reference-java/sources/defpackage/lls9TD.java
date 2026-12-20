package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class lls9TD implements b0RV0Gzu {
    public final ArrayList f6rOkeW;

    public lls9TD(ArrayList arrayList) {
        this.f6rOkeW = arrayList;
        boolean Ads_z = false;
        if (!arrayList.isEmpty()) {
            long j = ((wLCFGW4) arrayList.get(0)).whjgU;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((wLCFGW4) arrayList.get(i)).f6rOkeW < j) {
                    Ads_z = true;
                    break;
                } else {
                    j = ((wLCFGW4) arrayList.get(i)).whjgU;
                    i++;
                }
            }
        }
        PoseTrack_ATPsxy9L.IexGxNR(!Ads_z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lls9TD.class != obj.getClass()) {
            return false;
        }
        return this.f6rOkeW.equals(((lls9TD) obj).f6rOkeW);
    }

    public final int hashCode() {
        return this.f6rOkeW.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=".concat(this.f6rOkeW.toString());
    }
}
