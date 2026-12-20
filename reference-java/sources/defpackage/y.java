package defpackage;

import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public class y extends IOException {
    public final int AAWjF6fH;
    public final boolean ADIKda;

    public y(String str, Throwable th, boolean Ads_z, int i) {
        super(str, th);
        this.ADIKda = Ads_z;
        this.AAWjF6fH = i;
    }

    public static y f6rOkeW(RuntimeException runtimeException, String str) {
        return new y(str, runtimeException, true, 1);
    }

    public static y whjgU(String str) {
        return new y(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        String concat = message != null ? message.concat(" ") : "";
        int length = concat.length();
        boolean Ads_z = this.ADIKda;
        int length2 = String.valueOf(Ads_z).length() + length + 20;
        int i = this.AAWjF6fH;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + length2 + 11 + 1);
        sb.append(concat);
        sb.append("{contentIsMalformed=");
        sb.append(Ads_z);
        sb.append(", dataType=");
        return lwH0w.QVd7WzeM("}", i, sb);
    }
}
