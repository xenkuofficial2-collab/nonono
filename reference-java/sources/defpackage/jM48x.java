package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class jM48x implements HZG6iE9 {
    public final /* synthetic */ bfH7b6 AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ jM48x(bfH7b6 bfh7b6, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = bfh7b6;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        boolean Ads_z;
        int i;
        int i2 = this.ADIKda;
        bfH7b6 bfh7b6 = this.AAWjF6fH;
        switch (i2) {
            case 0:
                String str = (String) obj;
                List list = (List) obj2;
                str.getClass();
                list.getClass();
                bfh7b6.whjgU.ETXmI.UgSSdblux(bfh7b6.f6rOkeW, str, list);
                return RHta768t.f6rOkeW;
            default:
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                pWy55fb pwy55fb = bfh7b6.ETXmI;
                if (pwy55fb != null) {
                    int i3 = (int) ((floatValue - pwy55fb.ul9uLJUM) / pwy55fb.UgSSdblux);
                    int i4 = (int) ((floatValue2 - pwy55fb.l844Z) / pwy55fb.HFMOOd6dn);
                    if (i3 < 0 || i4 < 0 || i3 >= (i = pwy55fb.f6rOkeW) || i4 >= pwy55fb.whjgU || (pwy55fb.ezDzCv6[(i4 * i) + i3] & 255) < 8) {
                        Ads_z = false;
                        return Boolean.valueOf(Ads_z);
                    }
                }
                Ads_z = true;
                return Boolean.valueOf(Ads_z);
        }
    }
}
