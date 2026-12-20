package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import java.Ads_io.ByteArrayInputStream;
import java.Ads_io.ByteArrayOutputStream;
import java.Ads_io.File;
import java.Ads_io.FileOutputStream;
import java.Ads_io.InputStream;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Graphics_bJWLYsao extends ml5g8EE implements HZG6iE9 {
    public final /* synthetic */ Context AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ Uri QVd7WzeM;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ Graphics_bJWLYsao(Context context, Uri uri, Skjdi skjdi, int i) {
        super(2, skjdi);
        this.ADIKda = i;
        this.AAWjF6fH = context;
        this.QVd7WzeM = uri;
    }

    @Override // defpackage.NiMjmtpSR
    public final Skjdi create(Object obj, Skjdi skjdi) {
        switch (this.ADIKda) {
            case 0:
                return new Graphics_bJWLYsao(this.AAWjF6fH, this.QVd7WzeM, skjdi, 0);
            case 1:
                return new Graphics_bJWLYsao(this.AAWjF6fH, this.QVd7WzeM, skjdi, 1);
            default:
                return new Graphics_bJWLYsao(this.AAWjF6fH, this.QVd7WzeM, skjdi, 2);
        }
    }

    @Override // defpackage.HZG6iE9
    public final Object invoke(Object obj, Object obj2) {
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        umLoksz umloksz = (umLoksz) obj;
        Skjdi skjdi = (Skjdi) obj2;
        switch (i) {
        }
        return ((Graphics_bJWLYsao) create(umloksz, skjdi)).invokeSuspend(rHta768t);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v19, types: [QE5a2Fq] */
    @Override // defpackage.NiMjmtpSR
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        File file;
        Bitmap bitmap3;
        boolean hasAlpha;
        File file2;
        DataModel_QTFpCLH qTFpCLH;
        Object obj2;
        int read;
        int i = this.ADIKda;
        String str = "modeltex_";
        boolean Ads_z = true;
        File file3 = null;
        Uri uri = this.QVd7WzeM;
        Context context = this.AAWjF6fH;
        switch (i) {
            case 0:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    try {
                        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                        if (openInputStream == null) {
                            return null;
                        }
                        try {
                            byte[] hRCPsn = EffectDef_wMIEmhTEE.hRCPsn(openInputStream);
                            openInputStream.close();
                            rQxAQQ rqxaqq = rQxAQQ.pCMOplmOO;
                            long length = hRCPsn.length;
                            rqxaqq.getClass();
                            rQxAQQ.f6rOkeW(length, 67108864L, "image bytes");
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(hRCPsn);
                            try {
                                QE5a2Fq vm8bbaTX = EffectDef_vg0.vm8bbaTX(byteArrayInputStream);
                                byteArrayInputStream.close();
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inJustDecodeBounds = true;
                                BitmapFactory.decodeByteArray(hRCPsn, 0, hRCPsn.length, options);
                                if (options.outWidth > 0 && options.outHeight > 0) {
                                    int i2 = 1;
                                    while (Math.max(options.outWidth, options.outHeight) / i2 > 4096) {
                                        i2 *= 2;
                                    }
                                    int length2 = hRCPsn.length;
                                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                                    options2.inSampleSize = i2;
                                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(hRCPsn, 0, length2, options2);
                                    if (decodeByteArray == null) {
                                        return null;
                                    }
                                    try {
                                        float min = Math.min(1.0f, 2048.0f / Math.max(decodeByteArray.getWidth(), decodeByteArray.getHeight()));
                                        if (min < 1.0f) {
                                            int width = (int) (decodeByteArray.getWidth() * min);
                                            if (width < 1) {
                                                width = 1;
                                            }
                                            int height = (int) (decodeByteArray.getHeight() * min);
                                            if (height < 1) {
                                                height = 1;
                                            }
                                            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeByteArray, width, height, true);
                                            createScaledBitmap.getClass();
                                            if (createScaledBitmap != decodeByteArray) {
                                                decodeByteArray.recycle();
                                            }
                                            bitmap = createScaledBitmap;
                                        } else {
                                            bitmap = decodeByteArray;
                                        }
                                        try {
                                            if (vm8bbaTX.f6rOkeW()) {
                                                decodeByteArray = bitmap;
                                            } else {
                                                Matrix matrix = new Matrix();
                                                int i3 = vm8bbaTX.f6rOkeW;
                                                if (i3 != 0) {
                                                    matrix.postRotate(i3);
                                                }
                                                if (vm8bbaTX.whjgU) {
                                                    matrix.postScale(-1.0f, 1.0f);
                                                }
                                                decodeByteArray = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                                bitmap2 = bitmap;
                                                try {
                                                    decodeByteArray.getClass();
                                                    if (decodeByteArray != bitmap2) {
                                                        bitmap2.recycle();
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    decodeByteArray = bitmap2;
                                                    decodeByteArray.recycle();
                                                    throw th;
                                                }
                                            }
                                            int width2 = decodeByteArray.getWidth();
                                            int height2 = decodeByteArray.getHeight();
                                            try {
                                                if (width2 > 0 && height2 > 0) {
                                                    float f = width2 / height2;
                                                    if (1.9f <= f && f <= 2.1f) {
                                                        File file4 = new File(context.getFilesDir(), "modeltex_" + UUID.randomUUID() + ".jpg");
                                                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                                                        decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 92, fileOutputStream);
                                                        fileOutputStream.close();
                                                        String absolutePath = file4.getAbsolutePath();
                                                        absolutePath.getClass();
                                                        moqyAYg moqyayg = new moqyAYg(absolutePath, Ads_z, 1.0f, TimelineKeyframeEngine.ezDzCv6);
                                                        decodeByteArray.recycle();
                                                        return moqyayg;
                                                    }
                                                }
                                                decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 92, fileOutputStream);
                                                fileOutputStream.close();
                                                String absolutePath2 = file4.getAbsolutePath();
                                                absolutePath2.getClass();
                                                moqyAYg moqyayg2 = new moqyAYg(absolutePath2, Ads_z, 1.0f, TimelineKeyframeEngine.ezDzCv6);
                                                decodeByteArray.recycle();
                                                return moqyayg2;
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                            Ads_z = false;
                                            File file42 = new File(context.getFilesDir(), "modeltex_" + UUID.randomUUID() + ".jpg");
                                            FileOutputStream fileOutputStream2 = new FileOutputStream(file42);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            bitmap2 = bitmap;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                return null;
                            } catch (Throwable th4) {
                                try {
                                    throw th4;
                                } finally {
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } finally {
                            }
                        }
                    } catch (Exception | OutOfMemoryError unused) {
                        return null;
                    }
                } catch (CancellationException e) {
                    throw e;
                }
            case 1:
                UI_s6jImW7A.rGxYDgGQl(obj);
                try {
                    InputStream openInputStream2 = context.getContentResolver().openInputStream(uri);
                    if (openInputStream2 == null) {
                        return null;
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[16384];
                        long j = 0;
                        while (true) {
                            int read2 = openInputStream2.read(bArr);
                            if (read2 >= 0) {
                                long j2 = j + read2;
                                rQxAQQ.pCMOplmOO.getClass();
                                rQxAQQ.f6rOkeW(j2, 67108864L, "image bytes");
                                byteArrayOutputStream.write(bArr, 0, read2);
                                j = j2;
                                str = str;
                            } else {
                                String str2 = str;
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                openInputStream2.close();
                                if (byteArray == null) {
                                    return null;
                                }
                                rQxAQQ rqxaqq2 = rQxAQQ.pCMOplmOO;
                                long length3 = byteArray.length;
                                rqxaqq2.getClass();
                                rQxAQQ.f6rOkeW(length3, 67108864L, "image bytes");
                                ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(byteArray);
                                try {
                                    file = EffectDef_vg0.vm8bbaTX(byteArrayInputStream2);
                                    byteArrayInputStream2.close();
                                    BitmapFactory.Options options3 = new BitmapFactory.Options();
                                    options3.inJustDecodeBounds = true;
                                    BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options3);
                                    if (options3.outWidth > 0 && options3.outHeight > 0) {
                                        int i4 = 1;
                                        while (Math.max(options3.outWidth, options3.outHeight) / i4 > 4096) {
                                            i4 *= 2;
                                        }
                                        int length4 = byteArray.length;
                                        BitmapFactory.Options options4 = new BitmapFactory.Options();
                                        options4.inSampleSize = i4;
                                        Bitmap decodeByteArray2 = BitmapFactory.decodeByteArray(byteArray, 0, length4, options4);
                                        try {
                                            if (decodeByteArray2 == null) {
                                                return null;
                                            }
                                            try {
                                                float min2 = Math.min(1.0f, 2048.0f / Math.max(decodeByteArray2.getWidth(), decodeByteArray2.getHeight()));
                                                if (min2 < 1.0f) {
                                                    int width3 = (int) (decodeByteArray2.getWidth() * min2);
                                                    if (width3 < 1) {
                                                        width3 = 1;
                                                    }
                                                    int height3 = (int) (decodeByteArray2.getHeight() * min2);
                                                    if (height3 < 1) {
                                                        height3 = 1;
                                                    }
                                                    bitmap3 = Bitmap.createScaledBitmap(decodeByteArray2, width3, height3, true);
                                                    bitmap3.getClass();
                                                    if (bitmap3 != decodeByteArray2) {
                                                        decodeByteArray2.recycle();
                                                    }
                                                } else {
                                                    bitmap3 = decodeByteArray2;
                                                }
                                                try {
                                                    if (file.f6rOkeW()) {
                                                        decodeByteArray2 = bitmap3;
                                                    } else {
                                                        Matrix matrix2 = new Matrix();
                                                        int i5 = file.f6rOkeW;
                                                        if (i5 != 0) {
                                                            matrix2.postRotate(i5);
                                                        }
                                                        if (file.whjgU) {
                                                            matrix2.postScale(-1.0f, 1.0f);
                                                        }
                                                        decodeByteArray2 = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), bitmap3.getHeight(), matrix2, true);
                                                        decodeByteArray2.getClass();
                                                        if (decodeByteArray2 != bitmap3) {
                                                            bitmap3.recycle();
                                                        }
                                                    }
                                                    hasAlpha = decodeByteArray2.hasAlpha();
                                                    file2 = new File(context.getFilesDir(), str2 + UUID.randomUUID() + "." + (hasAlpha ? "png" : "jpg"));
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    decodeByteArray2 = bitmap3;
                                                    decodeByteArray2.recycle();
                                                    throw th;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                            }
                                            try {
                                                FileOutputStream fileOutputStream3 = new FileOutputStream(file2);
                                                try {
                                                    if (!decodeByteArray2.compress(hasAlpha ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 92, fileOutputStream3)) {
                                                        throw new IllegalStateException("Check failed.");
                                                    }
                                                    fileOutputStream3.close();
                                                    String absolutePath3 = file2.getAbsolutePath();
                                                    absolutePath3.getClass();
                                                    tvAmOQAiJ tvamoqaij = new tvAmOQAiJ(0, 0, Token.DO, absolutePath3, "srgb");
                                                    decodeByteArray2.recycle();
                                                    return tvamoqaij;
                                                } catch (Throwable th8) {
                                                }
                                            } catch (Throwable th9) {
                                                th = th9;
                                                decodeByteArray2.recycle();
                                                throw th;
                                            }
                                        } catch (OutOfMemoryError unused2) {
                                            if (file == 0) {
                                                return null;
                                            }
                                            file.delete();
                                            return null;
                                        } catch (CancellationException e2) {
                                            e = e2;
                                            file3 = file;
                                            if (file3 != null) {
                                                file3.delete();
                                            }
                                            throw e;
                                        } catch (Exception unused3) {
                                            if (file == 0) {
                                                return null;
                                            }
                                            file.delete();
                                            return null;
                                        }
                                    }
                                    return null;
                                } finally {
                                }
                            }
                        }
                    } catch (Throwable th10) {
                        try {
                            throw th10;
                        } finally {
                        }
                    }
                } catch (CancellationException e3) {
                    e = e3;
                } catch (Exception unused4) {
                    file = 0;
                } catch (OutOfMemoryError unused5) {
                    file = 0;
                }
                break;
            default:
                UI_s6jImW7A.rGxYDgGQl(obj);
                context.getClass();
                uri.getClass();
                try {
                    InputStream openInputStream3 = context.getContentResolver().openInputStream(uri);
                    if (openInputStream3 != null) {
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[Parser.ARGC_LIMIT];
                            long j3 = 0;
                            while (j3 <= 4194304 && (read = openInputStream3.read(bArr2)) >= 0) {
                                j3 += read;
                                byteArrayOutputStream2.write(bArr2, 0, read);
                            }
                            byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                            openInputStream3.close();
                            qTFpCLH = byteArray2;
                        } finally {
                        }
                    } else {
                        qTFpCLH = null;
                    }
                } catch (Throwable th11) {
                    qTFpCLH = new DataModel_QTFpCLH(th11);
                }
                boolean z2 = qTFpCLH instanceof DataModel_QTFpCLH;
                Object obj3 = qTFpCLH;
                if (z2) {
                    obj3 = null;
                }
                byte[] bArr3 = (byte[]) obj3;
                Hr5Q6MWKd hr5Q6MWKd = Hr5Q6MWKd.ETXmI;
                if (bArr3 == null) {
                    return new NuFyTHO(hr5Q6MWKd);
                }
                if (bArr3.length > 4194304) {
                    return new NuFyTHO(Hr5Q6MWKd.QVd7WzeM);
                }
                try {
                    obj2 = new String(bArr3, ePEtAg9.f6rOkeW);
                } catch (Throwable th12) {
                    obj2 = new DataModel_QTFpCLH(th12);
                }
                String str3 = (String) (obj2 instanceof DataModel_QTFpCLH ? null : obj2);
                if (str3 == null) {
                    return new NuFyTHO(hr5Q6MWKd);
                }
                try {
                    return EffectDef_Vc02bE4.wZgCypW(str3);
                } catch (Throwable unused6) {
                    return new NuFyTHO(hr5Q6MWKd);
                }
        }
    }
}
