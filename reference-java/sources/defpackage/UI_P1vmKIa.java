package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.alluka.keyflawx.playback.MotionBlurLayerManager;
import com.alluka.keyflawx.ui.PickWhipManager;
import java.util.Map;

/* loaded from: classes3.dex */
public final class UI_P1vmKIa implements OeH2scV0n {
    public final /* synthetic */ String VjuiSz15;

    public UI_P1vmKIa(String str) {
        this.VjuiSz15 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:3:0x0004, B:5:0x000f, B:10:0x0019, B:16:0x0020, B:18:0x0040, B:20:0x0046, B:22:0x004c), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0020 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:3:0x0004, B:5:0x000f, B:10:0x0019, B:16:0x0020, B:18:0x0040, B:20:0x0046, B:22:0x004c), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x001c  */
    @Override // defpackage.OeH2scV0n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW() {
        Object obj;
        boolean Ads_z;
        Map map;
        Window window;
        View decorView;
        String str = this.VjuiSz15;
        PickWhipManager pickWhipManager = PickWhipManager.VjuiSz15;
        try {
            obj = PickWhipManager.DPcYq08IPM.get();
        } catch (Throwable unused) {
        }
        if ((obj instanceof Map) && !(obj instanceof btPX4QfKz)) {
            Ads_z = true;
            map = !Ads_z ? (Map) obj : null;
            if (map == null) {
                map.put(str, Boolean.valueOf(!SpeIa36AK.GNJJJSAf(map.get(str), Boolean.TRUE)));
                MotionBlurLayerManager.GEi5BTC();
                PickWhipManager pickWhipManager2 = PickWhipManager.VjuiSz15;
                PickWhipManager.GNJJJSAf();
                Activity GKq38MfC = UI_f3UpLYpsfx.GKq38MfC();
                if (GKq38MfC != null && (window = GKq38MfC.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                    decorView.performHapticFeedback(4);
                }
            }
            return RHta768t.f6rOkeW;
        }
        Ads_z = false;
        if (!Ads_z) {
        }
        if (map == null) {
        }
        return RHta768t.f6rOkeW;
    }
}
