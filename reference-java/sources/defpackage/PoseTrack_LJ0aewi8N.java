package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.eureka.keytools.R;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class PoseTrack_LJ0aewi8N {
    public static final LinkedHashMap f6rOkeW = new LinkedHashMap();

    public static final w53NJuo74 f6rOkeW(Context context) {
        w53NJuo74 w53njuo74;
        LinkedHashMap linkedHashMap = f6rOkeW;
        synchronized (linkedHashMap) {
            try {
                Object obj = linkedHashMap.get(context);
                if (obj == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    aUIWPV whjgU = EffectDef_kpF3wsvz.whjgU(-1, 6, null);
                    NkUGF nkUGF = new NkUGF(1, new Uh7pZ(contentResolver, uriFor, new uBWdrgA(whjgU, GLRender_Nah0nt.kYyJL6z(Looper.getMainLooper())), whjgU, context, null, 9));
                    bEFdO whjgU2 = Graphics_ucfY3hUbt.whjgU();
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    obj = ModelVideoImportPipeline.IlzY9q(nkUGF, new AW1fgN(EffectDef_P7QN3tBz.IexGxNR(whjgU2, K7AczM5.f6rOkeW)), new XnPHA(), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    linkedHashMap.put(context, obj);
                }
                w53njuo74 = (w53NJuo74) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return w53njuo74;
    }

    public static final jzU7eHT whjgU(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof jzU7eHT) {
            return (jzU7eHT) tag;
        }
        return null;
    }
}
