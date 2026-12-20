package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class QUxeB8i {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ QUxeB8i[] $VALUES;
    public static final QUxeB8i AUTO;
    public static final DAsQN2x Companion;
    public static final QUxeB8i FULL;
    public static final QUxeB8i HALF;
    public static final QUxeB8i QUARTER;
    public static final QUxeB8i THIRD;
    private final String label;
    private final float scale;

    static {
        QUxeB8i qUxeB8i = new QUxeB8i(1.0f, 0, "FULL", "Full");
        FULL = qUxeB8i;
        QUxeB8i qUxeB8i2 = new QUxeB8i(0.5f, 1, "HALF", "Half");
        HALF = qUxeB8i2;
        QUxeB8i qUxeB8i3 = new QUxeB8i(0.33333334f, 2, "THIRD", "Third");
        THIRD = qUxeB8i3;
        QUxeB8i qUxeB8i4 = new QUxeB8i(0.25f, 3, "QUARTER", "Quarter");
        QUARTER = qUxeB8i4;
        QUxeB8i qUxeB8i5 = new QUxeB8i(1.0f, 4, "AUTO", "Auto");
        AUTO = qUxeB8i5;
        QUxeB8i[] qUxeB8iArr = {qUxeB8i, qUxeB8i2, qUxeB8i3, qUxeB8i4, qUxeB8i5};
        $VALUES = qUxeB8iArr;
        $ENTRIES = new OymPr(qUxeB8iArr);
        Companion = new DAsQN2x();
    }

    public QUxeB8i(float f, int i, String str, String str2) {
        this.label = str2;
        this.scale = f;
    }

    public static QUxeB8i valueOf(String str) {
        return (QUxeB8i) Enum.valueOf(QUxeB8i.class, str);
    }

    public static QUxeB8i[] values() {
        return (QUxeB8i[]) $VALUES.clone();
    }

    public static Da39ps whjgU() {
        return $ENTRIES;
    }

    public final String ezDzCv6() {
        return this.label;
    }

    public final float f6rOkeW(boolean Ads_z) {
        return this == AUTO ? Ads_z ? 0.5f : 1.0f : this.scale;
    }
}
