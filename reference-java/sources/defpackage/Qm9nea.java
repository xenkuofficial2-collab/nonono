package defpackage;

import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Qm9nea implements oj5H9Ng {
    public static final WorkMgr_kKz4q yzolvGg = new WorkMgr_kKz4q(new zYXev9(5), 11, new kyv9TVr(27));
    public final J0ipPBO AAWjF6fH;
    public final Map ADIKda;
    public final PoseTrack_XWtVkYo ETXmI;
    public DPe15PS QVd7WzeM;

    public Qm9nea(Map map) {
        this.ADIKda = map;
        long[] jArr = aJJ4oDESN.f6rOkeW;
        this.AAWjF6fH = new J0ipPBO();
        this.ETXmI = new PoseTrack_XWtVkYo(20, this);
    }

    @Override // defpackage.oj5H9Ng
    public final void whjgU(Object obj, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(533563200);
        if ((i & 6) == 0) {
            i2 = (a9wpCYS.ADIKda(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= a9wpCYS.ADIKda(i5TUgJER) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= a9wpCYS.ADIKda(this) ? 256 : Token.CATCH;
        }
        if (a9wpCYS.EdgpIq(i2 & 1, (i2 & Token.DOTDOT) != 146)) {
            a9wpCYS.M2b6zB(obj);
            Object NypfFTf = a9wpCYS.NypfFTf();
            ss1 ss1Var = FIgRr.f6rOkeW;
            if (NypfFTf == ss1Var) {
                PoseTrack_XWtVkYo xWtVkYo = this.ETXmI;
                if (!((Boolean) xWtVkYo.invoke(obj)).booleanValue()) {
                    Analytics_BvM6dqV.UgSSdblux(obj, " Net_is not supported. On Android you can only use types which can be stored inside the Bundle.", "Type Ads_of the key ");
                    return;
                }
                Map map = (Map) this.ADIKda.get(obj);
                jKCVpB2J jkcvpb2j = fAn67.f6rOkeW;
                GGOyJa gGOyJa = new GGOyJa(new y3WcCjnEh(map, xWtVkYo));
                a9wpCYS.IlzY9q(gGOyJa);
                NypfFTf = gGOyJa;
            }
            GGOyJa gGOyJa2 = (GGOyJa) NypfFTf;
            EffectDef_gFtJR2g0.ul9uLJUM(new UI_l8wZe[]{fAn67.f6rOkeW.f6rOkeW(gGOyJa2), PoseTrack_mbvbSS.f6rOkeW.f6rOkeW(gGOyJa2)}, i5TUgJER, a9wpCYS, (i2 & Token.DOT) | 8);
            boolean ADIKda = a9wpCYS.ADIKda(this) | a9wpCYS.ADIKda(obj) | a9wpCYS.ADIKda(gGOyJa2);
            Object NypfFTf2 = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf2 == ss1Var) {
                NypfFTf2 = new XtY40Oh6S(3, this, obj, gGOyJa2);
                a9wpCYS.IlzY9q(NypfFTf2);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(RHta768t.f6rOkeW, (dLG4I) NypfFTf2, a9wpCYS);
            if (a9wpCYS.u7AVZt5 && a9wpCYS.lfEweIeJ.ADIKda == a9wpCYS.nccOKIk2y) {
                a9wpCYS.nccOKIk2y = -1;
                a9wpCYS.u7AVZt5 = false;
            }
            a9wpCYS.VqSO4Lt(false);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(this, obj, i5TUgJER, i, 19);
        }
    }
}
