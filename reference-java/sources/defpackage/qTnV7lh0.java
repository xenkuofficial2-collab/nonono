package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class qTnV7lh0 {
    public static final /* synthetic */ qTnV7lh0[] AAWjF6fH;
    public static final qTnV7lh0 ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    qTnV7lh0 EF0;

    static {
        qTnV7lh0 qtnv7lh0 = new qTnV7lh0("NOT_A_PACKAGE", 0);
        qTnV7lh0 qtnv7lh02 = new qTnV7lh0("TOO_NEW", 1);
        qTnV7lh0 qtnv7lh03 = new qTnV7lh0("CORRUPT", 2);
        qTnV7lh0 qtnv7lh04 = new qTnV7lh0("IO", 3);
        ADIKda = qtnv7lh04;
        AAWjF6fH = new qTnV7lh0[]{qtnv7lh0, qtnv7lh02, qtnv7lh03, qtnv7lh04, new qTnV7lh0("NO_SPACE", 4)};
    }

    public static qTnV7lh0 valueOf(String str) {
        return (qTnV7lh0) Enum.valueOf(qTnV7lh0.class, str);
    }

    public static qTnV7lh0[] values() {
        return (qTnV7lh0[]) AAWjF6fH.clone();
    }
}
