package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BHyKwVlF6 {
    public static final BHyKwVlF6 ETXmI;
    public static final /* synthetic */ BHyKwVlF6[] LyrUgTu;
    public static final HSF4q QVd7WzeM;
    public static final /* synthetic */ OymPr wZgCypW;
    public static final BHyKwVlF6 yzolvGg;
    public final String AAWjF6fH;
    public final String ADIKda;

    static {
        BHyKwVlF6 bHyKwVlF6 = new BHyKwVlF6("English", "en", 0, "English");
        BHyKwVlF6 bHyKwVlF62 = new BHyKwVlF6("Indonesian", "id", 1, "Bahasa Indonesia");
        yzolvGg = bHyKwVlF62;
        BHyKwVlF6[] bHyKwVlF6Arr = {bHyKwVlF6, bHyKwVlF62, new BHyKwVlF6("Malay", "ms", 2, "Bahasa Melayu"), new BHyKwVlF6("Thai", "th", 3, "ไทย"), new BHyKwVlF6("Vietnamese", "vi", 4, "Tiếng Việt"), new BHyKwVlF6("Hindi", "Ads_hi", 5, "हिन्दी"), new BHyKwVlF6("Bengali", "bn", 6, "বাংলা"), new BHyKwVlF6("Arabic", "Ads_ar", 7, "العربية")};
        LyrUgTu = bHyKwVlF6Arr;
        wZgCypW = new OymPr(bHyKwVlF6Arr);
        QVd7WzeM = new HSF4q();
        ETXmI = bHyKwVlF6;
    }

    public BHyKwVlF6(String str, String str2, int i, String str3) {
        this.ADIKda = str2;
        this.AAWjF6fH = str3;
    }

    public static BHyKwVlF6 valueOf(String str) {
        return (BHyKwVlF6) Enum.valueOf(BHyKwVlF6.class, str);
    }

    public static BHyKwVlF6[] values() {
        return (BHyKwVlF6[]) LyrUgTu.clone();
    }
}
