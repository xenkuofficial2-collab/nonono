.class public final synthetic LM5pYyd3i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOeH2scV0n;


# instance fields
.field public final synthetic AAWjF6fH:LTimeline_CIEeezFy;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(LTimeline_CIEeezFy;I)V
    .locals 0

    iput p2, p0, LM5pYyd3i;->ADIKda:I

    iput-object p1, p0, LM5pYyd3i;->AAWjF6fH:LTimeline_CIEeezFy;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final f6rOkeW()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LM5pYyd3i;->ADIKda:I

    iget-object p0, p0, LM5pYyd3i;->AAWjF6fH:LTimeline_CIEeezFy;

    packed-switch v0, :pswitch_data_0

    iget-object p0, p0, LTimeline_CIEeezFy;->O6GpiiET:Ljava/util/List;

    return-object p0

    :pswitch_0
    iget-object p0, p0, LTimeline_CIEeezFy;->f6rOkeW:Ljava/util/List;

    return-object p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
