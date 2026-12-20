package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class yp {
    public static final /* synthetic */ yp[] AAWjF6fH;
    public static final yp ADIKda;

    /* JADX INFO: Fake field, exist only in values array */
    yp EF0;

    static {
        yp ypVar = new yp("DEBUG_PARAM_UNKNOWN", 0);
        yp ypVar2 = new yp("ALWAYS_SHOW", 1);
        yp ypVar3 = new yp("GEO_OVERRIDE_EEA", 2);
        yp ypVar4 = new yp("GEO_OVERRIDE_REGULATED_US_STATE", 3);
        yp ypVar5 = new yp("GEO_OVERRIDE_OTHER", 4);
        yp ypVar6 = new yp("GEO_OVERRIDE_NON_EEA", 5);
        yp ypVar7 = new yp("PREVIEWING_DEBUG_MESSAGES", 6);
        ADIKda = ypVar7;
        AAWjF6fH = new yp[]{ypVar, ypVar2, ypVar3, ypVar4, ypVar5, ypVar6, ypVar7, new yp("GEO_OVERRIDE_USFL", 7)};
    }

    public static yp[] values() {
        return (yp[]) AAWjF6fH.clone();
    }
}
