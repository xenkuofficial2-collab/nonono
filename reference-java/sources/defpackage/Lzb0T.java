package defpackage;

import android.graphics.Rect;
import android.media.Image;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class Lzb0T implements HZG6iE9 {
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Lzb0T(int i) {
        this.ADIKda = i;
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2 = this.ADIKda;
        int i3 = 131070;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        int i4 = 0;
        float f = TimelineKeyframeEngine.ezDzCv6;
        switch (i2) {
            case 0:
                long longValue = ((Long) obj).longValue();
                long longValue2 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB = QmoEz5.f6rOkeW;
                return QmoEz5.ul9uLJUM(Timeline_xsf5Ve8AE.ezDzCv6(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.v1apS(WelpCxzvB.BLUR, QmoEz5.whjgU)), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8193, 65535).ADIKda(ixQaRVkBD.BLUR_X, 30.0f).ADIKda(ixQaRVkBD.BLUR_Y, 30.0f), longValue, longValue2, true);
            case 1:
                long longValue3 = ((Long) obj).longValue();
                long longValue4 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB2 = QmoEz5.f6rOkeW;
                return QmoEz5.ul9uLJUM(new Timeline_xsf5Ve8AE(null, null, zGxO7C.AE, OfhZnUJa.f6rOkeW(new OfhZnUJa(i3, MediaCodec_L8WylxF6.O6GpiiET(WelpCxzvB.CHARACTER_OFFSET)), null, false, null, null, false, null, null, null, null, true, null, false, null, null, false, null, null, 130559), -97).ADIKda(ixQaRVkBD.SEL_RANDOM_SEED, 7.0f).ADIKda(ixQaRVkBD.CHAR_OFFSET, 25.0f).ADIKda(ixQaRVkBD.SEL_SMOOTHNESS, TimelineKeyframeEngine.ezDzCv6), longValue3, longValue4, false);
            case 2:
                long longValue5 = ((Long) obj).longValue();
                long longValue6 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB3 = QmoEz5.f6rOkeW;
                return Timeline_xsf5Ve8AE.ezDzCv6(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.v1apS(WelpCxzvB.TRACKING, QmoEz5.whjgU)), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 60.0f, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -4202497, 65535).AAWjF6fH(ixQaRVkBD.SEL_AMOUNT, vgE25n5N.s58UT5AXy(new AXn6vn2N[]{QmoEz5.whjgU(longValue5, 100.0f), QmoEz5.whjgU(longValue6, TimelineKeyframeEngine.ezDzCv6)}));
            case 3:
                long longValue7 = ((Long) obj).longValue();
                long longValue8 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB4 = QmoEz5.f6rOkeW;
                return QmoEz5.ul9uLJUM(Timeline_xsf5Ve8AE.ezDzCv6(new Timeline_xsf5Ve8AE(null, null, zGxO7C.AE, OfhZnUJa.f6rOkeW(new OfhZnUJa(i3, MediaCodec_L8WylxF6.v1apS(WelpCxzvB.ROTATION, QmoEz5.whjgU)), null, true, null, null, false, null, null, null, null, false, null, false, null, null, false, null, null, 131069), -97), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -90.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1056769, 65535), longValue7, longValue8, true);
            case 4:
                long longValue9 = ((Long) obj).longValue();
                long longValue10 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB5 = QmoEz5.f6rOkeW;
                return QmoEz5.ul9uLJUM(Timeline_xsf5Ve8AE.ezDzCv6(new Timeline_xsf5Ve8AE(null, null, zGxO7C.AE, OfhZnUJa.f6rOkeW(new OfhZnUJa(i3, MediaCodec_L8WylxF6.O6GpiiET(QmoEz5.whjgU)), null, false, null, null, false, null, null, null, null, true, null, false, null, null, false, null, null, 130559), -97).ADIKda(ixQaRVkBD.SEL_RANDOM_SEED, 3.0f), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8193, 65535), longValue9, longValue10, true);
            case 5:
                long longValue11 = ((Long) obj).longValue();
                long longValue12 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB6 = QmoEz5.f6rOkeW;
                return QmoEz5.ul9uLJUM(Timeline_xsf5Ve8AE.ezDzCv6(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.v1apS(QmoEz5.f6rOkeW, QmoEz5.whjgU)), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 40.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -40961, 65535), longValue11, longValue12, true);
            case 6:
                long longValue13 = ((Long) obj).longValue();
                long longValue14 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB7 = QmoEz5.f6rOkeW;
                return QmoEz5.ul9uLJUM(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.O6GpiiET(WelpCxzvB.FILL_COLOR)).ADIKda(ixQaRVkBD.FILL_R, 29.0f).ADIKda(ixQaRVkBD.FILL_G, 185.0f).ADIKda(ixQaRVkBD.FILL_B, 84.0f), longValue13, longValue14, true);
            case 7:
                long longValue15 = ((Long) obj).longValue();
                long longValue16 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB8 = QmoEz5.f6rOkeW;
                return QmoEz5.l844Z(Timeline_xsf5Ve8AE.ezDzCv6(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.v1apS(QmoEz5.f6rOkeW, QmoEz5.whjgU)), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, -40.0f, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -40961, 65535).ADIKda(ixQaRVkBD.SEL_END, TimelineKeyframeEngine.ezDzCv6), longValue15, longValue16);
            case 8:
                long longValue17 = ((Long) obj).longValue();
                long longValue18 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB9 = QmoEz5.f6rOkeW;
                return QmoEz5.l844Z(Timeline_xsf5Ve8AE.ezDzCv6(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.v1apS(WelpCxzvB.BLUR, QmoEz5.whjgU)), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8193, 65535).ADIKda(ixQaRVkBD.BLUR_X, 30.0f).ADIKda(ixQaRVkBD.BLUR_Y, 30.0f).ADIKda(ixQaRVkBD.SEL_END, TimelineKeyframeEngine.ezDzCv6), longValue17, longValue18);
            case 9:
                long longValue19 = ((Long) obj).longValue();
                long longValue20 = ((Long) obj2).longValue();
                WelpCxzvB welpCxzvB10 = QmoEz5.f6rOkeW;
                return Timeline_xsf5Ve8AE.ezDzCv6(QmoEz5.f6rOkeW(MediaCodec_L8WylxF6.O6GpiiET(QmoEz5.whjgU)), null, null, null, false, false, null, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, null, null, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, false, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8193, 65535).ADIKda(ixQaRVkBD.SEL_SMOOTHNESS, TimelineKeyframeEngine.ezDzCv6).AAWjF6fH(ixQaRVkBD.SEL_START, vgE25n5N.s58UT5AXy(new AXn6vn2N[]{QmoEz5.ezDzCv6(longValue19, 100.0f), QmoEz5.ezDzCv6(longValue20, TimelineKeyframeEngine.ezDzCv6)}));
            case 10:
                PoseTrack_I5TUgJER i5TUgJER = EffectDef_mkhcLAB.l844Z;
                PoseTrack_A9wpCYS a9wpCYS = (PoseTrack_A9wpCYS) obj;
                int intValue = ((Integer) obj2).intValue();
                if (a9wpCYS.EdgpIq(intValue & 1, (intValue & 3) != 2)) {
                    i5TUgJER.invoke(a9wpCYS, 0);
                } else {
                    a9wpCYS.VIhQS3();
                }
                return rHta768t;
            case 11:
                xPzoRE xpzore = (xPzoRE) obj2;
                return oq9Xze3p.w1oFEcp8(Float.valueOf(xpzore.f6rOkeW.HFMOOd6dn()), Boolean.valueOf(((m2OfPOg7) xpzore.UgSSdblux.getValue()) == m2OfPOg7.ADIKda));
            case 12:
                ((Integer) obj2).getClass();
                qEqgmlb7.whjgU(PoseTrack_m6rBuRHqC.YjE2wtb2(7), (PoseTrack_A9wpCYS) obj);
                return rHta768t;
            case 13:
                return obj;
            case 14:
                if (obj == null) {
                } else {
                    Analytics_hLre3N.K9OlLG();
                }
                return null;
            case 15:
                return (yBbXizK9) obj;
            case 16:
                ((Integer) obj2).getClass();
                PoseTrack_hIZMnwM.whjgU(PoseTrack_m6rBuRHqC.YjE2wtb2(1), (PoseTrack_A9wpCYS) obj);
                return rHta768t;
            case 17:
                Image image = (Image) obj;
                int intValue2 = ((Integer) obj2).intValue();
                image.getClass();
                int format = image.getFormat();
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
                int max = Math.max(1, Math.round(Math.max(width, height) / 960.0f));
                int i5 = width / max;
                int i6 = height / max;
                if (i5 < 16 || i6 < 16) {
                    return null;
                }
                Image.Plane plane = image.getPlanes()[0];
                ByteBuffer buffer = plane.getBuffer();
                int rowStride = plane.getRowStride();
                int pixelStride = plane.getPixelStride();
                float[] fArr = new float[i5 * i6];
                byte[] bArr = new byte[rowStride];
                float[] fArr2 = new float[i5];
                float f2 = max;
                float f3 = 1.0f / ((255.0f * f2) * f2);
                int i7 = 0;
                while (i7 < i6) {
                    Arrays.fill(fArr2, f);
                    int Ads_i8 = i4;
                    while (Ads_i8 < max) {
                        int UI_i9 = ((i7 * max) + cropRect.top + Ads_i8) * rowStride;
                        int i10 = intValue2;
                        int min = Math.min(rowStride, buffer.capacity() - UI_i9);
                        if (min > 0) {
                            buffer.position(UI_i9);
                            buffer.get(bArr, 0, min);
                            int i11 = 0;
                            while (i11 < i5) {
                                float f4 = f3;
                                int i12 = (i11 * max) + cropRect.left;
                                Rect rect = cropRect;
                                ByteBuffer byteBuffer = buffer;
                                int i13 = 0;
                                int i14 = 0;
                                while (i13 < max) {
                                    int i15 = i11;
                                    int u7AVZt5 = x81uH1X.u7AVZt5(i12, i13, pixelStride, i);
                                    if (u7AVZt5 < min) {
                                        i14 += bArr[u7AVZt5] & 255;
                                    }
                                    i13++;
                                    i11 = i15;
                                }
                                int i16 = i11;
                                fArr2[i16] = fArr2[i16] + i14;
                                i11 = i16 + 1;
                                f3 = f4;
                                cropRect = rect;
                                buffer = byteBuffer;
                            }
                        }
                        Ads_i8++;
                        intValue2 = i10;
                        f3 = f3;
                        cropRect = cropRect;
                        buffer = buffer;
                    }
                    int i17 = intValue2;
                    float f5 = f3;
                    Rect rect2 = cropRect;
                    ByteBuffer byteBuffer2 = buffer;
                    int i18 = i7 * i5;
                    for (int i19 = 0; i19 < i5; i19++) {
                        fArr[i18 + i19] = fArr2[i19] * f5;
                    }
                    i7++;
                    intValue2 = i17;
                    f3 = f5;
                    cropRect = rect2;
                    buffer = byteBuffer2;
                    i4 = 0;
                    f = TimelineKeyframeEngine.ezDzCv6;
                }
                buffer.rewind();
                int i20 = (((intValue2 / 90) % 4) + 4) % 4;
                if (i20 == 0) {
                    return new QaVInR(i5, i6, fArr);
                }
                int DataModel_i21 = i20 % 2;
                int i22 = 1;
                int i23 = DataModel_i21 == 1 ? i6 : i5;
                int i24 = DataModel_i21 == 1 ? i5 : i6;
                float[] fArr3 = new float[i23 * i24];
                int i25 = 0;
                while (i25 < i24) {
                    int i26 = 0;
                    while (i26 < i23) {
                        DataModel_yluye yluyeVar = i20 != i22 ? i20 != 2 ? new DataModel_yluye(Integer.valueOf((i5 - 1) - i25), Integer.valueOf(i26)) : new DataModel_yluye(Integer.valueOf((i5 - 1) - i26), Integer.valueOf((i6 - 1) - i25)) : new DataModel_yluye(Integer.valueOf(i25), Integer.valueOf((i6 - 1) - i26));
                        fArr3[(i25 * i23) + i26] = fArr[(((Number) yluyeVar.AAWjF6fH).intValue() * i5) + ((Number) yluyeVar.ADIKda).intValue()];
                        i26++;
                        i22 = 1;
                    }
                    i25++;
                    i22 = 1;
                }
                return new QaVInR(i23, i24, fArr3);
            default:
                Map map = (Map) obj;
                float floatValue = ((Float) obj2).floatValue();
                map.getClass();
                List list = rU4Rk7QB.f6rOkeW;
                return rU4Rk7QB.VqSO4Lt(map, floatValue, 30, false, true);
        }
    }

    public /* synthetic */ Lzb0T(int i, int i2) {
        this.ADIKda = i2;
    }
}
