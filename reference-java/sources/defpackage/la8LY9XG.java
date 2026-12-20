package defpackage;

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
public final class la8LY9XG {
    public static final la8LY9XG ETXmI;
    public static final /* synthetic */ la8LY9XG[] LyrUgTu;
    public static final la8LY9XG QVd7WzeM;
    public static final la8LY9XG yzolvGg;
    public final boolean AAWjF6fH;
    public final Z4gFk ADIKda;

    static {
        Z4gFk z4gFk = Z4gFk.ADIKda;
        la8LY9XG la8ly9xg = new la8LY9XG("LINEAR_WIPE", 0, z4gFk, false);
        QVd7WzeM = la8ly9xg;
        la8LY9XG la8ly9xg2 = new la8LY9XG("RADIAL_WIPE", 1, Z4gFk.AAWjF6fH, false);
        ETXmI = la8ly9xg2;
        la8LY9XG la8ly9xg3 = new la8LY9XG("KEY", 2, z4gFk, true);
        yzolvGg = la8ly9xg3;
        LyrUgTu = new la8LY9XG[]{la8ly9xg, la8ly9xg2, la8ly9xg3};
    }

    public la8LY9XG(String str, int i, Z4gFk z4gFk, boolean Ads_z) {
        this.ADIKda = z4gFk;
        this.AAWjF6fH = Ads_z;
    }

    public static la8LY9XG valueOf(String str) {
        return (la8LY9XG) Enum.valueOf(la8LY9XG.class, str);
    }

    public static la8LY9XG[] values() {
        return (la8LY9XG[]) LyrUgTu.clone();
    }
}
