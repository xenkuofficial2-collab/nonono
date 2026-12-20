package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.H6OWkXZ5h;
import defpackage.NmSZyOoG;
import defpackage.di;
import defpackage.fr1;
import defpackage.mkhcLAB;
import defpackage.vxl0oNhg;
import defpackage.y40;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Status extends vxl0oNhg implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new di(15);
    public final String AAWjF6fH;
    public final int ADIKda;
    public final NmSZyOoG ETXmI;
    public final PendingIntent QVd7WzeM;

    public Status(int i, String str, PendingIntent pendingIntent, NmSZyOoG nmSZyOoG) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = pendingIntent;
        this.ETXmI = nmSZyOoG;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.ADIKda == status.ADIKda && mkhcLAB.IexGxNR(this.AAWjF6fH, status.AAWjF6fH) && mkhcLAB.IexGxNR(this.QVd7WzeM, status.QVd7WzeM) && mkhcLAB.IexGxNR(this.ETXmI, status.ETXmI);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.ADIKda), this.AAWjF6fH, this.QVd7WzeM, this.ETXmI});
    }

    public final String toString() {
        y40 y40Var = new y40(this);
        String str = this.AAWjF6fH;
        if (str == null) {
            int i = this.ADIKda;
            switch (i) {
                case -1:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    str = H6OWkXZ5h.wZgCypW("unknown status code: ", i, new StringBuilder(String.valueOf(i).length() + 21));
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case 13:
                    str = "ERROR";
                    break;
                case 14:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case 17:
                    str = "API_NOT_CONNECTED";
                    break;
                case 18:
                    str = "DEAD_CLIENT";
                    break;
                case 19:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        y40Var.l844Z(str, "statusCode");
        y40Var.l844Z(this.QVd7WzeM, "resolution");
        return y40Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = fr1.rDKpR1(parcel, 20293);
        fr1.wDcZsq(parcel, 1, 4);
        parcel.writeInt(this.ADIKda);
        fr1.O6GpiiET(parcel, 2, this.AAWjF6fH);
        fr1.rGxYDgGQl(parcel, 3, this.QVd7WzeM, i);
        fr1.rGxYDgGQl(parcel, 4, this.ETXmI, i);
        fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
