package defpackage;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class l39ktRBn extends IkXwYNXjC {
    public static final Map ETXmI;
    public final SHmmHsEMm QVd7WzeM;

    static {
        EnumMap enumMap = new EnumMap(SHmmHsEMm.class);
        for (SHmmHsEMm sHmmHsEMm : SHmmHsEMm.values()) {
            l39ktRBn[] l39ktrbnArr = new l39ktRBn[10];
            for (int i = 0; i < 10; i++) {
                l39ktrbnArr[i] = new l39ktRBn(i, sHmmHsEMm, DstDaMV.l844Z);
            }
            enumMap.put((EnumMap) sHmmHsEMm, (SHmmHsEMm) l39ktrbnArr);
        }
        ETXmI = Collections.unmodifiableMap(enumMap);
    }

    public l39ktRBn(int i, SHmmHsEMm sHmmHsEMm, DstDaMV dstDaMV) {
        super(dstDaMV, i);
        EffectDef_merbN6e.O6GpiiET(sHmmHsEMm, "format char");
        this.QVd7WzeM = sHmmHsEMm;
        if (dstDaMV.whjgU()) {
            return;
        }
        char c = sHmmHsEMm.ADIKda;
        c = dstDaMV.ul9uLJUM() ? (char) (c & 65503) : c;
        StringBuilder sb = new StringBuilder("%");
        dstDaMV.f6rOkeW(sb);
        sb.append(c);
    }

    @Override // defpackage.IkXwYNXjC
    public final void f6rOkeW(GLRender_hcmnrU0q hcmnru0q, Object obj) {
        hcmnru0q.l844Z(obj, this.QVd7WzeM, (DstDaMV) this.AAWjF6fH);
    }
}
