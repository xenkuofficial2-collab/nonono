package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class c3EoZ0Pg implements vcdmTr {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ c3EoZ0Pg(Object obj, int i, Object obj2) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
    }

    @Override // defpackage.vcdmTr
    public final Object l844Z(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj5 = this.QVd7WzeM;
        Object obj6 = this.AAWjF6fH;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                Timeline_G5BExk.v1apS((DataModel_ku1nCC8J) obj6, (BiWD0) obj5, str, ((Long) obj2).longValue(), ((Long) obj3).longValue(), (List) obj4);
                break;
            default:
                float floatValue = ((Float) obj).floatValue();
                float floatValue2 = ((Float) obj2).floatValue();
                float floatValue3 = ((Float) obj3).floatValue();
                float floatValue4 = ((Float) obj4).floatValue();
                String str2 = ((wrznDVW) obj5).f6rOkeW;
                str2.getClass();
                ((AdiWBdA) obj6).ezDzCv6(str2, false, new IOJ7PQW(floatValue, floatValue3, floatValue2, floatValue4, 1));
                break;
        }
        return rHta768t;
    }
}
