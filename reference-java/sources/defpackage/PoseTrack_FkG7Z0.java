package defpackage;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.ui.graphics.MediaCodec_X5PRUel;
import com.alluka.keyflawx.ui.ThemeColorManager;

/* loaded from: classes.dex */
public abstract class PoseTrack_FkG7Z0 {
    public static final jtMa5 f6rOkeW = new jtMa5(new t8uXYFVy(19));

    public static final long ezDzCv6(long j, float f, PoseTrack_A9wpCYS a9wpCYS) {
        AuZolZg1 auZolZg1 = (AuZolZg1) a9wpCYS.QVd7WzeM(frhJOs.f6rOkeW);
        boolean booleanValue = ((Boolean) a9wpCYS.QVd7WzeM(frhJOs.whjgU)).booleanValue();
        long j2 = auZolZg1.K9OlLG;
        if (!FLGa5.ul9uLJUM(j, j2) || !booleanValue) {
            return j;
        }
        if (zoc2E.whjgU(f, TimelineKeyframeEngine.ezDzCv6)) {
            return j2;
        }
        return Timeline_an1.LjzdkTaiR(FLGa5.ezDzCv6(auZolZg1.rGxYDgGQl, x81uH1X.efpUr((float) Math.log(f + 1.0f), 4.5f, 2.0f, 100.0f)), j2);
    }

    public static final void f6rOkeW(xxxBs8 xxxbs8, QSmcwHoKz qSmcwHoKz, long j, long j2, float f, float f2, PNx7Pcb6 pNx7Pcb6, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i, int i2) {
        if ((i2 & 1) != 0) {
            xxxbs8 = Ag92vGOx1.f6rOkeW;
        }
        if ((i2 & 2) != 0) {
            qSmcwHoKz = EffectDef_vg0.l844Z;
        }
        if ((i2 & 8) != 0) {
            j2 = frhJOs.whjgU(j, a9wpCYS);
        }
        long ensureButtonContrastComposeColor = ThemeColorManager.ensureButtonContrastComposeColor(j, j2);
        if ((i2 & 16) != 0) {
            f = 0.0f;
        }
        if ((i2 & 32) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 64) != 0) {
            pNx7Pcb6 = null;
        }
        jtMa5 jtma5 = f6rOkeW;
        float f3 = f + ((zoc2E) a9wpCYS.QVd7WzeM(jtma5)).ADIKda;
        EffectDef_gFtJR2g0.ul9uLJUM(new UI_l8wZe[]{v9PYFr2V.UgSSdblux(ensureButtonContrastComposeColor, Ucrd6dHCp.f6rOkeW), jtma5.f6rOkeW(new zoc2E(f3))}, EffectDef_ahYTF0COw.ABtCvv(421772006, new PoseTrack_rtHqWspPP(xxxbs8, qSmcwHoKz, j, f3, pNx7Pcb6, f2, i5TUgJER), a9wpCYS), a9wpCYS, 56);
    }

    public static final xxxBs8 whjgU(xxxBs8 xxxbs8, QSmcwHoKz qSmcwHoKz, long j, PNx7Pcb6 pNx7Pcb6, float f) {
        QSmcwHoKz qSmcwHoKz2;
        xxxBs8 xxxbs82;
        xxxBs8 xxxbs83 = Ag92vGOx1.f6rOkeW;
        if (f > TimelineKeyframeEngine.ezDzCv6) {
            qSmcwHoKz2 = qSmcwHoKz;
            xxxbs82 = MediaCodec_X5PRUel.whjgU(xxxbs83, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f, qSmcwHoKz2, 124895);
        } else {
            qSmcwHoKz2 = qSmcwHoKz;
            xxxbs82 = xxxbs83;
        }
        xxxBs8 l844Z = xxxbs8.l844Z(xxxbs82);
        if (pNx7Pcb6 != null) {
            xxxbs83 = new BorderModifierNodeElement(pNx7Pcb6.f6rOkeW, pNx7Pcb6.whjgU, qSmcwHoKz2);
        }
        return EffectDef_dw.kYyJL6z(androidx.compose.foundation.MediaCodec_X5PRUel.whjgU(l844Z.l844Z(xxxbs83), j, qSmcwHoKz2), qSmcwHoKz2);
    }
}
