package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class ot1 extends Exception {
    public final long AAWjF6fH;
    public final int ADIKda;
    public final String ETXmI;
    public final w52 K9OlLG;
    public final i42 LyrUgTu;
    public final int QVd7WzeM;
    public final boolean VqSO4Lt;
    public final int wZgCypW;
    public final int yzolvGg;

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ot1(int i, Exception exc, int i2, String str, int i3, i42 i42Var, int i4, w52 w52Var, boolean Ads_z) {
        this(TextUtils.isEmpty(null) ? r1 : r1.concat(": null"), exc, i2, i, r5, UI_r6, i42Var, i4, w52Var, SystemClock.elapsedRealtime(), Ads_z);
        String str2;
        int i5;
        String str3;
        String str4;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            str3 = "Source error";
        } else if (i != 1) {
            str3 = "Unexpected runtime error";
            str2 = str;
            i5 = i3;
        } else {
            String valueOf = String.valueOf(i42Var);
            String str5 = to0.f6rOkeW;
            if (i4 == 0) {
                str4 = "NO";
            } else if (i4 == 1) {
                str4 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str4 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str4 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    Analytics_xd5R7wH.ADIKda();
                    throw null;
                }
                str4 = "YES";
            }
            StringBuilder sb = new StringBuilder(str4.length() + valueOf.length() + cJndfciT.efpUr(String.valueOf(str).length() + 14, 9, String.valueOf(i3)) + 19);
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            str3 = lwH0w.LyrUgTu(valueOf, ", format_supported=", str4, sb);
        }
    }

    public static ot1 f6rOkeW(RuntimeException runtimeException, int i) {
        return new ot1(2, runtimeException, i, null, -1, null, 4, null, false);
    }

    public final ot1 whjgU(w52 w52Var) {
        String message = getMessage();
        String str = to0.f6rOkeW;
        return new ot1(message, getCause(), this.ADIKda, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, w52Var, this.AAWjF6fH, this.VqSO4Lt);
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public ot1(String str, Throwable th, int i, int i2, String str2, int i3, i42 i42Var, int i4, w52 w52Var, long j, boolean Ads_z) {
        super(str, th);
        boolean z2;
        Bundle bundle = Bundle.EMPTY;
        this.ADIKda = i;
        this.AAWjF6fH = j;
        if (!Ads_z) {
            z2 = true;
        } else if (i2 == 1) {
            i2 = 1;
            z2 = true;
        } else {
            z2 = false;
        }
        PoseTrack_ATPsxy9L.IexGxNR(z2);
        PoseTrack_ATPsxy9L.IexGxNR(th != null);
        this.QVd7WzeM = i2;
        this.ETXmI = str2;
        this.yzolvGg = i3;
        this.LyrUgTu = i42Var;
        this.wZgCypW = i4;
        this.K9OlLG = w52Var;
        this.VqSO4Lt = Ads_z;
    }
}
