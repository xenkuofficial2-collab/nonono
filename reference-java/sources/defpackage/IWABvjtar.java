package defpackage;

import com.alluka.keyflawx.ui.PickWhipManager;

/* loaded from: classes3.dex */
public final class IWABvjtar implements dLG4I {
    public final /* synthetic */ String VjuiSz15;

    public IWABvjtar(String str) {
        this.VjuiSz15 = str;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        if (obj instanceof HCC68jVF) {
            HCC68jVF hCC68jVF = (HCC68jVF) obj;
            if (hCC68jVF.ADIKda()) {
                long ul9uLJUM = hCC68jVF.ul9uLJUM(0L);
                long K9OlLG = hCC68jVF.K9OlLG();
                float intBitsToFloat = Float.intBitsToFloat((int) (ul9uLJUM >>> 32));
                float intBitsToFloat2 = Float.intBitsToFloat((int) (ul9uLJUM & 4294967295L));
                int i = (int) (K9OlLG >>> 32);
                int i2 = (int) (K9OlLG & 4294967295L);
                if (i > 0 && i2 > 0) {
                    PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
                    cMSkgjPJ PQeTSVc = PickWhipManager.PQeTSVc(this.VjuiSz15);
                    PQeTSVc.c3kDDFvK3 = intBitsToFloat;
                    PQeTSVc.sJLpDVHI = intBitsToFloat2;
                    PQeTSVc.IIZXRTC = intBitsToFloat + i;
                    PQeTSVc.be1UVu8 = intBitsToFloat2 + i2;
                    PQeTSVc.PQeTSVc = PickWhipManager.UHRdfFZU();
                    PQeTSVc.hwGIq43 = true;
                    PickWhipManager.w0KhwPmH4();
                }
            }
        }
        return RHta768t.f6rOkeW;
    }
}
