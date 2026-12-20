package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.Ads_io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class AMlAeY extends BitmapEffectRenderer_Merged {
    public static int QsFrG(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    public static Font nRQYckxJL(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int QsFrG = QsFrG(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int QsFrG2 = QsFrG(fontStyle, font2.getStyle());
            if (QsFrG2 < QsFrG) {
                font = font2;
                QsFrG = QsFrG2;
            }
        }
        return font;
    }

    public static FontFamily vm8bbaTX(EOUJD[] eoujdArr, ContentResolver contentResolver) {
        int i;
        ParcelFileDescriptor openFileDescriptor;
        int length = eoujdArr.length;
        FontFamily.Builder builder = null;
        while (i < length) {
            EOUJD eoujd = eoujdArr[i];
            try {
                openFileDescriptor = contentResolver.openFileDescriptor(eoujd.f6rOkeW, "r", null);
            } catch (IOException unused) {
                continue;
            }
            if (openFileDescriptor == null) {
                i = openFileDescriptor == null ? i + 1 : 0;
            } else {
                try {
                    Font build = new Font.Builder(openFileDescriptor).setWeight(eoujd.ezDzCv6).setSlant(eoujd.ul9uLJUM ? 1 : 0).setTtcIndex(eoujd.whjgU).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (Throwable th) {
                    try {
                        openFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            openFileDescriptor.close();
        }
        if (builder == null) {
            return null;
        }
        return builder.build();
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface ETXmI(Context context, EOUJD[] eoujdArr, int i) {
        try {
            FontFamily vm8bbaTX = vm8bbaTX(eoujdArr, context.getContentResolver());
            if (vm8bbaTX == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(vm8bbaTX).setStyle(nRQYckxJL(vm8bbaTX, i).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface LyrUgTu(Context context, Resources resources, int i, String str) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface QVd7WzeM(Context context, OBIHl oBIHl, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (fXh7NLQT fxh7nlqt : oBIHl.f6rOkeW) {
                try {
                    Font build = new Font.Builder(resources, fxh7nlqt.UgSSdblux).setWeight(fxh7nlqt.whjgU).setSlant(fxh7nlqt.ezDzCv6 ? 1 : 0).setTtcIndex(fxh7nlqt.l844Z).setFontVariationSettings(fxh7nlqt.ul9uLJUM).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(nRQYckxJL(build2, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface yzolvGg(Context context, List list, int i) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily vm8bbaTX = vm8bbaTX((EOUJD[]) list.get(0), contentResolver);
            if (vm8bbaTX == null) {
                return null;
            }
            Typeface.CustomFallbackBuilder customFallbackBuilder = new Typeface.CustomFallbackBuilder(vm8bbaTX);
            for (int i2 = 1; i2 < list.size(); i2++) {
                FontFamily vm8bbaTX2 = vm8bbaTX((EOUJD[]) list.get(i2), contentResolver);
                if (vm8bbaTX2 != null) {
                    customFallbackBuilder.addCustomFallback(vm8bbaTX2);
                }
            }
            return customFallbackBuilder.setStyle(nRQYckxJL(vm8bbaTX, i).getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }
}
