package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class vKXpG3 {
    public static final vKXpG3 AAWjF6fH;
    public static final vKXpG3 ADIKda;
    public static final /* synthetic */ vKXpG3[] ETXmI;
    public static final vKXpG3 QVd7WzeM;

    static {
        vKXpG3 vkxpg3 = new vKXpG3("RECTANGLE", 0);
        ADIKda = vkxpg3;
        vKXpG3 vkxpg32 = new vKXpG3("ELLIPSE", 1);
        AAWjF6fH = vkxpg32;
        vKXpG3 vkxpg33 = new vKXpG3("PEN", 2);
        QVd7WzeM = vkxpg33;
        ETXmI = new vKXpG3[]{vkxpg3, vkxpg32, vkxpg33};
    }

    public static vKXpG3 valueOf(String str) {
        return (vKXpG3) Enum.valueOf(vKXpG3.class, str);
    }

    public static vKXpG3[] values() {
        return (vKXpG3[]) ETXmI.clone();
    }
}
