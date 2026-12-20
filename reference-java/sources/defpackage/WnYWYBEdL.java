package defpackage;

import com.alluka.keyflawx.ui.PickWhipManager;

/* loaded from: classes3.dex */
public final class WnYWYBEdL implements dLG4I {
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
                if (i <= 0 || i2 <= 0) {
                    PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
                    PickWhipManager.bt1LRXd93 = false;
                } else {
                    PickWhipManager pickWhipManager2 = PickWhipManager.VjuiSz15;
                    PickWhipManager.oNyrbkj3mb = intBitsToFloat;
                    PickWhipManager.f7PKgqLlb0 = intBitsToFloat2;
                    PickWhipManager.Zzys6L4 = intBitsToFloat + i;
                    PickWhipManager.bt1LRXd93 = true;
                }
                if (PickWhipManager.CGCJaHsiIM) {
                    PickWhipManager.w0KhwPmH4();
                }
            }
        }
        return RHta768t.f6rOkeW;
    }
}
