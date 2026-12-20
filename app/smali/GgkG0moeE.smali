.class public final LGgkG0moeE;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic AAWjF6fH:Landroidx/appcompat/widget/SearchView;

.field public final synthetic ADIKda:I


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/widget/SearchView;I)V
    .locals 0

    iput p2, p0, LGgkG0moeE;->ADIKda:I

    iput-object p1, p0, LGgkG0moeE;->AAWjF6fH:Landroidx/appcompat/widget/SearchView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LGgkG0moeE;->ADIKda:I

    iget-object p0, p0, LGgkG0moeE;->AAWjF6fH:Landroidx/appcompat/widget/SearchView;

    packed-switch v0, :pswitch_data_0

    iget-object p0, p0, Landroidx/appcompat/widget/SearchView;->A05T2PMh:LUI_rxY3e;

    instance-of v0, p0, LUI_DP4wN3e;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LUI_rxY3e;->whjgU(Landroid/database/Cursor;)V

    :cond_0
    return-void

    :pswitch_0
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->yzolvGg()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
