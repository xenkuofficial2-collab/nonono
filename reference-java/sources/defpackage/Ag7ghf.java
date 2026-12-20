package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.Ads_io.File;
import java.Ads_io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class Ag7ghf extends BitmapEffectRenderer_Merged {
    public static Method O6GpiiET;
    public static Class qLct9R1Ik;
    public static Method rGxYDgGQl;
    public static Constructor rj2oTU;
    public static boolean v1apS;
    public final Constructor ETXmI;
    public final Method K9OlLG;
    public final Method LyrUgTu;
    public final Class QVd7WzeM;
    public final Method VqSO4Lt;
    public final Method wZgCypW;
    public final Method yzolvGg;

    public Ag7ghf() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = oi1me3gJ(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = tGbU5au(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.QVd7WzeM = cls;
        this.ETXmI = constructor;
        this.yzolvGg = method2;
        this.LyrUgTu = method3;
        this.wZgCypW = method4;
        this.K9OlLG = method5;
        this.VqSO4Lt = method;
    }

    public static Method oi1me3gJ(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public static void rinpGNjq6() {
        Method method;
        Class<?> cls;
        Method method2;
        if (v1apS) {
            return;
        }
        v1apS = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            method = null;
            cls = null;
            method2 = null;
        }
        rj2oTU = constructor;
        qLct9R1Ik = cls;
        rGxYDgGQl = method2;
        O6GpiiET = method;
    }

    public static boolean vm8bbaTX(Object obj, String str, int i, boolean Ads_z) {
        rinpGNjq6();
        try {
            return ((Boolean) rGxYDgGQl.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(Ads_z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            MLInfer_w0AmcI.wZgCypW(e);
            return false;
        }
    }

    public final boolean CaRhJh1(Object obj) {
        try {
            return ((Boolean) this.wZgCypW.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface ETXmI(Context context, EOUJD[] eoujdArr, int i) {
        Object obj;
        Typeface QsFrG;
        boolean Ads_z;
        if (eoujdArr.length >= 1) {
            try {
                if (this.yzolvGg != null) {
                    HashMap hashMap = new HashMap();
                    for (EOUJD eoujd : eoujdArr) {
                        if (eoujd.l844Z == 0) {
                            Uri uri = eoujd.f6rOkeW;
                            if (!hashMap.containsKey(uri)) {
                                hashMap.put(uri, PoseTrack_qaKvrPKX.qLct9R1Ik(context, uri));
                            }
                        }
                    }
                    Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                    try {
                        obj = this.ETXmI.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        obj = null;
                    }
                    if (obj != null) {
                        int length = eoujdArr.length;
                        int i2 = 0;
                        boolean z2 = false;
                        while (true) {
                            Method method = this.K9OlLG;
                            if (i2 < length) {
                                EOUJD eoujd2 = eoujdArr[i2];
                                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(eoujd2.f6rOkeW);
                                if (byteBuffer != null) {
                                    try {
                                        Ads_z = ((Boolean) this.LyrUgTu.invoke(obj, byteBuffer, Integer.valueOf(eoujd2.whjgU), null, Integer.valueOf(eoujd2.ezDzCv6), Integer.valueOf(eoujd2.ul9uLJUM ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        Ads_z = false;
                                    }
                                    if (!Ads_z) {
                                        method.invoke(obj, null);
                                        break;
                                    }
                                    z2 = true;
                                }
                                i2++;
                                z2 = z2;
                            } else if (!z2) {
                                method.invoke(obj, null);
                            } else if (CaRhJh1(obj) && (QsFrG = QsFrG(obj)) != null) {
                                return Typeface.create(QsFrG, i);
                            }
                        }
                    }
                } else {
                    int i3 = (i & 1) == 0 ? 400 : 700;
                    boolean z3 = (i & 2) != 0;
                    int i4 = Integer.MAX_VALUE;
                    EOUJD eoujd3 = null;
                    for (EOUJD eoujd4 : eoujdArr) {
                        int abs = (Math.abs(eoujd4.ezDzCv6 - i3) * 2) + (eoujd4.ul9uLJUM == z3 ? 0 : 1);
                        if (eoujd3 == null || i4 > abs) {
                            eoujd3 = eoujd4;
                            i4 = abs;
                        }
                    }
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(eoujd3.f6rOkeW, "r", null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(eoujd3.ezDzCv6).setItalic(eoujd3.ul9uLJUM).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface LyrUgTu(Context context, Resources resources, int i, String str) {
        Object obj;
        if (this.yzolvGg != null) {
            try {
                obj = this.ETXmI.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                obj = null;
            }
            if (obj != null) {
                if (!nRQYckxJL(context, obj, str, 0, -1, -1, null)) {
                    try {
                        this.K9OlLG.invoke(obj, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else if (CaRhJh1(obj)) {
                    return QsFrG(obj);
                }
            }
        } else {
            File LyrUgTu = PoseTrack_qaKvrPKX.LyrUgTu(context);
            if (LyrUgTu != null) {
                try {
                    if (PoseTrack_qaKvrPKX.HFMOOd6dn(LyrUgTu, resources, i)) {
                        return Typeface.createFromFile(LyrUgTu.getPath());
                    }
                    return null;
                } catch (RuntimeException unused3) {
                    return null;
                } finally {
                    LyrUgTu.delete();
                }
            }
        }
        return null;
    }

    @Override // defpackage.BitmapEffectRenderer_Merged
    public final Typeface QVd7WzeM(Context context, OBIHl oBIHl, Resources resources, int i) {
        Object obj;
        fXh7NLQT[] fxh7nlqtArr = oBIHl.f6rOkeW;
        int i2 = 0;
        if (this.yzolvGg == null) {
            rinpGNjq6();
            try {
                Object newInstance = rj2oTU.newInstance(null);
                for (fXh7NLQT fxh7nlqt : fxh7nlqtArr) {
                    File LyrUgTu = PoseTrack_qaKvrPKX.LyrUgTu(context);
                    if (LyrUgTu != null) {
                        try {
                            if (!PoseTrack_qaKvrPKX.HFMOOd6dn(LyrUgTu, resources, fxh7nlqt.UgSSdblux)) {
                                return null;
                            }
                            if (!vm8bbaTX(newInstance, LyrUgTu.getPath(), fxh7nlqt.whjgU, fxh7nlqt.ezDzCv6)) {
                                return null;
                            }
                            LyrUgTu.delete();
                        } catch (RuntimeException unused) {
                            return null;
                        } finally {
                            LyrUgTu.delete();
                        }
                    }
                }
                rinpGNjq6();
                try {
                    Object newInstance2 = Array.newInstance((Class<?>) qLct9R1Ik, 1);
                    Array.set(newInstance2, 0, newInstance);
                    return (Typeface) O6GpiiET.invoke(null, newInstance2);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    MLInfer_w0AmcI.wZgCypW(e);
                    return null;
                }
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
                MLInfer_w0AmcI.wZgCypW(e2);
                return null;
            }
        }
        try {
            obj = this.ETXmI.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused2) {
            obj = null;
        }
        if (obj != null) {
            int length = fxh7nlqtArr.length;
            while (true) {
                if (i2 < length) {
                    fXh7NLQT fxh7nlqt2 = fxh7nlqtArr[i2];
                    Ag7ghf ag7ghf = this;
                    Context context2 = context;
                    if (ag7ghf.nRQYckxJL(context2, obj, fxh7nlqt2.f6rOkeW, fxh7nlqt2.l844Z, fxh7nlqt2.whjgU, fxh7nlqt2.ezDzCv6 ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fxh7nlqt2.ul9uLJUM))) {
                        i2++;
                        this = ag7ghf;
                        context = context2;
                    } else {
                        try {
                            ag7ghf.K9OlLG.invoke(obj, null);
                            break;
                        } catch (IllegalAccessException | InvocationTargetException unused3) {
                        }
                    }
                } else {
                    Ag7ghf ag7ghf2 = this;
                    if (ag7ghf2.CaRhJh1(obj)) {
                        return ag7ghf2.QsFrG(obj);
                    }
                }
            }
        }
        return null;
    }

    public Typeface QsFrG(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.QVd7WzeM, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.VqSO4Lt.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean nRQYckxJL(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.yzolvGg.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method tGbU5au(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
