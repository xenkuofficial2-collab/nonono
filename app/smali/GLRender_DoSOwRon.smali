.class public final LGLRender_DoSOwRon;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final AAWjF6fH:I

.field public final ADIKda:I

.field public final ETXmI:I

.field public final HFMOOd6dn:I

.field public final QVd7WzeM:I

.field public final UgSSdblux:I

.field public final ezDzCv6:I

.field public final f6rOkeW:I

.field public final l844Z:I

.field public final pCMOplmOO:I

.field public final ul9uLJUM:I

.field public final whjgU:I


# direct methods
.method public constructor <init>(LgRCyGQy;I)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LGLRender_DoSOwRon;->f6rOkeW:I

    iget-object v0, p1, LgRCyGQy;->f6rOkeW:LGLRender_eiF65DCY;

    iget-object p1, p1, LgRCyGQy;->whjgU:LGLRender_iAknp;

    const-string v0, "aPos"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->whjgU:I

    const-string v0, "aTex"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->ezDzCv6:I

    const-string v0, "uMVP"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->ul9uLJUM:I

    const-string v0, "uSTMatrix"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->l844Z:I

    const-string v0, "uTexture"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->UgSSdblux:I

    const-string v0, "uAlpha"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->HFMOOd6dn:I

    const-string v0, "uBackdrop"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->pCMOplmOO:I

    const-string v0, "uMode"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->ADIKda:I

    const-string v0, "uStrength"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->AAWjF6fH:I

    const-string v0, "uTargetSize"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, LGLRender_DoSOwRon;->QVd7WzeM:I

    const-string v0, "uLayerMask"

    invoke-static {p2, v0}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v0

    const-string v1, "uUseLayerMask"

    invoke-static {p2, v1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result v1

    iput v1, p0, LGLRender_DoSOwRon;->ETXmI:I

    if-ltz v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Landroid/opengl/GLES20;->glUseProgram(I)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p0, 0x2

    invoke-static {v0, p0}, Landroid/opengl/GLES20;->glUniform1i(II)V

    :cond_0
    return-void
.end method
