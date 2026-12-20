package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class m2OfPOg7 {
    public static final m2OfPOg7 AAWjF6fH;
    public static final m2OfPOg7 ADIKda;
    public static final /* synthetic */ m2OfPOg7[] QVd7WzeM;

    static {
        m2OfPOg7 m2ofpog7 = new m2OfPOg7("Vertical", 0);
        ADIKda = m2ofpog7;
        m2OfPOg7 m2ofpog72 = new m2OfPOg7("Horizontal", 1);
        AAWjF6fH = m2ofpog72;
        QVd7WzeM = new m2OfPOg7[]{m2ofpog7, m2ofpog72};
    }

    public static m2OfPOg7 valueOf(String str) {
        return (m2OfPOg7) Enum.valueOf(m2OfPOg7.class, str);
    }

    public static m2OfPOg7[] values() {
        return (m2OfPOg7[]) QVd7WzeM.clone();
    }
}
