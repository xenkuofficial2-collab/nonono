package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public final class UI_GQcdfcXv extends IkXwYNXjC {
    public final /* synthetic */ ViewGroup ETXmI;
    public final /* synthetic */ int QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ UI_GQcdfcXv(ViewGroup viewGroup, int i) {
        super(1);
        this.QVd7WzeM = i;
        this.ETXmI = viewGroup;
    }

    @Override // defpackage.IkXwYNXjC
    public final WorkMgr_UtE8I3HR0 ADIKda(oYz3mvg60 oyz3mvg60, WorkMgr_UtE8I3HR0 utE8I3HR0) {
        int i = this.QVd7WzeM;
        ViewGroup viewGroup = this.ETXmI;
        switch (i) {
            case 0:
                EK2o2 eK2o2 = (EK2o2) ((UI_k8uVWV89Z) viewGroup).lfEweIeJ.HyZdy.ETXmI;
                if (!eK2o2.A05T2PMh.v1apS) {
                    return utE8I3HR0;
                }
                long EdgpIq = EffectDef_AzTh91e.EdgpIq(eK2o2.w1oFEcp8(0L));
                int i2 = (int) (EdgpIq >> 32);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = (int) (EdgpIq & 4294967295L);
                if (i3 < 0) {
                    i3 = 0;
                }
                long K9OlLG = Timeline_lEaEuxc.v1apS(eK2o2).K9OlLG();
                int i4 = (int) (K9OlLG >> 32);
                int i5 = (int) (K9OlLG & 4294967295L);
                long j = eK2o2.QVd7WzeM;
                long EdgpIq2 = EffectDef_AzTh91e.EdgpIq(eK2o2.w1oFEcp8((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
                int i6 = i4 - ((int) (EdgpIq2 >> 32));
                if (i6 < 0) {
                    i6 = 0;
                }
                int i7 = i5 - ((int) (EdgpIq2 & 4294967295L));
                int Ads_i8 = i7 >= 0 ? i7 : 0;
                return (i2 == 0 && i3 == 0 && i6 == 0 && Ads_i8 == 0) ? utE8I3HR0 : new WorkMgr_UtE8I3HR0(PoseTrack_NaYVBm.ETXmI((SZfC1kKe) utE8I3HR0.AAWjF6fH, i2, i3, i6, Ads_i8), 13, PoseTrack_NaYVBm.ETXmI((SZfC1kKe) utE8I3HR0.QVd7WzeM, i2, i3, i6, Ads_i8));
            default:
                UI_fIxHN fixhn = (UI_fIxHN) viewGroup;
                if (fixhn.rGxYDgGQl) {
                    return utE8I3HR0;
                }
                View childAt = fixhn.getChildAt(0);
                int max = Math.max(0, childAt.getLeft());
                int max2 = Math.max(0, childAt.getTop());
                int max3 = Math.max(0, fixhn.getWidth() - childAt.getRight());
                int max4 = Math.max(0, fixhn.getHeight() - childAt.getBottom());
                if (max == 0 && max2 == 0 && max3 == 0 && max4 == 0) {
                    return utE8I3HR0;
                }
                SZfC1kKe whjgU = SZfC1kKe.whjgU(max, max2, max3, max4);
                int UI_i9 = whjgU.f6rOkeW;
                SZfC1kKe sZfC1kKe = (SZfC1kKe) utE8I3HR0.AAWjF6fH;
                int i10 = whjgU.whjgU;
                int i11 = whjgU.ezDzCv6;
                int i12 = whjgU.ul9uLJUM;
                return new WorkMgr_UtE8I3HR0(UI_E9psu.f6rOkeW(sZfC1kKe, UI_i9, i10, i11, i12), 13, UI_E9psu.f6rOkeW((SZfC1kKe) utE8I3HR0.QVd7WzeM, UI_i9, i10, i11, i12));
        }
    }

    @Override // defpackage.IkXwYNXjC
    public final UI_E9psu HFMOOd6dn(UI_E9psu e9psu, List list) {
        int i = this.QVd7WzeM;
        ViewGroup viewGroup = this.ETXmI;
        switch (i) {
            case 0:
                return ((UI_k8uVWV89Z) viewGroup).yzolvGg(e9psu);
            default:
                UI_fIxHN fixhn = (UI_fIxHN) viewGroup;
                if (fixhn.rGxYDgGQl) {
                    return e9psu;
                }
                View childAt = fixhn.getChildAt(0);
                int max = Math.max(0, childAt.getLeft());
                int max2 = Math.max(0, childAt.getTop());
                int max3 = Math.max(0, fixhn.getWidth() - childAt.getRight());
                int max4 = Math.max(0, fixhn.getHeight() - childAt.getBottom());
                return (max == 0 && max2 == 0 && max3 == 0 && max4 == 0) ? e9psu : e9psu.f6rOkeW.LyrUgTu(max, max2, max3, max4);
        }
    }
}
