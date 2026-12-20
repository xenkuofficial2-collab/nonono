package defpackage;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mozilla.javascript.ast.AstNode;

/* loaded from: classes.dex */
public final class pLeqNID implements Comparator {
    public final /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public pLeqNID(Comparator comparator) {
        this.ADIKda = 18;
        this.AAWjF6fH = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.ADIKda;
        Object obj3 = this.AAWjF6fH;
        switch (i) {
            case 0:
                int compare = ((c4uZ0) obj3).compare(obj, obj2);
                return compare != 0 ? compare : Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(((eyrtJsSw) obj2).ezDzCv6), Integer.valueOf(((eyrtJsSw) obj).ezDzCv6));
            case 1:
                int compare2 = ((DqmGEO) obj3).compare(obj, obj2);
                return compare2 != 0 ? compare2 : Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((l1XHl5bQ) ((DataModel_yluye) obj).ADIKda).ul9uLJUM), Float.valueOf(((l1XHl5bQ) ((DataModel_yluye) obj2).ADIKda).ul9uLJUM));
            case 2:
                int compare3 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare3 != 0 ? compare3 : Timeline_vOY1MgJ.yzolvGg(((l1XHl5bQ) ((DataModel_yluye) obj).ADIKda).f6rOkeW, ((l1XHl5bQ) ((DataModel_yluye) obj2).ADIKda).f6rOkeW);
            case 3:
                int compare4 = ((dNQcGzg) obj3).compare(obj, obj2);
                return compare4 != 0 ? compare4 : Timeline_vOY1MgJ.yzolvGg(Float.valueOf(((H2ruV) ((Map.Entry) obj).getValue()).ezDzCv6), Float.valueOf(((H2ruV) ((Map.Entry) obj2).getValue()).ezDzCv6));
            case 4:
                int compare5 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare5 != 0 ? compare5 : Timeline_vOY1MgJ.yzolvGg((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 5:
                int compare6 = ((DqmGEO) obj3).compare(obj, obj2);
                return compare6 != 0 ? compare6 : Timeline_vOY1MgJ.yzolvGg((Comparable) ((DataModel_ghIqyIBc) obj).QVd7WzeM, (Comparable) ((DataModel_ghIqyIBc) obj2).QVd7WzeM);
            case 6:
                int compare7 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare7 != 0 ? compare7 : Timeline_vOY1MgJ.yzolvGg(((vJ6fcA8) ((DataModel_ghIqyIBc) obj).ADIKda).f6rOkeW, ((vJ6fcA8) ((DataModel_ghIqyIBc) obj2).ADIKda).f6rOkeW);
            case 7:
                List list = (List) obj3;
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(Math.abs(((Number) list.get(((Number) obj2).intValue())).floatValue())), Float.valueOf(Math.abs(((Number) list.get(((Number) obj).intValue())).floatValue())));
            case 8:
                J86R1 j86r1 = (J86R1) obj2;
                Set set = (Set) obj3;
                boolean contains = set.contains(j86r1.f6rOkeW);
                float f = j86r1.HFMOOd6dn;
                if (contains) {
                    f *= 2.0f;
                }
                Float valueOf = Float.valueOf(f);
                J86R1 j86r12 = (J86R1) obj;
                boolean contains2 = set.contains(j86r12.f6rOkeW);
                float f2 = j86r12.HFMOOd6dn;
                if (contains2) {
                    f2 *= 2.0f;
                }
                return Timeline_vOY1MgJ.yzolvGg(valueOf, Float.valueOf(f2));
            case 9:
                int intValue = ((Number) obj).intValue();
                double[] dArr = (double[]) ((Net_bTOPMZH) obj3).QVd7WzeM;
                return Timeline_vOY1MgJ.yzolvGg(Double.valueOf(dArr[intValue]), Double.valueOf(dArr[((Number) obj2).intValue()]));
            case 10:
                int compare8 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare8 != 0 ? compare8 : Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(((Number) obj).intValue()), Integer.valueOf(((Number) obj2).intValue()));
            case 11:
                int compare9 = ((hmdnWs) obj3).compare(obj, obj2);
                return compare9 != 0 ? compare9 : Timeline_vOY1MgJ.yzolvGg((Comparable) ((DataModel_yluye) obj).ADIKda, (Comparable) ((DataModel_yluye) obj2).ADIKda);
            case 12:
                float[] fArr = (float[]) ((HbE13TyMD) obj3).l844Z;
                return Timeline_vOY1MgJ.yzolvGg(Float.valueOf(Math.abs(((Uyu850x6) obj).f6rOkeW(fArr))), Float.valueOf(Math.abs(((Uyu850x6) obj2).f6rOkeW(fArr))));
            case 13:
                int compare10 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare10 != 0 ? compare10 : Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(((Uyu850x6) obj).whjgU), Integer.valueOf(((Uyu850x6) obj2).whjgU));
            case 14:
                int compare11 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare11 != 0 ? compare11 : Timeline_vOY1MgJ.yzolvGg(Float.valueOf(EffectDef_wMIEmhTEE.tGbU5au(((Uyu850x6) obj2).UgSSdblux)), Float.valueOf(EffectDef_wMIEmhTEE.tGbU5au(((Uyu850x6) obj).UgSSdblux)));
            case 15:
                int compare12 = ((hmdnWs) obj3).compare(obj, obj2);
                return compare12 != 0 ? compare12 : Timeline_vOY1MgJ.yzolvGg((String) obj, (String) obj2);
            case 16:
                bsvVvvMf bsvvvvmf = (bsvVvvMf) obj;
                int[] iArr = (int[]) ((Ads_zlwsdO) obj3).VqSO4Lt;
                int[] iArr2 = bsvvvvmf.whjgU;
                WewPgth wewPgth = bsvvvvmf.f6rOkeW.ezDzCv6;
                WewPgth wewPgth2 = WewPgth.yzolvGg;
                Integer valueOf2 = Integer.valueOf(iArr[(wewPgth == wewPgth2 && iArr2.length == 2) ? iArr2[1] : iArr2[0]]);
                bsvVvvMf bsvvvvmf2 = (bsvVvvMf) obj2;
                int[] iArr3 = bsvvvvmf2.whjgU;
                return Timeline_vOY1MgJ.yzolvGg(valueOf2, Integer.valueOf(iArr[(bsvvvvmf2.f6rOkeW.ezDzCv6 == wewPgth2 && iArr3.length == 2) ? iArr3[1] : iArr3[0]]));
            case 17:
                int compare13 = ((pLeqNID) obj3).compare(obj, obj2);
                if (compare13 != 0) {
                    return compare13;
                }
                List list2 = GIicG.rGxYDgGQl;
                return Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(list2.indexOf(((bsvVvvMf) obj).f6rOkeW.ezDzCv6)), Integer.valueOf(list2.indexOf(((bsvVvvMf) obj2).f6rOkeW.ezDzCv6)));
            case 18:
                int compare14 = ((Comparator) obj3).compare(obj, obj2);
                if (compare14 != 0) {
                    return compare14;
                }
                return MKA2OqNGg.vm8bbaTX.compare(((fREUByvd) obj).ezDzCv6, ((fREUByvd) obj2).ezDzCv6);
            case 19:
                int compare15 = ((pLeqNID) obj3).compare(obj, obj2);
                return compare15 != 0 ? compare15 : Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(((fREUByvd) obj).HFMOOd6dn), Integer.valueOf(((fREUByvd) obj2).HFMOOd6dn));
            case 20:
                ba1 ba1Var = (ba1) obj3;
                return Timeline_vOY1MgJ.yzolvGg(Integer.valueOf(ba1Var.ul9uLJUM((AstNode) obj)), Integer.valueOf(ba1Var.ul9uLJUM((AstNode) obj2)));
            default:
                HashMap hashMap = MediaCodec_d52.f6rOkeW;
                c52 c52Var = (c52) obj3;
                return c52Var.wZgCypW(obj2) - c52Var.wZgCypW(obj);
        }
    }

    public /* synthetic */ pLeqNID(int i, Object obj) {
        this.ADIKda = i;
        this.AAWjF6fH = obj;
    }
}
