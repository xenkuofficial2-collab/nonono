.class public final LGLRender_xEafzJ;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ADIKda:I

.field public final HFMOOd6dn:I

.field public final UgSSdblux:I

.field public final ezDzCv6:I

.field public final f6rOkeW:I

.field public final l844Z:I

.field public final pCMOplmOO:I

.field public final ul9uLJUM:I

.field public final whjgU:I


# direct methods
.method public constructor <init>(LgRCyGQy;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LGLRender_xEafzJ;->f6rOkeW:I

    const-string p1, "aPos"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->whjgU:I

    const-string p1, "aTex"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->ezDzCv6:I

    const-string p1, "uTexture"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->ul9uLJUM:I

    const-string p1, "uMbStart"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->l844Z:I

    const-string p1, "uMbEnd"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->UgSSdblux:I

    const-string p1, "uTargetSize"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->HFMOOd6dn:I

    const-string p1, "uMaxVelPx"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->pCMOplmOO:I

    const-string p1, "uSamples"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_xEafzJ;->ADIKda:I

    return-void
.end method
