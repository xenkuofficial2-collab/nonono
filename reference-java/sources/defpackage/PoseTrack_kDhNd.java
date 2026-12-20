package defpackage;

import androidx.compose.foundation.layout.K1RHrz;
import androidx.compose.ui.draw.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.ThemeColorManager;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_kDhNd {
    public static final xxxBs8 f6rOkeW = K1RHrz.wZgCypW(Ag92vGOx1.f6rOkeW, EffectDef_kpF3wsvz.rGxYDgGQl);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if ((r15 & 8) != 0) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f6rOkeW(final PKZt48 pKZt48, String str, xxxBs8 xxxbs8, long j, PoseTrack_A9wpCYS a9wpCYS, final int i, final int i2) {
        int i3;
        String str2;
        PoseTrack_A9wpCYS a9wpCYS2;
        final long j2;
        final xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(-126890956);
        if ((i & 6) == 0) {
            i3 = (a9wpCYS.HFMOOd6dn(pKZt48) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && a9wpCYS.UgSSdblux(j)) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i3 & 1, (i3 & 1171) != 1170)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                if (i4 != 0) {
                    xxxbs8 = Ag92vGOx1.f6rOkeW;
                }
                if ((i2 & 8) != 0) {
                    j = ((FLGa5) a9wpCYS.QVd7WzeM(Ucrd6dHCp.f6rOkeW)).f6rOkeW;
                    i3 &= -7169;
                }
                xxxBs8 xxxbs83 = xxxbs8;
                long resolveDarkAccentForegroundComposeColor = ThemeColorManager.resolveDarkAccentForegroundComposeColor(j);
                a9wpCYS.qLct9R1Ik();
                str2 = str;
                a9wpCYS2 = a9wpCYS;
                whjgU(PoseTrack_HQZUzW.u7AVZt5(pKZt48, a9wpCYS), str2, xxxbs83, resolveDarkAccentForegroundComposeColor, a9wpCYS2, (i3 & Token.DOT) | 8 | (i3 & 896) | (i3 & 7168));
                xxxbs82 = xxxbs83;
                j2 = resolveDarkAccentForegroundComposeColor;
            } else {
                a9wpCYS.VIhQS3();
            }
        } else {
            str2 = str;
            a9wpCYS2 = a9wpCYS;
            a9wpCYS2.VIhQS3();
            j2 = j;
            xxxbs82 = xxxbs8;
        }
        d1j8kzvbl v1apS = a9wpCYS2.v1apS();
        if (v1apS != null) {
            final String str3 = str2;
            v1apS.ul9uLJUM = new HZG6iE9() { // from class: thVIu
                @Override // defpackage.HZG6iE9
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    PoseTrack_kDhNd.f6rOkeW(PKZt48.this, str3, xxxbs82, j2, (PoseTrack_A9wpCYS) obj, PoseTrack_m6rBuRHqC.YjE2wtb2(i | 1), i2);
                    return RHta768t.f6rOkeW;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0116, code lost:
    
        if (java.lang.Float.isInfinite(java.lang.Float.intBitsToFloat((int) (r9 & 4294967295L))) != false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void whjgU(bMLWfak7N bmlwfak7n, String str, xxxBs8 xxxbs8, long j, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        xxxBs8 xxxbs82;
        a9wpCYS.tGbU5au(-2142239481);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(bmlwfak7n) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(xxxbs8) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.UgSSdblux(j) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            boolean Ads_z = (((i2 & 7168) ^ 3072) > 2048 && a9wpCYS.UgSSdblux(j)) || (i2 & 3072) == 2048;
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (Ads_z || NypfFTf == ss1Var) {
                NypfFTf = FLGa5.ul9uLJUM(j, FLGa5.yzolvGg) ? null : new Graphics_AWCbWhO(j, 5);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            pI9VjHN pi9vjhn = (pI9VjHN) NypfFTf;
            xxxBs8 xxxbs83 = Ag92vGOx1.f6rOkeW;
            if (str != null) {
                a9wpCYS.rinpGNjq6(-536990979);
                boolean z2 = (i2 & Token.DOT) == 32;
                Object NypfFTf2 = a9wpCYS.NypfFTf();
                if (z2 || NypfFTf2 == ss1Var) {
                    NypfFTf2 = new kBLQA7O(str, 12);
                    a9wpCYS.IlzY9q(NypfFTf2);
                }
                xxxbs82 = PoseTrack_JJERC.f6rOkeW(xxxbs83, false, (dLG4I) NypfFTf2);
                a9wpCYS.VqSO4Lt(false);
            } else {
                a9wpCYS.rinpGNjq6(-536832197);
                a9wpCYS.VqSO4Lt(false);
                xxxbs82 = xxxbs83;
            }
            if (!gGXc3OEx.f6rOkeW(bmlwfak7n.ul9uLJUM(), 9205357640488583168L)) {
                long ul9uLJUM = bmlwfak7n.ul9uLJUM();
                if (Float.isInfinite(Float.intBitsToFloat((int) (ul9uLJUM >> 32)))) {
                }
                wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.ul9uLJUM(xxxbs8.l844Z(xxxbs83), bmlwfak7n, pK9WRK.whjgU, pi9vjhn, 22).l844Z(xxxbs82), a9wpCYS, 0);
            }
            xxxbs83 = f6rOkeW;
            wu3fxQOM.f6rOkeW(MediaCodec_X5PRUel.ul9uLJUM(xxxbs8.l844Z(xxxbs83), bmlwfak7n, pK9WRK.whjgU, pi9vjhn, 22).l844Z(xxxbs82), a9wpCYS, 0);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new lOXh8(bmlwfak7n, str, xxxbs8, j, i);
        }
    }
}
