package defpackage;

import android.graphics.Bitmap;
import java.Ads_io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final /* synthetic */ class Graphics_DiI5B extends igZqu implements dLG4I {
    public static final Graphics_DiI5B VqSO4Lt = new Graphics_DiI5B(1, EffectDef_q6Jrxn.class, "encodeModelPng", "encodeModelPng(Lcom/angkin/keyflow/model3d/DecodedModelImage;)[B", 1);

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        lSDO98 lsdo98 = (lSDO98) obj;
        lsdo98.getClass();
        Bitmap createBitmap = Bitmap.createBitmap(lsdo98.f6rOkeW, lsdo98.whjgU, Bitmap.Config.ARGB_8888);
        createBitmap.getClass();
        try {
            createBitmap.setPremultiplied(false);
            createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(lsdo98.ezDzCv6));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (!createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                throw new ryLm9ErVE(ODAl9zR2E.K9OlLG, null, null, 6);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            return byteArray;
        } finally {
            createBitmap.recycle();
        }
    }
}
