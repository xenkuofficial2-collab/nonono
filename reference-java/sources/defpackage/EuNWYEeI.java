package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EuNWYEeI {
    public static final EuNWYEeI AAWjF6fH;
    public static final EuNWYEeI ADIKda;
    public static final EuNWYEeI ETXmI;
    public static final EuNWYEeI QVd7WzeM;
    public static final /* synthetic */ EuNWYEeI[] yzolvGg;

    static {
        EuNWYEeI euNWYEeI = new EuNWYEeI("Active", 0);
        ADIKda = euNWYEeI;
        EuNWYEeI euNWYEeI2 = new EuNWYEeI("ActiveParent", 1);
        AAWjF6fH = euNWYEeI2;
        EuNWYEeI euNWYEeI3 = new EuNWYEeI("Captured", 2);
        QVd7WzeM = euNWYEeI3;
        EuNWYEeI euNWYEeI4 = new EuNWYEeI("Inactive", 3);
        ETXmI = euNWYEeI4;
        yzolvGg = new EuNWYEeI[]{euNWYEeI, euNWYEeI2, euNWYEeI3, euNWYEeI4};
    }

    public static EuNWYEeI valueOf(String str) {
        return (EuNWYEeI) Enum.valueOf(EuNWYEeI.class, str);
    }

    public static EuNWYEeI[] values() {
        return (EuNWYEeI[]) yzolvGg.clone();
    }

    public final boolean f6rOkeW() {
        int ordinal = ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return true;
        }
        if (ordinal == 3) {
            return false;
        }
        Analytics_hLre3N.ADIKda();
        return false;
    }

    public final boolean whjgU() {
        int ordinal = ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return false;
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return false;
                }
                Analytics_hLre3N.ADIKda();
                return false;
            }
        }
        return true;
    }
}
