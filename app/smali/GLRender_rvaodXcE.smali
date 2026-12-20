.class public final LGLRender_rvaodXcE;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final AAWjF6fH:I

.field public final ADIKda:I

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
.method public constructor <init>(IIIIIIIIIII)V
    .locals 0

    .line 86
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LGLRender_rvaodXcE;->f6rOkeW:I

    iput p2, p0, LGLRender_rvaodXcE;->whjgU:I

    iput p3, p0, LGLRender_rvaodXcE;->ezDzCv6:I

    iput p4, p0, LGLRender_rvaodXcE;->ul9uLJUM:I

    iput p5, p0, LGLRender_rvaodXcE;->l844Z:I

    iput p6, p0, LGLRender_rvaodXcE;->UgSSdblux:I

    iput p7, p0, LGLRender_rvaodXcE;->HFMOOd6dn:I

    iput p8, p0, LGLRender_rvaodXcE;->pCMOplmOO:I

    iput p9, p0, LGLRender_rvaodXcE;->ADIKda:I

    iput p10, p0, LGLRender_rvaodXcE;->AAWjF6fH:I

    iput p11, p0, LGLRender_rvaodXcE;->QVd7WzeM:I

    return-void
.end method

.method public constructor <init>(LGLRender_J9W19SVh;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LGLRender_rvaodXcE;->f6rOkeW:I

    const-string p1, "aPos"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->whjgU:I

    const-string p1, "aTex"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->ezDzCv6:I

    const-string p1, "aRest"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->ul9uLJUM:I

    const-string p1, "uMVP"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->l844Z:I

    const-string p1, "uSTMatrix"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->UgSSdblux:I

    const-string p1, "uRestRect"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->HFMOOd6dn:I

    const-string p1, "uTexture"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->pCMOplmOO:I

    const-string p1, "uAlpha"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->ADIKda:I

    const-string p1, "uLayerMask"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->AAWjF6fH:I

    const-string p1, "uUseLayerMask"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_rvaodXcE;->QVd7WzeM:I

    return-void
.end method
