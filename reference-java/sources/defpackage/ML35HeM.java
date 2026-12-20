package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class ML35HeM implements HZG6iE9 {
    public final /* synthetic */ NVU1I76T AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DataModel_ku1nCC8J ETXmI;
    public final /* synthetic */ N1fObMQ K9OlLG;
    public final /* synthetic */ r6tv99dhV LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ t5tKsKVF0 VqSO4Lt;
    public final /* synthetic */ Timeline_DK9QFO wZgCypW;
    public final /* synthetic */ BiWD0 yzolvGg;

    public /* synthetic */ ML35HeM(NVU1I76T nvu1i76t, long j, DataModel_ku1nCC8J ku1ncc8j, BiWD0 biWD0, r6tv99dhV r6tv99dhv, Timeline_DK9QFO dk9qfo, N1fObMQ n1fObMQ, t5tKsKVF0 t5tkskvf0, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = nvu1i76t;
        this.QVd7WzeM = j;
        this.ETXmI = ku1ncc8j;
        this.yzolvGg = biWD0;
        this.LyrUgTu = r6tv99dhv;
        this.wZgCypW = dk9qfo;
        this.K9OlLG = n1fObMQ;
        this.VqSO4Lt = t5tkskvf0;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        PiPCnBQ piPCnBQ;
        PiPCnBQ piPCnBQ2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        switch (i) {
            case 0:
                String str = (String) obj;
                Map map = (Map) obj2;
                str.getClass();
                map.getClass();
                ArrayList arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    R2Q1MD r2q1md = (R2Q1MD) entry.getKey();
                    float floatValue = ((Number) entry.getValue()).floatValue();
                    r2q1md.getClass();
                    int ordinal = r2q1md.ordinal();
                    if (ordinal == 0) {
                        piPCnBQ = PiPCnBQ.POSITION_X;
                    } else if (ordinal == 1) {
                        piPCnBQ = PiPCnBQ.POSITION_Y;
                    } else if (ordinal != 2) {
                        Analytics_hLre3N.ADIKda();
                        break;
                    } else {
                        piPCnBQ = PiPCnBQ.POSITION_Z;
                    }
                    arrayList.add(new DataModel_yluye(piPCnBQ, Float.valueOf(floatValue)));
                }
                DataModel_yluye[] yluyeVarArr = (DataModel_yluye[]) arrayList.toArray(new DataModel_yluye[0]);
                Timeline_G5BExk.mTwSo6MX3(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, str, (DataModel_yluye[]) Arrays.copyOf(yluyeVarArr, yluyeVarArr.length));
                break;
            default:
                String str2 = (String) obj;
                Map map2 = (Map) obj2;
                str2.getClass();
                map2.getClass();
                ArrayList arrayList2 = new ArrayList(map2.size());
                for (Map.Entry entry2 : map2.entrySet()) {
                    R2Q1MD r2q1md2 = (R2Q1MD) entry2.getKey();
                    float floatValue2 = ((Number) entry2.getValue()).floatValue();
                    r2q1md2.getClass();
                    int ordinal2 = r2q1md2.ordinal();
                    if (ordinal2 == 0) {
                        piPCnBQ2 = PiPCnBQ.ROTATION_X;
                    } else if (ordinal2 == 1) {
                        piPCnBQ2 = PiPCnBQ.ROTATION_Y;
                    } else if (ordinal2 != 2) {
                        Analytics_hLre3N.ADIKda();
                        break;
                    } else {
                        piPCnBQ2 = PiPCnBQ.ROTATION;
                    }
                    arrayList2.add(new DataModel_yluye(piPCnBQ2, Float.valueOf(floatValue2)));
                }
                DataModel_yluye[] yluyeVarArr2 = (DataModel_yluye[]) arrayList2.toArray(new DataModel_yluye[0]);
                Timeline_G5BExk.mTwSo6MX3(this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, str2, (DataModel_yluye[]) Arrays.copyOf(yluyeVarArr2, yluyeVarArr2.length));
                break;
        }
        return rHta768t;
    }
}
