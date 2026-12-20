package defpackage;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import java.Ads_io.ByteArrayOutputStream;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class Graphics_ni implements Runnable {
    public final /* synthetic */ Net_bTOPMZH AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ Graphics_ni(Net_bTOPMZH btopmzh, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = btopmzh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.ADIKda;
        Net_bTOPMZH btopmzh = this.AAWjF6fH;
        switch (i) {
            case 0:
                btopmzh.getClass();
                ((Executor) btopmzh.QVd7WzeM).execute(new Graphics_ni(btopmzh, 1));
                break;
            default:
                JSONObject jSONObject = new JSONObject();
                Application application = (Application) btopmzh.ADIKda;
                try {
                    jSONObject.put("app_name", application.getPackageManager().getApplicationLabel(application.getApplicationInfo()).toString());
                    Drawable applicationIcon = application.getPackageManager().getApplicationIcon(application.getApplicationInfo());
                    String str = null;
                    if (applicationIcon != null && applicationIcon.getIntrinsicWidth() > 0 && applicationIcon.getIntrinsicHeight() > 0) {
                        Bitmap createBitmap = Bitmap.createBitmap(applicationIcon.getIntrinsicWidth(), applicationIcon.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        applicationIcon.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        applicationIcon.draw(canvas);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        createBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        str = "data:image/png;base64,".concat(String.valueOf(Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2)));
                    }
                    jSONObject.put("app_icon", str);
                    JSONObject jSONObject2 = new JSONObject();
                    ce280h ce280hVar = (ce280h) btopmzh.K9OlLG;
                    for (String str2 : ce280hVar.f6rOkeW().keySet()) {
                        jSONObject2.put(str2, ce280hVar.f6rOkeW().get(str2));
                    }
                    jSONObject.put("stored_infos_map", jSONObject2);
                } catch (JSONException unused) {
                }
                ((p7) btopmzh.wZgCypW).pCMOplmOO.f6rOkeW("UMP_configureFormWithAppAssets", jSONObject.toString());
                break;
        }
    }
}
