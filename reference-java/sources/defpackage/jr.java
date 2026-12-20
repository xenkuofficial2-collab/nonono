package defpackage;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes2.dex */
public final class jr implements AudioManager.OnAudioFocusChangeListener {
    public float UgSSdblux = 1.0f;
    public boolean ezDzCv6;
    public final AudioManager f6rOkeW;
    public boolean l844Z;
    public boolean ul9uLJUM;
    public final xq whjgU;

    public jr(Context context, xq xqVar) {
        this.f6rOkeW = (AudioManager) context.getSystemService("audio");
        this.whjgU = xqVar;
    }

    public final void f6rOkeW() {
        boolean Ads_z = this.ul9uLJUM;
        xq xqVar = this.whjgU;
        AudioManager audioManager = this.f6rOkeW;
        if (!Ads_z || this.l844Z || this.UgSSdblux <= TimelineKeyframeEngine.ezDzCv6) {
            if (this.ezDzCv6) {
                if (audioManager != null) {
                    this.ezDzCv6 = audioManager.abandonAudioFocus(this) == 0;
                }
                xqVar.u7AVZt5();
                return;
            }
            return;
        }
        if (this.ezDzCv6) {
            return;
        }
        if (audioManager != null) {
            this.ezDzCv6 = audioManager.requestAudioFocus(this, 3, 2) == 1;
        }
        xqVar.u7AVZt5();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.ezDzCv6 = i > 0;
        this.whjgU.u7AVZt5();
    }
}
