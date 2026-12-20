package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class I6jEBWk {
    public static final /* synthetic */ I6jEBWk[] AAWjF6fH;
    public static final I6jEBWk ADIKda;

    static {
        I6jEBWk i6jEBWk = new I6jEBWk("Restart", 0);
        ADIKda = i6jEBWk;
        AAWjF6fH = new I6jEBWk[]{i6jEBWk, new I6jEBWk("Reverse", 1)};
    }

    public static I6jEBWk valueOf(String str) {
        return (I6jEBWk) Enum.valueOf(I6jEBWk.class, str);
    }

    public static I6jEBWk[] values() {
        return (I6jEBWk[]) AAWjF6fH.clone();
    }
}
