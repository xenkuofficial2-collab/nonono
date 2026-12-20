package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class uWFZd8 {
    private static final /* synthetic */ Da39ps $ENTRIES;
    private static final /* synthetic */ uWFZd8[] $VALUES;
    public static final ghA3xCjql Companion;
    public static final uWFZd8 ON_ANY;
    public static final uWFZd8 ON_CREATE;
    public static final uWFZd8 ON_DESTROY;
    public static final uWFZd8 ON_PAUSE;
    public static final uWFZd8 ON_RESUME;
    public static final uWFZd8 ON_START;
    public static final uWFZd8 ON_STOP;

    static {
        uWFZd8 uwfzd8 = new uWFZd8("ON_CREATE", 0);
        ON_CREATE = uwfzd8;
        uWFZd8 uwfzd82 = new uWFZd8("ON_START", 1);
        ON_START = uwfzd82;
        uWFZd8 uwfzd83 = new uWFZd8("ON_RESUME", 2);
        ON_RESUME = uwfzd83;
        uWFZd8 uwfzd84 = new uWFZd8("ON_PAUSE", 3);
        ON_PAUSE = uwfzd84;
        uWFZd8 uwfzd85 = new uWFZd8("ON_STOP", 4);
        ON_STOP = uwfzd85;
        uWFZd8 uwfzd86 = new uWFZd8("ON_DESTROY", 5);
        ON_DESTROY = uwfzd86;
        uWFZd8 uwfzd87 = new uWFZd8("ON_ANY", 6);
        ON_ANY = uwfzd87;
        uWFZd8[] uwfzd8Arr = {uwfzd8, uwfzd82, uwfzd83, uwfzd84, uwfzd85, uwfzd86, uwfzd87};
        $VALUES = uwfzd8Arr;
        $ENTRIES = new OymPr(uwfzd8Arr);
        Companion = new ghA3xCjql();
    }

    public static uWFZd8 valueOf(String str) {
        return (uWFZd8) Enum.valueOf(uWFZd8.class, str);
    }

    public static uWFZd8[] values() {
        return (uWFZd8[]) $VALUES.clone();
    }

    public final mKzeS6D9 f6rOkeW() {
        switch (nFr3E.f6rOkeW[ordinal()]) {
            case 1:
            case 2:
                return mKzeS6D9.QVd7WzeM;
            case 3:
            case 4:
                return mKzeS6D9.ETXmI;
            case 5:
                return mKzeS6D9.yzolvGg;
            case 6:
                return mKzeS6D9.ADIKda;
            case 7:
                throw new IllegalArgumentException(this + " has Ads_no target state");
            default:
                Analytics_hLre3N.ADIKda();
                return null;
        }
    }
}
