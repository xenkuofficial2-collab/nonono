package defpackage;

import android.os.Bundle;
import android.util.JsonReader;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class k6 {
    public final long UgSSdblux;
    public final pn ezDzCv6;
    public final String f6rOkeW;
    public final long l844Z;
    public final Bundle ul9uLJUM = new Bundle();
    public String whjgU;

    public k6(JsonReader jsonReader, pn pnVar) {
        Bundle bundle;
        this.l844Z = -1L;
        this.UgSSdblux = -1L;
        this.ezDzCv6 = pnVar;
        HashMap hashMap = new HashMap();
        jsonReader.beginObject();
        String str = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName = nextName == null ? "" : nextName;
            switch (nextName.hashCode()) {
                case -1573145462:
                    if (nextName.equals("start_time")) {
                        this.l844Z = jsonReader.nextLong();
                        break;
                    } else {
                        jsonReader.skipValue();
                        break;
                    }
                case -995427962:
                    if (nextName.equals("params")) {
                        str = jsonReader.nextString();
                        break;
                    } else {
                        jsonReader.skipValue();
                        break;
                    }
                case -271442291:
                    if (nextName.equals("signal_dictionary")) {
                        hashMap = new HashMap();
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            hashMap.put(jsonReader.nextName(), jsonReader.nextString());
                        }
                        jsonReader.endObject();
                        break;
                    } else {
                        jsonReader.skipValue();
                        break;
                    }
                case 1725551537:
                    if (nextName.equals("end_time")) {
                        this.UgSSdblux = jsonReader.nextLong();
                        break;
                    } else {
                        jsonReader.skipValue();
                        break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        this.f6rOkeW = str;
        jsonReader.endObject();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.ul9uLJUM.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.oBrRiE0vj)).booleanValue() || pnVar == null || (bundle = pnVar.O6GpiiET) == null) {
            return;
        }
        bundle.putLong("get-signals-sdkcore-start", this.l844Z);
        bundle.putLong("get-signals-sdkcore-end", this.UgSSdblux);
    }
}
