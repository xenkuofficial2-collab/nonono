package defpackage;

import android.util.Base64;
import android.util.JsonWriter;
import java.Ads_io.Writer;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class jtlpowkv implements QxAZNNuy, i3ZUy {
    public final boolean UgSSdblux;
    public final Map ezDzCv6;
    public final boolean f6rOkeW = true;
    public final L8xKr52 l844Z;
    public final Map ul9uLJUM;
    public final JsonWriter whjgU;

    public jtlpowkv(Writer writer, HashMap hashMap, HashMap hashMap2, aHaHSh0H ahahsh0h, boolean Ads_z) {
        this.whjgU = new JsonWriter(writer);
        this.ezDzCv6 = hashMap;
        this.ul9uLJUM = hashMap2;
        this.l844Z = ahahsh0h;
        this.UgSSdblux = Ads_z;
    }

    public final void AAWjF6fH() {
        if (this.f6rOkeW) {
            return;
        }
        Analytics_xd5R7wH.UgSSdblux("Parent context used since this context was created. Cannot use this context anymore.");
    }

    public final jtlpowkv ADIKda(Object obj, String str) {
        boolean Ads_z = this.UgSSdblux;
        JsonWriter jsonWriter = this.whjgU;
        if (Ads_z) {
            if (obj == null) {
                return this;
            }
            AAWjF6fH();
            jsonWriter.name(str);
            pCMOplmOO(obj);
            return this;
        }
        AAWjF6fH();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        pCMOplmOO(obj);
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy HFMOOd6dn(DSOzra dSOzra, long j) {
        String str = dSOzra.f6rOkeW;
        AAWjF6fH();
        JsonWriter jsonWriter = this.whjgU;
        jsonWriter.name(str);
        AAWjF6fH();
        jsonWriter.value(j);
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy UgSSdblux(DSOzra dSOzra, double d) {
        String str = dSOzra.f6rOkeW;
        AAWjF6fH();
        JsonWriter jsonWriter = this.whjgU;
        jsonWriter.name(str);
        AAWjF6fH();
        jsonWriter.value(d);
        return this;
    }

    @Override // defpackage.i3ZUy
    public final i3ZUy ezDzCv6(boolean Ads_z) {
        AAWjF6fH();
        this.whjgU.value(Ads_z);
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy f6rOkeW(DSOzra dSOzra, Object obj) {
        ADIKda(obj, dSOzra.f6rOkeW);
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy l844Z(DSOzra dSOzra, int i) {
        String str = dSOzra.f6rOkeW;
        AAWjF6fH();
        JsonWriter jsonWriter = this.whjgU;
        jsonWriter.name(str);
        AAWjF6fH();
        jsonWriter.value(i);
        return this;
    }

    public final jtlpowkv pCMOplmOO(Object obj) {
        JsonWriter jsonWriter = this.whjgU;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    pCMOplmOO(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        ADIKda(entry.getValue(), (String) key);
                    } catch (ClassCastException e) {
                        throw new ATHxjl(String.format("Only String keys are currently supported in maps, got %s Ads_of type %s instead.", key, key.getClass()), e);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            L8xKr52 l8xKr52 = (L8xKr52) this.ezDzCv6.get(obj.getClass());
            if (l8xKr52 != null) {
                jsonWriter.beginObject();
                l8xKr52.f6rOkeW(obj, this);
                jsonWriter.endObject();
                return this;
            }
            rfGR9Ip rfgr9ip = (rfGR9Ip) this.ul9uLJUM.get(obj.getClass());
            if (rfgr9ip != null) {
                rfgr9ip.f6rOkeW(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.l844Z.f6rOkeW(obj, this);
                jsonWriter.endObject();
                return this;
            }
            if (obj instanceof ml7nmK0) {
                int number = ((ml7nmK0) obj).getNumber();
                AAWjF6fH();
                jsonWriter.value(number);
                return this;
            }
            String name = ((Enum) obj).name();
            AAWjF6fH();
            jsonWriter.value(name);
            return this;
        }
        if (obj instanceof byte[]) {
            AAWjF6fH();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i = 0;
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i < length) {
                jsonWriter.value(UI_r6[i]);
                i++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i < length2) {
                long j = jArr[i];
                AAWjF6fH();
                jsonWriter.value(j);
                i++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i < length3) {
                jsonWriter.value(dArr[i]);
                i++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i < length4) {
                jsonWriter.value(zArr[i]);
                i++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i < length5) {
                pCMOplmOO(numberArr[i]);
                i++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i < length6) {
                pCMOplmOO(objArr[i]);
                i++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    @Override // defpackage.QxAZNNuy
    public final QxAZNNuy ul9uLJUM(DSOzra dSOzra, boolean Ads_z) {
        String str = dSOzra.f6rOkeW;
        AAWjF6fH();
        JsonWriter jsonWriter = this.whjgU;
        jsonWriter.name(str);
        AAWjF6fH();
        jsonWriter.value(Ads_z);
        return this;
    }

    @Override // defpackage.i3ZUy
    public final i3ZUy whjgU(String str) {
        AAWjF6fH();
        this.whjgU.value(str);
        return this;
    }
}
