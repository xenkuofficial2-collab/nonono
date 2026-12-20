package defpackage;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class TXjpR0 extends Exception {
    public final Status ADIKda;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TXjpR0(Status status) {
        super(r4.toString());
        int i = status.ADIKda;
        String str = status.AAWjF6fH;
        str = str == null ? "" : str;
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 2 + String.valueOf(str).length());
        sb.append(i);
        sb.append(": ");
        sb.append(str);
        this.ADIKda = status;
    }
}
