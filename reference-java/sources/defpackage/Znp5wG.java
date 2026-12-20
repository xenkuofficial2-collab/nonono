package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class Znp5wG extends ml5g8EE implements HZG6iE9 {
    public Map AAWjF6fH;
    public j3Y7HY ADIKda;
    public Map ETXmI;
    public int K9OlLG;
    public int LyrUgTu;
    public Iterator QVd7WzeM;
    public int VqSO4Lt;
    public /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ j3Y7HY rGxYDgGQl;
    public final /* synthetic */ Map rj2oTU;
    public int wZgCypW;
    public Object yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Znp5wG(Map map, j3Y7HY j3y7hy, Skjdi skjdi) {
        super(2, skjdi);
        this.rj2oTU = map;
        this.rGxYDgGQl = j3y7hy;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        Znp5wG znp5wG = new Znp5wG(this.rj2oTU, this.rGxYDgGQl, skjdi);
        znp5wG.qLct9R1Ik = obj;
        return znp5wG;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((Znp5wG) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x007f -> B:7:0x0080). Please report as a decompilation issue!!! */
    @Override // defpackage.NiMjmtpSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Map linkedHashMap;
        Iterator it;
        int i2;
        j3Y7HY j3y7hy;
        int i3;
        Object qTFpCLH;
        umLoksz umloksz = (umLoksz) this.qLct9R1Ik;
        int i4 = this.VqSO4Lt;
        if (i4 == 0) {
            UI_s6jImW7A.rGxYDgGQl(obj);
            Map map = this.rj2oTU;
            i = 0;
            linkedHashMap = new LinkedHashMap(P70L5.ABtCvv(map.size()));
            it = map.entrySet().iterator();
            i2 = 0;
            j3y7hy = this.rGxYDgGQl;
            i3 = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i4 != 1) {
                Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.K9OlLG;
            i = this.wZgCypW;
            i3 = this.LyrUgTu;
            Object obj2 = this.yzolvGg;
            linkedHashMap = this.ETXmI;
            it = this.QVd7WzeM;
            Map map2 = this.AAWjF6fH;
            j3y7hy = this.ADIKda;
            try {
                UI_s6jImW7A.rGxYDgGQl(obj);
            } catch (Throwable th) {
                qTFpCLH = new DataModel_QTFpCLH(th);
            }
            qTFpCLH = (List) obj;
            if (qTFpCLH instanceof DataModel_QTFpCLH) {
                qTFpCLH = null;
            }
            Collection collection = (List) qTFpCLH;
            if (collection == null) {
                collection = iSrlW8ZYG.ADIKda;
            }
            linkedHashMap.put(obj2, collection);
            linkedHashMap = map2;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                obj2 = entry.getKey();
                PoseTrack_gUo9vfan guo9vfan = (PoseTrack_gUo9vfan) entry.getValue();
                try {
                } catch (Throwable th2) {
                    map2 = linkedHashMap;
                    qTFpCLH = new DataModel_QTFpCLH(th2);
                }
                this.qLct9R1Ik = umloksz;
                this.ADIKda = j3y7hy;
                this.AAWjF6fH = linkedHashMap;
                this.QVd7WzeM = it;
                this.ETXmI = linkedHashMap;
                this.yzolvGg = obj2;
                this.LyrUgTu = i3;
                this.wZgCypW = i;
                this.K9OlLG = i2;
                this.VqSO4Lt = 1;
                obj = j3y7hy.l844Z(guo9vfan, this);
                cHVQD chvqd = cHVQD.ADIKda;
                if (obj == chvqd) {
                    return chvqd;
                }
                map2 = linkedHashMap;
                qTFpCLH = (List) obj;
                if (qTFpCLH instanceof DataModel_QTFpCLH) {
                }
                Collection collection2 = (List) qTFpCLH;
                if (collection2 == null) {
                }
                linkedHashMap.put(obj2, collection2);
                linkedHashMap = map2;
                if (it.hasNext()) {
                    return linkedHashMap;
                }
            }
        }
    }
}
