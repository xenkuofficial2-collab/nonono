package defpackage;

import android.util.Base64OutputStream;
import com.google.mediapipe.framework.AssetCacheDbHelper;
import java.Ads_io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class MLInfer_cCyeWT implements Callable {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ zbBakjMk whjgU;

    public /* synthetic */ MLInfer_cCyeWT(zbBakjMk zbbakjmk, int i) {
        this.f6rOkeW = i;
        this.whjgU = zbbakjmk;
    }

    private final Object f6rOkeW() {
        int i;
        String byteArrayOutputStream;
        zbBakjMk zbbakjmk = this.whjgU;
        synchronized (zbbakjmk) {
            try {
                CuTZic cuTZic = (CuTZic) zbbakjmk.f6rOkeW.get();
                ArrayList f6rOkeW = cuTZic.f6rOkeW();
                synchronized (cuTZic) {
                    zAx5jKgdG zax5jkgdg = cuTZic.f6rOkeW;
                    i = 0;
                    zwEsaTUr zwesatur = new zwEsaTUr(i, cuTZic);
                    zax5jkgdg.getClass();
                }
                JSONArray jSONArray = new JSONArray();
                while (i < f6rOkeW.size()) {
                    JnAB4 jnAB4 = (JnAB4) f6rOkeW.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", jnAB4.f6rOkeW);
                    jSONObject.put("dates", new JSONArray((Collection) jnAB4.whjgU));
                    jSONArray.put(jSONObject);
                    i++;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put(AssetCacheDbHelper.AssetCacheEntry.COLUMN_NAME_VERSION, "2");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        switch (this.f6rOkeW) {
            case 0:
                return f6rOkeW();
            default:
                zbBakjMk zbbakjmk = this.whjgU;
                synchronized (zbbakjmk) {
                    CuTZic cuTZic = (CuTZic) zbbakjmk.f6rOkeW.get();
                    long currentTimeMillis = System.currentTimeMillis();
                    VSC5IsCPU vSC5IsCPU = (VSC5IsCPU) zbbakjmk.ezDzCv6.get();
                    UI_ld9AgrP2i ld9agrp2i = vSC5IsCPU.whjgU;
                    synchronized (((HashSet) ld9agrp2i.AAWjF6fH)) {
                        unmodifiableSet = Collections.unmodifiableSet((HashSet) ld9agrp2i.AAWjF6fH);
                    }
                    boolean isEmpty = unmodifiableSet.isEmpty();
                    String str = vSC5IsCPU.f6rOkeW;
                    if (!isEmpty) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append(' ');
                        synchronized (((HashSet) ld9agrp2i.AAWjF6fH)) {
                            unmodifiableSet2 = Collections.unmodifiableSet((HashSet) ld9agrp2i.AAWjF6fH);
                        }
                        sb.append(VSC5IsCPU.f6rOkeW(unmodifiableSet2));
                        str = sb.toString();
                    }
                    synchronized (cuTZic) {
                        String whjgU = CuTZic.whjgU(currentTimeMillis);
                        str.getClass();
                        ippwg ippwgVar = new ippwg(str);
                        zAx5jKgdG zax5jkgdg = cuTZic.f6rOkeW;
                        M6ZM7EjC m6ZM7EjC = new M6ZM7EjC(cuTZic, whjgU, str, ippwgVar);
                        zax5jkgdg.getClass();
                    }
                }
                return null;
        }
    }
}
