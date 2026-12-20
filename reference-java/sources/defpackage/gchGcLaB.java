package defpackage;

import org.mozilla.javascript.Context;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class gchGcLaB {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ gchGcLaB[] $VALUES;
    public static final gchGcLaB BLACK;
    public static final gchGcLaB BOLD;
    public static final BigI2PrZs Companion;
    public static final gchGcLaB EXTRA_BOLD;
    public static final gchGcLaB EXTRA_LIGHT;
    public static final gchGcLaB LIGHT;
    public static final gchGcLaB MEDIUM;
    public static final gchGcLaB NORMAL;
    public static final gchGcLaB SEMI_BOLD;
    public static final gchGcLaB THIN;
    private final int value;

    static {
        gchGcLaB gchgclab = new gchGcLaB("THIN", 0, 100);
        THIN = gchgclab;
        gchGcLaB gchgclab2 = new gchGcLaB("EXTRA_LIGHT", 1, Context.VERSION_ES6);
        EXTRA_LIGHT = gchgclab2;
        gchGcLaB gchgclab3 = new gchGcLaB("LIGHT", 2, 300);
        LIGHT = gchgclab3;
        gchGcLaB gchgclab4 = new gchGcLaB("NORMAL", 3, 400);
        NORMAL = gchgclab4;
        gchGcLaB gchgclab5 = new gchGcLaB("MEDIUM", 4, 500);
        MEDIUM = gchgclab5;
        gchGcLaB gchgclab6 = new gchGcLaB("SEMI_BOLD", 5, 600);
        SEMI_BOLD = gchgclab6;
        gchGcLaB gchgclab7 = new gchGcLaB("BOLD", 6, 700);
        BOLD = gchgclab7;
        gchGcLaB gchgclab8 = new gchGcLaB("EXTRA_BOLD", 7, 800);
        EXTRA_BOLD = gchgclab8;
        gchGcLaB gchgclab9 = new gchGcLaB("BLACK", 8, 900);
        BLACK = gchgclab9;
        gchGcLaB[] gchgclabArr = {gchgclab, gchgclab2, gchgclab3, gchgclab4, gchgclab5, gchgclab6, gchgclab7, gchgclab8, gchgclab9};
        $VALUES = gchgclabArr;
        $ENTRIES = new OymPr(gchgclabArr);
        Companion = new BigI2PrZs();
    }

    public gchGcLaB(String str, int i, int i2) {
        this.value = i2;
    }

    public static Da39ps f6rOkeW() {
        return $ENTRIES;
    }

    public static gchGcLaB valueOf(String str) {
        return (gchGcLaB) Enum.valueOf(gchGcLaB.class, str);
    }

    public static gchGcLaB[] values() {
        return (gchGcLaB[]) $VALUES.clone();
    }

    public final int whjgU() {
        return this.value;
    }
}
