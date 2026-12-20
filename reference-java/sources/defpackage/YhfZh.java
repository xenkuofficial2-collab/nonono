package defpackage;

import android.graphics.Rect;
import android.media.Image;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final /* synthetic */ class YhfZh implements HZG6iE9 {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ YhfZh(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i;
        Image image = (Image) obj;
        int intValue = ((Integer) obj2).intValue();
        image.getClass();
        int format = image.getFormat();
        int i2 = 0;
        if (format == 35) {
            i = 0;
        } else {
            if (format != 54) {
                return null;
            }
            i = 1;
        }
        Rect cropRect = image.getCropRect();
        int width = cropRect.width();
        int height = cropRect.height();
        float min = Math.min(1.0f, this.ADIKda / Math.max(width, height));
        float f = width;
        int round = Math.round(f * min);
        if (round < 1) {
            round = 1;
        }
        float f2 = height;
        int round2 = Math.round(min * f2);
        if (round2 < 1) {
            round2 = 1;
        }
        if (round < 16 || round2 < 16) {
            return null;
        }
        Image.Plane plane = image.getPlanes()[0];
        Image.Plane plane2 = image.getPlanes()[1];
        Image.Plane plane3 = image.getPlanes()[2];
        plane.getClass();
        byte[] WfEYtijf = Graphics_k91.WfEYtijf(plane);
        plane2.getClass();
        byte[] WfEYtijf2 = Graphics_k91.WfEYtijf(plane2);
        plane3.getClass();
        byte[] WfEYtijf3 = Graphics_k91.WfEYtijf(plane3);
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        int rowStride2 = plane2.getRowStride();
        int pixelStride2 = plane2.getPixelStride();
        int rowStride3 = plane3.getRowStride();
        int pixelStride3 = plane3.getPixelStride();
        int[] iArr = new int[round * round2];
        float f3 = f / round;
        float f4 = f2 / round2;
        float f5 = 1.0f / (f3 * f4);
        while (i2 < round2) {
            int i3 = intValue;
            int i4 = 0;
            while (i4 < round) {
                float f6 = f5;
                float UI_f7 = cropRect.left;
                float f8 = (i4 * f3) + UI_f7;
                int i5 = i4;
                int i6 = i5 + 1;
                float Ads_f9 = f3;
                float f10 = (i6 * Ads_f9) + UI_f7;
                float f11 = cropRect.top;
                float f12 = (i2 * f4) + f11;
                int i7 = i2;
                float f13 = ((i7 + 1) * f4) + f11;
                float f14 = f4;
                int Ads_i8 = (int) f12;
                int UI_i9 = round2;
                int ceil = (int) Math.ceil(f13);
                int i10 = cropRect.bottom;
                if (ceil > i10) {
                    ceil = i10;
                }
                float f15 = 0.0f;
                int i11 = Ads_i8;
                int i12 = round;
                while (i11 < ceil) {
                    float f16 = i11;
                    int i13 = ceil;
                    float min2 = Math.min(f13, f16 + 1.0f) - Math.max(f12, f16);
                    int i14 = i11 * rowStride;
                    float f17 = f12;
                    int i15 = (int) f8;
                    int i16 = i11;
                    byte[] bArr = WfEYtijf2;
                    int ceil2 = (int) Math.ceil(f10);
                    int i17 = cropRect.right;
                    if (ceil2 > i17) {
                        ceil2 = i17;
                    }
                    float f18 = f15;
                    while (i15 < ceil2) {
                        Rect rect = cropRect;
                        float f19 = i15;
                        float f20 = f13;
                        float min3 = Math.min(f10, f19 + 1.0f) - Math.max(f8, f19);
                        int i18 = i15;
                        if (H6OWkXZ5h.l844Z(i15, pixelStride, i14, i) < WfEYtijf.length) {
                            f18 = v9PYFr2V.wG8XtF(WfEYtijf[r3] & 255, min3, min2, f18);
                        }
                        i15 = i18 + 1;
                        cropRect = rect;
                        f13 = f20;
                    }
                    i11 = i16 + 1;
                    f15 = f18;
                    ceil = i13;
                    f12 = f17;
                    WfEYtijf2 = bArr;
                }
                Rect rect2 = cropRect;
                byte[] bArr2 = WfEYtijf2;
                float f21 = f15 * f6;
                int i19 = (int) ((f8 + f10) * 0.25f);
                int i20 = (int) ((f12 + f13) * 0.25f);
                int l844Z = H6OWkXZ5h.l844Z(i19, pixelStride2, i20 * rowStride2, i);
                int l844Z2 = H6OWkXZ5h.l844Z(i19, pixelStride3, i20 * rowStride3, i);
                int length = bArr2.length;
                int DataModel_i21 = Token.CATCH;
                float f22 = (l844Z < length ? bArr2[l844Z] & 255 : 128) - 128.0f;
                if (l844Z2 < WfEYtijf3.length) {
                    DataModel_i21 = WfEYtijf3[l844Z2] & 255;
                }
                float f23 = DataModel_i21 - 128.0f;
                float f24 = (f21 - 16.0f) * 1.164f;
                iArr[(i7 * i12) + i5] = (EffectDef_p54LN8d.Nz1TwXGk((int) ((f24 - (0.392f * f22)) - (f23 * 0.813f)), 0, 255) << 8) | (EffectDef_p54LN8d.Nz1TwXGk((int) ((1.596f * f23) + f24), 0, 255) << 16) | EffectDef_p54LN8d.Nz1TwXGk((int) ((f22 * 2.017f) + f24), 0, 255);
                WfEYtijf2 = bArr2;
                f5 = f6;
                i4 = i6;
                f3 = Ads_f9;
                f4 = f14;
                i2 = i7;
                round2 = UI_i9;
                round = i12;
                cropRect = rect2;
            }
            i2++;
            intValue = i3;
            f4 = f4;
            cropRect = cropRect;
        }
        int i22 = round2;
        int i23 = round;
        int i24 = (((intValue / 90) % 4) + 4) % 4;
        if (i24 == 0) {
            return new XaeDjnlqw(iArr, i23, i22);
        }
        int i25 = i24 % 2;
        int i26 = i25 == 1 ? i22 : i23;
        int i27 = i25 == 1 ? i23 : i22;
        int[] iArr2 = new int[i26 * i27];
        for (int i28 = 0; i28 < i27; i28++) {
            for (int i29 = 0; i29 < i26; i29++) {
                DataModel_yluye yluyeVar = i24 != 1 ? i24 != 2 ? new DataModel_yluye(Integer.valueOf((i23 - 1) - i28), Integer.valueOf(i29)) : new DataModel_yluye(Integer.valueOf((i23 - 1) - i29), Integer.valueOf((i22 - 1) - i28)) : new DataModel_yluye(Integer.valueOf(i28), Integer.valueOf((i22 - 1) - i29));
                iArr2[(i28 * i26) + i29] = iArr[(((Number) yluyeVar.AAWjF6fH).intValue() * i23) + ((Number) yluyeVar.ADIKda).intValue()];
            }
        }
        return new XaeDjnlqw(iArr2, i26, i27);
    }
}
