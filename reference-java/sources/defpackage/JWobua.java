package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class JWobua implements dLG4I {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DataModel_ku1nCC8J QVd7WzeM;

    public /* synthetic */ JWobua(bcOBOeMNL bcoboemnl, DataModel_ku1nCC8J ku1ncc8j) {
        this.ADIKda = 1;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = ku1ncc8j;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i2 = 0;
        int i3 = -1;
        bcOBOeMNL bcoboemnl = this.AAWjF6fH;
        DataModel_ku1nCC8J ku1ncc8j = this.QVd7WzeM;
        switch (i) {
            case 0:
                Timeline_xsf5Ve8AE xsf5ve8ae = (Timeline_xsf5Ve8AE) obj;
                xsf5ve8ae.getClass();
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (l3yuamda6.hasNext()) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, (String) bcoboemnl.getValue())) {
                            i3 = i2;
                        } else {
                            i2++;
                        }
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i3);
                Object obj2 = wrzndvw != null ? wrzndvw.ul9uLJUM : null;
                yNf4kkN ynf4kkn = obj2 instanceof yNf4kkN ? (yNf4kkN) obj2 : null;
                if (ynf4kkn != null) {
                    wrznDVW wrzndvw2 = (wrznDVW) ku1ncc8j.get(i3);
                    List<Timeline_xsf5Ve8AE> list = ynf4kkn.LyrUgTu;
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(list, 10));
                    for (Timeline_xsf5Ve8AE xsf5ve8ae2 : list) {
                        if (EffectDef_kpF3wsvz.efpUr(xsf5ve8ae2.f6rOkeW, xsf5ve8ae.f6rOkeW)) {
                            xsf5ve8ae2 = xsf5ve8ae;
                        }
                        arrayList.add(xsf5ve8ae2);
                    }
                    ku1ncc8j.set(i3, wrznDVW.whjgU(wrzndvw2, null, null, null, yNf4kkN.f6rOkeW(ynf4kkn, null, TimelineKeyframeEngine.ezDzCv6, 0L, 0L, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, arrayList, null, null, null, null, null, null, null, 2088959), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                    break;
                }
                break;
            case 1:
                List list2 = (List) obj;
                list2.getClass();
                String str = (String) bcoboemnl.getValue();
                if (str != null) {
                    ListIterator listIterator2 = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                        if (!l3yuamda62.hasNext()) {
                            i2 = -1;
                        } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str)) {
                            i2++;
                        }
                    }
                    if (i2 != -1) {
                        BR5hKZl9 bR5hKZl9 = ((wrznDVW) ku1ncc8j.get(i2)).ul9uLJUM;
                        if ((bR5hKZl9 instanceof CHcog ? (CHcog) bR5hKZl9 : null) != null) {
                            ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, new CHcog(list2, list2.isEmpty()), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                            break;
                        }
                    }
                }
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                String str3 = (String) bcoboemnl.getValue();
                if (str3 != null) {
                    ListIterator listIterator3 = ku1ncc8j.listIterator();
                    while (true) {
                        l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                        if (!l3yuamda63.hasNext()) {
                            i2 = -1;
                        } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda63.next()).f6rOkeW, str3)) {
                            i2++;
                        }
                    }
                    if (i2 != -1 && !EffectDef_kpF3wsvz.efpUr(((wrznDVW) ku1ncc8j.get(i2)).whjgU, str2)) {
                        ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, str2, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097149));
                        break;
                    }
                }
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ JWobua(DataModel_ku1nCC8J ku1ncc8j, bcOBOeMNL bcoboemnl, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = ku1ncc8j;
        this.AAWjF6fH = bcoboemnl;
    }
}
