package defpackage;

import android.util.Log;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.nio.charset.Charset;
import java.util.ConcurrentModificationException;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes2.dex */
public final /* synthetic */ class Analytics_xd5R7wH implements l3RCqHWn, ZNNyVyLl, HbP7FgoA, HdeySEA1b, f3Wps {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Analytics_xd5R7wH(int i) {
        this.ADIKda = i;
    }

    public static /* synthetic */ void AAWjF6fH() {
        throw new FVZOGnye(2, (byte) 0);
    }

    public static /* synthetic */ void ADIKda() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void HFMOOd6dn() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void UgSSdblux(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void pCMOplmOO(String str) {
        throw new IndexOutOfBoundsException(str);
    }

    public static /* synthetic */ void whjgU() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.HdeySEA1b
    public Object apply(Object obj) {
        switch (this.ADIKda) {
            case 20:
                khZwP.whjgU.getClass();
                return MLInfer_UrjbLyl7b.f6rOkeW.ezDzCv6((HMR9uBz) obj).getBytes(Charset.forName("UTF-8"));
            default:
                FSbaYjBC fSbaYjBC = (FSbaYjBC) obj;
                String ezDzCv6 = C6ig1.whjgU.ezDzCv6(fSbaYjBC);
                ezDzCv6.getClass();
                fSbaYjBC.getClass();
                byte[] bytes = ezDzCv6.getBytes(ePEtAg9.f6rOkeW);
                bytes.getClass();
                return bytes;
        }
    }

    @Override // defpackage.l3RCqHWn
    public Object ezDzCv6(t1 t1Var) {
        switch (this.ADIKda) {
            case 0:
                return AbtRegistrar.lambda$getComponents$0(t1Var);
            case 21:
                Set whjgU = t1Var.whjgU(oOwmwT.f6rOkeW(mwBAfJ.class));
                UI_ld9AgrP2i ld9agrp2i = UI_ld9AgrP2i.QVd7WzeM;
                if (ld9agrp2i == null) {
                    synchronized (UI_ld9AgrP2i.class) {
                        try {
                            ld9agrp2i = UI_ld9AgrP2i.QVd7WzeM;
                            if (ld9agrp2i == null) {
                                ld9agrp2i = new UI_ld9AgrP2i(0);
                                UI_ld9AgrP2i.QVd7WzeM = ld9agrp2i;
                            }
                        } finally {
                        }
                    }
                }
                return new VSC5IsCPU(whjgU, ld9agrp2i);
            case 28:
                return (ScheduledExecutorService) ExecutorsRegistrar.f6rOkeW.get();
            default:
                return (ScheduledExecutorService) ExecutorsRegistrar.ezDzCv6.get();
        }
    }

    @Override // defpackage.f3Wps
    public float f6rOkeW(float f) {
        return f;
    }

    @Override // defpackage.HbP7FgoA
    public double l844Z(double d) {
        switch (this.ADIKda) {
            case 4:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 5:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 6:
                float[] fArr = JUCKfGo.f6rOkeW;
                return JUCKfGo.whjgU(JUCKfGo.ezDzCv6, d);
            case 7:
                float[] fArr2 = JUCKfGo.f6rOkeW;
                return JUCKfGo.f6rOkeW(JUCKfGo.ezDzCv6, d);
            case 8:
                float[] fArr3 = JUCKfGo.f6rOkeW;
                return JUCKfGo.ul9uLJUM(JUCKfGo.ul9uLJUM, d);
            default:
                float[] fArr4 = JUCKfGo.f6rOkeW;
                return JUCKfGo.ezDzCv6(JUCKfGo.ul9uLJUM, d);
        }
    }

    @Override // defpackage.ZNNyVyLl
    public void ul9uLJUM(LBGuNyY lBGuNyY) {
        Log.isLoggable("FirebaseCrashlytics", 3);
        lBGuNyY.get().getClass();
        throw new ClassCastException();
    }
}
