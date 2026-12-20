package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class jDzuuz extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Model3D_eCfmV AAWjF6fH;
    public final /* synthetic */ PoseTrack_gUo9vfan ADIKda;
    public final /* synthetic */ UI_un0 ETXmI;
    public final /* synthetic */ VyuNBw K9OlLG;
    public final /* synthetic */ List LyrUgTu;
    public final /* synthetic */ long QVd7WzeM;
    public final /* synthetic */ Model3D_eCfmV VqSO4Lt;
    public final /* synthetic */ dLG4I qLct9R1Ik;
    public final /* synthetic */ ArrayList wZgCypW;
    public final /* synthetic */ Timeline_DK9QFO yzolvGg;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public jDzuuz(PoseTrack_gUo9vfan guo9vfan, Model3D_eCfmV ecfmv, long j, UI_un0 un0Var, Timeline_DK9QFO dk9qfo, List list, ArrayList arrayList, VyuNBw vyuNBw, Model3D_eCfmV ecfmv2, dLG4I dlg4i, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = guo9vfan;
        this.AAWjF6fH = ecfmv;
        this.QVd7WzeM = j;
        this.ETXmI = un0Var;
        this.yzolvGg = dk9qfo;
        this.LyrUgTu = list;
        this.wZgCypW = arrayList;
        this.K9OlLG = vyuNBw;
        this.VqSO4Lt = ecfmv2;
        this.qLct9R1Ik = dlg4i;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new jDzuuz(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, this.ETXmI, this.yzolvGg, this.LyrUgTu, this.wZgCypW, this.K9OlLG, this.VqSO4Lt, this.qLct9R1Ik, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((jDzuuz) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Model3D_eCfmV ecfmv = this.VqSO4Lt;
        UI_s6jImW7A.rGxYDgGQl(obj);
        URTwCe9Pt context = getContext();
        List list = Timeline_sKUXmH8.f6rOkeW;
        PoseTrack_gUo9vfan guo9vfan = this.ADIKda;
        Model3D_eCfmV ecfmv2 = this.AAWjF6fH;
        String str = ecfmv2.whjgU;
        long j = this.QVd7WzeM;
        UI_un0 un0Var = this.ETXmI;
        int AAWjF6fH = Timeline_sKUXmH8.AAWjF6fH(guo9vfan, str, j, un0Var, this.yzolvGg);
        qMoPpP qmoppp = new qMoPpP(guo9vfan, ecfmv2, un0Var, this.yzolvGg, this.QVd7WzeM, 0);
        HashMap hashMap = new HashMap();
        List list2 = this.LyrUgTu;
        ArrayList arrayList = this.wZgCypW;
        int ABtCvv = P70L5.ABtCvv(vughN.nRQYckxJL(list2, 10));
        if (ABtCvv < 16) {
            ABtCvv = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(ABtCvv);
        for (Object obj2 : list2) {
            linkedHashMap.put(obj2, new ArrayList(arrayList.size()));
        }
        Iterator it = arrayList.iterator();
        boolean Ads_z = false;
        int i = 0;
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            EffectDef_gFtJR2g0.DeqBrqJkz(context);
            List list3 = Timeline_sKUXmH8.f6rOkeW;
            URTwCe9Pt uRTwCe9Pt = context;
            qMoPpP qmoppp2 = qmoppp;
            int i2 = i + 1;
            DataModel_yluye yzolvGg = Timeline_sKUXmH8.yzolvGg((PoseTrack_gUo9vfan) qmoppp.invoke(new Long(longValue)), ecfmv2.whjgU, longValue, this.QVd7WzeM, AAWjF6fH, qmoppp2, this.K9OlLG, true, Long.MAX_VALUE);
            if (yzolvGg == null) {
                return null;
            }
            Map map = (Map) yzolvGg.ADIKda;
            if (!((Boolean) yzolvGg.AAWjF6fH).booleanValue()) {
                return null;
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                str2.getClass();
                ArrayList arrayList2 = new ArrayList(3);
                List list4 = list2;
                int i3 = 0;
                for (int i4 = 3; i3 < i4; i4 = 3) {
                    arrayList2.add(EffectDef_ts0.WfEYtijf(str2, "xyz".charAt(i3)));
                    i3++;
                }
                List list5 = Model3D_mH4x0fxI.f6rOkeW;
                LinkedHashMap linkedHashMap2 = linkedHashMap;
                Iterator it3 = it2;
                ArrayList arrayList3 = arrayList;
                int i5 = i2;
                H2ruV h2ruV = new H2ruV(Model3D_mH4x0fxI.pCMOplmOO(un0Var, ecfmv2.whjgU, ecfmv.tGbU5au((String) arrayList2.get(0)), longValue, this.yzolvGg), Model3D_mH4x0fxI.pCMOplmOO(un0Var, ecfmv2.whjgU, ecfmv.tGbU5au((String) arrayList2.get(1)), longValue, this.yzolvGg), Model3D_mH4x0fxI.pCMOplmOO(un0Var, ecfmv2.whjgU, ecfmv.tGbU5au((String) arrayList2.get(2)), longValue, this.yzolvGg));
                double[] dArr = (double[]) map.get(str2);
                H2ruV nccOKIk2y = dArr != null ? Graphics_k91.nccOKIk2y(Graphics_k91.BeCsUfuE(Graphics_k91.NypfFTf(h2ruV), dArr)) : h2ruV;
                H2ruV h2ruV2 = (H2ruV) hashMap.get(str2);
                if (h2ruV2 != null) {
                    h2ruV = h2ruV2;
                }
                H2ruV h2ruV3 = new H2ruV(Graphics_k91.JYycKj(nccOKIk2y.f6rOkeW, h2ruV.f6rOkeW), Graphics_k91.JYycKj(nccOKIk2y.whjgU, h2ruV.whjgU), Graphics_k91.JYycKj(nccOKIk2y.ezDzCv6, h2ruV.ezDzCv6));
                hashMap.put(str2, h2ruV3);
                ((Collection) P70L5.EdgpIq(str2, linkedHashMap2)).add(new DataModel_yluye(new Long(longValue), h2ruV3));
                linkedHashMap = linkedHashMap2;
                list2 = list4;
                arrayList = arrayList3;
                it2 = it3;
                i2 = i5;
            }
            this.qLct9R1Ik.invoke(new Float(i2 / r19.size()));
            context = uRTwCe9Pt;
            i = i2;
            linkedHashMap = linkedHashMap;
            qmoppp = qmoppp2;
            list2 = list2;
            arrayList = arrayList;
            Ads_z = false;
        }
        return linkedHashMap;
    }
}
