package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class mHSJ6xve extends WPeoRG implements eMW3Cfj, iYGErAw52 {
    public LinkedHashMap LjzdkTaiR;

    @Override // defpackage.iYGErAw52
    public final KxXy8CJtq ezDzCv6(FcxfHPJn fcxfHPJn, udNi3OR udni3or, long j) {
        float f = ((zoc2E) GLRender_Nah0nt.u7AVZt5(this, Foxmjk.ezDzCv6)).ADIKda;
        if (f < TimelineKeyframeEngine.ezDzCv6) {
            f = 0.0f;
        }
        uOT3x3828 efpUr = udni3or.efpUr(j);
        boolean Ads_z = this.v1apS && !Float.isNaN(f) && Float.compare(f, TimelineKeyframeEngine.ezDzCv6) > 0;
        int tbvUv = !Float.isNaN(f) ? fcxfHPJn.tbvUv(f) : 0;
        int i = efpUr.ADIKda;
        if (Ads_z) {
            i = Math.max(i, tbvUv);
        }
        int i2 = efpUr.AAWjF6fH;
        if (Ads_z) {
            i2 = Math.max(i2, tbvUv);
        }
        if (Ads_z) {
            LinkedHashMap linkedHashMap = this.LjzdkTaiR;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.LjzdkTaiR = linkedHashMap;
            }
            CmMRVT cmMRVT = Foxmjk.whjgU;
            int round = Math.round((tbvUv - efpUr.ADIKda) / 2.0f);
            if (round < 0) {
                round = 0;
            }
            linkedHashMap.put(cmMRVT, Integer.valueOf(round));
            tJZwnV tjzwnv = Foxmjk.f6rOkeW;
            int round2 = Math.round((tbvUv - efpUr.AAWjF6fH) / 2.0f);
            linkedHashMap.put(tjzwnv, Integer.valueOf(round2 >= 0 ? round2 : 0));
        }
        Map map = this.LjzdkTaiR;
        if (map == null) {
            map = LQieKsISC.ADIKda;
        }
        return fcxfHPJn.Kw4VCW3(i, i2, map, new BGFxbl(i, i2, efpUr));
    }
}
