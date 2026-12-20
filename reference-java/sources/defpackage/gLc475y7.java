package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class gLc475y7 {
    public static final gLc475y7 AAWjF6fH;
    public static final gLc475y7 ADIKda;
    public static final /* synthetic */ gLc475y7[] ETXmI;
    public static final gLc475y7 QVd7WzeM;

    static {
        gLc475y7 glc475y7 = new gLc475y7("Initial", 0);
        ADIKda = glc475y7;
        gLc475y7 glc475y72 = new gLc475y7("Main", 1);
        AAWjF6fH = glc475y72;
        gLc475y7 glc475y73 = new gLc475y7("Final", 2);
        QVd7WzeM = glc475y73;
        ETXmI = new gLc475y7[]{glc475y7, glc475y72, glc475y73};
    }

    public static gLc475y7 valueOf(String str) {
        return (gLc475y7) Enum.valueOf(gLc475y7.class, str);
    }

    public static gLc475y7[] values() {
        return (gLc475y7[]) ETXmI.clone();
    }
}
