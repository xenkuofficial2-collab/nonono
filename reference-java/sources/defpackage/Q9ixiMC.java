package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class Q9ixiMC implements dLG4I {
    public final /* synthetic */ EDdrGK7h VjuiSz15;

    public Q9ixiMC(EDdrGK7h eDdrGK7h) {
        this.VjuiSz15 = eDdrGK7h;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        if (!(obj instanceof Number)) {
            return String.format(Locale.US, "%s", Arrays.copyOf(new Object[]{String.valueOf(obj)}, 1));
        }
        int intValue = ((Number) obj).intValue();
        if (!"shadow_alpha".equals(this.VjuiSz15.VjuiSz15)) {
            return String.valueOf(intValue);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(intValue);
        sb.append('%');
        return sb.toString();
    }
}
