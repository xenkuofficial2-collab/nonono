package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class xvIt4wS4 {
    public static final xvIt4wS4 AAWjF6fH;
    public static final xvIt4wS4 ADIKda;
    public static final /* synthetic */ xvIt4wS4[] ETXmI;
    public static final xvIt4wS4 QVd7WzeM;

    static {
        xvIt4wS4 xvit4ws4 = new xvIt4wS4("WHEEL", 0);
        ADIKda = xvit4ws4;
        xvIt4wS4 xvit4ws42 = new xvIt4wS4("SWITCH", 1);
        AAWjF6fH = xvit4ws42;
        xvIt4wS4 xvit4ws43 = new xvIt4wS4("CHOICE", 2);
        QVd7WzeM = xvit4ws43;
        ETXmI = new xvIt4wS4[]{xvit4ws4, xvit4ws42, xvit4ws43};
    }

    public static xvIt4wS4 valueOf(String str) {
        return (xvIt4wS4) Enum.valueOf(xvIt4wS4.class, str);
    }

    public static xvIt4wS4[] values() {
        return (xvIt4wS4[]) ETXmI.clone();
    }
}
