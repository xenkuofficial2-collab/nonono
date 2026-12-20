package defpackage;

import com.alluka.keyflawx.ui.PanelLayoutPersistence;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class PIA2h9l implements dLG4I {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ PIA2h9l(Object obj, float f, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = f;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        float f = this.AAWjF6fH;
        Object obj2 = this.QVd7WzeM;
        switch (i) {
            case 0:
                Graphics_k9dQ8 k9dq8 = (Graphics_k9dQ8) obj2;
                GH189hEdB gH189hEdB = (GH189hEdB) obj;
                gH189hEdB.getClass();
                GH189hEdB.DeqBrqJkz(gH189hEdB, k9dq8.ul9uLJUM, 0L, (Float.floatToRawIntBits(k9dq8.whjgU) << 32) | (Float.floatToRawIntBits(k9dq8.ezDzCv6) & 4294967295L), k9dq8.l844Z, this.AAWjF6fH, null, 226);
                return rHta768t;
            case 1:
                bqjV57Y bqjv57y = (bqjV57Y) obj2;
                float floatValue = ((Float) obj).floatValue();
                if (f > TimelineKeyframeEngine.ezDzCv6) {
                    float j8bBm6Bc = EffectDef_p54LN8d.j8bBm6Bc(bqjv57y.ul9uLJUM + floatValue, 0.25f * f, f * 0.75f);
                    bqjv57y.ul9uLJUM = j8bBm6Bc;
                    Integer valueOf = Integer.valueOf((int) j8bBm6Bc);
                    bqjv57y.f6rOkeW.setValue(valueOf);
                    PanelLayoutPersistence.savePreviewHeightPx(valueOf.intValue());
                }
                return rHta768t;
            case 2:
                NjgezOm njgezOm = (NjgezOm) obj2;
                ((RIs4oPKOG) obj).getClass();
                return new Lk9JHt1hY((r0.tbvUv(njgezOm.ezDzCv6 - 6.0f) & 4294967295L) | (ModelVideoImportPipeline.JYycKj(TimelineKeyframeEngine.wZgCypW(njgezOm.f6rOkeW, f) - r0.JYycKj(32.0f)) << 32));
            case 3:
                kgYC8Hg kgyc8hg = (kgYC8Hg) obj2;
                p6aM5 p6am5 = (p6aM5) obj;
                if (p6am5 != null) {
                    return p6am5.ezDzCv6(kgyc8hg, f);
                }
                return null;
            case 4:
                CxyMMlU cxyMMlU = (CxyMMlU) obj2;
                qSOxjOR2 qsoxjor2 = (qSOxjOR2) obj;
                qsoxjor2.getClass();
                qsoxjor2.efpUr(cxyMMlU.whjgU * f);
                qsoxjor2.YjE2wtb2(cxyMMlU.ezDzCv6 * f);
                qsoxjor2.wZgCypW(cxyMMlU.ul9uLJUM / 100.0f);
                qsoxjor2.K9OlLG(cxyMMlU.pCMOplmOO / 100.0f);
                qsoxjor2.ETXmI(cxyMMlU.l844Z);
                qsoxjor2.pCMOplmOO(cxyMMlU.UgSSdblux);
                qsoxjor2.ADIKda(cxyMMlU.HFMOOd6dn);
                qsoxjor2.whjgU(EffectDef_p54LN8d.j8bBm6Bc(cxyMMlU.f6rOkeW / 100.0f, TimelineKeyframeEngine.ezDzCv6, 1.0f));
                return rHta768t;
            case 5:
                String str = (String) obj2;
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                if ((ynf4kkn != null ? ynf4kkn.K9OlLG : null) == null) {
                    return wrzndvw;
                }
                List list = MSKXjlT.f6rOkeW;
                return wrznDVW.whjgU(wrzndvw, null, null, null, yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, MSKXjlT.f6rOkeW(ynf4kkn.K9OlLG, str, f), null, null, null, null, null, 2064383), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143);
            default:
                makpzB makpzb = (makpzB) obj2;
                long longValue = ((Long) obj).longValue();
                boolean HFMOOd6dn = makpzb.HFMOOd6dn();
                DataModel_cC6426 cc6426 = makpzb.HFMOOd6dn;
                if (!HFMOOd6dn) {
                    if (cc6426.HFMOOd6dn() == Long.MIN_VALUE) {
                        cc6426.ADIKda(longValue);
                        makpzb.f6rOkeW.f6rOkeW.setValue(Boolean.TRUE);
                    }
                    long HFMOOd6dn2 = longValue - cc6426.HFMOOd6dn();
                    if (f != TimelineKeyframeEngine.ezDzCv6) {
                        HFMOOd6dn2 = ModelVideoImportPipeline.RJNeFuOXC(HFMOOd6dn2 / f);
                    }
                    if (makpzb.whjgU == null) {
                        makpzb.UgSSdblux.ADIKda(HFMOOd6dn2);
                    }
                    makpzb.pCMOplmOO(HFMOOd6dn2, f == TimelineKeyframeEngine.ezDzCv6);
                }
                return rHta768t;
        }
    }
}
