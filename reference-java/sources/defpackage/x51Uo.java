package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class x51Uo implements dLG4I {
    public final /* synthetic */ GLRender_lntaN AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ NAQmzX ETXmI;
    public final /* synthetic */ V0kqJS QVd7WzeM;

    public /* synthetic */ x51Uo(V0kqJS v0kqJS, GLRender_lntaN lntan, NAQmzX nAQmzX) {
        this.ADIKda = 0;
        this.QVd7WzeM = v0kqJS;
        this.AAWjF6fH = lntan;
        this.ETXmI = nAQmzX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object] */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        wrznDVW wrzndvw;
        Object obj2;
        Object qTFpCLH;
        bwkIqR8KT bwkiqr8kt;
        switch (this.ADIKda) {
            case 0:
                V0kqJS v0kqJS = this.QVd7WzeM;
                GLRender_lntaN lntan = this.AAWjF6fH;
                NAQmzX nAQmzX = this.ETXmI;
                String str = (String) obj;
                str.getClass();
                Iterator it = v0kqJS.ADIKda.iterator();
                while (true) {
                    if (it.hasNext()) {
                        wrzndvw = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) wrzndvw).f6rOkeW, str)) {
                        }
                    } else {
                        wrzndvw = 0;
                    }
                }
                wrznDVW wrzndvw2 = wrzndvw;
                if (wrzndvw2 != null) {
                    return lntan.whjgU(wrzndvw2, v0kqJS.pCMOplmOO, v0kqJS.HFMOOd6dn, nAQmzX, v0kqJS.ADIKda);
                }
                return null;
            case 1:
                GLRender_lntaN lntan2 = this.AAWjF6fH;
                V0kqJS v0kqJS2 = this.QVd7WzeM;
                NAQmzX nAQmzX2 = this.ETXmI;
                String str2 = (String) obj;
                str2.getClass();
                Iterator it2 = v0kqJS2.ADIKda.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj2 = it2.next();
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) obj2).f6rOkeW, str2)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                wrznDVW wrzndvw3 = (wrznDVW) obj2;
                if (wrzndvw3 == null) {
                    return null;
                }
                BR5hKZl9 whjgU = lntan2.ezDzCv6.whjgU(wrzndvw3, v0kqJS2.AAWjF6fH);
                if (!(whjgU instanceof I3SCFW) && !(whjgU instanceof dqe5KkZ)) {
                    return null;
                }
                whjgU.getClass();
                LinkedHashMap linkedHashMap = Gy4MY.f6rOkeW;
                if (linkedHashMap.containsKey(whjgU)) {
                    bwkiqr8kt = (bwkIqR8KT) linkedHashMap.get(whjgU);
                } else {
                    try {
                        qTFpCLH = Gy4MY.f6rOkeW(whjgU);
                    } catch (Throwable th) {
                        qTFpCLH = new DataModel_QTFpCLH(th);
                    }
                    if (qTFpCLH instanceof DataModel_QTFpCLH) {
                        qTFpCLH = null;
                    }
                    bwkiqr8kt = (bwkIqR8KT) qTFpCLH;
                    linkedHashMap.put(whjgU, bwkiqr8kt);
                    while (linkedHashMap.size() > 8) {
                        Iterator it3 = linkedHashMap.keySet().iterator();
                        it3.next();
                        it3.remove();
                    }
                }
                if (bwkiqr8kt == null) {
                    return null;
                }
                m9fuUr m9fuur = (m9fuUr) v0kqJS2.pCMOplmOO.get(str2);
                if (m9fuur == null) {
                    m9fuur = wrzndvw3.l844Z;
                }
                k2Ltq f6rOkeW = wrznDVW.whjgU(wrzndvw3, null, null, null, whjgU, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143).f6rOkeW();
                float[] krCyMP = wrzndvw3.ETXmI ? Graphics_yhKfRoIU.krCyMP(lntan2.ezDzCv6.v1apS(lntan2.ezDzCv6.f6rOkeW), m9fuur, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f) : Graphics_yhKfRoIU.bZnQgG(v0kqJS2.HFMOOd6dn, m9fuur, f6rOkeW.whjgU(), f6rOkeW.f6rOkeW(), TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 1.0f, 1.0f);
                float[] fArr = bwkiqr8kt.f6rOkeW;
                float[] fArr2 = new float[fArr.length];
                int length = fArr.length / 2;
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    float f = fArr[i2];
                    int i3 = i2 + 1;
                    float f2 = fArr[i3];
                    float f3 = (krCyMP[7] * f2) + (krCyMP[3] * f) + krCyMP[15];
                    if (f3 <= 1.0E-6f) {
                        return null;
                    }
                    fArr2[i2] = nAQmzX2.f6rOkeW((((((krCyMP[4] * f2) + (krCyMP[0] * f)) + krCyMP[12]) / f3) * 0.5f) + 0.5f);
                    fArr2[i3] = nAQmzX2.whjgU((((((krCyMP[5] * f2) + (krCyMP[1] * f)) + krCyMP[13]) / f3) * 0.5f) + 0.5f);
                }
                return new GLRender_NOXDWhz(fArr2, bwkiqr8kt.whjgU);
            default:
                GLRender_lntaN lntan3 = this.AAWjF6fH;
                V0kqJS v0kqJS3 = this.QVd7WzeM;
                NAQmzX nAQmzX3 = this.ETXmI;
                String str3 = (String) obj;
                str3.getClass();
                return lntan3.vnhhF08tq(str3, v0kqJS3, nAQmzX3);
        }
    }

    public /* synthetic */ x51Uo(GLRender_lntaN lntan, V0kqJS v0kqJS, NAQmzX nAQmzX, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = lntan;
        this.QVd7WzeM = v0kqJS;
        this.ETXmI = nAQmzX;
    }
}
