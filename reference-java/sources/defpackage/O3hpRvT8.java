package defpackage;

/* loaded from: classes3.dex */
public abstract class O3hpRvT8 {
    public static final Integer VjuiSz15;

    static {
        Integer num;
        Object obj;
        Integer num2 = null;
        try {
            obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Throwable unused) {
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            VjuiSz15 = num2;
        }
        num = null;
        if (num != null) {
            num2 = num;
        }
        VjuiSz15 = num2;
    }
}
