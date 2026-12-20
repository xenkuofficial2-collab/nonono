package defpackage;

import java.util.HashSet;

/* loaded from: classes2.dex */
public final class q2XPLm {
    public final /* synthetic */ int f6rOkeW = 1;
    public final /* synthetic */ Object whjgU;

    public q2XPLm(Net_oej9VB3 oej9vb3) {
        String str = n6SIWY.f6rOkeW;
        this.whjgU = oej9vb3;
    }

    private final void ezDzCv6(rp0RJlml rp0rjlml) {
    }

    public final void f6rOkeW(B0iq3dAE b0iq3dAE) {
        switch (this.f6rOkeW) {
            case 0:
                Net_tKiDvJSY tkidvjsy = (Net_tKiDvJSY) this.whjgU;
                synchronized (tkidvjsy) {
                    tkidvjsy.ul9uLJUM = true;
                }
                ((Net_tKiDvJSY) this.whjgU).HFMOOd6dn(b0iq3dAE);
                return;
            default:
                HashSet hashSet = jsGAsd.f6rOkeW;
                int i = b0iq3dAE.ADIKda;
                jsGAsd.whjgU(null, null, 3, "error:".concat(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "CONFIG_UPDATE_UNAVAILABLE" : "CONFIG_UPDATE_NOT_FETCHED" : "CONFIG_UPDATE_MESSAGE_INVALID" : "CONFIG_UPDATE_STREAM_ERROR" : "UNKNOWN"));
                return;
        }
    }

    public final void whjgU(rp0RJlml rp0rjlml) {
        switch (this.f6rOkeW) {
            case 0:
                break;
            default:
                Net_oej9VB3 oej9vb3 = (Net_oej9VB3) this.whjgU;
                HashSet hashSet = rp0rjlml.f6rOkeW;
                String str = n6SIWY.f6rOkeW;
                if (hashSet.contains(n6SIWY.f6rOkeW)) {
                    w42 whjgU = oej9vb3.ezDzCv6.whjgU();
                    w42 whjgU2 = oej9vb3.ul9uLJUM.whjgU();
                    PoseTrack_RG1xsfDXV.v1apS(whjgU, whjgU2).UgSSdblux(oej9vb3.whjgU, new Net_RFYrcIjg(3, oej9vb3, whjgU, whjgU2)).whjgU(new g0gSAS22c(oej9vb3, 4));
                    break;
                }
                break;
        }
    }

    public q2XPLm(Net_tKiDvJSY tkidvjsy) {
        this.whjgU = tkidvjsy;
    }
}
