package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class Graphics_Sbnio7rPS extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ float AAWjF6fH;
    public final /* synthetic */ BR5hKZl9 ADIKda;
    public final /* synthetic */ float QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Graphics_Sbnio7rPS(BR5hKZl9 bR5hKZl9, float f, float f2, Skjdi skjdi) {
        super(2, skjdi);
        this.ADIKda = bR5hKZl9;
        this.AAWjF6fH = f;
        this.QVd7WzeM = f2;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        return new Graphics_Sbnio7rPS(this.ADIKda, this.AAWjF6fH, this.QVd7WzeM, skjdi);
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        return ((Graphics_Sbnio7rPS) create((umLoksz) obj, (Skjdi) obj2)).invokeSuspend(RHta768t.f6rOkeW);
    }

    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        UI_s6jImW7A.rGxYDgGQl(obj);
        bDB2c bdb2c = (bDB2c) this.ADIKda;
        float f = this.AAWjF6fH;
        float f2 = this.QVd7WzeM;
        Bitmap u7AVZt5 = EffectDef_vg0.u7AVZt5(2048, bdb2c.whjgU);
        if (u7AVZt5 == null) {
            return null;
        }
        try {
            int width = u7AVZt5.getWidth();
            int height = u7AVZt5.getHeight();
            if (width > 0 && height > 0) {
                int max = Math.max(1, (int) Math.ceil(Math.max(width, height) / 1024.0f));
                int i = ((width + max) - 1) / max;
                int i2 = ((height + max) - 1) / max;
                byte[] bArr = new byte[i * i2];
                int[] iArr = new int[width];
                for (int i3 = 0; i3 < height; i3++) {
                    u7AVZt5.getPixels(iArr, 0, width, 0, i3, width, 1);
                    int i4 = (i3 / max) * i;
                    if (u7AVZt5.hasAlpha()) {
                        for (int i5 = 0; i5 < width; i5++) {
                            int i6 = iArr[i5] >>> 24;
                            int i7 = (i5 / max) + i4;
                            if (i6 > (bArr[i7] & 255)) {
                                bArr[i7] = (byte) i6;
                            }
                        }
                    } else {
                        for (int Ads_i8 = 0; Ads_i8 < width; Ads_i8++) {
                            bArr[(Ads_i8 / max) + i4] = -1;
                        }
                    }
                }
                pWy55fb pwy55fb = new pWy55fb(i, i2, bArr, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, f / i, f2 / i2);
                u7AVZt5.recycle();
                return pwy55fb;
            }
            return null;
        } finally {
            u7AVZt5.recycle();
        }
    }
}
