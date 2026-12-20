package defpackage;

import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class nyTRVt implements DPe15PS, oj5H9Ng {
    public final Qm9nea AAWjF6fH;
    public final y3WcCjnEh ADIKda;
    public final Kbp5XgXS7 QVd7WzeM;

    public nyTRVt(DPe15PS dPe15PS, Map map, Qm9nea qm9nea) {
        knpFlr2 knpflr2 = new knpFlr2(16, dPe15PS);
        jKCVpB2J jkcvpb2j = fAn67.f6rOkeW;
        this.ADIKda = new y3WcCjnEh(map, knpflr2);
        this.AAWjF6fH = qm9nea;
        Kbp5XgXS7 kbp5XgXS7 = CftwEg.f6rOkeW;
        this.QVd7WzeM = new Kbp5XgXS7();
    }

    @Override // defpackage.DPe15PS
    public final boolean ezDzCv6(Object obj) {
        return this.ADIKda.ezDzCv6(obj);
    }

    @Override // defpackage.DPe15PS
    public final lo4IEC f6rOkeW(OeH2scV0n oeH2scV0n, String str) {
        return this.ADIKda.f6rOkeW(oeH2scV0n, str);
    }

    @Override // defpackage.DPe15PS
    public final Object l844Z(String str) {
        return this.ADIKda.l844Z(str);
    }

    @Override // defpackage.DPe15PS
    public final Map ul9uLJUM() {
        Kbp5XgXS7 kbp5XgXS7 = this.QVd7WzeM;
        Object[] objArr = kbp5XgXS7.whjgU;
        long[] jArr = kbp5XgXS7.f6rOkeW;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            Qm9nea qm9nea = this.AAWjF6fH;
                            if (qm9nea.AAWjF6fH.QVd7WzeM(obj) == null) {
                                qm9nea.ADIKda.remove(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return this.ADIKda.ul9uLJUM();
    }

    @Override // defpackage.oj5H9Ng
    public final void whjgU(Object obj, PoseTrack_I5TUgJER i5TUgJER, PoseTrack_A9wpCYS a9wpCYS, int i) {
        int i2;
        a9wpCYS.tGbU5au(-858296452);
        int i3 = 2;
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
            this.AAWjF6fH.whjgU(obj, i5TUgJER, a9wpCYS, i2 & Token.VAR);
            boolean ADIKda = a9wpCYS.ADIKda(this) | a9wpCYS.ADIKda(obj);
            Object NypfFTf = a9wpCYS.NypfFTf();
            if (ADIKda || NypfFTf == FIgRr.f6rOkeW) {
                NypfFTf = new Graphics_EP5YqZ(this, i3, obj);
                a9wpCYS.IlzY9q(NypfFTf);
            }
            EffectDef_wMIEmhTEE.pCMOplmOO(obj, (dLG4I) NypfFTf, a9wpCYS);
        } else {
            a9wpCYS.VIhQS3();
        }
        d1j8kzvbl v1apS = a9wpCYS.v1apS();
        if (v1apS != null) {
            v1apS.ul9uLJUM = new Graphics_p5pMSR(this, obj, i5TUgJER, i, 15);
        }
    }
}
