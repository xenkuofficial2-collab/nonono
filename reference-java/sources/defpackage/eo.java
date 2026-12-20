package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import org.json.JSONArray;

/* loaded from: classes2.dex */
public final class eo extends vxl0oNhg {
    public static final Parcelable.Creator<eo> CREATOR = new DataModel_di(8);
    public final int AAWjF6fH;
    public final String ADIKda;

    public eo(String str, int i) {
        this.ADIKda = str;
        this.AAWjF6fH = i;
    }

    public static eo f6rOkeW(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new eo(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eo)) {
            return false;
        }
        eo eoVar = (eo) obj;
        return Objects.equals(this.ADIKda, eoVar.ADIKda) && Integer.valueOf(this.AAWjF6fH).equals(Integer.valueOf(eoVar.AAWjF6fH));
    }

    public final int hashCode() {
        return Objects.hash(this.ADIKda, Integer.valueOf(this.AAWjF6fH));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int rDKpR1 = PoseTrack_fr1.rDKpR1(parcel, 20293);
        PoseTrack_fr1.O6GpiiET(parcel, 2, this.ADIKda);
        PoseTrack_fr1.wDcZsq(parcel, 3, 4);
        parcel.writeInt(this.AAWjF6fH);
        PoseTrack_fr1.Nz1TwXGk(parcel, rDKpR1);
    }
}
