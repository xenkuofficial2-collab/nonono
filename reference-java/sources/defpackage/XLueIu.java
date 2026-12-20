package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class XLueIu extends ml5g8EE implements HZG6iE9 {
    public int AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL ETXmI;
    public final /* synthetic */ String QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ XLueIu(String str, bcOBOeMNL bcoboemnl, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = str;
        this.ETXmI = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.ETXmI;
        String str = this.QVd7WzeM;
        switch (i) {
            case 0:
                return new XLueIu(str, bcoboemnl, skjdi, 0);
            default:
                return new XLueIu(str, bcoboemnl, skjdi, 1);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((XLueIu) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object putIfAbsent;
        Graphics_TPxUs2i tPxUs2i;
        Object putIfAbsent2;
        switch (this.ADIKda) {
            case 0:
                cHVQD chvqd = cHVQD.ADIKda;
                int i = this.AAWjF6fH;
                if (i == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    if (EffectDef_vg0.nccOKIk2y(400L, this) == chvqd) {
                        return chvqd;
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                MediaCodec_mr6Lo5i mr6lo5i = MediaCodec_mr6Lo5i.f6rOkeW;
                String str = this.QVd7WzeM;
                UI_b87gYzZ b87gyzz = new UI_b87gYzZ(this.ETXmI, 5);
                vqhVF1g vqhvf1g = (vqhVF1g) MediaCodec_mr6Lo5i.ul9uLJUM.get(str);
                if (vqhvf1g != null) {
                    b87gyzz.invoke(vqhvf1g);
                } else {
                    ConcurrentHashMap concurrentHashMap = MediaCodec_mr6Lo5i.UgSSdblux;
                    Object obj2 = concurrentHashMap.get(str);
                    if (obj2 == null && (putIfAbsent = concurrentHashMap.putIfAbsent(str, (obj2 = Collections.synchronizedList(new ArrayList())))) != null) {
                        obj2 = putIfAbsent;
                    }
                    ((List) obj2).add(b87gyzz);
                    if (MediaCodec_mr6Lo5i.l844Z.add(str)) {
                        MediaCodec_mr6Lo5i.HFMOOd6dn.execute(new PEXL9m(str, 1));
                    }
                }
                return RHta768t.f6rOkeW;
            default:
                cHVQD chvqd2 = cHVQD.ADIKda;
                int i2 = this.AAWjF6fH;
                if (i2 == 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    this.AAWjF6fH = 1;
                    if (EffectDef_vg0.nccOKIk2y(400L, this) == chvqd2) {
                        return chvqd2;
                    }
                } else {
                    if (i2 != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Graphics_gYBOG gybog = Graphics_gYBOG.f6rOkeW;
                String str2 = this.QVd7WzeM;
                UI_b87gYzZ b87gyzz2 = new UI_b87gYzZ(this.ETXmI, 6);
                ZiYF2Xle ziYF2Xle = Graphics_gYBOG.whjgU;
                synchronized (ziYF2Xle) {
                    tPxUs2i = (Graphics_TPxUs2i) ziYF2Xle.get(str2);
                }
                if (tPxUs2i != null) {
                    b87gyzz2.invoke(tPxUs2i);
                } else {
                    ConcurrentHashMap concurrentHashMap2 = Graphics_gYBOG.UgSSdblux;
                    Object obj3 = concurrentHashMap2.get(str2);
                    if (obj3 == null && (putIfAbsent2 = concurrentHashMap2.putIfAbsent(str2, (obj3 = Collections.synchronizedList(new ArrayList())))) != null) {
                        obj3 = putIfAbsent2;
                    }
                    ((List) obj3).add(b87gyzz2);
                    if (Graphics_gYBOG.l844Z.add(str2)) {
                        Graphics_gYBOG.pCMOplmOO.execute(new PEXL9m(str2, 3));
                    }
                }
                return RHta768t.f6rOkeW;
        }
    }
}
