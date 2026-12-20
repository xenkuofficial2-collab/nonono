.class public final LGLRender_jHcWGXEij;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final ezDzCv6:Ljava/util/HashMap;

.field public final f6rOkeW:I

.field public final synthetic ul9uLJUM:LGLRender_bc9lbTAx;

.field public final whjgU:I


# direct methods
.method public constructor <init>(LGLRender_bc9lbTAx;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGLRender_jHcWGXEij;->ul9uLJUM:LGLRender_bc9lbTAx;

    iput p2, p0, LGLRender_jHcWGXEij;->f6rOkeW:I

    iget-object p1, p1, LGLRender_bc9lbTAx;->f6rOkeW:LGLRender_eiF65DCY;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p1, "aPos"

    invoke-static {p2, p1}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    move-result p1

    iput p1, p0, LGLRender_jHcWGXEij;->whjgU:I

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LGLRender_jHcWGXEij;->ezDzCv6:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(Ljava/lang/String;)I
    .locals 2

    iget-object v0, p0, LGLRender_jHcWGXEij;->ezDzCv6:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    iget-object v1, p0, LGLRender_jHcWGXEij;->ul9uLJUM:LGLRender_bc9lbTAx;

    iget-object v1, v1, LGLRender_bc9lbTAx;->f6rOkeW:LGLRender_eiF65DCY;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p0, p0, LGLRender_jHcWGXEij;->f6rOkeW:I

    invoke-static {p0, p1}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result p0

    return p0
.end method
