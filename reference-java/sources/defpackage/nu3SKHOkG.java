package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class nu3SKHOkG {
    public static final nu3SKHOkG AAWjF6fH;
    public static final nu3SKHOkG ADIKda;
    public static final /* synthetic */ nu3SKHOkG[] QVd7WzeM;

    static {
        nu3SKHOkG nu3skhokg = new nu3SKHOkG("On", 0);
        ADIKda = nu3skhokg;
        nu3SKHOkG nu3skhokg2 = new nu3SKHOkG("Off", 1);
        AAWjF6fH = nu3skhokg2;
        QVd7WzeM = new nu3SKHOkG[]{nu3skhokg, nu3skhokg2, new nu3SKHOkG("Indeterminate", 2)};
    }

    public static nu3SKHOkG valueOf(String str) {
        return (nu3SKHOkG) Enum.valueOf(nu3SKHOkG.class, str);
    }

    public static nu3SKHOkG[] values() {
        return (nu3SKHOkG[]) QVd7WzeM.clone();
    }
}
