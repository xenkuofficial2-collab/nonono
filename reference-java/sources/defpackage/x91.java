package defpackage;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class x91 implements h30 {
    public static final x91 ETXmI;
    public static final x91 K9OlLG;
    public static final x91 LyrUgTu;
    public static final x91 QVd7WzeM;
    public static final x91 VqSO4Lt;
    public static final x91 qLct9R1Ik;
    public static final x91 rj2oTU;
    public static final x91 wZgCypW;
    public static final x91 yzolvGg;
    public final String AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    static {
        int i = 0;
        QVd7WzeM = new x91("TINK", i);
        ETXmI = new x91("CRUNCHY", i);
        yzolvGg = new x91("NO_PREFIX", i);
        int i2 = 1;
        LyrUgTu = new x91("TINK", i2);
        wZgCypW = new x91("NO_PREFIX", i2);
        int i3 = 2;
        K9OlLG = new x91("TINK", i3);
        VqSO4Lt = new x91("CRUNCHY", i3);
        qLct9R1Ik = new x91("LEGACY", i3);
        rj2oTU = new x91("NO_PREFIX", i3);
    }

    public x91(String str) {
        this.ADIKda = 5;
        int myUid = Process.myUid();
        int myPid = Process.myPid();
        StringBuilder sb = new StringBuilder(String.valueOf(myUid).length() + 15 + String.valueOf(myPid).length() + 2);
        cJndfciT.O6GpiiET(myUid, myPid, "UID: [", "]  PID: [", sb);
        sb.append("] ");
        this.AAWjF6fH = sb.toString().concat(str);
    }

    public static String l844Z(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(str2);
                String join = TextUtils.join(", ", objArr);
                int length = str2.length();
                str2 = x81uH1X.wZgCypW(new StringBuilder(String.valueOf(join).length() + length + 2 + 1), str2, " [", join, "]");
            }
        }
        return lwH0w.LyrUgTu(str, " : ", str2, new StringBuilder(str.length() + 3 + str2.length()));
    }

    public void ezDzCv6(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            l844Z(this.AAWjF6fH, str, objArr);
        }
    }

    public void f6rOkeW(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            l844Z(this.AAWjF6fH, str, objArr);
        }
    }

    public String toString() {
        int i = this.ADIKda;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
                return str;
            default:
                return super.toString();
        }
    }

    public void ul9uLJUM(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            l844Z(this.AAWjF6fH, str, objArr);
        }
    }

    @Override // defpackage.h30, defpackage.a70
    /* renamed from: wZgCypW */
    public /* synthetic */ void mo5wZgCypW(Object obj) {
        ((r30) obj).rj2oTU(this.AAWjF6fH);
    }

    public void whjgU(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            l844Z(this.AAWjF6fH, str, objArr);
        }
    }

    public /* synthetic */ x91(String str, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
    }

    public x91(e20 e20Var) {
        String str;
        this.ADIKda = 3;
        try {
            str = e20Var.whjgU();
        } catch (RemoteException unused) {
            s90.l844Z();
            str = null;
        }
        this.AAWjF6fH = str;
    }
}
