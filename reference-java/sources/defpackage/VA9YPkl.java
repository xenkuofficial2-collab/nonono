package defpackage;

import android.os.Environment;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init Ads_of enum field 'QVd7WzeM' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class VA9YPkl {
    public static final VA9YPkl ETXmI;
    public static final VA9YPkl QVd7WzeM;
    public static final /* synthetic */ VA9YPkl[] yzolvGg;
    public final String AAWjF6fH;
    public final String ADIKda;

    static {
        String str = Environment.DIRECTORY_MOVIES;
        str.getClass();
        VA9YPkl vA9YPkl = new VA9YPkl("VIDEO", "video/mp4", 0, str);
        QVd7WzeM = vA9YPkl;
        String str2 = Environment.DIRECTORY_PICTURES;
        str2.getClass();
        VA9YPkl vA9YPkl2 = new VA9YPkl("PNG", "image/png", 1, str2);
        ETXmI = vA9YPkl2;
        yzolvGg = new VA9YPkl[]{vA9YPkl, vA9YPkl2};
    }

    public VA9YPkl(String str, String str2, int i, String str3) {
        this.ADIKda = str2;
        this.AAWjF6fH = str3;
    }

    public static VA9YPkl valueOf(String str) {
        return (VA9YPkl) Enum.valueOf(VA9YPkl.class, str);
    }

    public static VA9YPkl[] values() {
        return (VA9YPkl[]) yzolvGg.clone();
    }
}
