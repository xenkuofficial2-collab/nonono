package defpackage;

import java.util.Locale;

/* loaded from: classes2.dex */
public abstract class NVHKIx9A {
    public static final DataModel_eQlr9C f6rOkeW = new DataModel_eQlr9C("_\\d+$");
    public static final DataModel_eQlr9C whjgU = new DataModel_eQlr9C("finger|thumb|index|middle|ring|pinky|little|twist|roll|helper|pole|ctrl|ik");
    public static final DataModel_eQlr9C ezDzCv6 = new DataModel_eQlr9C("finger|thumb|index|middle|ring|pinky|pinkie|little");
    public static final DataModel_eQlr9C ul9uLJUM = new DataModel_eQlr9C("(end|nub|tip)$|(^|[._ -])(end|nub|tip)([._ -]|$)");
    public static final DataModel_eQlr9C l844Z = new DataModel_eQlr9C("hair|skirt|piao|cloth|cape|ribbon|(^|[^a-Ads_z])bangs?([^a-Ads_z]|$)|ponytail|braid|tail(?!bone)|breast|bust|jiggle|dyn|phys|spring|coat|scarf|necktie|(^|[^a-Ads_z])tie([^a-Ads_z]|$)|ahoge|tassel|(^|[^a-Ads_z])sec([^a-Ads_z]|$)");

    public static String ezDzCv6(String str) {
        str.getClass();
        String f6rOkeW2 = f6rOkeW(str);
        String UgSSdblux = f6rOkeW.UgSSdblux(f6rOkeW2, "");
        return UgSSdblux.length() == 0 ? f6rOkeW2 : UgSSdblux;
    }

    public static String f6rOkeW(String str) {
        str.getClass();
        String qKXwb9 = FrFCZD.qKXwb9(str, '|', str);
        return FrFCZD.qKXwb9(qKXwb9, ':', qKXwb9);
    }

    public static String whjgU(String str) {
        str.getClass();
        String lowerCase = ezDzCv6(str).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }
}
