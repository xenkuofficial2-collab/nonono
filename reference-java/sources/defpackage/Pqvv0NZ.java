package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Pqvv0NZ {
    public static final /* synthetic */ Pqvv0NZ[] AAWjF6fH;
    public static final Pqvv0NZ ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    Pqvv0NZ EF0;

    static {
        Pqvv0NZ pqvv0NZ = new Pqvv0NZ("TOP_DOWN", 0);
        Pqvv0NZ pqvv0NZ2 = new Pqvv0NZ("BOTTOM_UP", 1);
        ADIKda = pqvv0NZ2;
        AAWjF6fH = new Pqvv0NZ[]{pqvv0NZ, pqvv0NZ2};
    }

    public static Pqvv0NZ valueOf(String str) {
        return (Pqvv0NZ) Enum.valueOf(Pqvv0NZ.class, str);
    }

    public static Pqvv0NZ[] values() {
        return (Pqvv0NZ[]) AAWjF6fH.clone();
    }
}
