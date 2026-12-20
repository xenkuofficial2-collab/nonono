package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.opengl.GLES20;
import android.os.Binder;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import com.eureka.keytools.R;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class GLRender_OJUnVTXYQ implements UI_jt0, hm0 {
    public Object AAWjF6fH;
    public Object ADIKda;
    public Object ETXmI;
    public Object LyrUgTu;
    public Object QVd7WzeM;
    public Object yzolvGg;

    public GLRender_OJUnVTXYQ(int i) {
        switch (i) {
            case 1:
                this.ADIKda = new MLInfer_zvu5c(2);
                this.AAWjF6fH = new MLInfer_zvu5c(2);
                this.QVd7WzeM = new MLInfer_zvu5c(2);
                this.ETXmI = new MLInfer_zvu5c(2);
                this.yzolvGg = new MLInfer_zvu5c(2);
                this.LyrUgTu = new MLInfer_zvu5c(2);
                break;
            case 4:
                this.ADIKda = null;
                this.AAWjF6fH = new UI_Q0IZm(28, this);
                this.QVd7WzeM = new Object();
                break;
            case 7:
                this.ADIKda = null;
                this.AAWjF6fH = null;
                this.QVd7WzeM = null;
                this.ETXmI = null;
                this.yzolvGg = null;
                this.LyrUgTu = x91.yzolvGg;
                break;
            default:
                this.ADIKda = new int[]{2131165301, 2131165299, 2131165225};
                this.AAWjF6fH = new int[]{2131165249, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                this.QVd7WzeM = new int[]{2131165298, 2131165300, 2131165242, R.drawable.abc_text_cursor_material, 2131165295, 2131165296, 2131165297};
                this.ETXmI = new int[]{2131165274, R.drawable.abc_cab_background_internal_bg, 2131165273};
                this.yzolvGg = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                this.LyrUgTu = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                break;
        }
    }

    public static LayerDrawable ezDzCv6(Graphics_nAxM6B naxm6b, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable ul9uLJUM = naxm6b.ul9uLJUM(context, R.drawable.abc_star_black_48dp);
        Drawable ul9uLJUM2 = naxm6b.ul9uLJUM(context, R.drawable.abc_star_half_black_48dp);
        if ((ul9uLJUM instanceof BitmapDrawable) && ul9uLJUM.getIntrinsicWidth() == dimensionPixelSize && ul9uLJUM.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) ul9uLJUM;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            ul9uLJUM.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            ul9uLJUM.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((ul9uLJUM2 instanceof BitmapDrawable) && ul9uLJUM2.getIntrinsicWidth() == dimensionPixelSize && ul9uLJUM2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) ul9uLJUM2;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            ul9uLJUM2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            ul9uLJUM2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean f6rOkeW(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static void pCMOplmOO(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter UgSSdblux;
        int[] iArr = Graphics_PHrPX.f6rOkeW;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = Graphics_R9YrybDi.whjgU;
        }
        PorterDuff.Mode mode2 = Graphics_R9YrybDi.whjgU;
        synchronized (Graphics_R9YrybDi.class) {
            UgSSdblux = Graphics_nAxM6B.UgSSdblux(i, mode);
        }
        mutate.setColorFilter(UgSSdblux);
    }

    public static ColorStateList whjgU(Context context, int i) {
        int ezDzCv6 = UI_WmlQyx.ezDzCv6(context, R.attr.colorControlHighlight);
        int whjgU = UI_WmlQyx.whjgU(context, R.attr.colorButtonNormal);
        int[] iArr = UI_WmlQyx.whjgU;
        int[] iArr2 = UI_WmlQyx.ul9uLJUM;
        int whjgU2 = BV1igo.whjgU(ezDzCv6, i);
        return new ColorStateList(new int[][]{iArr, iArr2, UI_WmlQyx.ezDzCv6, UI_WmlQyx.UgSSdblux}, new int[]{whjgU, whjgU2, BV1igo.whjgU(ezDzCv6, i), i});
    }

    public void AAWjF6fH(bCrQ6rI8 bcrq6ri8, b8uCqkl b8ucqkl) {
        ByteBuffer byteBuffer;
        GLRender_eiF65DCY eif65dcy = (GLRender_eiF65DCY) this.ADIKda;
        ByteBuffer w1oFEcp8 = EffectDef_vg0.w1oFEcp8(b8ucqkl.ezDzCv6.length);
        byte[] bArr = b8ucqkl.ezDzCv6;
        EffectDef_vg0.LjzdkTaiR(w1oFEcp8, bArr, bArr.length);
        if (bcrq6ri8.ul9uLJUM == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            bcrq6ri8.ul9uLJUM = iArr[0];
            bcrq6ri8.l844Z = 0;
            bcrq6ri8.UgSSdblux = 0;
        }
        GLRender_iAknp iaknp = eif65dcy.f6rOkeW;
        int i = bcrq6ri8.ul9uLJUM;
        iaknp.getClass();
        GLES20.glBindTexture(3553, i);
        GLES20.glPixelStorei(3317, 1);
        int i2 = bcrq6ri8.l844Z;
        int i3 = b8ucqkl.f6rOkeW;
        if (i2 == i3) {
            int i4 = bcrq6ri8.UgSSdblux;
            byteBuffer = w1oFEcp8;
            int i5 = b8ucqkl.whjgU;
            if (i4 == i5) {
                GLES20.glTexSubImage2D(3553, 0, 0, 0, i3, i5, 6406, 5121, byteBuffer);
                GLES20.glPixelStorei(3317, 4);
            }
        } else {
            byteBuffer = w1oFEcp8;
        }
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        eif65dcy.ul9uLJUM(6406, b8ucqkl.f6rOkeW, b8ucqkl.whjgU, 6406, 5121, byteBuffer);
        bcrq6ri8.l844Z = b8ucqkl.f6rOkeW;
        bcrq6ri8.UgSSdblux = b8ucqkl.whjgU;
        GLES20.glPixelStorei(3317, 4);
    }

    public void ADIKda() {
        ((MLInfer_zvu5c) this.ADIKda).whjgU();
        ((MLInfer_zvu5c) this.AAWjF6fH).whjgU();
        ((MLInfer_zvu5c) this.QVd7WzeM).whjgU();
        ((MLInfer_zvu5c) this.ETXmI).whjgU();
        ((MLInfer_zvu5c) this.yzolvGg).whjgU();
        ((MLInfer_zvu5c) this.LyrUgTu).whjgU();
    }

    @Override // defpackage.hm0
    public Object ETXmI() {
        x00 x00Var;
        synchronized (this) {
            x00Var = (x00) this.yzolvGg;
        }
        return x00Var;
    }

    public void HFMOOd6dn(long j, long j2, boolean Ads_z) {
        ((MLInfer_zvu5c) this.ADIKda).ezDzCv6();
        if (!Ads_z) {
            ((MLInfer_zvu5c) this.QVd7WzeM).ezDzCv6();
        }
        MLInfer_zvu5c zvu5cVar = (MLInfer_zvu5c) this.ETXmI;
        gUgBW1mY gugbw1my = (gUgBW1mY) zvu5cVar.AAWjF6fH;
        gugbw1my.DeqBrqJkz();
        try {
            zvu5cVar.ADIKda += j2;
            gugbw1my.A05T2PMh();
            MLInfer_zvu5c zvu5cVar2 = (MLInfer_zvu5c) this.yzolvGg;
            zvu5cVar2.getClass();
            gugbw1my = (gUgBW1mY) zvu5cVar2.AAWjF6fH;
            gugbw1my.DeqBrqJkz();
            try {
                zvu5cVar2.ADIKda = Math.max(zvu5cVar2.ADIKda, j2);
                gugbw1my.A05T2PMh();
                MLInfer_zvu5c zvu5cVar3 = (MLInfer_zvu5c) this.LyrUgTu;
                zvu5cVar3.getClass();
                ((gUgBW1mY) zvu5cVar3.AAWjF6fH).DeqBrqJkz();
                try {
                    zvu5cVar3.ADIKda = Math.max(zvu5cVar3.ADIKda, j);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public z9 K9OlLG(da daVar) {
        synchronized (this.QVd7WzeM) {
            if (((ea) this.LyrUgTu) == null) {
                return new z9(null, false, false, 0L, false);
            }
            try {
                boolean nccOKIk2y = ((Ads_ca) this.ETXmI).nccOKIk2y();
                ea eaVar = (ea) this.LyrUgTu;
                if (nccOKIk2y) {
                    Parcel ZcicS = eaVar.ZcicS();
                    o8.ezDzCv6(ZcicS, daVar);
                    Parcel ofb4fG = eaVar.ofb4fG(ZcicS, 2);
                    z9 z9Var = (z9) o8.whjgU(ofb4fG, z9.CREATOR);
                    ofb4fG.recycle();
                    return z9Var;
                }
                Parcel ZcicS2 = eaVar.ZcicS();
                o8.ezDzCv6(ZcicS2, daVar);
                Parcel ofb4fG2 = eaVar.ofb4fG(ZcicS2, 1);
                z9 z9Var2 = (z9) o8.whjgU(ofb4fG2, z9.CREATOR);
                ofb4fG2.recycle();
                return z9Var2;
            } catch (RemoteException unused) {
                int i = s90.whjgU;
                s90.l844Z();
                return new z9(null, false, false, 0L, false);
            }
        }
    }

    public void LjzdkTaiR() {
        Ads_ca caVar;
        synchronized (this.QVd7WzeM) {
            if (((Context) this.yzolvGg) != null && ((Ads_ca) this.ETXmI) == null) {
                UI_ld9AgrP2i ld9agrp2i = new UI_ld9AgrP2i(23, this);
                gUgBW1mY gugbw1my = new gUgBW1mY(20, this);
                synchronized (this) {
                    caVar = new Ads_ca((Context) this.yzolvGg, h32.YjE2wtb2.rGxYDgGQl.l844Z(), ld9agrp2i, gugbw1my, 0);
                }
                this.ETXmI = caVar;
                caVar.yzolvGg();
            }
        }
    }

    public void LyrUgTu(Context context) {
        if (context == null) {
            return;
        }
        synchronized (this.QVd7WzeM) {
            try {
                if (((Context) this.yzolvGg) != null) {
                    return;
                }
                this.yzolvGg = context.getApplicationContext();
                qc qcVar = PoseTrack_tc.Ny6pvGCir;
                g5 g5Var = g5.l844Z;
                if (((Boolean) g5Var.ezDzCv6.f6rOkeW(qcVar)).booleanValue()) {
                    LjzdkTaiR();
                } else {
                    if (((Boolean) g5Var.ezDzCv6.f6rOkeW(PoseTrack_tc.kiikVHx)).booleanValue()) {
                        h32.YjE2wtb2.HFMOOd6dn.AAWjF6fH(new y9(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public y91 O6GpiiET() {
        if (((Integer) this.ADIKda) == null) {
            Analytics_BvM6dqV.QVd7WzeM("AES key size Net_is not set");
            return null;
        }
        if (((Integer) this.AAWjF6fH) == null) {
            Analytics_BvM6dqV.QVd7WzeM("HMAC key size Net_is not set");
            return null;
        }
        if (((Integer) this.QVd7WzeM) == null) {
            Analytics_BvM6dqV.QVd7WzeM("iv size Net_is not set");
            return null;
        }
        Integer num = (Integer) this.ETXmI;
        if (num == null) {
            Analytics_BvM6dqV.QVd7WzeM("tag size Net_is not set");
            return null;
        }
        if (((w91) this.yzolvGg) == null) {
            Analytics_BvM6dqV.QVd7WzeM("hash type Net_is not set");
            return null;
        }
        int intValue = num.intValue();
        w91 w91Var = (w91) this.yzolvGg;
        if (w91Var == w91.QVd7WzeM) {
            if (intValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (w91Var == w91.ETXmI) {
            if (intValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (w91Var == w91.yzolvGg) {
            if (intValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (w91Var == w91.LyrUgTu) {
            if (intValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (w91Var != w91.wZgCypW) {
                Analytics_BvM6dqV.QVd7WzeM("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (intValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new y91(((Integer) this.ADIKda).intValue(), ((Integer) this.AAWjF6fH).intValue(), ((Integer) this.QVd7WzeM).intValue(), ((Integer) this.ETXmI).intValue(), (x91) this.LyrUgTu, (w91) this.yzolvGg);
    }

    public void QVd7WzeM(int i) {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.ADIKda = Integer.valueOf(i);
    }

    @Override // defpackage.UI_jt0
    /* renamed from: UgSSdblux */
    public void mo10UgSSdblux() {
        if (((AtomicBoolean) this.LyrUgTu).get()) {
            ((p10) this.AAWjF6fH).wZgCypW();
            d40 d40Var = (d40) this.QVd7WzeM;
            synchronized (d40Var) {
                d40Var.jjkMY231E(un.rGxYDgGQl);
            }
        }
    }

    @Override // defpackage.hm0
    public h2YQEP VqSO4Lt(MediaCodec_y40 y40Var, gm0 gm0Var) {
        synchronized (this) {
            ev ezDzCv6 = gm0Var.ezDzCv6((fm0) y40Var.QVd7WzeM);
            xl0 xl0Var = new xl0((String) this.ETXmI);
            switch (ezDzCv6.f6rOkeW) {
                case 0:
                    ezDzCv6.ul9uLJUM = xl0Var;
                    break;
                default:
                    ezDzCv6.ul9uLJUM = xl0Var;
                    break;
            }
            x00 x00Var = (x00) ezDzCv6.ezDzCv6();
            x00Var.ul9uLJUM();
            x00Var.ul9uLJUM();
            sw1 sw1Var = x00Var.ul9uLJUM().ul9uLJUM;
            if (sw1Var.efpUr != null || sw1Var.rDKpR1 != null) {
                this.yzolvGg = x00Var;
                return ((Analytics_xm) this.ADIKda).wZgCypW(y40Var, gm0Var, x00Var);
            }
            mn0 ul9uLJUM = x00Var.ul9uLJUM();
            sw1 sw1Var2 = ul9uLJUM.ul9uLJUM;
            String str = ul9uLJUM.HFMOOd6dn;
            k52 k52Var = ul9uLJUM.QVd7WzeM;
            Executor executor = (Executor) this.LyrUgTu;
            return PoseTrack_fr1.nxY6Wnl(v71.rj2oTU(((Net_M1A8Hm7) this.AAWjF6fH).l844Z(x00Var)), new Ads_hf0(this, y40Var, new wl0(gm0Var, y40Var, sw1Var2, str, executor, k52Var, null), gm0Var, x00Var, 1), executor);
        }
    }

    public ColorStateList l844Z(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return Timeline_an1.rDKpR1(context, R.color.abc_tint_edittext);
        }
        if (i == 2131165291) {
            return Timeline_an1.rDKpR1(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return whjgU(context, UI_WmlQyx.ezDzCv6(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return whjgU(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return whjgU(context, UI_WmlQyx.ezDzCv6(context, R.attr.colorAccent));
            }
            if (i == 2131165286 || i == R.drawable.abc_spinner_textfield_background_material) {
                return Timeline_an1.rDKpR1(context, R.color.abc_tint_spinner);
            }
            if (f6rOkeW(i, (int[]) this.AAWjF6fH)) {
                return UI_WmlQyx.ul9uLJUM(context, R.attr.colorControlNormal);
            }
            if (f6rOkeW(i, (int[]) this.yzolvGg)) {
                return Timeline_an1.rDKpR1(context, R.color.abc_tint_default);
            }
            if (f6rOkeW(i, (int[]) this.LyrUgTu)) {
                return Timeline_an1.rDKpR1(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return Timeline_an1.rDKpR1(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList ul9uLJUM = UI_WmlQyx.ul9uLJUM(context, R.attr.colorSwitchThumbNormal);
        if (ul9uLJUM == null || !ul9uLJUM.isStateful()) {
            iArr[0] = UI_WmlQyx.whjgU;
            iArr2[0] = UI_WmlQyx.whjgU(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = UI_WmlQyx.l844Z;
            iArr2[1] = UI_WmlQyx.ezDzCv6(context, R.attr.colorControlActivated);
            iArr[2] = UI_WmlQyx.UgSSdblux;
            iArr2[2] = UI_WmlQyx.ezDzCv6(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = UI_WmlQyx.whjgU;
            iArr[0] = iArr3;
            iArr2[0] = ul9uLJUM.getColorForState(iArr3, 0);
            iArr[1] = UI_WmlQyx.l844Z;
            iArr2[1] = UI_WmlQyx.ezDzCv6(context, R.attr.colorControlActivated);
            iArr[2] = UI_WmlQyx.UgSSdblux;
            iArr2[2] = ul9uLJUM.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public void qLct9R1Ik(int i) {
        if (i < 12 || i > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
        }
        this.QVd7WzeM = Integer.valueOf(i);
    }

    public h2YQEP rGxYDgGQl(fo0 fo0Var, MediaCodec_y40 y40Var) {
        x00 x00Var = fo0Var.f6rOkeW;
        this.yzolvGg = x00Var;
        if (fo0Var.ezDzCv6 != null) {
            if (x00Var.UgSSdblux() != null) {
                fo0Var.ezDzCv6.l844Z.rj2oTU(fo0Var.f6rOkeW.UgSSdblux());
            }
            return PoseTrack_fr1.YjE2wtb2(fo0Var.ezDzCv6);
        }
        x00Var.f6rOkeW().HFMOOd6dn = fo0Var.whjgU;
        return ((Analytics_xm) this.ADIKda).wZgCypW(y40Var, null, fo0Var.f6rOkeW);
    }

    public void rj2oTU(int i) {
        if (i < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
        }
        this.ETXmI = Integer.valueOf(i);
    }

    @Override // defpackage.UI_jt0
    /* renamed from: ul9uLJUM */
    public void mo309ul9uLJUM() {
        if (((AtomicBoolean) this.LyrUgTu).get()) {
            ((f10) this.ADIKda).qKXwb9();
        }
    }

    public /* synthetic */ void v1apS() {
        synchronized (this.QVd7WzeM) {
            try {
                Ads_ca caVar = (Ads_ca) this.ETXmI;
                if (caVar == null) {
                    return;
                }
                if (caVar.HFMOOd6dn() || ((Ads_ca) this.ETXmI).ul9uLJUM()) {
                    ((Ads_ca) this.ETXmI).wZgCypW();
                }
                this.ETXmI = null;
                this.LyrUgTu = null;
                Binder.flushPendingCommands();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void wZgCypW(int i) {
        if (i < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
        }
        this.AAWjF6fH = Integer.valueOf(i);
    }

    @Override // defpackage.UI_jt0
    public synchronized void yzolvGg(View view) {
        if (((AtomicBoolean) this.LyrUgTu).compareAndSet(false, true)) {
            ((ox) this.yzolvGg).mGCpGuKJ();
            ((UI_a40) this.ETXmI).zPZt4ZDH(view);
        }
    }

    public GLRender_OJUnVTXYQ(Analytics_xm xmVar, Net_M1A8Hm7 m1A8Hm7, Graphics_o35Jb o35jb, String str, jq jqVar) {
        this.ADIKda = xmVar;
        this.AAWjF6fH = m1A8Hm7;
        this.QVd7WzeM = o35jb;
        this.ETXmI = str;
        this.LyrUgTu = jqVar;
    }

    public GLRender_OJUnVTXYQ(wrznDVW wrzndvw, ArrayList arrayList, Map map, ArrayList arrayList2, ixiNe ixine, ixiNe ixine2) {
        map.getClass();
        this.ADIKda = wrzndvw;
        this.AAWjF6fH = arrayList;
        this.QVd7WzeM = map;
        this.ETXmI = arrayList2;
        this.yzolvGg = ixine;
        this.LyrUgTu = ixine2;
    }
}
