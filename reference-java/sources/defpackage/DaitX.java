package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DaitX {
    public static final /* synthetic */ DaitX[] ADIKda = {new DaitX("PRESENT", 0), new DaitX("ABSENT", 1), new DaitX("PRESENT_OPTIONAL", 2), new DaitX("ABSENT_OPTIONAL", 3)};

    /* JADX INFO: Fake field, exist only in values array */
    DaitX EF5;

    public static DaitX valueOf(String str) {
        return (DaitX) Enum.valueOf(DaitX.class, str);
    }

    public static DaitX[] values() {
        return (DaitX[]) ADIKda.clone();
    }
}
