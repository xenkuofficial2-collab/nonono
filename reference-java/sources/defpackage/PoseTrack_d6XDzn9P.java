package defpackage;

import androidx.compose.foundation.MediaCodec_iPX7E8r;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class PoseTrack_d6XDzn9P {
    public static final jKCVpB2J f6rOkeW;

    static {
        EffectDef_t4.rj2oTU(new GLRender_PvFTkx0(14));
        f6rOkeW = new jKCVpB2J(new GLRender_PvFTkx0(15));
    }

    public static final void f6rOkeW(AuZolZg1 auZolZg1, SWbTeui sWbTeui, OgqEwm ogqEwm, UCCmvy uCCmvy, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        PoseTrack_I5TUgJER i5TUgJER = EffectDef_dw.ezDzCv6;
        a9wpCYS.tGbU5au(904511636);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(auZolZg1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(sWbTeui) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(ogqEwm) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(uCCmvy) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 16384 : 8192;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 9363) != 9362)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) != 0 && !a9wpCYS.YjE2wtb2()) {
                a9wpCYS.VIhQS3();
            }
            a9wpCYS.qLct9R1Ik();
            hUwKQA0KD f6rOkeW2 = Jw7CVvN.f6rOkeW(TimelineKeyframeEngine.ezDzCv6, 7, false);
            long j = auZolZg1.f6rOkeW;
            boolean UgSSdblux = a9wpCYS.UgSSdblux(j);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (UgSSdblux || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new R9hGpsRM(j, FLGa5.ezDzCv6(j, 0.4f));
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_gFtJR2g0.ul9uLJUM(new UI_l8wZe[]{frhJOs.f6rOkeW.f6rOkeW(auZolZg1), f6rOkeW.f6rOkeW(sWbTeui), MediaCodec_iPX7E8r.f6rOkeW.f6rOkeW(f6rOkeW2), dFlWMLlNw.f6rOkeW.f6rOkeW(ogqEwm), pThg53.f6rOkeW.f6rOkeW((R9hGpsRM) NypfFTf), YRG76mwM.f6rOkeW.f6rOkeW(uCCmvy)}, EffectDef_ahYTF0COw.ABtCvv(-1750539308, new PoseTrack_hMEUaPL4p(i3, uCCmvy), a9wpCYS), a9wpCYS, 56);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new my2ujXwbl(auZolZg1, sWbTeui, ogqEwm, uCCmvy, i, 11);
        }
    }

    public static final void whjgU(AuZolZg1 auZolZg1, OgqEwm ogqEwm, UCCmvy uCCmvy, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        OgqEwm ogqEwm2;
        int i3;
        PoseTrack_I5TUgJER i5TUgJER = EffectDef_dw.ezDzCv6;
        a9wpCYS.tGbU5au(-449719819);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.HFMOOd6dn(auZolZg1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.HFMOOd6dn(uCCmvy) ? 256 : Token.CATCH;
        }
        if ((i & 3072) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 2048 : 1024;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & 1171) != 1170)) {
            a9wpCYS.nRQYckxJL();
            if ((i & 1) == 0 || a9wpCYS.YjE2wtb2()) {
                int i4 = i2 & (-113);
                ogqEwm2 = (OgqEwm) a9wpCYS.QVd7WzeM(dFlWMLlNw.f6rOkeW);
                i3 = i4;
            } else {
                a9wpCYS.VIhQS3();
                i3 = i2 & (-113);
                ogqEwm2 = ogqEwm;
            }
            a9wpCYS.qLct9R1Ik();
            int i5 = i3 & 14;
            int i6 = i3 << 3;
            f6rOkeW(auZolZg1, (SWbTeui) a9wpCYS.QVd7WzeM(f6rOkeW), ogqEwm2, uCCmvy, a9wpCYS, (i6 & 57344) | i5 | (i6 & 7168));
        } else {
            a9wpCYS.VIhQS3();
            ogqEwm2 = ogqEwm;
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(auZolZg1, ogqEwm2, uCCmvy, i, 16);
        }
    }
}
