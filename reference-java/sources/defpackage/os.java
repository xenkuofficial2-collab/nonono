package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class os {
    public static final os l844Z = new os(-1, -1, -1);
    public final int ezDzCv6;
    public final int f6rOkeW;
    public final int ul9uLJUM;
    public final int whjgU;

    public os(int i, int i2, int i3) {
        this.f6rOkeW = i;
        this.whjgU = i2;
        this.ezDzCv6 = i3;
        this.ul9uLJUM = to0.ul9uLJUM(i3) ? to0.UgSSdblux(i3) * i2 : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof os)) {
            return false;
        }
        os osVar = (os) obj;
        return this.f6rOkeW == osVar.f6rOkeW && this.whjgU == osVar.whjgU && this.ezDzCv6 == osVar.ezDzCv6;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f6rOkeW), Integer.valueOf(this.whjgU), Integer.valueOf(this.ezDzCv6));
    }

    public final String toString() {
        int i = this.f6rOkeW;
        int length = String.valueOf(i).length();
        int i2 = this.whjgU;
        int length2 = String.valueOf(i2).length();
        int i3 = this.ezDzCv6;
        StringBuilder sb = new StringBuilder(length + 38 + length2 + 11 + String.valueOf(i3).length() + 1);
        cJndfciT.O6GpiiET(i, i2, "AudioFormat[sampleRate=", ", channelCount=", sb);
        return x81uH1X.LyrUgTu(sb, ", encoding=", i3, "]");
    }
}
