package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Is3lbj {
    public static final Is3lbj AAWjF6fH;
    public static final Is3lbj ADIKda;
    public static final /* synthetic */ Is3lbj[] ETXmI;
    public static final Is3lbj QVd7WzeM;

    static {
        Is3lbj is3lbj = new Is3lbj("START", 0);
        ADIKda = is3lbj;
        Is3lbj is3lbj2 = new Is3lbj("STOP", 1);
        AAWjF6fH = is3lbj2;
        Is3lbj is3lbj3 = new Is3lbj("STOP_AND_RESET_REPLAY_CACHE", 2);
        QVd7WzeM = is3lbj3;
        ETXmI = new Is3lbj[]{is3lbj, is3lbj2, is3lbj3};
    }

    public static Is3lbj valueOf(String str) {
        return (Is3lbj) Enum.valueOf(Is3lbj.class, str);
    }

    public static Is3lbj[] values() {
        return (Is3lbj[]) ETXmI.clone();
    }
}
