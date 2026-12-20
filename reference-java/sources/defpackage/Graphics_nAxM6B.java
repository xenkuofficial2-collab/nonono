package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.TypedValue;
import com.eureka.keytools.R;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class Graphics_nAxM6B {
    public static Graphics_nAxM6B HFMOOd6dn;
    public static final PorterDuff.Mode UgSSdblux = PorterDuff.Mode.SRC_IN;
    public static final S7vgi6F05 pCMOplmOO = new S7vgi6F05(6);
    public TypedValue ezDzCv6;
    public WeakHashMap f6rOkeW;
    public GLRender_OJUnVTXYQ l844Z;
    public boolean ul9uLJUM;
    public final WeakHashMap whjgU = new WeakHashMap(0);

    public static synchronized PorterDuffColorFilter UgSSdblux(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (Graphics_nAxM6B.class) {
            S7vgi6F05 s7vgi6F05 = pCMOplmOO;
            s7vgi6F05.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) s7vgi6F05.f6rOkeW(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public static synchronized Graphics_nAxM6B ezDzCv6() {
        Graphics_nAxM6B naxm6b;
        synchronized (Graphics_nAxM6B.class) {
            try {
                if (HFMOOd6dn == null) {
                    HFMOOd6dn = new Graphics_nAxM6B();
                }
                naxm6b = HFMOOd6dn;
            } catch (Throwable th) {
                throw th;
            }
        }
        return naxm6b;
    }

    public final synchronized ColorStateList HFMOOd6dn(Context context, int i) {
        ColorStateList colorStateList;
        LfxaUQo lfxaUQo;
        WeakHashMap weakHashMap = this.f6rOkeW;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (lfxaUQo = (LfxaUQo) weakHashMap.get(context)) == null) ? null : (ColorStateList) lfxaUQo.whjgU(i);
        if (colorStateList == null) {
            GLRender_OJUnVTXYQ oJUnVTXYQ = this.l844Z;
            if (oJUnVTXYQ != null) {
                colorStateList2 = oJUnVTXYQ.l844Z(context, i);
            }
            if (colorStateList2 != null) {
                f6rOkeW(context, i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    public final void f6rOkeW(Context context, int i, ColorStateList colorStateList) {
        if (this.f6rOkeW == null) {
            this.f6rOkeW = new WeakHashMap();
        }
        LfxaUQo lfxaUQo = (LfxaUQo) this.f6rOkeW.get(context);
        if (lfxaUQo == null) {
            lfxaUQo = new LfxaUQo(0);
            this.f6rOkeW.put(context, lfxaUQo);
        }
        int i2 = lfxaUQo.QVd7WzeM;
        if (i2 != 0 && i <= lfxaUQo.ADIKda[i2 - 1]) {
            lfxaUQo.ezDzCv6(i, colorStateList);
            return;
        }
        if (i2 >= lfxaUQo.ADIKda.length) {
            int i3 = (i2 + 1) * 4;
            int i4 = 4;
            while (true) {
                if (i4 >= 32) {
                    break;
                }
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
                i4++;
            }
            int i6 = i3 / 4;
            lfxaUQo.ADIKda = Arrays.copyOf(lfxaUQo.ADIKda, i6);
            lfxaUQo.AAWjF6fH = Arrays.copyOf(lfxaUQo.AAWjF6fH, i6);
        }
        lfxaUQo.ADIKda[i2] = i;
        lfxaUQo.AAWjF6fH[i2] = colorStateList;
        lfxaUQo.QVd7WzeM = i2 + 1;
    }

    public final synchronized Drawable l844Z(Context context, int i) {
        Drawable whjgU;
        try {
            if (!this.ul9uLJUM) {
                this.ul9uLJUM = true;
                Drawable ul9uLJUM = ul9uLJUM(context, R.drawable.abc_vector_test);
                if (ul9uLJUM == null || !"android.graphics.drawable.VectorDrawable".equals(ul9uLJUM.getClass().getName())) {
                    this.ul9uLJUM = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            whjgU = whjgU(context, i);
            if (whjgU == null) {
                whjgU = context.getDrawable(i);
            }
            if (whjgU != null) {
                whjgU = pCMOplmOO(context, i, whjgU);
            }
            if (whjgU != null) {
                int[] iArr = Graphics_PHrPX.f6rOkeW;
                String name = whjgU.getClass().getName();
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29 && i2 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
                    int[] state = whjgU.getState();
                    if (state != null && state.length != 0) {
                        whjgU.setState(Graphics_PHrPX.whjgU);
                        whjgU.setState(state);
                    }
                    whjgU.setState(Graphics_PHrPX.f6rOkeW);
                    whjgU.setState(state);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return whjgU;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable pCMOplmOO(Context context, int i, Drawable drawable) {
        int round;
        PorterDuffColorFilter UgSSdblux2;
        ColorStateList HFMOOd6dn2 = HFMOOd6dn(context, i);
        if (HFMOOd6dn2 != null) {
            int[] iArr = Graphics_PHrPX.f6rOkeW;
            Drawable mutate = drawable.mutate();
            mutate.setTintList(HFMOOd6dn2);
            PorterDuff.Mode mode = null;
            if (this.l844Z != null && i == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                mutate.setTintMode(mode);
            }
            return mutate;
        }
        GLRender_OJUnVTXYQ oJUnVTXYQ = this.l844Z;
        int i2 = R.attr.colorControlNormal;
        if (oJUnVTXYQ != null) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int ezDzCv6 = UI_WmlQyx.ezDzCv6(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = Graphics_R9YrybDi.whjgU;
                GLRender_OJUnVTXYQ.pCMOplmOO(findDrawableByLayerId, ezDzCv6, mode2);
                GLRender_OJUnVTXYQ.pCMOplmOO(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), UI_WmlQyx.ezDzCv6(context, R.attr.colorControlNormal), mode2);
                GLRender_OJUnVTXYQ.pCMOplmOO(layerDrawable.findDrawableByLayerId(android.R.id.progress), UI_WmlQyx.ezDzCv6(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int whjgU = UI_WmlQyx.whjgU(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = Graphics_R9YrybDi.whjgU;
                GLRender_OJUnVTXYQ.pCMOplmOO(findDrawableByLayerId2, whjgU, mode3);
                GLRender_OJUnVTXYQ.pCMOplmOO(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), UI_WmlQyx.ezDzCv6(context, R.attr.colorControlActivated), mode3);
                GLRender_OJUnVTXYQ.pCMOplmOO(layerDrawable2.findDrawableByLayerId(android.R.id.progress), UI_WmlQyx.ezDzCv6(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        GLRender_OJUnVTXYQ oJUnVTXYQ2 = this.l844Z;
        if (oJUnVTXYQ2 != null) {
            PorterDuff.Mode mode4 = Graphics_R9YrybDi.whjgU;
            boolean Ads_z = true;
            if (!GLRender_OJUnVTXYQ.f6rOkeW(i, (int[]) oJUnVTXYQ2.ADIKda)) {
                if (GLRender_OJUnVTXYQ.f6rOkeW(i, (int[]) oJUnVTXYQ2.QVd7WzeM)) {
                    i2 = R.attr.colorControlActivated;
                } else {
                    boolean f6rOkeW = GLRender_OJUnVTXYQ.f6rOkeW(i, (int[]) oJUnVTXYQ2.ETXmI);
                    i2 = android.R.attr.colorBackground;
                    if (f6rOkeW) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i == 2131165262) {
                        round = Math.round(40.8f);
                        i2 = android.R.attr.colorForeground;
                        if (Ads_z) {
                            int[] iArr2 = Graphics_PHrPX.f6rOkeW;
                            Drawable mutate2 = drawable.mutate();
                            int ezDzCv62 = UI_WmlQyx.ezDzCv6(context, i2);
                            synchronized (Graphics_R9YrybDi.class) {
                                UgSSdblux2 = UgSSdblux(ezDzCv62, mode4);
                            }
                            mutate2.setColorFilter(UgSSdblux2);
                            if (round != -1) {
                                mutate2.setAlpha(round);
                            }
                        }
                    } else if (i != R.drawable.abc_dialog_material_background) {
                        i2 = 0;
                        Ads_z = false;
                    }
                }
            }
            round = -1;
            if (Ads_z) {
            }
        }
        return drawable;
    }

    public final synchronized Drawable ul9uLJUM(Context context, int i) {
        return l844Z(context, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable whjgU(Context context, int i) {
        Object obj;
        Drawable newDrawable;
        LayerDrawable ezDzCv6;
        if (this.ezDzCv6 == null) {
            this.ezDzCv6 = new TypedValue();
        }
        TypedValue typedValue = this.ezDzCv6;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            Zrgxi zrgxi = (Zrgxi) this.whjgU.get(context);
            obj = null;
            if (zrgxi != null) {
                WeakReference weakReference = (WeakReference) zrgxi.whjgU(j);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        newDrawable = constantState.newDrawable(context.getResources());
                    } else {
                        zrgxi.l844Z(j);
                    }
                }
            }
            newDrawable = null;
        }
        if (newDrawable != null) {
            return newDrawable;
        }
        if (this.l844Z != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                ezDzCv6 = new LayerDrawable(new Drawable[]{ul9uLJUM(context, R.drawable.abc_cab_background_internal_bg), ul9uLJUM(context, 2131165242)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                ezDzCv6 = GLRender_OJUnVTXYQ.ezDzCv6(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                ezDzCv6 = GLRender_OJUnVTXYQ.ezDzCv6(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                ezDzCv6 = GLRender_OJUnVTXYQ.ezDzCv6(this, context, R.dimen.abc_star_small);
            }
            if (ezDzCv6 != null) {
                return ezDzCv6;
            }
            ezDzCv6.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = ezDzCv6.getConstantState();
                    if (constantState2 == null) {
                        return ezDzCv6;
                    }
                    Zrgxi zrgxi2 = (Zrgxi) this.whjgU.get(context);
                    if (zrgxi2 == null) {
                        zrgxi2 = new Zrgxi(obj);
                        this.whjgU.put(context, zrgxi2);
                    }
                    zrgxi2.ul9uLJUM(j, new WeakReference(constantState2));
                    return ezDzCv6;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ezDzCv6 = null;
        if (ezDzCv6 != null) {
        }
    }
}
