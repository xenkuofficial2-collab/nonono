.class Lcom/eureka/keytools/ToolsOverlay$4;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$dialog:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Landroid/app/Dialog;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 145
    iput-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$4;->val$dialog:Landroid/app/Dialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .registers 4

    .prologue
    .line 147
    # getter for: Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;
    invoke-static {}, Lcom/eureka/keytools/ToolsOverlay;->access$200()Landroid/app/Dialog;

    move-result-object v0

    iget-object v1, p0, Lcom/eureka/keytools/ToolsOverlay$4;->val$dialog:Landroid/app/Dialog;

    if-ne v0, v1, :cond_c

    const/4 v0, 0x0

    # setter for: Lcom/eureka/keytools/ToolsOverlay;->currentDialog:Landroid/app/Dialog;
    invoke-static {v0}, Lcom/eureka/keytools/ToolsOverlay;->access$202(Landroid/app/Dialog;)Landroid/app/Dialog;

    .line 148
    :cond_c
    return-void
.end method
