package defpackage;

import java.Ads_io.FileInputStream;

/* loaded from: classes.dex */
public final class l8pw8 implements djjszFd {
    public final pTk0s0 ADIKda;

    public l8pw8(pTk0s0 ptk0s0) {
        ptk0s0.getClass();
        this.ADIKda = ptk0s0;
    }

    @Override // defpackage.djjszFd
    public final Object f6rOkeW() {
        return new ZRybOs(this.ADIKda.f6rOkeW(null), null, null);
    }

    @Override // defpackage.djjszFd
    public final Object l844Z(FileInputStream fileInputStream) {
        try {
            BIDjF bIDjF = BIDjF.ul9uLJUM;
            String str = new String(EffectDef_wMIEmhTEE.hRCPsn(fileInputStream), ePEtAg9.f6rOkeW);
            bIDjF.getClass();
            return (ZRybOs) bIDjF.f6rOkeW(ZRybOs.Companion.serializer(), str);
        } catch (Exception e) {
            throw new PNYoZZd("Cannot parse session data", e);
        }
    }

    @Override // defpackage.djjszFd
    public final void whjgU(Object obj, thljBJY thljbjy) {
        thljbjy.ADIKda.write(T2AXuk0.IexGxNR(BIDjF.ul9uLJUM.whjgU(ZRybOs.Companion.serializer(), (ZRybOs) obj)));
    }
}
