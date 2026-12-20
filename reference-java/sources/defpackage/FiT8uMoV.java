package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FiT8uMoV {
    public static final FiT8uMoV AAWjF6fH;
    public static final FiT8uMoV ADIKda;
    public static final /* synthetic */ FiT8uMoV[] ETXmI;
    public static final FiT8uMoV QVd7WzeM;

    static {
        FiT8uMoV fiT8uMoV = new FiT8uMoV("Cursor", 0);
        ADIKda = fiT8uMoV;
        FiT8uMoV fiT8uMoV2 = new FiT8uMoV("SelectionStart", 1);
        AAWjF6fH = fiT8uMoV2;
        FiT8uMoV fiT8uMoV3 = new FiT8uMoV("SelectionEnd", 2);
        QVd7WzeM = fiT8uMoV3;
        ETXmI = new FiT8uMoV[]{fiT8uMoV, fiT8uMoV2, fiT8uMoV3};
    }

    public static FiT8uMoV valueOf(String str) {
        return (FiT8uMoV) Enum.valueOf(FiT8uMoV.class, str);
    }

    public static FiT8uMoV[] values() {
        return (FiT8uMoV[]) ETXmI.clone();
    }
}
