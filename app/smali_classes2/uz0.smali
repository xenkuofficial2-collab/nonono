.class public final synthetic Luz0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh21;


# instance fields
.field public final synthetic f6rOkeW:I

.field public final synthetic whjgU:LUI_vz0;


# direct methods
.method public synthetic constructor <init>(LUI_vz0;I)V
    .locals 0

    iput p2, p0, Luz0;->f6rOkeW:I

    iput-object p1, p0, Luz0;->whjgU:LUI_vz0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, Luz0;->f6rOkeW:I

    const/4 v1, 0x0

    const/4 v2, 0x6

    iget-object p0, p0, Luz0;->whjgU:LUI_vz0;

    check-cast p1, [B

    packed-switch v0, :pswitch_data_0

    new-instance v0, LGLRender_NOXDWhz;

    invoke-direct {v0, v2}, LGLRender_NOXDWhz;-><init>(I)V

    const/4 v2, 0x1

    invoke-virtual {p0, v0, p1, v2}, LUI_vz0;->AAWjF6fH(LGLRender_NOXDWhz;[BZ)V

    return-object v1

    :pswitch_0
    new-instance v0, LGLRender_NOXDWhz;

    invoke-direct {v0, v2}, LGLRender_NOXDWhz;-><init>(I)V

    const/4 v2, 0x0

    invoke-virtual {p0, v0, p1, v2}, LUI_vz0;->AAWjF6fH(LGLRender_NOXDWhz;[BZ)V

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
