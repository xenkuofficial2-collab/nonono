package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class GEPD1syw implements OeH2scV0n {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GEPD1syw(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        int i = this.ADIKda;
        Object obj = this.AAWjF6fH;
        switch (i) {
            case 0:
                Cetqj1k8j cetqj1k8j = ((lwFBisL) obj).ADIKda;
                return new FLGa5(Timeline_an1.HyZdy(LYqOGN.whjgU.f6rOkeW(TimelineKeyframeEngine.ezDzCv6), cetqj1k8j.f6rOkeW, cetqj1k8j.whjgU));
            case 1:
                ArrayList arrayList = ((CJPjc) obj).f6rOkeW;
                J0ipPBO j0ipPBO = new J0ipPBO(arrayList.size());
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    MLE8Ncm5 mLE8Ncm5 = (MLE8Ncm5) arrayList.get(i2);
                    Object obj2 = mLE8Ncm5.whjgU;
                    int i3 = mLE8Ncm5.f6rOkeW;
                    Object xczx9co = obj2 != null ? new xczX9cO(Integer.valueOf(i3), mLE8Ncm5.whjgU) : Integer.valueOf(i3);
                    int UgSSdblux = j0ipPBO.UgSSdblux(xczx9co);
                    boolean Ads_z = UgSSdblux < 0;
                    Object obj3 = Ads_z ? null : j0ipPBO.ezDzCv6[UgSSdblux];
                    if (obj3 != null) {
                        if (obj3 instanceof V4v3QFHZ) {
                            V4v3QFHZ v4v3QFHZ = (V4v3QFHZ) obj3;
                            v4v3QFHZ.f6rOkeW(mLE8Ncm5);
                            mLE8Ncm5 = v4v3QFHZ;
                        } else {
                            Object[] objArr = FInZ8.f6rOkeW;
                            V4v3QFHZ v4v3QFHZ2 = new V4v3QFHZ(2);
                            v4v3QFHZ2.f6rOkeW(obj3);
                            v4v3QFHZ2.f6rOkeW(mLE8Ncm5);
                            mLE8Ncm5 = v4v3QFHZ2;
                        }
                    }
                    if (Ads_z) {
                        int i4 = ~UgSSdblux;
                        j0ipPBO.whjgU[i4] = xczx9co;
                        j0ipPBO.ezDzCv6[i4] = mLE8Ncm5;
                    } else {
                        j0ipPBO.ezDzCv6[UgSSdblux] = mLE8Ncm5;
                    }
                }
                return new pJCdOy(j0ipPBO);
            default:
                return EffectDef_lr.VqSO4Lt((Context) obj, "ad_quality_data.pb");
        }
    }
}
