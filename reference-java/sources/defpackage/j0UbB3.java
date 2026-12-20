package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j0UbB3 {
    public static final j0UbB3 AAWjF6fH;
    public static final j0UbB3 ADIKda;
    public static final /* synthetic */ j0UbB3[] QVd7WzeM;

    static {
        j0UbB3 j0ubb3 = new j0UbB3("FRAME", 0);
        ADIKda = j0ubb3;
        j0UbB3 j0ubb32 = new j0UbB3("FROM_CAMERA", 1);
        AAWjF6fH = j0ubb32;
        QVd7WzeM = new j0UbB3[]{j0ubb3, j0ubb32};
    }

    public static j0UbB3 valueOf(String str) {
        return (j0UbB3) Enum.valueOf(j0UbB3.class, str);
    }

    public static j0UbB3[] values() {
        return (j0UbB3[]) QVd7WzeM.clone();
    }
}
