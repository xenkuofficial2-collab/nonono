package defpackage;

import android.content.Context;
import android.os.Build;
import com.eureka.keytools.R;

/* loaded from: classes.dex */
public final class O1PuDvpo implements Rj2299 {
    public static boolean UgSSdblux = true;
    public Graphics_GtVIpoQ ezDzCv6;
    public final Graphics_x1Yof7A f6rOkeW;
    public final TiFHn l844Z;
    public boolean ul9uLJUM;
    public final Object whjgU = new Object();

    public O1PuDvpo(Graphics_x1Yof7A x1yof7a) {
        this.f6rOkeW = x1yof7a;
        TiFHn tiFHn = new TiFHn();
        this.l844Z = tiFHn;
        int i = 1;
        if (x1yof7a.isAttachedToWindow()) {
            Context context = x1yof7a.getContext();
            if (!this.ul9uLJUM) {
                context.getApplicationContext().registerComponentCallbacks(tiFHn);
                this.ul9uLJUM = true;
            }
        }
        x1yof7a.addOnAttachStateChangeListener(new UI_DmxMdT(i, this));
    }

    public final UI_kamS3oD ezDzCv6(Graphics_x1Yof7A x1yof7a) {
        Graphics_GtVIpoQ gtVIpoQ = this.ezDzCv6;
        if (gtVIpoQ != null) {
            return gtVIpoQ;
        }
        Graphics_GtVIpoQ gtVIpoQ2 = new Graphics_GtVIpoQ(x1yof7a.getContext());
        gtVIpoQ2.setClipChildren(false);
        gtVIpoQ2.setClipToPadding(false);
        gtVIpoQ2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        x1yof7a.addView(gtVIpoQ2, -1);
        this.ezDzCv6 = gtVIpoQ2;
        return gtVIpoQ2;
    }

    @Override // defpackage.Rj2299
    public final void f6rOkeW(OScF1WZ oScF1WZ) {
        synchronized (this.whjgU) {
            if (!oScF1WZ.rj2oTU) {
                oScF1WZ.rj2oTU = true;
                oScF1WZ.whjgU();
            }
        }
    }

    @Override // defpackage.Rj2299
    public final OScF1WZ whjgU() {
        lsxuA6Zu wM65o8Wki;
        lsxuA6Zu lsxua6zu;
        OScF1WZ oScF1WZ;
        synchronized (this.whjgU) {
            try {
                Graphics_x1Yof7A x1yof7a = this.f6rOkeW;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    x1yof7a.getUniqueDrawingId();
                }
                if (i >= 29) {
                    lsxua6zu = new Graphics_WojRW3y9();
                } else {
                    if (UgSSdblux) {
                        try {
                            wM65o8Wki = new Graphics_w9P52YLss(this.f6rOkeW, new dJ5cJ(), new IPZeZUvD1());
                        } catch (Throwable unused) {
                            UgSSdblux = false;
                            wM65o8Wki = new Graphics_WM65o8Wki(ezDzCv6(this.f6rOkeW));
                        }
                    } else {
                        wM65o8Wki = new Graphics_WM65o8Wki(ezDzCv6(this.f6rOkeW));
                    }
                    lsxua6zu = wM65o8Wki;
                }
                oScF1WZ = new OScF1WZ(lsxua6zu);
            } catch (Throwable th) {
                throw th;
            }
        }
        return oScF1WZ;
    }
}
