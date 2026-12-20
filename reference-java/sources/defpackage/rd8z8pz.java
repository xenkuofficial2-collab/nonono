package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class rd8z8pz {
    public static final /* synthetic */ rd8z8pz[] AAWjF6fH;
    public static final rd8z8pz ADIKda;

    static {
        rd8z8pz rd8z8pzVar = new rd8z8pz("Short", 0);
        ADIKda = rd8z8pzVar;
        AAWjF6fH = new rd8z8pz[]{rd8z8pzVar, new rd8z8pz("Long", 1), new rd8z8pz("Indefinite", 2)};
    }

    public static rd8z8pz valueOf(String str) {
        return (rd8z8pz) Enum.valueOf(rd8z8pz.class, str);
    }

    public static rd8z8pz[] values() {
        return (rd8z8pz[]) AAWjF6fH.clone();
    }
}
