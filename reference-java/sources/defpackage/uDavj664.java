package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class uDavj664 {
    public static final uDavj664 AAWjF6fH;
    public static final ss1 ADIKda;
    public static final uDavj664 ETXmI;
    public static final /* synthetic */ OymPr LyrUgTu;
    public static final uDavj664 QVd7WzeM;
    public static final /* synthetic */ uDavj664[] yzolvGg;

    static {
        uDavj664 udavj664 = new uDavj664("UNASSIGNED", 0);
        uDavj664 udavj6642 = new uDavj664("UPPERCASE_LETTER", 1);
        uDavj664 udavj6643 = new uDavj664("LOWERCASE_LETTER", 2);
        uDavj664 udavj6644 = new uDavj664("TITLECASE_LETTER", 3);
        uDavj664 udavj6645 = new uDavj664("MODIFIER_LETTER", 4);
        uDavj664 udavj6646 = new uDavj664("OTHER_LETTER", 5);
        uDavj664 udavj6647 = new uDavj664("NON_SPACING_MARK", 6);
        AAWjF6fH = udavj6647;
        uDavj664 udavj6648 = new uDavj664("ENCLOSING_MARK", 7);
        QVd7WzeM = udavj6648;
        uDavj664 udavj6649 = new uDavj664("COMBINING_SPACING_MARK", 8);
        ETXmI = udavj6649;
        uDavj664[] udavj664Arr = {udavj664, udavj6642, udavj6643, udavj6644, udavj6645, udavj6646, udavj6647, udavj6648, udavj6649, new uDavj664("DECIMAL_DIGIT_NUMBER", 9), new uDavj664("LETTER_NUMBER", 10), new uDavj664("OTHER_NUMBER", 11), new uDavj664("SPACE_SEPARATOR", 12), new uDavj664("LINE_SEPARATOR", 13), new uDavj664("PARAGRAPH_SEPARATOR", 14), new uDavj664("CONTROL", 15), new uDavj664("FORMAT", 16), new uDavj664("PRIVATE_USE", 17), new uDavj664("SURROGATE", 18), new uDavj664("DASH_PUNCTUATION", 19), new uDavj664("START_PUNCTUATION", 20), new uDavj664("END_PUNCTUATION", 21), new uDavj664("CONNECTOR_PUNCTUATION", 22), new uDavj664("OTHER_PUNCTUATION", 23), new uDavj664("MATH_SYMBOL", 24), new uDavj664("CURRENCY_SYMBOL", 25), new uDavj664("MODIFIER_SYMBOL", 26), new uDavj664("OTHER_SYMBOL", 27), new uDavj664("INITIAL_QUOTE_PUNCTUATION", 28), new uDavj664("FINAL_QUOTE_PUNCTUATION", 29)};
        yzolvGg = udavj664Arr;
        LyrUgTu = new OymPr(udavj664Arr);
        ADIKda = new ss1(14);
    }

    public static uDavj664 valueOf(String str) {
        return (uDavj664) Enum.valueOf(uDavj664.class, str);
    }

    public static uDavj664[] values() {
        return (uDavj664[]) yzolvGg.clone();
    }
}
