package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class WKaIVV extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ boolean AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ bcOBOeMNL QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ WKaIVV(boolean Ads_z, bcOBOeMNL bcoboemnl, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = bcoboemnl;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        int i = this.ADIKda;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                return new WKaIVV(Ads_z, bcoboemnl, skjdi, 0);
            default:
                return new WKaIVV(Ads_z, bcoboemnl, skjdi, 1);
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
                ((WKaIVV) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
            default:
                ((WKaIVV) create(umloksz, skjdi)).invokeSuspend(rHta768t);
                break;
        }
        return rHta768t;
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl = this.QVd7WzeM;
        boolean Ads_z = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                List list = Timeline_G5BExk.f6rOkeW;
                if (((K0ByhRNIW) bcoboemnl.getValue()) == K0ByhRNIW.O6GpiiET && !Ads_z) {
                    bcoboemnl.setValue(null);
                    break;
                }
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                if (Ads_z) {
                    bcoboemnl.setValue(Boolean.TRUE);
                    tDnLZ.f6rOkeW.setValue(Boolean.FALSE);
                    break;
                }
                break;
        }
        return rHta768t;
    }
}
