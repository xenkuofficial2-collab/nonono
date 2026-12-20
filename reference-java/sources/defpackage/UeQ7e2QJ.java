package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class UeQ7e2QJ {
    public static final UeQ7e2QJ AAWjF6fH;
    public static final UeQ7e2QJ ADIKda;
    public static final /* synthetic */ UeQ7e2QJ[] ETXmI;
    public static final UeQ7e2QJ QVd7WzeM;

    static {
        UeQ7e2QJ ueQ7e2QJ = new UeQ7e2QJ("NONE", 0);
        ADIKda = ueQ7e2QJ;
        UeQ7e2QJ ueQ7e2QJ2 = new UeQ7e2QJ("WRITTEN", 1);
        AAWjF6fH = ueQ7e2QJ2;
        UeQ7e2QJ ueQ7e2QJ3 = new UeQ7e2QJ("FAILED", 2);
        QVd7WzeM = ueQ7e2QJ3;
        ETXmI = new UeQ7e2QJ[]{ueQ7e2QJ, ueQ7e2QJ2, ueQ7e2QJ3};
    }

    public static UeQ7e2QJ valueOf(String str) {
        return (UeQ7e2QJ) Enum.valueOf(UeQ7e2QJ.class, str);
    }

    public static UeQ7e2QJ[] values() {
        return (UeQ7e2QJ[]) ETXmI.clone();
    }
}
