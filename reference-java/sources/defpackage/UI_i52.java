package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class UI_i52 extends jz1 {
    @Override // defpackage.jz1
    public final int ezDzCv6(AudioManager audioManager) {
        int streamMinVolume;
        streamMinVolume = audioManager.getStreamMinVolume(3);
        return streamMinVolume;
    }

    @Override // defpackage.jz1
    public final void whjgU(final Activity activity) {
        int i;
        if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.v0e67C)).booleanValue() && h32.YjE2wtb2.pCMOplmOO.HFMOOd6dn().VqSO4Lt() == null && !activity.isInMultiWindowMode()) {
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            i = attributes.layoutInDisplayCutoutMode;
            if (1 != i) {
                attributes.layoutInDisplayCutoutMode = 1;
                window.setAttributes(attributes);
            }
            activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: v42
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    int i2;
                    DisplayCutout displayCutout;
                    List<Rect> boundingRects;
                    h32 h32Var = h32.YjE2wtb2;
                    if (h32Var.pCMOplmOO.HFMOOd6dn().VqSO4Lt() == null) {
                        displayCutout = windowInsets.getDisplayCutout();
                        eq eqVar = h32Var.pCMOplmOO;
                        String str = "";
                        if (displayCutout != null) {
                            ms1 HFMOOd6dn = eqVar.HFMOOd6dn();
                            boundingRects = displayCutout.getBoundingRects();
                            for (Rect rect : boundingRects) {
                                Locale locale = Locale.US;
                                int i3 = rect.left;
                                int i4 = rect.top;
                                int i5 = rect.right;
                                int i6 = rect.bottom;
                                StringBuilder sb = new StringBuilder();
                                sb.append(i3);
                                sb.append(",");
                                sb.append(i4);
                                sb.append(",");
                                sb.append(i5);
                                String wZgCypW = H6OWkXZ5h.wZgCypW(",", i6, sb);
                                if (!TextUtils.isEmpty(str)) {
                                    str = str.concat("|");
                                }
                                str = str.concat(wZgCypW);
                            }
                            HFMOOd6dn.qLct9R1Ik(str);
                        } else {
                            eqVar.HFMOOd6dn().qLct9R1Ik("");
                        }
                    }
                    Window window2 = activity.getWindow();
                    WindowManager.LayoutParams attributes2 = window2.getAttributes();
                    i2 = attributes2.layoutInDisplayCutoutMode;
                    if (2 != i2) {
                        attributes2.layoutInDisplayCutoutMode = 2;
                        window2.setAttributes(attributes2);
                    }
                    return view.onApplyWindowInsets(windowInsets);
                }
            });
        }
    }
}
