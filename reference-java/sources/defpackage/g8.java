package defpackage;

import android.util.Pair;

/* loaded from: classes2.dex */
public abstract class g8 {
    public static final l6 f6rOkeW = new l6();

    static {
        String str = to0.f6rOkeW;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    public int AAWjF6fH(boolean Ads_z) {
        if (HFMOOd6dn()) {
            return -1;
        }
        return f6rOkeW() - 1;
    }

    public int ADIKda(int i) {
        if (i == QVd7WzeM(false)) {
            return -1;
        }
        return i - 1;
    }

    public final int ETXmI(int i, a7 a7Var, o7 o7Var, int i2, boolean Ads_z) {
        int i3 = ul9uLJUM(i, a7Var, false).ezDzCv6;
        if (whjgU(i3, o7Var, 0L).ETXmI != i) {
            return i + 1;
        }
        int pCMOplmOO = pCMOplmOO(i3, i2, Ads_z);
        if (pCMOplmOO == -1) {
            return -1;
        }
        return whjgU(pCMOplmOO, o7Var, 0L).QVd7WzeM;
    }

    public final boolean HFMOOd6dn() {
        return f6rOkeW() == 0;
    }

    public final Pair LyrUgTu(o7 o7Var, a7 a7Var, int i, long j, long j2) {
        PoseTrack_ATPsxy9L.WfEYtijf(i, f6rOkeW());
        whjgU(i, o7Var, j2);
        if (j == -9223372036854775807L) {
            o7Var.getClass();
            j = 0;
        }
        int i2 = o7Var.QVd7WzeM;
        ul9uLJUM(i2, a7Var, false);
        while (i2 < o7Var.ETXmI) {
            a7Var.getClass();
            if (j == 0) {
                break;
            }
            int i3 = i2 + 1;
            ul9uLJUM(i3, a7Var, false).getClass();
            if (j < 0) {
                break;
            }
            i2 = i3;
        }
        ul9uLJUM(i2, a7Var, true);
        a7Var.getClass();
        long j3 = a7Var.ul9uLJUM;
        if (j3 != -9223372036854775807L) {
            j = Math.min(j, j3 - 1);
        }
        long max = Math.max(0L, j);
        Object obj = a7Var.whjgU;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int QVd7WzeM(boolean Ads_z) {
        return HFMOOd6dn() ? -1 : 0;
    }

    public abstract Object UgSSdblux(int i);

    public final boolean equals(Object obj) {
        int AAWjF6fH;
        if (this != obj) {
            if (obj instanceof g8) {
                g8 g8Var = (g8) obj;
                if (g8Var.f6rOkeW() == f6rOkeW() && g8Var.ezDzCv6() == ezDzCv6()) {
                    o7 o7Var = new o7();
                    a7 a7Var = new a7();
                    o7 o7Var2 = new o7();
                    a7 a7Var2 = new a7();
                    int i = 0;
                    while (true) {
                        if (i >= f6rOkeW()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= ezDzCv6()) {
                                    int QVd7WzeM = QVd7WzeM(true);
                                    if (QVd7WzeM == g8Var.QVd7WzeM(true) && (AAWjF6fH = AAWjF6fH(true)) == g8Var.AAWjF6fH(true)) {
                                        while (QVd7WzeM != AAWjF6fH) {
                                            int pCMOplmOO = pCMOplmOO(QVd7WzeM, 0, true);
                                            if (pCMOplmOO == g8Var.pCMOplmOO(QVd7WzeM, 0, true)) {
                                                QVd7WzeM = pCMOplmOO;
                                            }
                                        }
                                    }
                                } else {
                                    if (!ul9uLJUM(i2, a7Var, true).equals(g8Var.ul9uLJUM(i2, a7Var2, true))) {
                                        break;
                                    }
                                    i2++;
                                }
                            }
                        } else {
                            if (!whjgU(i, o7Var, 0L).equals(g8Var.whjgU(i, o7Var2, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract int ezDzCv6();

    public abstract int f6rOkeW();

    public final int hashCode() {
        int i;
        o7 o7Var = new o7();
        a7 a7Var = new a7();
        int f6rOkeW2 = f6rOkeW() + 217;
        int i2 = 0;
        while (true) {
            i = f6rOkeW2 * 31;
            if (i2 >= f6rOkeW()) {
                break;
            }
            f6rOkeW2 = i + whjgU(i2, o7Var, 0L).hashCode();
            i2++;
        }
        int ezDzCv6 = ezDzCv6() + i;
        for (int i3 = 0; i3 < ezDzCv6(); i3++) {
            ezDzCv6 = (ezDzCv6 * 31) + ul9uLJUM(i3, a7Var, true).hashCode();
        }
        int QVd7WzeM = QVd7WzeM(true);
        while (QVd7WzeM != -1) {
            ezDzCv6 = (ezDzCv6 * 31) + QVd7WzeM;
            QVd7WzeM = pCMOplmOO(QVd7WzeM, 0, true);
        }
        return ezDzCv6;
    }

    public abstract int l844Z(Object obj);

    public int pCMOplmOO(int i, int i2, boolean Ads_z) {
        if (i2 == 0) {
            if (i == AAWjF6fH(Ads_z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == AAWjF6fH(Ads_z) ? QVd7WzeM(Ads_z) : i + 1;
        }
        Analytics_xd5R7wH.ADIKda();
        return 0;
    }

    public abstract a7 ul9uLJUM(int i, a7 a7Var, boolean Ads_z);

    public a7 wZgCypW(Object obj, a7 a7Var) {
        return ul9uLJUM(l844Z(obj), a7Var, true);
    }

    public abstract o7 whjgU(int i, o7 o7Var, long j);

    public final Pair yzolvGg(o7 o7Var, a7 a7Var, int i, long j) {
        Pair LyrUgTu = LyrUgTu(o7Var, a7Var, i, j, 0L);
        LyrUgTu.getClass();
        return LyrUgTu;
    }
}
