package defpackage;

import java.util.ArrayList;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class nhC0oikW implements dLG4I {
    public final /* synthetic */ uheUD AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ nhC0oikW(uheUD uheud, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = uheud;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        EXaioM eXaioM;
        int i = this.ADIKda;
        uheUD uheud = this.AAWjF6fH;
        switch (i) {
            case 0:
                return Float.valueOf(uheud.ul9uLJUM[((Integer) obj).intValue()]);
            case 1:
                return Float.valueOf(uheud.l844Z[((Integer) obj).intValue()]);
            case 2:
                l7wYZH l7wyzh = (l7wYZH) obj;
                EXaioM eXaioM2 = l7wyzh.pCMOplmOO;
                EXaioM eXaioM3 = eXaioM2 == null ? new EXaioM(null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 63) : eXaioM2;
                ArrayList Iae6nVod2 = BVWVeKmIb.Iae6nVod2(eXaioM3.f6rOkeW, uheud);
                Long ezDzCv6 = eXaioM3.ezDzCv6();
                return l7wYZH.f6rOkeW(l7wyzh, null, null, null, null, null, false, null, EXaioM.whjgU(eXaioM3, Iae6nVod2, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Long.valueOf(ezDzCv6 != null ? ezDzCv6.longValue() : uheud.f6rOkeW), null, 46), Token.WITH);
            default:
                l7wYZH l7wyzh2 = (l7wYZH) obj;
                EXaioM eXaioM4 = l7wyzh2.pCMOplmOO;
                if (eXaioM4 != null) {
                    uheud.getClass();
                    ArrayList Dvw0y = BVWVeKmIb.Dvw0y(eXaioM4.f6rOkeW);
                    Dvw0y.remove(uheud);
                    if (Dvw0y.isEmpty()) {
                        eXaioM = EXaioM.whjgU(eXaioM4, Dvw0y, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 12);
                    } else {
                        EXaioM whjgU = EXaioM.whjgU(eXaioM4, Dvw0y, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, 62);
                        Long ezDzCv62 = whjgU.ezDzCv6();
                        eXaioM = !EffectDef_kpF3wsvz.efpUr(ezDzCv62, eXaioM4.ezDzCv6()) ? EXaioM.whjgU(whjgU, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, ezDzCv62, null, 15) : whjgU;
                    }
                } else {
                    eXaioM = null;
                }
                return l7wYZH.f6rOkeW(l7wyzh2, null, null, null, null, null, false, null, eXaioM, Token.WITH);
        }
    }
}
