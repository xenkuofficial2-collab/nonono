package defpackage;

import android.media.AudioFocusRequest;
import android.os.Handler;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class mq {
    public final kz ezDzCv6;
    public final im f6rOkeW;
    public final AudioFocusRequest ul9uLJUM;
    public final Handler whjgU;

    public mq(im imVar, Handler handler, kz kzVar) {
        this.whjgU = handler;
        this.ezDzCv6 = kzVar;
        this.f6rOkeW = imVar;
        this.ul9uLJUM = new AudioFocusRequest.Builder(1).setAudioAttributes(kzVar.f6rOkeW()).setWillPauseWhenDucked(false).setOnAudioFocusChangeListener(imVar, handler).setAcceptsDelayedFocusGain(true).build();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mq) {
            mq mqVar = (mq) obj;
            if (this.f6rOkeW == mqVar.f6rOkeW && Objects.equals(this.whjgU, mqVar.whjgU) && Objects.equals(this.ezDzCv6, mqVar.ezDzCv6)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(1, this.f6rOkeW, this.whjgU, this.ezDzCv6, Boolean.FALSE);
    }
}
