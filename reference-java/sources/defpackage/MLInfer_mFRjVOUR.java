package defpackage;

import android.content.Context;
import com.alluka.keyflawx.auth.AccountPolicyManager;
import com.google.mediapipe.framework.image.ByteBufferExtractor;
import com.google.mediapipe.framework.image.MPImage;
import com.google.mediapipe.tasks.core.BaseOptions;
import com.google.mediapipe.tasks.vision.interactivesegmenter.InteractiveSegmenter;
import java.Ads_io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class MLInfer_mFRjVOUR implements YZf6FGvH {
    public final InteractiveSegmenter f6rOkeW;

    public MLInfer_mFRjVOUR(Context context) {
        InputStream open = context.getAssets().open("roto/magic_touch.tflite");
        try {
            open.getClass();
            byte[] hRCPsn = EffectDef_wMIEmhTEE.hRCPsn(open);
            open.close();
            ByteBuffer order = ByteBuffer.allocateDirect(hRCPsn.length).order(ByteOrder.nativeOrder());
            order.put(hRCPsn).rewind();
            InteractiveSegmenter createFromOptions = InteractiveSegmenter.createFromOptions(context, InteractiveSegmenter.InteractiveSegmenterOptions.builder().setBaseOptions(BaseOptions.builder().setModelAssetBuffer(order).build()).setOutputConfidenceMasks(true).setOutputCategoryMask(false).build());
            createFromOptions.getClass();
            this.f6rOkeW = createFromOptions;
        } finally {
        }
    }

    public final float[] f6rOkeW(MPImage mPImage, InteractiveSegmenter.RegionOfInterest regionOfInterest, int i, int i2) {
        List<MPImage> orElse;
        if (!AccountPolicyManager.isFeatureAllowed("ai_roto") || (orElse = this.f6rOkeW.segment(mPImage, regionOfInterest).confidenceMasks().orElse(null)) == null || orElse.isEmpty()) {
            return null;
        }
        MPImage mPImage2 = orElse.get(orElse.size() - 1);
        try {
            int width = mPImage2.getWidth();
            int height = mPImage2.getHeight();
            FloatBuffer asFloatBuffer = ByteBufferExtractor.extract(mPImage2).order(ByteOrder.nativeOrder()).asFloatBuffer();
            int i3 = width * height;
            float[] fArr = new float[i3];
            asFloatBuffer.get(fArr, 0, Math.min(i3, asFloatBuffer.remaining()));
            if (width == i && height == i2) {
                return fArr;
            }
            float[] fArr2 = new float[i * i2];
            float f = width / i;
            float f2 = height / i2;
            for (int i4 = 0; i4 < i2; i4++) {
                for (int i5 = 0; i5 < i; i5++) {
                    fArr2[(i4 * i) + i5] = Timeline_lEaEuxc.K9OlLG(fArr, width, height, ((i5 + 0.5f) * f) - 0.5f, ((i4 + 0.5f) * f2) - 0.5f);
                }
            }
            Iterator<T> it = orElse.iterator();
            while (it.hasNext()) {
                try {
                    ((MPImage) it.next()).close();
                } catch (Throwable unused) {
                }
            }
            return fArr2;
        } finally {
            Iterator<T> it2 = orElse.iterator();
            while (it2.hasNext()) {
                try {
                    ((MPImage) it2.next()).close();
                } catch (Throwable unused2) {
                }
            }
        }
    }
}
