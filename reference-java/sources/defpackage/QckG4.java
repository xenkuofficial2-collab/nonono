package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class QckG4 extends RuntimeException {
    public final List ADIKda;

    public QckG4(List list) {
        this.ADIKda = list;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        keVpa yzolvGg = Timeline_xc1.yzolvGg();
        lfRFENUDn JYycKj = BVWVeKmIb.JYycKj(this.ADIKda);
        if (JYycKj.l844Z() > 0) {
            ((PoseTrack_uDzdL5) JYycKj.get(0)).getClass();
            throw null;
        }
        lfRFENUDn JYycKj2 = BVWVeKmIb.JYycKj(Timeline_xc1.AAWjF6fH(yzolvGg));
        int l844Z = JYycKj2.l844Z();
        for (int i = 0; i < l844Z; i++) {
            sb.append("\tat " + ((String) JYycKj2.get(i)));
            sb.append('\n');
        }
        return sb.toString();
    }
}
