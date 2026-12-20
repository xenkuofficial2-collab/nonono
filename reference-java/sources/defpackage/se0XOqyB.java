package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.Ads_io.BufferedReader;
import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public final class se0XOqyB {
    public final long f6rOkeW;

    public se0XOqyB(long j) {
        this.f6rOkeW = j;
    }

    public static se0XOqyB f6rOkeW(BufferedReader bufferedReader) {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    return jsonReader.peek() == JsonToken.STRING ? new se0XOqyB(Long.parseLong(jsonReader.nextString())) : new se0XOqyB(jsonReader.nextLong());
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response Net_is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof se0XOqyB) && this.f6rOkeW == ((se0XOqyB) obj).f6rOkeW;
    }

    public final int hashCode() {
        long j = this.f6rOkeW;
        return ((int) ((j >>> 32) ^ j)) ^ 1000003;
    }

    public final String toString() {
        return x81uH1X.ADIKda(this.f6rOkeW, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
