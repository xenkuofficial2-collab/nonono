package defpackage;

import com.alluka.keyflawx.ui.PickWhipManager;

/* loaded from: classes3.dex */
public final class b70wTox implements dLG4I {
    public final /* synthetic */ String VjuiSz15;

    public b70wTox(String str) {
        this.VjuiSz15 = str;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        if (obj instanceof HCC68jVF) {
            HCC68jVF hCC68jVF = (HCC68jVF) obj;
            if (hCC68jVF.ADIKda()) {
                long ul9uLJUM = hCC68jVF.ul9uLJUM(0L);
                long K9OlLG = hCC68jVF.K9OlLG();
                Float.intBitsToFloat((int) (ul9uLJUM >>> 32));
                float intBitsToFloat = Float.intBitsToFloat((int) (ul9uLJUM & 4294967295L));
                int i = (int) (K9OlLG & 4294967295L);
                if (i > 0) {
                    PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
                    cMSkgjPJ PQeTSVc = PickWhipManager.PQeTSVc(this.VjuiSz15);
                    PQeTSVc.CGCJaHsiIM = intBitsToFloat;
                    PQeTSVc.gF9zmS4 = intBitsToFloat + i;
                    PQeTSVc.UHRdfFZU = PickWhipManager.UHRdfFZU();
                    PQeTSVc.GKq38MfC = true;
                    PickWhipManager.w0KhwPmH4();
                }
            }
        }
        return RHta768t.f6rOkeW;
    }
}
