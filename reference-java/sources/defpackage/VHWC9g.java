package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class VHWC9g extends ml5g8EE implements HZG6iE9 {
    public /* synthetic */ Object AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Object ETXmI;
    public final /* synthetic */ Object QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public VHWC9g(String str, String str2, EXaioM eXaioM, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = 3;
        this.QVd7WzeM = str;
        this.AAWjF6fH = str2;
        this.ETXmI = eXaioM;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                VHWC9g vHWC9g = new VHWC9g((String) obj3, (utsFAYc) obj2, skjdi, 0);
                vHWC9g.AAWjF6fH = obj;
                return vHWC9g;
            case 1:
                VHWC9g vHWC9g2 = new VHWC9g((Context) obj3, (Uri) obj2, skjdi, 1);
                vHWC9g2.AAWjF6fH = obj;
                return vHWC9g2;
            case 2:
                return new VHWC9g((fGWhN) this.AAWjF6fH, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 2);
            case 3:
                return new VHWC9g((String) obj3, (String) this.AAWjF6fH, (EXaioM) obj2, skjdi);
            case 4:
                return new VHWC9g((AssetMgmt_Yu0bm) this.AAWjF6fH, (ePIJk3pl) obj3, (LQcuc) obj2, skjdi, 4);
            default:
                return new VHWC9g((de0C1i) this.AAWjF6fH, (bcOBOeMNL) obj3, (bcOBOeMNL) obj2, skjdi, 5);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
            case 0:
                return ((VHWC9g) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            case 1:
                return ((VHWC9g) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            case 2:
                ((VHWC9g) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
            case 3:
                return ((VHWC9g) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            case 4:
                return ((VHWC9g) create(umloksz, skjdi)).invokeSuspend(rHta768t);
            default:
                ((VHWC9g) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                return rHta768t;
        }
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Object qTFpCLH;
        Object qTFpCLH2;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.ETXmI;
        Object obj3 = this.QVd7WzeM;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    qTFpCLH = Boolean.valueOf(EffectDef_b7.wDcZsq((String) obj3, EffectDef_b22.u7AVZt5((utsFAYc) obj2)));
                } catch (Throwable th) {
                    qTFpCLH = new DataModel_QTFpCLH(th);
                }
                return qTFpCLH instanceof DataModel_QTFpCLH ? Boolean.FALSE : qTFpCLH;
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    qTFpCLH2 = Timeline_lw0.M2b6zB((Context) obj3, (Uri) obj2);
                } catch (Throwable th2) {
                    qTFpCLH2 = new DataModel_QTFpCLH(th2);
                }
                if (qTFpCLH2 instanceof DataModel_QTFpCLH) {
                    return null;
                }
                return qTFpCLH2;
            case 2:
                UI_s6jImW7A.rGxYDgGQl(obj);
                eLs9D els9d = ((fGWhN) this.AAWjF6fH).pCMOplmOO;
                bcOBOeMNL bcoboemnl = (bcOBOeMNL) obj3;
                if (!EffectDef_kpF3wsvz.efpUr(els9d, (eLs9D) bcoboemnl.getValue())) {
                    bcoboemnl.setValue(els9d);
                    bcOBOeMNL bcoboemnl2 = (bcOBOeMNL) obj2;
                    if (els9d == null) {
                        els9d = new eLs9D();
                    }
                    bcoboemnl2.setValue(els9d);
                }
                return rHta768t;
            case 3:
                UI_s6jImW7A.rGxYDgGQl(obj);
                gUgBW1mY gugbw1my = S2zNE.f6rOkeW;
                return S2zNE.ul9uLJUM(S2zNE.whjgU((String) obj3, (String) this.AAWjF6fH), ((EXaioM) obj2).whjgU);
            case 4:
                UI_s6jImW7A.rGxYDgGQl(obj);
                AssetMgmt_Yu0bm yu0bm = (AssetMgmt_Yu0bm) this.AAWjF6fH;
                List LjzdkTaiR = Timeline_xc1.LjzdkTaiR(((LQcuc) obj2).f6rOkeW);
                yu0bm.getClass();
                return AssetMgmt_Yu0bm.QVd7WzeM((ePIJk3pl) obj3, LjzdkTaiR);
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                de0C1i de0c1i = (de0C1i) this.AAWjF6fH;
                DataModel_eQlr9C eqlr9c = PoseTrack_iXdhs7R.f6rOkeW;
                bcOBOeMNL bcoboemnl3 = (bcOBOeMNL) obj3;
                if (((Boolean) de0c1i.getValue()).booleanValue()) {
                    bcoboemnl3.setValue(Boolean.TRUE);
                } else if (((Boolean) bcoboemnl3.getValue()).booleanValue()) {
                    ((OeH2scV0n) ((bcOBOeMNL) obj2).getValue()).f6rOkeW();
                }
                return rHta768t;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ VHWC9g(Object obj, Object obj2, Object obj3, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = obj;
        this.QVd7WzeM = obj2;
        this.ETXmI = obj3;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ VHWC9g(Object obj, Object obj2, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.QVd7WzeM = obj;
        this.ETXmI = obj2;
    }
}
