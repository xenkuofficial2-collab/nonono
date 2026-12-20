package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_eDFK1 extends igZqu implements OeH2scV0n {
    public final /* synthetic */ bcOBOeMNL LjzdkTaiR;
    public final /* synthetic */ bcOBOeMNL O6GpiiET;
    public final /* synthetic */ Ary37 VqSO4Lt;
    public final /* synthetic */ bcOBOeMNL kYyJL6z;
    public final /* synthetic */ AQxJ86p36 qLct9R1Ik;
    public final /* synthetic */ ljNPIuUHy rGxYDgGQl;
    public final /* synthetic */ clnTCv2M rj2oTU;
    public final /* synthetic */ bcOBOeMNL v1apS;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_eDFK1(Ary37 ary37, AQxJ86p36 aQxJ86p36, clnTCv2M clntcv2m, ljNPIuUHy ljnpiuuhy, bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, bcOBOeMNL bcoboemnl3, bcOBOeMNL bcoboemnl4) {
        super(0, EffectDef_VVuLd.class, "addCollider", "Edit3DPhysicsPane$addCollider(Lcom/angkin/keyflow/model3d/ModelBone;Lcom/angkin/keyflow/model3d/ModelRig;Lcom/angkin/keyflow/i18n/Strings;Lcom/angkin/keyflow/ui/screens/editor/edit3d/Edit3DPhysicsUi;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/State;)V", 0);
        this.VqSO4Lt = ary37;
        this.qLct9R1Ik = aQxJ86p36;
        this.rj2oTU = clntcv2m;
        this.rGxYDgGQl = ljnpiuuhy;
        this.O6GpiiET = bcoboemnl;
        this.v1apS = bcoboemnl2;
        this.LjzdkTaiR = bcoboemnl3;
        this.kYyJL6z = bcoboemnl4;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Ary37 ary37 = this.VqSO4Lt;
        if (ary37 != null) {
            Model3D_eCfmV ecfmv = (Model3D_eCfmV) this.O6GpiiET.getValue();
            String str = ary37.f6rOkeW;
            Map map = (Map) this.v1apS.getValue();
            AQxJ86p36 aQxJ86p36 = this.qLct9R1Ik;
            aQxJ86p36.getClass();
            str.getClass();
            map.getClass();
            H2ruV h2ruV = (H2ruV) map.get(str);
            float f = 8.0f;
            if (h2ruV != null) {
                ArrayList f6rOkeW = aQxJ86p36.f6rOkeW(str);
                ArrayList arrayList = new ArrayList();
                int size = f6rOkeW.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = f6rOkeW.get(i2);
                    i2++;
                    H2ruV h2ruV2 = (H2ruV) map.get(((Ary37) obj).f6rOkeW);
                    if (h2ruV2 != null) {
                        arrayList.add(h2ruV2);
                    }
                }
                ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(arrayList, 10));
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    H2ruV ezDzCv6 = ((H2ruV) obj2).ezDzCv6(h2ruV);
                    float f2 = ezDzCv6.f6rOkeW;
                    float f3 = ezDzCv6.whjgU;
                    float f4 = ezDzCv6.ezDzCv6;
                    float f5 = f4 * f4;
                    arrayList2.add(Float.valueOf((float) Math.sqrt(f5 + (f3 * f3) + (f2 * f2))));
                }
                ArrayList arrayList3 = new ArrayList();
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    float floatValue = ((Number) obj3).floatValue();
                    if (Math.abs(floatValue) <= Float.MAX_VALUE && floatValue > 0.001f) {
                        arrayList3.add(obj3);
                    }
                }
                Float ofb4fG = BVWVeKmIb.ofb4fG(arrayList3);
                if (ofb4fG != null) {
                    f = EffectDef_p54LN8d.j8bBm6Bc(ofb4fG.floatValue() * 0.5f, 1.0f, 20000.0f);
                }
            }
            DataModel_yluye whjgU = ecfmv.whjgU(f, new H2ruV(TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6), null, str);
            Model3D_eCfmV ecfmv2 = (Model3D_eCfmV) whjgU.ADIKda;
            String str2 = (String) whjgU.AAWjF6fH;
            int length = str2.length();
            bcOBOeMNL bcoboemnl = this.LjzdkTaiR;
            if (length == 0) {
                bcoboemnl.setValue(this.rj2oTU.cco5qw4bl());
            } else {
                bcoboemnl.setValue(null);
                ((dLG4I) this.kYyJL6z.getValue()).invoke(ecfmv2);
                this.rGxYDgGQl.UgSSdblux.setValue(str2);
            }
        }
        return RHta768t.f6rOkeW;
    }
}
