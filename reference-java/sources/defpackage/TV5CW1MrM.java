package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TV5CW1MrM {
    public static final TV5CW1MrM AAWjF6fH;
    public static final TV5CW1MrM ADIKda;
    public static final /* synthetic */ TV5CW1MrM[] QVd7WzeM;

    static {
        TV5CW1MrM tV5CW1MrM = new TV5CW1MrM("THUMB", 0);
        ADIKda = tV5CW1MrM;
        TV5CW1MrM tV5CW1MrM2 = new TV5CW1MrM("TRACK", 1);
        AAWjF6fH = tV5CW1MrM2;
        QVd7WzeM = new TV5CW1MrM[]{tV5CW1MrM, tV5CW1MrM2};
    }

    public static TV5CW1MrM valueOf(String str) {
        return (TV5CW1MrM) Enum.valueOf(TV5CW1MrM.class, str);
    }

    public static TV5CW1MrM[] values() {
        return (TV5CW1MrM[]) QVd7WzeM.clone();
    }
}
