package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* loaded from: classes.dex */
public final class Graphics_d9KP7Em extends UI_wm1 {
    public IconCompat AAWjF6fH;
    public boolean ETXmI;
    public IconCompat QVd7WzeM;

    @Override // defpackage.UI_wm1
    public final String Rp8Yo() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }

    @Override // defpackage.UI_wm1
    public final void soZGydHlB(UI_ktUO5n5xH ktuo5n5xh) {
        Bitmap bitmap;
        Notification.Builder builder = (Notification.Builder) ktuo5n5xh.QVd7WzeM;
        Context context = (Context) ktuo5n5xh.AAWjF6fH;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(null);
        IconCompat iconCompat = this.AAWjF6fH;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                cVPw9t.f6rOkeW(bigContentTitle, iconCompat.l844Z(context));
            } else if (iconCompat.ezDzCv6() == 1) {
                IconCompat iconCompat2 = this.AAWjF6fH;
                int i = iconCompat2.f6rOkeW;
                if (i == -1) {
                    Object obj = iconCompat2.whjgU;
                    bitmap = obj instanceof Bitmap ? (Bitmap) obj : null;
                } else if (i == 1) {
                    bitmap = (Bitmap) iconCompat2.whjgU;
                } else {
                    if (i != 5) {
                        Analytics_hLre3N.UgSSdblux(iconCompat2, "called getBitmap() on ");
                        return;
                    }
                    Bitmap bitmap2 = (Bitmap) iconCompat2.whjgU;
                    int min = (int) (Math.min(bitmap2.getWidth(), bitmap2.getHeight()) * 0.6666667f);
                    Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    Paint paint = new Paint(3);
                    float f = min;
                    float f2 = 0.5f * f;
                    float f3 = 0.9166667f * f2;
                    float f4 = 0.010416667f * f;
                    paint.setColor(0);
                    paint.setShadowLayer(f4, TimelineKeyframeEngine.ezDzCv6, f * 0.020833334f, 1023410176);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.setShadowLayer(f4, TimelineKeyframeEngine.ezDzCv6, TimelineKeyframeEngine.ezDzCv6, 503316480);
                    canvas.drawCircle(f2, f2, f3, paint);
                    paint.clearShadowLayer();
                    paint.setColor(-16777216);
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                    Matrix matrix = new Matrix();
                    matrix.setTranslate((-(bitmap2.getWidth() - min)) / 2.0f, (-(bitmap2.getHeight() - min)) / 2.0f);
                    bitmapShader.setLocalMatrix(matrix);
                    paint.setShader(bitmapShader);
                    canvas.drawCircle(f2, f2, f3, paint);
                    canvas.setBitmap(null);
                    bitmap = createBitmap;
                }
                bigContentTitle = bigContentTitle.bigPicture(bitmap);
            }
        }
        if (this.ETXmI) {
            IconCompat iconCompat3 = this.QVd7WzeM;
            if (iconCompat3 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                uDg0Es.f6rOkeW(bigContentTitle, iconCompat3.l844Z(context));
            }
        }
        if (Build.VERSION.SDK_INT >= 31) {
            cVPw9t.ezDzCv6(bigContentTitle, false);
            cVPw9t.whjgU(bigContentTitle, null);
        }
    }
}
