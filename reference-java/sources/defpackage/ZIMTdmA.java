package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class ZIMTdmA extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ ZIMTdmA(String str, bcOBOeMNL bcoboemnl, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new ZIMTdmA(str, bcoboemnl, skjdi, 0);
            default:
                return new ZIMTdmA(str, bcoboemnl, skjdi, 1);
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
                ((ZIMTdmA) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            default:
                ((ZIMTdmA) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (!EffectDef_kpF3wsvz.efpUr(((TYxuuP) bcoboemnl.getValue()).f6rOkeW.AAWjF6fH, str)) {
                    int length = str.length();
                    bcoboemnl.setValue(new TYxuuP(4, PoseTrack_ATPsxy9L.HFMOOd6dn(length, length), str));
                    break;
                }
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (str != null) {
                    bcoboemnl.setValue(MediaCodec_L8WylxF6.UgSSdblux((Set) bcoboemnl.getValue(), str));
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
