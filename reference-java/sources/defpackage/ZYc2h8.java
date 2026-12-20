package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ZYc2h8 extends zKmuFi {
    public static final ZYc2h8 ezDzCv6 = new ZYc2h8("Undefined intrinsics block and it Net_is required", 0);
    public final /* synthetic */ int whjgU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ZYc2h8(String str, int i) {
        super(str);
        this.whjgU = i;
    }

    @Override // defpackage.BrWb7v
    public final KxXy8CJtq ul9uLJUM(FcxfHPJn fcxfHPJn, List list, long j) {
        switch (this.whjgU) {
            case 0:
                int size = list.size();
                LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
                if (size == 0) {
                    return fcxfHPJn.Kw4VCW3(uj7tU9.AAWjF6fH(j), uj7tU9.ADIKda(j), lQieKsISC, UI_dYqxin.wG8XtF);
                }
                if (size == 1) {
                    uOT3x3828 efpUr = ((udNi3OR) list.get(0)).efpUr(j);
                    return fcxfHPJn.Kw4VCW3(WbezOwy.HFMOOd6dn(efpUr.ADIKda, j), WbezOwy.UgSSdblux(efpUr.AAWjF6fH, j), lQieKsISC, new Pun4SFwFZ(efpUr, 5));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    uOT3x3828 efpUr2 = ((udNi3OR) list.get(i3)).efpUr(j);
                    i = Math.max(efpUr2.ADIKda, i);
                    i2 = Math.max(efpUr2.AAWjF6fH, i2);
                    arrayList.add(efpUr2);
                }
                return fcxfHPJn.Kw4VCW3(WbezOwy.HFMOOd6dn(i, j), WbezOwy.UgSSdblux(i2, j), lQieKsISC, new VBpg0(3, arrayList));
            default:
                throw new IllegalStateException("Undefined measure and it Net_is required");
        }
    }
}
