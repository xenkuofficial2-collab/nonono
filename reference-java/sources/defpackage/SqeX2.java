package defpackage;

import android.content.ComponentName;
import android.content.Context;

/* loaded from: classes.dex */
public abstract class SqeX2 {
    static {
        DepthMeshTextureRenderer.A05T2PMh("PackageManagerHelper");
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        defpackage.DepthMeshTextureRenderer.wDcZsq().getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void f6rOkeW(Context context, Class cls, boolean Ads_z) {
        try {
            int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, cls.getName()));
            boolean z2 = false;
            if (componentEnabledSetting != 0 && componentEnabledSetting == 1) {
                z2 = true;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), Ads_z ? 1 : 2, 1);
            DepthMeshTextureRenderer.wDcZsq().getClass();
        } catch (Exception unused) {
            DepthMeshTextureRenderer.wDcZsq().getClass();
        }
    }
}
