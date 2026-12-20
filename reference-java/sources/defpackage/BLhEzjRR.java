package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class BLhEzjRR {
    public static final BLhEzjRR AAWjF6fH;
    public static final BLhEzjRR ADIKda;
    public static final /* synthetic */ BLhEzjRR[] QVd7WzeM;

    static {
        BLhEzjRR bLhEzjRR = new BLhEzjRR("GENERAL", 0);
        ADIKda = bLhEzjRR;
        BLhEzjRR bLhEzjRR2 = new BLhEzjRR("FALLBACK", 1);
        AAWjF6fH = bLhEzjRR2;
        QVd7WzeM = new BLhEzjRR[]{bLhEzjRR, bLhEzjRR2};
    }

    public static BLhEzjRR valueOf(String str) {
        return (BLhEzjRR) Enum.valueOf(BLhEzjRR.class, str);
    }

    public static BLhEzjRR[] values() {
        return (BLhEzjRR[]) QVd7WzeM.clone();
    }
}
