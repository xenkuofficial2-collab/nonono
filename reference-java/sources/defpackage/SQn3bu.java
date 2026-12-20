package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class SQn3bu implements dLG4I {
    public final /* synthetic */ int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object QVd7WzeM;

    public /* synthetic */ SQn3bu(int i, Collection collection) {
        this.ADIKda = 5;
        this.AAWjF6fH = i;
        this.QVd7WzeM = collection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [LRzXLP] */
    /* JADX WARN: Type inference failed for: r0v29, types: [LRzXLP] */
    /* JADX WARN: Type inference failed for: r26v0, types: [LRzXLP] */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        Object obj2;
        List list;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = 0;
        int i3 = this.AAWjF6fH;
        Object obj3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                Z0ijdx5D z0ijdx5D = (Z0ijdx5D) obj;
                z0ijdx5D.getClass();
                St4UAfYYV st4UAfYYV = (St4UAfYYV) ((OymPr) ((Da39ps) obj3)).get(i3);
                st4UAfYYV.getClass();
                return Z0ijdx5D.f6rOkeW(z0ijdx5D, null, st4UAfYYV.ADIKda, st4UAfYYV.AAWjF6fH, st4UAfYYV.QVd7WzeM, TimelineKeyframeEngine.ezDzCv6, false, false, TimelineKeyframeEngine.ezDzCv6, 1935);
            case 1:
                Model3D_eCfmV ecfmv = (Model3D_eCfmV) obj;
                ecfmv.getClass();
                return ecfmv.JDp16((String) obj3, i3);
            case 2:
                YwQUeZ ywQUeZ = (YwQUeZ) obj;
                YQgjW1oa yQgjW1oa = ((PoseTrack_SJR6O0) obj3).f6rOkeW;
                pXEiAqk kYyJL6z = Graphics_eUIIUBuip.kYyJL6z();
                Graphics_eUIIUBuip.efpUr(kYyJL6z, Graphics_eUIIUBuip.u7AVZt5(kYyJL6z), kYyJL6z != null ? kYyJL6z.l844Z() : null);
                yQgjW1oa.getClass();
                int i4 = ywQUeZ.f6rOkeW;
                if (i4 == -1) {
                    i4 = 2;
                }
                while (i2 < i4) {
                    ywQUeZ.f6rOkeW(i3 + i2);
                    i2++;
                }
                return rHta768t;
            case 3:
                UrnQF9PpA urnQF9PpA = (UrnQF9PpA) obj3;
                YgQpSj ygQpSj = (YgQpSj) obj;
                ygQpSj.getClass();
                Model3D_eCfmV ecfmv2 = ygQpSj.f6rOkeW;
                DataModel_yluye yluyeVar = urnQF9PpA.UgSSdblux;
                String str = urnQF9PpA.f6rOkeW;
                if (yluyeVar == null) {
                    ecfmv2.getClass();
                    return ygQpSj.UgSSdblux(ecfmv2.JDp16(str, i3));
                }
                float f = i3;
                str.getClass();
                if (!ygQpSj.whjgU(str)) {
                    return ygQpSj;
                }
                DataModel_yluye vm8bbaTX = EffectDef_ts0.vm8bbaTX(str);
                vm8bbaTX.getClass();
                String str2 = (String) vm8bbaTX.ADIKda;
                Model3D_eCfmV QsFrG = ecfmv2.QsFrG(str2);
                return !QsFrG.ul9uLJUM.rGxYDgGQl.containsKey(str2) ? ygQpSj : ygQpSj.UgSSdblux(QsFrG.JDp16(str, f));
            case 4:
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                String str3 = (String) obj;
                str3.getClass();
                List list2 = (List) bcoboemnl.getValue();
                ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list2, 10));
                for (Object obj4 : list2) {
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        oq9Xze3p.Je7HgT();
                        throw null;
                    }
                    String str4 = (String) obj4;
                    if (i2 == i3) {
                        str4 = str3;
                    }
                    arrayList.add(str4);
                    i2 = i5;
                }
                bcoboemnl.setValue(arrayList);
                return rHta768t;
            case 5:
                return Boolean.valueOf(((List) obj).addAll(i3, (Collection) obj3));
            default:
                wrznDVW wrzndvw = (wrznDVW) obj;
                wrzndvw.getClass();
                l7wYZH l7wyzh = (l7wYZH) BVWVeKmIb.rhcemTaC((List) obj3, i3 - 1);
                String str5 = l7wyzh != null ? l7wyzh.f6rOkeW : null;
                List<l7wYZH> list3 = wrzndvw.wZgCypW;
                BR5hKZl9 bR5hKZl9 = wrzndvw.ul9uLJUM;
                yNf4kkN ynf4kkn = bR5hKZl9 instanceof yNf4kkN ? (yNf4kkN) bR5hKZl9 : null;
                if (ynf4kkn == null) {
                    return wrzndvw;
                }
                Iterator it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (EffectDef_kpF3wsvz.efpUr(((l7wYZH) obj2).f6rOkeW, str5)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                l7wYZH l7wyzh2 = (l7wYZH) obj2;
                if (l7wyzh2 != null) {
                    LRzXLP lRzXLP = ynf4kkn.K9OlLG;
                    String str6 = l7wyzh2.f6rOkeW;
                    r5 = lRzXLP != null ? LRzXLP.f6rOkeW(lRzXLP, str6, false, false, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, Token.VAR) : new LRzXLP(str6, false, false, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, Token.VAR);
                }
                yNf4kkN f6rOkeW = yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, null, r5, null, null, null, null, null, 2064383);
                if (l7wyzh2 == null) {
                    list = list3;
                } else {
                    ArrayList arrayList2 = new ArrayList(vughN.nRQYckxJL(list3, 10));
                    for (l7wYZH l7wyzh3 : list3) {
                        if (EffectDef_kpF3wsvz.efpUr(l7wyzh3.f6rOkeW, l7wyzh2.f6rOkeW)) {
                            l7wyzh3 = l7wYZH.f6rOkeW(l7wyzh3, null, null, null, null, jKjpnh.NONE, false, null, null, 239);
                        }
                        arrayList2.add(l7wyzh3);
                    }
                    list = arrayList2;
                }
                return wrznDVW.whjgU(wrzndvw, null, null, null, f6rOkeW, null, null, 0L, 0L, null, null, false, false, false, list, null, null, null, null, false, null, 2080759);
        }
    }

    public /* synthetic */ SQn3bu(Object obj, int i, int i2) {
        this.ADIKda = i2;
        this.QVd7WzeM = obj;
        this.AAWjF6fH = i;
    }
}
