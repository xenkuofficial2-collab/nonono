package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class XeDxT {
    public static final Pattern ezDzCv6 = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int f6rOkeW = -1;
    public int whjgU = -1;

    public final void f6rOkeW(KQeVqO kQeVqO) {
        l51 f6rOkeW = kQeVqO.f6rOkeW(KXuuQQ.class, bqn5pB.QVd7WzeM);
        int i = f6rOkeW.ETXmI;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            boolean whjgU = whjgU(((KXuuQQ) f6rOkeW.get(i3)).ul9uLJUM);
            i3++;
            if (whjgU) {
                return;
            }
        }
        l51 f6rOkeW2 = kQeVqO.f6rOkeW(DkHjufTC.class, bqn5pB.AAWjF6fH);
        int i4 = f6rOkeW2.ETXmI;
        while (i2 < i4) {
            boolean whjgU2 = whjgU(((DkHjufTC) f6rOkeW2.get(i2)).ul9uLJUM);
            i2++;
            if (whjgU2) {
                return;
            }
        }
    }

    public final boolean whjgU(String str) {
        Matcher matcher = ezDzCv6.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String group = matcher.group(1);
            String str2 = to0.f6rOkeW;
            int parseInt = Integer.parseInt(group, 16);
            int parseInt2 = Integer.parseInt(matcher.group(2), 16);
            if (parseInt <= 0 && parseInt2 <= 0) {
                return false;
            }
            this.f6rOkeW = parseInt;
            this.whjgU = parseInt2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
