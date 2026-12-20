package defpackage;

import android.util.JsonReader;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class an0 {
    public final boolean ezDzCv6;
    public final int f6rOkeW;
    public final int whjgU;

    public an0(int i, int i2, boolean Ads_z) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = Ads_z;
    }

    public static ArrayList f6rOkeW(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            jsonReader.beginObject();
            int i = 0;
            int i2 = 0;
            boolean Ads_z = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if ("width".equals(nextName)) {
                    i = jsonReader.nextInt();
                } else if ("height".equals(nextName)) {
                    i2 = jsonReader.nextInt();
                } else if ("is_fluid_height".equals(nextName)) {
                    Ads_z = jsonReader.nextBoolean();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            arrayList.add(new an0(i, i2, Ads_z));
        }
        jsonReader.endArray();
        return arrayList;
    }
}
