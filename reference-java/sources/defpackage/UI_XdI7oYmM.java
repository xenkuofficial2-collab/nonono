package defpackage;

import android.graphics.Color;
import android.util.Log;
import android.widget.TextView;
import com.alluka.keyflawx.MainActivity;
import com.alluka.keyflawx.style.LayerStyleManager;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes3.dex */
public final /* synthetic */ class UI_XdI7oYmM implements Runnable {
    public final /* synthetic */ Object CGCJaHsiIM;
    public final /* synthetic */ Object GNJJJSAf;
    public final /* synthetic */ int VjuiSz15;
    public final /* synthetic */ Object gF9zmS4;

    public /* synthetic */ UI_XdI7oYmM(Object obj, Object obj2, Object obj3, int i) {
        this.VjuiSz15 = i;
        this.gF9zmS4 = obj;
        this.GNJJJSAf = obj2;
        this.CGCJaHsiIM = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        KZR0TKDCTF kzr0tkdctf;
        switch (this.VjuiSz15) {
            case 0:
                nbQfuPv nbqfupv = (nbQfuPv) this.gF9zmS4;
                String str = (String) this.GNJJJSAf;
                String str2 = (String) this.CGCJaHsiIM;
                MainActivity mainActivity = nbqfupv.GNJJJSAf;
                if (Net_N0DYOj99nj.UHRdfFZU == null) {
                    synchronized (Net_N0DYOj99nj.class) {
                        if (Net_N0DYOj99nj.UHRdfFZU == null) {
                            Net_N0DYOj99nj.UHRdfFZU = new Net_N0DYOj99nj(mainActivity);
                        }
                    }
                }
                Net_N0DYOj99nj n0DYOj99nj = Net_N0DYOj99nj.UHRdfFZU;
                if (n0DYOj99nj != null) {
                    if (!n0DYOj99nj.CGCJaHsiIM || n0DYOj99nj.GNJJJSAf <= 0) {
                        n0DYOj99nj.gF9zmS4.execute(new UI_XdI7oYmM(n0DYOj99nj, str, str2, 1));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                Net_N0DYOj99nj n0DYOj99nj2 = (Net_N0DYOj99nj) this.gF9zmS4;
                String str3 = "Error syncing user profile: ";
                try {
                    kzr0tkdctf = n0DYOj99nj2.GNJJJSAf((String) this.GNJJJSAf, (String) this.CGCJaHsiIM);
                    if (kzr0tkdctf != null) {
                        try {
                            n0DYOj99nj2.GNJJJSAf = kzr0tkdctf.GNJJJSAf;
                            n0DYOj99nj2.VjuiSz15.edit().putLong("user_number", kzr0tkdctf.GNJJJSAf).apply();
                            n0DYOj99nj2.CGCJaHsiIM = true;
                            try {
                                long j = kzr0tkdctf.GNJJJSAf;
                                try {
                                    Object obj = Analytics_oLIwVYaIB6.VjuiSz15;
                                    Method method = Analytics_oLIwVYaIB6.GNJJJSAf;
                                    str3 = obj;
                                    str3 = obj;
                                    if (obj != 0 && method != null) {
                                        method.invoke(obj, "user_number", Long.valueOf(j));
                                        str3 = obj;
                                    }
                                } catch (Throwable unused) {
                                }
                            } catch (Exception e) {
                                Log.w("FirestoreManager", "Error syncing user profile: " + e.getMessage());
                                str3 = str3;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            Log.w("FirestoreManager", str3 + e.getMessage());
                            if (kzr0tkdctf != null) {
                            }
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                    kzr0tkdctf = null;
                }
                if (kzr0tkdctf != null) {
                    long j2 = n0DYOj99nj2.GNJJJSAf;
                    return;
                }
                return;
            default:
                int HSVToColor = Color.HSVToColor((float[]) this.gF9zmS4) | (-16777216);
                ((TextView) this.GNJJJSAf).setText(String.format(Locale.US, "#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & HSVToColor)}, 1)));
                EjG2QWvA ejG2QWvA = (EjG2QWvA) this.CGCJaHsiIM;
                switch (ejG2QWvA.VjuiSz15) {
                    case 0:
                        UI_F1y8PiV f1y8PiV = ejG2QWvA.GNJJJSAf;
                        String wMfnL4Ss = LayerStyleManager.wMfnL4Ss(f1y8PiV.CGCJaHsiIM);
                        if (wMfnL4Ss != null) {
                            LayerStyleManager.b41aE3Xw6x(wMfnL4Ss, "shadow_color", HSVToColor, LayerStyleManager.UycxZ1sk(f1y8PiV.gF9zmS4));
                            f1y8PiV.GNJJJSAf();
                            return;
                        }
                        return;
                    case 3:
                        UI_F1y8PiV f1y8PiV2 = ejG2QWvA.GNJJJSAf;
                        String wMfnL4Ss2 = LayerStyleManager.wMfnL4Ss(f1y8PiV2.CGCJaHsiIM);
                        if (wMfnL4Ss2 != null) {
                            LayerStyleManager.b41aE3Xw6x(wMfnL4Ss2, "border_color", HSVToColor, LayerStyleManager.UycxZ1sk(f1y8PiV2.gF9zmS4));
                            f1y8PiV2.GNJJJSAf();
                            return;
                        }
                        return;
                    case 7:
                        UI_F1y8PiV f1y8PiV3 = ejG2QWvA.GNJJJSAf;
                        String wMfnL4Ss3 = LayerStyleManager.wMfnL4Ss(f1y8PiV3.CGCJaHsiIM);
                        if (wMfnL4Ss3 != null) {
                            LayerStyleManager.b41aE3Xw6x(wMfnL4Ss3, "shadow_color", HSVToColor, LayerStyleManager.UycxZ1sk(f1y8PiV3.gF9zmS4));
                            f1y8PiV3.GNJJJSAf();
                            return;
                        }
                        return;
                    default:
                        UI_F1y8PiV f1y8PiV4 = ejG2QWvA.GNJJJSAf;
                        String wMfnL4Ss4 = LayerStyleManager.wMfnL4Ss(f1y8PiV4.CGCJaHsiIM);
                        if (wMfnL4Ss4 != null) {
                            LayerStyleManager.b41aE3Xw6x(wMfnL4Ss4, "border_color", HSVToColor, LayerStyleManager.UycxZ1sk(f1y8PiV4.gF9zmS4));
                            f1y8PiV4.GNJJJSAf();
                            return;
                        }
                        return;
                }
        }
    }
}
