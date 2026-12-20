package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;

/* loaded from: classes.dex */
public final class Graphics_qSVVG {
    public final /* synthetic */ View f6rOkeW;

    public Graphics_qSVVG(View view) {
        this.f6rOkeW = view;
    }

    public final Object f6rOkeW(ml5g8EE ml5g8ee) {
        Activity activity;
        View view = this.f6rOkeW;
        Context context = view.getContext();
        context.getClass();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            context.getClass();
        }
        if (activity != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                createBitmap.getClass();
                PoseTrack_fPHcPXCO fphcpxco = new PoseTrack_fPHcPXCO(1, EffectDef_ahYTF0COw.HyZdy(ml5g8ee));
                fphcpxco.rj2oTU();
                try {
                    PixelCopy.request(activity.getWindow(), createBitmap, new Graphics_JD64LV(fphcpxco, createBitmap), new Handler(Looper.getMainLooper()));
                } catch (Exception unused) {
                    fphcpxco.resumeWith(null);
                }
                return fphcpxco.VqSO4Lt();
            }
        }
        return null;
    }
}
